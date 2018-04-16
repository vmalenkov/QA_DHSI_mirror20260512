using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using Microsoft.VisualStudio.TestTools.WebTesting;

using System.Text.RegularExpressions;
using System.Xml;
using System.IO;

using HtmlAgilityPack;

namespace PanoramaPlagins.RQ
{
    public class ReadResponceByXPathMap : WebTestRequestPlugin
    {
        public override void PostRequest(object sender, PostRequestEventArgs e)
        {
            if (_after)
            {
                //load responce to XML Doc
                HtmlAgilityPack.HtmlDocument doc = new HtmlAgilityPack.HtmlDocument();
                string val = "";

                try
                {
                   doc.LoadHtml(e.Response.BodyString);

                    
                    int i = 0;
                    string xPath = "//div[@id='clientMemberListDiv']//table[2]/tbody/tr/td[1]";

                    HtmlNodeCollection nodes = doc.DocumentNode.SelectNodes(xPath);
                    foreach (HtmlNode node in nodes)
                    {
                        val = node.Attributes["value"].Value;
                    }
                }
                catch (Exception ex)
                {
                    e.WebTest.Context[_contextParam] = ex.Message;
                }
               
                //load map from xls to datatable

                //go throu map and extract values to datatable

                //read Json extract to datatable
            }

            /*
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
            */
        }


        public override void PreRequest(object sender, PreRequestEventArgs e)
        {
            if (_before) { }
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
