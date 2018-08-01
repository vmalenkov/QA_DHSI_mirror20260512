using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using Microsoft.VisualStudio.TestTools.WebTesting;

using System.Text.RegularExpressions;

namespace Plugins
{
    public class ExtractHeader : WebTestRequestPlugin
    {
        public override void PostRequest(object sender, PostRequestEventArgs e)
        {
            string regexFilter = _regex; // "(?<=%2f\(S\().*?(?=\))"
            string body = e.Response.Headers.ToString();
            if (body.Length > 0)
            {
                MatchCollection matches = Regex.Matches(body, regexFilter);//, RegexOptions.Multiline);
                foreach (Match match in matches)
                {
                    foreach (Capture capture in match.Captures)
                    {
                        e.WebTest.Context[_contextParam] = capture.Value;
                        return;
                    }
                }

            }  
            //String contextPara = e.WebTest.Context[_contextParam].ToString().Trim();
            //e.WebTest.Context[_contextParam] = e.WebTest.Context[_contextParam].ToString().Trim();
                      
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
