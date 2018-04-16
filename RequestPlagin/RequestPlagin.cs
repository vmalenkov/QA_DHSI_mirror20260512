using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using System.Windows.Forms;
using Microsoft.VisualStudio.TestTools.WebTesting;

namespace RequestPlagin
{
    public class MyRequestPlagin : WebTestRequestPlugin
    {
        string param_nm;
        public string ParamNM
        {
            get
            {
                return param_nm;
            }
            set
            {
                param_nm = value;
            }

        }
        public override void PostRequest(object sender, PostRequestEventArgs e)
        {
            String keys = "";
            //MessageBox.Show(e.WebTest.Context.AgentName);
            foreach (String key in e.WebTest.Context.Keys)
            {
                keys += key + ";";
            }
            e.WebTest.AddCommentToResult("Context Keys [" + keys + "]");
            PrintContextParam(e.WebTest);
        }
        public override void PreRequest(object sender, PreRequestEventArgs e)
        {
            //MessageBox.Show(e.Request.Url);
            //e.WebTest.AddCommentToResult(e.Request.Url);
            //e.WebTest.AddCommentToResult("Parameter [" + param_nm + "]" + e.WebTest.Context[param_nm].ToString());
            PrintContextParam(e.WebTest);
        }

        private void PrintContextParam(WebTest test)
        {
            if (test.Context.Keys.Contains(param_nm))
            {
                test.AddCommentToResult("Parameter [" + param_nm + "]" + test.Context[param_nm].ToString());
            }
            else
            {
                test.AddCommentToResult("Parameter [" + param_nm + "] Not Found");
            }
        }
    }
}
