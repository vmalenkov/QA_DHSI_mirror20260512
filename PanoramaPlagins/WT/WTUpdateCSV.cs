using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using Microsoft.VisualStudio.TestTools.WebTesting;
using System.IO;

namespace PanoramaPlagins.WT
{
    public class WTUpdateCSV : WebTestPlugin
    {
        public override void PreWebTest(object sender, PreWebTestEventArgs e)
        {   /*
            DateTime now = DateTime.Now;

            string nowY = now.Year.ToString();
            string nowM = now.Month.ToString().PadLeft(2,'0');
            string nowD = now.Day.ToString().PadLeft(2, '0');
            string nowHH = now.Hour.ToString().PadLeft(2, '0');
            string nowMin = now.Minute.ToString().PadLeft(2, '0');
            string nowSec = now.Second.ToString().PadLeft(2, '0');
            string nowMSec = now.Millisecond.ToString();

            e.WebTest.Context["TIMESTAMP"] = nowY + nowM + nowD + nowHH + nowMin + nowSec + nowMSec;
            */

            //e.WebTest.Context["TIMESTAMP"] = Common.PerfUtil.GetTimeStamp();
            
        }
        public override void PostWebTest(object sender, PostWebTestEventArgs e)
        {
            //String path = "C:\Users\MalenkovVa\Documents\Visual Studio 2013\Projects\Panorama\Panorama\Data\RemainderRecall.csv";
            //int lineNb = 1;
            //int columnNb = 1;

            //String newVal = "2";

            List<String> lines = new List<String>();

            if (File.Exists(_path)) 
            {
                System.Threading.Mutex m = new System.Threading.Mutex(false, "MyMutex");
                m.WaitOne();

                string[] columns = null;
                int rowIndex = int.Parse(e.WebTest.Context[_rowParam].ToString());

                using (StreamReader reader = new StreamReader(_path))
                {
                    String line;

                    while ((line = reader.ReadLine()) != null)
                    {
                        if (columns == null)
                        {
                            columns = line.Split(',');
                        }
                       
                        lines.Add(line);
                    }
                }

                String row = lines[rowIndex];

                string [] fields = row.Split(',');
                fields[GetColumnNb(columns, _colParam)] = e.WebTest.Context[_contextParamNm].ToString();

                row = String.Join(",", fields);

                lines[rowIndex] = row;

                using (StreamWriter writer = new StreamWriter(_path, false))
                {
                    foreach (String line in lines)
                        writer.WriteLine(line);
                   // writer.WriteLine(_contextParamNm + ":" + e.WebTest.Context[_contextParamNm]);

                }
                m.ReleaseMutex();
            }

        }

        private int GetColumnNb(string[] columns, string columnNm)
        {
            for (int i = 0; i < columns.Length; i++)
            {
                if (columns[i].ToUpper() == columnNm)
                {
                    return i;
                }
            }

            return -1;
        }

        private string _path;
        public string PATH
        {
            set
            {
                _path = value;
            }
        }

        private string _rowParam;
        public string ROW
        {
            set
            {
                _rowParam = value;
            }
        }

        private string _colParam;
        public string COLUMN
        {
            set
            {
                _colParam = value;
            }
        }

        private string _contextParamNm;
        public string ContextParamNm
        {
            set
            {
                _contextParamNm = value;
            }
        }
    }
}
