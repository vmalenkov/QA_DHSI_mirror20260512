using System;
using System.Collections.Generic;
using System.Text.RegularExpressions;
using System.Windows.Input;
//using Microsoft.VisualStudio.TestTools.UITesting;
//using Microsoft.VisualStudio.TestTools.UnitTesting;
//using Microsoft.VisualStudio.TestTools.UnitTesting.Web;
//using Microsoft.VisualStudio.TestTools.UITest.Extension;
//using Keyboard = Microsoft.VisualStudio.TestTools.UITesting.Keyboard;
using System.Data;
//using PanoramaCommon;
using System.Net;
using System.IO;
using System.Text;
//using System.Windows.Forms;

//using ICSharpCode.SharpZipLib.Core;
//using ICSharpCode.SharpZipLib.Zip;

using Newtonsoft.Json.Linq;


namespace Panorama_vm.PHDP.Common
{
    /// <summary>
    /// Summary description for CodedUITest1
    /// </summary>
   // [CodedUITest]
    public class ActionsIHRREST
    {
        public ActionsIHRREST()
        {
        }

        public string MapTestData(DataRow testData)
        {
            string sTestData = "";

            this.host = testData["Host"].ToString();
            sTestData += "Host=" + testData["Host"] + ";";

            restMethod = testData["RESTMethod"].ToString();
            sTestData += "RESTMethod=" + testData["RESTMethod"] + ";";

            endPoint = BuildEndPoint(host, restMethod); // testData["EndPoint"].ToString();
            sTestData += "EndPoint=" + endPoint + ";";
            testData["EndPoint"] = endPoint;
            
            method = testData["Method"].ToString(); //"POST";
            sTestData += "Method=" + testData["Method"] + ";";
            
            contentType = testData["ContentType"].ToString(); //"application/json"; 
            sTestData += "ContentType=" + testData["ContentType"] + ";";
            
            this.user = testData["UserID"].ToString();
            sTestData += "UserID=" + testData["UserID"] + ";";
            this.psw = testData["PSW"].ToString();
            sTestData += "PSW=" + testData["PSW"] + ";";

            PostDataMap = testData["PostData"].ToString();
            postData = this.mapRequest(this.restMethod, this.postDataMap);
            sTestData += "PostData=" + testData["PostData"] + ";";
            testData["PostData"] = postData;

            return sTestData;
        }

        
        public string GetPatient(string expectedRes)//, Reporter reporter)
        {
            string actionDesc = "GetPatient";
            //string status = ExecutuonStatus.PASS.ToString();

            HttpWebRequest req = (HttpWebRequest)WebRequest.Create(endPoint); 

            ASCIIEncoding encoding = new ASCIIEncoding();
            byte[] byte1 = encoding.GetBytes(postData);
            req.ContentLength = byte1.Length;

            req.Method = method; //"POST";
            req.ContentType = contentType; //"application/json";            
            req.Credentials = new NetworkCredential(user, psw); //("dcadm1","dcadm1");
            req.Host = host ; //"ond4c00727534.cihs.ad.gov.on.ca:8080";            
            
            req.Headers.Add("Accept-Encoding", this.hAcceptEncoding);
            req.Headers.Add("last", this.hLast);
            req.KeepAlive = this.hKeepAlive;
            req.UserAgent = this.hUserAgent;
            req.Headers.Add("Authorization", this.hAuthorization);

            Stream reqStream = req.GetRequestStream();
            reqStream.Write(byte1, 0, byte1.Length);
            
            HttpWebResponse resp = req.GetResponse() as HttpWebResponse;
            if (resp.StatusCode == HttpStatusCode.OK)
            {
                using (Stream respStream = resp.GetResponseStream())
                {
                    StreamReader reader = new StreamReader(respStream, Encoding.UTF8);
                    string responce = reader.ReadToEnd();
                    Console.WriteLine(responce);

                    //TODO: change to use JsonUtil
                    //validateJson(responce);

                    //reporter.UpdateTCReport(ExecutuonStatus.PASS, actionDesc);
                }
            }
            else
            {
                //reporter.UpdateTCReport(ExecutuonStatus.ERROR, actionDesc, new Exception(string.Format("Status Code: {0}, Status Description: {1}", resp.StatusCode, resp.StatusDescription)), null);
                //status = ExecutuonStatus.ERROR.ToString();
            }

            return "";// status;
        }

