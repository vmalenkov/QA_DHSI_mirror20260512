using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using Microsoft.VisualStudio.TestTools.WebTesting;

namespace PanoramaPlagins.RQ
{
    public class CopyContextParameter : WebTestRequestPlugin
    {
        public override void PostRequest(object sender, PostRequestEventArgs e)
        {
            if (_after)
                Copy(e.WebTest.Context);
                       
        }
        public override void PreRequest(object sender, PreRequestEventArgs e)
        {
            if (_before)
               Copy(e.WebTest.Context);
        }
        private void Copy(WebTestContext context)
        {
            string contextParamFrom = context[_contextParamFrom].ToString();

            if (context.ContainsKey(contextParamFrom))
            {
                contextParamFrom = context[contextParamFrom].ToString();
            }

            context[_contextParamTo] = contextParamFrom;
        }

        bool _before = false;
        
        public bool BEFORE
        {
            set
            {
                _before = value;
            }

        }

        bool _after = false;
        public bool AFTER
        {
            set
            {
                _after = value;
            }

        }

        string _contextParamFrom ; //= "RRQuery.RemainderRecall#csv.DOBDateFrom";
        public string ContextParamFrom
        {
            set
            {
                _contextParamFrom = value;
            }

        }

        string _contextParamTo; //= "RRQuery.RemainderRecall#csv.DOBDateFrom";
        public string ContextParamTo
        {
            set
            {
                _contextParamTo = value;
            }

        }

    }
}
