using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using Microsoft.VisualStudio.TestTools.WebTesting;

using System.Diagnostics;
using PanoramaPlagins.Common;

namespace PanoramaPlagins.RQ
{
    public class RQWriteLog_EventID : RQWriteLog
    {
        public override void PostRequest(object sender, PostRequestEventArgs e)
        {
            if (_before){
                writeLog(e.WebTest);
            }
                       
        }
        public override void PreRequest(object sender, PreRequestEventArgs e)
        {
            if (_after)
            {
                writeLog(e.WebTest);
            }
        }

        private new void writeLog(WebTest wt)
        {
            if (wt.Context["EventClients"].ToString().Equals(wt.Context["MassImmsEvent.MassImmsEvent#csv.TotalClients"].ToString()))
            {
                base.writeLog(wt);
            }
        }
       
        
    }
}
