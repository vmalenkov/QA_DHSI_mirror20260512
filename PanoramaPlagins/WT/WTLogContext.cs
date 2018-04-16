using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using Microsoft.VisualStudio.TestTools.WebTesting;
using System.IO;

namespace PanoramaPlagins.WT
{
    public class WTLogContext : WebTestPlugin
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
            //  if (Common.PerfUtil.LogPath == null)
            //  {
            //      if (e.WebTest.Context.ContainsKey(_path))
            //      {
            //Common.PerfUtil.LogPath = e.WebTest.Context[_path].ToString();
            Common.PerfUtil.LogPath = this._path;
          //      }
          //  }

            //using (StreamWriter writer = new StreamWriter(_path, true))
            //    {
            //foreach (String line in lines)
            //    writer.WriteLine(line);
            string msg = ";" + e.WebTest.Name;
                    msg += ";Object ID[" + e.WebTest.GetHashCode().ToString() + "];";
                    
            foreach (String name in _contextParamNm)
            {
                //msg += name + "=" + e.WebTest.Context[name]+ ";";
                msg += e.WebTest.Context[name] + ";";
            }
                    //writer.WriteLine(msg);
                    Common.PerfUtil.WriteToLog(msg);

            //    }
            //}

        }

        private string _path = @"C:\TEMP\VS\TestLog.txt";
        public string PATH
        {
            set
            {
                _path = value;
            }
        }

        private string [] _contextParamNm;
        public string ContextParamNm
        {
            set
            {
                _contextParamNm = value.Split('|');
            }
        }
    }
}
