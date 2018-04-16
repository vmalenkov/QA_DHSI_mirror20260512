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
    public class RqInventoryProvider : WebTestRequestPlugin
    {
        public override void PostRequest(object sender, PostRequestEventArgs e)
        {
            if (_after)
            {
                //writeLog(e.WebTest);
                
            }
                       
        }
        public override void PreRequest(object sender, PreRequestEventArgs e)
        {
            if (_before)
            {
                writeLog(e.WebTest);
            }
        }

        protected void writeLog(WebTest wt)
        {
            string resultName = "";
            if(wt.Context.Keys.Contains(this._resultNameParam)){
                resultName = wt.Context[this._resultNameParam].ToString();
            }
            

            PerfUtil.writeToFile(wt.Context[this._resultPathParam].ToString()
                                 + resultName,
                                 wt.Context[this._paramName].ToString(),
                                 this._headers);
        }
       
        protected bool _before = false;        
        public bool BEFORE
        {
            set
            {
                _before = value;
            }

        }

        protected bool _after = false;
        public bool AFTER
        {
            set
            {
                _after = value;
            }

        }

        protected string _resultPathParam; 
        public string ResultPathParam{
            set
            {
                _resultPathParam = value;
            }

        }

        protected string _resultNameParam;
        public string ResultNameParam
        {
            set
            {
                _resultNameParam = value;
            }

        }

        protected string _paramName;
        public string ParamName
        {
            set
            {
                _paramName = value;
            }

        }

        protected string _headers;
        public string Headers
        {
            set
            {
                _headers = value;
            }
        }
    }
}
