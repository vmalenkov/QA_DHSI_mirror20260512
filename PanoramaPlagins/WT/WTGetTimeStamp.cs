using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using Microsoft.VisualStudio.TestTools.WebTesting;

namespace PanoramaPlagins.WT
{
    public class WTGetTimeStamp : WebTestPlugin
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

            e.WebTest.Context["TIMESTAMP"] = Common.PerfUtil.GetTimeStamp();
            
        }
        public override void PostWebTest(object sender, PostWebTestEventArgs e)
        { }
    }
}
