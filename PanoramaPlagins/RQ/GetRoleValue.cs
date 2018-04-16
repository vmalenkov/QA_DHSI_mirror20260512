using Microsoft.VisualStudio.TestTools.WebTesting;

using System.Text.RegularExpressions;

namespace Plugins.RequestPlugins
{
    public class GetRoleValue : WebTestRequestPlugin
    {
        public override void PostRequest(object sender, PostRequestEventArgs e)
        {
            //string regexFilter = _regex; // "(?<=%2f\(S\().*?(?=\))"
            string regexFilterRole = "(?<=value=\")(\\d+)(?=\" selected=\"selected\">" + e.WebTest.Context[_contextParam] + ")";
            string body = e.Response.BodyString;

            if (body.Length > 0)
            {
                MatchCollection matchesRole = Regex.Matches(body, regexFilterRole);
                foreach (Match match in matchesRole)
                {
                    foreach (Capture capture in match.Captures)
                    {
                        e.WebTest.Context["Role"] = capture.Value;
                        return;
                    }
                }

                if (e.WebTest.Context["Role"].Equals(""))
                {
                    string regexFilterRole2 = "(?<=value=\")(\\d+)(?=\">" + e.WebTest.Context[_contextParam] + ")";
                    MatchCollection matchesRole2 = Regex.Matches(body, regexFilterRole2);
                    foreach (Match match in matchesRole2)
                    {
                        foreach (Capture capture in match.Captures)
                        {
                            e.WebTest.Context["Role"] = capture.Value;
                            return;
                        }
                    }
                } 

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

        public override void PreRequest(object sender, PreRequestEventArgs e)
        { }
       
    }
}
