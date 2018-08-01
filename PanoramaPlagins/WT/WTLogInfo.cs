using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using Microsoft.VisualStudio.TestTools.WebTesting;
using System.IO;

using PanoramaPlagins.Common;

namespace PanoramaPlagins.WT
{
    public class WTLogInfo : WebTestPlugin
    {
        public override void PreWebTest(object sender, PreWebTestEventArgs e)
        {
            //LOGLEVEL
            if (e.WebTest.Context.ContainsKey("ENV.ENV#csv.LOGLEVEL"))
            {
                this._loglevel = int.Parse(e.WebTest.Context["ENV.ENV#csv.LOGLEVEL"].ToString());
            }
            

            if (PerfUtil.LogPath == null)
            {
                if (e.WebTest.Context.ContainsKey(_path))
                {
                    PerfUtil.LogPath = e.WebTest.Context[_path].ToString();
                }
            }

            if (_loglevel == 0) return;

            string msg = ": Test [" + e.WebTest.Name + "]";
            msg += ": Object ID [" + e.WebTest.GetHashCode().ToString() + "]";
            msg += " has started.";

            //this.WriteToLog(msg);
            PerfUtil.WriteToLog(msg);
        }
        public override void PostWebTest(object sender, PostWebTestEventArgs e)
        {
            if (PerfUtil.LogPath == null)
            {
                if (e.WebTest.Context.ContainsKey(_path))
                {
                    PerfUtil.LogPath = e.WebTest.Context[_path].ToString();
                }
            }

            if (_loglevel == 0) return;

            string msg = ": Test [" + e.WebTest.Name + "]";
            msg += ": Object ID [" + e.WebTest.GetHashCode().ToString() + "]";
            msg += " has finished.";

            //this.WriteToLog(msg);
            PerfUtil.WriteToLog(msg);
            
        }

        private string _path = @"C:\TEMP\VS\TestLog.txt";
        public string PATH
        {
            set
            {
                _path = value;
            }
        }

        private int _loglevel = 0;
        public int LogLevel
        {
            set
            {
                _loglevel = value;
            }
        }

        /*
        private void WriteToLog(string log)
        {
            using (StreamWriter writer = new StreamWriter(_path, true))
            {
                //foreach (String line in lines)
                //    writer.WriteLine(line);
                string msg = DateTime.Now.ToString("yyyy/MM/dd hh:mm:ss fff");
                msg += log;

                writer.WriteLine(msg);

            }

        }
        */
    }
}