        /// <summary>
        /// test method to run complete flow for DownloadClinicsIHR service call
        /// </summary>
        /// <param name="expectedRes"></param>
        /// <param name="reporter"></param>
        /// <returns></returns>
        public string TestDownloadClinicsIHR(string expectedRes)//, Reporter reporter)
        {
            string action = "TestDownloadClinicsIHR";
            //string status = ExecutuonStatus.PASS.ToString();
            string extractPath = "C:/Temp/temp.zip";
            string psw = "pin";
            string decompressPath = "C:/TEMP/ZipTest/TestCShrp";
            string jsonFile = "clinic_100510.ihr";

            try
            {
                /*
                if (DownloadClinics(extractPath) != ExecutuonStatus.PASS.ToString())
                {
                    throw new Exception("Error to DownloadClinics");
                }

                if (ExtractZipFile(extractPath, psw, decompressPath) != ExecutuonStatus.PASS.ToString())
                {
                    throw new Exception("Error to ExtractZipFile");
                }
                */
                
                JArray jArray = null;
                try{
                    jArray = JsonUtil.ParseJason(decompressPath + "/" + jsonFile);
                }
                catch(Exception ex){
                    throw new Exception("Error to ParseJason: " + ex.Message);
                }

                try
                {
                    //TODO: test get jason value
                    string jPath = "";
                    List<string> res = null;

                    jPath = "Vaccine/lotNumber";
                    res = JsonUtil.GetJasonValues(jArray, jPath);
                    Console.WriteLine("Path [" + jPath + "] Values :");
                    foreach (string val in res)
                    {
                        Console.WriteLine(val);
                    }

                    jPath = "Vaccine/quantity|value";
                    res = JsonUtil.GetJasonValues(jArray, jPath);
                    Console.WriteLine("Path [" + jPath + "] Values :");
                    foreach (string val in res)
                    {
                        Console.WriteLine(val);
                    }

                    jPath = "Clinic/location|Location/name";
                    res = JsonUtil.GetJasonValues(jArray, jPath);
                    Console.WriteLine("Path [" + jPath + "] Values :");
                    foreach (string val in res)
                    {
                        Console.WriteLine(val);
                    }

                    //jPath = "Clinic/location|Location/identifier|value";
                    jPath = "Clinic/location|Location/identifier";
                    res = JsonUtil.GetJasonValues(jArray, jPath);
                    Console.WriteLine("Path [" + jPath + "] Values :");
                    foreach (string val in res)
                    {
                        Console.WriteLine(val);
                    }

                    jPath = "Clinic/location|Location/telecom|Contact|value";
                    res = JsonUtil.GetJasonValues(jArray, jPath);
                    Console.WriteLine("Path [" + jPath + "] Values :");
                    foreach (string val in res)
                    {
                        Console.WriteLine(val);
                    }

                    jPath = "Clinic/location|Location/address|line";
                    res = JsonUtil.GetJasonValues(jArray, jPath);
                    Console.WriteLine("Path [" + jPath + "] Values :");
                    foreach (string val in res)
                    {
                        Console.WriteLine(val);
                    }
                }
                catch (Exception ex)
                {
                    throw new Exception("Error to Test Jason Path: " + ex.Message);
                }
            }
            catch (Exception ex)
            {
                //reporter.UpdateTCReport(ExecutuonStatus.ERROR, actionDesc, ex, null);
               // status = ExecutuonStatus.ERROR.ToString();
               // MessageBox.Show(action + ": " + ex.Message);
            }
            return "";// status;
        }

        /// <summary>
        /// Invoce IHR REST SERVICE and save respovce streaem to file
        /// </summary>
        /// <param name="expectedRes"></param>
        /// <param name="reporter"></param>
        /// <returns></returns>
        public string DownloadClinics(string resultPath)
        {
            endPoint = "http://ond4c00727534.cihs.ad.gov.on.ca:8080/ihr/clinic/download";
            restMethod = "ihr/clinic/download";
            postData = this.requestDownloadClinics;

            string actionDesc = "DownloadClinics";
            //string status = ExecutuonStatus.PASS.ToString();

            HttpWebRequest req = (HttpWebRequest)WebRequest.Create(endPoint);

            ASCIIEncoding encoding = new ASCIIEncoding();
            byte[] byte1 = encoding.GetBytes(postData);
            req.ContentLength = byte1.Length;

            req.Method = method; //"POST";
            req.ContentType = contentType; //"application/json";            
            req.Credentials = new NetworkCredential(user, psw); //("dcadm1","dcadm1");
            req.Host = host; //"ond4c00727534.cihs.ad.gov.on.ca:8080";            

            req.Headers.Add("Accept-Encoding", this.hAcceptEncoding);
            req.Headers.Add("last", this.hLast);
            req.KeepAlive = this.hKeepAlive;
            req.UserAgent = this.hUserAgent;
            req.Headers.Add("Authorization", this.hAuthorization);

            Stream reqStream = req.GetRequestStream();
            reqStream.Write(byte1, 0, byte1.Length);

            try
            {
                HttpWebResponse resp = req.GetResponse() as HttpWebResponse;
                if (resp.StatusCode == HttpStatusCode.OK)
                {
                    //Save response to zip
                    using (Stream respStream = resp.GetResponseStream())
                    {
                        using (FileStream fileStream = new FileStream(resultPath, FileMode.OpenOrCreate, FileAccess.Write))
                        {
                            respStream.CopyTo(fileStream);
                        }
                    }

                }
                else
                {
                    //reporter.UpdateTCReport(ExecutuonStatus.ERROR, actionDesc, new Exception(string.Format("Status Code: {0}, Status Description: {1}", resp.StatusCode, resp.StatusDescription)), null);
                   // status = ExecutuonStatus.ERROR.ToString();
                }
            }
            catch (Exception ex)
            {
                //reporter.UpdateTCReport(ExecutuonStatus.ERROR, actionDesc, ex, null);
                //status = ExecutuonStatus.ERROR.ToString();
                //MessageBox.Show(actionDesc + ":" + ex.Message);
            }

            return "";// status;
        }

