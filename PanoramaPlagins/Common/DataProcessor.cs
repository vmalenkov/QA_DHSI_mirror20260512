using System;
using System.Collections.Generic;
using System.Data;
using System.Data.OleDb;
using DataTable = System.Data.DataTable;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using Excel = Microsoft.Office.Interop.Excel;


namespace PanoramaPlagins.Common
{
    public class DataProcessor
    {
        public DataSet TestData{
            get { return testData; }
        }
        private DataSet testData = new DataSet();

        public void LoadData(string fileName)
        {
            string connectionString = string.Format("provider=Microsoft.Jet.OLEDB.4.0; data source={0};Extended Properties=Excel 8.0;", fileName);
            
            using (System.Data.OleDb.OleDbConnection conn = new System.Data.OleDb.OleDbConnection(connectionString))
            {
                try
                {
                    conn.Open();
                    DataTable mySheets = conn.GetOleDbSchemaTable(OleDbSchemaGuid.Tables, new object[] { null, null, null, "TABLE" });
                    //DataTable mySheets = conn.GetSchema("Tables");

                    for (int i = 0; i < mySheets.Rows.Count; i++)
                    {
                        string workSheetName = mySheets.Rows[i]["TABLE_NAME"].ToString().Replace("$","");

                        string query = string.Format("SELECT * FROM [{0}$]", workSheetName);
                        OleDbDataAdapter adapter = new OleDbDataAdapter(query, conn);
                        adapter.Fill(this.testData, workSheetName);
                    }
                }
                catch (Exception ex)
                {
                    throw ex;
                }
                finally
                {
                    conn.Close();
                }
            }
        }
        public DataTable GetDataTable(string tableNM)
        {
            if (this.testData == null)
            {
                throw new Exception("ERROR: Data is not loaded");
            }

            if (this.testData.Tables.IndexOf(tableNM) < 0)
            {
                throw new Exception("ERROR: Table [" + tableNM + "] doesn't exist");
            }

            return this.testData.Tables[tableNM];
        }

        public void ExportDataSetToExcel(string resultPath, string resultFile)
        {
            //Creae an Excel application instance
            Microsoft.Office.Interop.Excel.Application excelApp = new Excel.Application();

            //Create an Excel workbook instance and open it from the predefined location
            Excel.Workbook excelWorkBook = excelApp.Workbooks.Add();

            foreach (DataTable table in this.testData.Tables)
            {
                //Add a new worksheet to workbook with the Datatable name
                Excel.Worksheet excelWorkSheet = excelWorkBook.Sheets.Add();
                excelWorkSheet.Name = table.TableName;

                for (int i = 1; i < table.Columns.Count + 1; i++)
                {
                    excelWorkSheet.Cells[1, i] = table.Columns[i - 1].ColumnName;
                }

                for (int j = 0; j < table.Rows.Count; j++)
                {
                    for (int k = 0; k < table.Columns.Count; k++)
                    {
                        excelWorkSheet.Cells[j + 2, k + 1] = table.Rows[j].ItemArray[k].ToString();
                    }
                }
            }

            excelWorkBook.SaveAs((resultPath + "\\" + resultFile).Replace("/", "\\"));
            excelWorkBook.Close();
            excelApp.Quit();

        }

        public void ExportDataTableToFile(string tableNM, string resultPath, string resultFile)
        {
            if (this.testData.Tables.Contains(tableNM))
            {
                WriteToCsvFile(this.testData.Tables[tableNM], (resultPath + "\\" + resultFile).Replace("/", "\\"));
            }

        }

        public void WriteToCsvFile(DataTable dataTable, string filePath) {
            StringBuilder fileContent = new StringBuilder();

            foreach (var col in dataTable.Columns) {
                fileContent.Append(col.ToString() + ",");
            }

            fileContent.Replace(",", System.Environment.NewLine, fileContent.Length - 1, 1);



            foreach (DataRow dr in dataTable.Rows) {

                foreach (var column in dr.ItemArray) {
                    fileContent.Append("\"" + column.ToString() + "\",");
                }

                fileContent.Replace(",", System.Environment.NewLine, fileContent.Length - 1, 1);
            }

            System.IO.File.WriteAllText(filePath, fileContent.ToString());

        }

        public void WriteToCsvFile(DataRow dr, string filePath)
        {
            StringBuilder fileContent = new StringBuilder();

            if (!System.IO.File.Exists(filePath))
            {
                foreach (var col in dr.Table.Columns)
                {
                    fileContent.Append(col.ToString() + ",");
                }

                fileContent.Replace(",", System.Environment.NewLine, fileContent.Length - 1, 1);
                                
            }

            foreach (var column in dr.ItemArray)
            {
                fileContent.Append("\"" + column.ToString() + "\",");
            }

            fileContent.Replace(",", System.Environment.NewLine, fileContent.Length - 1, 1);
            
            System.IO.File.AppendAllText(filePath, fileContent.ToString());

        }
    }
}
   

