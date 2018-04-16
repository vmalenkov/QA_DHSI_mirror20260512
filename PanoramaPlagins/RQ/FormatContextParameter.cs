using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using Microsoft.VisualStudio.TestTools.WebTesting;

namespace PanoramaPlagins.RQ
{
    public class FormatContextParameter : WebTestRequestPlugin
    {
        public override void PostRequest(object sender, PostRequestEventArgs e)
        {
            if (_before)
                e.WebTest.Context[_nm] = Common.PerfUtil.FormatValue(e.WebTest.Context[_nm].ToString(), _type, ParsFormat(_format, e.WebTest));
                       
        }
        public override void PreRequest(object sender, PreRequestEventArgs e)
        {
           if(_after)
               e.WebTest.Context[_nm] = Common.PerfUtil.FormatValue(e.WebTest.Context[_nm].ToString(), _type, ParsFormat(_format, e.WebTest));
        }
        private string ParsFormat(string format, WebTest wt)
        {
            string action = "";
            if (format.StartsWith("+") | format.StartsWith("-"))
            {
                action = format.ToCharArray()[0].ToString();
                format = format.TrimStart(action.ToCharArray());
            }

            string[] formatsFields = format.Split('|');

            for (int i = 0; i < formatsFields.Length; i++)
            {
                string[] formats = formatsFields[i].Split('=');
                if (formats[0].ToUpper() == "CONTEXT")
                {
                    format = wt.Context[formats[1]].ToString();
                    formatsFields[i] = format;
                }
            }

            format = String.Join("|", formatsFields);


           // string[] formats = format.Split('=');
           // if (formats[0].ToUpper() == "CONTEXT")
           // {
           //     format = wt.Context[formats[1]].ToString();
           // }

            return action + format;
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