        /// <summary>
        /// Extract and decrypt zip extract
        /// </summary>
        /// <param name="archiveFilenameIn"></param>
        /// <param name="password"></param>
        /// <param name="outFolder"></param>
        public string ExtractZipFile(string archiveFilenameIn, string password, string outFolder)//, Reporter reporter)
        {
            //string status = ExecutuonStatus.PASS.ToString();
            string actionDesc = "Extract Zip File";
            try
            {
                //JsonUtil.ExtractZipFile(archiveFilenameIn, password, outFolder);
                
            } 
            catch (Exception ex)
            {
                //reporter.UpdateTCReport(ExecutuonStatus.ERROR, actionDesc, ex, null);
                //status = ExecutuonStatus.ERROR.ToString();
            }

            return "";// status;
        }

        #region Parse Jason
        /// <summary>
        /// Parse JASON to ???
        /// </summary>
        /// <returns></returns>
        public string TestParseJason(string jsonFilePath)
        {
            //string status = ExecutuonStatus.PASS.ToString();
            try 
            {
                JArray jArray = JsonUtil.ParseJason(jsonFilePath);
                
                //TODO: test get jason value
                string jPath = "";
                List<string> res = null;
                
                jPath = "Vaccine/lotNumber";
                res = JsonUtil.GetJasonValues(jArray, jPath);
                Console.WriteLine("Path [" + jPath + "] Values :");
                foreach(string val in res)
                {
                    Console.WriteLine(val);
                }

                jPath = "Vaccine/quantity|value";
                res = JsonUtil.GetJasonValues(jArray, jPath);
                Console.WriteLine("Path [" + jPath + "] Values :");
                foreach (string val in res)
                {
                    Console.WriteLine(val);
                }
                
                jPath = "Clinic/location|Location/name";
                res = JsonUtil.GetJasonValues(jArray, jPath);
                Console.WriteLine("Path [" + jPath + "] Values :");
                foreach (string val in res)
                {
                    Console.WriteLine(val);
                }

                //jPath = "Clinic/location|Location/identifier|value";
                jPath = "Clinic/location|Location/identifier";
                res = JsonUtil.GetJasonValues(jArray, jPath);
                Console.WriteLine("Path [" + jPath + "] Values :");
                foreach (string val in res)
                {
                    Console.WriteLine(val);
                }

                jPath = "Clinic/location|Location/telecom|Contact|value";
                res = JsonUtil.GetJasonValues(jArray, jPath);
                Console.WriteLine("Path [" + jPath + "] Values :");
                foreach (string val in res)
                {
                    Console.WriteLine(val);
                }

                jPath = "Clinic/location|Location/address|line";
                res = JsonUtil.GetJasonValues(jArray, jPath);
                Console.WriteLine("Path [" + jPath + "] Values :");
                foreach (string val in res)
                {
                    Console.WriteLine(val);
                }
            }
            catch (Exception ex)
            {
                //reporter.UpdateTCReport(ExecutuonStatus.ERROR, actionDesc, ex, null);
               // status = ExecutuonStatus.ERROR.ToString();
               // MessageBox.Show(ex.Message);
            }

            return "";// status;
        }

        #region Extract Json to DataTable
        protected DataProcessor dataProcessor = new DataProcessor();
        
