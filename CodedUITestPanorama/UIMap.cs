namespace CodedUITestPanorama
{
    using System;
    using System.Collections.Generic;
    using System.CodeDom.Compiler;
    using Microsoft.VisualStudio.TestTools.UITest.Extension;
    using Microsoft.VisualStudio.TestTools.UITesting;
    using Microsoft.VisualStudio.TestTools.UnitTesting;
    using Keyboard = Microsoft.VisualStudio.TestTools.UITesting.Keyboard;
    using Mouse = Microsoft.VisualStudio.TestTools.UITesting.Mouse;
    using MouseButtons = System.Windows.Forms.MouseButtons;
    using System.Drawing;
    using System.Windows.Input;
    using System.Text.RegularExpressions;
    using Microsoft.VisualStudio.TestTools.UITesting;
    using Microsoft.VisualStudio.TestTools.UITesting.HtmlControls;
    using Microsoft.VisualStudio.TestTools.UITesting.WinControls;
    
    
    public partial class UIMap
    {
        public void rmLoginCustom()
        {
            #region Variable Declarations
           HtmlHyperlink uIContinuetothiswebsitHyperlink = this.UIMyOPSHomePageWindowsWindow.UICertificateErrorNaviDocument.UIContinuetothiswebsitHyperlink;
            WinEdit uIUsernameEdit = this.UIWindowsSecurityWindow.UIItemListItem.UIUsernameEdit;
            WinEdit uIPasswordEdit = this.UIWindowsSecurityWindow.UIItemListItem.UIPasswordEdit;
            WinButton uIOKButton = this.UIWindowsSecurityWindow.UIWindowsSecurityPane.UIOKButton;
            HtmlInputButton uIContinueContinuerButton = this.UIMyOPSHomePageWindowsWindow.UIPanoramaDocument.UIContinueContinuerButton;
            HtmlHyperlink uIImmunizationHyperlink  = this.UIMyOPSHomePageWindowsWindow.UIPanoramaDocument1.UIEPHSmainNavPane.UIImmunizationHyperlink;
            #endregion

            // Go to web page 'https://10.69.10.78/SecurityWeb/Portal' using new browser instance
            this.UIMyOPSHomePageWindowsWindow.LaunchUrl(new System.Uri(this.rmLoginParams.UIMyOPSHomePageWindowsWindowUrl));

            Mouse.Click(uIContinuetothiswebsitHyperlink);
            // Specified cast is not valid.

            // Set flag to allow play back to continue if non-essential actions fail. (For example, if a mouse hover action fails.)
            Playback.PlaybackSettings.ContinueOnError = true;

            // Type 'PERMISSIONS' in 'User name' text box
            uIUsernameEdit.Text = this.rmLoginParams.UIUsernameEditText;

            // Type '{Tab}' in 'User name' text box
            Keyboard.SendKeys(uIUsernameEdit, this.rmLoginParams.UIUsernameEditSendKeys, ModifierKeys.None);

            // Type '********' in 'Password' text box
            Keyboard.SendKeys(uIPasswordEdit, this.rmLoginParams.UIPasswordEditSendKeys, true);

            // Click 'OK' button
            Mouse.Click(uIOKButton, new Point(41, 18));

            // Specified cast is not valid.
            Mouse.Click(uIContinueContinuerButton);

            // Specified cast is not valid.
            Mouse.Click(uIImmunizationHyperlink);

            // Reset flag to ensure that play back stops if there is an error.
            Playback.PlaybackSettings.ContinueOnError = false;
        }
        
        /// <summary>
        /// SearchClient - Use 'SearchClientParams' to pass parameters into this method.
        /// </summary>
        public void SearchClientCustom()
        {
            #region Variable Declarations
            HtmlEdit uISearchFormlastNameInEdit = this.UIMyOPSHomePageWindowsWindow.UIPanoramaDocument2.UISearchFormlastNameInEdit;
            HtmlCell uIHideDateofBirthorAgeCell = this.UIMyOPSHomePageWindowsWindow.UIPanoramaDocument2.UICriteriaPane.UIItemTable.UIHideDateofBirthorAgeCell;
            HtmlInputButton uISearchButton = this.UIMyOPSHomePageWindowsWindow.UIPanoramaDocument2.UISearchButton;
            HtmlEdit uISearchFormlastNameInEdit1 = this.UIMyOPSHomePageWindowsWindow.UIPanoramaDocument11.UISearchFormlastNameInEdit;
            HtmlRadioButton uIDobAgeRadioGroupRadioButton = this.UIMyOPSHomePageWindowsWindow.UIPanoramaDocument11.UIDobAgeRadioGroupRadioButton;
            HtmlEdit uIYearEdit = this.UIMyOPSHomePageWindowsWindow.UIPanoramaDocument11.UIYearEdit;
            HtmlEdit uIMonthEdit = this.UIMyOPSHomePageWindowsWindow.UIPanoramaDocument11.UIMonthEdit;
            HtmlEdit uISearchFormdateTimePiEdit = this.UIMyOPSHomePageWindowsWindow.UIPanoramaDocument11.UISearchFormdateTimePiEdit;
            HtmlEdit uISearchFormrangeInputEdit = this.UIMyOPSHomePageWindowsWindow.UIPanoramaDocument11.UISearchFormrangeInputEdit;
            HtmlComboBox uISearchFormrangeUnitIComboBox = this.UIMyOPSHomePageWindowsWindow.UIPanoramaDocument11.UISearchFormrangeUnitIComboBox;
            HtmlDiv uIDatebirthagePane = this.UIMyOPSHomePageWindowsWindow.UIPanoramaDocument11.UIDatebirthagePane;
            HtmlInputButton uISearchButton1 = this.UIMyOPSHomePageWindowsWindow.UIPanoramaDocument11.UISearchButton;
            HtmlSpan uIMorethan200resultsfoPane = this.UIMyOPSHomePageWindowsWindow.UIPanoramaDocument11.UIMorethan200resultsfoPane;
            HtmlDiv uIEPHSsubNavColumnPane = this.UIMyOPSHomePageWindowsWindow.UIPanoramaDocument11.UIEPHSsubNavColumnPane;
            HtmlInputButton uIClearButton1 = this.UIMyOPSHomePageWindowsWindow.UIPanoramaDocument11.UIClearButton;
            #endregion

            // Type 'test' in 'searchForm:lastNameInput' text box
            uISearchFormlastNameInEdit.Text = this.SearchClientParams.UISearchFormlastNameInEditText;

            // Click 'Hide Date of Birth or Age' cell
            Mouse.Click(uIHideDateofBirthorAgeCell, new Point(114, 1));

            // Click 'Search' button
            Mouse.Click(uISearchButton, new Point(11, 6));

            // Type '' in 'searchForm:lastNameInput' text box
            uISearchFormlastNameInEdit1.Text = this.SearchClientParams.UISearchFormlastNameInEditText1;

            // Select 'dobAgeRadioGroup' radio button
            uIDobAgeRadioGroupRadioButton.Selected = this.SearchClientParams.UIDobAgeRadioGroupRadioButtonSelected;

            // Type '2000' in 'year' text box
            uIYearEdit.Text = this.SearchClientParams.UIYearEditText;

            // Type '01' in 'month' text box
            uIMonthEdit.Text = this.SearchClientParams.UIMonthEditText;

            // Type '02' in 'searchForm:dateTimePicker1' text box
            uISearchFormdateTimePiEdit.Text = this.SearchClientParams.UISearchFormdateTimePiEditText;

            // Type '1' in 'searchForm:rangeInput' text box
            uISearchFormrangeInputEdit.Text = this.SearchClientParams.UISearchFormrangeInputEditText;

            // Select 'Month(s)' in 'searchForm:rangeUnitInput' combo box
            uISearchFormrangeUnitIComboBox.SelectedItem = this.SearchClientParams.UISearchFormrangeUnitIComboBoxSelectedItem;

            // Click 'datebirthage' pane
            Mouse.Click(uIDatebirthagePane, new Point(596, 51));

            // Click 'Search' button
            Mouse.Click(uISearchButton1, new Point(33, 9));

            Mouse.Click(uIClearButton1);

            Mouse.Click(uISearchButton1, new Point(33, 9));

            this.UIMyOPSHomePageWindowsWindow.UIPanoramaDocument11.CaptureImage().Save("C:/TEMP/VS/scrin.jpg");

            // Click 'More than 200 results found.' pane
            //Mouse.Click(uIMorethan200resultsfoPane, new Point(38, 7));

            // Click 'More than 200 results found.' pane
            //Mouse.Click(uIMorethan200resultsfoPane, new Point(30, 8));

            // Click 'More than 200 results found.' pane
            //Mouse.Click(uIMorethan200resultsfoPane, new Point(5, 7));

            // Click 'EPHSsubNavColumn' pane
            //Mouse.Click(uIEPHSsubNavColumnPane, new Point(165, 792));

            // Move 'More than 200 results found.' pane
            //Mouse.StartDragging(uIMorethan200resultsfoPane, new Point(1, 4));
            //Mouse.StopDragging(uIMorethan200resultsfoPane, 128, 2);

            // Right-Click 'More than 200 results found.' pane
            //Mouse.Click(uIMorethan200resultsfoPane, MouseButtons.Right, ModifierKeys.None, new Point(124, 6));
        }
    }
}
