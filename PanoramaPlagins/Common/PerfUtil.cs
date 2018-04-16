using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using Microsoft.VisualStudio.TestTools.WebTesting;
using System.IO;

namespace PanoramaPlagins.Common
{
    public class PerfUtil
    {
        public static string GetTimeStamp()
        {
            DateTime now = DateTime.Now;

            string nowY = now.Year.ToString();
            string nowM = now.Month.ToString().PadLeft(2, '0');
            string nowD = now.Day.ToString().PadLeft(2, '0');
            string nowHH = now.Hour.ToString().PadLeft(2, '0');
            string nowMin = now.Minute.ToString().PadLeft(2, '0');
            string nowSec = now.Second.ToString().PadLeft(2, '0');
            string nowMSec = now.Millisecond.ToString();

            return nowY + nowM + nowD + nowHH + nowMin + nowSec + nowMSec;
        }

        public static string FormatValue(string sParam, string type, string format)
        {
            //string sParam = e.WebTest.Context[_nm].ToString();

            if (type.ToUpper() == "DATE")
            {
                DateTime dParam = DateTime.Now;

                if (sParam.ToUpper() != "!CURRENTDATE!")
                {
                    dParam = DateTime.Parse(sParam);
                    //sParam = DateTime.Now.ToShortDateString();                    
                }

                if (format.StartsWith("+") | format.StartsWith("-"))
                {
                    sParam = dParam.AddDays(double.Parse(format)).ToString();
                }
                else
                {
                    sParam = dParam.ToString(format);
                }
                
            }
            else if (type.ToUpper() == "NUMBER")
            {
                char action = format.ToCharArray()[0];
                int encriment = int.Parse(format.TrimStart(action));
                
                if (action == '+')
                {
                    sParam = (int.Parse(sParam) + encriment).ToString();
                }
                else if (action == '-')
                {
                    sParam = Math.Abs((int.Parse(sParam) - encriment)).ToString();
                }

            }
            else if (type.ToUpper() == "STRING")
            {
                char action = format.ToCharArray()[0];
                format = format.TrimStart(action);

                switch (action)
                {
                    case '+':
                        sParam = format.Replace("|", "");
                        break;
                    case '-':
                        sParam = sParam.Replace(format, "");
                        break;
                    default:
                        throw new Exception("Action [" + action + "] not implemented");
                }
                //if (action == '+')
                //{
                //    sParam = format.Replace("|", "");
                //}

            }

            return sParam;           
        }

        private static string _logpath = @"C:\TEMP\VS\ReqPendingPick.txt";
        public static string LogPath
        {
            set
            {
                _logpath = value;
            }
            get
            {
                return _logpath;
            }
        }

        public static void WriteToLog(string log)
        {
            System.Threading.Mutex m = new System.Threading.Mutex(false, "MyMutex");

            m.WaitOne();
            using (StreamWriter writer = new StreamWriter(_logpath, true))
            {
                //foreach (String line in lines)
                //    writer.WriteLine(line);
                string msg = DateTime.Now.ToString("yyyy/MM/dd hh:mm:ss fff");
                msg += log;

                writer.WriteLine(msg);

                //writer.WriteLineAsync(msg);
                writer.Close();
            }
            m.ReleaseMutex();
        }

        private static object syncObj = new Object();
        private static TextWriter writer = null;
        public static void writeToFile(String filePath, String results, String fileHeader)
        {
            if (!File.Exists(filePath))
            {
                results = fileHeader + Environment.NewLine + results;
            }

            //results += Environment.NewLine;

            //FileStream fs = null;
            //BinaryWriter bw = null;
            lock (syncObj)
            {

                try
                {

                    //fs = File.Open(filePath, FileMode.Append, FileAccess.Write, FileShare.Write);//("C:\\TEMP\\result.csv", 2048, FileOptions.None);
                    //bw = new BinaryWriter(fs);

                    ////string s = "this is a test";

                    //ASCIIEncoding asen = new ASCIIEncoding();
                    //byte[] ba = asen.GetBytes(results);

                    //bw.Write(ba);

                    writer = TextWriter.Synchronized(File.AppendText(filePath));
                    writer.WriteLine(results);
                    writer.Flush();

                }
                catch (Exception ex)
                {
                    throw ex;
                }
                finally
                {
                    //bw.Close();
                    //fs.Close();
                    writer.Close();
                }
            }
        }
    }
}
