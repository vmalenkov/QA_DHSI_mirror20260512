using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using Microsoft.VisualStudio.TestTools.WebTesting;
using System.Text.RegularExpressions;

//using HtmlAgilityPack;

namespace PanoramaPlagins.RQ
{
    public class ClientSchoolsExtract : WebTestRequestPlugin
    {

        public override void PostRequest(object sender, PostRequestEventArgs e)
        {
            string xmlString = "";
            string schoolList = "";

            if (_after)
            {
                if (_regex.Length < 1)
                {
                    throw new Exception("REGEX is mandatory");
                }

                string paramVal = "NA";

                string body = e.Response.BodyString;
                HtmlAgilityPack.HtmlDocument doc = new HtmlAgilityPack.HtmlDocument();
                doc.LoadHtml(body);

                if (_xpath.Length >0 & _idString.Length >0)
                {

                    

                    HtmlAgilityPack.HtmlNodeCollection xmlNodes = doc.DocumentNode.SelectNodes(_xpath);

                    if (xmlNodes != null)
                    {                   

                        foreach (HtmlAgilityPack.HtmlNode clentNode in xmlNodes)
                        {
                            if (clentNode.OuterHtml.IndexOf(_idString) > 0)
                            {
                                xmlString = clentNode.OuterHtml;
                                break;
                            }

                        }
                    }
                }
                else
                {
                    xmlString = doc.DocumentNode.OuterHtml;
                }

                paramVal = e.WebTest.Context[idparam_nm].ToString() + ",";

                if (xmlString.Length > 0)
                {
                    MatchCollection matches = Regex.Matches(xmlString, _regex);
                    /*
                    if (matches.Count > 0)
                    {
                        if (matches[0].Captures.Count > 0)
                        {
                            paramVal = matches[0].Captures[0].Value;
                        }
                    }
                    */
                    
                    foreach (Match match in matches)
                    {
                        foreach (Capture capture in match.Captures)
                        {
                            //if (capture.Value.Length > 0)
                            //{
                            //if (paramVal.Length > 0)
                            //{
                            //    paramVal += "=";
                            //}

                            schoolList += capture.Value + "|";
                            //}
                        }
                    }

                    if (schoolList.Length == 0)
                    {
                        schoolList = "NA";
                    }
                        
                }

                e.WebTest.Context[param_nm] = paramVal + schoolList;
            }
        }
        public override void PreRequest(object sender, PreRequestEventArgs e)
        {
            if (_before)
            {
                /*
                string paramVal = "";

                HtmlAgilityPack.HtmlDocument doc = new HtmlAgilityPack.HtmlDocument();
                doc.LoadHtml(e.WebTest.LastResponse.BodyString);

                HtmlAgilityPack.HtmlNodeCollection clientIds = doc.DocumentNode.SelectNodes(_xpath);

                if (clientIds != null)
                {
                    foreach (HtmlAgilityPack.HtmlNode clentNode in clientIds)
                    {
                        string clientID = clentNode.Attributes.AttributesWithName("value").First().Value;

                        if (paramVal.Length > 0)
                        {
                            paramVal += param_nm + "=";
                        }

                        paramVal += clientID + "&";
                    }

                    paramVal = paramVal.TrimEnd('&');
                }

                e.WebTest.Context[param_nm] = paramVal;
                */
               /*
                FormPostHttpBody requestBody = (FormPostHttpBody)e.Request.Body;

                //gotoPageText
                int index = -1;
                foreach (FormPostParameter param in requestBody.FormPostParameters)
                {
                    index++;
                    if (param.Name == "gotoPageText") break;
                }

                if (index == -1)
                {
                    e.WebTest.AddCommentToResult("Cannot find FormPostParameter[" + "]");
                    return;
                }

                HtmlAgilityPack.HtmlDocument doc = new HtmlAgilityPack.HtmlDocument();
                doc.LoadHtml(e.WebTest.LastResponse.BodyString);

                HtmlAgilityPack.HtmlNodeCollection clientIds = doc.DocumentNode.SelectNodes(".//*[@id='clientListing']/table/tr[3]/td/table/tbody/tr/td/input");

                foreach (HtmlAgilityPack.HtmlNode clentNode in clientIds)
                {
                    string clientID = clentNode.Attributes.AttributesWithName("value").First().Value;
                    requestBody.FormPostParameters.Insert(index, new FormPostParameter("clientSelected", clientID));
                }
                */
            }
            
        }

        /*** ***/
        string param_nm;
        public string ParamNM
        {
            get
            {
                return param_nm;
            }
            set
            {
                param_nm = value;
            }

        }

        string idparam_nm;
        public string IDParamNM
        {
            get
            {
                return idparam_nm;
            }
            set
            {
                idparam_nm = value;
            }

        }

        string _xpath; //.//*[@id='clientListing']/table/tr[3]/td/table/tbody/tr/td/input
        public string XPATH
        {
            set
            {
                _xpath = value;
            }

        }

        string _regex; //(?<=CODED_CONCEPT_ID\|)\d*(?=,)
        public string REGEX
        {
            set
            {
                _regex = value;
            }

        }

        string _idString; //(?<=CODED_CONCEPT_ID\|)\d*(?=,)
        public string IDSTRING
        {
            set
            {
                _idString = value;
            }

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

    }
}
