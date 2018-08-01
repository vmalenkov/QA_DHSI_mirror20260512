using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using Microsoft.VisualStudio.TestTools.WebTesting;

using System.Text.RegularExpressions;
using Newtonsoft.Json.Linq;

namespace PanoramaPlagins.RQ
{
    public class ReadResponceJSON : WebTestRequestPlugin
    {
        public override void PostRequest(object sender, PostRequestEventArgs e)
        {
            string body = e.Response.BodyString;

            

            if (body.Length > 0)
            {
                JArray jArray = Common.JsonUtil.ParseJasonFromString(body);
                
                List<string> res = Common.JsonUtil.GetJasonValues(jArray, _jPath);

                if (_contextParamTokenCount != null)
                {
                    if (_contextParamTokenCount.Length > 0)
                    {
                        e.WebTest.Context[_contextParamTokenCount] = res.Count.ToString();
                    }
                }
                

                if (res.Count > 0)
                {
                    if (this._valIndex.Equals("!ALL!", StringComparison.InvariantCultureIgnoreCase))
                    {
                        for (int i = 0; i < res.Count; i++)
                        {
                            e.WebTest.Context[_contextParam + (i+1).ToString()] = res[i];
                        }

                    }
                    else
                    {
                        if (this._valIndex.Equals("!RANDOM!", StringComparison.InvariantCultureIgnoreCase))
                        {
                            Random rnd = new Random();
                            this._valIndexInt = rnd.Next(res.Count - 1);
                        }
                        else
                        {
                            if (!Int32.TryParse(_valIndex, out _valIndexInt))
                            {
                                throw new Exception("ValueIndex Parameter [" + _valIndex + "] cannot be converted to Int32");
                            }
                        }

                        e.WebTest.Context[_contextParam] = res[_valIndexInt];
                    }
                }
            }     
        }


        public override void PreRequest(object sender, PreRequestEventArgs e)
        { }

        string _jPath = "Clinic/identifier|Identifier/value";
        public string JPath
        {
            set
            {
                _jPath = value;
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

        string _contextParamTokenCount;
        public string CONTEXT_PARAM_TOKENCOUNT
        {
            set
            {
                _contextParamTokenCount = value;
            }

        }

        int _valIndexInt = 0;
        string _valIndex;
        public string ValueIndex
        {
            set
            {
                _valIndex = value;
            }

        }
    }
}
