using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using Microsoft.VisualStudio.TestTools.WebTesting;

namespace WebPerfPlagin
{
    public class MyWebTestPlugin : WebTestPlugin
    {
        private System.Collections.ArrayList _WebTableRows = new System.Collections.ArrayList();

        // start counting iterations at 1 not 0
        // so that the iteration number we give matches the run number
        static int testIterationNumber = 1;

        string nm;
        public string Nm{
            get
            {
                return nm;
            }
            set
            {
                nm = value;
            }

        }

        public override void PreWebTest(object sender, PreWebTestEventArgs e)
        {
            e.WebTest.Context["TestIterationNumber"] = testIterationNumber;
            testIterationNumber++;
            e.WebTest.AddCommentToResult("[MyWebTestPlugin.PreWebTest] Test Started");
            e.WebTest.AddCommentToResult("[User Name] " + e.WebTest.UserName);
            e.WebTest.AddCommentToResult("[PSW] " + e.WebTest.Password);

            for (int i = 0; i < 11; i++)
            {
                _WebTableRows.Add(new String [3] {"QA_"+ i.ToString(),"USER","PSW"});
            }

        }
        public override void PostWebTest(object sender, PostWebTestEventArgs e)
        {
            e.WebTest.AddCommentToResult("[MyWebTestPlugin.PostWebTest] Test Ended");

            //testContextInstance.WriteLine(string s);
        }

        public String[] GetRow(int rowIndex)
        {
            return (String[]) this._WebTableRows[rowIndex];
        }

    }
}
