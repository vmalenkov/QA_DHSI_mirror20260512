using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using Microsoft.VisualStudio.TestTools.WebTesting;

namespace PanoramaPlagins.RQ
{
    public class ResolveSecurityQuestion : WebTestRequestPlugin
    {
        public override void PostRequest(object sender, PostRequestEventArgs e)
        {
            if (_before)
                Resolve(e.WebTest.Context);
                       
        }
        public override void PreRequest(object sender, PreRequestEventArgs e)
        {
           if(_after)
               Resolve(e.WebTest.Context);
        }
        private void Resolve(WebTestContext context)
        {
            if (!context.Keys.Contains(_contextParamFrom) || !context.Keys.Contains(_contextParamTo))
            {
                throw new Exception("ContextParamFrom and ContextParamTo are required");
            }

            string[] questionAnswers = context[_contextParamFrom].ToString().Split('|');
            foreach (string questionAnswer in questionAnswers)
            {
                string [] aQuestionAnswer = questionAnswer.Split('=');
                if (aQuestionAnswer.Length != 2)
                {
                    throw new Exception("Wrong QuestionAnswer format [" + questionAnswer + "]");
                }

                if(context[_contextParamTo].ToString().Contains(aQuestionAnswer[0]))
                {
                    context[_contextParamTo] = aQuestionAnswer[1];
                    break;
                }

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

        string _contextParamFrom ; //= "RRQuery.RemainderRecall#csv.DOBDateFrom";
        public string ContextParamFrom
        {
            set
            {
                _contextParamFrom = value;
            }

        }

        string _contextParamTo; //= "RRQuery.RemainderRecall#csv.DOBDateFrom";
        public string ContextParamTo
        {
            set
            {
                _contextParamTo = value;
            }

        }

    }
}
