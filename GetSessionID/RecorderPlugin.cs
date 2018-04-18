using System;
using System.Collections.Generic;
using Microsoft.VisualStudio.TestTools.WebTesting;
using System.Globalization;
using System.Text.RegularExpressions;
using System.ComponentModel;
using System.Diagnostics;

namespace GetSessionID
{
    [DisplayName("WebTestRecorderPluginSessionIdInPath")]
    [Description("Adds a recorder plug-in that retrieves session ID from url")]
    public class RecorderPluginThatExtractsSessionIDInPath : WebTestRecorderPlugin
    {
        public override void PostWebTestRecording(object sender, PostWebTestRecordingEventArgs e)
        {
            ExtractSessionIDFromPath extractionRule = new ExtractSessionIDFromPath();
            extractionRule.StartsWith = "/(S(";
            extractionRule.EndsWith = "))/";
            extractionRule.IgnoreCase = true;

            string sessionID = null;
            bool foundSessionID = false;

            WebTestResultIteration recordedIteration = e.RecordedWebTestResult;
            foreach (WebTestResultUnit resultUnit in recordedIteration.Children)
            {
                WebTestResultPage pageResult = resultUnit as WebTestResultPage;
                if (pageResult != null)
                {
                    WebTestRequestResult finalRequestResult = pageResult.RequestResult;
                    string url = pageResult.RequestResult.Request.Url;
                    // If there were redirects then need to get the last redirected requests
                    if (pageResult.RedirectedPages.Count > 0)
                    {
                        finalRequestResult = pageResult.RedirectedPages[pageResult.RedirectedPages.Count - 1].RequestResult;
                        url = finalRequestResult.Request.Url;
                    }

                    // Check if there is an session ID in the url path
                    sessionID = extractionRule.ExtractSessionID(url);
                    if (string.IsNullOrEmpty(sessionID))
                    {
                        continue;
                    }

                    // Get the corresponding request in the Declarative Web test
                    WebTestRequest requestInWebTest =
                            e.RecordedWebTest.GetItem(pageResult.DeclarativeWebTestItemId) as WebTestRequest;

                    // Add an custom extraction rule to the current request
                    if (requestInWebTest != null)
                    {
                        ExtractionRuleReference extractionRuleReference = new ExtractionRuleReference();
                        extractionRuleReference.Type = typeof(ExtractSessionIDFromPath);
                        extractionRuleReference.Properties.Add(new PluginOrRuleProperty("StartsWith", @"/(S("));
                        extractionRuleReference.Properties.Add(new PluginOrRuleProperty("EndsWith", @"))/"));
                        extractionRuleReference.Properties.Add(new PluginOrRuleProperty("IgnoreCase", "false"));
                        extractionRuleReference.Properties.Add(new PluginOrRuleProperty("IsRequired", "true"));
                        extractionRuleReference.ContextParameterName = "SessionID";
                        requestInWebTest.ExtractionRuleReferences.Add(extractionRuleReference);
                        e.RecordedWebTestModified = true;
                    }

                    foundSessionID = true;
                    break;
                }
            }

            // replace the session ID with the context parameter
            if (foundSessionID && !string.IsNullOrEmpty(sessionID))
            {
                for (int i = 0; i < e.RecordedWebTest.Items.Count; i++)
                {
                    //get the item and see if it is a comment
                    WebTestItem item = e.RecordedWebTest.Items[i];

                    if (item is WebTestRequest)
                    {
                        ((WebTestRequest)item).Url = ((WebTestRequest)item).Url.Replace(sessionID, "{{SessionID}}");
                    }
                }
            }
        }
    }
}
