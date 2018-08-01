using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using Microsoft.VisualStudio.TestTools.WebTesting;
using Microsoft.VisualStudio.TestTools.LoadTesting;
using System.ComponentModel;
using System.Net;
using System.Net.Security;
using System.Security.Cryptography.X509Certificates;

namespace Plugins
{
    public class DisableParseDependentRequests : WebTestPlugin
    {
        [DisplayName("Disable ParseDependentRequests")]
        [Description("Disable ParseDependentRequests to each request")]
        public override void PreRequest(object sender, PreRequestEventArgs e)
        {
            if (e.WebTest.Context.Keys.Contains("DisableParseDependentRequests"))
            {
                _disable = (String.Compare(e.WebTest.Context["DisableParseDependentRequests"].ToString(), "true", true) == 0 ? true:false) ;
            }

            if (_disable) { 
                e.Request.ParseDependentRequests = false;
            }
        }

        bool _disable = false;
        //public bool DISABLE
        //{
        //    set
        //    {
        //        _disable = value;
        //    }

       // }

    }
}

