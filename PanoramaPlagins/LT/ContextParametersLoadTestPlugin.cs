using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using Microsoft.VisualStudio.TestTools.LoadTesting;
using System.Net.Mail;
using System.IO;

namespace PanoramaPlagins.LT
{
    public class ContextParametersLoadTestPlugin : ILoadTestPlugin
    {
        private LoadTest m_loadTest;

        public void Initialize(LoadTest loadTest)
        {
            m_loadTest = loadTest;
            m_loadTest.TestStarting += new EventHandler<TestStartingEventArgs>(TestStarting);
        }

        private void TestStarting(object source, TestStartingEventArgs testStartingEventArgs)
        {
            foreach (KeyValuePair<string, object> keyValuePair in m_loadTest.Context)
            {
                testStartingEventArgs.TestContextProperties.Add(keyValuePair.Key, keyValuePair.Value);
            }
        }       
    
    }
}
