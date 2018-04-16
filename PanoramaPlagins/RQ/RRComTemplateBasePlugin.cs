using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using Microsoft.VisualStudio.TestTools.WebTesting;

using System.Text.RegularExpressions;

using System.IO;

using iTextSharp.text.pdf;
using iTextSharp.text.pdf.parser;

namespace PanoramaPlagins.RQ
{
    public class RRComTemplateBasePlugin : WebTestRequestPlugin
    {
        protected String GetClientInfo(PostRequestEventArgs e)
        {
            String pCohortName = e.WebTest.Context["RR_Clients.RR_Clients#csv.Cohort ID"].ToString();
            String pClientID = e.WebTest.Context["RR_Clients.RR_Clients#csv.Subject ID"].ToString();
            String pFirstNM = e.WebTest.Context["RR_Clients.RR_Clients#csv.First Name"].ToString();
            String pLastNM = e.WebTest.Context["RR_Clients.RR_Clients#csv.Last Name"].ToString();
            return pCohortName + "," + pClientID + "," + pFirstNM + "," + pLastNM + ",";
        }

        protected void SaveResults(String filePath, String results)
        {
            if (!File.Exists(filePath))
            {
                results = this.GetFileHeader() + results;
            }

            FileStream fs = File.Open(filePath, FileMode.Append, FileAccess.Write, FileShare.Write);//("C:\\TEMP\\result.csv", 2048, FileOptions.None);
            BinaryWriter bw = new BinaryWriter(fs);

            //string s = "this is a test";

            ASCIIEncoding asen = new ASCIIEncoding();
            byte[] ba = asen.GetBytes(results);

            bw.Write(ba);

            bw.Close();
            fs.Close();            
        }

        private String GetFileHeader()
        {
            return "Cohort ID,Subject ID,First Name,Last Name,Result\n";
        }

        private string _regex; 
        public string REGEX
        {
            set
            {
                _regex = value;
            }

        }

        private string _contextParam;
        public string CONTEXT_PARAM
        {
            set
            {
                _contextParam = value;
            }

        }
    }
}
