using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using Microsoft.VisualStudio.TestTools.WebTesting;

namespace PanoramaPlagins.RQ
{
    public class WTFormatContextParameter : WebTestPlugin
    {
        public override void PreWebTest(object sender, PreWebTestEventArgs e)
        {
            if (_before)
                e.WebTest.Context[_nm] = Common.PerfUtil.FormatValue(e.WebTest.Context[_nm].ToString(), _type, ParsFormat(_format,e.WebTest));
        }

        public override void PostWebTest(object sender, PostWebTestEventArgs e)
        {
            if (_after)
                e.WebTest.Context[_nm] = Common.PerfUtil.FormatValue(e.WebTest.Context[_nm].ToString(), _type, ParsFormat(_format, e.WebTest));
                       
        }

        private string ParsFormat(string format, WebTest wt)
        {
            string[] formats = format.Split('=');
            if (formats[0].ToUpper() == "CONTEXT")
            {
                return wt.Context[formats[1]].ToString();
            }

            return format;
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

        string _nm ; //= "RRQuery.RemainderRecall#csv.DOBDateFrom";
        public string Name
        {
            set
            {
                _nm = value;
            }

        }

        string _type; // = "date";
        public string Type
        {
            set
            {
                _type = value;
            }

        }

        string _format ; //= "yyyy/MM/dd";
        public string Format
        {
            set
            {
                _format = value;
            }

        }

    }
}
