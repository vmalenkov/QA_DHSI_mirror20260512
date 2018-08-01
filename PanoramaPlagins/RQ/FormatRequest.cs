using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using Microsoft.VisualStudio.TestTools.WebTesting;

namespace PanoramaPlagins.RQ
{
    public class FormatRequest : WebTestRequestPlugin
    {
        public override void PostRequest(object sender, PostRequestEventArgs e)
        {
            //if (_before)
             
        }
        public override void PreRequest(object sender, PreRequestEventArgs e)
        {
            //if (_after)
            String addVal = e.WebTest.Context[_nm].ToString();
            if (addVal.Length > 0)
            {
                if (_action.ToUpper() == "APPEND")
                {
                    if (e.Request.ReportingName.Length>0)
                        e.Request.ReportingName = e.Request.ReportingName + addVal;
                }
                
            }
                //e.WebTest.Context[_nm] = Common.PerfUtil.FormatValue(e.WebTest.Context[_nm].ToString(), _type, ParsFormat(_format, e.WebTest));
        }

        string _nm; //= "RRQuery.RemainderRecall#csv.DOBDateFrom";
        public string Name
        {
            set
            {
                _nm = value;
            }

        }

        string _action; //= "yyyy/MM/dd";
        public string Action
        {
            set
            {
                _action = value;
            }

        }

        string _format; //= "yyyy/MM/dd";
        public string Format
        {
            set
            {
                _format = value;
            }

        }
    }
}
