using Microsoft.VisualStudio.TestTools.WebTesting;

using System.Text.RegularExpressions;

namespace Plugins.RequestPlugins
{
    public class GetOrgValue : WebTestRequestPlugin
    {
        public override void PostRequest(object sender, PostRequestEventArgs e)
        {
            //string regexFilter = _regex; // "(?<=%2f\(S\().*?(?=\))"
            string regexFilterOrg = "(?<=value=\")(\\d+)(?=\" selected=\"selected\">" + e.WebTest.Context[_contextParam] +")";
            string body = e.Response.BodyString;

            if (body.Length > 0)
            {
                MatchCollection matches = Regex.Matches(body, regexFilterOrg);
                foreach (Match match in matches)
                {
                    foreach (Capture capture in match.Captures)
                    {
                        e.WebTest.Context["Org"] = capture.Value;
                        return;
                    }
                }
                
                if(e.WebTest.Context["Org"].Equals(""))
                {
                    string regexFilterOrg2 = "(?<=value=\")(\\d+)(?=\">" + e.WebTest.Context[_contextParam] + ")";
                    MatchCollection matchesOrg2 = Regex.Matches(body, regexFilterOrg2);
                    foreach (Match match in matchesOrg2)
                    {
                        foreach (Capture capture in match.Captures)
                        {
                            e.WebTest.Context["Org"] = capture.Value;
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
