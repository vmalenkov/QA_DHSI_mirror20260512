using System;
using System.Collections.Generic;
using Microsoft.VisualStudio.TestTools.WebTesting;
using System.Globalization;
using System.Text.RegularExpressions;
using System.ComponentModel;

namespace GetSessionID
{
    //---------------------------------------------------------------------------------
    // This class creates a custom extraction rule named "Extract Session ID from Path"
    //---------------------------------------------------------------------------------
    public class ExtractSessionIDFromPath : ExtractionRule
    {
        /// Specify a name for use in the user interface.
        /// The user sees this name in the Add Extraction dialog box.
        //---------------------------------------------------------------------
       // public override string RuleName
       // {
         //   get { return "ExtractSessionIDFromPath"; }
       // }

        /// Specify a description for use in the user interface.
        /// The user sees this description in the Add Extraction dialog box.
        //---------------------------------------------------------------------
       // public override string RuleDescription
        //{
          //  get { return "Extract Session ID from Path"; }
        //}

        internal enum SearchResult
        {
            Found,
            StartsWithNotFound,
            EndsWithNotFound,
        }

        public string StartsWith
        {
            get { return m_startsWith; }
            set { m_startsWith = value; }
        }

        public string EndsWith
        {
            get { return m_endsWith; }
            set { m_endsWith = value; }
        }

        [DefaultValue(false)]
        public bool IgnoreCase
        {
            get { return m_ignoreCase; }
            set { m_ignoreCase = value; }
        }

        [DefaultValue(true)]
        public bool IsRequired
        {
            get { return m_required; }
            set { m_required = value; }
        }

        internal void Initialize()
        {
            string startsWith = StartsWith;
            string endsWith = EndsWith;
            startsWith = Regex.Escape(StartsWith);
            endsWith = Regex.Escape(EndsWith);

            RegexOptions options = RegexOptions.Singleline;
            if (IgnoreCase)
            {
                options |= RegexOptions.IgnoreCase;
            }

            m_startsWithRegEx = new Regex(startsWith, options);
            m_endsWithRegEx = new Regex(endsWith, options);

            m_result = null;
        }

        // Finds the match
        internal SearchResult FindMatch(string url)
        {
            Match startMatch;
            Match endMatch;
            int startIndex = 0;
            int endIndex = 0;

            if (!string.IsNullOrEmpty(StartsWith))
            {
                // Find the start
                startMatch = m_startsWithRegEx.Match(url, 0);
                if (!startMatch.Success)
                {
                    return SearchResult.StartsWithNotFound;
                }
                startIndex = startMatch.Index;
            }

            if (!string.IsNullOrEmpty(EndsWith))
            {
                // Find the end
                endMatch = m_endsWithRegEx.Match(url, startIndex);
                if (!endMatch.Success)
                {
                    return SearchResult.EndsWithNotFound;
                }
                endIndex = endMatch.Index + EndsWith.Length;
            }

            m_result = url.Substring(startIndex, endIndex - startIndex);
            return SearchResult.Found;
        }


        // Searches for the SessionID in the path.
        public override void Extract(object sender, ExtractionEventArgs e)
        {
            // Finds the match
            Initialize();
            SearchResult result = FindMatch(e.Request.Url);
            e.Success = !m_required || result == SearchResult.Found; ;

            if (result == SearchResult.Found)
            {
                e.WebTest.Context[this.ContextParameterName] = Result;
            }
            else
            {
                if (result == SearchResult.StartsWithNotFound)
                {
                    e.Message = String.Format(CultureInfo.CurrentCulture, "StartsWith not found");
                }
                else
                {
                    e.Message = String.Format(CultureInfo.CurrentCulture, "EndsWith not found");
                }
            }
        }

        // Called in the Recorder Plug-in to retrieve the sessionID string
        public string ExtractSessionID(string url)
        {
            Initialize();
            FindMatch(url);
            return Result;
        }
        // ************************************************************************
        // ************************************************************************

        internal string Result
        {
            get { return m_result; }
            set { m_result = value; }
        }

        // ****************************************************************************
        // Private Members
        // ****************************************************************************

        // Properties for saving the tag and attribute information
        private string m_startsWith;
        private string m_endsWith;
        private Regex m_startsWithRegEx;
        private Regex m_endsWithRegEx;

        private bool m_required = true;
        private bool m_ignoreCase = true;
        private string m_result;
    }
}
