using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using Microsoft.VisualStudio.TestTools.WebTesting;

namespace PanoramaPlagins.RQ
{
    public class RqGetTimeStamp : WebTestRequestPlugin
    {
        public override void PreRequest(object sender, PreRequestEventArgs e)
        {
            e.WebTest.Context["TIMESTAMP"] = Common.PerfUtil.GetTimeStamp();
        }

        public override void PostRequest(object sender, PostRequestEventArgs e)
        { }
        
    }
}
