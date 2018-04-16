using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using Microsoft.VisualStudio.TestTools.LoadTesting;
using System.Net.Mail;
using System.IO;

namespace PanoramaPlagins.LT
{
    public class LTLogInfo : ILoadTestPlugin
    {
        LoadTest myLoadTest;

        public void Initialize(LoadTest loadTest)
        {
            myLoadTest = loadTest;
            myLoadTest.LoadTestFinished += new EventHandler(myLoadTest_LoadTestFinished);
            myLoadTest.LoadTestStarting += new EventHandler(myLoadTest_LoadTestStarted);
        }

        void myLoadTest_LoadTestFinished(object sender, EventArgs e)
        {
            string log = myLoadTest.Name + " has finished.";
            try
            {
                this.WriteToLog(log);
                // place custom code here
                MailAddress MyAddress = new MailAddress("v.malenkov@yahoo.com");
                MailMessage MyMail = new MailMessage(MyAddress, MyAddress);
                MyMail.Subject = "Load Test Finished -- Admin Email";
                MyMail.Body = log;

                SmtpClient MySmtpClient = new SmtpClient("localhost");
                MySmtpClient.Send(MyMail);
            }

            catch (SmtpException ex)
            {
                WriteToLog(ex.InnerException.Message + ".\r\nMake sure you have a valid SMTP.");
            }
        }

        void myLoadTest_LoadTestStarted(object sender, EventArgs e)
        {
            string log = myLoadTest.Name + " has started.";
            try
            {
                this.WriteToLog(log);
            }

            catch (SmtpException ex)
            {
                WriteToLog(ex.InnerException.Message + ".\r\nMake sure you have a valid SMTP.");
            }
        }

        private string _path;
        public string PATH
        {
            set
            {
                _path = value;
            }
        }

        private void WriteToLog(string log)
        {
            String path = @"C:\TEMP\VS\TestLog.txt";
            
            using (StreamWriter writer = new StreamWriter(path, true))
            {
                //foreach (String line in lines)
                //    writer.WriteLine(line);
                string msg = DateTime.Now.ToString("yyyy/MM/dd hh:mm:ss fff");
                msg += log;

                writer.WriteLine(msg);

            }          

        }
    }
}
