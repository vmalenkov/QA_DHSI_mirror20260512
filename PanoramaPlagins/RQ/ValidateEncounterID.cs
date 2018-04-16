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
    public class ValidateEncounterID : RRComTemplateBasePlugin //WebTestRequestPlugin
    {
        public override void PostRequest(object sender, PostRequestEventArgs e)
        {
            //String pCohortName = e.WebTest.Context["RR_Clients.RR_Clients#csv.Cohort ID"].ToString();
            //String pClientID = e.WebTest.Context["RR_Clients.RR_Clients#csv.Subject ID"].ToString();
            //String pFirstNM = e.WebTest.Context["RR_Clients.RR_Clients#csv.First Name"].ToString();
            //String pLastNM = e.WebTest.Context["RR_Clients.RR_Clients#csv.Last Name"].ToString();
            //String result = pCohortName + "," + pClientID + "," + pFirstNM + ", " + pLastNM + ",";
            

            //DocUID
            String pEncounterId = e.WebTest.Context["EncounterId"].ToString();
            String result = this.GetClientInfo(e);

            if (pEncounterId.Equals("NA"))
            {
                result += "ENCMISSING\n";                
            }
            else
            {
                result += "ENCFOUND\n";
            }

            try
            {
                /*
                FileStream fs = File.Open("C:\\TEMP\\result.csv", FileMode.Append, FileAccess.Write, FileShare.Write);//("C:\\TEMP\\result.csv", 2048, FileOptions.None);
                BinaryWriter bw = new BinaryWriter(fs);

                //string s = "this is a test";

                ASCIIEncoding asen = new ASCIIEncoding();
                byte[] ba = asen.GetBytes(result);

                bw.Write(ba);

                bw.Close();
                fs.Close();
                */
                this.SaveResults(e.WebTest.Context["ENV.ENV#csv.LOGPATH"].ToString(), result);
            }
            catch (Exception ex)
            {
                Console.Write(ex.Message);
                Console.ReadKey(true);
            }
        }

        public override void PreRequest(object sender, PreRequestEventArgs e)
        { }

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