        public void ExtractJsonValues(string mapPath, string map, string jsonSourcePath)
        {
            dataProcessor.LoadData(mapPath); // ("C:/01.MOH/05.DM/ExtractMap.xlsx");
            DataTable mapDT = dataProcessor.GetDataTable(map);
            
            //Parse Jsonfile
            JArray jArray = JsonUtil.ParseJason(jsonSourcePath);

            //Extract values to data table
            foreach (DataRow row in mapDT.Rows)
            {
                string jsonPath = row["JsonPath"].ToString();

                List<string> vals = JsonUtil.GetJasonValues(jArray, jsonPath);
                
                row["JsonValue"] = string.Join("|", vals);
            }

            //TODO: save for check
            string ts = DateTime.Now.Month.ToString() + DateTime.Now.Day.ToString() +"_" + DateTime.Now.Hour.ToString() + DateTime.Now.Minute.ToString() + DateTime.Now.Second.ToString() + "_" + DateTime.Now.Millisecond.ToString();
            this.dataProcessor.ExportDataSetToExcel("C:/01.MOH/05.DM", "ExtractMapModified_" + ts + ".xlsx");
        }
        #endregion
        #endregion



        //[TestMethod]
        public void CodedUITestMethod1()
        {
            //int i = 0;
            //DownloadClinics(null, null);
        }

        #region Additional test attributes

        // You can use the following additional attributes as you write your tests:

        ////Use TestInitialize to run code before running each test 
        //[TestInitialize()]
        //public void MyTestInitialize()
        //{        
        //    // To generate code for this test, select "Generate Code for Coded UI Test" from the shortcut menu and select one of the menu items.
        //}

        ////Use TestCleanup to run code after each test has run
        //[TestCleanup()]
        //public void MyTestCleanup()
        //{        
        //    // To generate code for this test, select "Generate Code for Coded UI Test" from the shortcut menu and select one of the menu items.
        //}

        #endregion

        /// <summary>
        ///Gets or sets the test context which provides
        ///information about and functionality for the current test run.
        ///</summary>
        //public TestContext TestContext
        //{
        //    get
        //    {
        //        return testContextInstance;
        //    }
        //    set
        //    {
        //        testContextInstance = value;
        //    }
        //}
        //private TestContext testContextInstance;


        private string host = "ond4c00727534.cihs.ad.gov.on.ca:8080";
        private string restMethod = "";

        private string endPoint = ""; //http://ond4c00727534.cihs.ad.gov.on.ca:8080/ihr/patient/get;
        public string BuildEndPoint(string host, string restMethod)
        {
            return @"http://" + host + "/" + restMethod;           
        }

        private string[] postDataMap = { "" };
        public string PostDataMap
        {
            set
            {
                postDataMap = value.Split('|');
            }
        }
        private string postData = "";

        private string method = "POST";
        private string contentType = "application/json";
        private string user = "dcadm1";
        private string psw = "dcadm1";

        private string hAcceptEncoding = "gzip,deflate";
        private string hLast = "Test";
        private bool hKeepAlive = true;
        private string hUserAgent = "Apache-HttpClient/4.1.1 (java 1.5)";
        private string hAuthorization = "Basic ZGNhZG0xOmRjYWRtMQ==";

        private string[] _ellementIndex = { "8", "2", "system" };
        public string EllementIndex
        {
            set
            {
                _ellementIndex = value.Split('|');
            }
            //get { return this._ellementIndex; }
        }

        private string _expectedValue = "urn:oid:2.16.840.1.113883.5.1";
        public string ExpectedValue
        {
            set { this._expectedValue = value; }
            //get { return this._expectedValue; }
        }

        private string mapRequest(string restMethod, string[] maps)
        {
            string reqBody = "";

            switch(restMethod){
                case "ihr/patient/get":
                    reqBody = requestGetPatient;
                    break;
                default:
                    throw new Exception("Rest method [" + restMethod + "] not implemented");                    
            }
            
            foreach (string map in maps)
            {
                string[] fieldMap = map.Split(';');
                reqBody = reqBody.Replace(fieldMap[0], fieldMap[1]);
            }
            return reqBody;
        }

        #region Request Tempaltes
        private string requestGetPatient = "[[\"100\", \"Patient/identifier\", [\"101\"]],"
                             + "[\"101\", \"Identifier\", {\"value\":\"!Identifier!\",\"system\":\"!System!\"}, {\"timestamp\": \"2014-07-31 10:21\"} ]]";
        private string requestDownloadClinics = "["
                                         +"   [\"100\", \"Clinic/identifier\", [\"101\"]],"
                                         +"   [\"101\", \"Identifier\", {\"value\":\"100510\",\"system\":\"Panorama\"} ],"
                                         +"   [\"310\",\"Coding\",{\"code\":\"pin\",\"display\":\"1234\"}]"
                                         +"]";


        #endregion Request Tempaltes
    }
}
