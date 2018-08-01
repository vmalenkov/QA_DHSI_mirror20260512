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
    public class Addcookie : WebTestPlugin
    {
        [DisplayName("Add Cookie")]
        [Description("Add Cookie to each request")]
        public override void PreRequestDataBinding(object sender, PreRequestDataBindingEventArgs e)
        {
            if(e.WebTest.Context.Keys.Contains("sid")) e.Request.Headers.Add("Cookie", "this.sid=" + e.WebTest.Context["sid"].ToString());
            if (e.WebTest.Context.Keys.Contains("LtpaToken2")) e.Request.Headers.Add("Cookie", "LtpaToken2=" + e.WebTest.Context["LtpaToken2"].ToString());
        }

    }
}

