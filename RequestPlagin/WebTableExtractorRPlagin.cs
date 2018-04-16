using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using Microsoft.VisualStudio.TestTools.WebTesting;
using System.Windows.Forms;


namespace RequestPlagin
{
    public class WebTableExtractorRPlagin : WebTestRequestPlugin
    {
        public static System.Collections.ArrayList _wtHeaders = new System.Collections.ArrayList();
        public static System.Collections.ArrayList _wtRows = new System.Collections.ArrayList();

    
         public override void PostRequest(object sender, PostRequestEventArgs e)
        {
            String keys = "";
            System.Xml.XmlDocument xml = new System.Xml.XmlDocument();

            xml.LoadXml("<root>" + e.WebTest.Context["wtXML"].ToString() + "</root>");

            System.Xml.XmlNodeList headers = xml.SelectNodes("//thead/tr/th");
            e.WebTest.AddCommentToResult("Headers Count:" + headers.Count);

            string headerslist = "";
             
             foreach (System.Xml.XmlNode thNode in headers){
                 System.Xml.XmlNode aNode = thNode.SelectSingleNode("/a");
                 if (aNode != null)
                 {
                     headerslist += aNode.InnerText + ";";
                 }
                 else
                 {
                     headerslist += thNode.InnerText + ";";
                 }
                 
             }

             headerslist = headerslist.TrimEnd(new char[1] { ';' });

             e.WebTest.AddCommentToResult("Headers:" + headerslist);



            //MessageBox.Show(e.Response.XmlDocument.SelectSingleNode(".//*[@id='form:ManageRequisitions']").InnerText);
            //wtXML
            //e.WebTest.AddCommentToResult("Parameter [wtXML]" + e.WebTest.Context["wtXML"].ToString());

            
        }
        public override void PreRequest(object sender, PreRequestEventArgs e)
        {
            //MessageBox.Show(e.Request.Url);
            //e.WebTest.AddCommentToResult(e.Request.Url);
            //e.WebTest.AddCommentToResult("Parameter [" + param_nm + "]" + e.WebTest.Context[param_nm].ToString());
            String keys = "";
           // MessageBox.Show(e.WebTest.LastResponse.XmlDocument.InnerXml);
        }
    }
}
