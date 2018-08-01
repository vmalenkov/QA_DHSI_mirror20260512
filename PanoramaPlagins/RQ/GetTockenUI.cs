using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using Microsoft.VisualStudio.TestTools.WebTesting;

using PanoramaPlagins.Common;
using System.Text.RegularExpressions;

namespace PanoramaPlagins.RQ
{
    public class GetTockenUI : WebTestRequestPlugin
    {
        private string _pluginNM = "GetTockenUI";
        public override void PreRequest(object sender, PreRequestEventArgs e)
        {
            if (_before) GetParamsDialog(e.WebTest);
            
        }

        public override void PostRequest(object sender, PostRequestEventArgs e)
        {
            if (_after) GetParamsDialog(e.WebTest);          
                
        }

        private void GetParamsDialog(WebTest wt)
        {
            if (!wt.Context["RQPluginExecuted"].ToString().Equals(_pluginNM))
            {
                wt.Context["RQPluginExecuted"]="GetTockenUI";

                using (TockenDialog dialog = new TockenDialog(wt.Context[_userParamNm].ToString()))
                {
                    System.Windows.Forms.DialogResult result = dialog.ShowDialog();
                    
                    if (new Regex("\\d{4}").IsMatch(dialog.PIN) & new Regex("\\d{6}").IsMatch(dialog.Tockencode))
                    {
                        wt.Context[_PINParamNm] = dialog.PIN;
                        wt.Context[_TockencodeParamNm] = dialog.Tockencode;
                        wt.Context[_PasscodeParamNm] = String.Concat(dialog.PIN, dialog.Tockencode);
                    }
                    else
                    {
                        wt.StopOnError = true;
                        Microsoft.VisualStudio.TestTools.UnitTesting.Assert.Fail(_pluginNM + ": Valid PIN and/or Tocken is required!");
                    }                   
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

        string _PINParamNm; //= "RRQuery.RemainderRecall#csv.DOBDateFrom";
        public string PINParamName
        {
            set
            {
                _PINParamNm = value;
            }

        }

        string _TockencodeParamNm; //= "RRQuery.RemainderRecall#csv.DOBDateFrom";
        public string TockencodeParamName
        {
            set
            {
                _TockencodeParamNm = value;
            }

        }

        string _PasscodeParamNm; //= "RRQuery.RemainderRecall#csv.DOBDateFrom";
        public string PasscodeParamNm
        {
            set
            {
                _PasscodeParamNm = value;
            }

        }

        string _userParamNm; //= "RRQuery.RemainderRecall#csv.DOBDateFrom";
        public string UserParamNm
        {
            set
            {
                _userParamNm = value;
            }

        } 

    }
}
