using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using Microsoft.VisualStudio.TestTools.WebTesting;

using System.Diagnostics;

namespace PanoramaPlagins.RQ
{
    public class GenerateClientUploadFile : WebTestRequestPlugin
    {
        public override void PostRequest(object sender, PostRequestEventArgs e)
        {
            if (_after)
            {
                if (generateClientUploadFile(e.WebTest) != 0)
                    throw new Exception("Error to generate Client Upload File");
            }
                       
        }
        public override void PreRequest(object sender, PreRequestEventArgs e)
        {
            if (_before)
            {
                if (generateClientUploadFile(e.WebTest) != 0)
                    throw new Exception("Error to generate Client Upload File");
            }
        }

        private int generateClientUploadFile(WebTest wt)
        {
            int exitCode = -1;
            Process proc = new Process();
            proc.StartInfo.FileName = wt.Context[this._javaPathParam].ToString(); // @"C:\Program Files\Java\jre6\bin\java.exe";
            proc.StartInfo.Arguments = "-jar " + wt.Context[this._clientGenPathParam].ToString(); // @"-jar C:\01.MOH\01.Tools\VS\ClientGeneratorDriver\bin\Debug\cgconsole.jar";
            proc.StartInfo.Arguments += " " + wt.Context[this._resultPathParam].ToString(); // "C:/TEMP/ClientGenerator/";

            string resultNameParam = wt.Context[this._resultNameParam].ToString();
            if (_TimestampFile)
            {

                resultNameParam += "_" + Common.PerfUtil.GetTimeStamp();
            }

            wt.Context["ClientsUploadFileNM"] = resultNameParam;

            //proc.StartInfo.Arguments += " " + wt.Context[this._resultNameParam].ToString(); // "V2_MassImms_Event5";
            proc.StartInfo.Arguments += " " + resultNameParam;
            
            
            
            proc.StartInfo.Arguments += " " + wt.Context[this._clientsNbParam].ToString(); // "1";
            proc.StartInfo.Arguments += " " + wt.Context[this._DOBParam].ToString(); // "2008-01-02";

            proc.StartInfo.Arguments += " \"" + wt.Context[this._SchoolBoard].ToString() + "\"";
            proc.StartInfo.Arguments += " \"" + wt.Context[this._SchoolNm].ToString() + "\"";

            proc.StartInfo.CreateNoWindow = true;
            proc.StartInfo.UseShellExecute = false;

            try
            {
                proc.Start();
                proc.WaitForExit();
                exitCode = proc.ExitCode;
            }
            catch (Exception ex)
            {
                throw ex;
            }
            finally
            {
                if (proc != null)
                    proc.Close();
            }
            return exitCode;
        }
       
        bool _before = false;        
        public bool BEFORE
        {
            set
            {
                _before = value;
            }

        }

        bool _after = false;
        public bool AFTER
        {
            set
            {
                _after = value;
            }

        }

        string _javaPathParam;
        public string JavaPathParam
        {
            set
            {
                _javaPathParam = value;
            }

        }

        string _clientGenPathParam;
        public string ClientGenPathParam
        {
            set
            {
                _clientGenPathParam = value;
            }

        }

        string _resultPathParam; 
        public string ResultPathParam{
            set
            {
                _resultPathParam = value;
            }

        }

        string _resultNameParam;
        public string ResultNameParam
        {
            set
            {
                _resultNameParam = value;
            }

        }

        string _clientsNbParam;
        public string ClientsNbParam
        {
            set
            {
                _clientsNbParam = value;
            }

        }

        string _DOBParam;
        public string DOBParam
        {
            set
            {
                _DOBParam = value;
            }
        }

        string _SchoolBoard;
        public string SchoolBoard
        {
            set
            {
                _SchoolBoard = value;
            }
        }

        string _SchoolNm;
        public string SchoolNm
        {
            set
            {
                _SchoolNm = value;
            }
        }

        bool _TimestampFile = false;
        public bool TimestampFile
        {
            set
            {
                _TimestampFile = value;
            }
        }

    }
}
