using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using Microsoft.VisualStudio.TestTools.WebTesting;

using System.Text.RegularExpressions;

namespace PanoramaPlagins.RQ
{
    public class ClearContextParameters : WebTestRequestPlugin
    {
        public override void PostRequest(object sender, PostRequestEventArgs e)
        {
            string body = e.Response.BodyString;
            e.WebTest.Context["ReportGenerated"] = "";
            //e.WebTest.Context["IterationCount"] = Convert.ToInt16(e.WebTest.Context["IterationCount"]) + 1;
               
        }
      // public int CurrentIterationNumber { get; }
        
    }
}
