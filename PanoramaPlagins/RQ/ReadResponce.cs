using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using Microsoft.VisualStudio.TestTools.WebTesting;

using System.Text.RegularExpressions;

namespace PanoramaPlagins.RQ
{
    public class ReadResponce : WebTestRequestPlugin
    {
        public override void PostRequest(object sender, PostRequestEventArgs e)
        {
            string regexFilter = _regex; // "(?<=%2f\(S\().*?(?=\))"
            string body = e.Response.BodyString;

            if (body.Length > 0)
            {
                MatchCollection matches = Regex.Matches(body, regexFilter);
                foreach (Match match in matches)
                {
                    foreach (Capture capture in match.Captures)
                    {
                        e.WebTest.Context[_contextParam] = capture.Value;
                        return;
                    }
                }
               
            }     
        }


        public override void PreRequest(object sender, PreRequestEventArgs e)
        { }

        string _regex; 
        public string REGEX
        {
            set
            {
                _regex = value;
            }

        }

        string _contextParam;
        public string CONTEXT_PARAM
        {
            set
            {
                _contextParam = value;
            }

        }
    }
}
