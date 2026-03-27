package pageObjects.Panorama;
import java.util.List;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.By;
import selenium_custom.support.pagefactory.FileBasedElementLocatorFactory;
import selenium_custom.support.pagefactory.SearchWith;
import com.aventstack.extentreports.ExtentTest;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.PageFactory;
import utility.Properties;
import utility.ObjectRepository;

public class IMM_Reports extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.IMM_Reports";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_imm.json";

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "StandardReportsLabel")
private WebElement StandardReportsLabel;
private String defaultvalue_StandardReportsLabel = "Reports";
public String defaultvalue_StandardReportsLabel (){
return defaultvalue_StandardReportsLabel;
}


@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ShowImmReportButton")
private WebElement ShowImmReportButton;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "GenerateReportButton")
private WebElement GenerateReportButton;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ScheduleReportButton")
private WebElement ScheduleReportButton;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ResetButton")
private WebElement ResetButton;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReturnButton")
private WebElement ReturnButton;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReportFiltersLabel")
private WebElement ReportFiltersLabel;
private String defaultvalue_ReportFiltersLabel = "Report Filters";
public String defaultvalue_ReportFiltersLabel (){
return defaultvalue_ReportFiltersLabel;
}


@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PDFRadioButton")
private WebElement PDFRadioButton;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ExcelRadioButton")
private WebElement ExcelRadioButton;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DataRadioButton")
private WebElement DataRadioButton;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "BExcelRadioButton")
private WebElement BExcelRadioButton;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "BExcelDataRadioButton")
private WebElement BExcelDataRadioButton;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "InDeDucExcelRadioButton")
private WebElement InDeDucExcelRadioButton;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "InDeDucExcelDataRadioButton")
private WebElement InDeDucExcelDataRadioButton;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DateFromTextBox")
private WebElement DateFromTextBox;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DateToTextBox")
private WebElement DateToTextBox;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AvailableGenderTextBox")
private WebElement AvailableGenderTextBox;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SelectedGenderTextBox")
private WebElement SelectedGenderTextBox;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SelectAllGenderButton")
private WebElement SelectAllGenderButton;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "GroupbyLabel")
private WebElement GroupbyLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "GroupbyList")
private WebElement GroupbyList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO10229Link")
private WebElement RO10229Link;
private String defaultvalue_RO10229Link = "RO10229-Personal Health Information access by date range";
public String defaultvalue_RO10229Link (){
return defaultvalue_RO10229Link;
}


@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO10229OrgTextBox")
private WebElement RO10229OrgTextBox;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO10229AccNameTextBox")
private WebElement RO10229AccNameTextBox;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO10229UserIDTextBox")
private WebElement RO10229UserIDTextBox;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO10229ClientIDTextBox")
private WebElement RO10229ClientIDTextBox;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO10229AvailableBussTextBox")
private WebElement RO10229AvailableBussTextBox;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO10229selectedBussTextBox")
private WebElement RO10229selectedBussTextBox;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO6000Link")
private WebElement RO6000Link;
private String defaultvalue_RO6000Link = "RO6000-Client List by School";
public String defaultvalue_RO6000Link (){
return defaultvalue_RO6000Link;
}


@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO6000SchoolLabel")
private WebElement RO6000SchoolLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO6000SchoolList")
private WebElement RO6000SchoolList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO6000GradeLabel")
private WebElement RO6000GradeLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO6000GradeList")
private WebElement RO6000GradeList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO6000ClassTextBox")
private WebElement RO6000ClassTextBox;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO6000PreMappingValuesLabel")
private WebElement RO6000PreMappingValuesLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO6000PreMappingValuesList")
private WebElement RO6000PreMappingValuesList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO6000GenderOutputLabel")
private WebElement RO6000GenderOutputLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO6000GenderOutputList")
private WebElement RO6000GenderOutputList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO6016Link")
private WebElement RO6016Link;
private String defaultvalue_RO6016Link = "RO6016-Alpha List by School JOrg SDL";
public String defaultvalue_RO6016Link (){
return defaultvalue_RO6016Link;
}


@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO6016BabyBirthEventLabel")
private WebElement RO6016BabyBirthEventLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO6016BabyBirthEventList")
private WebElement RO6016BabyBirthEventList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO6016SDLLabel")
private WebElement RO6016SDLLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO6016SDLList")
private WebElement RO6016SDLList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO6016SchoolLabel")
private WebElement RO6016SchoolLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO6016SchoolList")
private WebElement RO6016SchoolList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO6016SchoolYearLabel")
private WebElement RO6016SchoolYearLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO6016SchoolYearList")
private WebElement RO6016SchoolYearList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO6016GradeLabel")
private WebElement RO6016GradeLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO6016GradeList")
private WebElement RO6016GradeList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO6016HCNLabel")
private WebElement RO6016HCNLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO6016HCNList")
private WebElement RO6016HCNList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO6016StudentIDLabel")
private WebElement RO6016StudentIDLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO6016StudentIDList")
private WebElement RO6016StudentIDList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO6016BLink")
private WebElement RO6016BLink;
private String defaultvalue_RO6016BLink = "RO6016B-Alpha Client ID List by School";
public String defaultvalue_RO6016BLink (){
return defaultvalue_RO6016BLink;
}


@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO6016BWordRadioButton")
private WebElement RO6016BWordRadioButton;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO6016BSchoolLabel")
private WebElement RO6016BSchoolLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO6016BSchoolList")
private WebElement RO6016BSchoolList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO6016BSchoolYearLabel")
private WebElement RO6016BSchoolYearLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO6016BSchoolYearList")
private WebElement RO6016BSchoolYearList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO6016BGradeLabel")
private WebElement RO6016BGradeLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO6016BGradeList")
private WebElement RO6016BGradeList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO6800Link")
private WebElement RO6800Link;
private String defaultvalue_RO6800Link = "RO6800 - Complete Client Profile";
public String defaultvalue_RO6800Link (){
return defaultvalue_RO6800Link;
}


@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO6800ClientIDTextBox")
private WebElement RO6800ClientIDTextBox;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO6800MassImmsIDTextBox")
private WebElement RO6800MassImmsIDTextBox;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO6800ResultSetIDTextBox")
private WebElement RO6800ResultSetIDTextBox;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7002Link")
private WebElement RO7002Link;
private String defaultvalue_RO7002Link = "RO7002-Client Request Audit Report";
public String defaultvalue_RO7002Link (){
return defaultvalue_RO7002Link;
}


@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7002ClientIDTextBox")
private WebElement RO7002ClientIDTextBox;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7002HCNTextBox")
private WebElement RO7002HCNTextBox;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7002UserIDTextBox")
private WebElement RO7002UserIDTextBox;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7002ActionLabel")
private WebElement RO7002ActionLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7002ActionList")
private WebElement RO7002ActionList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7002AvailableBussTextBox")
private WebElement RO7002AvailableBussTextBox;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7002selectedBussTextBox")
private WebElement RO7002selectedBussTextBox;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7010Link")
private WebElement RO7010Link;
private String defaultvalue_RO7010Link = "RO7010-Clients Immunized by Provider at walk-in SDL";
public String defaultvalue_RO7010Link (){
return defaultvalue_RO7010Link;
}


@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7010BabyBirthEventLabel")
private WebElement RO7010BabyBirthEventLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7010BabyBirthEventList")
private WebElement RO7010BabyBirthEventList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7010SDLLabel")
private WebElement RO7010SDLLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7010SDLList")
private WebElement RO7010SDLList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7010FromDateTextBox")
private WebElement RO7010FromDateTextBox;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7010ToDateTextBox")
private WebElement RO7010ToDateTextBox;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7012Link")
private WebElement RO7012Link;
private String defaultvalue_RO7012Link = "RO7012-Duplicates Management Report - Detailed";
public String defaultvalue_RO7012Link (){
return defaultvalue_RO7012Link;
}


@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7012SchoolLabel")
private WebElement RO7012SchoolLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7012SchoolList")
private WebElement RO7012SchoolList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7012BirthYearFromTextBox")
private WebElement RO7012BirthYearFromTextBox;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7012BirthYearToTextBox")
private WebElement RO7012BirthYearToTextBox;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7014Link")
private WebElement RO7014Link;
private String defaultvalue_RO7014Link = "RO7014-Duplicates Management Report – Summary";
public String defaultvalue_RO7014Link (){
return defaultvalue_RO7014Link;
}


@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7015BLink")
private WebElement RO7015BLink;
private String defaultvalue_RO7015BLink = "RO7015B-Dental Program Student List";
public String defaultvalue_RO7015BLink (){
return defaultvalue_RO7015BLink;
}


@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7015BSchoolLabel")
private WebElement RO7015BSchoolLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7015BSchoolList")
private WebElement RO7015BSchoolList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7020BLink")
private WebElement RO7020BLink;
private String defaultvalue_RO7020BLink = "RO7020B-At Risk by Disease";
public String defaultvalue_RO7020BLink (){
return defaultvalue_RO7020BLink;
}


@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7020BAtRiskDateTextBox")
private WebElement RO7020BAtRiskDateTextBox;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7020BSchoolLabel")
private WebElement RO7020BSchoolLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7020BSchoolList")
private WebElement RO7020BSchoolList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7020BGradeLabel")
private WebElement RO7020BGradeLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7020BGradeList")
private WebElement RO7020BGradeList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7020BDiseaseLabel")
private WebElement RO7020BDiseaseLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7020BDiseaseList")
private WebElement RO7020BDiseaseList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7020BAntigenLabel")
private WebElement RO7020BAntigenLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7020BAntigenList")
private WebElement RO7020BAntigenList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7020BUptodateLabel")
private WebElement RO7020BUptodateLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7020BUptodateList")
private WebElement RO7020BUptodateList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7030Link")
private WebElement RO7030Link;
private String defaultvalue_RO7030Link = "RO7030-Forecaster Compliance for Disease by Age or School";
public String defaultvalue_RO7030Link (){
return defaultvalue_RO7030Link;
}


@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7030SchoolLabel")
private WebElement RO7030SchoolLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7030SchoolList")
private WebElement RO7030SchoolList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7030GradeLabel")
private WebElement RO7030GradeLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7030GradeList")
private WebElement RO7030GradeList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7030AvailableDiseaseTextBox")
private WebElement RO7030AvailableDiseaseTextBox;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7030SelectedDiseaseTextBox")
private WebElement RO7030SelectedDiseaseTextBox;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7030SelectAllDiseaseButton")
private WebElement RO7030SelectAllDiseaseButton;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7030GroupbyList")
private WebElement RO7030GroupbyList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7030NotCompliantLabel")
private WebElement RO7030NotCompliantLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7030NotCompliantList")
private WebElement RO7030NotCompliantList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7030BLink")
private WebElement RO7030BLink;
private String defaultvalue_RO7030BLink = "RO7030B-Forecaster Compliance for Disease by Age or School";
public String defaultvalue_RO7030BLink (){
return defaultvalue_RO7030BLink;
}


@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7030BAvailableSchoolTextBox")
private WebElement RO7030BAvailableSchoolTextBox;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7030BSelectedSchoolTextBox")
private WebElement RO7030BSelectedSchoolTextBox;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7030BSelectAllSchoolButton")
private WebElement RO7030BSelectAllSchoolButton;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7030BSelectSchoolList")
private WebElement RO7030BSelectSchoolList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7030BSelectSchoolButton")
private WebElement RO7030BSelectSchoolButton;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7030BGradeLabel")
private WebElement RO7030BGradeLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7030BGradeList")
private WebElement RO7030BGradeList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7030BAvailableDiseaseTextBox")
private WebElement RO7030BAvailableDiseaseTextBox;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7030BSelectedDiseaseTextBox")
private WebElement RO7030BSelectedDiseaseTextBox;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7030BSelectAllDiseaseButton")
private WebElement RO7030BSelectAllDiseaseButton;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7030BGroupbyList")
private WebElement RO7030BGroupbyList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7030BNotCompliantLabel")
private WebElement RO7030BNotCompliantLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7030BNotCompliantList")
private WebElement RO7030BNotCompliantList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7030BShowClientListLabel")
private WebElement RO7030BShowClientListLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7030BShowClientListList")
private WebElement RO7030BShowClientListList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7040Link")
private WebElement RO7040Link;
private String defaultvalue_RO7040Link = "RO7040-Forecaster Compliance for Disease by Dose";
public String defaultvalue_RO7040Link (){
return defaultvalue_RO7040Link;
}


@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7040SchoolLabel")
private WebElement RO7040SchoolLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7040SchoolList")
private WebElement RO7040SchoolList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7040SchoolYearLabel")
private WebElement RO7040SchoolYearLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7040SchoolYearList")
private WebElement RO7040SchoolYearList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7040GradeLabel")
private WebElement RO7040GradeLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7040GradeList")
private WebElement RO7040GradeList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7040DiseaseLabel")
private WebElement RO7040DiseaseLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7040DiseaseList")
private WebElement RO7040DiseaseList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7040AvailableAntigenTextBox")
private WebElement RO7040AvailableAntigenTextBox;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7040SelectedAntigenTextBox")
private WebElement RO7040SelectedAntigenTextBox;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7040SelectAllAntigenButton")
private WebElement RO7040SelectAllAntigenButton;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7040IncludeInvalidLabel")
private WebElement RO7040IncludeInvalidLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7040IncludeInvalidList")
private WebElement RO7040IncludeInvalidList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7040ExcludeDoseAfterTextBox")
private WebElement RO7040ExcludeDoseAfterTextBox;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7040GroupbyList")
private WebElement RO7040GroupbyList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7040BLink")
private WebElement RO7040BLink;
private String defaultvalue_RO7040BLink = "RO7040B-Forecaster Compliance for Disease by Dose";
public String defaultvalue_RO7040BLink (){
return defaultvalue_RO7040BLink;
}


@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7040BAvailableSchoolTextBox")
private WebElement RO7040BAvailableSchoolTextBox;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7040BSelectedSchoolTextBox")
private WebElement RO7040BSelectedSchoolTextBox;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7040BSelectAllSchoolButton")
private WebElement RO7040BSelectAllSchoolButton;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7040BSelectSchoolList")
private WebElement RO7040BSelectSchoolList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7040BSelectSchoolButton")
private WebElement RO7040BSelectSchoolButton;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7040BSchoolYearLabel")
private WebElement RO7040BSchoolYearLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7040BSchoolYearList")
private WebElement RO7040BSchoolYearList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7040BGradeLabel")
private WebElement RO7040BGradeLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7040BGradeList")
private WebElement RO7040BGradeList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7040BDiseaseLabel")
private WebElement RO7040BDiseaseLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7040BDiseaseList")
private WebElement RO7040BDiseaseList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7040BAvailableAntigenTextBox")
private WebElement RO7040BAvailableAntigenTextBox;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7040BSelectedAntigenTextBox")
private WebElement RO7040BSelectedAntigenTextBox;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7040BSelectAllAntigenButton")
private WebElement RO7040BSelectAllAntigenButton;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7040BIncludeInvalidLabel")
private WebElement RO7040BIncludeInvalidLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7040BIncludeInvalidList")
private WebElement RO7040BIncludeInvalidList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7040BExcludeDoseAfterTextBox")
private WebElement RO7040BExcludeDoseAfterTextBox;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7040BGroupbyList")
private WebElement RO7040BGroupbyList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7040BShowClientListLabel")
private WebElement RO7040BShowClientListLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7040BShowClientListList")
private WebElement RO7040BShowClientListList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7070Link")
private WebElement RO7070Link;
private String defaultvalue_RO7070Link = "RO7070-Immunization Record Yellow Card";
public String defaultvalue_RO7070Link (){
return defaultvalue_RO7070Link;
}


@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7070ClientIDTextBox")
private WebElement RO7070ClientIDTextBox;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7070ResultSetIDTextBox")
private WebElement RO7070ResultSetIDTextBox;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7070MIEIDTextBox")
private WebElement RO7070MIEIDTextBox;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7070HCNOrOIIDLabel")
private WebElement RO7070HCNOrOIIDLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7070HCNOrOIIDList")
private WebElement RO7070HCNOrOIIDList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7070IncludeContraLabel")
private WebElement RO7070IncludeContraLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7070IncludeContraList")
private WebElement RO7070IncludeContraList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7070FLink")
private WebElement RO7070FLink;
private String defaultvalue_RO7070FLink = "RO7070F-Immunization Record Yellow Card in French";
public String defaultvalue_RO7070FLink (){
return defaultvalue_RO7070FLink;
}


@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7090Link")
private WebElement RO7090Link;
private String defaultvalue_RO7090Link = "RO7090-Immunizations Administered or Wasted at Health Unit";
public String defaultvalue_RO7090Link (){
return defaultvalue_RO7090Link;
}


@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7090DateAdminFromTextBox")
private WebElement RO7090DateAdminFromTextBox;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7090DateAdminToTextBox")
private WebElement RO7090DateAdminToTextBox;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7090AvailableAgentTextBox")
private WebElement RO7090AvailableAgentTextBox;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7090SelectedAgentTextBox")
private WebElement RO7090SelectedAgentTextBox;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7090SelectAllAgentButton")
private WebElement RO7090SelectAllAgentButton;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7090LocationTypeLabel")
private WebElement RO7090LocationTypeLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7090LocationTypeList")
private WebElement RO7090LocationTypeList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7090DOBFromTextBox")
private WebElement RO7090DOBFromTextBox;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7090DOBToTextBox")
private WebElement RO7090DOBToTextBox;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7090BLink")
private WebElement RO7090BLink;
private String defaultvalue_RO7090BLink = "RO7090B-Immunizations Administered By Health Unit In Detail";
public String defaultvalue_RO7090BLink (){
return defaultvalue_RO7090BLink;
}


@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7090BDateAdminFromTextBox")
private WebElement RO7090BDateAdminFromTextBox;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7090BDateAdminToTextBox")
private WebElement RO7090BDateAdminToTextBox;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7090BSDLTextBox")
private WebElement RO7090BSDLTextBox;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7090BSDLLabel")
private WebElement RO7090BSDLLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7090BAvailableAgentTextBox")
private WebElement RO7090BAvailableAgentTextBox;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7090BSelectedAgentTextBox")
private WebElement RO7090BSelectedAgentTextBox;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7090BSelectAllAgentButton")
private WebElement RO7090BSelectAllAgentButton;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7110Link")
private WebElement RO7110Link;
private String defaultvalue_RO7110Link = "RO7110-Mass Immunization Event Planning Report";
public String defaultvalue_RO7110Link (){
return defaultvalue_RO7110Link;
}


@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7110LocationLabel")
private WebElement RO7110LocationLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7110LocationList")
private WebElement RO7110LocationList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7110StatusLabel")
private WebElement RO7110StatusLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7110StatusList")
private WebElement RO7110StatusList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7120Link")
private WebElement RO7120Link;
private String defaultvalue_RO7120Link = "RO7120-Mass Immunization Event Summary";
public String defaultvalue_RO7120Link (){
return defaultvalue_RO7120Link;
}


@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7120EventIDTextBox")
private WebElement RO7120EventIDTextBox;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7130Link")
private WebElement RO7130Link;
private String defaultvalue_RO7130Link = "RO7130-Clients with no Immunization Information";
public String defaultvalue_RO7130Link (){
return defaultvalue_RO7130Link;
}


@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7130SchoolLabel")
private WebElement RO7130SchoolLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7130SchoolList")
private WebElement RO7130SchoolList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7130GradeLabel")
private WebElement RO7130GradeLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7130GradeList")
private WebElement RO7130GradeList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7130HCNLabel")
private WebElement RO7130HCNLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7130HCNList")
private WebElement RO7130HCNList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7200Link")
private WebElement RO7200Link;
private String defaultvalue_RO7200Link = "RO7200-Pre-Merge Report";
public String defaultvalue_RO7200Link (){
return defaultvalue_RO7200Link;
}


@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7200ClientIDTextBox")
private WebElement RO7200ClientIDTextBox;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7300BLink")
private WebElement RO7300BLink;
private String defaultvalue_RO7300BLink = "RO7300B-Reminder Recall Client List Details";
public String defaultvalue_RO7300BLink (){
return defaultvalue_RO7300BLink;
}


@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7300BQueryIDTextBox")
private WebElement RO7300BQueryIDTextBox;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7300BForecastQueryClientLabel")
private WebElement RO7300BForecastQueryClientLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7300BForecastQueryClientList")
private WebElement RO7300BForecastQueryClientList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7300BHCNLabel")
private WebElement RO7300BHCNLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7300BHCNList")
private WebElement RO7300BHCNList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7300BClientIDOIIDLabel")
private WebElement RO7300BClientIDOIIDLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7300BClientIDOIIDList")
private WebElement RO7300BClientIDOIIDList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7300BGradeClassLabel")
private WebElement RO7300BGradeClassLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7300BGradeClassList")
private WebElement RO7300BGradeClassList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7300BPhoneLabel")
private WebElement RO7300BPhoneLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7300BPhoneList")
private WebElement RO7300BPhoneList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7300BAddressLabel")
private WebElement RO7300BAddressLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7300BAddressList")
private WebElement RO7300BAddressList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7300BParentInfoLabel")
private WebElement RO7300BParentInfoLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7300BParentInfoList")
private WebElement RO7300BParentInfoList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7300BDiseaseLabel")
private WebElement RO7300BDiseaseLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7300BDiseaseList")
private WebElement RO7300BDiseaseList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7300BHistoryLabel")
private WebElement RO7300BHistoryLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7300BHistoryList")
private WebElement RO7300BHistoryList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7301Link")
private WebElement RO7301Link;
private String defaultvalue_RO7301Link = "RO7301-Forecast Query Client List";
public String defaultvalue_RO7301Link (){
return defaultvalue_RO7301Link;
}


@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7301QueryIDTextBox")
private WebElement RO7301QueryIDTextBox;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7301ForecastQueryClientLabel")
private WebElement RO7301ForecastQueryClientLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7301ForecastQueryClientList")
private WebElement RO7301ForecastQueryClientList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7301DiseaseLabel")
private WebElement RO7301DiseaseLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7301DiseaseList")
private WebElement RO7301DiseaseList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7400Link")
private WebElement RO7400Link;
private String defaultvalue_RO7400Link = "RO7400-Student Suspension List";
public String defaultvalue_RO7400Link (){
return defaultvalue_RO7400Link;
}


@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7400AvailableSchoolTextBox")
private WebElement RO7400AvailableSchoolTextBox;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7400SelectedSchoolTextBox")
private WebElement RO7400SelectedSchoolTextBox;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7400SelectAllSchoolButton")
private WebElement RO7400SelectAllSchoolButton;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7400SelectSchoolList")
private WebElement RO7400SelectSchoolList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7400SelectSchoolButton")
private WebElement RO7400SelectSchoolButton;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7400SortOrderLabel")
private WebElement RO7400SortOrderLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7400SortOrderList")
private WebElement RO7400SortOrderList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7400ClientIDLabel")
private WebElement RO7400ClientIDLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7400ClientIDList")
private WebElement RO7400ClientIDList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7400AgeLabel")
private WebElement RO7400AgeLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7400AgeList")
private WebElement RO7400AgeList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7400DiseaseLabel")
private WebElement RO7400DiseaseLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7400DiseaseList")
private WebElement RO7400DiseaseList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7400PhoneLabel")
private WebElement RO7400PhoneLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7400PhoneList")
private WebElement RO7400PhoneList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7400GuardianInfoLabel")
private WebElement RO7400GuardianInfoLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7400GuardianInfoList")
private WebElement RO7400GuardianInfoList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO7450Link")
private WebElement RO7450Link;
private String defaultvalue_RO7450Link = "RO7450-Batch Reforecast Status";
public String defaultvalue_RO7450Link (){
return defaultvalue_RO7450Link;
}


@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CORO0001Link")
private WebElement CORO0001Link;
private String defaultvalue_CORO0001Link = "CORO0001-School Information Notice";
public String defaultvalue_CORO0001Link (){
return defaultvalue_CORO0001Link;
}


@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CORO0001AvailableSchoolTextBox")
private WebElement CORO0001AvailableSchoolTextBox;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CORO0001AvailableSchoolList")
private WebElement CORO0001AvailableSchoolList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CORO0001SelectedSchoolTextBox")
private WebElement CORO0001SelectedSchoolTextBox;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CORO0001SelectAllSchoolButton")
private WebElement CORO0001SelectAllSchoolButton;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CORO0001SelectSchoolList")
private WebElement CORO0001SelectSchoolList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CORO0001SelectSchoolButton")
private WebElement CORO0001SelectSchoolButton;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CORO0001AvailableClientListTextBox")
private WebElement CORO0001AvailableClientListTextBox;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CORO0001AvailableClientListList")
private WebElement CORO0001AvailableClientListList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CORO0001AvailableClientListWebElement")
private WebElement CORO0001AvailableClientListWebElement;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CORO0001SelectedClientListTextBox")
private WebElement CORO0001SelectedClientListTextBox;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CORO0001SelectAllClientListButton")
private WebElement CORO0001SelectAllClientListButton;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CORO0001SelectClientListList")
private WebElement CORO0001SelectClientListList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CORO0001SelectClientListButton")
private WebElement CORO0001SelectClientListButton;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CORO0001DisplayHeaderFooterLabel")
private WebElement CORO0001DisplayHeaderFooterLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CORO0001DisplayHeaderFooterList")
private WebElement CORO0001DisplayHeaderFooterList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CORO0001StudentAddressLabel")
private WebElement CORO0001StudentAddressLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CORO0001StudentAddressList")
private WebElement CORO0001StudentAddressList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CORO0001InvalidStatusLabel")
private WebElement CORO0001InvalidStatusLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CORO0001InvalidStatusList")
private WebElement CORO0001InvalidStatusList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CORO0001ConsentBoxLabel")
private WebElement CORO0001ConsentBoxLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CORO0001ConsentBoxList")
private WebElement CORO0001ConsentBoxList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CORO0001IncludeOIIDLabel")
private WebElement CORO0001IncludeOIIDLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CORO0001IncludeOIIDList")
private WebElement CORO0001IncludeOIIDList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CORO0001DateFromTextBox")
private WebElement CORO0001DateFromTextBox;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CORO0001DateToTextBox")
private WebElement CORO0001DateToTextBox;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CORO0002Link")
private WebElement CORO0002Link;
private String defaultvalue_CORO0002Link = "CORO0002-School Information Notice - French";
public String defaultvalue_CORO0002Link (){
return defaultvalue_CORO0002Link;
}


@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CORO0002AvailableSchoolTextBox")
private WebElement CORO0002AvailableSchoolTextBox;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CORO0002AvailableSchoolList")
private WebElement CORO0002AvailableSchoolList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CORO0002SelectedSchoolTextBox")
private WebElement CORO0002SelectedSchoolTextBox;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CORO0002SelectAllSchoolButton")
private WebElement CORO0002SelectAllSchoolButton;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CORO0002SelectSchoolList")
private WebElement CORO0002SelectSchoolList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CORO0002SelectSchoolButton")
private WebElement CORO0002SelectSchoolButton;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CORO0002AvailableClientListTextBox")
private WebElement CORO0002AvailableClientListTextBox;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CORO0002AvailableClientListList")
private WebElement CORO0002AvailableClientListList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CORO0002AvailableClientListWebElement")
private WebElement CORO0002AvailableClientListWebElement;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CORO0002SelectedClientListTextBox")
private WebElement CORO0002SelectedClientListTextBox;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CORO0002SelectAllClientListButton")
private WebElement CORO0002SelectAllClientListButton;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CORO0002SelectClientListList")
private WebElement CORO0002SelectClientListList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CORO0002SelectClientListButton")
private WebElement CORO0002SelectClientListButton;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CORO0002DisplayHeaderFooterLabel")
private WebElement CORO0002DisplayHeaderFooterLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CORO0002DisplayHeaderFooterList")
private WebElement CORO0002DisplayHeaderFooterList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CORO0002StudentAddressLabel")
private WebElement CORO0002StudentAddressLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CORO0002StudentAddressList")
private WebElement CORO0002StudentAddressList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CORO0002InvalidStatusLabel")
private WebElement CORO0002InvalidStatusLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CORO0002InvalidStatusList")
private WebElement CORO0002InvalidStatusList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CORO0002ConsentBoxLabel")
private WebElement CORO0002ConsentBoxLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CORO0002ConsentBoxList")
private WebElement CORO0002ConsentBoxList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CORO0002IncludeOIIDLabel")
private WebElement CORO0002IncludeOIIDLabel;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CORO0002IncludeOIIDList")
private WebElement CORO0002IncludeOIIDList;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CORO0002DateFromTextBox")
private WebElement CORO0002DateFromTextBox;

@SearchWith (inPage = IMM_Reports.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CORO0002DateToTextBox")
private WebElement CORO0002DateToTextBox;

public void click_StandardReportsLabel(Properties properties){
StandardReportsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_StandardReportsLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(StandardReportsLabel).click(StandardReportsLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_StandardReportsLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", StandardReportsLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_StandardReportsLabel(){
return StandardReportsLabel.getText();
}

public void assertText_StandardReportsLabel(String expectedValue){
Assert.assertEquals(expectedValue, StandardReportsLabel.getText());
}

public boolean verifyText_StandardReportsLabel(String expectedValue){
if(StandardReportsLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_StandardReportsLabel(String attributeName, String expectedValue){
if(StandardReportsLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_StandardReportsLabel(WebDriver driver, Properties properties){
if (getElement_StandardReportsLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "StandardReportsLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_StandardReportsLabel(driver, properties)==null) return null;
}
StandardReportsLabel.isDisplayed();
return StandardReportsLabel;
}

public WebElement verifyEnabled_StandardReportsLabel(Properties properties) throws Exception {
try{
StandardReportsLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!StandardReportsLabel.isEnabled()) {
throw new Exception("StandardReportsLabel is not Enabled");
}
return StandardReportsLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_StandardReportsLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "StandardReportsLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_StandardReportsLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(StandardReportsLabel).perform();
StandardReportsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ShowImmReportButton(Properties properties){
ShowImmReportButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ShowImmReportButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ShowImmReportButton).click(ShowImmReportButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ShowImmReportButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ShowImmReportButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ShowImmReportButton(String attributeName, String expectedValue){
if(ShowImmReportButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ShowImmReportButton(WebDriver driver, Properties properties){
if (getElement_ShowImmReportButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "ShowImmReportButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ShowImmReportButton(driver, properties)==null) return null;
}
ShowImmReportButton.isDisplayed();
return ShowImmReportButton;
}

public WebElement verifyEnabled_ShowImmReportButton(Properties properties) throws Exception {
try{
ShowImmReportButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ShowImmReportButton.isEnabled()) {
throw new Exception("ShowImmReportButton is not Enabled");
}
return ShowImmReportButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ShowImmReportButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "ShowImmReportButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_GenerateReportButton(Properties properties){
GenerateReportButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_GenerateReportButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(GenerateReportButton).click(GenerateReportButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_GenerateReportButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", GenerateReportButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_GenerateReportButton(String attributeName, String expectedValue){
if(GenerateReportButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_GenerateReportButton(WebDriver driver, Properties properties){
if (getElement_GenerateReportButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "GenerateReportButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_GenerateReportButton(driver, properties)==null) return null;
}
GenerateReportButton.isDisplayed();
return GenerateReportButton;
}

public WebElement verifyEnabled_GenerateReportButton(Properties properties) throws Exception {
try{
GenerateReportButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!GenerateReportButton.isEnabled()) {
throw new Exception("GenerateReportButton is not Enabled");
}
return GenerateReportButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_GenerateReportButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "GenerateReportButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ScheduleReportButton(Properties properties){
ScheduleReportButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ScheduleReportButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ScheduleReportButton).click(ScheduleReportButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ScheduleReportButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ScheduleReportButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ScheduleReportButton(String attributeName, String expectedValue){
if(ScheduleReportButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ScheduleReportButton(WebDriver driver, Properties properties){
if (getElement_ScheduleReportButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "ScheduleReportButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ScheduleReportButton(driver, properties)==null) return null;
}
ScheduleReportButton.isDisplayed();
return ScheduleReportButton;
}

public WebElement verifyEnabled_ScheduleReportButton(Properties properties) throws Exception {
try{
ScheduleReportButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ScheduleReportButton.isEnabled()) {
throw new Exception("ScheduleReportButton is not Enabled");
}
return ScheduleReportButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ScheduleReportButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "ScheduleReportButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ResetButton(Properties properties){
ResetButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ResetButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ResetButton).click(ResetButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ResetButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ResetButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ResetButton(String attributeName, String expectedValue){
if(ResetButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ResetButton(WebDriver driver, Properties properties){
if (getElement_ResetButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "ResetButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ResetButton(driver, properties)==null) return null;
}
ResetButton.isDisplayed();
return ResetButton;
}

public WebElement verifyEnabled_ResetButton(Properties properties) throws Exception {
try{
ResetButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ResetButton.isEnabled()) {
throw new Exception("ResetButton is not Enabled");
}
return ResetButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ResetButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "ResetButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ReturnButton(Properties properties){
ReturnButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReturnButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReturnButton).click(ReturnButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReturnButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReturnButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ReturnButton(String attributeName, String expectedValue){
if(ReturnButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReturnButton(WebDriver driver, Properties properties){
if (getElement_ReturnButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "ReturnButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ReturnButton(driver, properties)==null) return null;
}
ReturnButton.isDisplayed();
return ReturnButton;
}

public WebElement verifyEnabled_ReturnButton(Properties properties) throws Exception {
try{
ReturnButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ReturnButton.isEnabled()) {
throw new Exception("ReturnButton is not Enabled");
}
return ReturnButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReturnButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "ReturnButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ReportFiltersLabel(Properties properties){
ReportFiltersLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReportFiltersLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReportFiltersLabel).click(ReportFiltersLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReportFiltersLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReportFiltersLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ReportFiltersLabel(){
return ReportFiltersLabel.getText();
}

public void assertText_ReportFiltersLabel(String expectedValue){
Assert.assertEquals(expectedValue, ReportFiltersLabel.getText());
}

public boolean verifyText_ReportFiltersLabel(String expectedValue){
if(ReportFiltersLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ReportFiltersLabel(String attributeName, String expectedValue){
if(ReportFiltersLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReportFiltersLabel(WebDriver driver, Properties properties){
if (getElement_ReportFiltersLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "ReportFiltersLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ReportFiltersLabel(driver, properties)==null) return null;
}
ReportFiltersLabel.isDisplayed();
return ReportFiltersLabel;
}

public WebElement verifyEnabled_ReportFiltersLabel(Properties properties) throws Exception {
try{
ReportFiltersLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ReportFiltersLabel.isEnabled()) {
throw new Exception("ReportFiltersLabel is not Enabled");
}
return ReportFiltersLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReportFiltersLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "ReportFiltersLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ReportFiltersLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReportFiltersLabel).perform();
ReportFiltersLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_PDFRadioButton(String attributeName, String expectedValue){
if(PDFRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PDFRadioButton(WebDriver driver, Properties properties){
if (getElement_PDFRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "PDFRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PDFRadioButton(driver, properties)==null) return null;
}
PDFRadioButton.isDisplayed();
return PDFRadioButton;
}

public WebElement verifyEnabled_PDFRadioButton(Properties properties) throws Exception {
try{
PDFRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PDFRadioButton.isEnabled()) {
throw new Exception("PDFRadioButton is not Enabled");
}
return PDFRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PDFRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "PDFRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_PDFRadioButton(Properties properties){
if(!PDFRadioButton.isSelected()){
PDFRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_PDFRadioButton(){
return PDFRadioButton.isSelected();
}

public boolean verifyAttribute_ExcelRadioButton(String attributeName, String expectedValue){
if(ExcelRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ExcelRadioButton(WebDriver driver, Properties properties){
if (getElement_ExcelRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "ExcelRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ExcelRadioButton(driver, properties)==null) return null;
}
ExcelRadioButton.isDisplayed();
return ExcelRadioButton;
}

public WebElement verifyEnabled_ExcelRadioButton(Properties properties) throws Exception {
try{
ExcelRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ExcelRadioButton.isEnabled()) {
throw new Exception("ExcelRadioButton is not Enabled");
}
return ExcelRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ExcelRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "ExcelRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ExcelRadioButton(Properties properties){
if(!ExcelRadioButton.isSelected()){
ExcelRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_ExcelRadioButton(){
return ExcelRadioButton.isSelected();
}

public boolean verifyAttribute_DataRadioButton(String attributeName, String expectedValue){
if(DataRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DataRadioButton(WebDriver driver, Properties properties){
if (getElement_DataRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "DataRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DataRadioButton(driver, properties)==null) return null;
}
DataRadioButton.isDisplayed();
return DataRadioButton;
}

public WebElement verifyEnabled_DataRadioButton(Properties properties) throws Exception {
try{
DataRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DataRadioButton.isEnabled()) {
throw new Exception("DataRadioButton is not Enabled");
}
return DataRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DataRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "DataRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_DataRadioButton(Properties properties){
if(!DataRadioButton.isSelected()){
DataRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_DataRadioButton(){
return DataRadioButton.isSelected();
}

public boolean verifyAttribute_BExcelRadioButton(String attributeName, String expectedValue){
if(BExcelRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_BExcelRadioButton(WebDriver driver, Properties properties){
if (getElement_BExcelRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "BExcelRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_BExcelRadioButton(driver, properties)==null) return null;
}
BExcelRadioButton.isDisplayed();
return BExcelRadioButton;
}

public WebElement verifyEnabled_BExcelRadioButton(Properties properties) throws Exception {
try{
BExcelRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!BExcelRadioButton.isEnabled()) {
throw new Exception("BExcelRadioButton is not Enabled");
}
return BExcelRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_BExcelRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "BExcelRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_BExcelRadioButton(Properties properties){
if(!BExcelRadioButton.isSelected()){
BExcelRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_BExcelRadioButton(){
return BExcelRadioButton.isSelected();
}

public boolean verifyAttribute_BExcelDataRadioButton(String attributeName, String expectedValue){
if(BExcelDataRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_BExcelDataRadioButton(WebDriver driver, Properties properties){
if (getElement_BExcelDataRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "BExcelDataRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_BExcelDataRadioButton(driver, properties)==null) return null;
}
BExcelDataRadioButton.isDisplayed();
return BExcelDataRadioButton;
}

public WebElement verifyEnabled_BExcelDataRadioButton(Properties properties) throws Exception {
try{
BExcelDataRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!BExcelDataRadioButton.isEnabled()) {
throw new Exception("BExcelDataRadioButton is not Enabled");
}
return BExcelDataRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_BExcelDataRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "BExcelDataRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_BExcelDataRadioButton(Properties properties){
if(!BExcelDataRadioButton.isSelected()){
BExcelDataRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_BExcelDataRadioButton(){
return BExcelDataRadioButton.isSelected();
}

public boolean verifyAttribute_InDeDucExcelRadioButton(String attributeName, String expectedValue){
if(InDeDucExcelRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_InDeDucExcelRadioButton(WebDriver driver, Properties properties){
if (getElement_InDeDucExcelRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "InDeDucExcelRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_InDeDucExcelRadioButton(driver, properties)==null) return null;
}
InDeDucExcelRadioButton.isDisplayed();
return InDeDucExcelRadioButton;
}

public WebElement verifyEnabled_InDeDucExcelRadioButton(Properties properties) throws Exception {
try{
InDeDucExcelRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!InDeDucExcelRadioButton.isEnabled()) {
throw new Exception("InDeDucExcelRadioButton is not Enabled");
}
return InDeDucExcelRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_InDeDucExcelRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "InDeDucExcelRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_InDeDucExcelRadioButton(Properties properties){
if(!InDeDucExcelRadioButton.isSelected()){
InDeDucExcelRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_InDeDucExcelRadioButton(){
return InDeDucExcelRadioButton.isSelected();
}

public boolean verifyAttribute_InDeDucExcelDataRadioButton(String attributeName, String expectedValue){
if(InDeDucExcelDataRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_InDeDucExcelDataRadioButton(WebDriver driver, Properties properties){
if (getElement_InDeDucExcelDataRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "InDeDucExcelDataRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_InDeDucExcelDataRadioButton(driver, properties)==null) return null;
}
InDeDucExcelDataRadioButton.isDisplayed();
return InDeDucExcelDataRadioButton;
}

public WebElement verifyEnabled_InDeDucExcelDataRadioButton(Properties properties) throws Exception {
try{
InDeDucExcelDataRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!InDeDucExcelDataRadioButton.isEnabled()) {
throw new Exception("InDeDucExcelDataRadioButton is not Enabled");
}
return InDeDucExcelDataRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_InDeDucExcelDataRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "InDeDucExcelDataRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_InDeDucExcelDataRadioButton(Properties properties){
if(!InDeDucExcelDataRadioButton.isSelected()){
InDeDucExcelDataRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_InDeDucExcelDataRadioButton(){
return InDeDucExcelDataRadioButton.isSelected();
}

public void fill_DateFromTextBox(String expectedValue, long millis) throws Exception {
DateFromTextBox.clear();
if(expectedValue.trim().length()>0){
DateFromTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_DateFromTextBox(Properties properties){
DateFromTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DateFromTextBox(Properties properties){
DateFromTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_DateFromTextBox(){
return DateFromTextBox.getAttribute("value");
}

public void assertText_DateFromTextBox(String expectedValue){
Assert.assertEquals(expectedValue, DateFromTextBox.getText());
}

public boolean verifyText_DateFromTextBox(String expectedValue){
if(DateFromTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DateFromTextBox(String attributeName, String expectedValue){
if(DateFromTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DateFromTextBox(WebDriver driver, Properties properties){
if (getElement_DateFromTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "DateFromTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DateFromTextBox(driver, properties)==null) return null;
}
DateFromTextBox.isDisplayed();
return DateFromTextBox;
}

public WebElement verifyEnabled_DateFromTextBox(Properties properties) throws Exception {
try{
DateFromTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DateFromTextBox.isEnabled()) {
throw new Exception("DateFromTextBox is not Enabled");
}
return DateFromTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DateFromTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "DateFromTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DateFromTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DateFromTextBox).perform();
DateFromTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_DateToTextBox(String expectedValue, long millis) throws Exception {
DateToTextBox.clear();
if(expectedValue.trim().length()>0){
DateToTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_DateToTextBox(Properties properties){
DateToTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DateToTextBox(Properties properties){
DateToTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_DateToTextBox(){
return DateToTextBox.getAttribute("value");
}

public void assertText_DateToTextBox(String expectedValue){
Assert.assertEquals(expectedValue, DateToTextBox.getText());
}

public boolean verifyText_DateToTextBox(String expectedValue){
if(DateToTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DateToTextBox(String attributeName, String expectedValue){
if(DateToTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DateToTextBox(WebDriver driver, Properties properties){
if (getElement_DateToTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "DateToTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DateToTextBox(driver, properties)==null) return null;
}
DateToTextBox.isDisplayed();
return DateToTextBox;
}

public WebElement verifyEnabled_DateToTextBox(Properties properties) throws Exception {
try{
DateToTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DateToTextBox.isEnabled()) {
throw new Exception("DateToTextBox is not Enabled");
}
return DateToTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DateToTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "DateToTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DateToTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DateToTextBox).perform();
DateToTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_AvailableGenderTextBox(String expectedValue, long millis) throws Exception {
AvailableGenderTextBox.clear();
if(expectedValue.trim().length()>0){
AvailableGenderTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_AvailableGenderTextBox(Properties properties){
AvailableGenderTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AvailableGenderTextBox(Properties properties){
AvailableGenderTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AvailableGenderTextBox(){
return AvailableGenderTextBox.getAttribute("value");
}

public void assertText_AvailableGenderTextBox(String expectedValue){
Assert.assertEquals(expectedValue, AvailableGenderTextBox.getText());
}

public boolean verifyText_AvailableGenderTextBox(String expectedValue){
if(AvailableGenderTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AvailableGenderTextBox(String attributeName, String expectedValue){
if(AvailableGenderTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AvailableGenderTextBox(WebDriver driver, Properties properties){
if (getElement_AvailableGenderTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "AvailableGenderTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AvailableGenderTextBox(driver, properties)==null) return null;
}
AvailableGenderTextBox.isDisplayed();
return AvailableGenderTextBox;
}

public WebElement verifyEnabled_AvailableGenderTextBox(Properties properties) throws Exception {
try{
AvailableGenderTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AvailableGenderTextBox.isEnabled()) {
throw new Exception("AvailableGenderTextBox is not Enabled");
}
return AvailableGenderTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AvailableGenderTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "AvailableGenderTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AvailableGenderTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AvailableGenderTextBox).perform();
AvailableGenderTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_SelectedGenderTextBox(String expectedValue, long millis) throws Exception {
SelectedGenderTextBox.clear();
if(expectedValue.trim().length()>0){
SelectedGenderTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_SelectedGenderTextBox(Properties properties){
SelectedGenderTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SelectedGenderTextBox(Properties properties){
SelectedGenderTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SelectedGenderTextBox(){
return SelectedGenderTextBox.getAttribute("value");
}

public void assertText_SelectedGenderTextBox(String expectedValue){
Assert.assertEquals(expectedValue, SelectedGenderTextBox.getText());
}

public boolean verifyText_SelectedGenderTextBox(String expectedValue){
if(SelectedGenderTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SelectedGenderTextBox(String attributeName, String expectedValue){
if(SelectedGenderTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SelectedGenderTextBox(WebDriver driver, Properties properties){
if (getElement_SelectedGenderTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "SelectedGenderTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SelectedGenderTextBox(driver, properties)==null) return null;
}
SelectedGenderTextBox.isDisplayed();
return SelectedGenderTextBox;
}

public WebElement verifyEnabled_SelectedGenderTextBox(Properties properties) throws Exception {
try{
SelectedGenderTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SelectedGenderTextBox.isEnabled()) {
throw new Exception("SelectedGenderTextBox is not Enabled");
}
return SelectedGenderTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SelectedGenderTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "SelectedGenderTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SelectedGenderTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SelectedGenderTextBox).perform();
SelectedGenderTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SelectAllGenderButton(Properties properties){
SelectAllGenderButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SelectAllGenderButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SelectAllGenderButton).click(SelectAllGenderButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SelectAllGenderButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SelectAllGenderButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_SelectAllGenderButton(String attributeName, String expectedValue){
if(SelectAllGenderButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SelectAllGenderButton(WebDriver driver, Properties properties){
if (getElement_SelectAllGenderButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "SelectAllGenderButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SelectAllGenderButton(driver, properties)==null) return null;
}
SelectAllGenderButton.isDisplayed();
return SelectAllGenderButton;
}

public WebElement verifyEnabled_SelectAllGenderButton(Properties properties) throws Exception {
try{
SelectAllGenderButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SelectAllGenderButton.isEnabled()) {
throw new Exception("SelectAllGenderButton is not Enabled");
}
return SelectAllGenderButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SelectAllGenderButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "SelectAllGenderButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_GroupbyLabel(Properties properties){
GroupbyLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_GroupbyLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(GroupbyLabel).click(GroupbyLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_GroupbyLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", GroupbyLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_GroupbyLabel(){
return GroupbyLabel.getText();
}

public void assertText_GroupbyLabel(String expectedValue){
Assert.assertEquals(expectedValue, GroupbyLabel.getText());
}

public boolean verifyText_GroupbyLabel(String expectedValue){
if(GroupbyLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_GroupbyLabel(String attributeName, String expectedValue){
if(GroupbyLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_GroupbyLabel(WebDriver driver, Properties properties){
if (getElement_GroupbyLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "GroupbyLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_GroupbyLabel(driver, properties)==null) return null;
}
GroupbyLabel.isDisplayed();
return GroupbyLabel;
}

public WebElement verifyEnabled_GroupbyLabel(Properties properties) throws Exception {
try{
GroupbyLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!GroupbyLabel.isEnabled()) {
throw new Exception("GroupbyLabel is not Enabled");
}
return GroupbyLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_GroupbyLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "GroupbyLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_GroupbyLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(GroupbyLabel).perform();
GroupbyLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_GroupbyList(String attributeName, String expectedValue){
if(GroupbyList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_GroupbyList(WebDriver driver, Properties properties){
if (getElement_GroupbyList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "GroupbyList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_GroupbyList(driver, properties)==null) return null;
}
GroupbyList.isDisplayed();
return GroupbyList;
}

public WebElement verifyEnabled_GroupbyList(Properties properties) throws Exception {
try{
GroupbyList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!GroupbyList.isEnabled()) {
throw new Exception("GroupbyList is not Enabled");
}
return GroupbyList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_GroupbyList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "GroupbyList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_GroupbyList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = GroupbyList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_GroupbyList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = GroupbyList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO10229Link(Properties properties){
RO10229Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO10229Link_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO10229Link).click(RO10229Link).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO10229Link_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO10229Link);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO10229Link(){
return RO10229Link.getText();
}

public void assertText_RO10229Link(String expectedValue){
Assert.assertEquals(expectedValue, RO10229Link.getText());
}

public boolean verifyText_RO10229Link(String expectedValue){
if(RO10229Link.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO10229Link(String attributeName, String expectedValue){
if(RO10229Link.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO10229Link(WebDriver driver, Properties properties){
if (getElement_RO10229Link(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO10229Link");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO10229Link(driver, properties)==null) return null;
}
RO10229Link.isDisplayed();
return RO10229Link;
}

public WebElement verifyEnabled_RO10229Link(Properties properties) throws Exception {
try{
RO10229Link.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO10229Link.isEnabled()) {
throw new Exception("RO10229Link is not Enabled");
}
return RO10229Link;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO10229Link(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO10229Link");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO10229Link(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO10229Link).perform();
RO10229Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RO10229OrgTextBox(String expectedValue, long millis) throws Exception {
RO10229OrgTextBox.clear();
if(expectedValue.trim().length()>0){
RO10229OrgTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO10229OrgTextBox(Properties properties){
RO10229OrgTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO10229OrgTextBox(Properties properties){
RO10229OrgTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO10229OrgTextBox(){
return RO10229OrgTextBox.getAttribute("value");
}

public void assertText_RO10229OrgTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO10229OrgTextBox.getText());
}

public boolean verifyText_RO10229OrgTextBox(String expectedValue){
if(RO10229OrgTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO10229OrgTextBox(String attributeName, String expectedValue){
if(RO10229OrgTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO10229OrgTextBox(WebDriver driver, Properties properties){
if (getElement_RO10229OrgTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO10229OrgTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO10229OrgTextBox(driver, properties)==null) return null;
}
RO10229OrgTextBox.isDisplayed();
return RO10229OrgTextBox;
}

public WebElement verifyEnabled_RO10229OrgTextBox(Properties properties) throws Exception {
try{
RO10229OrgTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO10229OrgTextBox.isEnabled()) {
throw new Exception("RO10229OrgTextBox is not Enabled");
}
return RO10229OrgTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO10229OrgTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO10229OrgTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO10229OrgTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO10229OrgTextBox).perform();
RO10229OrgTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RO10229AccNameTextBox(String expectedValue, long millis) throws Exception {
RO10229AccNameTextBox.clear();
if(expectedValue.trim().length()>0){
RO10229AccNameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO10229AccNameTextBox(Properties properties){
RO10229AccNameTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO10229AccNameTextBox(Properties properties){
RO10229AccNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO10229AccNameTextBox(){
return RO10229AccNameTextBox.getAttribute("value");
}

public void assertText_RO10229AccNameTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO10229AccNameTextBox.getText());
}

public boolean verifyText_RO10229AccNameTextBox(String expectedValue){
if(RO10229AccNameTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO10229AccNameTextBox(String attributeName, String expectedValue){
if(RO10229AccNameTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO10229AccNameTextBox(WebDriver driver, Properties properties){
if (getElement_RO10229AccNameTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO10229AccNameTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO10229AccNameTextBox(driver, properties)==null) return null;
}
RO10229AccNameTextBox.isDisplayed();
return RO10229AccNameTextBox;
}

public WebElement verifyEnabled_RO10229AccNameTextBox(Properties properties) throws Exception {
try{
RO10229AccNameTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO10229AccNameTextBox.isEnabled()) {
throw new Exception("RO10229AccNameTextBox is not Enabled");
}
return RO10229AccNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO10229AccNameTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO10229AccNameTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO10229AccNameTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO10229AccNameTextBox).perform();
RO10229AccNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RO10229UserIDTextBox(String expectedValue, long millis) throws Exception {
RO10229UserIDTextBox.clear();
if(expectedValue.trim().length()>0){
RO10229UserIDTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO10229UserIDTextBox(Properties properties){
RO10229UserIDTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO10229UserIDTextBox(Properties properties){
RO10229UserIDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO10229UserIDTextBox(){
return RO10229UserIDTextBox.getAttribute("value");
}

public void assertText_RO10229UserIDTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO10229UserIDTextBox.getText());
}

public boolean verifyText_RO10229UserIDTextBox(String expectedValue){
if(RO10229UserIDTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO10229UserIDTextBox(String attributeName, String expectedValue){
if(RO10229UserIDTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO10229UserIDTextBox(WebDriver driver, Properties properties){
if (getElement_RO10229UserIDTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO10229UserIDTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO10229UserIDTextBox(driver, properties)==null) return null;
}
RO10229UserIDTextBox.isDisplayed();
return RO10229UserIDTextBox;
}

public WebElement verifyEnabled_RO10229UserIDTextBox(Properties properties) throws Exception {
try{
RO10229UserIDTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO10229UserIDTextBox.isEnabled()) {
throw new Exception("RO10229UserIDTextBox is not Enabled");
}
return RO10229UserIDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO10229UserIDTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO10229UserIDTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO10229UserIDTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO10229UserIDTextBox).perform();
RO10229UserIDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RO10229ClientIDTextBox(String expectedValue, long millis) throws Exception {
RO10229ClientIDTextBox.clear();
if(expectedValue.trim().length()>0){
RO10229ClientIDTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO10229ClientIDTextBox(Properties properties){
RO10229ClientIDTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO10229ClientIDTextBox(Properties properties){
RO10229ClientIDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO10229ClientIDTextBox(){
return RO10229ClientIDTextBox.getAttribute("value");
}

public void assertText_RO10229ClientIDTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO10229ClientIDTextBox.getText());
}

public boolean verifyText_RO10229ClientIDTextBox(String expectedValue){
if(RO10229ClientIDTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO10229ClientIDTextBox(String attributeName, String expectedValue){
if(RO10229ClientIDTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO10229ClientIDTextBox(WebDriver driver, Properties properties){
if (getElement_RO10229ClientIDTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO10229ClientIDTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO10229ClientIDTextBox(driver, properties)==null) return null;
}
RO10229ClientIDTextBox.isDisplayed();
return RO10229ClientIDTextBox;
}

public WebElement verifyEnabled_RO10229ClientIDTextBox(Properties properties) throws Exception {
try{
RO10229ClientIDTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO10229ClientIDTextBox.isEnabled()) {
throw new Exception("RO10229ClientIDTextBox is not Enabled");
}
return RO10229ClientIDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO10229ClientIDTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO10229ClientIDTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO10229ClientIDTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO10229ClientIDTextBox).perform();
RO10229ClientIDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RO10229AvailableBussTextBox(String expectedValue, long millis) throws Exception {
RO10229AvailableBussTextBox.clear();
if(expectedValue.trim().length()>0){
RO10229AvailableBussTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO10229AvailableBussTextBox(Properties properties){
RO10229AvailableBussTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO10229AvailableBussTextBox(Properties properties){
RO10229AvailableBussTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO10229AvailableBussTextBox(){
return RO10229AvailableBussTextBox.getAttribute("value");
}

public void assertText_RO10229AvailableBussTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO10229AvailableBussTextBox.getText());
}

public boolean verifyText_RO10229AvailableBussTextBox(String expectedValue){
if(RO10229AvailableBussTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO10229AvailableBussTextBox(String attributeName, String expectedValue){
if(RO10229AvailableBussTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO10229AvailableBussTextBox(WebDriver driver, Properties properties){
if (getElement_RO10229AvailableBussTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO10229AvailableBussTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO10229AvailableBussTextBox(driver, properties)==null) return null;
}
RO10229AvailableBussTextBox.isDisplayed();
return RO10229AvailableBussTextBox;
}

public WebElement verifyEnabled_RO10229AvailableBussTextBox(Properties properties) throws Exception {
try{
RO10229AvailableBussTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO10229AvailableBussTextBox.isEnabled()) {
throw new Exception("RO10229AvailableBussTextBox is not Enabled");
}
return RO10229AvailableBussTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO10229AvailableBussTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO10229AvailableBussTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO10229AvailableBussTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO10229AvailableBussTextBox).perform();
RO10229AvailableBussTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RO10229selectedBussTextBox(String expectedValue, long millis) throws Exception {
RO10229selectedBussTextBox.clear();
if(expectedValue.trim().length()>0){
RO10229selectedBussTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO10229selectedBussTextBox(Properties properties){
RO10229selectedBussTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO10229selectedBussTextBox(Properties properties){
RO10229selectedBussTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO10229selectedBussTextBox(){
return RO10229selectedBussTextBox.getAttribute("value");
}

public void assertText_RO10229selectedBussTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO10229selectedBussTextBox.getText());
}

public boolean verifyText_RO10229selectedBussTextBox(String expectedValue){
if(RO10229selectedBussTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO10229selectedBussTextBox(String attributeName, String expectedValue){
if(RO10229selectedBussTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO10229selectedBussTextBox(WebDriver driver, Properties properties){
if (getElement_RO10229selectedBussTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO10229selectedBussTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO10229selectedBussTextBox(driver, properties)==null) return null;
}
RO10229selectedBussTextBox.isDisplayed();
return RO10229selectedBussTextBox;
}

public WebElement verifyEnabled_RO10229selectedBussTextBox(Properties properties) throws Exception {
try{
RO10229selectedBussTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO10229selectedBussTextBox.isEnabled()) {
throw new Exception("RO10229selectedBussTextBox is not Enabled");
}
return RO10229selectedBussTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO10229selectedBussTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO10229selectedBussTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO10229selectedBussTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO10229selectedBussTextBox).perform();
RO10229selectedBussTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO6000Link(Properties properties){
RO6000Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO6000Link_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO6000Link).click(RO6000Link).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO6000Link_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO6000Link);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO6000Link(){
return RO6000Link.getText();
}

public void assertText_RO6000Link(String expectedValue){
Assert.assertEquals(expectedValue, RO6000Link.getText());
}

public boolean verifyText_RO6000Link(String expectedValue){
if(RO6000Link.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO6000Link(String attributeName, String expectedValue){
if(RO6000Link.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO6000Link(WebDriver driver, Properties properties){
if (getElement_RO6000Link(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO6000Link");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO6000Link(driver, properties)==null) return null;
}
RO6000Link.isDisplayed();
return RO6000Link;
}

public WebElement verifyEnabled_RO6000Link(Properties properties) throws Exception {
try{
RO6000Link.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO6000Link.isEnabled()) {
throw new Exception("RO6000Link is not Enabled");
}
return RO6000Link;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO6000Link(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO6000Link");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO6000Link(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO6000Link).perform();
RO6000Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO6000SchoolLabel(Properties properties){
RO6000SchoolLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO6000SchoolLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO6000SchoolLabel).click(RO6000SchoolLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO6000SchoolLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO6000SchoolLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO6000SchoolLabel(){
return RO6000SchoolLabel.getText();
}

public void assertText_RO6000SchoolLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO6000SchoolLabel.getText());
}

public boolean verifyText_RO6000SchoolLabel(String expectedValue){
if(RO6000SchoolLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO6000SchoolLabel(String attributeName, String expectedValue){
if(RO6000SchoolLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO6000SchoolLabel(WebDriver driver, Properties properties){
if (getElement_RO6000SchoolLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO6000SchoolLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO6000SchoolLabel(driver, properties)==null) return null;
}
RO6000SchoolLabel.isDisplayed();
return RO6000SchoolLabel;
}

public WebElement verifyEnabled_RO6000SchoolLabel(Properties properties) throws Exception {
try{
RO6000SchoolLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO6000SchoolLabel.isEnabled()) {
throw new Exception("RO6000SchoolLabel is not Enabled");
}
return RO6000SchoolLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO6000SchoolLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO6000SchoolLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO6000SchoolLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO6000SchoolLabel).perform();
RO6000SchoolLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO6000SchoolList(String attributeName, String expectedValue){
if(RO6000SchoolList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO6000SchoolList(WebDriver driver, Properties properties){
if (getElement_RO6000SchoolList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO6000SchoolList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO6000SchoolList(driver, properties)==null) return null;
}
RO6000SchoolList.isDisplayed();
return RO6000SchoolList;
}

public WebElement verifyEnabled_RO6000SchoolList(Properties properties) throws Exception {
try{
RO6000SchoolList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO6000SchoolList.isEnabled()) {
throw new Exception("RO6000SchoolList is not Enabled");
}
return RO6000SchoolList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO6000SchoolList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO6000SchoolList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO6000SchoolList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO6000SchoolList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO6000SchoolList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO6000SchoolList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO6000GradeLabel(Properties properties){
RO6000GradeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO6000GradeLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO6000GradeLabel).click(RO6000GradeLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO6000GradeLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO6000GradeLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO6000GradeLabel(){
return RO6000GradeLabel.getText();
}

public void assertText_RO6000GradeLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO6000GradeLabel.getText());
}

public boolean verifyText_RO6000GradeLabel(String expectedValue){
if(RO6000GradeLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO6000GradeLabel(String attributeName, String expectedValue){
if(RO6000GradeLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO6000GradeLabel(WebDriver driver, Properties properties){
if (getElement_RO6000GradeLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO6000GradeLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO6000GradeLabel(driver, properties)==null) return null;
}
RO6000GradeLabel.isDisplayed();
return RO6000GradeLabel;
}

public WebElement verifyEnabled_RO6000GradeLabel(Properties properties) throws Exception {
try{
RO6000GradeLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO6000GradeLabel.isEnabled()) {
throw new Exception("RO6000GradeLabel is not Enabled");
}
return RO6000GradeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO6000GradeLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO6000GradeLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO6000GradeLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO6000GradeLabel).perform();
RO6000GradeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO6000GradeList(String attributeName, String expectedValue){
if(RO6000GradeList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO6000GradeList(WebDriver driver, Properties properties){
if (getElement_RO6000GradeList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO6000GradeList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO6000GradeList(driver, properties)==null) return null;
}
RO6000GradeList.isDisplayed();
return RO6000GradeList;
}

public WebElement verifyEnabled_RO6000GradeList(Properties properties) throws Exception {
try{
RO6000GradeList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO6000GradeList.isEnabled()) {
throw new Exception("RO6000GradeList is not Enabled");
}
return RO6000GradeList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO6000GradeList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO6000GradeList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO6000GradeList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO6000GradeList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO6000GradeList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO6000GradeList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RO6000ClassTextBox(String expectedValue, long millis) throws Exception {
RO6000ClassTextBox.clear();
if(expectedValue.trim().length()>0){
RO6000ClassTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO6000ClassTextBox(Properties properties){
RO6000ClassTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO6000ClassTextBox(Properties properties){
RO6000ClassTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO6000ClassTextBox(){
return RO6000ClassTextBox.getAttribute("value");
}

public void assertText_RO6000ClassTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO6000ClassTextBox.getText());
}

public boolean verifyText_RO6000ClassTextBox(String expectedValue){
if(RO6000ClassTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO6000ClassTextBox(String attributeName, String expectedValue){
if(RO6000ClassTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO6000ClassTextBox(WebDriver driver, Properties properties){
if (getElement_RO6000ClassTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO6000ClassTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO6000ClassTextBox(driver, properties)==null) return null;
}
RO6000ClassTextBox.isDisplayed();
return RO6000ClassTextBox;
}

public WebElement verifyEnabled_RO6000ClassTextBox(Properties properties) throws Exception {
try{
RO6000ClassTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO6000ClassTextBox.isEnabled()) {
throw new Exception("RO6000ClassTextBox is not Enabled");
}
return RO6000ClassTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO6000ClassTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO6000ClassTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO6000ClassTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO6000ClassTextBox).perform();
RO6000ClassTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO6000PreMappingValuesLabel(Properties properties){
RO6000PreMappingValuesLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO6000PreMappingValuesLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO6000PreMappingValuesLabel).click(RO6000PreMappingValuesLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO6000PreMappingValuesLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO6000PreMappingValuesLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO6000PreMappingValuesLabel(){
return RO6000PreMappingValuesLabel.getText();
}

public void assertText_RO6000PreMappingValuesLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO6000PreMappingValuesLabel.getText());
}

public boolean verifyText_RO6000PreMappingValuesLabel(String expectedValue){
if(RO6000PreMappingValuesLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO6000PreMappingValuesLabel(String attributeName, String expectedValue){
if(RO6000PreMappingValuesLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO6000PreMappingValuesLabel(WebDriver driver, Properties properties){
if (getElement_RO6000PreMappingValuesLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO6000PreMappingValuesLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO6000PreMappingValuesLabel(driver, properties)==null) return null;
}
RO6000PreMappingValuesLabel.isDisplayed();
return RO6000PreMappingValuesLabel;
}

public WebElement verifyEnabled_RO6000PreMappingValuesLabel(Properties properties) throws Exception {
try{
RO6000PreMappingValuesLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO6000PreMappingValuesLabel.isEnabled()) {
throw new Exception("RO6000PreMappingValuesLabel is not Enabled");
}
return RO6000PreMappingValuesLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO6000PreMappingValuesLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO6000PreMappingValuesLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO6000PreMappingValuesLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO6000PreMappingValuesLabel).perform();
RO6000PreMappingValuesLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO6000PreMappingValuesList(String attributeName, String expectedValue){
if(RO6000PreMappingValuesList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO6000PreMappingValuesList(WebDriver driver, Properties properties){
if (getElement_RO6000PreMappingValuesList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO6000PreMappingValuesList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO6000PreMappingValuesList(driver, properties)==null) return null;
}
RO6000PreMappingValuesList.isDisplayed();
return RO6000PreMappingValuesList;
}

public WebElement verifyEnabled_RO6000PreMappingValuesList(Properties properties) throws Exception {
try{
RO6000PreMappingValuesList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO6000PreMappingValuesList.isEnabled()) {
throw new Exception("RO6000PreMappingValuesList is not Enabled");
}
return RO6000PreMappingValuesList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO6000PreMappingValuesList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO6000PreMappingValuesList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO6000PreMappingValuesList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO6000PreMappingValuesList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO6000PreMappingValuesList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO6000PreMappingValuesList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO6000GenderOutputLabel(Properties properties){
RO6000GenderOutputLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO6000GenderOutputLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO6000GenderOutputLabel).click(RO6000GenderOutputLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO6000GenderOutputLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO6000GenderOutputLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO6000GenderOutputLabel(){
return RO6000GenderOutputLabel.getText();
}

public void assertText_RO6000GenderOutputLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO6000GenderOutputLabel.getText());
}

public boolean verifyText_RO6000GenderOutputLabel(String expectedValue){
if(RO6000GenderOutputLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO6000GenderOutputLabel(String attributeName, String expectedValue){
if(RO6000GenderOutputLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO6000GenderOutputLabel(WebDriver driver, Properties properties){
if (getElement_RO6000GenderOutputLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO6000GenderOutputLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO6000GenderOutputLabel(driver, properties)==null) return null;
}
RO6000GenderOutputLabel.isDisplayed();
return RO6000GenderOutputLabel;
}

public WebElement verifyEnabled_RO6000GenderOutputLabel(Properties properties) throws Exception {
try{
RO6000GenderOutputLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO6000GenderOutputLabel.isEnabled()) {
throw new Exception("RO6000GenderOutputLabel is not Enabled");
}
return RO6000GenderOutputLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO6000GenderOutputLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO6000GenderOutputLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO6000GenderOutputLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO6000GenderOutputLabel).perform();
RO6000GenderOutputLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO6000GenderOutputList(String attributeName, String expectedValue){
if(RO6000GenderOutputList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO6000GenderOutputList(WebDriver driver, Properties properties){
if (getElement_RO6000GenderOutputList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO6000GenderOutputList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO6000GenderOutputList(driver, properties)==null) return null;
}
RO6000GenderOutputList.isDisplayed();
return RO6000GenderOutputList;
}

public WebElement verifyEnabled_RO6000GenderOutputList(Properties properties) throws Exception {
try{
RO6000GenderOutputList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO6000GenderOutputList.isEnabled()) {
throw new Exception("RO6000GenderOutputList is not Enabled");
}
return RO6000GenderOutputList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO6000GenderOutputList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO6000GenderOutputList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO6000GenderOutputList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO6000GenderOutputList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO6000GenderOutputList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO6000GenderOutputList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO6016Link(Properties properties){
RO6016Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO6016Link_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO6016Link).click(RO6016Link).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO6016Link_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO6016Link);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO6016Link(){
return RO6016Link.getText();
}

public void assertText_RO6016Link(String expectedValue){
Assert.assertEquals(expectedValue, RO6016Link.getText());
}

public boolean verifyText_RO6016Link(String expectedValue){
if(RO6016Link.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO6016Link(String attributeName, String expectedValue){
if(RO6016Link.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO6016Link(WebDriver driver, Properties properties){
if (getElement_RO6016Link(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO6016Link");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO6016Link(driver, properties)==null) return null;
}
RO6016Link.isDisplayed();
return RO6016Link;
}

public WebElement verifyEnabled_RO6016Link(Properties properties) throws Exception {
try{
RO6016Link.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO6016Link.isEnabled()) {
throw new Exception("RO6016Link is not Enabled");
}
return RO6016Link;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO6016Link(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO6016Link");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO6016Link(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO6016Link).perform();
RO6016Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO6016BabyBirthEventLabel(Properties properties){
RO6016BabyBirthEventLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO6016BabyBirthEventLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO6016BabyBirthEventLabel).click(RO6016BabyBirthEventLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO6016BabyBirthEventLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO6016BabyBirthEventLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO6016BabyBirthEventLabel(){
return RO6016BabyBirthEventLabel.getText();
}

public void assertText_RO6016BabyBirthEventLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO6016BabyBirthEventLabel.getText());
}

public boolean verifyText_RO6016BabyBirthEventLabel(String expectedValue){
if(RO6016BabyBirthEventLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO6016BabyBirthEventLabel(String attributeName, String expectedValue){
if(RO6016BabyBirthEventLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO6016BabyBirthEventLabel(WebDriver driver, Properties properties){
if (getElement_RO6016BabyBirthEventLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO6016BabyBirthEventLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO6016BabyBirthEventLabel(driver, properties)==null) return null;
}
RO6016BabyBirthEventLabel.isDisplayed();
return RO6016BabyBirthEventLabel;
}

public WebElement verifyEnabled_RO6016BabyBirthEventLabel(Properties properties) throws Exception {
try{
RO6016BabyBirthEventLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO6016BabyBirthEventLabel.isEnabled()) {
throw new Exception("RO6016BabyBirthEventLabel is not Enabled");
}
return RO6016BabyBirthEventLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO6016BabyBirthEventLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO6016BabyBirthEventLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO6016BabyBirthEventLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO6016BabyBirthEventLabel).perform();
RO6016BabyBirthEventLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO6016BabyBirthEventList(String attributeName, String expectedValue){
if(RO6016BabyBirthEventList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO6016BabyBirthEventList(WebDriver driver, Properties properties){
if (getElement_RO6016BabyBirthEventList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO6016BabyBirthEventList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO6016BabyBirthEventList(driver, properties)==null) return null;
}
RO6016BabyBirthEventList.isDisplayed();
return RO6016BabyBirthEventList;
}

public WebElement verifyEnabled_RO6016BabyBirthEventList(Properties properties) throws Exception {
try{
RO6016BabyBirthEventList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO6016BabyBirthEventList.isEnabled()) {
throw new Exception("RO6016BabyBirthEventList is not Enabled");
}
return RO6016BabyBirthEventList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO6016BabyBirthEventList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO6016BabyBirthEventList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO6016BabyBirthEventList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO6016BabyBirthEventList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO6016BabyBirthEventList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO6016BabyBirthEventList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO6016SDLLabel(Properties properties){
RO6016SDLLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO6016SDLLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO6016SDLLabel).click(RO6016SDLLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO6016SDLLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO6016SDLLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO6016SDLLabel(){
return RO6016SDLLabel.getText();
}

public void assertText_RO6016SDLLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO6016SDLLabel.getText());
}

public boolean verifyText_RO6016SDLLabel(String expectedValue){
if(RO6016SDLLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO6016SDLLabel(String attributeName, String expectedValue){
if(RO6016SDLLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO6016SDLLabel(WebDriver driver, Properties properties){
if (getElement_RO6016SDLLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO6016SDLLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO6016SDLLabel(driver, properties)==null) return null;
}
RO6016SDLLabel.isDisplayed();
return RO6016SDLLabel;
}

public WebElement verifyEnabled_RO6016SDLLabel(Properties properties) throws Exception {
try{
RO6016SDLLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO6016SDLLabel.isEnabled()) {
throw new Exception("RO6016SDLLabel is not Enabled");
}
return RO6016SDLLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO6016SDLLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO6016SDLLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO6016SDLLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO6016SDLLabel).perform();
RO6016SDLLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO6016SDLList(String attributeName, String expectedValue){
if(RO6016SDLList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO6016SDLList(WebDriver driver, Properties properties){
if (getElement_RO6016SDLList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO6016SDLList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO6016SDLList(driver, properties)==null) return null;
}
RO6016SDLList.isDisplayed();
return RO6016SDLList;
}

public WebElement verifyEnabled_RO6016SDLList(Properties properties) throws Exception {
try{
RO6016SDLList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO6016SDLList.isEnabled()) {
throw new Exception("RO6016SDLList is not Enabled");
}
return RO6016SDLList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO6016SDLList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO6016SDLList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO6016SDLList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO6016SDLList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO6016SDLList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO6016SDLList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO6016SchoolLabel(Properties properties){
RO6016SchoolLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO6016SchoolLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO6016SchoolLabel).click(RO6016SchoolLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO6016SchoolLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO6016SchoolLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO6016SchoolLabel(){
return RO6016SchoolLabel.getText();
}

public void assertText_RO6016SchoolLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO6016SchoolLabel.getText());
}

public boolean verifyText_RO6016SchoolLabel(String expectedValue){
if(RO6016SchoolLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO6016SchoolLabel(String attributeName, String expectedValue){
if(RO6016SchoolLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO6016SchoolLabel(WebDriver driver, Properties properties){
if (getElement_RO6016SchoolLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO6016SchoolLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO6016SchoolLabel(driver, properties)==null) return null;
}
RO6016SchoolLabel.isDisplayed();
return RO6016SchoolLabel;
}

public WebElement verifyEnabled_RO6016SchoolLabel(Properties properties) throws Exception {
try{
RO6016SchoolLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO6016SchoolLabel.isEnabled()) {
throw new Exception("RO6016SchoolLabel is not Enabled");
}
return RO6016SchoolLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO6016SchoolLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO6016SchoolLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO6016SchoolLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO6016SchoolLabel).perform();
RO6016SchoolLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO6016SchoolList(String attributeName, String expectedValue){
if(RO6016SchoolList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO6016SchoolList(WebDriver driver, Properties properties){
if (getElement_RO6016SchoolList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO6016SchoolList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO6016SchoolList(driver, properties)==null) return null;
}
RO6016SchoolList.isDisplayed();
return RO6016SchoolList;
}

public WebElement verifyEnabled_RO6016SchoolList(Properties properties) throws Exception {
try{
RO6016SchoolList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO6016SchoolList.isEnabled()) {
throw new Exception("RO6016SchoolList is not Enabled");
}
return RO6016SchoolList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO6016SchoolList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO6016SchoolList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO6016SchoolList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO6016SchoolList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO6016SchoolList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO6016SchoolList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO6016SchoolYearLabel(Properties properties){
RO6016SchoolYearLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO6016SchoolYearLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO6016SchoolYearLabel).click(RO6016SchoolYearLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO6016SchoolYearLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO6016SchoolYearLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO6016SchoolYearLabel(){
return RO6016SchoolYearLabel.getText();
}

public void assertText_RO6016SchoolYearLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO6016SchoolYearLabel.getText());
}

public boolean verifyText_RO6016SchoolYearLabel(String expectedValue){
if(RO6016SchoolYearLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO6016SchoolYearLabel(String attributeName, String expectedValue){
if(RO6016SchoolYearLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO6016SchoolYearLabel(WebDriver driver, Properties properties){
if (getElement_RO6016SchoolYearLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO6016SchoolYearLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO6016SchoolYearLabel(driver, properties)==null) return null;
}
RO6016SchoolYearLabel.isDisplayed();
return RO6016SchoolYearLabel;
}

public WebElement verifyEnabled_RO6016SchoolYearLabel(Properties properties) throws Exception {
try{
RO6016SchoolYearLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO6016SchoolYearLabel.isEnabled()) {
throw new Exception("RO6016SchoolYearLabel is not Enabled");
}
return RO6016SchoolYearLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO6016SchoolYearLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO6016SchoolYearLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO6016SchoolYearLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO6016SchoolYearLabel).perform();
RO6016SchoolYearLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO6016SchoolYearList(String attributeName, String expectedValue){
if(RO6016SchoolYearList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO6016SchoolYearList(WebDriver driver, Properties properties){
if (getElement_RO6016SchoolYearList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO6016SchoolYearList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO6016SchoolYearList(driver, properties)==null) return null;
}
RO6016SchoolYearList.isDisplayed();
return RO6016SchoolYearList;
}

public WebElement verifyEnabled_RO6016SchoolYearList(Properties properties) throws Exception {
try{
RO6016SchoolYearList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO6016SchoolYearList.isEnabled()) {
throw new Exception("RO6016SchoolYearList is not Enabled");
}
return RO6016SchoolYearList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO6016SchoolYearList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO6016SchoolYearList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO6016SchoolYearList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO6016SchoolYearList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO6016SchoolYearList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO6016SchoolYearList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO6016GradeLabel(Properties properties){
RO6016GradeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO6016GradeLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO6016GradeLabel).click(RO6016GradeLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO6016GradeLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO6016GradeLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO6016GradeLabel(){
return RO6016GradeLabel.getText();
}

public void assertText_RO6016GradeLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO6016GradeLabel.getText());
}

public boolean verifyText_RO6016GradeLabel(String expectedValue){
if(RO6016GradeLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO6016GradeLabel(String attributeName, String expectedValue){
if(RO6016GradeLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO6016GradeLabel(WebDriver driver, Properties properties){
if (getElement_RO6016GradeLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO6016GradeLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO6016GradeLabel(driver, properties)==null) return null;
}
RO6016GradeLabel.isDisplayed();
return RO6016GradeLabel;
}

public WebElement verifyEnabled_RO6016GradeLabel(Properties properties) throws Exception {
try{
RO6016GradeLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO6016GradeLabel.isEnabled()) {
throw new Exception("RO6016GradeLabel is not Enabled");
}
return RO6016GradeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO6016GradeLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO6016GradeLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO6016GradeLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO6016GradeLabel).perform();
RO6016GradeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO6016GradeList(String attributeName, String expectedValue){
if(RO6016GradeList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO6016GradeList(WebDriver driver, Properties properties){
if (getElement_RO6016GradeList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO6016GradeList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO6016GradeList(driver, properties)==null) return null;
}
RO6016GradeList.isDisplayed();
return RO6016GradeList;
}

public WebElement verifyEnabled_RO6016GradeList(Properties properties) throws Exception {
try{
RO6016GradeList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO6016GradeList.isEnabled()) {
throw new Exception("RO6016GradeList is not Enabled");
}
return RO6016GradeList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO6016GradeList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO6016GradeList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO6016GradeList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO6016GradeList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO6016GradeList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO6016GradeList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO6016HCNLabel(Properties properties){
RO6016HCNLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO6016HCNLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO6016HCNLabel).click(RO6016HCNLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO6016HCNLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO6016HCNLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO6016HCNLabel(){
return RO6016HCNLabel.getText();
}

public void assertText_RO6016HCNLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO6016HCNLabel.getText());
}

public boolean verifyText_RO6016HCNLabel(String expectedValue){
if(RO6016HCNLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO6016HCNLabel(String attributeName, String expectedValue){
if(RO6016HCNLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO6016HCNLabel(WebDriver driver, Properties properties){
if (getElement_RO6016HCNLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO6016HCNLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO6016HCNLabel(driver, properties)==null) return null;
}
RO6016HCNLabel.isDisplayed();
return RO6016HCNLabel;
}

public WebElement verifyEnabled_RO6016HCNLabel(Properties properties) throws Exception {
try{
RO6016HCNLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO6016HCNLabel.isEnabled()) {
throw new Exception("RO6016HCNLabel is not Enabled");
}
return RO6016HCNLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO6016HCNLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO6016HCNLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO6016HCNLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO6016HCNLabel).perform();
RO6016HCNLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO6016HCNList(String attributeName, String expectedValue){
if(RO6016HCNList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO6016HCNList(WebDriver driver, Properties properties){
if (getElement_RO6016HCNList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO6016HCNList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO6016HCNList(driver, properties)==null) return null;
}
RO6016HCNList.isDisplayed();
return RO6016HCNList;
}

public WebElement verifyEnabled_RO6016HCNList(Properties properties) throws Exception {
try{
RO6016HCNList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO6016HCNList.isEnabled()) {
throw new Exception("RO6016HCNList is not Enabled");
}
return RO6016HCNList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO6016HCNList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO6016HCNList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO6016HCNList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO6016HCNList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO6016HCNList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO6016HCNList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO6016StudentIDLabel(Properties properties){
RO6016StudentIDLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO6016StudentIDLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO6016StudentIDLabel).click(RO6016StudentIDLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO6016StudentIDLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO6016StudentIDLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO6016StudentIDLabel(){
return RO6016StudentIDLabel.getText();
}

public void assertText_RO6016StudentIDLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO6016StudentIDLabel.getText());
}

public boolean verifyText_RO6016StudentIDLabel(String expectedValue){
if(RO6016StudentIDLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO6016StudentIDLabel(String attributeName, String expectedValue){
if(RO6016StudentIDLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO6016StudentIDLabel(WebDriver driver, Properties properties){
if (getElement_RO6016StudentIDLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO6016StudentIDLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO6016StudentIDLabel(driver, properties)==null) return null;
}
RO6016StudentIDLabel.isDisplayed();
return RO6016StudentIDLabel;
}

public WebElement verifyEnabled_RO6016StudentIDLabel(Properties properties) throws Exception {
try{
RO6016StudentIDLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO6016StudentIDLabel.isEnabled()) {
throw new Exception("RO6016StudentIDLabel is not Enabled");
}
return RO6016StudentIDLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO6016StudentIDLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO6016StudentIDLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO6016StudentIDLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO6016StudentIDLabel).perform();
RO6016StudentIDLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO6016StudentIDList(String attributeName, String expectedValue){
if(RO6016StudentIDList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO6016StudentIDList(WebDriver driver, Properties properties){
if (getElement_RO6016StudentIDList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO6016StudentIDList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO6016StudentIDList(driver, properties)==null) return null;
}
RO6016StudentIDList.isDisplayed();
return RO6016StudentIDList;
}

public WebElement verifyEnabled_RO6016StudentIDList(Properties properties) throws Exception {
try{
RO6016StudentIDList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO6016StudentIDList.isEnabled()) {
throw new Exception("RO6016StudentIDList is not Enabled");
}
return RO6016StudentIDList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO6016StudentIDList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO6016StudentIDList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO6016StudentIDList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO6016StudentIDList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO6016StudentIDList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO6016StudentIDList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO6016BLink(Properties properties){
RO6016BLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO6016BLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO6016BLink).click(RO6016BLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO6016BLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO6016BLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO6016BLink(){
return RO6016BLink.getText();
}

public void assertText_RO6016BLink(String expectedValue){
Assert.assertEquals(expectedValue, RO6016BLink.getText());
}

public boolean verifyText_RO6016BLink(String expectedValue){
if(RO6016BLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO6016BLink(String attributeName, String expectedValue){
if(RO6016BLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO6016BLink(WebDriver driver, Properties properties){
if (getElement_RO6016BLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO6016BLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO6016BLink(driver, properties)==null) return null;
}
RO6016BLink.isDisplayed();
return RO6016BLink;
}

public WebElement verifyEnabled_RO6016BLink(Properties properties) throws Exception {
try{
RO6016BLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO6016BLink.isEnabled()) {
throw new Exception("RO6016BLink is not Enabled");
}
return RO6016BLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO6016BLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO6016BLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO6016BLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO6016BLink).perform();
RO6016BLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO6016BWordRadioButton(String attributeName, String expectedValue){
if(RO6016BWordRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO6016BWordRadioButton(WebDriver driver, Properties properties){
if (getElement_RO6016BWordRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO6016BWordRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO6016BWordRadioButton(driver, properties)==null) return null;
}
RO6016BWordRadioButton.isDisplayed();
return RO6016BWordRadioButton;
}

public WebElement verifyEnabled_RO6016BWordRadioButton(Properties properties) throws Exception {
try{
RO6016BWordRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO6016BWordRadioButton.isEnabled()) {
throw new Exception("RO6016BWordRadioButton is not Enabled");
}
return RO6016BWordRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO6016BWordRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO6016BWordRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO6016BWordRadioButton(Properties properties){
if(!RO6016BWordRadioButton.isSelected()){
RO6016BWordRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO6016BWordRadioButton(){
return RO6016BWordRadioButton.isSelected();
}

public void click_RO6016BSchoolLabel(Properties properties){
RO6016BSchoolLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO6016BSchoolLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO6016BSchoolLabel).click(RO6016BSchoolLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO6016BSchoolLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO6016BSchoolLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO6016BSchoolLabel(){
return RO6016BSchoolLabel.getText();
}

public void assertText_RO6016BSchoolLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO6016BSchoolLabel.getText());
}

public boolean verifyText_RO6016BSchoolLabel(String expectedValue){
if(RO6016BSchoolLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO6016BSchoolLabel(String attributeName, String expectedValue){
if(RO6016BSchoolLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO6016BSchoolLabel(WebDriver driver, Properties properties){
if (getElement_RO6016BSchoolLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO6016BSchoolLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO6016BSchoolLabel(driver, properties)==null) return null;
}
RO6016BSchoolLabel.isDisplayed();
return RO6016BSchoolLabel;
}

public WebElement verifyEnabled_RO6016BSchoolLabel(Properties properties) throws Exception {
try{
RO6016BSchoolLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO6016BSchoolLabel.isEnabled()) {
throw new Exception("RO6016BSchoolLabel is not Enabled");
}
return RO6016BSchoolLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO6016BSchoolLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO6016BSchoolLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO6016BSchoolLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO6016BSchoolLabel).perform();
RO6016BSchoolLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO6016BSchoolList(String attributeName, String expectedValue){
if(RO6016BSchoolList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO6016BSchoolList(WebDriver driver, Properties properties){
if (getElement_RO6016BSchoolList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO6016BSchoolList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO6016BSchoolList(driver, properties)==null) return null;
}
RO6016BSchoolList.isDisplayed();
return RO6016BSchoolList;
}

public WebElement verifyEnabled_RO6016BSchoolList(Properties properties) throws Exception {
try{
RO6016BSchoolList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO6016BSchoolList.isEnabled()) {
throw new Exception("RO6016BSchoolList is not Enabled");
}
return RO6016BSchoolList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO6016BSchoolList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO6016BSchoolList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO6016BSchoolList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO6016BSchoolList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO6016BSchoolList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO6016BSchoolList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO6016BSchoolYearLabel(Properties properties){
RO6016BSchoolYearLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO6016BSchoolYearLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO6016BSchoolYearLabel).click(RO6016BSchoolYearLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO6016BSchoolYearLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO6016BSchoolYearLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO6016BSchoolYearLabel(){
return RO6016BSchoolYearLabel.getText();
}

public void assertText_RO6016BSchoolYearLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO6016BSchoolYearLabel.getText());
}

public boolean verifyText_RO6016BSchoolYearLabel(String expectedValue){
if(RO6016BSchoolYearLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO6016BSchoolYearLabel(String attributeName, String expectedValue){
if(RO6016BSchoolYearLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO6016BSchoolYearLabel(WebDriver driver, Properties properties){
if (getElement_RO6016BSchoolYearLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO6016BSchoolYearLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO6016BSchoolYearLabel(driver, properties)==null) return null;
}
RO6016BSchoolYearLabel.isDisplayed();
return RO6016BSchoolYearLabel;
}

public WebElement verifyEnabled_RO6016BSchoolYearLabel(Properties properties) throws Exception {
try{
RO6016BSchoolYearLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO6016BSchoolYearLabel.isEnabled()) {
throw new Exception("RO6016BSchoolYearLabel is not Enabled");
}
return RO6016BSchoolYearLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO6016BSchoolYearLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO6016BSchoolYearLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO6016BSchoolYearLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO6016BSchoolYearLabel).perform();
RO6016BSchoolYearLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO6016BSchoolYearList(String attributeName, String expectedValue){
if(RO6016BSchoolYearList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO6016BSchoolYearList(WebDriver driver, Properties properties){
if (getElement_RO6016BSchoolYearList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO6016BSchoolYearList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO6016BSchoolYearList(driver, properties)==null) return null;
}
RO6016BSchoolYearList.isDisplayed();
return RO6016BSchoolYearList;
}

public WebElement verifyEnabled_RO6016BSchoolYearList(Properties properties) throws Exception {
try{
RO6016BSchoolYearList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO6016BSchoolYearList.isEnabled()) {
throw new Exception("RO6016BSchoolYearList is not Enabled");
}
return RO6016BSchoolYearList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO6016BSchoolYearList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO6016BSchoolYearList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO6016BSchoolYearList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO6016BSchoolYearList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO6016BSchoolYearList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO6016BSchoolYearList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO6016BGradeLabel(Properties properties){
RO6016BGradeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO6016BGradeLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO6016BGradeLabel).click(RO6016BGradeLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO6016BGradeLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO6016BGradeLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO6016BGradeLabel(){
return RO6016BGradeLabel.getText();
}

public void assertText_RO6016BGradeLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO6016BGradeLabel.getText());
}

public boolean verifyText_RO6016BGradeLabel(String expectedValue){
if(RO6016BGradeLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO6016BGradeLabel(String attributeName, String expectedValue){
if(RO6016BGradeLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO6016BGradeLabel(WebDriver driver, Properties properties){
if (getElement_RO6016BGradeLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO6016BGradeLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO6016BGradeLabel(driver, properties)==null) return null;
}
RO6016BGradeLabel.isDisplayed();
return RO6016BGradeLabel;
}

public WebElement verifyEnabled_RO6016BGradeLabel(Properties properties) throws Exception {
try{
RO6016BGradeLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO6016BGradeLabel.isEnabled()) {
throw new Exception("RO6016BGradeLabel is not Enabled");
}
return RO6016BGradeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO6016BGradeLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO6016BGradeLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO6016BGradeLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO6016BGradeLabel).perform();
RO6016BGradeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO6016BGradeList(String attributeName, String expectedValue){
if(RO6016BGradeList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO6016BGradeList(WebDriver driver, Properties properties){
if (getElement_RO6016BGradeList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO6016BGradeList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO6016BGradeList(driver, properties)==null) return null;
}
RO6016BGradeList.isDisplayed();
return RO6016BGradeList;
}

public WebElement verifyEnabled_RO6016BGradeList(Properties properties) throws Exception {
try{
RO6016BGradeList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO6016BGradeList.isEnabled()) {
throw new Exception("RO6016BGradeList is not Enabled");
}
return RO6016BGradeList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO6016BGradeList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO6016BGradeList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO6016BGradeList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO6016BGradeList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO6016BGradeList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO6016BGradeList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO6800Link(Properties properties){
RO6800Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO6800Link_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO6800Link).click(RO6800Link).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO6800Link_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO6800Link);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO6800Link(){
return RO6800Link.getText();
}

public void assertText_RO6800Link(String expectedValue){
Assert.assertEquals(expectedValue, RO6800Link.getText());
}

public boolean verifyText_RO6800Link(String expectedValue){
if(RO6800Link.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO6800Link(String attributeName, String expectedValue){
if(RO6800Link.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO6800Link(WebDriver driver, Properties properties){
if (getElement_RO6800Link(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO6800Link");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO6800Link(driver, properties)==null) return null;
}
RO6800Link.isDisplayed();
return RO6800Link;
}

public WebElement verifyEnabled_RO6800Link(Properties properties) throws Exception {
try{
RO6800Link.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO6800Link.isEnabled()) {
throw new Exception("RO6800Link is not Enabled");
}
return RO6800Link;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO6800Link(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO6800Link");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO6800Link(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO6800Link).perform();
RO6800Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RO6800ClientIDTextBox(String expectedValue, long millis) throws Exception {
RO6800ClientIDTextBox.clear();
if(expectedValue.trim().length()>0){
RO6800ClientIDTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO6800ClientIDTextBox(Properties properties){
RO6800ClientIDTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO6800ClientIDTextBox(Properties properties){
RO6800ClientIDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO6800ClientIDTextBox(){
return RO6800ClientIDTextBox.getAttribute("value");
}

public void assertText_RO6800ClientIDTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO6800ClientIDTextBox.getText());
}

public boolean verifyText_RO6800ClientIDTextBox(String expectedValue){
if(RO6800ClientIDTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO6800ClientIDTextBox(String attributeName, String expectedValue){
if(RO6800ClientIDTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO6800ClientIDTextBox(WebDriver driver, Properties properties){
if (getElement_RO6800ClientIDTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO6800ClientIDTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO6800ClientIDTextBox(driver, properties)==null) return null;
}
RO6800ClientIDTextBox.isDisplayed();
return RO6800ClientIDTextBox;
}

public WebElement verifyEnabled_RO6800ClientIDTextBox(Properties properties) throws Exception {
try{
RO6800ClientIDTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO6800ClientIDTextBox.isEnabled()) {
throw new Exception("RO6800ClientIDTextBox is not Enabled");
}
return RO6800ClientIDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO6800ClientIDTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO6800ClientIDTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO6800ClientIDTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO6800ClientIDTextBox).perform();
RO6800ClientIDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RO6800MassImmsIDTextBox(String expectedValue, long millis) throws Exception {
RO6800MassImmsIDTextBox.clear();
if(expectedValue.trim().length()>0){
RO6800MassImmsIDTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO6800MassImmsIDTextBox(Properties properties){
RO6800MassImmsIDTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO6800MassImmsIDTextBox(Properties properties){
RO6800MassImmsIDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO6800MassImmsIDTextBox(){
return RO6800MassImmsIDTextBox.getAttribute("value");
}

public void assertText_RO6800MassImmsIDTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO6800MassImmsIDTextBox.getText());
}

public boolean verifyText_RO6800MassImmsIDTextBox(String expectedValue){
if(RO6800MassImmsIDTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO6800MassImmsIDTextBox(String attributeName, String expectedValue){
if(RO6800MassImmsIDTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO6800MassImmsIDTextBox(WebDriver driver, Properties properties){
if (getElement_RO6800MassImmsIDTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO6800MassImmsIDTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO6800MassImmsIDTextBox(driver, properties)==null) return null;
}
RO6800MassImmsIDTextBox.isDisplayed();
return RO6800MassImmsIDTextBox;
}

public WebElement verifyEnabled_RO6800MassImmsIDTextBox(Properties properties) throws Exception {
try{
RO6800MassImmsIDTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO6800MassImmsIDTextBox.isEnabled()) {
throw new Exception("RO6800MassImmsIDTextBox is not Enabled");
}
return RO6800MassImmsIDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO6800MassImmsIDTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO6800MassImmsIDTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO6800MassImmsIDTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO6800MassImmsIDTextBox).perform();
RO6800MassImmsIDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RO6800ResultSetIDTextBox(String expectedValue, long millis) throws Exception {
RO6800ResultSetIDTextBox.clear();
if(expectedValue.trim().length()>0){
RO6800ResultSetIDTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO6800ResultSetIDTextBox(Properties properties){
RO6800ResultSetIDTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO6800ResultSetIDTextBox(Properties properties){
RO6800ResultSetIDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO6800ResultSetIDTextBox(){
return RO6800ResultSetIDTextBox.getAttribute("value");
}

public void assertText_RO6800ResultSetIDTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO6800ResultSetIDTextBox.getText());
}

public boolean verifyText_RO6800ResultSetIDTextBox(String expectedValue){
if(RO6800ResultSetIDTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO6800ResultSetIDTextBox(String attributeName, String expectedValue){
if(RO6800ResultSetIDTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO6800ResultSetIDTextBox(WebDriver driver, Properties properties){
if (getElement_RO6800ResultSetIDTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO6800ResultSetIDTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO6800ResultSetIDTextBox(driver, properties)==null) return null;
}
RO6800ResultSetIDTextBox.isDisplayed();
return RO6800ResultSetIDTextBox;
}

public WebElement verifyEnabled_RO6800ResultSetIDTextBox(Properties properties) throws Exception {
try{
RO6800ResultSetIDTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO6800ResultSetIDTextBox.isEnabled()) {
throw new Exception("RO6800ResultSetIDTextBox is not Enabled");
}
return RO6800ResultSetIDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO6800ResultSetIDTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO6800ResultSetIDTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO6800ResultSetIDTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO6800ResultSetIDTextBox).perform();
RO6800ResultSetIDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7002Link(Properties properties){
RO7002Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7002Link_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7002Link).click(RO7002Link).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7002Link_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7002Link);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7002Link(){
return RO7002Link.getText();
}

public void assertText_RO7002Link(String expectedValue){
Assert.assertEquals(expectedValue, RO7002Link.getText());
}

public boolean verifyText_RO7002Link(String expectedValue){
if(RO7002Link.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7002Link(String attributeName, String expectedValue){
if(RO7002Link.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7002Link(WebDriver driver, Properties properties){
if (getElement_RO7002Link(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7002Link");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7002Link(driver, properties)==null) return null;
}
RO7002Link.isDisplayed();
return RO7002Link;
}

public WebElement verifyEnabled_RO7002Link(Properties properties) throws Exception {
try{
RO7002Link.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7002Link.isEnabled()) {
throw new Exception("RO7002Link is not Enabled");
}
return RO7002Link;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7002Link(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7002Link");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7002Link(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7002Link).perform();
RO7002Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RO7002ClientIDTextBox(String expectedValue, long millis) throws Exception {
RO7002ClientIDTextBox.clear();
if(expectedValue.trim().length()>0){
RO7002ClientIDTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO7002ClientIDTextBox(Properties properties){
RO7002ClientIDTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7002ClientIDTextBox(Properties properties){
RO7002ClientIDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7002ClientIDTextBox(){
return RO7002ClientIDTextBox.getAttribute("value");
}

public void assertText_RO7002ClientIDTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO7002ClientIDTextBox.getText());
}

public boolean verifyText_RO7002ClientIDTextBox(String expectedValue){
if(RO7002ClientIDTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7002ClientIDTextBox(String attributeName, String expectedValue){
if(RO7002ClientIDTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7002ClientIDTextBox(WebDriver driver, Properties properties){
if (getElement_RO7002ClientIDTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7002ClientIDTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7002ClientIDTextBox(driver, properties)==null) return null;
}
RO7002ClientIDTextBox.isDisplayed();
return RO7002ClientIDTextBox;
}

public WebElement verifyEnabled_RO7002ClientIDTextBox(Properties properties) throws Exception {
try{
RO7002ClientIDTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7002ClientIDTextBox.isEnabled()) {
throw new Exception("RO7002ClientIDTextBox is not Enabled");
}
return RO7002ClientIDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7002ClientIDTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7002ClientIDTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7002ClientIDTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7002ClientIDTextBox).perform();
RO7002ClientIDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RO7002HCNTextBox(String expectedValue, long millis) throws Exception {
RO7002HCNTextBox.clear();
if(expectedValue.trim().length()>0){
RO7002HCNTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO7002HCNTextBox(Properties properties){
RO7002HCNTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7002HCNTextBox(Properties properties){
RO7002HCNTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7002HCNTextBox(){
return RO7002HCNTextBox.getAttribute("value");
}

public void assertText_RO7002HCNTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO7002HCNTextBox.getText());
}

public boolean verifyText_RO7002HCNTextBox(String expectedValue){
if(RO7002HCNTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7002HCNTextBox(String attributeName, String expectedValue){
if(RO7002HCNTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7002HCNTextBox(WebDriver driver, Properties properties){
if (getElement_RO7002HCNTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7002HCNTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7002HCNTextBox(driver, properties)==null) return null;
}
RO7002HCNTextBox.isDisplayed();
return RO7002HCNTextBox;
}

public WebElement verifyEnabled_RO7002HCNTextBox(Properties properties) throws Exception {
try{
RO7002HCNTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7002HCNTextBox.isEnabled()) {
throw new Exception("RO7002HCNTextBox is not Enabled");
}
return RO7002HCNTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7002HCNTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7002HCNTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7002HCNTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7002HCNTextBox).perform();
RO7002HCNTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RO7002UserIDTextBox(String expectedValue, long millis) throws Exception {
RO7002UserIDTextBox.clear();
if(expectedValue.trim().length()>0){
RO7002UserIDTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO7002UserIDTextBox(Properties properties){
RO7002UserIDTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7002UserIDTextBox(Properties properties){
RO7002UserIDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7002UserIDTextBox(){
return RO7002UserIDTextBox.getAttribute("value");
}

public void assertText_RO7002UserIDTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO7002UserIDTextBox.getText());
}

public boolean verifyText_RO7002UserIDTextBox(String expectedValue){
if(RO7002UserIDTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7002UserIDTextBox(String attributeName, String expectedValue){
if(RO7002UserIDTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7002UserIDTextBox(WebDriver driver, Properties properties){
if (getElement_RO7002UserIDTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7002UserIDTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7002UserIDTextBox(driver, properties)==null) return null;
}
RO7002UserIDTextBox.isDisplayed();
return RO7002UserIDTextBox;
}

public WebElement verifyEnabled_RO7002UserIDTextBox(Properties properties) throws Exception {
try{
RO7002UserIDTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7002UserIDTextBox.isEnabled()) {
throw new Exception("RO7002UserIDTextBox is not Enabled");
}
return RO7002UserIDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7002UserIDTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7002UserIDTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7002UserIDTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7002UserIDTextBox).perform();
RO7002UserIDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7002ActionLabel(Properties properties){
RO7002ActionLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7002ActionLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7002ActionLabel).click(RO7002ActionLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7002ActionLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7002ActionLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7002ActionLabel(){
return RO7002ActionLabel.getText();
}

public void assertText_RO7002ActionLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO7002ActionLabel.getText());
}

public boolean verifyText_RO7002ActionLabel(String expectedValue){
if(RO7002ActionLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7002ActionLabel(String attributeName, String expectedValue){
if(RO7002ActionLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7002ActionLabel(WebDriver driver, Properties properties){
if (getElement_RO7002ActionLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7002ActionLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7002ActionLabel(driver, properties)==null) return null;
}
RO7002ActionLabel.isDisplayed();
return RO7002ActionLabel;
}

public WebElement verifyEnabled_RO7002ActionLabel(Properties properties) throws Exception {
try{
RO7002ActionLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7002ActionLabel.isEnabled()) {
throw new Exception("RO7002ActionLabel is not Enabled");
}
return RO7002ActionLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7002ActionLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7002ActionLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7002ActionLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7002ActionLabel).perform();
RO7002ActionLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO7002ActionList(String attributeName, String expectedValue){
if(RO7002ActionList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7002ActionList(WebDriver driver, Properties properties){
if (getElement_RO7002ActionList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7002ActionList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7002ActionList(driver, properties)==null) return null;
}
RO7002ActionList.isDisplayed();
return RO7002ActionList;
}

public WebElement verifyEnabled_RO7002ActionList(Properties properties) throws Exception {
try{
RO7002ActionList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7002ActionList.isEnabled()) {
throw new Exception("RO7002ActionList is not Enabled");
}
return RO7002ActionList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7002ActionList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7002ActionList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO7002ActionList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO7002ActionList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO7002ActionList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO7002ActionList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RO7002AvailableBussTextBox(String expectedValue, long millis) throws Exception {
RO7002AvailableBussTextBox.clear();
if(expectedValue.trim().length()>0){
RO7002AvailableBussTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO7002AvailableBussTextBox(Properties properties){
RO7002AvailableBussTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7002AvailableBussTextBox(Properties properties){
RO7002AvailableBussTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7002AvailableBussTextBox(){
return RO7002AvailableBussTextBox.getAttribute("value");
}

public void assertText_RO7002AvailableBussTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO7002AvailableBussTextBox.getText());
}

public boolean verifyText_RO7002AvailableBussTextBox(String expectedValue){
if(RO7002AvailableBussTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7002AvailableBussTextBox(String attributeName, String expectedValue){
if(RO7002AvailableBussTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7002AvailableBussTextBox(WebDriver driver, Properties properties){
if (getElement_RO7002AvailableBussTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7002AvailableBussTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7002AvailableBussTextBox(driver, properties)==null) return null;
}
RO7002AvailableBussTextBox.isDisplayed();
return RO7002AvailableBussTextBox;
}

public WebElement verifyEnabled_RO7002AvailableBussTextBox(Properties properties) throws Exception {
try{
RO7002AvailableBussTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7002AvailableBussTextBox.isEnabled()) {
throw new Exception("RO7002AvailableBussTextBox is not Enabled");
}
return RO7002AvailableBussTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7002AvailableBussTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7002AvailableBussTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7002AvailableBussTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7002AvailableBussTextBox).perform();
RO7002AvailableBussTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RO7002selectedBussTextBox(String expectedValue, long millis) throws Exception {
RO7002selectedBussTextBox.clear();
if(expectedValue.trim().length()>0){
RO7002selectedBussTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO7002selectedBussTextBox(Properties properties){
RO7002selectedBussTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7002selectedBussTextBox(Properties properties){
RO7002selectedBussTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7002selectedBussTextBox(){
return RO7002selectedBussTextBox.getAttribute("value");
}

public void assertText_RO7002selectedBussTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO7002selectedBussTextBox.getText());
}

public boolean verifyText_RO7002selectedBussTextBox(String expectedValue){
if(RO7002selectedBussTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7002selectedBussTextBox(String attributeName, String expectedValue){
if(RO7002selectedBussTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7002selectedBussTextBox(WebDriver driver, Properties properties){
if (getElement_RO7002selectedBussTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7002selectedBussTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7002selectedBussTextBox(driver, properties)==null) return null;
}
RO7002selectedBussTextBox.isDisplayed();
return RO7002selectedBussTextBox;
}

public WebElement verifyEnabled_RO7002selectedBussTextBox(Properties properties) throws Exception {
try{
RO7002selectedBussTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7002selectedBussTextBox.isEnabled()) {
throw new Exception("RO7002selectedBussTextBox is not Enabled");
}
return RO7002selectedBussTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7002selectedBussTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7002selectedBussTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7002selectedBussTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7002selectedBussTextBox).perform();
RO7002selectedBussTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7010Link(Properties properties){
RO7010Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7010Link_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7010Link).click(RO7010Link).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7010Link_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7010Link);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7010Link(){
return RO7010Link.getText();
}

public void assertText_RO7010Link(String expectedValue){
Assert.assertEquals(expectedValue, RO7010Link.getText());
}

public boolean verifyText_RO7010Link(String expectedValue){
if(RO7010Link.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7010Link(String attributeName, String expectedValue){
if(RO7010Link.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7010Link(WebDriver driver, Properties properties){
if (getElement_RO7010Link(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7010Link");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7010Link(driver, properties)==null) return null;
}
RO7010Link.isDisplayed();
return RO7010Link;
}

public WebElement verifyEnabled_RO7010Link(Properties properties) throws Exception {
try{
RO7010Link.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7010Link.isEnabled()) {
throw new Exception("RO7010Link is not Enabled");
}
return RO7010Link;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7010Link(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7010Link");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7010Link(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7010Link).perform();
RO7010Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7010BabyBirthEventLabel(Properties properties){
RO7010BabyBirthEventLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7010BabyBirthEventLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7010BabyBirthEventLabel).click(RO7010BabyBirthEventLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7010BabyBirthEventLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7010BabyBirthEventLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7010BabyBirthEventLabel(){
return RO7010BabyBirthEventLabel.getText();
}

public void assertText_RO7010BabyBirthEventLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO7010BabyBirthEventLabel.getText());
}

public boolean verifyText_RO7010BabyBirthEventLabel(String expectedValue){
if(RO7010BabyBirthEventLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7010BabyBirthEventLabel(String attributeName, String expectedValue){
if(RO7010BabyBirthEventLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7010BabyBirthEventLabel(WebDriver driver, Properties properties){
if (getElement_RO7010BabyBirthEventLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7010BabyBirthEventLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7010BabyBirthEventLabel(driver, properties)==null) return null;
}
RO7010BabyBirthEventLabel.isDisplayed();
return RO7010BabyBirthEventLabel;
}

public WebElement verifyEnabled_RO7010BabyBirthEventLabel(Properties properties) throws Exception {
try{
RO7010BabyBirthEventLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7010BabyBirthEventLabel.isEnabled()) {
throw new Exception("RO7010BabyBirthEventLabel is not Enabled");
}
return RO7010BabyBirthEventLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7010BabyBirthEventLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7010BabyBirthEventLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7010BabyBirthEventLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7010BabyBirthEventLabel).perform();
RO7010BabyBirthEventLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO7010BabyBirthEventList(String attributeName, String expectedValue){
if(RO7010BabyBirthEventList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7010BabyBirthEventList(WebDriver driver, Properties properties){
if (getElement_RO7010BabyBirthEventList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7010BabyBirthEventList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7010BabyBirthEventList(driver, properties)==null) return null;
}
RO7010BabyBirthEventList.isDisplayed();
return RO7010BabyBirthEventList;
}

public WebElement verifyEnabled_RO7010BabyBirthEventList(Properties properties) throws Exception {
try{
RO7010BabyBirthEventList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7010BabyBirthEventList.isEnabled()) {
throw new Exception("RO7010BabyBirthEventList is not Enabled");
}
return RO7010BabyBirthEventList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7010BabyBirthEventList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7010BabyBirthEventList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO7010BabyBirthEventList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO7010BabyBirthEventList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO7010BabyBirthEventList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO7010BabyBirthEventList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7010SDLLabel(Properties properties){
RO7010SDLLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7010SDLLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7010SDLLabel).click(RO7010SDLLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7010SDLLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7010SDLLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7010SDLLabel(){
return RO7010SDLLabel.getText();
}

public void assertText_RO7010SDLLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO7010SDLLabel.getText());
}

public boolean verifyText_RO7010SDLLabel(String expectedValue){
if(RO7010SDLLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7010SDLLabel(String attributeName, String expectedValue){
if(RO7010SDLLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7010SDLLabel(WebDriver driver, Properties properties){
if (getElement_RO7010SDLLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7010SDLLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7010SDLLabel(driver, properties)==null) return null;
}
RO7010SDLLabel.isDisplayed();
return RO7010SDLLabel;
}

public WebElement verifyEnabled_RO7010SDLLabel(Properties properties) throws Exception {
try{
RO7010SDLLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7010SDLLabel.isEnabled()) {
throw new Exception("RO7010SDLLabel is not Enabled");
}
return RO7010SDLLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7010SDLLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7010SDLLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7010SDLLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7010SDLLabel).perform();
RO7010SDLLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO7010SDLList(String attributeName, String expectedValue){
if(RO7010SDLList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7010SDLList(WebDriver driver, Properties properties){
if (getElement_RO7010SDLList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7010SDLList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7010SDLList(driver, properties)==null) return null;
}
RO7010SDLList.isDisplayed();
return RO7010SDLList;
}

public WebElement verifyEnabled_RO7010SDLList(Properties properties) throws Exception {
try{
RO7010SDLList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7010SDLList.isEnabled()) {
throw new Exception("RO7010SDLList is not Enabled");
}
return RO7010SDLList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7010SDLList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7010SDLList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO7010SDLList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO7010SDLList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO7010SDLList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO7010SDLList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RO7010FromDateTextBox(String expectedValue, long millis) throws Exception {
RO7010FromDateTextBox.clear();
if(expectedValue.trim().length()>0){
RO7010FromDateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO7010FromDateTextBox(Properties properties){
RO7010FromDateTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7010FromDateTextBox(Properties properties){
RO7010FromDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7010FromDateTextBox(){
return RO7010FromDateTextBox.getAttribute("value");
}

public void assertText_RO7010FromDateTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO7010FromDateTextBox.getText());
}

public boolean verifyText_RO7010FromDateTextBox(String expectedValue){
if(RO7010FromDateTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7010FromDateTextBox(String attributeName, String expectedValue){
if(RO7010FromDateTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7010FromDateTextBox(WebDriver driver, Properties properties){
if (getElement_RO7010FromDateTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7010FromDateTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7010FromDateTextBox(driver, properties)==null) return null;
}
RO7010FromDateTextBox.isDisplayed();
return RO7010FromDateTextBox;
}

public WebElement verifyEnabled_RO7010FromDateTextBox(Properties properties) throws Exception {
try{
RO7010FromDateTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7010FromDateTextBox.isEnabled()) {
throw new Exception("RO7010FromDateTextBox is not Enabled");
}
return RO7010FromDateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7010FromDateTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7010FromDateTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7010FromDateTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7010FromDateTextBox).perform();
RO7010FromDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RO7010ToDateTextBox(String expectedValue, long millis) throws Exception {
RO7010ToDateTextBox.clear();
if(expectedValue.trim().length()>0){
RO7010ToDateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO7010ToDateTextBox(Properties properties){
RO7010ToDateTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7010ToDateTextBox(Properties properties){
RO7010ToDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7010ToDateTextBox(){
return RO7010ToDateTextBox.getAttribute("value");
}

public void assertText_RO7010ToDateTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO7010ToDateTextBox.getText());
}

public boolean verifyText_RO7010ToDateTextBox(String expectedValue){
if(RO7010ToDateTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7010ToDateTextBox(String attributeName, String expectedValue){
if(RO7010ToDateTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7010ToDateTextBox(WebDriver driver, Properties properties){
if (getElement_RO7010ToDateTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7010ToDateTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7010ToDateTextBox(driver, properties)==null) return null;
}
RO7010ToDateTextBox.isDisplayed();
return RO7010ToDateTextBox;
}

public WebElement verifyEnabled_RO7010ToDateTextBox(Properties properties) throws Exception {
try{
RO7010ToDateTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7010ToDateTextBox.isEnabled()) {
throw new Exception("RO7010ToDateTextBox is not Enabled");
}
return RO7010ToDateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7010ToDateTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7010ToDateTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7010ToDateTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7010ToDateTextBox).perform();
RO7010ToDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7012Link(Properties properties){
RO7012Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7012Link_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7012Link).click(RO7012Link).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7012Link_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7012Link);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7012Link(){
return RO7012Link.getText();
}

public void assertText_RO7012Link(String expectedValue){
Assert.assertEquals(expectedValue, RO7012Link.getText());
}

public boolean verifyText_RO7012Link(String expectedValue){
if(RO7012Link.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7012Link(String attributeName, String expectedValue){
if(RO7012Link.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7012Link(WebDriver driver, Properties properties){
if (getElement_RO7012Link(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7012Link");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7012Link(driver, properties)==null) return null;
}
RO7012Link.isDisplayed();
return RO7012Link;
}

public WebElement verifyEnabled_RO7012Link(Properties properties) throws Exception {
try{
RO7012Link.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7012Link.isEnabled()) {
throw new Exception("RO7012Link is not Enabled");
}
return RO7012Link;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7012Link(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7012Link");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7012Link(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7012Link).perform();
RO7012Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7012SchoolLabel(Properties properties){
RO7012SchoolLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7012SchoolLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7012SchoolLabel).click(RO7012SchoolLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7012SchoolLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7012SchoolLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7012SchoolLabel(){
return RO7012SchoolLabel.getText();
}

public void assertText_RO7012SchoolLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO7012SchoolLabel.getText());
}

public boolean verifyText_RO7012SchoolLabel(String expectedValue){
if(RO7012SchoolLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7012SchoolLabel(String attributeName, String expectedValue){
if(RO7012SchoolLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7012SchoolLabel(WebDriver driver, Properties properties){
if (getElement_RO7012SchoolLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7012SchoolLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7012SchoolLabel(driver, properties)==null) return null;
}
RO7012SchoolLabel.isDisplayed();
return RO7012SchoolLabel;
}

public WebElement verifyEnabled_RO7012SchoolLabel(Properties properties) throws Exception {
try{
RO7012SchoolLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7012SchoolLabel.isEnabled()) {
throw new Exception("RO7012SchoolLabel is not Enabled");
}
return RO7012SchoolLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7012SchoolLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7012SchoolLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7012SchoolLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7012SchoolLabel).perform();
RO7012SchoolLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO7012SchoolList(String attributeName, String expectedValue){
if(RO7012SchoolList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7012SchoolList(WebDriver driver, Properties properties){
if (getElement_RO7012SchoolList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7012SchoolList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7012SchoolList(driver, properties)==null) return null;
}
RO7012SchoolList.isDisplayed();
return RO7012SchoolList;
}

public WebElement verifyEnabled_RO7012SchoolList(Properties properties) throws Exception {
try{
RO7012SchoolList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7012SchoolList.isEnabled()) {
throw new Exception("RO7012SchoolList is not Enabled");
}
return RO7012SchoolList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7012SchoolList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7012SchoolList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO7012SchoolList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO7012SchoolList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO7012SchoolList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO7012SchoolList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RO7012BirthYearFromTextBox(String expectedValue, long millis) throws Exception {
RO7012BirthYearFromTextBox.clear();
if(expectedValue.trim().length()>0){
RO7012BirthYearFromTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO7012BirthYearFromTextBox(Properties properties){
RO7012BirthYearFromTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7012BirthYearFromTextBox(Properties properties){
RO7012BirthYearFromTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7012BirthYearFromTextBox(){
return RO7012BirthYearFromTextBox.getAttribute("value");
}

public void assertText_RO7012BirthYearFromTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO7012BirthYearFromTextBox.getText());
}

public boolean verifyText_RO7012BirthYearFromTextBox(String expectedValue){
if(RO7012BirthYearFromTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7012BirthYearFromTextBox(String attributeName, String expectedValue){
if(RO7012BirthYearFromTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7012BirthYearFromTextBox(WebDriver driver, Properties properties){
if (getElement_RO7012BirthYearFromTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7012BirthYearFromTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7012BirthYearFromTextBox(driver, properties)==null) return null;
}
RO7012BirthYearFromTextBox.isDisplayed();
return RO7012BirthYearFromTextBox;
}

public WebElement verifyEnabled_RO7012BirthYearFromTextBox(Properties properties) throws Exception {
try{
RO7012BirthYearFromTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7012BirthYearFromTextBox.isEnabled()) {
throw new Exception("RO7012BirthYearFromTextBox is not Enabled");
}
return RO7012BirthYearFromTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7012BirthYearFromTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7012BirthYearFromTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7012BirthYearFromTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7012BirthYearFromTextBox).perform();
RO7012BirthYearFromTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RO7012BirthYearToTextBox(String expectedValue, long millis) throws Exception {
RO7012BirthYearToTextBox.clear();
if(expectedValue.trim().length()>0){
RO7012BirthYearToTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO7012BirthYearToTextBox(Properties properties){
RO7012BirthYearToTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7012BirthYearToTextBox(Properties properties){
RO7012BirthYearToTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7012BirthYearToTextBox(){
return RO7012BirthYearToTextBox.getAttribute("value");
}

public void assertText_RO7012BirthYearToTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO7012BirthYearToTextBox.getText());
}

public boolean verifyText_RO7012BirthYearToTextBox(String expectedValue){
if(RO7012BirthYearToTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7012BirthYearToTextBox(String attributeName, String expectedValue){
if(RO7012BirthYearToTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7012BirthYearToTextBox(WebDriver driver, Properties properties){
if (getElement_RO7012BirthYearToTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7012BirthYearToTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7012BirthYearToTextBox(driver, properties)==null) return null;
}
RO7012BirthYearToTextBox.isDisplayed();
return RO7012BirthYearToTextBox;
}

public WebElement verifyEnabled_RO7012BirthYearToTextBox(Properties properties) throws Exception {
try{
RO7012BirthYearToTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7012BirthYearToTextBox.isEnabled()) {
throw new Exception("RO7012BirthYearToTextBox is not Enabled");
}
return RO7012BirthYearToTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7012BirthYearToTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7012BirthYearToTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7012BirthYearToTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7012BirthYearToTextBox).perform();
RO7012BirthYearToTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7014Link(Properties properties){
RO7014Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7014Link_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7014Link).click(RO7014Link).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7014Link_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7014Link);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7014Link(){
return RO7014Link.getText();
}

public void assertText_RO7014Link(String expectedValue){
Assert.assertEquals(expectedValue, RO7014Link.getText());
}

public boolean verifyText_RO7014Link(String expectedValue){
if(RO7014Link.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7014Link(String attributeName, String expectedValue){
if(RO7014Link.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7014Link(WebDriver driver, Properties properties){
if (getElement_RO7014Link(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7014Link");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7014Link(driver, properties)==null) return null;
}
RO7014Link.isDisplayed();
return RO7014Link;
}

public WebElement verifyEnabled_RO7014Link(Properties properties) throws Exception {
try{
RO7014Link.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7014Link.isEnabled()) {
throw new Exception("RO7014Link is not Enabled");
}
return RO7014Link;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7014Link(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7014Link");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7014Link(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7014Link).perform();
RO7014Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7015BLink(Properties properties){
RO7015BLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7015BLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7015BLink).click(RO7015BLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7015BLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7015BLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7015BLink(){
return RO7015BLink.getText();
}

public void assertText_RO7015BLink(String expectedValue){
Assert.assertEquals(expectedValue, RO7015BLink.getText());
}

public boolean verifyText_RO7015BLink(String expectedValue){
if(RO7015BLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7015BLink(String attributeName, String expectedValue){
if(RO7015BLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7015BLink(WebDriver driver, Properties properties){
if (getElement_RO7015BLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7015BLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7015BLink(driver, properties)==null) return null;
}
RO7015BLink.isDisplayed();
return RO7015BLink;
}

public WebElement verifyEnabled_RO7015BLink(Properties properties) throws Exception {
try{
RO7015BLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7015BLink.isEnabled()) {
throw new Exception("RO7015BLink is not Enabled");
}
return RO7015BLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7015BLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7015BLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7015BLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7015BLink).perform();
RO7015BLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7015BSchoolLabel(Properties properties){
RO7015BSchoolLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7015BSchoolLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7015BSchoolLabel).click(RO7015BSchoolLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7015BSchoolLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7015BSchoolLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7015BSchoolLabel(){
return RO7015BSchoolLabel.getText();
}

public void assertText_RO7015BSchoolLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO7015BSchoolLabel.getText());
}

public boolean verifyText_RO7015BSchoolLabel(String expectedValue){
if(RO7015BSchoolLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7015BSchoolLabel(String attributeName, String expectedValue){
if(RO7015BSchoolLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7015BSchoolLabel(WebDriver driver, Properties properties){
if (getElement_RO7015BSchoolLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7015BSchoolLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7015BSchoolLabel(driver, properties)==null) return null;
}
RO7015BSchoolLabel.isDisplayed();
return RO7015BSchoolLabel;
}

public WebElement verifyEnabled_RO7015BSchoolLabel(Properties properties) throws Exception {
try{
RO7015BSchoolLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7015BSchoolLabel.isEnabled()) {
throw new Exception("RO7015BSchoolLabel is not Enabled");
}
return RO7015BSchoolLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7015BSchoolLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7015BSchoolLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7015BSchoolLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7015BSchoolLabel).perform();
RO7015BSchoolLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO7015BSchoolList(String attributeName, String expectedValue){
if(RO7015BSchoolList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7015BSchoolList(WebDriver driver, Properties properties){
if (getElement_RO7015BSchoolList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7015BSchoolList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7015BSchoolList(driver, properties)==null) return null;
}
RO7015BSchoolList.isDisplayed();
return RO7015BSchoolList;
}

public WebElement verifyEnabled_RO7015BSchoolList(Properties properties) throws Exception {
try{
RO7015BSchoolList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7015BSchoolList.isEnabled()) {
throw new Exception("RO7015BSchoolList is not Enabled");
}
return RO7015BSchoolList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7015BSchoolList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7015BSchoolList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO7015BSchoolList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO7015BSchoolList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO7015BSchoolList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO7015BSchoolList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7020BLink(Properties properties){
RO7020BLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7020BLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7020BLink).click(RO7020BLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7020BLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7020BLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7020BLink(){
return RO7020BLink.getText();
}

public void assertText_RO7020BLink(String expectedValue){
Assert.assertEquals(expectedValue, RO7020BLink.getText());
}

public boolean verifyText_RO7020BLink(String expectedValue){
if(RO7020BLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7020BLink(String attributeName, String expectedValue){
if(RO7020BLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7020BLink(WebDriver driver, Properties properties){
if (getElement_RO7020BLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7020BLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7020BLink(driver, properties)==null) return null;
}
RO7020BLink.isDisplayed();
return RO7020BLink;
}

public WebElement verifyEnabled_RO7020BLink(Properties properties) throws Exception {
try{
RO7020BLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7020BLink.isEnabled()) {
throw new Exception("RO7020BLink is not Enabled");
}
return RO7020BLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7020BLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7020BLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7020BLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7020BLink).perform();
RO7020BLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RO7020BAtRiskDateTextBox(String expectedValue, long millis) throws Exception {
RO7020BAtRiskDateTextBox.clear();
if(expectedValue.trim().length()>0){
RO7020BAtRiskDateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO7020BAtRiskDateTextBox(Properties properties){
RO7020BAtRiskDateTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7020BAtRiskDateTextBox(Properties properties){
RO7020BAtRiskDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7020BAtRiskDateTextBox(){
return RO7020BAtRiskDateTextBox.getAttribute("value");
}

public void assertText_RO7020BAtRiskDateTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO7020BAtRiskDateTextBox.getText());
}

public boolean verifyText_RO7020BAtRiskDateTextBox(String expectedValue){
if(RO7020BAtRiskDateTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7020BAtRiskDateTextBox(String attributeName, String expectedValue){
if(RO7020BAtRiskDateTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7020BAtRiskDateTextBox(WebDriver driver, Properties properties){
if (getElement_RO7020BAtRiskDateTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7020BAtRiskDateTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7020BAtRiskDateTextBox(driver, properties)==null) return null;
}
RO7020BAtRiskDateTextBox.isDisplayed();
return RO7020BAtRiskDateTextBox;
}

public WebElement verifyEnabled_RO7020BAtRiskDateTextBox(Properties properties) throws Exception {
try{
RO7020BAtRiskDateTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7020BAtRiskDateTextBox.isEnabled()) {
throw new Exception("RO7020BAtRiskDateTextBox is not Enabled");
}
return RO7020BAtRiskDateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7020BAtRiskDateTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7020BAtRiskDateTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7020BAtRiskDateTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7020BAtRiskDateTextBox).perform();
RO7020BAtRiskDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7020BSchoolLabel(Properties properties){
RO7020BSchoolLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7020BSchoolLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7020BSchoolLabel).click(RO7020BSchoolLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7020BSchoolLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7020BSchoolLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7020BSchoolLabel(){
return RO7020BSchoolLabel.getText();
}

public void assertText_RO7020BSchoolLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO7020BSchoolLabel.getText());
}

public boolean verifyText_RO7020BSchoolLabel(String expectedValue){
if(RO7020BSchoolLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7020BSchoolLabel(String attributeName, String expectedValue){
if(RO7020BSchoolLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7020BSchoolLabel(WebDriver driver, Properties properties){
if (getElement_RO7020BSchoolLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7020BSchoolLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7020BSchoolLabel(driver, properties)==null) return null;
}
RO7020BSchoolLabel.isDisplayed();
return RO7020BSchoolLabel;
}

public WebElement verifyEnabled_RO7020BSchoolLabel(Properties properties) throws Exception {
try{
RO7020BSchoolLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7020BSchoolLabel.isEnabled()) {
throw new Exception("RO7020BSchoolLabel is not Enabled");
}
return RO7020BSchoolLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7020BSchoolLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7020BSchoolLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7020BSchoolLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7020BSchoolLabel).perform();
RO7020BSchoolLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO7020BSchoolList(String attributeName, String expectedValue){
if(RO7020BSchoolList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7020BSchoolList(WebDriver driver, Properties properties){
if (getElement_RO7020BSchoolList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7020BSchoolList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7020BSchoolList(driver, properties)==null) return null;
}
RO7020BSchoolList.isDisplayed();
return RO7020BSchoolList;
}

public WebElement verifyEnabled_RO7020BSchoolList(Properties properties) throws Exception {
try{
RO7020BSchoolList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7020BSchoolList.isEnabled()) {
throw new Exception("RO7020BSchoolList is not Enabled");
}
return RO7020BSchoolList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7020BSchoolList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7020BSchoolList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO7020BSchoolList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO7020BSchoolList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO7020BSchoolList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO7020BSchoolList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7020BGradeLabel(Properties properties){
RO7020BGradeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7020BGradeLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7020BGradeLabel).click(RO7020BGradeLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7020BGradeLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7020BGradeLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7020BGradeLabel(){
return RO7020BGradeLabel.getText();
}

public void assertText_RO7020BGradeLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO7020BGradeLabel.getText());
}

public boolean verifyText_RO7020BGradeLabel(String expectedValue){
if(RO7020BGradeLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7020BGradeLabel(String attributeName, String expectedValue){
if(RO7020BGradeLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7020BGradeLabel(WebDriver driver, Properties properties){
if (getElement_RO7020BGradeLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7020BGradeLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7020BGradeLabel(driver, properties)==null) return null;
}
RO7020BGradeLabel.isDisplayed();
return RO7020BGradeLabel;
}

public WebElement verifyEnabled_RO7020BGradeLabel(Properties properties) throws Exception {
try{
RO7020BGradeLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7020BGradeLabel.isEnabled()) {
throw new Exception("RO7020BGradeLabel is not Enabled");
}
return RO7020BGradeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7020BGradeLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7020BGradeLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7020BGradeLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7020BGradeLabel).perform();
RO7020BGradeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO7020BGradeList(String attributeName, String expectedValue){
if(RO7020BGradeList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7020BGradeList(WebDriver driver, Properties properties){
if (getElement_RO7020BGradeList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7020BGradeList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7020BGradeList(driver, properties)==null) return null;
}
RO7020BGradeList.isDisplayed();
return RO7020BGradeList;
}

public WebElement verifyEnabled_RO7020BGradeList(Properties properties) throws Exception {
try{
RO7020BGradeList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7020BGradeList.isEnabled()) {
throw new Exception("RO7020BGradeList is not Enabled");
}
return RO7020BGradeList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7020BGradeList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7020BGradeList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO7020BGradeList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO7020BGradeList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO7020BGradeList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO7020BGradeList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7020BDiseaseLabel(Properties properties){
RO7020BDiseaseLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7020BDiseaseLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7020BDiseaseLabel).click(RO7020BDiseaseLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7020BDiseaseLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7020BDiseaseLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7020BDiseaseLabel(){
return RO7020BDiseaseLabel.getText();
}

public void assertText_RO7020BDiseaseLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO7020BDiseaseLabel.getText());
}

public boolean verifyText_RO7020BDiseaseLabel(String expectedValue){
if(RO7020BDiseaseLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7020BDiseaseLabel(String attributeName, String expectedValue){
if(RO7020BDiseaseLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7020BDiseaseLabel(WebDriver driver, Properties properties){
if (getElement_RO7020BDiseaseLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7020BDiseaseLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7020BDiseaseLabel(driver, properties)==null) return null;
}
RO7020BDiseaseLabel.isDisplayed();
return RO7020BDiseaseLabel;
}

public WebElement verifyEnabled_RO7020BDiseaseLabel(Properties properties) throws Exception {
try{
RO7020BDiseaseLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7020BDiseaseLabel.isEnabled()) {
throw new Exception("RO7020BDiseaseLabel is not Enabled");
}
return RO7020BDiseaseLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7020BDiseaseLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7020BDiseaseLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7020BDiseaseLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7020BDiseaseLabel).perform();
RO7020BDiseaseLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO7020BDiseaseList(String attributeName, String expectedValue){
if(RO7020BDiseaseList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7020BDiseaseList(WebDriver driver, Properties properties){
if (getElement_RO7020BDiseaseList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7020BDiseaseList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7020BDiseaseList(driver, properties)==null) return null;
}
RO7020BDiseaseList.isDisplayed();
return RO7020BDiseaseList;
}

public WebElement verifyEnabled_RO7020BDiseaseList(Properties properties) throws Exception {
try{
RO7020BDiseaseList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7020BDiseaseList.isEnabled()) {
throw new Exception("RO7020BDiseaseList is not Enabled");
}
return RO7020BDiseaseList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7020BDiseaseList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7020BDiseaseList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO7020BDiseaseList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO7020BDiseaseList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO7020BDiseaseList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO7020BDiseaseList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7020BAntigenLabel(Properties properties){
RO7020BAntigenLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7020BAntigenLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7020BAntigenLabel).click(RO7020BAntigenLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7020BAntigenLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7020BAntigenLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7020BAntigenLabel(){
return RO7020BAntigenLabel.getText();
}

public void assertText_RO7020BAntigenLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO7020BAntigenLabel.getText());
}

public boolean verifyText_RO7020BAntigenLabel(String expectedValue){
if(RO7020BAntigenLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7020BAntigenLabel(String attributeName, String expectedValue){
if(RO7020BAntigenLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7020BAntigenLabel(WebDriver driver, Properties properties){
if (getElement_RO7020BAntigenLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7020BAntigenLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7020BAntigenLabel(driver, properties)==null) return null;
}
RO7020BAntigenLabel.isDisplayed();
return RO7020BAntigenLabel;
}

public WebElement verifyEnabled_RO7020BAntigenLabel(Properties properties) throws Exception {
try{
RO7020BAntigenLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7020BAntigenLabel.isEnabled()) {
throw new Exception("RO7020BAntigenLabel is not Enabled");
}
return RO7020BAntigenLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7020BAntigenLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7020BAntigenLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7020BAntigenLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7020BAntigenLabel).perform();
RO7020BAntigenLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO7020BAntigenList(String attributeName, String expectedValue){
if(RO7020BAntigenList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7020BAntigenList(WebDriver driver, Properties properties){
if (getElement_RO7020BAntigenList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7020BAntigenList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7020BAntigenList(driver, properties)==null) return null;
}
RO7020BAntigenList.isDisplayed();
return RO7020BAntigenList;
}

public WebElement verifyEnabled_RO7020BAntigenList(Properties properties) throws Exception {
try{
RO7020BAntigenList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7020BAntigenList.isEnabled()) {
throw new Exception("RO7020BAntigenList is not Enabled");
}
return RO7020BAntigenList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7020BAntigenList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7020BAntigenList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO7020BAntigenList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO7020BAntigenList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO7020BAntigenList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO7020BAntigenList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7020BUptodateLabel(Properties properties){
RO7020BUptodateLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7020BUptodateLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7020BUptodateLabel).click(RO7020BUptodateLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7020BUptodateLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7020BUptodateLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7020BUptodateLabel(){
return RO7020BUptodateLabel.getText();
}

public void assertText_RO7020BUptodateLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO7020BUptodateLabel.getText());
}

public boolean verifyText_RO7020BUptodateLabel(String expectedValue){
if(RO7020BUptodateLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7020BUptodateLabel(String attributeName, String expectedValue){
if(RO7020BUptodateLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7020BUptodateLabel(WebDriver driver, Properties properties){
if (getElement_RO7020BUptodateLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7020BUptodateLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7020BUptodateLabel(driver, properties)==null) return null;
}
RO7020BUptodateLabel.isDisplayed();
return RO7020BUptodateLabel;
}

public WebElement verifyEnabled_RO7020BUptodateLabel(Properties properties) throws Exception {
try{
RO7020BUptodateLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7020BUptodateLabel.isEnabled()) {
throw new Exception("RO7020BUptodateLabel is not Enabled");
}
return RO7020BUptodateLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7020BUptodateLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7020BUptodateLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7020BUptodateLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7020BUptodateLabel).perform();
RO7020BUptodateLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO7020BUptodateList(String attributeName, String expectedValue){
if(RO7020BUptodateList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7020BUptodateList(WebDriver driver, Properties properties){
if (getElement_RO7020BUptodateList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7020BUptodateList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7020BUptodateList(driver, properties)==null) return null;
}
RO7020BUptodateList.isDisplayed();
return RO7020BUptodateList;
}

public WebElement verifyEnabled_RO7020BUptodateList(Properties properties) throws Exception {
try{
RO7020BUptodateList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7020BUptodateList.isEnabled()) {
throw new Exception("RO7020BUptodateList is not Enabled");
}
return RO7020BUptodateList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7020BUptodateList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7020BUptodateList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO7020BUptodateList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO7020BUptodateList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO7020BUptodateList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO7020BUptodateList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7030Link(Properties properties){
RO7030Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7030Link_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7030Link).click(RO7030Link).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7030Link_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7030Link);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7030Link(){
return RO7030Link.getText();
}

public void assertText_RO7030Link(String expectedValue){
Assert.assertEquals(expectedValue, RO7030Link.getText());
}

public boolean verifyText_RO7030Link(String expectedValue){
if(RO7030Link.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7030Link(String attributeName, String expectedValue){
if(RO7030Link.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7030Link(WebDriver driver, Properties properties){
if (getElement_RO7030Link(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7030Link");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7030Link(driver, properties)==null) return null;
}
RO7030Link.isDisplayed();
return RO7030Link;
}

public WebElement verifyEnabled_RO7030Link(Properties properties) throws Exception {
try{
RO7030Link.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7030Link.isEnabled()) {
throw new Exception("RO7030Link is not Enabled");
}
return RO7030Link;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7030Link(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7030Link");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7030Link(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7030Link).perform();
RO7030Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7030SchoolLabel(Properties properties){
RO7030SchoolLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7030SchoolLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7030SchoolLabel).click(RO7030SchoolLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7030SchoolLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7030SchoolLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7030SchoolLabel(){
return RO7030SchoolLabel.getText();
}

public void assertText_RO7030SchoolLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO7030SchoolLabel.getText());
}

public boolean verifyText_RO7030SchoolLabel(String expectedValue){
if(RO7030SchoolLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7030SchoolLabel(String attributeName, String expectedValue){
if(RO7030SchoolLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7030SchoolLabel(WebDriver driver, Properties properties){
if (getElement_RO7030SchoolLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7030SchoolLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7030SchoolLabel(driver, properties)==null) return null;
}
RO7030SchoolLabel.isDisplayed();
return RO7030SchoolLabel;
}

public WebElement verifyEnabled_RO7030SchoolLabel(Properties properties) throws Exception {
try{
RO7030SchoolLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7030SchoolLabel.isEnabled()) {
throw new Exception("RO7030SchoolLabel is not Enabled");
}
return RO7030SchoolLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7030SchoolLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7030SchoolLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7030SchoolLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7030SchoolLabel).perform();
RO7030SchoolLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO7030SchoolList(String attributeName, String expectedValue){
if(RO7030SchoolList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7030SchoolList(WebDriver driver, Properties properties){
if (getElement_RO7030SchoolList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7030SchoolList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7030SchoolList(driver, properties)==null) return null;
}
RO7030SchoolList.isDisplayed();
return RO7030SchoolList;
}

public WebElement verifyEnabled_RO7030SchoolList(Properties properties) throws Exception {
try{
RO7030SchoolList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7030SchoolList.isEnabled()) {
throw new Exception("RO7030SchoolList is not Enabled");
}
return RO7030SchoolList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7030SchoolList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7030SchoolList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO7030SchoolList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO7030SchoolList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO7030SchoolList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO7030SchoolList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7030GradeLabel(Properties properties){
RO7030GradeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7030GradeLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7030GradeLabel).click(RO7030GradeLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7030GradeLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7030GradeLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7030GradeLabel(){
return RO7030GradeLabel.getText();
}

public void assertText_RO7030GradeLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO7030GradeLabel.getText());
}

public boolean verifyText_RO7030GradeLabel(String expectedValue){
if(RO7030GradeLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7030GradeLabel(String attributeName, String expectedValue){
if(RO7030GradeLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7030GradeLabel(WebDriver driver, Properties properties){
if (getElement_RO7030GradeLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7030GradeLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7030GradeLabel(driver, properties)==null) return null;
}
RO7030GradeLabel.isDisplayed();
return RO7030GradeLabel;
}

public WebElement verifyEnabled_RO7030GradeLabel(Properties properties) throws Exception {
try{
RO7030GradeLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7030GradeLabel.isEnabled()) {
throw new Exception("RO7030GradeLabel is not Enabled");
}
return RO7030GradeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7030GradeLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7030GradeLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7030GradeLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7030GradeLabel).perform();
RO7030GradeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO7030GradeList(String attributeName, String expectedValue){
if(RO7030GradeList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7030GradeList(WebDriver driver, Properties properties){
if (getElement_RO7030GradeList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7030GradeList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7030GradeList(driver, properties)==null) return null;
}
RO7030GradeList.isDisplayed();
return RO7030GradeList;
}

public WebElement verifyEnabled_RO7030GradeList(Properties properties) throws Exception {
try{
RO7030GradeList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7030GradeList.isEnabled()) {
throw new Exception("RO7030GradeList is not Enabled");
}
return RO7030GradeList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7030GradeList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7030GradeList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO7030GradeList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO7030GradeList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO7030GradeList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO7030GradeList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RO7030AvailableDiseaseTextBox(String expectedValue, long millis) throws Exception {
RO7030AvailableDiseaseTextBox.clear();
if(expectedValue.trim().length()>0){
RO7030AvailableDiseaseTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO7030AvailableDiseaseTextBox(Properties properties){
RO7030AvailableDiseaseTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7030AvailableDiseaseTextBox(Properties properties){
RO7030AvailableDiseaseTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7030AvailableDiseaseTextBox(){
return RO7030AvailableDiseaseTextBox.getAttribute("value");
}

public void assertText_RO7030AvailableDiseaseTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO7030AvailableDiseaseTextBox.getText());
}

public boolean verifyText_RO7030AvailableDiseaseTextBox(String expectedValue){
if(RO7030AvailableDiseaseTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7030AvailableDiseaseTextBox(String attributeName, String expectedValue){
if(RO7030AvailableDiseaseTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7030AvailableDiseaseTextBox(WebDriver driver, Properties properties){
if (getElement_RO7030AvailableDiseaseTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7030AvailableDiseaseTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7030AvailableDiseaseTextBox(driver, properties)==null) return null;
}
RO7030AvailableDiseaseTextBox.isDisplayed();
return RO7030AvailableDiseaseTextBox;
}

public WebElement verifyEnabled_RO7030AvailableDiseaseTextBox(Properties properties) throws Exception {
try{
RO7030AvailableDiseaseTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7030AvailableDiseaseTextBox.isEnabled()) {
throw new Exception("RO7030AvailableDiseaseTextBox is not Enabled");
}
return RO7030AvailableDiseaseTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7030AvailableDiseaseTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7030AvailableDiseaseTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7030AvailableDiseaseTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7030AvailableDiseaseTextBox).perform();
RO7030AvailableDiseaseTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RO7030SelectedDiseaseTextBox(String expectedValue, long millis) throws Exception {
RO7030SelectedDiseaseTextBox.clear();
if(expectedValue.trim().length()>0){
RO7030SelectedDiseaseTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO7030SelectedDiseaseTextBox(Properties properties){
RO7030SelectedDiseaseTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7030SelectedDiseaseTextBox(Properties properties){
RO7030SelectedDiseaseTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7030SelectedDiseaseTextBox(){
return RO7030SelectedDiseaseTextBox.getAttribute("value");
}

public void assertText_RO7030SelectedDiseaseTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO7030SelectedDiseaseTextBox.getText());
}

public boolean verifyText_RO7030SelectedDiseaseTextBox(String expectedValue){
if(RO7030SelectedDiseaseTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7030SelectedDiseaseTextBox(String attributeName, String expectedValue){
if(RO7030SelectedDiseaseTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7030SelectedDiseaseTextBox(WebDriver driver, Properties properties){
if (getElement_RO7030SelectedDiseaseTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7030SelectedDiseaseTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7030SelectedDiseaseTextBox(driver, properties)==null) return null;
}
RO7030SelectedDiseaseTextBox.isDisplayed();
return RO7030SelectedDiseaseTextBox;
}

public WebElement verifyEnabled_RO7030SelectedDiseaseTextBox(Properties properties) throws Exception {
try{
RO7030SelectedDiseaseTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7030SelectedDiseaseTextBox.isEnabled()) {
throw new Exception("RO7030SelectedDiseaseTextBox is not Enabled");
}
return RO7030SelectedDiseaseTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7030SelectedDiseaseTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7030SelectedDiseaseTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7030SelectedDiseaseTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7030SelectedDiseaseTextBox).perform();
RO7030SelectedDiseaseTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7030SelectAllDiseaseButton(Properties properties){
RO7030SelectAllDiseaseButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7030SelectAllDiseaseButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7030SelectAllDiseaseButton).click(RO7030SelectAllDiseaseButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7030SelectAllDiseaseButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7030SelectAllDiseaseButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO7030SelectAllDiseaseButton(String attributeName, String expectedValue){
if(RO7030SelectAllDiseaseButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7030SelectAllDiseaseButton(WebDriver driver, Properties properties){
if (getElement_RO7030SelectAllDiseaseButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7030SelectAllDiseaseButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7030SelectAllDiseaseButton(driver, properties)==null) return null;
}
RO7030SelectAllDiseaseButton.isDisplayed();
return RO7030SelectAllDiseaseButton;
}

public WebElement verifyEnabled_RO7030SelectAllDiseaseButton(Properties properties) throws Exception {
try{
RO7030SelectAllDiseaseButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7030SelectAllDiseaseButton.isEnabled()) {
throw new Exception("RO7030SelectAllDiseaseButton is not Enabled");
}
return RO7030SelectAllDiseaseButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7030SelectAllDiseaseButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7030SelectAllDiseaseButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_RO7030GroupbyList(String attributeName, String expectedValue){
if(RO7030GroupbyList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7030GroupbyList(WebDriver driver, Properties properties){
if (getElement_RO7030GroupbyList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7030GroupbyList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7030GroupbyList(driver, properties)==null) return null;
}
RO7030GroupbyList.isDisplayed();
return RO7030GroupbyList;
}

public WebElement verifyEnabled_RO7030GroupbyList(Properties properties) throws Exception {
try{
RO7030GroupbyList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7030GroupbyList.isEnabled()) {
throw new Exception("RO7030GroupbyList is not Enabled");
}
return RO7030GroupbyList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7030GroupbyList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7030GroupbyList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO7030GroupbyList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO7030GroupbyList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO7030GroupbyList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO7030GroupbyList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7030NotCompliantLabel(Properties properties){
RO7030NotCompliantLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7030NotCompliantLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7030NotCompliantLabel).click(RO7030NotCompliantLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7030NotCompliantLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7030NotCompliantLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7030NotCompliantLabel(){
return RO7030NotCompliantLabel.getText();
}

public void assertText_RO7030NotCompliantLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO7030NotCompliantLabel.getText());
}

public boolean verifyText_RO7030NotCompliantLabel(String expectedValue){
if(RO7030NotCompliantLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7030NotCompliantLabel(String attributeName, String expectedValue){
if(RO7030NotCompliantLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7030NotCompliantLabel(WebDriver driver, Properties properties){
if (getElement_RO7030NotCompliantLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7030NotCompliantLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7030NotCompliantLabel(driver, properties)==null) return null;
}
RO7030NotCompliantLabel.isDisplayed();
return RO7030NotCompliantLabel;
}

public WebElement verifyEnabled_RO7030NotCompliantLabel(Properties properties) throws Exception {
try{
RO7030NotCompliantLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7030NotCompliantLabel.isEnabled()) {
throw new Exception("RO7030NotCompliantLabel is not Enabled");
}
return RO7030NotCompliantLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7030NotCompliantLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7030NotCompliantLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7030NotCompliantLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7030NotCompliantLabel).perform();
RO7030NotCompliantLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO7030NotCompliantList(String attributeName, String expectedValue){
if(RO7030NotCompliantList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7030NotCompliantList(WebDriver driver, Properties properties){
if (getElement_RO7030NotCompliantList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7030NotCompliantList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7030NotCompliantList(driver, properties)==null) return null;
}
RO7030NotCompliantList.isDisplayed();
return RO7030NotCompliantList;
}

public WebElement verifyEnabled_RO7030NotCompliantList(Properties properties) throws Exception {
try{
RO7030NotCompliantList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7030NotCompliantList.isEnabled()) {
throw new Exception("RO7030NotCompliantList is not Enabled");
}
return RO7030NotCompliantList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7030NotCompliantList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7030NotCompliantList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO7030NotCompliantList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO7030NotCompliantList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO7030NotCompliantList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO7030NotCompliantList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7030BLink(Properties properties){
RO7030BLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7030BLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7030BLink).click(RO7030BLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7030BLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7030BLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7030BLink(){
return RO7030BLink.getText();
}

public void assertText_RO7030BLink(String expectedValue){
Assert.assertEquals(expectedValue, RO7030BLink.getText());
}

public boolean verifyText_RO7030BLink(String expectedValue){
if(RO7030BLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7030BLink(String attributeName, String expectedValue){
if(RO7030BLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7030BLink(WebDriver driver, Properties properties){
if (getElement_RO7030BLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7030BLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7030BLink(driver, properties)==null) return null;
}
RO7030BLink.isDisplayed();
return RO7030BLink;
}

public WebElement verifyEnabled_RO7030BLink(Properties properties) throws Exception {
try{
RO7030BLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7030BLink.isEnabled()) {
throw new Exception("RO7030BLink is not Enabled");
}
return RO7030BLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7030BLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7030BLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7030BLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7030BLink).perform();
RO7030BLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RO7030BAvailableSchoolTextBox(String expectedValue, long millis) throws Exception {
RO7030BAvailableSchoolTextBox.clear();
if(expectedValue.trim().length()>0){
RO7030BAvailableSchoolTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO7030BAvailableSchoolTextBox(Properties properties){
RO7030BAvailableSchoolTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7030BAvailableSchoolTextBox(Properties properties){
RO7030BAvailableSchoolTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7030BAvailableSchoolTextBox(){
return RO7030BAvailableSchoolTextBox.getAttribute("value");
}

public void assertText_RO7030BAvailableSchoolTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO7030BAvailableSchoolTextBox.getText());
}

public boolean verifyText_RO7030BAvailableSchoolTextBox(String expectedValue){
if(RO7030BAvailableSchoolTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7030BAvailableSchoolTextBox(String attributeName, String expectedValue){
if(RO7030BAvailableSchoolTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7030BAvailableSchoolTextBox(WebDriver driver, Properties properties){
if (getElement_RO7030BAvailableSchoolTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7030BAvailableSchoolTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7030BAvailableSchoolTextBox(driver, properties)==null) return null;
}
RO7030BAvailableSchoolTextBox.isDisplayed();
return RO7030BAvailableSchoolTextBox;
}

public WebElement verifyEnabled_RO7030BAvailableSchoolTextBox(Properties properties) throws Exception {
try{
RO7030BAvailableSchoolTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7030BAvailableSchoolTextBox.isEnabled()) {
throw new Exception("RO7030BAvailableSchoolTextBox is not Enabled");
}
return RO7030BAvailableSchoolTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7030BAvailableSchoolTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7030BAvailableSchoolTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7030BAvailableSchoolTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7030BAvailableSchoolTextBox).perform();
RO7030BAvailableSchoolTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RO7030BSelectedSchoolTextBox(String expectedValue, long millis) throws Exception {
RO7030BSelectedSchoolTextBox.clear();
if(expectedValue.trim().length()>0){
RO7030BSelectedSchoolTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO7030BSelectedSchoolTextBox(Properties properties){
RO7030BSelectedSchoolTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7030BSelectedSchoolTextBox(Properties properties){
RO7030BSelectedSchoolTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7030BSelectedSchoolTextBox(){
return RO7030BSelectedSchoolTextBox.getAttribute("value");
}

public void assertText_RO7030BSelectedSchoolTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO7030BSelectedSchoolTextBox.getText());
}

public boolean verifyText_RO7030BSelectedSchoolTextBox(String expectedValue){
if(RO7030BSelectedSchoolTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7030BSelectedSchoolTextBox(String attributeName, String expectedValue){
if(RO7030BSelectedSchoolTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7030BSelectedSchoolTextBox(WebDriver driver, Properties properties){
if (getElement_RO7030BSelectedSchoolTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7030BSelectedSchoolTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7030BSelectedSchoolTextBox(driver, properties)==null) return null;
}
RO7030BSelectedSchoolTextBox.isDisplayed();
return RO7030BSelectedSchoolTextBox;
}

public WebElement verifyEnabled_RO7030BSelectedSchoolTextBox(Properties properties) throws Exception {
try{
RO7030BSelectedSchoolTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7030BSelectedSchoolTextBox.isEnabled()) {
throw new Exception("RO7030BSelectedSchoolTextBox is not Enabled");
}
return RO7030BSelectedSchoolTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7030BSelectedSchoolTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7030BSelectedSchoolTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7030BSelectedSchoolTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7030BSelectedSchoolTextBox).perform();
RO7030BSelectedSchoolTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7030BSelectAllSchoolButton(Properties properties){
RO7030BSelectAllSchoolButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7030BSelectAllSchoolButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7030BSelectAllSchoolButton).click(RO7030BSelectAllSchoolButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7030BSelectAllSchoolButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7030BSelectAllSchoolButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO7030BSelectAllSchoolButton(String attributeName, String expectedValue){
if(RO7030BSelectAllSchoolButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7030BSelectAllSchoolButton(WebDriver driver, Properties properties){
if (getElement_RO7030BSelectAllSchoolButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7030BSelectAllSchoolButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7030BSelectAllSchoolButton(driver, properties)==null) return null;
}
RO7030BSelectAllSchoolButton.isDisplayed();
return RO7030BSelectAllSchoolButton;
}

public WebElement verifyEnabled_RO7030BSelectAllSchoolButton(Properties properties) throws Exception {
try{
RO7030BSelectAllSchoolButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7030BSelectAllSchoolButton.isEnabled()) {
throw new Exception("RO7030BSelectAllSchoolButton is not Enabled");
}
return RO7030BSelectAllSchoolButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7030BSelectAllSchoolButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7030BSelectAllSchoolButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_RO7030BSelectSchoolList(String attributeName, String expectedValue){
if(RO7030BSelectSchoolList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7030BSelectSchoolList(WebDriver driver, Properties properties){
if (getElement_RO7030BSelectSchoolList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7030BSelectSchoolList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7030BSelectSchoolList(driver, properties)==null) return null;
}
RO7030BSelectSchoolList.isDisplayed();
return RO7030BSelectSchoolList;
}

public WebElement verifyEnabled_RO7030BSelectSchoolList(Properties properties) throws Exception {
try{
RO7030BSelectSchoolList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7030BSelectSchoolList.isEnabled()) {
throw new Exception("RO7030BSelectSchoolList is not Enabled");
}
return RO7030BSelectSchoolList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7030BSelectSchoolList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7030BSelectSchoolList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO7030BSelectSchoolList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO7030BSelectSchoolList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO7030BSelectSchoolList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO7030BSelectSchoolList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7030BSelectSchoolButton(Properties properties){
RO7030BSelectSchoolButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7030BSelectSchoolButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7030BSelectSchoolButton).click(RO7030BSelectSchoolButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7030BSelectSchoolButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7030BSelectSchoolButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO7030BSelectSchoolButton(String attributeName, String expectedValue){
if(RO7030BSelectSchoolButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7030BSelectSchoolButton(WebDriver driver, Properties properties){
if (getElement_RO7030BSelectSchoolButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7030BSelectSchoolButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7030BSelectSchoolButton(driver, properties)==null) return null;
}
RO7030BSelectSchoolButton.isDisplayed();
return RO7030BSelectSchoolButton;
}

public WebElement verifyEnabled_RO7030BSelectSchoolButton(Properties properties) throws Exception {
try{
RO7030BSelectSchoolButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7030BSelectSchoolButton.isEnabled()) {
throw new Exception("RO7030BSelectSchoolButton is not Enabled");
}
return RO7030BSelectSchoolButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7030BSelectSchoolButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7030BSelectSchoolButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RO7030BGradeLabel(Properties properties){
RO7030BGradeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7030BGradeLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7030BGradeLabel).click(RO7030BGradeLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7030BGradeLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7030BGradeLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7030BGradeLabel(){
return RO7030BGradeLabel.getText();
}

public void assertText_RO7030BGradeLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO7030BGradeLabel.getText());
}

public boolean verifyText_RO7030BGradeLabel(String expectedValue){
if(RO7030BGradeLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7030BGradeLabel(String attributeName, String expectedValue){
if(RO7030BGradeLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7030BGradeLabel(WebDriver driver, Properties properties){
if (getElement_RO7030BGradeLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7030BGradeLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7030BGradeLabel(driver, properties)==null) return null;
}
RO7030BGradeLabel.isDisplayed();
return RO7030BGradeLabel;
}

public WebElement verifyEnabled_RO7030BGradeLabel(Properties properties) throws Exception {
try{
RO7030BGradeLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7030BGradeLabel.isEnabled()) {
throw new Exception("RO7030BGradeLabel is not Enabled");
}
return RO7030BGradeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7030BGradeLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7030BGradeLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7030BGradeLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7030BGradeLabel).perform();
RO7030BGradeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO7030BGradeList(String attributeName, String expectedValue){
if(RO7030BGradeList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7030BGradeList(WebDriver driver, Properties properties){
if (getElement_RO7030BGradeList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7030BGradeList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7030BGradeList(driver, properties)==null) return null;
}
RO7030BGradeList.isDisplayed();
return RO7030BGradeList;
}

public WebElement verifyEnabled_RO7030BGradeList(Properties properties) throws Exception {
try{
RO7030BGradeList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7030BGradeList.isEnabled()) {
throw new Exception("RO7030BGradeList is not Enabled");
}
return RO7030BGradeList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7030BGradeList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7030BGradeList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO7030BGradeList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO7030BGradeList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO7030BGradeList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO7030BGradeList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RO7030BAvailableDiseaseTextBox(String expectedValue, long millis) throws Exception {
RO7030BAvailableDiseaseTextBox.clear();
if(expectedValue.trim().length()>0){
RO7030BAvailableDiseaseTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO7030BAvailableDiseaseTextBox(Properties properties){
RO7030BAvailableDiseaseTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7030BAvailableDiseaseTextBox(Properties properties){
RO7030BAvailableDiseaseTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7030BAvailableDiseaseTextBox(){
return RO7030BAvailableDiseaseTextBox.getAttribute("value");
}

public void assertText_RO7030BAvailableDiseaseTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO7030BAvailableDiseaseTextBox.getText());
}

public boolean verifyText_RO7030BAvailableDiseaseTextBox(String expectedValue){
if(RO7030BAvailableDiseaseTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7030BAvailableDiseaseTextBox(String attributeName, String expectedValue){
if(RO7030BAvailableDiseaseTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7030BAvailableDiseaseTextBox(WebDriver driver, Properties properties){
if (getElement_RO7030BAvailableDiseaseTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7030BAvailableDiseaseTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7030BAvailableDiseaseTextBox(driver, properties)==null) return null;
}
RO7030BAvailableDiseaseTextBox.isDisplayed();
return RO7030BAvailableDiseaseTextBox;
}

public WebElement verifyEnabled_RO7030BAvailableDiseaseTextBox(Properties properties) throws Exception {
try{
RO7030BAvailableDiseaseTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7030BAvailableDiseaseTextBox.isEnabled()) {
throw new Exception("RO7030BAvailableDiseaseTextBox is not Enabled");
}
return RO7030BAvailableDiseaseTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7030BAvailableDiseaseTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7030BAvailableDiseaseTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7030BAvailableDiseaseTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7030BAvailableDiseaseTextBox).perform();
RO7030BAvailableDiseaseTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RO7030BSelectedDiseaseTextBox(String expectedValue, long millis) throws Exception {
RO7030BSelectedDiseaseTextBox.clear();
if(expectedValue.trim().length()>0){
RO7030BSelectedDiseaseTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO7030BSelectedDiseaseTextBox(Properties properties){
RO7030BSelectedDiseaseTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7030BSelectedDiseaseTextBox(Properties properties){
RO7030BSelectedDiseaseTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7030BSelectedDiseaseTextBox(){
return RO7030BSelectedDiseaseTextBox.getAttribute("value");
}

public void assertText_RO7030BSelectedDiseaseTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO7030BSelectedDiseaseTextBox.getText());
}

public boolean verifyText_RO7030BSelectedDiseaseTextBox(String expectedValue){
if(RO7030BSelectedDiseaseTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7030BSelectedDiseaseTextBox(String attributeName, String expectedValue){
if(RO7030BSelectedDiseaseTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7030BSelectedDiseaseTextBox(WebDriver driver, Properties properties){
if (getElement_RO7030BSelectedDiseaseTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7030BSelectedDiseaseTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7030BSelectedDiseaseTextBox(driver, properties)==null) return null;
}
RO7030BSelectedDiseaseTextBox.isDisplayed();
return RO7030BSelectedDiseaseTextBox;
}

public WebElement verifyEnabled_RO7030BSelectedDiseaseTextBox(Properties properties) throws Exception {
try{
RO7030BSelectedDiseaseTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7030BSelectedDiseaseTextBox.isEnabled()) {
throw new Exception("RO7030BSelectedDiseaseTextBox is not Enabled");
}
return RO7030BSelectedDiseaseTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7030BSelectedDiseaseTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7030BSelectedDiseaseTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7030BSelectedDiseaseTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7030BSelectedDiseaseTextBox).perform();
RO7030BSelectedDiseaseTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7030BSelectAllDiseaseButton(Properties properties){
RO7030BSelectAllDiseaseButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7030BSelectAllDiseaseButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7030BSelectAllDiseaseButton).click(RO7030BSelectAllDiseaseButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7030BSelectAllDiseaseButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7030BSelectAllDiseaseButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO7030BSelectAllDiseaseButton(String attributeName, String expectedValue){
if(RO7030BSelectAllDiseaseButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7030BSelectAllDiseaseButton(WebDriver driver, Properties properties){
if (getElement_RO7030BSelectAllDiseaseButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7030BSelectAllDiseaseButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7030BSelectAllDiseaseButton(driver, properties)==null) return null;
}
RO7030BSelectAllDiseaseButton.isDisplayed();
return RO7030BSelectAllDiseaseButton;
}

public WebElement verifyEnabled_RO7030BSelectAllDiseaseButton(Properties properties) throws Exception {
try{
RO7030BSelectAllDiseaseButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7030BSelectAllDiseaseButton.isEnabled()) {
throw new Exception("RO7030BSelectAllDiseaseButton is not Enabled");
}
return RO7030BSelectAllDiseaseButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7030BSelectAllDiseaseButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7030BSelectAllDiseaseButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_RO7030BGroupbyList(String attributeName, String expectedValue){
if(RO7030BGroupbyList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7030BGroupbyList(WebDriver driver, Properties properties){
if (getElement_RO7030BGroupbyList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7030BGroupbyList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7030BGroupbyList(driver, properties)==null) return null;
}
RO7030BGroupbyList.isDisplayed();
return RO7030BGroupbyList;
}

public WebElement verifyEnabled_RO7030BGroupbyList(Properties properties) throws Exception {
try{
RO7030BGroupbyList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7030BGroupbyList.isEnabled()) {
throw new Exception("RO7030BGroupbyList is not Enabled");
}
return RO7030BGroupbyList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7030BGroupbyList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7030BGroupbyList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO7030BGroupbyList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO7030BGroupbyList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO7030BGroupbyList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO7030BGroupbyList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7030BNotCompliantLabel(Properties properties){
RO7030BNotCompliantLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7030BNotCompliantLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7030BNotCompliantLabel).click(RO7030BNotCompliantLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7030BNotCompliantLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7030BNotCompliantLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7030BNotCompliantLabel(){
return RO7030BNotCompliantLabel.getText();
}

public void assertText_RO7030BNotCompliantLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO7030BNotCompliantLabel.getText());
}

public boolean verifyText_RO7030BNotCompliantLabel(String expectedValue){
if(RO7030BNotCompliantLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7030BNotCompliantLabel(String attributeName, String expectedValue){
if(RO7030BNotCompliantLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7030BNotCompliantLabel(WebDriver driver, Properties properties){
if (getElement_RO7030BNotCompliantLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7030BNotCompliantLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7030BNotCompliantLabel(driver, properties)==null) return null;
}
RO7030BNotCompliantLabel.isDisplayed();
return RO7030BNotCompliantLabel;
}

public WebElement verifyEnabled_RO7030BNotCompliantLabel(Properties properties) throws Exception {
try{
RO7030BNotCompliantLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7030BNotCompliantLabel.isEnabled()) {
throw new Exception("RO7030BNotCompliantLabel is not Enabled");
}
return RO7030BNotCompliantLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7030BNotCompliantLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7030BNotCompliantLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7030BNotCompliantLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7030BNotCompliantLabel).perform();
RO7030BNotCompliantLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO7030BNotCompliantList(String attributeName, String expectedValue){
if(RO7030BNotCompliantList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7030BNotCompliantList(WebDriver driver, Properties properties){
if (getElement_RO7030BNotCompliantList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7030BNotCompliantList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7030BNotCompliantList(driver, properties)==null) return null;
}
RO7030BNotCompliantList.isDisplayed();
return RO7030BNotCompliantList;
}

public WebElement verifyEnabled_RO7030BNotCompliantList(Properties properties) throws Exception {
try{
RO7030BNotCompliantList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7030BNotCompliantList.isEnabled()) {
throw new Exception("RO7030BNotCompliantList is not Enabled");
}
return RO7030BNotCompliantList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7030BNotCompliantList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7030BNotCompliantList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO7030BNotCompliantList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO7030BNotCompliantList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO7030BNotCompliantList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO7030BNotCompliantList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7030BShowClientListLabel(Properties properties){
RO7030BShowClientListLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7030BShowClientListLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7030BShowClientListLabel).click(RO7030BShowClientListLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7030BShowClientListLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7030BShowClientListLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7030BShowClientListLabel(){
return RO7030BShowClientListLabel.getText();
}

public void assertText_RO7030BShowClientListLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO7030BShowClientListLabel.getText());
}

public boolean verifyText_RO7030BShowClientListLabel(String expectedValue){
if(RO7030BShowClientListLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7030BShowClientListLabel(String attributeName, String expectedValue){
if(RO7030BShowClientListLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7030BShowClientListLabel(WebDriver driver, Properties properties){
if (getElement_RO7030BShowClientListLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7030BShowClientListLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7030BShowClientListLabel(driver, properties)==null) return null;
}
RO7030BShowClientListLabel.isDisplayed();
return RO7030BShowClientListLabel;
}

public WebElement verifyEnabled_RO7030BShowClientListLabel(Properties properties) throws Exception {
try{
RO7030BShowClientListLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7030BShowClientListLabel.isEnabled()) {
throw new Exception("RO7030BShowClientListLabel is not Enabled");
}
return RO7030BShowClientListLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7030BShowClientListLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7030BShowClientListLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7030BShowClientListLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7030BShowClientListLabel).perform();
RO7030BShowClientListLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO7030BShowClientListList(String attributeName, String expectedValue){
if(RO7030BShowClientListList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7030BShowClientListList(WebDriver driver, Properties properties){
if (getElement_RO7030BShowClientListList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7030BShowClientListList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7030BShowClientListList(driver, properties)==null) return null;
}
RO7030BShowClientListList.isDisplayed();
return RO7030BShowClientListList;
}

public WebElement verifyEnabled_RO7030BShowClientListList(Properties properties) throws Exception {
try{
RO7030BShowClientListList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7030BShowClientListList.isEnabled()) {
throw new Exception("RO7030BShowClientListList is not Enabled");
}
return RO7030BShowClientListList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7030BShowClientListList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7030BShowClientListList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO7030BShowClientListList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO7030BShowClientListList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO7030BShowClientListList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO7030BShowClientListList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7040Link(Properties properties){
RO7040Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7040Link_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7040Link).click(RO7040Link).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7040Link_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7040Link);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7040Link(){
return RO7040Link.getText();
}

public void assertText_RO7040Link(String expectedValue){
Assert.assertEquals(expectedValue, RO7040Link.getText());
}

public boolean verifyText_RO7040Link(String expectedValue){
if(RO7040Link.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7040Link(String attributeName, String expectedValue){
if(RO7040Link.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7040Link(WebDriver driver, Properties properties){
if (getElement_RO7040Link(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7040Link");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7040Link(driver, properties)==null) return null;
}
RO7040Link.isDisplayed();
return RO7040Link;
}

public WebElement verifyEnabled_RO7040Link(Properties properties) throws Exception {
try{
RO7040Link.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7040Link.isEnabled()) {
throw new Exception("RO7040Link is not Enabled");
}
return RO7040Link;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7040Link(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7040Link");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7040Link(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7040Link).perform();
RO7040Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7040SchoolLabel(Properties properties){
RO7040SchoolLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7040SchoolLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7040SchoolLabel).click(RO7040SchoolLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7040SchoolLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7040SchoolLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7040SchoolLabel(){
return RO7040SchoolLabel.getText();
}

public void assertText_RO7040SchoolLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO7040SchoolLabel.getText());
}

public boolean verifyText_RO7040SchoolLabel(String expectedValue){
if(RO7040SchoolLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7040SchoolLabel(String attributeName, String expectedValue){
if(RO7040SchoolLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7040SchoolLabel(WebDriver driver, Properties properties){
if (getElement_RO7040SchoolLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7040SchoolLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7040SchoolLabel(driver, properties)==null) return null;
}
RO7040SchoolLabel.isDisplayed();
return RO7040SchoolLabel;
}

public WebElement verifyEnabled_RO7040SchoolLabel(Properties properties) throws Exception {
try{
RO7040SchoolLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7040SchoolLabel.isEnabled()) {
throw new Exception("RO7040SchoolLabel is not Enabled");
}
return RO7040SchoolLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7040SchoolLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7040SchoolLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7040SchoolLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7040SchoolLabel).perform();
RO7040SchoolLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO7040SchoolList(String attributeName, String expectedValue){
if(RO7040SchoolList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7040SchoolList(WebDriver driver, Properties properties){
if (getElement_RO7040SchoolList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7040SchoolList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7040SchoolList(driver, properties)==null) return null;
}
RO7040SchoolList.isDisplayed();
return RO7040SchoolList;
}

public WebElement verifyEnabled_RO7040SchoolList(Properties properties) throws Exception {
try{
RO7040SchoolList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7040SchoolList.isEnabled()) {
throw new Exception("RO7040SchoolList is not Enabled");
}
return RO7040SchoolList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7040SchoolList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7040SchoolList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO7040SchoolList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO7040SchoolList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO7040SchoolList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO7040SchoolList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7040SchoolYearLabel(Properties properties){
RO7040SchoolYearLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7040SchoolYearLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7040SchoolYearLabel).click(RO7040SchoolYearLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7040SchoolYearLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7040SchoolYearLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7040SchoolYearLabel(){
return RO7040SchoolYearLabel.getText();
}

public void assertText_RO7040SchoolYearLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO7040SchoolYearLabel.getText());
}

public boolean verifyText_RO7040SchoolYearLabel(String expectedValue){
if(RO7040SchoolYearLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7040SchoolYearLabel(String attributeName, String expectedValue){
if(RO7040SchoolYearLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7040SchoolYearLabel(WebDriver driver, Properties properties){
if (getElement_RO7040SchoolYearLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7040SchoolYearLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7040SchoolYearLabel(driver, properties)==null) return null;
}
RO7040SchoolYearLabel.isDisplayed();
return RO7040SchoolYearLabel;
}

public WebElement verifyEnabled_RO7040SchoolYearLabel(Properties properties) throws Exception {
try{
RO7040SchoolYearLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7040SchoolYearLabel.isEnabled()) {
throw new Exception("RO7040SchoolYearLabel is not Enabled");
}
return RO7040SchoolYearLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7040SchoolYearLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7040SchoolYearLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7040SchoolYearLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7040SchoolYearLabel).perform();
RO7040SchoolYearLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO7040SchoolYearList(String attributeName, String expectedValue){
if(RO7040SchoolYearList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7040SchoolYearList(WebDriver driver, Properties properties){
if (getElement_RO7040SchoolYearList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7040SchoolYearList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7040SchoolYearList(driver, properties)==null) return null;
}
RO7040SchoolYearList.isDisplayed();
return RO7040SchoolYearList;
}

public WebElement verifyEnabled_RO7040SchoolYearList(Properties properties) throws Exception {
try{
RO7040SchoolYearList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7040SchoolYearList.isEnabled()) {
throw new Exception("RO7040SchoolYearList is not Enabled");
}
return RO7040SchoolYearList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7040SchoolYearList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7040SchoolYearList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO7040SchoolYearList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO7040SchoolYearList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO7040SchoolYearList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO7040SchoolYearList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7040GradeLabel(Properties properties){
RO7040GradeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7040GradeLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7040GradeLabel).click(RO7040GradeLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7040GradeLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7040GradeLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7040GradeLabel(){
return RO7040GradeLabel.getText();
}

public void assertText_RO7040GradeLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO7040GradeLabel.getText());
}

public boolean verifyText_RO7040GradeLabel(String expectedValue){
if(RO7040GradeLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7040GradeLabel(String attributeName, String expectedValue){
if(RO7040GradeLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7040GradeLabel(WebDriver driver, Properties properties){
if (getElement_RO7040GradeLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7040GradeLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7040GradeLabel(driver, properties)==null) return null;
}
RO7040GradeLabel.isDisplayed();
return RO7040GradeLabel;
}

public WebElement verifyEnabled_RO7040GradeLabel(Properties properties) throws Exception {
try{
RO7040GradeLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7040GradeLabel.isEnabled()) {
throw new Exception("RO7040GradeLabel is not Enabled");
}
return RO7040GradeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7040GradeLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7040GradeLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7040GradeLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7040GradeLabel).perform();
RO7040GradeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO7040GradeList(String attributeName, String expectedValue){
if(RO7040GradeList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7040GradeList(WebDriver driver, Properties properties){
if (getElement_RO7040GradeList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7040GradeList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7040GradeList(driver, properties)==null) return null;
}
RO7040GradeList.isDisplayed();
return RO7040GradeList;
}

public WebElement verifyEnabled_RO7040GradeList(Properties properties) throws Exception {
try{
RO7040GradeList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7040GradeList.isEnabled()) {
throw new Exception("RO7040GradeList is not Enabled");
}
return RO7040GradeList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7040GradeList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7040GradeList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO7040GradeList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO7040GradeList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO7040GradeList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO7040GradeList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7040DiseaseLabel(Properties properties){
RO7040DiseaseLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7040DiseaseLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7040DiseaseLabel).click(RO7040DiseaseLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7040DiseaseLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7040DiseaseLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7040DiseaseLabel(){
return RO7040DiseaseLabel.getText();
}

public void assertText_RO7040DiseaseLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO7040DiseaseLabel.getText());
}

public boolean verifyText_RO7040DiseaseLabel(String expectedValue){
if(RO7040DiseaseLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7040DiseaseLabel(String attributeName, String expectedValue){
if(RO7040DiseaseLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7040DiseaseLabel(WebDriver driver, Properties properties){
if (getElement_RO7040DiseaseLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7040DiseaseLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7040DiseaseLabel(driver, properties)==null) return null;
}
RO7040DiseaseLabel.isDisplayed();
return RO7040DiseaseLabel;
}

public WebElement verifyEnabled_RO7040DiseaseLabel(Properties properties) throws Exception {
try{
RO7040DiseaseLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7040DiseaseLabel.isEnabled()) {
throw new Exception("RO7040DiseaseLabel is not Enabled");
}
return RO7040DiseaseLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7040DiseaseLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7040DiseaseLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7040DiseaseLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7040DiseaseLabel).perform();
RO7040DiseaseLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO7040DiseaseList(String attributeName, String expectedValue){
if(RO7040DiseaseList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7040DiseaseList(WebDriver driver, Properties properties){
if (getElement_RO7040DiseaseList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7040DiseaseList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7040DiseaseList(driver, properties)==null) return null;
}
RO7040DiseaseList.isDisplayed();
return RO7040DiseaseList;
}

public WebElement verifyEnabled_RO7040DiseaseList(Properties properties) throws Exception {
try{
RO7040DiseaseList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7040DiseaseList.isEnabled()) {
throw new Exception("RO7040DiseaseList is not Enabled");
}
return RO7040DiseaseList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7040DiseaseList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7040DiseaseList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO7040DiseaseList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO7040DiseaseList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO7040DiseaseList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO7040DiseaseList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RO7040AvailableAntigenTextBox(String expectedValue, long millis) throws Exception {
RO7040AvailableAntigenTextBox.clear();
if(expectedValue.trim().length()>0){
RO7040AvailableAntigenTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO7040AvailableAntigenTextBox(Properties properties){
RO7040AvailableAntigenTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7040AvailableAntigenTextBox(Properties properties){
RO7040AvailableAntigenTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7040AvailableAntigenTextBox(){
return RO7040AvailableAntigenTextBox.getAttribute("value");
}

public void assertText_RO7040AvailableAntigenTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO7040AvailableAntigenTextBox.getText());
}

public boolean verifyText_RO7040AvailableAntigenTextBox(String expectedValue){
if(RO7040AvailableAntigenTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7040AvailableAntigenTextBox(String attributeName, String expectedValue){
if(RO7040AvailableAntigenTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7040AvailableAntigenTextBox(WebDriver driver, Properties properties){
if (getElement_RO7040AvailableAntigenTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7040AvailableAntigenTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7040AvailableAntigenTextBox(driver, properties)==null) return null;
}
RO7040AvailableAntigenTextBox.isDisplayed();
return RO7040AvailableAntigenTextBox;
}

public WebElement verifyEnabled_RO7040AvailableAntigenTextBox(Properties properties) throws Exception {
try{
RO7040AvailableAntigenTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7040AvailableAntigenTextBox.isEnabled()) {
throw new Exception("RO7040AvailableAntigenTextBox is not Enabled");
}
return RO7040AvailableAntigenTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7040AvailableAntigenTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7040AvailableAntigenTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7040AvailableAntigenTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7040AvailableAntigenTextBox).perform();
RO7040AvailableAntigenTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RO7040SelectedAntigenTextBox(String expectedValue, long millis) throws Exception {
RO7040SelectedAntigenTextBox.clear();
if(expectedValue.trim().length()>0){
RO7040SelectedAntigenTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO7040SelectedAntigenTextBox(Properties properties){
RO7040SelectedAntigenTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7040SelectedAntigenTextBox(Properties properties){
RO7040SelectedAntigenTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7040SelectedAntigenTextBox(){
return RO7040SelectedAntigenTextBox.getAttribute("value");
}

public void assertText_RO7040SelectedAntigenTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO7040SelectedAntigenTextBox.getText());
}

public boolean verifyText_RO7040SelectedAntigenTextBox(String expectedValue){
if(RO7040SelectedAntigenTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7040SelectedAntigenTextBox(String attributeName, String expectedValue){
if(RO7040SelectedAntigenTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7040SelectedAntigenTextBox(WebDriver driver, Properties properties){
if (getElement_RO7040SelectedAntigenTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7040SelectedAntigenTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7040SelectedAntigenTextBox(driver, properties)==null) return null;
}
RO7040SelectedAntigenTextBox.isDisplayed();
return RO7040SelectedAntigenTextBox;
}

public WebElement verifyEnabled_RO7040SelectedAntigenTextBox(Properties properties) throws Exception {
try{
RO7040SelectedAntigenTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7040SelectedAntigenTextBox.isEnabled()) {
throw new Exception("RO7040SelectedAntigenTextBox is not Enabled");
}
return RO7040SelectedAntigenTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7040SelectedAntigenTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7040SelectedAntigenTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7040SelectedAntigenTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7040SelectedAntigenTextBox).perform();
RO7040SelectedAntigenTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7040SelectAllAntigenButton(Properties properties){
RO7040SelectAllAntigenButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7040SelectAllAntigenButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7040SelectAllAntigenButton).click(RO7040SelectAllAntigenButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7040SelectAllAntigenButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7040SelectAllAntigenButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO7040SelectAllAntigenButton(String attributeName, String expectedValue){
if(RO7040SelectAllAntigenButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7040SelectAllAntigenButton(WebDriver driver, Properties properties){
if (getElement_RO7040SelectAllAntigenButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7040SelectAllAntigenButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7040SelectAllAntigenButton(driver, properties)==null) return null;
}
RO7040SelectAllAntigenButton.isDisplayed();
return RO7040SelectAllAntigenButton;
}

public WebElement verifyEnabled_RO7040SelectAllAntigenButton(Properties properties) throws Exception {
try{
RO7040SelectAllAntigenButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7040SelectAllAntigenButton.isEnabled()) {
throw new Exception("RO7040SelectAllAntigenButton is not Enabled");
}
return RO7040SelectAllAntigenButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7040SelectAllAntigenButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7040SelectAllAntigenButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RO7040IncludeInvalidLabel(Properties properties){
RO7040IncludeInvalidLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7040IncludeInvalidLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7040IncludeInvalidLabel).click(RO7040IncludeInvalidLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7040IncludeInvalidLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7040IncludeInvalidLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7040IncludeInvalidLabel(){
return RO7040IncludeInvalidLabel.getText();
}

public void assertText_RO7040IncludeInvalidLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO7040IncludeInvalidLabel.getText());
}

public boolean verifyText_RO7040IncludeInvalidLabel(String expectedValue){
if(RO7040IncludeInvalidLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7040IncludeInvalidLabel(String attributeName, String expectedValue){
if(RO7040IncludeInvalidLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7040IncludeInvalidLabel(WebDriver driver, Properties properties){
if (getElement_RO7040IncludeInvalidLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7040IncludeInvalidLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7040IncludeInvalidLabel(driver, properties)==null) return null;
}
RO7040IncludeInvalidLabel.isDisplayed();
return RO7040IncludeInvalidLabel;
}

public WebElement verifyEnabled_RO7040IncludeInvalidLabel(Properties properties) throws Exception {
try{
RO7040IncludeInvalidLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7040IncludeInvalidLabel.isEnabled()) {
throw new Exception("RO7040IncludeInvalidLabel is not Enabled");
}
return RO7040IncludeInvalidLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7040IncludeInvalidLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7040IncludeInvalidLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7040IncludeInvalidLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7040IncludeInvalidLabel).perform();
RO7040IncludeInvalidLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO7040IncludeInvalidList(String attributeName, String expectedValue){
if(RO7040IncludeInvalidList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7040IncludeInvalidList(WebDriver driver, Properties properties){
if (getElement_RO7040IncludeInvalidList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7040IncludeInvalidList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7040IncludeInvalidList(driver, properties)==null) return null;
}
RO7040IncludeInvalidList.isDisplayed();
return RO7040IncludeInvalidList;
}

public WebElement verifyEnabled_RO7040IncludeInvalidList(Properties properties) throws Exception {
try{
RO7040IncludeInvalidList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7040IncludeInvalidList.isEnabled()) {
throw new Exception("RO7040IncludeInvalidList is not Enabled");
}
return RO7040IncludeInvalidList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7040IncludeInvalidList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7040IncludeInvalidList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO7040IncludeInvalidList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO7040IncludeInvalidList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO7040IncludeInvalidList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO7040IncludeInvalidList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RO7040ExcludeDoseAfterTextBox(String expectedValue, long millis) throws Exception {
RO7040ExcludeDoseAfterTextBox.clear();
if(expectedValue.trim().length()>0){
RO7040ExcludeDoseAfterTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO7040ExcludeDoseAfterTextBox(Properties properties){
RO7040ExcludeDoseAfterTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7040ExcludeDoseAfterTextBox(Properties properties){
RO7040ExcludeDoseAfterTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7040ExcludeDoseAfterTextBox(){
return RO7040ExcludeDoseAfterTextBox.getAttribute("value");
}

public void assertText_RO7040ExcludeDoseAfterTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO7040ExcludeDoseAfterTextBox.getText());
}

public boolean verifyText_RO7040ExcludeDoseAfterTextBox(String expectedValue){
if(RO7040ExcludeDoseAfterTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7040ExcludeDoseAfterTextBox(String attributeName, String expectedValue){
if(RO7040ExcludeDoseAfterTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7040ExcludeDoseAfterTextBox(WebDriver driver, Properties properties){
if (getElement_RO7040ExcludeDoseAfterTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7040ExcludeDoseAfterTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7040ExcludeDoseAfterTextBox(driver, properties)==null) return null;
}
RO7040ExcludeDoseAfterTextBox.isDisplayed();
return RO7040ExcludeDoseAfterTextBox;
}

public WebElement verifyEnabled_RO7040ExcludeDoseAfterTextBox(Properties properties) throws Exception {
try{
RO7040ExcludeDoseAfterTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7040ExcludeDoseAfterTextBox.isEnabled()) {
throw new Exception("RO7040ExcludeDoseAfterTextBox is not Enabled");
}
return RO7040ExcludeDoseAfterTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7040ExcludeDoseAfterTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7040ExcludeDoseAfterTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7040ExcludeDoseAfterTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7040ExcludeDoseAfterTextBox).perform();
RO7040ExcludeDoseAfterTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO7040GroupbyList(String attributeName, String expectedValue){
if(RO7040GroupbyList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7040GroupbyList(WebDriver driver, Properties properties){
if (getElement_RO7040GroupbyList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7040GroupbyList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7040GroupbyList(driver, properties)==null) return null;
}
RO7040GroupbyList.isDisplayed();
return RO7040GroupbyList;
}

public WebElement verifyEnabled_RO7040GroupbyList(Properties properties) throws Exception {
try{
RO7040GroupbyList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7040GroupbyList.isEnabled()) {
throw new Exception("RO7040GroupbyList is not Enabled");
}
return RO7040GroupbyList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7040GroupbyList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7040GroupbyList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO7040GroupbyList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO7040GroupbyList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO7040GroupbyList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO7040GroupbyList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7040BLink(Properties properties){
RO7040BLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7040BLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7040BLink).click(RO7040BLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7040BLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7040BLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7040BLink(){
return RO7040BLink.getText();
}

public void assertText_RO7040BLink(String expectedValue){
Assert.assertEquals(expectedValue, RO7040BLink.getText());
}

public boolean verifyText_RO7040BLink(String expectedValue){
if(RO7040BLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7040BLink(String attributeName, String expectedValue){
if(RO7040BLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7040BLink(WebDriver driver, Properties properties){
if (getElement_RO7040BLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7040BLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7040BLink(driver, properties)==null) return null;
}
RO7040BLink.isDisplayed();
return RO7040BLink;
}

public WebElement verifyEnabled_RO7040BLink(Properties properties) throws Exception {
try{
RO7040BLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7040BLink.isEnabled()) {
throw new Exception("RO7040BLink is not Enabled");
}
return RO7040BLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7040BLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7040BLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7040BLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7040BLink).perform();
RO7040BLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RO7040BAvailableSchoolTextBox(String expectedValue, long millis) throws Exception {
RO7040BAvailableSchoolTextBox.clear();
if(expectedValue.trim().length()>0){
RO7040BAvailableSchoolTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO7040BAvailableSchoolTextBox(Properties properties){
RO7040BAvailableSchoolTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7040BAvailableSchoolTextBox(Properties properties){
RO7040BAvailableSchoolTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7040BAvailableSchoolTextBox(){
return RO7040BAvailableSchoolTextBox.getAttribute("value");
}

public void assertText_RO7040BAvailableSchoolTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO7040BAvailableSchoolTextBox.getText());
}

public boolean verifyText_RO7040BAvailableSchoolTextBox(String expectedValue){
if(RO7040BAvailableSchoolTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7040BAvailableSchoolTextBox(String attributeName, String expectedValue){
if(RO7040BAvailableSchoolTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7040BAvailableSchoolTextBox(WebDriver driver, Properties properties){
if (getElement_RO7040BAvailableSchoolTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7040BAvailableSchoolTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7040BAvailableSchoolTextBox(driver, properties)==null) return null;
}
RO7040BAvailableSchoolTextBox.isDisplayed();
return RO7040BAvailableSchoolTextBox;
}

public WebElement verifyEnabled_RO7040BAvailableSchoolTextBox(Properties properties) throws Exception {
try{
RO7040BAvailableSchoolTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7040BAvailableSchoolTextBox.isEnabled()) {
throw new Exception("RO7040BAvailableSchoolTextBox is not Enabled");
}
return RO7040BAvailableSchoolTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7040BAvailableSchoolTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7040BAvailableSchoolTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7040BAvailableSchoolTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7040BAvailableSchoolTextBox).perform();
RO7040BAvailableSchoolTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RO7040BSelectedSchoolTextBox(String expectedValue, long millis) throws Exception {
RO7040BSelectedSchoolTextBox.clear();
if(expectedValue.trim().length()>0){
RO7040BSelectedSchoolTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO7040BSelectedSchoolTextBox(Properties properties){
RO7040BSelectedSchoolTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7040BSelectedSchoolTextBox(Properties properties){
RO7040BSelectedSchoolTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7040BSelectedSchoolTextBox(){
return RO7040BSelectedSchoolTextBox.getAttribute("value");
}

public void assertText_RO7040BSelectedSchoolTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO7040BSelectedSchoolTextBox.getText());
}

public boolean verifyText_RO7040BSelectedSchoolTextBox(String expectedValue){
if(RO7040BSelectedSchoolTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7040BSelectedSchoolTextBox(String attributeName, String expectedValue){
if(RO7040BSelectedSchoolTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7040BSelectedSchoolTextBox(WebDriver driver, Properties properties){
if (getElement_RO7040BSelectedSchoolTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7040BSelectedSchoolTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7040BSelectedSchoolTextBox(driver, properties)==null) return null;
}
RO7040BSelectedSchoolTextBox.isDisplayed();
return RO7040BSelectedSchoolTextBox;
}

public WebElement verifyEnabled_RO7040BSelectedSchoolTextBox(Properties properties) throws Exception {
try{
RO7040BSelectedSchoolTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7040BSelectedSchoolTextBox.isEnabled()) {
throw new Exception("RO7040BSelectedSchoolTextBox is not Enabled");
}
return RO7040BSelectedSchoolTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7040BSelectedSchoolTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7040BSelectedSchoolTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7040BSelectedSchoolTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7040BSelectedSchoolTextBox).perform();
RO7040BSelectedSchoolTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7040BSelectAllSchoolButton(Properties properties){
RO7040BSelectAllSchoolButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7040BSelectAllSchoolButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7040BSelectAllSchoolButton).click(RO7040BSelectAllSchoolButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7040BSelectAllSchoolButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7040BSelectAllSchoolButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO7040BSelectAllSchoolButton(String attributeName, String expectedValue){
if(RO7040BSelectAllSchoolButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7040BSelectAllSchoolButton(WebDriver driver, Properties properties){
if (getElement_RO7040BSelectAllSchoolButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7040BSelectAllSchoolButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7040BSelectAllSchoolButton(driver, properties)==null) return null;
}
RO7040BSelectAllSchoolButton.isDisplayed();
return RO7040BSelectAllSchoolButton;
}

public WebElement verifyEnabled_RO7040BSelectAllSchoolButton(Properties properties) throws Exception {
try{
RO7040BSelectAllSchoolButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7040BSelectAllSchoolButton.isEnabled()) {
throw new Exception("RO7040BSelectAllSchoolButton is not Enabled");
}
return RO7040BSelectAllSchoolButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7040BSelectAllSchoolButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7040BSelectAllSchoolButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_RO7040BSelectSchoolList(String attributeName, String expectedValue){
if(RO7040BSelectSchoolList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7040BSelectSchoolList(WebDriver driver, Properties properties){
if (getElement_RO7040BSelectSchoolList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7040BSelectSchoolList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7040BSelectSchoolList(driver, properties)==null) return null;
}
RO7040BSelectSchoolList.isDisplayed();
return RO7040BSelectSchoolList;
}

public WebElement verifyEnabled_RO7040BSelectSchoolList(Properties properties) throws Exception {
try{
RO7040BSelectSchoolList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7040BSelectSchoolList.isEnabled()) {
throw new Exception("RO7040BSelectSchoolList is not Enabled");
}
return RO7040BSelectSchoolList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7040BSelectSchoolList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7040BSelectSchoolList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO7040BSelectSchoolList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO7040BSelectSchoolList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO7040BSelectSchoolList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO7040BSelectSchoolList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7040BSelectSchoolButton(Properties properties){
RO7040BSelectSchoolButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7040BSelectSchoolButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7040BSelectSchoolButton).click(RO7040BSelectSchoolButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7040BSelectSchoolButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7040BSelectSchoolButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO7040BSelectSchoolButton(String attributeName, String expectedValue){
if(RO7040BSelectSchoolButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7040BSelectSchoolButton(WebDriver driver, Properties properties){
if (getElement_RO7040BSelectSchoolButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7040BSelectSchoolButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7040BSelectSchoolButton(driver, properties)==null) return null;
}
RO7040BSelectSchoolButton.isDisplayed();
return RO7040BSelectSchoolButton;
}

public WebElement verifyEnabled_RO7040BSelectSchoolButton(Properties properties) throws Exception {
try{
RO7040BSelectSchoolButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7040BSelectSchoolButton.isEnabled()) {
throw new Exception("RO7040BSelectSchoolButton is not Enabled");
}
return RO7040BSelectSchoolButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7040BSelectSchoolButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7040BSelectSchoolButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RO7040BSchoolYearLabel(Properties properties){
RO7040BSchoolYearLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7040BSchoolYearLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7040BSchoolYearLabel).click(RO7040BSchoolYearLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7040BSchoolYearLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7040BSchoolYearLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7040BSchoolYearLabel(){
return RO7040BSchoolYearLabel.getText();
}

public void assertText_RO7040BSchoolYearLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO7040BSchoolYearLabel.getText());
}

public boolean verifyText_RO7040BSchoolYearLabel(String expectedValue){
if(RO7040BSchoolYearLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7040BSchoolYearLabel(String attributeName, String expectedValue){
if(RO7040BSchoolYearLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7040BSchoolYearLabel(WebDriver driver, Properties properties){
if (getElement_RO7040BSchoolYearLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7040BSchoolYearLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7040BSchoolYearLabel(driver, properties)==null) return null;
}
RO7040BSchoolYearLabel.isDisplayed();
return RO7040BSchoolYearLabel;
}

public WebElement verifyEnabled_RO7040BSchoolYearLabel(Properties properties) throws Exception {
try{
RO7040BSchoolYearLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7040BSchoolYearLabel.isEnabled()) {
throw new Exception("RO7040BSchoolYearLabel is not Enabled");
}
return RO7040BSchoolYearLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7040BSchoolYearLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7040BSchoolYearLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7040BSchoolYearLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7040BSchoolYearLabel).perform();
RO7040BSchoolYearLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO7040BSchoolYearList(String attributeName, String expectedValue){
if(RO7040BSchoolYearList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7040BSchoolYearList(WebDriver driver, Properties properties){
if (getElement_RO7040BSchoolYearList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7040BSchoolYearList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7040BSchoolYearList(driver, properties)==null) return null;
}
RO7040BSchoolYearList.isDisplayed();
return RO7040BSchoolYearList;
}

public WebElement verifyEnabled_RO7040BSchoolYearList(Properties properties) throws Exception {
try{
RO7040BSchoolYearList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7040BSchoolYearList.isEnabled()) {
throw new Exception("RO7040BSchoolYearList is not Enabled");
}
return RO7040BSchoolYearList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7040BSchoolYearList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7040BSchoolYearList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO7040BSchoolYearList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO7040BSchoolYearList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO7040BSchoolYearList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO7040BSchoolYearList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7040BGradeLabel(Properties properties){
RO7040BGradeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7040BGradeLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7040BGradeLabel).click(RO7040BGradeLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7040BGradeLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7040BGradeLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7040BGradeLabel(){
return RO7040BGradeLabel.getText();
}

public void assertText_RO7040BGradeLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO7040BGradeLabel.getText());
}

public boolean verifyText_RO7040BGradeLabel(String expectedValue){
if(RO7040BGradeLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7040BGradeLabel(String attributeName, String expectedValue){
if(RO7040BGradeLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7040BGradeLabel(WebDriver driver, Properties properties){
if (getElement_RO7040BGradeLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7040BGradeLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7040BGradeLabel(driver, properties)==null) return null;
}
RO7040BGradeLabel.isDisplayed();
return RO7040BGradeLabel;
}

public WebElement verifyEnabled_RO7040BGradeLabel(Properties properties) throws Exception {
try{
RO7040BGradeLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7040BGradeLabel.isEnabled()) {
throw new Exception("RO7040BGradeLabel is not Enabled");
}
return RO7040BGradeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7040BGradeLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7040BGradeLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7040BGradeLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7040BGradeLabel).perform();
RO7040BGradeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO7040BGradeList(String attributeName, String expectedValue){
if(RO7040BGradeList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7040BGradeList(WebDriver driver, Properties properties){
if (getElement_RO7040BGradeList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7040BGradeList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7040BGradeList(driver, properties)==null) return null;
}
RO7040BGradeList.isDisplayed();
return RO7040BGradeList;
}

public WebElement verifyEnabled_RO7040BGradeList(Properties properties) throws Exception {
try{
RO7040BGradeList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7040BGradeList.isEnabled()) {
throw new Exception("RO7040BGradeList is not Enabled");
}
return RO7040BGradeList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7040BGradeList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7040BGradeList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO7040BGradeList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO7040BGradeList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO7040BGradeList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO7040BGradeList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7040BDiseaseLabel(Properties properties){
RO7040BDiseaseLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7040BDiseaseLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7040BDiseaseLabel).click(RO7040BDiseaseLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7040BDiseaseLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7040BDiseaseLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7040BDiseaseLabel(){
return RO7040BDiseaseLabel.getText();
}

public void assertText_RO7040BDiseaseLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO7040BDiseaseLabel.getText());
}

public boolean verifyText_RO7040BDiseaseLabel(String expectedValue){
if(RO7040BDiseaseLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7040BDiseaseLabel(String attributeName, String expectedValue){
if(RO7040BDiseaseLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7040BDiseaseLabel(WebDriver driver, Properties properties){
if (getElement_RO7040BDiseaseLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7040BDiseaseLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7040BDiseaseLabel(driver, properties)==null) return null;
}
RO7040BDiseaseLabel.isDisplayed();
return RO7040BDiseaseLabel;
}

public WebElement verifyEnabled_RO7040BDiseaseLabel(Properties properties) throws Exception {
try{
RO7040BDiseaseLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7040BDiseaseLabel.isEnabled()) {
throw new Exception("RO7040BDiseaseLabel is not Enabled");
}
return RO7040BDiseaseLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7040BDiseaseLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7040BDiseaseLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7040BDiseaseLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7040BDiseaseLabel).perform();
RO7040BDiseaseLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO7040BDiseaseList(String attributeName, String expectedValue){
if(RO7040BDiseaseList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7040BDiseaseList(WebDriver driver, Properties properties){
if (getElement_RO7040BDiseaseList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7040BDiseaseList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7040BDiseaseList(driver, properties)==null) return null;
}
RO7040BDiseaseList.isDisplayed();
return RO7040BDiseaseList;
}

public WebElement verifyEnabled_RO7040BDiseaseList(Properties properties) throws Exception {
try{
RO7040BDiseaseList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7040BDiseaseList.isEnabled()) {
throw new Exception("RO7040BDiseaseList is not Enabled");
}
return RO7040BDiseaseList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7040BDiseaseList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7040BDiseaseList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO7040BDiseaseList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO7040BDiseaseList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO7040BDiseaseList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO7040BDiseaseList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RO7040BAvailableAntigenTextBox(String expectedValue, long millis) throws Exception {
RO7040BAvailableAntigenTextBox.clear();
if(expectedValue.trim().length()>0){
RO7040BAvailableAntigenTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO7040BAvailableAntigenTextBox(Properties properties){
RO7040BAvailableAntigenTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7040BAvailableAntigenTextBox(Properties properties){
RO7040BAvailableAntigenTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7040BAvailableAntigenTextBox(){
return RO7040BAvailableAntigenTextBox.getAttribute("value");
}

public void assertText_RO7040BAvailableAntigenTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO7040BAvailableAntigenTextBox.getText());
}

public boolean verifyText_RO7040BAvailableAntigenTextBox(String expectedValue){
if(RO7040BAvailableAntigenTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7040BAvailableAntigenTextBox(String attributeName, String expectedValue){
if(RO7040BAvailableAntigenTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7040BAvailableAntigenTextBox(WebDriver driver, Properties properties){
if (getElement_RO7040BAvailableAntigenTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7040BAvailableAntigenTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7040BAvailableAntigenTextBox(driver, properties)==null) return null;
}
RO7040BAvailableAntigenTextBox.isDisplayed();
return RO7040BAvailableAntigenTextBox;
}

public WebElement verifyEnabled_RO7040BAvailableAntigenTextBox(Properties properties) throws Exception {
try{
RO7040BAvailableAntigenTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7040BAvailableAntigenTextBox.isEnabled()) {
throw new Exception("RO7040BAvailableAntigenTextBox is not Enabled");
}
return RO7040BAvailableAntigenTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7040BAvailableAntigenTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7040BAvailableAntigenTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7040BAvailableAntigenTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7040BAvailableAntigenTextBox).perform();
RO7040BAvailableAntigenTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RO7040BSelectedAntigenTextBox(String expectedValue, long millis) throws Exception {
RO7040BSelectedAntigenTextBox.clear();
if(expectedValue.trim().length()>0){
RO7040BSelectedAntigenTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO7040BSelectedAntigenTextBox(Properties properties){
RO7040BSelectedAntigenTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7040BSelectedAntigenTextBox(Properties properties){
RO7040BSelectedAntigenTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7040BSelectedAntigenTextBox(){
return RO7040BSelectedAntigenTextBox.getAttribute("value");
}

public void assertText_RO7040BSelectedAntigenTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO7040BSelectedAntigenTextBox.getText());
}

public boolean verifyText_RO7040BSelectedAntigenTextBox(String expectedValue){
if(RO7040BSelectedAntigenTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7040BSelectedAntigenTextBox(String attributeName, String expectedValue){
if(RO7040BSelectedAntigenTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7040BSelectedAntigenTextBox(WebDriver driver, Properties properties){
if (getElement_RO7040BSelectedAntigenTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7040BSelectedAntigenTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7040BSelectedAntigenTextBox(driver, properties)==null) return null;
}
RO7040BSelectedAntigenTextBox.isDisplayed();
return RO7040BSelectedAntigenTextBox;
}

public WebElement verifyEnabled_RO7040BSelectedAntigenTextBox(Properties properties) throws Exception {
try{
RO7040BSelectedAntigenTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7040BSelectedAntigenTextBox.isEnabled()) {
throw new Exception("RO7040BSelectedAntigenTextBox is not Enabled");
}
return RO7040BSelectedAntigenTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7040BSelectedAntigenTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7040BSelectedAntigenTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7040BSelectedAntigenTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7040BSelectedAntigenTextBox).perform();
RO7040BSelectedAntigenTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7040BSelectAllAntigenButton(Properties properties){
RO7040BSelectAllAntigenButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7040BSelectAllAntigenButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7040BSelectAllAntigenButton).click(RO7040BSelectAllAntigenButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7040BSelectAllAntigenButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7040BSelectAllAntigenButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO7040BSelectAllAntigenButton(String attributeName, String expectedValue){
if(RO7040BSelectAllAntigenButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7040BSelectAllAntigenButton(WebDriver driver, Properties properties){
if (getElement_RO7040BSelectAllAntigenButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7040BSelectAllAntigenButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7040BSelectAllAntigenButton(driver, properties)==null) return null;
}
RO7040BSelectAllAntigenButton.isDisplayed();
return RO7040BSelectAllAntigenButton;
}

public WebElement verifyEnabled_RO7040BSelectAllAntigenButton(Properties properties) throws Exception {
try{
RO7040BSelectAllAntigenButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7040BSelectAllAntigenButton.isEnabled()) {
throw new Exception("RO7040BSelectAllAntigenButton is not Enabled");
}
return RO7040BSelectAllAntigenButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7040BSelectAllAntigenButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7040BSelectAllAntigenButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RO7040BIncludeInvalidLabel(Properties properties){
RO7040BIncludeInvalidLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7040BIncludeInvalidLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7040BIncludeInvalidLabel).click(RO7040BIncludeInvalidLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7040BIncludeInvalidLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7040BIncludeInvalidLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7040BIncludeInvalidLabel(){
return RO7040BIncludeInvalidLabel.getText();
}

public void assertText_RO7040BIncludeInvalidLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO7040BIncludeInvalidLabel.getText());
}

public boolean verifyText_RO7040BIncludeInvalidLabel(String expectedValue){
if(RO7040BIncludeInvalidLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7040BIncludeInvalidLabel(String attributeName, String expectedValue){
if(RO7040BIncludeInvalidLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7040BIncludeInvalidLabel(WebDriver driver, Properties properties){
if (getElement_RO7040BIncludeInvalidLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7040BIncludeInvalidLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7040BIncludeInvalidLabel(driver, properties)==null) return null;
}
RO7040BIncludeInvalidLabel.isDisplayed();
return RO7040BIncludeInvalidLabel;
}

public WebElement verifyEnabled_RO7040BIncludeInvalidLabel(Properties properties) throws Exception {
try{
RO7040BIncludeInvalidLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7040BIncludeInvalidLabel.isEnabled()) {
throw new Exception("RO7040BIncludeInvalidLabel is not Enabled");
}
return RO7040BIncludeInvalidLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7040BIncludeInvalidLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7040BIncludeInvalidLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7040BIncludeInvalidLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7040BIncludeInvalidLabel).perform();
RO7040BIncludeInvalidLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO7040BIncludeInvalidList(String attributeName, String expectedValue){
if(RO7040BIncludeInvalidList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7040BIncludeInvalidList(WebDriver driver, Properties properties){
if (getElement_RO7040BIncludeInvalidList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7040BIncludeInvalidList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7040BIncludeInvalidList(driver, properties)==null) return null;
}
RO7040BIncludeInvalidList.isDisplayed();
return RO7040BIncludeInvalidList;
}

public WebElement verifyEnabled_RO7040BIncludeInvalidList(Properties properties) throws Exception {
try{
RO7040BIncludeInvalidList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7040BIncludeInvalidList.isEnabled()) {
throw new Exception("RO7040BIncludeInvalidList is not Enabled");
}
return RO7040BIncludeInvalidList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7040BIncludeInvalidList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7040BIncludeInvalidList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO7040BIncludeInvalidList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO7040BIncludeInvalidList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO7040BIncludeInvalidList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO7040BIncludeInvalidList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RO7040BExcludeDoseAfterTextBox(String expectedValue, long millis) throws Exception {
RO7040BExcludeDoseAfterTextBox.clear();
if(expectedValue.trim().length()>0){
RO7040BExcludeDoseAfterTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO7040BExcludeDoseAfterTextBox(Properties properties){
RO7040BExcludeDoseAfterTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7040BExcludeDoseAfterTextBox(Properties properties){
RO7040BExcludeDoseAfterTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7040BExcludeDoseAfterTextBox(){
return RO7040BExcludeDoseAfterTextBox.getAttribute("value");
}

public void assertText_RO7040BExcludeDoseAfterTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO7040BExcludeDoseAfterTextBox.getText());
}

public boolean verifyText_RO7040BExcludeDoseAfterTextBox(String expectedValue){
if(RO7040BExcludeDoseAfterTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7040BExcludeDoseAfterTextBox(String attributeName, String expectedValue){
if(RO7040BExcludeDoseAfterTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7040BExcludeDoseAfterTextBox(WebDriver driver, Properties properties){
if (getElement_RO7040BExcludeDoseAfterTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7040BExcludeDoseAfterTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7040BExcludeDoseAfterTextBox(driver, properties)==null) return null;
}
RO7040BExcludeDoseAfterTextBox.isDisplayed();
return RO7040BExcludeDoseAfterTextBox;
}

public WebElement verifyEnabled_RO7040BExcludeDoseAfterTextBox(Properties properties) throws Exception {
try{
RO7040BExcludeDoseAfterTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7040BExcludeDoseAfterTextBox.isEnabled()) {
throw new Exception("RO7040BExcludeDoseAfterTextBox is not Enabled");
}
return RO7040BExcludeDoseAfterTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7040BExcludeDoseAfterTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7040BExcludeDoseAfterTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7040BExcludeDoseAfterTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7040BExcludeDoseAfterTextBox).perform();
RO7040BExcludeDoseAfterTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO7040BGroupbyList(String attributeName, String expectedValue){
if(RO7040BGroupbyList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7040BGroupbyList(WebDriver driver, Properties properties){
if (getElement_RO7040BGroupbyList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7040BGroupbyList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7040BGroupbyList(driver, properties)==null) return null;
}
RO7040BGroupbyList.isDisplayed();
return RO7040BGroupbyList;
}

public WebElement verifyEnabled_RO7040BGroupbyList(Properties properties) throws Exception {
try{
RO7040BGroupbyList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7040BGroupbyList.isEnabled()) {
throw new Exception("RO7040BGroupbyList is not Enabled");
}
return RO7040BGroupbyList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7040BGroupbyList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7040BGroupbyList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO7040BGroupbyList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO7040BGroupbyList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO7040BGroupbyList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO7040BGroupbyList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7040BShowClientListLabel(Properties properties){
RO7040BShowClientListLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7040BShowClientListLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7040BShowClientListLabel).click(RO7040BShowClientListLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7040BShowClientListLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7040BShowClientListLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7040BShowClientListLabel(){
return RO7040BShowClientListLabel.getText();
}

public void assertText_RO7040BShowClientListLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO7040BShowClientListLabel.getText());
}

public boolean verifyText_RO7040BShowClientListLabel(String expectedValue){
if(RO7040BShowClientListLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7040BShowClientListLabel(String attributeName, String expectedValue){
if(RO7040BShowClientListLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7040BShowClientListLabel(WebDriver driver, Properties properties){
if (getElement_RO7040BShowClientListLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7040BShowClientListLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7040BShowClientListLabel(driver, properties)==null) return null;
}
RO7040BShowClientListLabel.isDisplayed();
return RO7040BShowClientListLabel;
}

public WebElement verifyEnabled_RO7040BShowClientListLabel(Properties properties) throws Exception {
try{
RO7040BShowClientListLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7040BShowClientListLabel.isEnabled()) {
throw new Exception("RO7040BShowClientListLabel is not Enabled");
}
return RO7040BShowClientListLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7040BShowClientListLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7040BShowClientListLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7040BShowClientListLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7040BShowClientListLabel).perform();
RO7040BShowClientListLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO7040BShowClientListList(String attributeName, String expectedValue){
if(RO7040BShowClientListList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7040BShowClientListList(WebDriver driver, Properties properties){
if (getElement_RO7040BShowClientListList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7040BShowClientListList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7040BShowClientListList(driver, properties)==null) return null;
}
RO7040BShowClientListList.isDisplayed();
return RO7040BShowClientListList;
}

public WebElement verifyEnabled_RO7040BShowClientListList(Properties properties) throws Exception {
try{
RO7040BShowClientListList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7040BShowClientListList.isEnabled()) {
throw new Exception("RO7040BShowClientListList is not Enabled");
}
return RO7040BShowClientListList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7040BShowClientListList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7040BShowClientListList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO7040BShowClientListList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO7040BShowClientListList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO7040BShowClientListList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO7040BShowClientListList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7070Link(Properties properties){
RO7070Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7070Link_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7070Link).click(RO7070Link).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7070Link_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7070Link);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7070Link(){
return RO7070Link.getText();
}

public void assertText_RO7070Link(String expectedValue){
Assert.assertEquals(expectedValue, RO7070Link.getText());
}

public boolean verifyText_RO7070Link(String expectedValue){
if(RO7070Link.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7070Link(String attributeName, String expectedValue){
if(RO7070Link.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7070Link(WebDriver driver, Properties properties){
if (getElement_RO7070Link(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7070Link");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7070Link(driver, properties)==null) return null;
}
RO7070Link.isDisplayed();
return RO7070Link;
}

public WebElement verifyEnabled_RO7070Link(Properties properties) throws Exception {
try{
RO7070Link.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7070Link.isEnabled()) {
throw new Exception("RO7070Link is not Enabled");
}
return RO7070Link;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7070Link(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7070Link");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7070Link(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7070Link).perform();
RO7070Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RO7070ClientIDTextBox(String expectedValue, long millis) throws Exception {
RO7070ClientIDTextBox.clear();
if(expectedValue.trim().length()>0){
RO7070ClientIDTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO7070ClientIDTextBox(Properties properties){
RO7070ClientIDTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7070ClientIDTextBox(Properties properties){
RO7070ClientIDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7070ClientIDTextBox(){
return RO7070ClientIDTextBox.getAttribute("value");
}

public void assertText_RO7070ClientIDTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO7070ClientIDTextBox.getText());
}

public boolean verifyText_RO7070ClientIDTextBox(String expectedValue){
if(RO7070ClientIDTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7070ClientIDTextBox(String attributeName, String expectedValue){
if(RO7070ClientIDTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7070ClientIDTextBox(WebDriver driver, Properties properties){
if (getElement_RO7070ClientIDTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7070ClientIDTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7070ClientIDTextBox(driver, properties)==null) return null;
}
RO7070ClientIDTextBox.isDisplayed();
return RO7070ClientIDTextBox;
}

public WebElement verifyEnabled_RO7070ClientIDTextBox(Properties properties) throws Exception {
try{
RO7070ClientIDTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7070ClientIDTextBox.isEnabled()) {
throw new Exception("RO7070ClientIDTextBox is not Enabled");
}
return RO7070ClientIDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7070ClientIDTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7070ClientIDTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7070ClientIDTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7070ClientIDTextBox).perform();
RO7070ClientIDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RO7070ResultSetIDTextBox(String expectedValue, long millis) throws Exception {
RO7070ResultSetIDTextBox.clear();
if(expectedValue.trim().length()>0){
RO7070ResultSetIDTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO7070ResultSetIDTextBox(Properties properties){
RO7070ResultSetIDTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7070ResultSetIDTextBox(Properties properties){
RO7070ResultSetIDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7070ResultSetIDTextBox(){
return RO7070ResultSetIDTextBox.getAttribute("value");
}

public void assertText_RO7070ResultSetIDTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO7070ResultSetIDTextBox.getText());
}

public boolean verifyText_RO7070ResultSetIDTextBox(String expectedValue){
if(RO7070ResultSetIDTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7070ResultSetIDTextBox(String attributeName, String expectedValue){
if(RO7070ResultSetIDTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7070ResultSetIDTextBox(WebDriver driver, Properties properties){
if (getElement_RO7070ResultSetIDTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7070ResultSetIDTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7070ResultSetIDTextBox(driver, properties)==null) return null;
}
RO7070ResultSetIDTextBox.isDisplayed();
return RO7070ResultSetIDTextBox;
}

public WebElement verifyEnabled_RO7070ResultSetIDTextBox(Properties properties) throws Exception {
try{
RO7070ResultSetIDTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7070ResultSetIDTextBox.isEnabled()) {
throw new Exception("RO7070ResultSetIDTextBox is not Enabled");
}
return RO7070ResultSetIDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7070ResultSetIDTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7070ResultSetIDTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7070ResultSetIDTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7070ResultSetIDTextBox).perform();
RO7070ResultSetIDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RO7070MIEIDTextBox(String expectedValue, long millis) throws Exception {
RO7070MIEIDTextBox.clear();
if(expectedValue.trim().length()>0){
RO7070MIEIDTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO7070MIEIDTextBox(Properties properties){
RO7070MIEIDTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7070MIEIDTextBox(Properties properties){
RO7070MIEIDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7070MIEIDTextBox(){
return RO7070MIEIDTextBox.getAttribute("value");
}

public void assertText_RO7070MIEIDTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO7070MIEIDTextBox.getText());
}

public boolean verifyText_RO7070MIEIDTextBox(String expectedValue){
if(RO7070MIEIDTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7070MIEIDTextBox(String attributeName, String expectedValue){
if(RO7070MIEIDTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7070MIEIDTextBox(WebDriver driver, Properties properties){
if (getElement_RO7070MIEIDTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7070MIEIDTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7070MIEIDTextBox(driver, properties)==null) return null;
}
RO7070MIEIDTextBox.isDisplayed();
return RO7070MIEIDTextBox;
}

public WebElement verifyEnabled_RO7070MIEIDTextBox(Properties properties) throws Exception {
try{
RO7070MIEIDTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7070MIEIDTextBox.isEnabled()) {
throw new Exception("RO7070MIEIDTextBox is not Enabled");
}
return RO7070MIEIDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7070MIEIDTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7070MIEIDTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7070MIEIDTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7070MIEIDTextBox).perform();
RO7070MIEIDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7070HCNOrOIIDLabel(Properties properties){
RO7070HCNOrOIIDLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7070HCNOrOIIDLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7070HCNOrOIIDLabel).click(RO7070HCNOrOIIDLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7070HCNOrOIIDLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7070HCNOrOIIDLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7070HCNOrOIIDLabel(){
return RO7070HCNOrOIIDLabel.getText();
}

public void assertText_RO7070HCNOrOIIDLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO7070HCNOrOIIDLabel.getText());
}

public boolean verifyText_RO7070HCNOrOIIDLabel(String expectedValue){
if(RO7070HCNOrOIIDLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7070HCNOrOIIDLabel(String attributeName, String expectedValue){
if(RO7070HCNOrOIIDLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7070HCNOrOIIDLabel(WebDriver driver, Properties properties){
if (getElement_RO7070HCNOrOIIDLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7070HCNOrOIIDLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7070HCNOrOIIDLabel(driver, properties)==null) return null;
}
RO7070HCNOrOIIDLabel.isDisplayed();
return RO7070HCNOrOIIDLabel;
}

public WebElement verifyEnabled_RO7070HCNOrOIIDLabel(Properties properties) throws Exception {
try{
RO7070HCNOrOIIDLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7070HCNOrOIIDLabel.isEnabled()) {
throw new Exception("RO7070HCNOrOIIDLabel is not Enabled");
}
return RO7070HCNOrOIIDLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7070HCNOrOIIDLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7070HCNOrOIIDLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7070HCNOrOIIDLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7070HCNOrOIIDLabel).perform();
RO7070HCNOrOIIDLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO7070HCNOrOIIDList(String attributeName, String expectedValue){
if(RO7070HCNOrOIIDList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7070HCNOrOIIDList(WebDriver driver, Properties properties){
if (getElement_RO7070HCNOrOIIDList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7070HCNOrOIIDList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7070HCNOrOIIDList(driver, properties)==null) return null;
}
RO7070HCNOrOIIDList.isDisplayed();
return RO7070HCNOrOIIDList;
}

public WebElement verifyEnabled_RO7070HCNOrOIIDList(Properties properties) throws Exception {
try{
RO7070HCNOrOIIDList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7070HCNOrOIIDList.isEnabled()) {
throw new Exception("RO7070HCNOrOIIDList is not Enabled");
}
return RO7070HCNOrOIIDList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7070HCNOrOIIDList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7070HCNOrOIIDList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO7070HCNOrOIIDList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO7070HCNOrOIIDList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO7070HCNOrOIIDList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO7070HCNOrOIIDList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7070IncludeContraLabel(Properties properties){
RO7070IncludeContraLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7070IncludeContraLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7070IncludeContraLabel).click(RO7070IncludeContraLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7070IncludeContraLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7070IncludeContraLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7070IncludeContraLabel(){
return RO7070IncludeContraLabel.getText();
}

public void assertText_RO7070IncludeContraLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO7070IncludeContraLabel.getText());
}

public boolean verifyText_RO7070IncludeContraLabel(String expectedValue){
if(RO7070IncludeContraLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7070IncludeContraLabel(String attributeName, String expectedValue){
if(RO7070IncludeContraLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7070IncludeContraLabel(WebDriver driver, Properties properties){
if (getElement_RO7070IncludeContraLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7070IncludeContraLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7070IncludeContraLabel(driver, properties)==null) return null;
}
RO7070IncludeContraLabel.isDisplayed();
return RO7070IncludeContraLabel;
}

public WebElement verifyEnabled_RO7070IncludeContraLabel(Properties properties) throws Exception {
try{
RO7070IncludeContraLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7070IncludeContraLabel.isEnabled()) {
throw new Exception("RO7070IncludeContraLabel is not Enabled");
}
return RO7070IncludeContraLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7070IncludeContraLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7070IncludeContraLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7070IncludeContraLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7070IncludeContraLabel).perform();
RO7070IncludeContraLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO7070IncludeContraList(String attributeName, String expectedValue){
if(RO7070IncludeContraList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7070IncludeContraList(WebDriver driver, Properties properties){
if (getElement_RO7070IncludeContraList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7070IncludeContraList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7070IncludeContraList(driver, properties)==null) return null;
}
RO7070IncludeContraList.isDisplayed();
return RO7070IncludeContraList;
}

public WebElement verifyEnabled_RO7070IncludeContraList(Properties properties) throws Exception {
try{
RO7070IncludeContraList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7070IncludeContraList.isEnabled()) {
throw new Exception("RO7070IncludeContraList is not Enabled");
}
return RO7070IncludeContraList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7070IncludeContraList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7070IncludeContraList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO7070IncludeContraList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO7070IncludeContraList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO7070IncludeContraList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO7070IncludeContraList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7070FLink(Properties properties){
RO7070FLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7070FLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7070FLink).click(RO7070FLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7070FLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7070FLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7070FLink(){
return RO7070FLink.getText();
}

public void assertText_RO7070FLink(String expectedValue){
Assert.assertEquals(expectedValue, RO7070FLink.getText());
}

public boolean verifyText_RO7070FLink(String expectedValue){
if(RO7070FLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7070FLink(String attributeName, String expectedValue){
if(RO7070FLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7070FLink(WebDriver driver, Properties properties){
if (getElement_RO7070FLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7070FLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7070FLink(driver, properties)==null) return null;
}
RO7070FLink.isDisplayed();
return RO7070FLink;
}

public WebElement verifyEnabled_RO7070FLink(Properties properties) throws Exception {
try{
RO7070FLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7070FLink.isEnabled()) {
throw new Exception("RO7070FLink is not Enabled");
}
return RO7070FLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7070FLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7070FLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7070FLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7070FLink).perform();
RO7070FLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7090Link(Properties properties){
RO7090Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7090Link_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7090Link).click(RO7090Link).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7090Link_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7090Link);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7090Link(){
return RO7090Link.getText();
}

public void assertText_RO7090Link(String expectedValue){
Assert.assertEquals(expectedValue, RO7090Link.getText());
}

public boolean verifyText_RO7090Link(String expectedValue){
if(RO7090Link.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7090Link(String attributeName, String expectedValue){
if(RO7090Link.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7090Link(WebDriver driver, Properties properties){
if (getElement_RO7090Link(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7090Link");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7090Link(driver, properties)==null) return null;
}
RO7090Link.isDisplayed();
return RO7090Link;
}

public WebElement verifyEnabled_RO7090Link(Properties properties) throws Exception {
try{
RO7090Link.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7090Link.isEnabled()) {
throw new Exception("RO7090Link is not Enabled");
}
return RO7090Link;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7090Link(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7090Link");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7090Link(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7090Link).perform();
RO7090Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RO7090DateAdminFromTextBox(String expectedValue, long millis) throws Exception {
RO7090DateAdminFromTextBox.clear();
if(expectedValue.trim().length()>0){
RO7090DateAdminFromTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO7090DateAdminFromTextBox(Properties properties){
RO7090DateAdminFromTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7090DateAdminFromTextBox(Properties properties){
RO7090DateAdminFromTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7090DateAdminFromTextBox(){
return RO7090DateAdminFromTextBox.getAttribute("value");
}

public void assertText_RO7090DateAdminFromTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO7090DateAdminFromTextBox.getText());
}

public boolean verifyText_RO7090DateAdminFromTextBox(String expectedValue){
if(RO7090DateAdminFromTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7090DateAdminFromTextBox(String attributeName, String expectedValue){
if(RO7090DateAdminFromTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7090DateAdminFromTextBox(WebDriver driver, Properties properties){
if (getElement_RO7090DateAdminFromTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7090DateAdminFromTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7090DateAdminFromTextBox(driver, properties)==null) return null;
}
RO7090DateAdminFromTextBox.isDisplayed();
return RO7090DateAdminFromTextBox;
}

public WebElement verifyEnabled_RO7090DateAdminFromTextBox(Properties properties) throws Exception {
try{
RO7090DateAdminFromTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7090DateAdminFromTextBox.isEnabled()) {
throw new Exception("RO7090DateAdminFromTextBox is not Enabled");
}
return RO7090DateAdminFromTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7090DateAdminFromTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7090DateAdminFromTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7090DateAdminFromTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7090DateAdminFromTextBox).perform();
RO7090DateAdminFromTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RO7090DateAdminToTextBox(String expectedValue, long millis) throws Exception {
RO7090DateAdminToTextBox.clear();
if(expectedValue.trim().length()>0){
RO7090DateAdminToTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO7090DateAdminToTextBox(Properties properties){
RO7090DateAdminToTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7090DateAdminToTextBox(Properties properties){
RO7090DateAdminToTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7090DateAdminToTextBox(){
return RO7090DateAdminToTextBox.getAttribute("value");
}

public void assertText_RO7090DateAdminToTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO7090DateAdminToTextBox.getText());
}

public boolean verifyText_RO7090DateAdminToTextBox(String expectedValue){
if(RO7090DateAdminToTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7090DateAdminToTextBox(String attributeName, String expectedValue){
if(RO7090DateAdminToTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7090DateAdminToTextBox(WebDriver driver, Properties properties){
if (getElement_RO7090DateAdminToTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7090DateAdminToTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7090DateAdminToTextBox(driver, properties)==null) return null;
}
RO7090DateAdminToTextBox.isDisplayed();
return RO7090DateAdminToTextBox;
}

public WebElement verifyEnabled_RO7090DateAdminToTextBox(Properties properties) throws Exception {
try{
RO7090DateAdminToTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7090DateAdminToTextBox.isEnabled()) {
throw new Exception("RO7090DateAdminToTextBox is not Enabled");
}
return RO7090DateAdminToTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7090DateAdminToTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7090DateAdminToTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7090DateAdminToTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7090DateAdminToTextBox).perform();
RO7090DateAdminToTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RO7090AvailableAgentTextBox(String expectedValue, long millis) throws Exception {
RO7090AvailableAgentTextBox.clear();
if(expectedValue.trim().length()>0){
RO7090AvailableAgentTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO7090AvailableAgentTextBox(Properties properties){
RO7090AvailableAgentTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7090AvailableAgentTextBox(Properties properties){
RO7090AvailableAgentTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7090AvailableAgentTextBox(){
return RO7090AvailableAgentTextBox.getAttribute("value");
}

public void assertText_RO7090AvailableAgentTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO7090AvailableAgentTextBox.getText());
}

public boolean verifyText_RO7090AvailableAgentTextBox(String expectedValue){
if(RO7090AvailableAgentTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7090AvailableAgentTextBox(String attributeName, String expectedValue){
if(RO7090AvailableAgentTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7090AvailableAgentTextBox(WebDriver driver, Properties properties){
if (getElement_RO7090AvailableAgentTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7090AvailableAgentTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7090AvailableAgentTextBox(driver, properties)==null) return null;
}
RO7090AvailableAgentTextBox.isDisplayed();
return RO7090AvailableAgentTextBox;
}

public WebElement verifyEnabled_RO7090AvailableAgentTextBox(Properties properties) throws Exception {
try{
RO7090AvailableAgentTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7090AvailableAgentTextBox.isEnabled()) {
throw new Exception("RO7090AvailableAgentTextBox is not Enabled");
}
return RO7090AvailableAgentTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7090AvailableAgentTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7090AvailableAgentTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7090AvailableAgentTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7090AvailableAgentTextBox).perform();
RO7090AvailableAgentTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RO7090SelectedAgentTextBox(String expectedValue, long millis) throws Exception {
RO7090SelectedAgentTextBox.clear();
if(expectedValue.trim().length()>0){
RO7090SelectedAgentTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO7090SelectedAgentTextBox(Properties properties){
RO7090SelectedAgentTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7090SelectedAgentTextBox(Properties properties){
RO7090SelectedAgentTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7090SelectedAgentTextBox(){
return RO7090SelectedAgentTextBox.getAttribute("value");
}

public void assertText_RO7090SelectedAgentTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO7090SelectedAgentTextBox.getText());
}

public boolean verifyText_RO7090SelectedAgentTextBox(String expectedValue){
if(RO7090SelectedAgentTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7090SelectedAgentTextBox(String attributeName, String expectedValue){
if(RO7090SelectedAgentTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7090SelectedAgentTextBox(WebDriver driver, Properties properties){
if (getElement_RO7090SelectedAgentTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7090SelectedAgentTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7090SelectedAgentTextBox(driver, properties)==null) return null;
}
RO7090SelectedAgentTextBox.isDisplayed();
return RO7090SelectedAgentTextBox;
}

public WebElement verifyEnabled_RO7090SelectedAgentTextBox(Properties properties) throws Exception {
try{
RO7090SelectedAgentTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7090SelectedAgentTextBox.isEnabled()) {
throw new Exception("RO7090SelectedAgentTextBox is not Enabled");
}
return RO7090SelectedAgentTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7090SelectedAgentTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7090SelectedAgentTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7090SelectedAgentTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7090SelectedAgentTextBox).perform();
RO7090SelectedAgentTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7090SelectAllAgentButton(Properties properties){
RO7090SelectAllAgentButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7090SelectAllAgentButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7090SelectAllAgentButton).click(RO7090SelectAllAgentButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7090SelectAllAgentButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7090SelectAllAgentButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO7090SelectAllAgentButton(String attributeName, String expectedValue){
if(RO7090SelectAllAgentButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7090SelectAllAgentButton(WebDriver driver, Properties properties){
if (getElement_RO7090SelectAllAgentButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7090SelectAllAgentButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7090SelectAllAgentButton(driver, properties)==null) return null;
}
RO7090SelectAllAgentButton.isDisplayed();
return RO7090SelectAllAgentButton;
}

public WebElement verifyEnabled_RO7090SelectAllAgentButton(Properties properties) throws Exception {
try{
RO7090SelectAllAgentButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7090SelectAllAgentButton.isEnabled()) {
throw new Exception("RO7090SelectAllAgentButton is not Enabled");
}
return RO7090SelectAllAgentButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7090SelectAllAgentButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7090SelectAllAgentButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RO7090LocationTypeLabel(Properties properties){
RO7090LocationTypeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7090LocationTypeLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7090LocationTypeLabel).click(RO7090LocationTypeLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7090LocationTypeLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7090LocationTypeLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7090LocationTypeLabel(){
return RO7090LocationTypeLabel.getText();
}

public void assertText_RO7090LocationTypeLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO7090LocationTypeLabel.getText());
}

public boolean verifyText_RO7090LocationTypeLabel(String expectedValue){
if(RO7090LocationTypeLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7090LocationTypeLabel(String attributeName, String expectedValue){
if(RO7090LocationTypeLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7090LocationTypeLabel(WebDriver driver, Properties properties){
if (getElement_RO7090LocationTypeLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7090LocationTypeLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7090LocationTypeLabel(driver, properties)==null) return null;
}
RO7090LocationTypeLabel.isDisplayed();
return RO7090LocationTypeLabel;
}

public WebElement verifyEnabled_RO7090LocationTypeLabel(Properties properties) throws Exception {
try{
RO7090LocationTypeLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7090LocationTypeLabel.isEnabled()) {
throw new Exception("RO7090LocationTypeLabel is not Enabled");
}
return RO7090LocationTypeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7090LocationTypeLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7090LocationTypeLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7090LocationTypeLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7090LocationTypeLabel).perform();
RO7090LocationTypeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO7090LocationTypeList(String attributeName, String expectedValue){
if(RO7090LocationTypeList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7090LocationTypeList(WebDriver driver, Properties properties){
if (getElement_RO7090LocationTypeList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7090LocationTypeList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7090LocationTypeList(driver, properties)==null) return null;
}
RO7090LocationTypeList.isDisplayed();
return RO7090LocationTypeList;
}

public WebElement verifyEnabled_RO7090LocationTypeList(Properties properties) throws Exception {
try{
RO7090LocationTypeList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7090LocationTypeList.isEnabled()) {
throw new Exception("RO7090LocationTypeList is not Enabled");
}
return RO7090LocationTypeList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7090LocationTypeList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7090LocationTypeList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO7090LocationTypeList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO7090LocationTypeList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO7090LocationTypeList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO7090LocationTypeList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RO7090DOBFromTextBox(String expectedValue, long millis) throws Exception {
RO7090DOBFromTextBox.clear();
if(expectedValue.trim().length()>0){
RO7090DOBFromTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO7090DOBFromTextBox(Properties properties){
RO7090DOBFromTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7090DOBFromTextBox(Properties properties){
RO7090DOBFromTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7090DOBFromTextBox(){
return RO7090DOBFromTextBox.getAttribute("value");
}

public void assertText_RO7090DOBFromTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO7090DOBFromTextBox.getText());
}

public boolean verifyText_RO7090DOBFromTextBox(String expectedValue){
if(RO7090DOBFromTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7090DOBFromTextBox(String attributeName, String expectedValue){
if(RO7090DOBFromTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7090DOBFromTextBox(WebDriver driver, Properties properties){
if (getElement_RO7090DOBFromTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7090DOBFromTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7090DOBFromTextBox(driver, properties)==null) return null;
}
RO7090DOBFromTextBox.isDisplayed();
return RO7090DOBFromTextBox;
}

public WebElement verifyEnabled_RO7090DOBFromTextBox(Properties properties) throws Exception {
try{
RO7090DOBFromTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7090DOBFromTextBox.isEnabled()) {
throw new Exception("RO7090DOBFromTextBox is not Enabled");
}
return RO7090DOBFromTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7090DOBFromTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7090DOBFromTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7090DOBFromTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7090DOBFromTextBox).perform();
RO7090DOBFromTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RO7090DOBToTextBox(String expectedValue, long millis) throws Exception {
RO7090DOBToTextBox.clear();
if(expectedValue.trim().length()>0){
RO7090DOBToTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO7090DOBToTextBox(Properties properties){
RO7090DOBToTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7090DOBToTextBox(Properties properties){
RO7090DOBToTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7090DOBToTextBox(){
return RO7090DOBToTextBox.getAttribute("value");
}

public void assertText_RO7090DOBToTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO7090DOBToTextBox.getText());
}

public boolean verifyText_RO7090DOBToTextBox(String expectedValue){
if(RO7090DOBToTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7090DOBToTextBox(String attributeName, String expectedValue){
if(RO7090DOBToTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7090DOBToTextBox(WebDriver driver, Properties properties){
if (getElement_RO7090DOBToTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7090DOBToTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7090DOBToTextBox(driver, properties)==null) return null;
}
RO7090DOBToTextBox.isDisplayed();
return RO7090DOBToTextBox;
}

public WebElement verifyEnabled_RO7090DOBToTextBox(Properties properties) throws Exception {
try{
RO7090DOBToTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7090DOBToTextBox.isEnabled()) {
throw new Exception("RO7090DOBToTextBox is not Enabled");
}
return RO7090DOBToTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7090DOBToTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7090DOBToTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7090DOBToTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7090DOBToTextBox).perform();
RO7090DOBToTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7090BLink(Properties properties){
RO7090BLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7090BLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7090BLink).click(RO7090BLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7090BLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7090BLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7090BLink(){
return RO7090BLink.getText();
}

public void assertText_RO7090BLink(String expectedValue){
Assert.assertEquals(expectedValue, RO7090BLink.getText());
}

public boolean verifyText_RO7090BLink(String expectedValue){
if(RO7090BLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7090BLink(String attributeName, String expectedValue){
if(RO7090BLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7090BLink(WebDriver driver, Properties properties){
if (getElement_RO7090BLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7090BLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7090BLink(driver, properties)==null) return null;
}
RO7090BLink.isDisplayed();
return RO7090BLink;
}

public WebElement verifyEnabled_RO7090BLink(Properties properties) throws Exception {
try{
RO7090BLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7090BLink.isEnabled()) {
throw new Exception("RO7090BLink is not Enabled");
}
return RO7090BLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7090BLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7090BLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7090BLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7090BLink).perform();
RO7090BLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RO7090BDateAdminFromTextBox(String expectedValue, long millis) throws Exception {
RO7090BDateAdminFromTextBox.clear();
if(expectedValue.trim().length()>0){
RO7090BDateAdminFromTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO7090BDateAdminFromTextBox(Properties properties){
RO7090BDateAdminFromTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7090BDateAdminFromTextBox(Properties properties){
RO7090BDateAdminFromTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7090BDateAdminFromTextBox(){
return RO7090BDateAdminFromTextBox.getAttribute("value");
}

public void assertText_RO7090BDateAdminFromTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO7090BDateAdminFromTextBox.getText());
}

public boolean verifyText_RO7090BDateAdminFromTextBox(String expectedValue){
if(RO7090BDateAdminFromTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7090BDateAdminFromTextBox(String attributeName, String expectedValue){
if(RO7090BDateAdminFromTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7090BDateAdminFromTextBox(WebDriver driver, Properties properties){
if (getElement_RO7090BDateAdminFromTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7090BDateAdminFromTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7090BDateAdminFromTextBox(driver, properties)==null) return null;
}
RO7090BDateAdminFromTextBox.isDisplayed();
return RO7090BDateAdminFromTextBox;
}

public WebElement verifyEnabled_RO7090BDateAdminFromTextBox(Properties properties) throws Exception {
try{
RO7090BDateAdminFromTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7090BDateAdminFromTextBox.isEnabled()) {
throw new Exception("RO7090BDateAdminFromTextBox is not Enabled");
}
return RO7090BDateAdminFromTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7090BDateAdminFromTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7090BDateAdminFromTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7090BDateAdminFromTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7090BDateAdminFromTextBox).perform();
RO7090BDateAdminFromTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RO7090BDateAdminToTextBox(String expectedValue, long millis) throws Exception {
RO7090BDateAdminToTextBox.clear();
if(expectedValue.trim().length()>0){
RO7090BDateAdminToTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO7090BDateAdminToTextBox(Properties properties){
RO7090BDateAdminToTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7090BDateAdminToTextBox(Properties properties){
RO7090BDateAdminToTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7090BDateAdminToTextBox(){
return RO7090BDateAdminToTextBox.getAttribute("value");
}

public void assertText_RO7090BDateAdminToTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO7090BDateAdminToTextBox.getText());
}

public boolean verifyText_RO7090BDateAdminToTextBox(String expectedValue){
if(RO7090BDateAdminToTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7090BDateAdminToTextBox(String attributeName, String expectedValue){
if(RO7090BDateAdminToTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7090BDateAdminToTextBox(WebDriver driver, Properties properties){
if (getElement_RO7090BDateAdminToTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7090BDateAdminToTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7090BDateAdminToTextBox(driver, properties)==null) return null;
}
RO7090BDateAdminToTextBox.isDisplayed();
return RO7090BDateAdminToTextBox;
}

public WebElement verifyEnabled_RO7090BDateAdminToTextBox(Properties properties) throws Exception {
try{
RO7090BDateAdminToTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7090BDateAdminToTextBox.isEnabled()) {
throw new Exception("RO7090BDateAdminToTextBox is not Enabled");
}
return RO7090BDateAdminToTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7090BDateAdminToTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7090BDateAdminToTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7090BDateAdminToTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7090BDateAdminToTextBox).perform();
RO7090BDateAdminToTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RO7090BSDLTextBox(String expectedValue, long millis) throws Exception {
RO7090BSDLTextBox.clear();
if(expectedValue.trim().length()>0){
RO7090BSDLTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO7090BSDLTextBox(Properties properties){
RO7090BSDLTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7090BSDLTextBox(Properties properties){
RO7090BSDLTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7090BSDLTextBox(){
return RO7090BSDLTextBox.getAttribute("value");
}

public void assertText_RO7090BSDLTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO7090BSDLTextBox.getText());
}

public boolean verifyText_RO7090BSDLTextBox(String expectedValue){
if(RO7090BSDLTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7090BSDLTextBox(String attributeName, String expectedValue){
if(RO7090BSDLTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7090BSDLTextBox(WebDriver driver, Properties properties){
if (getElement_RO7090BSDLTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7090BSDLTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7090BSDLTextBox(driver, properties)==null) return null;
}
RO7090BSDLTextBox.isDisplayed();
return RO7090BSDLTextBox;
}

public WebElement verifyEnabled_RO7090BSDLTextBox(Properties properties) throws Exception {
try{
RO7090BSDLTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7090BSDLTextBox.isEnabled()) {
throw new Exception("RO7090BSDLTextBox is not Enabled");
}
return RO7090BSDLTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7090BSDLTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7090BSDLTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7090BSDLTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7090BSDLTextBox).perform();
RO7090BSDLTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7090BSDLLabel(Properties properties){
RO7090BSDLLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7090BSDLLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7090BSDLLabel).click(RO7090BSDLLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7090BSDLLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7090BSDLLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7090BSDLLabel(){
return RO7090BSDLLabel.getText();
}

public void assertText_RO7090BSDLLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO7090BSDLLabel.getText());
}

public boolean verifyText_RO7090BSDLLabel(String expectedValue){
if(RO7090BSDLLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7090BSDLLabel(String attributeName, String expectedValue){
if(RO7090BSDLLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7090BSDLLabel(WebDriver driver, Properties properties){
if (getElement_RO7090BSDLLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7090BSDLLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7090BSDLLabel(driver, properties)==null) return null;
}
RO7090BSDLLabel.isDisplayed();
return RO7090BSDLLabel;
}

public WebElement verifyEnabled_RO7090BSDLLabel(Properties properties) throws Exception {
try{
RO7090BSDLLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7090BSDLLabel.isEnabled()) {
throw new Exception("RO7090BSDLLabel is not Enabled");
}
return RO7090BSDLLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7090BSDLLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7090BSDLLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7090BSDLLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7090BSDLLabel).perform();
RO7090BSDLLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RO7090BAvailableAgentTextBox(String expectedValue, long millis) throws Exception {
RO7090BAvailableAgentTextBox.clear();
if(expectedValue.trim().length()>0){
RO7090BAvailableAgentTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO7090BAvailableAgentTextBox(Properties properties){
RO7090BAvailableAgentTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7090BAvailableAgentTextBox(Properties properties){
RO7090BAvailableAgentTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7090BAvailableAgentTextBox(){
return RO7090BAvailableAgentTextBox.getAttribute("value");
}

public void assertText_RO7090BAvailableAgentTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO7090BAvailableAgentTextBox.getText());
}

public boolean verifyText_RO7090BAvailableAgentTextBox(String expectedValue){
if(RO7090BAvailableAgentTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7090BAvailableAgentTextBox(String attributeName, String expectedValue){
if(RO7090BAvailableAgentTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7090BAvailableAgentTextBox(WebDriver driver, Properties properties){
if (getElement_RO7090BAvailableAgentTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7090BAvailableAgentTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7090BAvailableAgentTextBox(driver, properties)==null) return null;
}
RO7090BAvailableAgentTextBox.isDisplayed();
return RO7090BAvailableAgentTextBox;
}

public WebElement verifyEnabled_RO7090BAvailableAgentTextBox(Properties properties) throws Exception {
try{
RO7090BAvailableAgentTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7090BAvailableAgentTextBox.isEnabled()) {
throw new Exception("RO7090BAvailableAgentTextBox is not Enabled");
}
return RO7090BAvailableAgentTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7090BAvailableAgentTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7090BAvailableAgentTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7090BAvailableAgentTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7090BAvailableAgentTextBox).perform();
RO7090BAvailableAgentTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RO7090BSelectedAgentTextBox(String expectedValue, long millis) throws Exception {
RO7090BSelectedAgentTextBox.clear();
if(expectedValue.trim().length()>0){
RO7090BSelectedAgentTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO7090BSelectedAgentTextBox(Properties properties){
RO7090BSelectedAgentTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7090BSelectedAgentTextBox(Properties properties){
RO7090BSelectedAgentTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7090BSelectedAgentTextBox(){
return RO7090BSelectedAgentTextBox.getAttribute("value");
}

public void assertText_RO7090BSelectedAgentTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO7090BSelectedAgentTextBox.getText());
}

public boolean verifyText_RO7090BSelectedAgentTextBox(String expectedValue){
if(RO7090BSelectedAgentTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7090BSelectedAgentTextBox(String attributeName, String expectedValue){
if(RO7090BSelectedAgentTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7090BSelectedAgentTextBox(WebDriver driver, Properties properties){
if (getElement_RO7090BSelectedAgentTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7090BSelectedAgentTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7090BSelectedAgentTextBox(driver, properties)==null) return null;
}
RO7090BSelectedAgentTextBox.isDisplayed();
return RO7090BSelectedAgentTextBox;
}

public WebElement verifyEnabled_RO7090BSelectedAgentTextBox(Properties properties) throws Exception {
try{
RO7090BSelectedAgentTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7090BSelectedAgentTextBox.isEnabled()) {
throw new Exception("RO7090BSelectedAgentTextBox is not Enabled");
}
return RO7090BSelectedAgentTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7090BSelectedAgentTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7090BSelectedAgentTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7090BSelectedAgentTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7090BSelectedAgentTextBox).perform();
RO7090BSelectedAgentTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7090BSelectAllAgentButton(Properties properties){
RO7090BSelectAllAgentButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7090BSelectAllAgentButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7090BSelectAllAgentButton).click(RO7090BSelectAllAgentButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7090BSelectAllAgentButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7090BSelectAllAgentButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO7090BSelectAllAgentButton(String attributeName, String expectedValue){
if(RO7090BSelectAllAgentButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7090BSelectAllAgentButton(WebDriver driver, Properties properties){
if (getElement_RO7090BSelectAllAgentButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7090BSelectAllAgentButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7090BSelectAllAgentButton(driver, properties)==null) return null;
}
RO7090BSelectAllAgentButton.isDisplayed();
return RO7090BSelectAllAgentButton;
}

public WebElement verifyEnabled_RO7090BSelectAllAgentButton(Properties properties) throws Exception {
try{
RO7090BSelectAllAgentButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7090BSelectAllAgentButton.isEnabled()) {
throw new Exception("RO7090BSelectAllAgentButton is not Enabled");
}
return RO7090BSelectAllAgentButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7090BSelectAllAgentButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7090BSelectAllAgentButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RO7110Link(Properties properties){
RO7110Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7110Link_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7110Link).click(RO7110Link).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7110Link_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7110Link);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7110Link(){
return RO7110Link.getText();
}

public void assertText_RO7110Link(String expectedValue){
Assert.assertEquals(expectedValue, RO7110Link.getText());
}

public boolean verifyText_RO7110Link(String expectedValue){
if(RO7110Link.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7110Link(String attributeName, String expectedValue){
if(RO7110Link.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7110Link(WebDriver driver, Properties properties){
if (getElement_RO7110Link(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7110Link");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7110Link(driver, properties)==null) return null;
}
RO7110Link.isDisplayed();
return RO7110Link;
}

public WebElement verifyEnabled_RO7110Link(Properties properties) throws Exception {
try{
RO7110Link.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7110Link.isEnabled()) {
throw new Exception("RO7110Link is not Enabled");
}
return RO7110Link;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7110Link(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7110Link");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7110Link(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7110Link).perform();
RO7110Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7110LocationLabel(Properties properties){
RO7110LocationLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7110LocationLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7110LocationLabel).click(RO7110LocationLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7110LocationLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7110LocationLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7110LocationLabel(){
return RO7110LocationLabel.getText();
}

public void assertText_RO7110LocationLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO7110LocationLabel.getText());
}

public boolean verifyText_RO7110LocationLabel(String expectedValue){
if(RO7110LocationLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7110LocationLabel(String attributeName, String expectedValue){
if(RO7110LocationLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7110LocationLabel(WebDriver driver, Properties properties){
if (getElement_RO7110LocationLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7110LocationLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7110LocationLabel(driver, properties)==null) return null;
}
RO7110LocationLabel.isDisplayed();
return RO7110LocationLabel;
}

public WebElement verifyEnabled_RO7110LocationLabel(Properties properties) throws Exception {
try{
RO7110LocationLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7110LocationLabel.isEnabled()) {
throw new Exception("RO7110LocationLabel is not Enabled");
}
return RO7110LocationLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7110LocationLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7110LocationLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7110LocationLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7110LocationLabel).perform();
RO7110LocationLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO7110LocationList(String attributeName, String expectedValue){
if(RO7110LocationList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7110LocationList(WebDriver driver, Properties properties){
if (getElement_RO7110LocationList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7110LocationList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7110LocationList(driver, properties)==null) return null;
}
RO7110LocationList.isDisplayed();
return RO7110LocationList;
}

public WebElement verifyEnabled_RO7110LocationList(Properties properties) throws Exception {
try{
RO7110LocationList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7110LocationList.isEnabled()) {
throw new Exception("RO7110LocationList is not Enabled");
}
return RO7110LocationList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7110LocationList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7110LocationList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO7110LocationList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO7110LocationList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO7110LocationList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO7110LocationList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7110StatusLabel(Properties properties){
RO7110StatusLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7110StatusLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7110StatusLabel).click(RO7110StatusLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7110StatusLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7110StatusLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7110StatusLabel(){
return RO7110StatusLabel.getText();
}

public void assertText_RO7110StatusLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO7110StatusLabel.getText());
}

public boolean verifyText_RO7110StatusLabel(String expectedValue){
if(RO7110StatusLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7110StatusLabel(String attributeName, String expectedValue){
if(RO7110StatusLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7110StatusLabel(WebDriver driver, Properties properties){
if (getElement_RO7110StatusLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7110StatusLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7110StatusLabel(driver, properties)==null) return null;
}
RO7110StatusLabel.isDisplayed();
return RO7110StatusLabel;
}

public WebElement verifyEnabled_RO7110StatusLabel(Properties properties) throws Exception {
try{
RO7110StatusLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7110StatusLabel.isEnabled()) {
throw new Exception("RO7110StatusLabel is not Enabled");
}
return RO7110StatusLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7110StatusLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7110StatusLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7110StatusLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7110StatusLabel).perform();
RO7110StatusLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO7110StatusList(String attributeName, String expectedValue){
if(RO7110StatusList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7110StatusList(WebDriver driver, Properties properties){
if (getElement_RO7110StatusList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7110StatusList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7110StatusList(driver, properties)==null) return null;
}
RO7110StatusList.isDisplayed();
return RO7110StatusList;
}

public WebElement verifyEnabled_RO7110StatusList(Properties properties) throws Exception {
try{
RO7110StatusList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7110StatusList.isEnabled()) {
throw new Exception("RO7110StatusList is not Enabled");
}
return RO7110StatusList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7110StatusList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7110StatusList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO7110StatusList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO7110StatusList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO7110StatusList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO7110StatusList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7120Link(Properties properties){
RO7120Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7120Link_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7120Link).click(RO7120Link).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7120Link_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7120Link);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7120Link(){
return RO7120Link.getText();
}

public void assertText_RO7120Link(String expectedValue){
Assert.assertEquals(expectedValue, RO7120Link.getText());
}

public boolean verifyText_RO7120Link(String expectedValue){
if(RO7120Link.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7120Link(String attributeName, String expectedValue){
if(RO7120Link.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7120Link(WebDriver driver, Properties properties){
if (getElement_RO7120Link(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7120Link");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7120Link(driver, properties)==null) return null;
}
RO7120Link.isDisplayed();
return RO7120Link;
}

public WebElement verifyEnabled_RO7120Link(Properties properties) throws Exception {
try{
RO7120Link.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7120Link.isEnabled()) {
throw new Exception("RO7120Link is not Enabled");
}
return RO7120Link;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7120Link(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7120Link");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7120Link(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7120Link).perform();
RO7120Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RO7120EventIDTextBox(String expectedValue, long millis) throws Exception {
RO7120EventIDTextBox.clear();
if(expectedValue.trim().length()>0){
RO7120EventIDTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO7120EventIDTextBox(Properties properties){
RO7120EventIDTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7120EventIDTextBox(Properties properties){
RO7120EventIDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7120EventIDTextBox(){
return RO7120EventIDTextBox.getAttribute("value");
}

public void assertText_RO7120EventIDTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO7120EventIDTextBox.getText());
}

public boolean verifyText_RO7120EventIDTextBox(String expectedValue){
if(RO7120EventIDTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7120EventIDTextBox(String attributeName, String expectedValue){
if(RO7120EventIDTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7120EventIDTextBox(WebDriver driver, Properties properties){
if (getElement_RO7120EventIDTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7120EventIDTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7120EventIDTextBox(driver, properties)==null) return null;
}
RO7120EventIDTextBox.isDisplayed();
return RO7120EventIDTextBox;
}

public WebElement verifyEnabled_RO7120EventIDTextBox(Properties properties) throws Exception {
try{
RO7120EventIDTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7120EventIDTextBox.isEnabled()) {
throw new Exception("RO7120EventIDTextBox is not Enabled");
}
return RO7120EventIDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7120EventIDTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7120EventIDTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7120EventIDTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7120EventIDTextBox).perform();
RO7120EventIDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7130Link(Properties properties){
RO7130Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7130Link_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7130Link).click(RO7130Link).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7130Link_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7130Link);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7130Link(){
return RO7130Link.getText();
}

public void assertText_RO7130Link(String expectedValue){
Assert.assertEquals(expectedValue, RO7130Link.getText());
}

public boolean verifyText_RO7130Link(String expectedValue){
if(RO7130Link.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7130Link(String attributeName, String expectedValue){
if(RO7130Link.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7130Link(WebDriver driver, Properties properties){
if (getElement_RO7130Link(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7130Link");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7130Link(driver, properties)==null) return null;
}
RO7130Link.isDisplayed();
return RO7130Link;
}

public WebElement verifyEnabled_RO7130Link(Properties properties) throws Exception {
try{
RO7130Link.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7130Link.isEnabled()) {
throw new Exception("RO7130Link is not Enabled");
}
return RO7130Link;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7130Link(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7130Link");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7130Link(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7130Link).perform();
RO7130Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7130SchoolLabel(Properties properties){
RO7130SchoolLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7130SchoolLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7130SchoolLabel).click(RO7130SchoolLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7130SchoolLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7130SchoolLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7130SchoolLabel(){
return RO7130SchoolLabel.getText();
}

public void assertText_RO7130SchoolLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO7130SchoolLabel.getText());
}

public boolean verifyText_RO7130SchoolLabel(String expectedValue){
if(RO7130SchoolLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7130SchoolLabel(String attributeName, String expectedValue){
if(RO7130SchoolLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7130SchoolLabel(WebDriver driver, Properties properties){
if (getElement_RO7130SchoolLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7130SchoolLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7130SchoolLabel(driver, properties)==null) return null;
}
RO7130SchoolLabel.isDisplayed();
return RO7130SchoolLabel;
}

public WebElement verifyEnabled_RO7130SchoolLabel(Properties properties) throws Exception {
try{
RO7130SchoolLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7130SchoolLabel.isEnabled()) {
throw new Exception("RO7130SchoolLabel is not Enabled");
}
return RO7130SchoolLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7130SchoolLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7130SchoolLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7130SchoolLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7130SchoolLabel).perform();
RO7130SchoolLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO7130SchoolList(String attributeName, String expectedValue){
if(RO7130SchoolList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7130SchoolList(WebDriver driver, Properties properties){
if (getElement_RO7130SchoolList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7130SchoolList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7130SchoolList(driver, properties)==null) return null;
}
RO7130SchoolList.isDisplayed();
return RO7130SchoolList;
}

public WebElement verifyEnabled_RO7130SchoolList(Properties properties) throws Exception {
try{
RO7130SchoolList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7130SchoolList.isEnabled()) {
throw new Exception("RO7130SchoolList is not Enabled");
}
return RO7130SchoolList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7130SchoolList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7130SchoolList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO7130SchoolList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO7130SchoolList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO7130SchoolList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO7130SchoolList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7130GradeLabel(Properties properties){
RO7130GradeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7130GradeLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7130GradeLabel).click(RO7130GradeLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7130GradeLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7130GradeLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7130GradeLabel(){
return RO7130GradeLabel.getText();
}

public void assertText_RO7130GradeLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO7130GradeLabel.getText());
}

public boolean verifyText_RO7130GradeLabel(String expectedValue){
if(RO7130GradeLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7130GradeLabel(String attributeName, String expectedValue){
if(RO7130GradeLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7130GradeLabel(WebDriver driver, Properties properties){
if (getElement_RO7130GradeLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7130GradeLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7130GradeLabel(driver, properties)==null) return null;
}
RO7130GradeLabel.isDisplayed();
return RO7130GradeLabel;
}

public WebElement verifyEnabled_RO7130GradeLabel(Properties properties) throws Exception {
try{
RO7130GradeLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7130GradeLabel.isEnabled()) {
throw new Exception("RO7130GradeLabel is not Enabled");
}
return RO7130GradeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7130GradeLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7130GradeLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7130GradeLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7130GradeLabel).perform();
RO7130GradeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO7130GradeList(String attributeName, String expectedValue){
if(RO7130GradeList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7130GradeList(WebDriver driver, Properties properties){
if (getElement_RO7130GradeList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7130GradeList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7130GradeList(driver, properties)==null) return null;
}
RO7130GradeList.isDisplayed();
return RO7130GradeList;
}

public WebElement verifyEnabled_RO7130GradeList(Properties properties) throws Exception {
try{
RO7130GradeList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7130GradeList.isEnabled()) {
throw new Exception("RO7130GradeList is not Enabled");
}
return RO7130GradeList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7130GradeList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7130GradeList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO7130GradeList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO7130GradeList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO7130GradeList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO7130GradeList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7130HCNLabel(Properties properties){
RO7130HCNLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7130HCNLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7130HCNLabel).click(RO7130HCNLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7130HCNLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7130HCNLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7130HCNLabel(){
return RO7130HCNLabel.getText();
}

public void assertText_RO7130HCNLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO7130HCNLabel.getText());
}

public boolean verifyText_RO7130HCNLabel(String expectedValue){
if(RO7130HCNLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7130HCNLabel(String attributeName, String expectedValue){
if(RO7130HCNLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7130HCNLabel(WebDriver driver, Properties properties){
if (getElement_RO7130HCNLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7130HCNLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7130HCNLabel(driver, properties)==null) return null;
}
RO7130HCNLabel.isDisplayed();
return RO7130HCNLabel;
}

public WebElement verifyEnabled_RO7130HCNLabel(Properties properties) throws Exception {
try{
RO7130HCNLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7130HCNLabel.isEnabled()) {
throw new Exception("RO7130HCNLabel is not Enabled");
}
return RO7130HCNLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7130HCNLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7130HCNLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7130HCNLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7130HCNLabel).perform();
RO7130HCNLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO7130HCNList(String attributeName, String expectedValue){
if(RO7130HCNList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7130HCNList(WebDriver driver, Properties properties){
if (getElement_RO7130HCNList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7130HCNList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7130HCNList(driver, properties)==null) return null;
}
RO7130HCNList.isDisplayed();
return RO7130HCNList;
}

public WebElement verifyEnabled_RO7130HCNList(Properties properties) throws Exception {
try{
RO7130HCNList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7130HCNList.isEnabled()) {
throw new Exception("RO7130HCNList is not Enabled");
}
return RO7130HCNList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7130HCNList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7130HCNList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO7130HCNList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO7130HCNList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO7130HCNList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO7130HCNList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7200Link(Properties properties){
RO7200Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7200Link_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7200Link).click(RO7200Link).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7200Link_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7200Link);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7200Link(){
return RO7200Link.getText();
}

public void assertText_RO7200Link(String expectedValue){
Assert.assertEquals(expectedValue, RO7200Link.getText());
}

public boolean verifyText_RO7200Link(String expectedValue){
if(RO7200Link.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7200Link(String attributeName, String expectedValue){
if(RO7200Link.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7200Link(WebDriver driver, Properties properties){
if (getElement_RO7200Link(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7200Link");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7200Link(driver, properties)==null) return null;
}
RO7200Link.isDisplayed();
return RO7200Link;
}

public WebElement verifyEnabled_RO7200Link(Properties properties) throws Exception {
try{
RO7200Link.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7200Link.isEnabled()) {
throw new Exception("RO7200Link is not Enabled");
}
return RO7200Link;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7200Link(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7200Link");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7200Link(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7200Link).perform();
RO7200Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RO7200ClientIDTextBox(String expectedValue, long millis) throws Exception {
RO7200ClientIDTextBox.clear();
if(expectedValue.trim().length()>0){
RO7200ClientIDTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO7200ClientIDTextBox(Properties properties){
RO7200ClientIDTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7200ClientIDTextBox(Properties properties){
RO7200ClientIDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7200ClientIDTextBox(){
return RO7200ClientIDTextBox.getAttribute("value");
}

public void assertText_RO7200ClientIDTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO7200ClientIDTextBox.getText());
}

public boolean verifyText_RO7200ClientIDTextBox(String expectedValue){
if(RO7200ClientIDTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7200ClientIDTextBox(String attributeName, String expectedValue){
if(RO7200ClientIDTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7200ClientIDTextBox(WebDriver driver, Properties properties){
if (getElement_RO7200ClientIDTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7200ClientIDTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7200ClientIDTextBox(driver, properties)==null) return null;
}
RO7200ClientIDTextBox.isDisplayed();
return RO7200ClientIDTextBox;
}

public WebElement verifyEnabled_RO7200ClientIDTextBox(Properties properties) throws Exception {
try{
RO7200ClientIDTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7200ClientIDTextBox.isEnabled()) {
throw new Exception("RO7200ClientIDTextBox is not Enabled");
}
return RO7200ClientIDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7200ClientIDTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7200ClientIDTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7200ClientIDTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7200ClientIDTextBox).perform();
RO7200ClientIDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7300BLink(Properties properties){
RO7300BLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7300BLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7300BLink).click(RO7300BLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7300BLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7300BLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7300BLink(){
return RO7300BLink.getText();
}

public void assertText_RO7300BLink(String expectedValue){
Assert.assertEquals(expectedValue, RO7300BLink.getText());
}

public boolean verifyText_RO7300BLink(String expectedValue){
if(RO7300BLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7300BLink(String attributeName, String expectedValue){
if(RO7300BLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7300BLink(WebDriver driver, Properties properties){
if (getElement_RO7300BLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7300BLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7300BLink(driver, properties)==null) return null;
}
RO7300BLink.isDisplayed();
return RO7300BLink;
}

public WebElement verifyEnabled_RO7300BLink(Properties properties) throws Exception {
try{
RO7300BLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7300BLink.isEnabled()) {
throw new Exception("RO7300BLink is not Enabled");
}
return RO7300BLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7300BLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7300BLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7300BLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7300BLink).perform();
RO7300BLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RO7300BQueryIDTextBox(String expectedValue, long millis) throws Exception {
RO7300BQueryIDTextBox.clear();
if(expectedValue.trim().length()>0){
RO7300BQueryIDTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO7300BQueryIDTextBox(Properties properties){
RO7300BQueryIDTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7300BQueryIDTextBox(Properties properties){
RO7300BQueryIDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7300BQueryIDTextBox(){
return RO7300BQueryIDTextBox.getAttribute("value");
}

public void assertText_RO7300BQueryIDTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO7300BQueryIDTextBox.getText());
}

public boolean verifyText_RO7300BQueryIDTextBox(String expectedValue){
if(RO7300BQueryIDTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7300BQueryIDTextBox(String attributeName, String expectedValue){
if(RO7300BQueryIDTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7300BQueryIDTextBox(WebDriver driver, Properties properties){
if (getElement_RO7300BQueryIDTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7300BQueryIDTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7300BQueryIDTextBox(driver, properties)==null) return null;
}
RO7300BQueryIDTextBox.isDisplayed();
return RO7300BQueryIDTextBox;
}

public WebElement verifyEnabled_RO7300BQueryIDTextBox(Properties properties) throws Exception {
try{
RO7300BQueryIDTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7300BQueryIDTextBox.isEnabled()) {
throw new Exception("RO7300BQueryIDTextBox is not Enabled");
}
return RO7300BQueryIDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7300BQueryIDTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7300BQueryIDTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7300BQueryIDTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7300BQueryIDTextBox).perform();
RO7300BQueryIDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7300BForecastQueryClientLabel(Properties properties){
RO7300BForecastQueryClientLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7300BForecastQueryClientLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7300BForecastQueryClientLabel).click(RO7300BForecastQueryClientLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7300BForecastQueryClientLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7300BForecastQueryClientLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7300BForecastQueryClientLabel(){
return RO7300BForecastQueryClientLabel.getText();
}

public void assertText_RO7300BForecastQueryClientLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO7300BForecastQueryClientLabel.getText());
}

public boolean verifyText_RO7300BForecastQueryClientLabel(String expectedValue){
if(RO7300BForecastQueryClientLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7300BForecastQueryClientLabel(String attributeName, String expectedValue){
if(RO7300BForecastQueryClientLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7300BForecastQueryClientLabel(WebDriver driver, Properties properties){
if (getElement_RO7300BForecastQueryClientLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7300BForecastQueryClientLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7300BForecastQueryClientLabel(driver, properties)==null) return null;
}
RO7300BForecastQueryClientLabel.isDisplayed();
return RO7300BForecastQueryClientLabel;
}

public WebElement verifyEnabled_RO7300BForecastQueryClientLabel(Properties properties) throws Exception {
try{
RO7300BForecastQueryClientLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7300BForecastQueryClientLabel.isEnabled()) {
throw new Exception("RO7300BForecastQueryClientLabel is not Enabled");
}
return RO7300BForecastQueryClientLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7300BForecastQueryClientLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7300BForecastQueryClientLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7300BForecastQueryClientLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7300BForecastQueryClientLabel).perform();
RO7300BForecastQueryClientLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO7300BForecastQueryClientList(String attributeName, String expectedValue){
if(RO7300BForecastQueryClientList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7300BForecastQueryClientList(WebDriver driver, Properties properties){
if (getElement_RO7300BForecastQueryClientList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7300BForecastQueryClientList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7300BForecastQueryClientList(driver, properties)==null) return null;
}
RO7300BForecastQueryClientList.isDisplayed();
return RO7300BForecastQueryClientList;
}

public WebElement verifyEnabled_RO7300BForecastQueryClientList(Properties properties) throws Exception {
try{
RO7300BForecastQueryClientList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7300BForecastQueryClientList.isEnabled()) {
throw new Exception("RO7300BForecastQueryClientList is not Enabled");
}
return RO7300BForecastQueryClientList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7300BForecastQueryClientList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7300BForecastQueryClientList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO7300BForecastQueryClientList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO7300BForecastQueryClientList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO7300BForecastQueryClientList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO7300BForecastQueryClientList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7300BHCNLabel(Properties properties){
RO7300BHCNLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7300BHCNLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7300BHCNLabel).click(RO7300BHCNLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7300BHCNLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7300BHCNLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7300BHCNLabel(){
return RO7300BHCNLabel.getText();
}

public void assertText_RO7300BHCNLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO7300BHCNLabel.getText());
}

public boolean verifyText_RO7300BHCNLabel(String expectedValue){
if(RO7300BHCNLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7300BHCNLabel(String attributeName, String expectedValue){
if(RO7300BHCNLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7300BHCNLabel(WebDriver driver, Properties properties){
if (getElement_RO7300BHCNLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7300BHCNLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7300BHCNLabel(driver, properties)==null) return null;
}
RO7300BHCNLabel.isDisplayed();
return RO7300BHCNLabel;
}

public WebElement verifyEnabled_RO7300BHCNLabel(Properties properties) throws Exception {
try{
RO7300BHCNLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7300BHCNLabel.isEnabled()) {
throw new Exception("RO7300BHCNLabel is not Enabled");
}
return RO7300BHCNLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7300BHCNLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7300BHCNLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7300BHCNLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7300BHCNLabel).perform();
RO7300BHCNLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO7300BHCNList(String attributeName, String expectedValue){
if(RO7300BHCNList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7300BHCNList(WebDriver driver, Properties properties){
if (getElement_RO7300BHCNList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7300BHCNList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7300BHCNList(driver, properties)==null) return null;
}
RO7300BHCNList.isDisplayed();
return RO7300BHCNList;
}

public WebElement verifyEnabled_RO7300BHCNList(Properties properties) throws Exception {
try{
RO7300BHCNList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7300BHCNList.isEnabled()) {
throw new Exception("RO7300BHCNList is not Enabled");
}
return RO7300BHCNList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7300BHCNList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7300BHCNList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO7300BHCNList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO7300BHCNList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO7300BHCNList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO7300BHCNList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7300BClientIDOIIDLabel(Properties properties){
RO7300BClientIDOIIDLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7300BClientIDOIIDLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7300BClientIDOIIDLabel).click(RO7300BClientIDOIIDLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7300BClientIDOIIDLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7300BClientIDOIIDLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7300BClientIDOIIDLabel(){
return RO7300BClientIDOIIDLabel.getText();
}

public void assertText_RO7300BClientIDOIIDLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO7300BClientIDOIIDLabel.getText());
}

public boolean verifyText_RO7300BClientIDOIIDLabel(String expectedValue){
if(RO7300BClientIDOIIDLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7300BClientIDOIIDLabel(String attributeName, String expectedValue){
if(RO7300BClientIDOIIDLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7300BClientIDOIIDLabel(WebDriver driver, Properties properties){
if (getElement_RO7300BClientIDOIIDLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7300BClientIDOIIDLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7300BClientIDOIIDLabel(driver, properties)==null) return null;
}
RO7300BClientIDOIIDLabel.isDisplayed();
return RO7300BClientIDOIIDLabel;
}

public WebElement verifyEnabled_RO7300BClientIDOIIDLabel(Properties properties) throws Exception {
try{
RO7300BClientIDOIIDLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7300BClientIDOIIDLabel.isEnabled()) {
throw new Exception("RO7300BClientIDOIIDLabel is not Enabled");
}
return RO7300BClientIDOIIDLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7300BClientIDOIIDLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7300BClientIDOIIDLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7300BClientIDOIIDLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7300BClientIDOIIDLabel).perform();
RO7300BClientIDOIIDLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO7300BClientIDOIIDList(String attributeName, String expectedValue){
if(RO7300BClientIDOIIDList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7300BClientIDOIIDList(WebDriver driver, Properties properties){
if (getElement_RO7300BClientIDOIIDList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7300BClientIDOIIDList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7300BClientIDOIIDList(driver, properties)==null) return null;
}
RO7300BClientIDOIIDList.isDisplayed();
return RO7300BClientIDOIIDList;
}

public WebElement verifyEnabled_RO7300BClientIDOIIDList(Properties properties) throws Exception {
try{
RO7300BClientIDOIIDList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7300BClientIDOIIDList.isEnabled()) {
throw new Exception("RO7300BClientIDOIIDList is not Enabled");
}
return RO7300BClientIDOIIDList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7300BClientIDOIIDList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7300BClientIDOIIDList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO7300BClientIDOIIDList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO7300BClientIDOIIDList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO7300BClientIDOIIDList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO7300BClientIDOIIDList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7300BGradeClassLabel(Properties properties){
RO7300BGradeClassLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7300BGradeClassLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7300BGradeClassLabel).click(RO7300BGradeClassLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7300BGradeClassLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7300BGradeClassLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7300BGradeClassLabel(){
return RO7300BGradeClassLabel.getText();
}

public void assertText_RO7300BGradeClassLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO7300BGradeClassLabel.getText());
}

public boolean verifyText_RO7300BGradeClassLabel(String expectedValue){
if(RO7300BGradeClassLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7300BGradeClassLabel(String attributeName, String expectedValue){
if(RO7300BGradeClassLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7300BGradeClassLabel(WebDriver driver, Properties properties){
if (getElement_RO7300BGradeClassLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7300BGradeClassLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7300BGradeClassLabel(driver, properties)==null) return null;
}
RO7300BGradeClassLabel.isDisplayed();
return RO7300BGradeClassLabel;
}

public WebElement verifyEnabled_RO7300BGradeClassLabel(Properties properties) throws Exception {
try{
RO7300BGradeClassLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7300BGradeClassLabel.isEnabled()) {
throw new Exception("RO7300BGradeClassLabel is not Enabled");
}
return RO7300BGradeClassLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7300BGradeClassLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7300BGradeClassLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7300BGradeClassLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7300BGradeClassLabel).perform();
RO7300BGradeClassLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO7300BGradeClassList(String attributeName, String expectedValue){
if(RO7300BGradeClassList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7300BGradeClassList(WebDriver driver, Properties properties){
if (getElement_RO7300BGradeClassList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7300BGradeClassList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7300BGradeClassList(driver, properties)==null) return null;
}
RO7300BGradeClassList.isDisplayed();
return RO7300BGradeClassList;
}

public WebElement verifyEnabled_RO7300BGradeClassList(Properties properties) throws Exception {
try{
RO7300BGradeClassList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7300BGradeClassList.isEnabled()) {
throw new Exception("RO7300BGradeClassList is not Enabled");
}
return RO7300BGradeClassList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7300BGradeClassList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7300BGradeClassList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO7300BGradeClassList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO7300BGradeClassList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO7300BGradeClassList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO7300BGradeClassList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7300BPhoneLabel(Properties properties){
RO7300BPhoneLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7300BPhoneLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7300BPhoneLabel).click(RO7300BPhoneLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7300BPhoneLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7300BPhoneLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7300BPhoneLabel(){
return RO7300BPhoneLabel.getText();
}

public void assertText_RO7300BPhoneLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO7300BPhoneLabel.getText());
}

public boolean verifyText_RO7300BPhoneLabel(String expectedValue){
if(RO7300BPhoneLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7300BPhoneLabel(String attributeName, String expectedValue){
if(RO7300BPhoneLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7300BPhoneLabel(WebDriver driver, Properties properties){
if (getElement_RO7300BPhoneLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7300BPhoneLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7300BPhoneLabel(driver, properties)==null) return null;
}
RO7300BPhoneLabel.isDisplayed();
return RO7300BPhoneLabel;
}

public WebElement verifyEnabled_RO7300BPhoneLabel(Properties properties) throws Exception {
try{
RO7300BPhoneLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7300BPhoneLabel.isEnabled()) {
throw new Exception("RO7300BPhoneLabel is not Enabled");
}
return RO7300BPhoneLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7300BPhoneLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7300BPhoneLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7300BPhoneLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7300BPhoneLabel).perform();
RO7300BPhoneLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO7300BPhoneList(String attributeName, String expectedValue){
if(RO7300BPhoneList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7300BPhoneList(WebDriver driver, Properties properties){
if (getElement_RO7300BPhoneList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7300BPhoneList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7300BPhoneList(driver, properties)==null) return null;
}
RO7300BPhoneList.isDisplayed();
return RO7300BPhoneList;
}

public WebElement verifyEnabled_RO7300BPhoneList(Properties properties) throws Exception {
try{
RO7300BPhoneList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7300BPhoneList.isEnabled()) {
throw new Exception("RO7300BPhoneList is not Enabled");
}
return RO7300BPhoneList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7300BPhoneList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7300BPhoneList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO7300BPhoneList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO7300BPhoneList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO7300BPhoneList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO7300BPhoneList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7300BAddressLabel(Properties properties){
RO7300BAddressLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7300BAddressLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7300BAddressLabel).click(RO7300BAddressLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7300BAddressLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7300BAddressLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7300BAddressLabel(){
return RO7300BAddressLabel.getText();
}

public void assertText_RO7300BAddressLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO7300BAddressLabel.getText());
}

public boolean verifyText_RO7300BAddressLabel(String expectedValue){
if(RO7300BAddressLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7300BAddressLabel(String attributeName, String expectedValue){
if(RO7300BAddressLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7300BAddressLabel(WebDriver driver, Properties properties){
if (getElement_RO7300BAddressLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7300BAddressLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7300BAddressLabel(driver, properties)==null) return null;
}
RO7300BAddressLabel.isDisplayed();
return RO7300BAddressLabel;
}

public WebElement verifyEnabled_RO7300BAddressLabel(Properties properties) throws Exception {
try{
RO7300BAddressLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7300BAddressLabel.isEnabled()) {
throw new Exception("RO7300BAddressLabel is not Enabled");
}
return RO7300BAddressLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7300BAddressLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7300BAddressLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7300BAddressLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7300BAddressLabel).perform();
RO7300BAddressLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO7300BAddressList(String attributeName, String expectedValue){
if(RO7300BAddressList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7300BAddressList(WebDriver driver, Properties properties){
if (getElement_RO7300BAddressList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7300BAddressList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7300BAddressList(driver, properties)==null) return null;
}
RO7300BAddressList.isDisplayed();
return RO7300BAddressList;
}

public WebElement verifyEnabled_RO7300BAddressList(Properties properties) throws Exception {
try{
RO7300BAddressList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7300BAddressList.isEnabled()) {
throw new Exception("RO7300BAddressList is not Enabled");
}
return RO7300BAddressList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7300BAddressList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7300BAddressList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO7300BAddressList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO7300BAddressList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO7300BAddressList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO7300BAddressList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7300BParentInfoLabel(Properties properties){
RO7300BParentInfoLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7300BParentInfoLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7300BParentInfoLabel).click(RO7300BParentInfoLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7300BParentInfoLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7300BParentInfoLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7300BParentInfoLabel(){
return RO7300BParentInfoLabel.getText();
}

public void assertText_RO7300BParentInfoLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO7300BParentInfoLabel.getText());
}

public boolean verifyText_RO7300BParentInfoLabel(String expectedValue){
if(RO7300BParentInfoLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7300BParentInfoLabel(String attributeName, String expectedValue){
if(RO7300BParentInfoLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7300BParentInfoLabel(WebDriver driver, Properties properties){
if (getElement_RO7300BParentInfoLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7300BParentInfoLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7300BParentInfoLabel(driver, properties)==null) return null;
}
RO7300BParentInfoLabel.isDisplayed();
return RO7300BParentInfoLabel;
}

public WebElement verifyEnabled_RO7300BParentInfoLabel(Properties properties) throws Exception {
try{
RO7300BParentInfoLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7300BParentInfoLabel.isEnabled()) {
throw new Exception("RO7300BParentInfoLabel is not Enabled");
}
return RO7300BParentInfoLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7300BParentInfoLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7300BParentInfoLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7300BParentInfoLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7300BParentInfoLabel).perform();
RO7300BParentInfoLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO7300BParentInfoList(String attributeName, String expectedValue){
if(RO7300BParentInfoList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7300BParentInfoList(WebDriver driver, Properties properties){
if (getElement_RO7300BParentInfoList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7300BParentInfoList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7300BParentInfoList(driver, properties)==null) return null;
}
RO7300BParentInfoList.isDisplayed();
return RO7300BParentInfoList;
}

public WebElement verifyEnabled_RO7300BParentInfoList(Properties properties) throws Exception {
try{
RO7300BParentInfoList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7300BParentInfoList.isEnabled()) {
throw new Exception("RO7300BParentInfoList is not Enabled");
}
return RO7300BParentInfoList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7300BParentInfoList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7300BParentInfoList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO7300BParentInfoList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO7300BParentInfoList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO7300BParentInfoList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO7300BParentInfoList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7300BDiseaseLabel(Properties properties){
RO7300BDiseaseLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7300BDiseaseLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7300BDiseaseLabel).click(RO7300BDiseaseLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7300BDiseaseLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7300BDiseaseLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7300BDiseaseLabel(){
return RO7300BDiseaseLabel.getText();
}

public void assertText_RO7300BDiseaseLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO7300BDiseaseLabel.getText());
}

public boolean verifyText_RO7300BDiseaseLabel(String expectedValue){
if(RO7300BDiseaseLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7300BDiseaseLabel(String attributeName, String expectedValue){
if(RO7300BDiseaseLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7300BDiseaseLabel(WebDriver driver, Properties properties){
if (getElement_RO7300BDiseaseLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7300BDiseaseLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7300BDiseaseLabel(driver, properties)==null) return null;
}
RO7300BDiseaseLabel.isDisplayed();
return RO7300BDiseaseLabel;
}

public WebElement verifyEnabled_RO7300BDiseaseLabel(Properties properties) throws Exception {
try{
RO7300BDiseaseLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7300BDiseaseLabel.isEnabled()) {
throw new Exception("RO7300BDiseaseLabel is not Enabled");
}
return RO7300BDiseaseLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7300BDiseaseLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7300BDiseaseLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7300BDiseaseLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7300BDiseaseLabel).perform();
RO7300BDiseaseLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO7300BDiseaseList(String attributeName, String expectedValue){
if(RO7300BDiseaseList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7300BDiseaseList(WebDriver driver, Properties properties){
if (getElement_RO7300BDiseaseList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7300BDiseaseList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7300BDiseaseList(driver, properties)==null) return null;
}
RO7300BDiseaseList.isDisplayed();
return RO7300BDiseaseList;
}

public WebElement verifyEnabled_RO7300BDiseaseList(Properties properties) throws Exception {
try{
RO7300BDiseaseList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7300BDiseaseList.isEnabled()) {
throw new Exception("RO7300BDiseaseList is not Enabled");
}
return RO7300BDiseaseList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7300BDiseaseList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7300BDiseaseList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO7300BDiseaseList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO7300BDiseaseList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO7300BDiseaseList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO7300BDiseaseList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7300BHistoryLabel(Properties properties){
RO7300BHistoryLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7300BHistoryLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7300BHistoryLabel).click(RO7300BHistoryLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7300BHistoryLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7300BHistoryLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7300BHistoryLabel(){
return RO7300BHistoryLabel.getText();
}

public void assertText_RO7300BHistoryLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO7300BHistoryLabel.getText());
}

public boolean verifyText_RO7300BHistoryLabel(String expectedValue){
if(RO7300BHistoryLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7300BHistoryLabel(String attributeName, String expectedValue){
if(RO7300BHistoryLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7300BHistoryLabel(WebDriver driver, Properties properties){
if (getElement_RO7300BHistoryLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7300BHistoryLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7300BHistoryLabel(driver, properties)==null) return null;
}
RO7300BHistoryLabel.isDisplayed();
return RO7300BHistoryLabel;
}

public WebElement verifyEnabled_RO7300BHistoryLabel(Properties properties) throws Exception {
try{
RO7300BHistoryLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7300BHistoryLabel.isEnabled()) {
throw new Exception("RO7300BHistoryLabel is not Enabled");
}
return RO7300BHistoryLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7300BHistoryLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7300BHistoryLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7300BHistoryLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7300BHistoryLabel).perform();
RO7300BHistoryLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO7300BHistoryList(String attributeName, String expectedValue){
if(RO7300BHistoryList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7300BHistoryList(WebDriver driver, Properties properties){
if (getElement_RO7300BHistoryList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7300BHistoryList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7300BHistoryList(driver, properties)==null) return null;
}
RO7300BHistoryList.isDisplayed();
return RO7300BHistoryList;
}

public WebElement verifyEnabled_RO7300BHistoryList(Properties properties) throws Exception {
try{
RO7300BHistoryList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7300BHistoryList.isEnabled()) {
throw new Exception("RO7300BHistoryList is not Enabled");
}
return RO7300BHistoryList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7300BHistoryList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7300BHistoryList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO7300BHistoryList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO7300BHistoryList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO7300BHistoryList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO7300BHistoryList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7301Link(Properties properties){
RO7301Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7301Link_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7301Link).click(RO7301Link).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7301Link_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7301Link);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7301Link(){
return RO7301Link.getText();
}

public void assertText_RO7301Link(String expectedValue){
Assert.assertEquals(expectedValue, RO7301Link.getText());
}

public boolean verifyText_RO7301Link(String expectedValue){
if(RO7301Link.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7301Link(String attributeName, String expectedValue){
if(RO7301Link.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7301Link(WebDriver driver, Properties properties){
if (getElement_RO7301Link(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7301Link");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7301Link(driver, properties)==null) return null;
}
RO7301Link.isDisplayed();
return RO7301Link;
}

public WebElement verifyEnabled_RO7301Link(Properties properties) throws Exception {
try{
RO7301Link.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7301Link.isEnabled()) {
throw new Exception("RO7301Link is not Enabled");
}
return RO7301Link;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7301Link(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7301Link");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7301Link(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7301Link).perform();
RO7301Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RO7301QueryIDTextBox(String expectedValue, long millis) throws Exception {
RO7301QueryIDTextBox.clear();
if(expectedValue.trim().length()>0){
RO7301QueryIDTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO7301QueryIDTextBox(Properties properties){
RO7301QueryIDTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7301QueryIDTextBox(Properties properties){
RO7301QueryIDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7301QueryIDTextBox(){
return RO7301QueryIDTextBox.getAttribute("value");
}

public void assertText_RO7301QueryIDTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO7301QueryIDTextBox.getText());
}

public boolean verifyText_RO7301QueryIDTextBox(String expectedValue){
if(RO7301QueryIDTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7301QueryIDTextBox(String attributeName, String expectedValue){
if(RO7301QueryIDTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7301QueryIDTextBox(WebDriver driver, Properties properties){
if (getElement_RO7301QueryIDTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7301QueryIDTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7301QueryIDTextBox(driver, properties)==null) return null;
}
RO7301QueryIDTextBox.isDisplayed();
return RO7301QueryIDTextBox;
}

public WebElement verifyEnabled_RO7301QueryIDTextBox(Properties properties) throws Exception {
try{
RO7301QueryIDTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7301QueryIDTextBox.isEnabled()) {
throw new Exception("RO7301QueryIDTextBox is not Enabled");
}
return RO7301QueryIDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7301QueryIDTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7301QueryIDTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7301QueryIDTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7301QueryIDTextBox).perform();
RO7301QueryIDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7301ForecastQueryClientLabel(Properties properties){
RO7301ForecastQueryClientLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7301ForecastQueryClientLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7301ForecastQueryClientLabel).click(RO7301ForecastQueryClientLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7301ForecastQueryClientLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7301ForecastQueryClientLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7301ForecastQueryClientLabel(){
return RO7301ForecastQueryClientLabel.getText();
}

public void assertText_RO7301ForecastQueryClientLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO7301ForecastQueryClientLabel.getText());
}

public boolean verifyText_RO7301ForecastQueryClientLabel(String expectedValue){
if(RO7301ForecastQueryClientLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7301ForecastQueryClientLabel(String attributeName, String expectedValue){
if(RO7301ForecastQueryClientLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7301ForecastQueryClientLabel(WebDriver driver, Properties properties){
if (getElement_RO7301ForecastQueryClientLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7301ForecastQueryClientLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7301ForecastQueryClientLabel(driver, properties)==null) return null;
}
RO7301ForecastQueryClientLabel.isDisplayed();
return RO7301ForecastQueryClientLabel;
}

public WebElement verifyEnabled_RO7301ForecastQueryClientLabel(Properties properties) throws Exception {
try{
RO7301ForecastQueryClientLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7301ForecastQueryClientLabel.isEnabled()) {
throw new Exception("RO7301ForecastQueryClientLabel is not Enabled");
}
return RO7301ForecastQueryClientLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7301ForecastQueryClientLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7301ForecastQueryClientLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7301ForecastQueryClientLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7301ForecastQueryClientLabel).perform();
RO7301ForecastQueryClientLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO7301ForecastQueryClientList(String attributeName, String expectedValue){
if(RO7301ForecastQueryClientList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7301ForecastQueryClientList(WebDriver driver, Properties properties){
if (getElement_RO7301ForecastQueryClientList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7301ForecastQueryClientList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7301ForecastQueryClientList(driver, properties)==null) return null;
}
RO7301ForecastQueryClientList.isDisplayed();
return RO7301ForecastQueryClientList;
}

public WebElement verifyEnabled_RO7301ForecastQueryClientList(Properties properties) throws Exception {
try{
RO7301ForecastQueryClientList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7301ForecastQueryClientList.isEnabled()) {
throw new Exception("RO7301ForecastQueryClientList is not Enabled");
}
return RO7301ForecastQueryClientList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7301ForecastQueryClientList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7301ForecastQueryClientList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO7301ForecastQueryClientList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO7301ForecastQueryClientList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO7301ForecastQueryClientList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO7301ForecastQueryClientList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7301DiseaseLabel(Properties properties){
RO7301DiseaseLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7301DiseaseLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7301DiseaseLabel).click(RO7301DiseaseLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7301DiseaseLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7301DiseaseLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7301DiseaseLabel(){
return RO7301DiseaseLabel.getText();
}

public void assertText_RO7301DiseaseLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO7301DiseaseLabel.getText());
}

public boolean verifyText_RO7301DiseaseLabel(String expectedValue){
if(RO7301DiseaseLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7301DiseaseLabel(String attributeName, String expectedValue){
if(RO7301DiseaseLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7301DiseaseLabel(WebDriver driver, Properties properties){
if (getElement_RO7301DiseaseLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7301DiseaseLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7301DiseaseLabel(driver, properties)==null) return null;
}
RO7301DiseaseLabel.isDisplayed();
return RO7301DiseaseLabel;
}

public WebElement verifyEnabled_RO7301DiseaseLabel(Properties properties) throws Exception {
try{
RO7301DiseaseLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7301DiseaseLabel.isEnabled()) {
throw new Exception("RO7301DiseaseLabel is not Enabled");
}
return RO7301DiseaseLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7301DiseaseLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7301DiseaseLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7301DiseaseLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7301DiseaseLabel).perform();
RO7301DiseaseLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO7301DiseaseList(String attributeName, String expectedValue){
if(RO7301DiseaseList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7301DiseaseList(WebDriver driver, Properties properties){
if (getElement_RO7301DiseaseList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7301DiseaseList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7301DiseaseList(driver, properties)==null) return null;
}
RO7301DiseaseList.isDisplayed();
return RO7301DiseaseList;
}

public WebElement verifyEnabled_RO7301DiseaseList(Properties properties) throws Exception {
try{
RO7301DiseaseList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7301DiseaseList.isEnabled()) {
throw new Exception("RO7301DiseaseList is not Enabled");
}
return RO7301DiseaseList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7301DiseaseList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7301DiseaseList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO7301DiseaseList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO7301DiseaseList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO7301DiseaseList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO7301DiseaseList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7400Link(Properties properties){
RO7400Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7400Link_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7400Link).click(RO7400Link).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7400Link_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7400Link);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7400Link(){
return RO7400Link.getText();
}

public void assertText_RO7400Link(String expectedValue){
Assert.assertEquals(expectedValue, RO7400Link.getText());
}

public boolean verifyText_RO7400Link(String expectedValue){
if(RO7400Link.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7400Link(String attributeName, String expectedValue){
if(RO7400Link.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7400Link(WebDriver driver, Properties properties){
if (getElement_RO7400Link(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7400Link");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7400Link(driver, properties)==null) return null;
}
RO7400Link.isDisplayed();
return RO7400Link;
}

public WebElement verifyEnabled_RO7400Link(Properties properties) throws Exception {
try{
RO7400Link.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7400Link.isEnabled()) {
throw new Exception("RO7400Link is not Enabled");
}
return RO7400Link;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7400Link(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7400Link");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7400Link(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7400Link).perform();
RO7400Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RO7400AvailableSchoolTextBox(String expectedValue, long millis) throws Exception {
RO7400AvailableSchoolTextBox.clear();
if(expectedValue.trim().length()>0){
RO7400AvailableSchoolTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO7400AvailableSchoolTextBox(Properties properties){
RO7400AvailableSchoolTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7400AvailableSchoolTextBox(Properties properties){
RO7400AvailableSchoolTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7400AvailableSchoolTextBox(){
return RO7400AvailableSchoolTextBox.getAttribute("value");
}

public void assertText_RO7400AvailableSchoolTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO7400AvailableSchoolTextBox.getText());
}

public boolean verifyText_RO7400AvailableSchoolTextBox(String expectedValue){
if(RO7400AvailableSchoolTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7400AvailableSchoolTextBox(String attributeName, String expectedValue){
if(RO7400AvailableSchoolTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7400AvailableSchoolTextBox(WebDriver driver, Properties properties){
if (getElement_RO7400AvailableSchoolTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7400AvailableSchoolTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7400AvailableSchoolTextBox(driver, properties)==null) return null;
}
RO7400AvailableSchoolTextBox.isDisplayed();
return RO7400AvailableSchoolTextBox;
}

public WebElement verifyEnabled_RO7400AvailableSchoolTextBox(Properties properties) throws Exception {
try{
RO7400AvailableSchoolTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7400AvailableSchoolTextBox.isEnabled()) {
throw new Exception("RO7400AvailableSchoolTextBox is not Enabled");
}
return RO7400AvailableSchoolTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7400AvailableSchoolTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7400AvailableSchoolTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7400AvailableSchoolTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7400AvailableSchoolTextBox).perform();
RO7400AvailableSchoolTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RO7400SelectedSchoolTextBox(String expectedValue, long millis) throws Exception {
RO7400SelectedSchoolTextBox.clear();
if(expectedValue.trim().length()>0){
RO7400SelectedSchoolTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO7400SelectedSchoolTextBox(Properties properties){
RO7400SelectedSchoolTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7400SelectedSchoolTextBox(Properties properties){
RO7400SelectedSchoolTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7400SelectedSchoolTextBox(){
return RO7400SelectedSchoolTextBox.getAttribute("value");
}

public void assertText_RO7400SelectedSchoolTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO7400SelectedSchoolTextBox.getText());
}

public boolean verifyText_RO7400SelectedSchoolTextBox(String expectedValue){
if(RO7400SelectedSchoolTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7400SelectedSchoolTextBox(String attributeName, String expectedValue){
if(RO7400SelectedSchoolTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7400SelectedSchoolTextBox(WebDriver driver, Properties properties){
if (getElement_RO7400SelectedSchoolTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7400SelectedSchoolTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7400SelectedSchoolTextBox(driver, properties)==null) return null;
}
RO7400SelectedSchoolTextBox.isDisplayed();
return RO7400SelectedSchoolTextBox;
}

public WebElement verifyEnabled_RO7400SelectedSchoolTextBox(Properties properties) throws Exception {
try{
RO7400SelectedSchoolTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7400SelectedSchoolTextBox.isEnabled()) {
throw new Exception("RO7400SelectedSchoolTextBox is not Enabled");
}
return RO7400SelectedSchoolTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7400SelectedSchoolTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7400SelectedSchoolTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7400SelectedSchoolTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7400SelectedSchoolTextBox).perform();
RO7400SelectedSchoolTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7400SelectAllSchoolButton(Properties properties){
RO7400SelectAllSchoolButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7400SelectAllSchoolButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7400SelectAllSchoolButton).click(RO7400SelectAllSchoolButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7400SelectAllSchoolButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7400SelectAllSchoolButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO7400SelectAllSchoolButton(String attributeName, String expectedValue){
if(RO7400SelectAllSchoolButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7400SelectAllSchoolButton(WebDriver driver, Properties properties){
if (getElement_RO7400SelectAllSchoolButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7400SelectAllSchoolButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7400SelectAllSchoolButton(driver, properties)==null) return null;
}
RO7400SelectAllSchoolButton.isDisplayed();
return RO7400SelectAllSchoolButton;
}

public WebElement verifyEnabled_RO7400SelectAllSchoolButton(Properties properties) throws Exception {
try{
RO7400SelectAllSchoolButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7400SelectAllSchoolButton.isEnabled()) {
throw new Exception("RO7400SelectAllSchoolButton is not Enabled");
}
return RO7400SelectAllSchoolButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7400SelectAllSchoolButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7400SelectAllSchoolButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_RO7400SelectSchoolList(String attributeName, String expectedValue){
if(RO7400SelectSchoolList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7400SelectSchoolList(WebDriver driver, Properties properties){
if (getElement_RO7400SelectSchoolList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7400SelectSchoolList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7400SelectSchoolList(driver, properties)==null) return null;
}
RO7400SelectSchoolList.isDisplayed();
return RO7400SelectSchoolList;
}

public WebElement verifyEnabled_RO7400SelectSchoolList(Properties properties) throws Exception {
try{
RO7400SelectSchoolList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7400SelectSchoolList.isEnabled()) {
throw new Exception("RO7400SelectSchoolList is not Enabled");
}
return RO7400SelectSchoolList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7400SelectSchoolList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7400SelectSchoolList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO7400SelectSchoolList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO7400SelectSchoolList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO7400SelectSchoolList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO7400SelectSchoolList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7400SelectSchoolButton(Properties properties){
RO7400SelectSchoolButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7400SelectSchoolButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7400SelectSchoolButton).click(RO7400SelectSchoolButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7400SelectSchoolButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7400SelectSchoolButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO7400SelectSchoolButton(String attributeName, String expectedValue){
if(RO7400SelectSchoolButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7400SelectSchoolButton(WebDriver driver, Properties properties){
if (getElement_RO7400SelectSchoolButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7400SelectSchoolButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7400SelectSchoolButton(driver, properties)==null) return null;
}
RO7400SelectSchoolButton.isDisplayed();
return RO7400SelectSchoolButton;
}

public WebElement verifyEnabled_RO7400SelectSchoolButton(Properties properties) throws Exception {
try{
RO7400SelectSchoolButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7400SelectSchoolButton.isEnabled()) {
throw new Exception("RO7400SelectSchoolButton is not Enabled");
}
return RO7400SelectSchoolButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7400SelectSchoolButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7400SelectSchoolButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RO7400SortOrderLabel(Properties properties){
RO7400SortOrderLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7400SortOrderLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7400SortOrderLabel).click(RO7400SortOrderLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7400SortOrderLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7400SortOrderLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7400SortOrderLabel(){
return RO7400SortOrderLabel.getText();
}

public void assertText_RO7400SortOrderLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO7400SortOrderLabel.getText());
}

public boolean verifyText_RO7400SortOrderLabel(String expectedValue){
if(RO7400SortOrderLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7400SortOrderLabel(String attributeName, String expectedValue){
if(RO7400SortOrderLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7400SortOrderLabel(WebDriver driver, Properties properties){
if (getElement_RO7400SortOrderLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7400SortOrderLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7400SortOrderLabel(driver, properties)==null) return null;
}
RO7400SortOrderLabel.isDisplayed();
return RO7400SortOrderLabel;
}

public WebElement verifyEnabled_RO7400SortOrderLabel(Properties properties) throws Exception {
try{
RO7400SortOrderLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7400SortOrderLabel.isEnabled()) {
throw new Exception("RO7400SortOrderLabel is not Enabled");
}
return RO7400SortOrderLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7400SortOrderLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7400SortOrderLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7400SortOrderLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7400SortOrderLabel).perform();
RO7400SortOrderLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO7400SortOrderList(String attributeName, String expectedValue){
if(RO7400SortOrderList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7400SortOrderList(WebDriver driver, Properties properties){
if (getElement_RO7400SortOrderList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7400SortOrderList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7400SortOrderList(driver, properties)==null) return null;
}
RO7400SortOrderList.isDisplayed();
return RO7400SortOrderList;
}

public WebElement verifyEnabled_RO7400SortOrderList(Properties properties) throws Exception {
try{
RO7400SortOrderList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7400SortOrderList.isEnabled()) {
throw new Exception("RO7400SortOrderList is not Enabled");
}
return RO7400SortOrderList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7400SortOrderList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7400SortOrderList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO7400SortOrderList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO7400SortOrderList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO7400SortOrderList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO7400SortOrderList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7400ClientIDLabel(Properties properties){
RO7400ClientIDLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7400ClientIDLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7400ClientIDLabel).click(RO7400ClientIDLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7400ClientIDLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7400ClientIDLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7400ClientIDLabel(){
return RO7400ClientIDLabel.getText();
}

public void assertText_RO7400ClientIDLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO7400ClientIDLabel.getText());
}

public boolean verifyText_RO7400ClientIDLabel(String expectedValue){
if(RO7400ClientIDLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7400ClientIDLabel(String attributeName, String expectedValue){
if(RO7400ClientIDLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7400ClientIDLabel(WebDriver driver, Properties properties){
if (getElement_RO7400ClientIDLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7400ClientIDLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7400ClientIDLabel(driver, properties)==null) return null;
}
RO7400ClientIDLabel.isDisplayed();
return RO7400ClientIDLabel;
}

public WebElement verifyEnabled_RO7400ClientIDLabel(Properties properties) throws Exception {
try{
RO7400ClientIDLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7400ClientIDLabel.isEnabled()) {
throw new Exception("RO7400ClientIDLabel is not Enabled");
}
return RO7400ClientIDLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7400ClientIDLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7400ClientIDLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7400ClientIDLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7400ClientIDLabel).perform();
RO7400ClientIDLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO7400ClientIDList(String attributeName, String expectedValue){
if(RO7400ClientIDList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7400ClientIDList(WebDriver driver, Properties properties){
if (getElement_RO7400ClientIDList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7400ClientIDList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7400ClientIDList(driver, properties)==null) return null;
}
RO7400ClientIDList.isDisplayed();
return RO7400ClientIDList;
}

public WebElement verifyEnabled_RO7400ClientIDList(Properties properties) throws Exception {
try{
RO7400ClientIDList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7400ClientIDList.isEnabled()) {
throw new Exception("RO7400ClientIDList is not Enabled");
}
return RO7400ClientIDList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7400ClientIDList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7400ClientIDList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO7400ClientIDList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO7400ClientIDList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO7400ClientIDList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO7400ClientIDList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7400AgeLabel(Properties properties){
RO7400AgeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7400AgeLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7400AgeLabel).click(RO7400AgeLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7400AgeLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7400AgeLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7400AgeLabel(){
return RO7400AgeLabel.getText();
}

public void assertText_RO7400AgeLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO7400AgeLabel.getText());
}

public boolean verifyText_RO7400AgeLabel(String expectedValue){
if(RO7400AgeLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7400AgeLabel(String attributeName, String expectedValue){
if(RO7400AgeLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7400AgeLabel(WebDriver driver, Properties properties){
if (getElement_RO7400AgeLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7400AgeLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7400AgeLabel(driver, properties)==null) return null;
}
RO7400AgeLabel.isDisplayed();
return RO7400AgeLabel;
}

public WebElement verifyEnabled_RO7400AgeLabel(Properties properties) throws Exception {
try{
RO7400AgeLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7400AgeLabel.isEnabled()) {
throw new Exception("RO7400AgeLabel is not Enabled");
}
return RO7400AgeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7400AgeLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7400AgeLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7400AgeLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7400AgeLabel).perform();
RO7400AgeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO7400AgeList(String attributeName, String expectedValue){
if(RO7400AgeList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7400AgeList(WebDriver driver, Properties properties){
if (getElement_RO7400AgeList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7400AgeList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7400AgeList(driver, properties)==null) return null;
}
RO7400AgeList.isDisplayed();
return RO7400AgeList;
}

public WebElement verifyEnabled_RO7400AgeList(Properties properties) throws Exception {
try{
RO7400AgeList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7400AgeList.isEnabled()) {
throw new Exception("RO7400AgeList is not Enabled");
}
return RO7400AgeList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7400AgeList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7400AgeList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO7400AgeList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO7400AgeList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO7400AgeList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO7400AgeList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7400DiseaseLabel(Properties properties){
RO7400DiseaseLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7400DiseaseLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7400DiseaseLabel).click(RO7400DiseaseLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7400DiseaseLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7400DiseaseLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7400DiseaseLabel(){
return RO7400DiseaseLabel.getText();
}

public void assertText_RO7400DiseaseLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO7400DiseaseLabel.getText());
}

public boolean verifyText_RO7400DiseaseLabel(String expectedValue){
if(RO7400DiseaseLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7400DiseaseLabel(String attributeName, String expectedValue){
if(RO7400DiseaseLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7400DiseaseLabel(WebDriver driver, Properties properties){
if (getElement_RO7400DiseaseLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7400DiseaseLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7400DiseaseLabel(driver, properties)==null) return null;
}
RO7400DiseaseLabel.isDisplayed();
return RO7400DiseaseLabel;
}

public WebElement verifyEnabled_RO7400DiseaseLabel(Properties properties) throws Exception {
try{
RO7400DiseaseLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7400DiseaseLabel.isEnabled()) {
throw new Exception("RO7400DiseaseLabel is not Enabled");
}
return RO7400DiseaseLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7400DiseaseLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7400DiseaseLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7400DiseaseLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7400DiseaseLabel).perform();
RO7400DiseaseLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO7400DiseaseList(String attributeName, String expectedValue){
if(RO7400DiseaseList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7400DiseaseList(WebDriver driver, Properties properties){
if (getElement_RO7400DiseaseList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7400DiseaseList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7400DiseaseList(driver, properties)==null) return null;
}
RO7400DiseaseList.isDisplayed();
return RO7400DiseaseList;
}

public WebElement verifyEnabled_RO7400DiseaseList(Properties properties) throws Exception {
try{
RO7400DiseaseList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7400DiseaseList.isEnabled()) {
throw new Exception("RO7400DiseaseList is not Enabled");
}
return RO7400DiseaseList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7400DiseaseList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7400DiseaseList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO7400DiseaseList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO7400DiseaseList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO7400DiseaseList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO7400DiseaseList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7400PhoneLabel(Properties properties){
RO7400PhoneLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7400PhoneLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7400PhoneLabel).click(RO7400PhoneLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7400PhoneLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7400PhoneLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7400PhoneLabel(){
return RO7400PhoneLabel.getText();
}

public void assertText_RO7400PhoneLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO7400PhoneLabel.getText());
}

public boolean verifyText_RO7400PhoneLabel(String expectedValue){
if(RO7400PhoneLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7400PhoneLabel(String attributeName, String expectedValue){
if(RO7400PhoneLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7400PhoneLabel(WebDriver driver, Properties properties){
if (getElement_RO7400PhoneLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7400PhoneLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7400PhoneLabel(driver, properties)==null) return null;
}
RO7400PhoneLabel.isDisplayed();
return RO7400PhoneLabel;
}

public WebElement verifyEnabled_RO7400PhoneLabel(Properties properties) throws Exception {
try{
RO7400PhoneLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7400PhoneLabel.isEnabled()) {
throw new Exception("RO7400PhoneLabel is not Enabled");
}
return RO7400PhoneLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7400PhoneLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7400PhoneLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7400PhoneLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7400PhoneLabel).perform();
RO7400PhoneLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO7400PhoneList(String attributeName, String expectedValue){
if(RO7400PhoneList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7400PhoneList(WebDriver driver, Properties properties){
if (getElement_RO7400PhoneList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7400PhoneList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7400PhoneList(driver, properties)==null) return null;
}
RO7400PhoneList.isDisplayed();
return RO7400PhoneList;
}

public WebElement verifyEnabled_RO7400PhoneList(Properties properties) throws Exception {
try{
RO7400PhoneList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7400PhoneList.isEnabled()) {
throw new Exception("RO7400PhoneList is not Enabled");
}
return RO7400PhoneList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7400PhoneList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7400PhoneList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO7400PhoneList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO7400PhoneList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO7400PhoneList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO7400PhoneList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7400GuardianInfoLabel(Properties properties){
RO7400GuardianInfoLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7400GuardianInfoLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7400GuardianInfoLabel).click(RO7400GuardianInfoLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7400GuardianInfoLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7400GuardianInfoLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7400GuardianInfoLabel(){
return RO7400GuardianInfoLabel.getText();
}

public void assertText_RO7400GuardianInfoLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO7400GuardianInfoLabel.getText());
}

public boolean verifyText_RO7400GuardianInfoLabel(String expectedValue){
if(RO7400GuardianInfoLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7400GuardianInfoLabel(String attributeName, String expectedValue){
if(RO7400GuardianInfoLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7400GuardianInfoLabel(WebDriver driver, Properties properties){
if (getElement_RO7400GuardianInfoLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7400GuardianInfoLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7400GuardianInfoLabel(driver, properties)==null) return null;
}
RO7400GuardianInfoLabel.isDisplayed();
return RO7400GuardianInfoLabel;
}

public WebElement verifyEnabled_RO7400GuardianInfoLabel(Properties properties) throws Exception {
try{
RO7400GuardianInfoLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7400GuardianInfoLabel.isEnabled()) {
throw new Exception("RO7400GuardianInfoLabel is not Enabled");
}
return RO7400GuardianInfoLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7400GuardianInfoLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7400GuardianInfoLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7400GuardianInfoLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7400GuardianInfoLabel).perform();
RO7400GuardianInfoLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO7400GuardianInfoList(String attributeName, String expectedValue){
if(RO7400GuardianInfoList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7400GuardianInfoList(WebDriver driver, Properties properties){
if (getElement_RO7400GuardianInfoList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7400GuardianInfoList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7400GuardianInfoList(driver, properties)==null) return null;
}
RO7400GuardianInfoList.isDisplayed();
return RO7400GuardianInfoList;
}

public WebElement verifyEnabled_RO7400GuardianInfoList(Properties properties) throws Exception {
try{
RO7400GuardianInfoList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7400GuardianInfoList.isEnabled()) {
throw new Exception("RO7400GuardianInfoList is not Enabled");
}
return RO7400GuardianInfoList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7400GuardianInfoList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7400GuardianInfoList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO7400GuardianInfoList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO7400GuardianInfoList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO7400GuardianInfoList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO7400GuardianInfoList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7450Link(Properties properties){
RO7450Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7450Link_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7450Link).click(RO7450Link).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO7450Link_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO7450Link);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO7450Link(){
return RO7450Link.getText();
}

public void assertText_RO7450Link(String expectedValue){
Assert.assertEquals(expectedValue, RO7450Link.getText());
}

public boolean verifyText_RO7450Link(String expectedValue){
if(RO7450Link.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO7450Link(String attributeName, String expectedValue){
if(RO7450Link.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO7450Link(WebDriver driver, Properties properties){
if (getElement_RO7450Link(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "RO7450Link");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO7450Link(driver, properties)==null) return null;
}
RO7450Link.isDisplayed();
return RO7450Link;
}

public WebElement verifyEnabled_RO7450Link(Properties properties) throws Exception {
try{
RO7450Link.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO7450Link.isEnabled()) {
throw new Exception("RO7450Link is not Enabled");
}
return RO7450Link;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO7450Link(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "RO7450Link");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO7450Link(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO7450Link).perform();
RO7450Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CORO0001Link(Properties properties){
CORO0001Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CORO0001Link_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CORO0001Link).click(CORO0001Link).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CORO0001Link_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CORO0001Link);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_CORO0001Link(){
return CORO0001Link.getText();
}

public void assertText_CORO0001Link(String expectedValue){
Assert.assertEquals(expectedValue, CORO0001Link.getText());
}

public boolean verifyText_CORO0001Link(String expectedValue){
if(CORO0001Link.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CORO0001Link(String attributeName, String expectedValue){
if(CORO0001Link.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CORO0001Link(WebDriver driver, Properties properties){
if (getElement_CORO0001Link(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "CORO0001Link");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CORO0001Link(driver, properties)==null) return null;
}
CORO0001Link.isDisplayed();
return CORO0001Link;
}

public WebElement verifyEnabled_CORO0001Link(Properties properties) throws Exception {
try{
CORO0001Link.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CORO0001Link.isEnabled()) {
throw new Exception("CORO0001Link is not Enabled");
}
return CORO0001Link;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CORO0001Link(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "CORO0001Link");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CORO0001Link(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CORO0001Link).perform();
CORO0001Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_CORO0001AvailableSchoolTextBox(String expectedValue, long millis) throws Exception {
CORO0001AvailableSchoolTextBox.clear();
if(expectedValue.trim().length()>0){
CORO0001AvailableSchoolTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_CORO0001AvailableSchoolTextBox(Properties properties){
CORO0001AvailableSchoolTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CORO0001AvailableSchoolTextBox(Properties properties){
CORO0001AvailableSchoolTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_CORO0001AvailableSchoolTextBox(){
return CORO0001AvailableSchoolTextBox.getAttribute("value");
}

public void assertText_CORO0001AvailableSchoolTextBox(String expectedValue){
Assert.assertEquals(expectedValue, CORO0001AvailableSchoolTextBox.getText());
}

public boolean verifyText_CORO0001AvailableSchoolTextBox(String expectedValue){
if(CORO0001AvailableSchoolTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CORO0001AvailableSchoolTextBox(String attributeName, String expectedValue){
if(CORO0001AvailableSchoolTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CORO0001AvailableSchoolTextBox(WebDriver driver, Properties properties){
if (getElement_CORO0001AvailableSchoolTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "CORO0001AvailableSchoolTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CORO0001AvailableSchoolTextBox(driver, properties)==null) return null;
}
CORO0001AvailableSchoolTextBox.isDisplayed();
return CORO0001AvailableSchoolTextBox;
}

public WebElement verifyEnabled_CORO0001AvailableSchoolTextBox(Properties properties) throws Exception {
try{
CORO0001AvailableSchoolTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CORO0001AvailableSchoolTextBox.isEnabled()) {
throw new Exception("CORO0001AvailableSchoolTextBox is not Enabled");
}
return CORO0001AvailableSchoolTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CORO0001AvailableSchoolTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "CORO0001AvailableSchoolTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CORO0001AvailableSchoolTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CORO0001AvailableSchoolTextBox).perform();
CORO0001AvailableSchoolTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CORO0001AvailableSchoolList(String attributeName, String expectedValue){
if(CORO0001AvailableSchoolList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CORO0001AvailableSchoolList(WebDriver driver, Properties properties){
if (getElement_CORO0001AvailableSchoolList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "CORO0001AvailableSchoolList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CORO0001AvailableSchoolList(driver, properties)==null) return null;
}
CORO0001AvailableSchoolList.isDisplayed();
return CORO0001AvailableSchoolList;
}

public WebElement verifyEnabled_CORO0001AvailableSchoolList(Properties properties) throws Exception {
try{
CORO0001AvailableSchoolList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CORO0001AvailableSchoolList.isEnabled()) {
throw new Exception("CORO0001AvailableSchoolList is not Enabled");
}
return CORO0001AvailableSchoolList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CORO0001AvailableSchoolList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "CORO0001AvailableSchoolList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_CORO0001AvailableSchoolList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = CORO0001AvailableSchoolList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_CORO0001AvailableSchoolList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = CORO0001AvailableSchoolList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_CORO0001SelectedSchoolTextBox(String expectedValue, long millis) throws Exception {
CORO0001SelectedSchoolTextBox.clear();
if(expectedValue.trim().length()>0){
CORO0001SelectedSchoolTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_CORO0001SelectedSchoolTextBox(Properties properties){
CORO0001SelectedSchoolTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CORO0001SelectedSchoolTextBox(Properties properties){
CORO0001SelectedSchoolTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_CORO0001SelectedSchoolTextBox(){
return CORO0001SelectedSchoolTextBox.getAttribute("value");
}

public void assertText_CORO0001SelectedSchoolTextBox(String expectedValue){
Assert.assertEquals(expectedValue, CORO0001SelectedSchoolTextBox.getText());
}

public boolean verifyText_CORO0001SelectedSchoolTextBox(String expectedValue){
if(CORO0001SelectedSchoolTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CORO0001SelectedSchoolTextBox(String attributeName, String expectedValue){
if(CORO0001SelectedSchoolTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CORO0001SelectedSchoolTextBox(WebDriver driver, Properties properties){
if (getElement_CORO0001SelectedSchoolTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "CORO0001SelectedSchoolTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CORO0001SelectedSchoolTextBox(driver, properties)==null) return null;
}
CORO0001SelectedSchoolTextBox.isDisplayed();
return CORO0001SelectedSchoolTextBox;
}

public WebElement verifyEnabled_CORO0001SelectedSchoolTextBox(Properties properties) throws Exception {
try{
CORO0001SelectedSchoolTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CORO0001SelectedSchoolTextBox.isEnabled()) {
throw new Exception("CORO0001SelectedSchoolTextBox is not Enabled");
}
return CORO0001SelectedSchoolTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CORO0001SelectedSchoolTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "CORO0001SelectedSchoolTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CORO0001SelectedSchoolTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CORO0001SelectedSchoolTextBox).perform();
CORO0001SelectedSchoolTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CORO0001SelectAllSchoolButton(Properties properties){
CORO0001SelectAllSchoolButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CORO0001SelectAllSchoolButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CORO0001SelectAllSchoolButton).click(CORO0001SelectAllSchoolButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CORO0001SelectAllSchoolButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CORO0001SelectAllSchoolButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CORO0001SelectAllSchoolButton(String attributeName, String expectedValue){
if(CORO0001SelectAllSchoolButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CORO0001SelectAllSchoolButton(WebDriver driver, Properties properties){
if (getElement_CORO0001SelectAllSchoolButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "CORO0001SelectAllSchoolButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CORO0001SelectAllSchoolButton(driver, properties)==null) return null;
}
CORO0001SelectAllSchoolButton.isDisplayed();
return CORO0001SelectAllSchoolButton;
}

public WebElement verifyEnabled_CORO0001SelectAllSchoolButton(Properties properties) throws Exception {
try{
CORO0001SelectAllSchoolButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CORO0001SelectAllSchoolButton.isEnabled()) {
throw new Exception("CORO0001SelectAllSchoolButton is not Enabled");
}
return CORO0001SelectAllSchoolButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CORO0001SelectAllSchoolButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "CORO0001SelectAllSchoolButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_CORO0001SelectSchoolList(String attributeName, String expectedValue){
if(CORO0001SelectSchoolList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CORO0001SelectSchoolList(WebDriver driver, Properties properties){
if (getElement_CORO0001SelectSchoolList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "CORO0001SelectSchoolList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CORO0001SelectSchoolList(driver, properties)==null) return null;
}
CORO0001SelectSchoolList.isDisplayed();
return CORO0001SelectSchoolList;
}

public WebElement verifyEnabled_CORO0001SelectSchoolList(Properties properties) throws Exception {
try{
CORO0001SelectSchoolList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CORO0001SelectSchoolList.isEnabled()) {
throw new Exception("CORO0001SelectSchoolList is not Enabled");
}
return CORO0001SelectSchoolList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CORO0001SelectSchoolList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "CORO0001SelectSchoolList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_CORO0001SelectSchoolList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = CORO0001SelectSchoolList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_CORO0001SelectSchoolList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = CORO0001SelectSchoolList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CORO0001SelectSchoolButton(Properties properties){
CORO0001SelectSchoolButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CORO0001SelectSchoolButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CORO0001SelectSchoolButton).click(CORO0001SelectSchoolButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CORO0001SelectSchoolButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CORO0001SelectSchoolButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CORO0001SelectSchoolButton(String attributeName, String expectedValue){
if(CORO0001SelectSchoolButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CORO0001SelectSchoolButton(WebDriver driver, Properties properties){
if (getElement_CORO0001SelectSchoolButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "CORO0001SelectSchoolButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CORO0001SelectSchoolButton(driver, properties)==null) return null;
}
CORO0001SelectSchoolButton.isDisplayed();
return CORO0001SelectSchoolButton;
}

public WebElement verifyEnabled_CORO0001SelectSchoolButton(Properties properties) throws Exception {
try{
CORO0001SelectSchoolButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CORO0001SelectSchoolButton.isEnabled()) {
throw new Exception("CORO0001SelectSchoolButton is not Enabled");
}
return CORO0001SelectSchoolButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CORO0001SelectSchoolButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "CORO0001SelectSchoolButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_CORO0001AvailableClientListTextBox(String expectedValue, long millis) throws Exception {
CORO0001AvailableClientListTextBox.clear();
if(expectedValue.trim().length()>0){
CORO0001AvailableClientListTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_CORO0001AvailableClientListTextBox(Properties properties){
CORO0001AvailableClientListTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CORO0001AvailableClientListTextBox(Properties properties){
CORO0001AvailableClientListTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_CORO0001AvailableClientListTextBox(){
return CORO0001AvailableClientListTextBox.getAttribute("value");
}

public void assertText_CORO0001AvailableClientListTextBox(String expectedValue){
Assert.assertEquals(expectedValue, CORO0001AvailableClientListTextBox.getText());
}

public boolean verifyText_CORO0001AvailableClientListTextBox(String expectedValue){
if(CORO0001AvailableClientListTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CORO0001AvailableClientListTextBox(String attributeName, String expectedValue){
if(CORO0001AvailableClientListTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CORO0001AvailableClientListTextBox(WebDriver driver, Properties properties){
if (getElement_CORO0001AvailableClientListTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "CORO0001AvailableClientListTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CORO0001AvailableClientListTextBox(driver, properties)==null) return null;
}
CORO0001AvailableClientListTextBox.isDisplayed();
return CORO0001AvailableClientListTextBox;
}

public WebElement verifyEnabled_CORO0001AvailableClientListTextBox(Properties properties) throws Exception {
try{
CORO0001AvailableClientListTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CORO0001AvailableClientListTextBox.isEnabled()) {
throw new Exception("CORO0001AvailableClientListTextBox is not Enabled");
}
return CORO0001AvailableClientListTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CORO0001AvailableClientListTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "CORO0001AvailableClientListTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CORO0001AvailableClientListTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CORO0001AvailableClientListTextBox).perform();
CORO0001AvailableClientListTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CORO0001AvailableClientListList(String attributeName, String expectedValue){
if(CORO0001AvailableClientListList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CORO0001AvailableClientListList(WebDriver driver, Properties properties){
if (getElement_CORO0001AvailableClientListList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "CORO0001AvailableClientListList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CORO0001AvailableClientListList(driver, properties)==null) return null;
}
CORO0001AvailableClientListList.isDisplayed();
return CORO0001AvailableClientListList;
}

public WebElement verifyEnabled_CORO0001AvailableClientListList(Properties properties) throws Exception {
try{
CORO0001AvailableClientListList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CORO0001AvailableClientListList.isEnabled()) {
throw new Exception("CORO0001AvailableClientListList is not Enabled");
}
return CORO0001AvailableClientListList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CORO0001AvailableClientListList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "CORO0001AvailableClientListList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_CORO0001AvailableClientListList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = CORO0001AvailableClientListList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_CORO0001AvailableClientListList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = CORO0001AvailableClientListList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CORO0001AvailableClientListWebElement(Properties properties){
CORO0001AvailableClientListWebElement.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_CORO0001AvailableClientListWebElement(){
return CORO0001AvailableClientListWebElement.getText();
}

public void assertText_CORO0001AvailableClientListWebElement(String expectedValue){
Assert.assertEquals(expectedValue, CORO0001AvailableClientListWebElement.getText());
}

public boolean verifyText_CORO0001AvailableClientListWebElement(String expectedValue){
if(CORO0001AvailableClientListWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CORO0001AvailableClientListWebElement(String attributeName, String expectedValue){
if(CORO0001AvailableClientListWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CORO0001AvailableClientListWebElement(WebDriver driver, Properties properties){
if (getElement_CORO0001AvailableClientListWebElement(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "CORO0001AvailableClientListWebElement");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CORO0001AvailableClientListWebElement(driver, properties)==null) return null;
}
CORO0001AvailableClientListWebElement.isDisplayed();
return CORO0001AvailableClientListWebElement;
}

public WebElement verifyEnabled_CORO0001AvailableClientListWebElement(Properties properties) throws Exception {
try{
CORO0001AvailableClientListWebElement.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CORO0001AvailableClientListWebElement.isEnabled()) {
throw new Exception("CORO0001AvailableClientListWebElement is not Enabled");
}
return CORO0001AvailableClientListWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CORO0001AvailableClientListWebElement(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "CORO0001AvailableClientListWebElement");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_CORO0001SelectedClientListTextBox(String expectedValue, long millis) throws Exception {
CORO0001SelectedClientListTextBox.clear();
if(expectedValue.trim().length()>0){
CORO0001SelectedClientListTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_CORO0001SelectedClientListTextBox(Properties properties){
CORO0001SelectedClientListTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CORO0001SelectedClientListTextBox(Properties properties){
CORO0001SelectedClientListTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_CORO0001SelectedClientListTextBox(){
return CORO0001SelectedClientListTextBox.getAttribute("value");
}

public void assertText_CORO0001SelectedClientListTextBox(String expectedValue){
Assert.assertEquals(expectedValue, CORO0001SelectedClientListTextBox.getText());
}

public boolean verifyText_CORO0001SelectedClientListTextBox(String expectedValue){
if(CORO0001SelectedClientListTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CORO0001SelectedClientListTextBox(String attributeName, String expectedValue){
if(CORO0001SelectedClientListTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CORO0001SelectedClientListTextBox(WebDriver driver, Properties properties){
if (getElement_CORO0001SelectedClientListTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "CORO0001SelectedClientListTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CORO0001SelectedClientListTextBox(driver, properties)==null) return null;
}
CORO0001SelectedClientListTextBox.isDisplayed();
return CORO0001SelectedClientListTextBox;
}

public WebElement verifyEnabled_CORO0001SelectedClientListTextBox(Properties properties) throws Exception {
try{
CORO0001SelectedClientListTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CORO0001SelectedClientListTextBox.isEnabled()) {
throw new Exception("CORO0001SelectedClientListTextBox is not Enabled");
}
return CORO0001SelectedClientListTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CORO0001SelectedClientListTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "CORO0001SelectedClientListTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CORO0001SelectedClientListTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CORO0001SelectedClientListTextBox).perform();
CORO0001SelectedClientListTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CORO0001SelectAllClientListButton(Properties properties){
CORO0001SelectAllClientListButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CORO0001SelectAllClientListButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CORO0001SelectAllClientListButton).click(CORO0001SelectAllClientListButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CORO0001SelectAllClientListButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CORO0001SelectAllClientListButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CORO0001SelectAllClientListButton(String attributeName, String expectedValue){
if(CORO0001SelectAllClientListButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CORO0001SelectAllClientListButton(WebDriver driver, Properties properties){
if (getElement_CORO0001SelectAllClientListButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "CORO0001SelectAllClientListButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CORO0001SelectAllClientListButton(driver, properties)==null) return null;
}
CORO0001SelectAllClientListButton.isDisplayed();
return CORO0001SelectAllClientListButton;
}

public WebElement verifyEnabled_CORO0001SelectAllClientListButton(Properties properties) throws Exception {
try{
CORO0001SelectAllClientListButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CORO0001SelectAllClientListButton.isEnabled()) {
throw new Exception("CORO0001SelectAllClientListButton is not Enabled");
}
return CORO0001SelectAllClientListButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CORO0001SelectAllClientListButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "CORO0001SelectAllClientListButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_CORO0001SelectClientListList(String attributeName, String expectedValue){
if(CORO0001SelectClientListList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CORO0001SelectClientListList(WebDriver driver, Properties properties){
if (getElement_CORO0001SelectClientListList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "CORO0001SelectClientListList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CORO0001SelectClientListList(driver, properties)==null) return null;
}
CORO0001SelectClientListList.isDisplayed();
return CORO0001SelectClientListList;
}

public WebElement verifyEnabled_CORO0001SelectClientListList(Properties properties) throws Exception {
try{
CORO0001SelectClientListList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CORO0001SelectClientListList.isEnabled()) {
throw new Exception("CORO0001SelectClientListList is not Enabled");
}
return CORO0001SelectClientListList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CORO0001SelectClientListList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "CORO0001SelectClientListList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_CORO0001SelectClientListList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = CORO0001SelectClientListList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_CORO0001SelectClientListList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = CORO0001SelectClientListList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CORO0001SelectClientListButton(Properties properties){
CORO0001SelectClientListButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CORO0001SelectClientListButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CORO0001SelectClientListButton).click(CORO0001SelectClientListButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CORO0001SelectClientListButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CORO0001SelectClientListButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CORO0001SelectClientListButton(String attributeName, String expectedValue){
if(CORO0001SelectClientListButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CORO0001SelectClientListButton(WebDriver driver, Properties properties){
if (getElement_CORO0001SelectClientListButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "CORO0001SelectClientListButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CORO0001SelectClientListButton(driver, properties)==null) return null;
}
CORO0001SelectClientListButton.isDisplayed();
return CORO0001SelectClientListButton;
}

public WebElement verifyEnabled_CORO0001SelectClientListButton(Properties properties) throws Exception {
try{
CORO0001SelectClientListButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CORO0001SelectClientListButton.isEnabled()) {
throw new Exception("CORO0001SelectClientListButton is not Enabled");
}
return CORO0001SelectClientListButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CORO0001SelectClientListButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "CORO0001SelectClientListButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CORO0001DisplayHeaderFooterLabel(Properties properties){
CORO0001DisplayHeaderFooterLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CORO0001DisplayHeaderFooterLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CORO0001DisplayHeaderFooterLabel).click(CORO0001DisplayHeaderFooterLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CORO0001DisplayHeaderFooterLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CORO0001DisplayHeaderFooterLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_CORO0001DisplayHeaderFooterLabel(){
return CORO0001DisplayHeaderFooterLabel.getText();
}

public void assertText_CORO0001DisplayHeaderFooterLabel(String expectedValue){
Assert.assertEquals(expectedValue, CORO0001DisplayHeaderFooterLabel.getText());
}

public boolean verifyText_CORO0001DisplayHeaderFooterLabel(String expectedValue){
if(CORO0001DisplayHeaderFooterLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CORO0001DisplayHeaderFooterLabel(String attributeName, String expectedValue){
if(CORO0001DisplayHeaderFooterLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CORO0001DisplayHeaderFooterLabel(WebDriver driver, Properties properties){
if (getElement_CORO0001DisplayHeaderFooterLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "CORO0001DisplayHeaderFooterLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CORO0001DisplayHeaderFooterLabel(driver, properties)==null) return null;
}
CORO0001DisplayHeaderFooterLabel.isDisplayed();
return CORO0001DisplayHeaderFooterLabel;
}

public WebElement verifyEnabled_CORO0001DisplayHeaderFooterLabel(Properties properties) throws Exception {
try{
CORO0001DisplayHeaderFooterLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CORO0001DisplayHeaderFooterLabel.isEnabled()) {
throw new Exception("CORO0001DisplayHeaderFooterLabel is not Enabled");
}
return CORO0001DisplayHeaderFooterLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CORO0001DisplayHeaderFooterLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "CORO0001DisplayHeaderFooterLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CORO0001DisplayHeaderFooterLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CORO0001DisplayHeaderFooterLabel).perform();
CORO0001DisplayHeaderFooterLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CORO0001DisplayHeaderFooterList(String attributeName, String expectedValue){
if(CORO0001DisplayHeaderFooterList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CORO0001DisplayHeaderFooterList(WebDriver driver, Properties properties){
if (getElement_CORO0001DisplayHeaderFooterList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "CORO0001DisplayHeaderFooterList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CORO0001DisplayHeaderFooterList(driver, properties)==null) return null;
}
CORO0001DisplayHeaderFooterList.isDisplayed();
return CORO0001DisplayHeaderFooterList;
}

public WebElement verifyEnabled_CORO0001DisplayHeaderFooterList(Properties properties) throws Exception {
try{
CORO0001DisplayHeaderFooterList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CORO0001DisplayHeaderFooterList.isEnabled()) {
throw new Exception("CORO0001DisplayHeaderFooterList is not Enabled");
}
return CORO0001DisplayHeaderFooterList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CORO0001DisplayHeaderFooterList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "CORO0001DisplayHeaderFooterList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_CORO0001DisplayHeaderFooterList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = CORO0001DisplayHeaderFooterList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_CORO0001DisplayHeaderFooterList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = CORO0001DisplayHeaderFooterList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CORO0001StudentAddressLabel(Properties properties){
CORO0001StudentAddressLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CORO0001StudentAddressLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CORO0001StudentAddressLabel).click(CORO0001StudentAddressLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CORO0001StudentAddressLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CORO0001StudentAddressLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_CORO0001StudentAddressLabel(){
return CORO0001StudentAddressLabel.getText();
}

public void assertText_CORO0001StudentAddressLabel(String expectedValue){
Assert.assertEquals(expectedValue, CORO0001StudentAddressLabel.getText());
}

public boolean verifyText_CORO0001StudentAddressLabel(String expectedValue){
if(CORO0001StudentAddressLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CORO0001StudentAddressLabel(String attributeName, String expectedValue){
if(CORO0001StudentAddressLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CORO0001StudentAddressLabel(WebDriver driver, Properties properties){
if (getElement_CORO0001StudentAddressLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "CORO0001StudentAddressLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CORO0001StudentAddressLabel(driver, properties)==null) return null;
}
CORO0001StudentAddressLabel.isDisplayed();
return CORO0001StudentAddressLabel;
}

public WebElement verifyEnabled_CORO0001StudentAddressLabel(Properties properties) throws Exception {
try{
CORO0001StudentAddressLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CORO0001StudentAddressLabel.isEnabled()) {
throw new Exception("CORO0001StudentAddressLabel is not Enabled");
}
return CORO0001StudentAddressLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CORO0001StudentAddressLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "CORO0001StudentAddressLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CORO0001StudentAddressLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CORO0001StudentAddressLabel).perform();
CORO0001StudentAddressLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CORO0001StudentAddressList(String attributeName, String expectedValue){
if(CORO0001StudentAddressList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CORO0001StudentAddressList(WebDriver driver, Properties properties){
if (getElement_CORO0001StudentAddressList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "CORO0001StudentAddressList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CORO0001StudentAddressList(driver, properties)==null) return null;
}
CORO0001StudentAddressList.isDisplayed();
return CORO0001StudentAddressList;
}

public WebElement verifyEnabled_CORO0001StudentAddressList(Properties properties) throws Exception {
try{
CORO0001StudentAddressList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CORO0001StudentAddressList.isEnabled()) {
throw new Exception("CORO0001StudentAddressList is not Enabled");
}
return CORO0001StudentAddressList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CORO0001StudentAddressList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "CORO0001StudentAddressList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_CORO0001StudentAddressList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = CORO0001StudentAddressList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_CORO0001StudentAddressList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = CORO0001StudentAddressList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CORO0001InvalidStatusLabel(Properties properties){
CORO0001InvalidStatusLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CORO0001InvalidStatusLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CORO0001InvalidStatusLabel).click(CORO0001InvalidStatusLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CORO0001InvalidStatusLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CORO0001InvalidStatusLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_CORO0001InvalidStatusLabel(){
return CORO0001InvalidStatusLabel.getText();
}

public void assertText_CORO0001InvalidStatusLabel(String expectedValue){
Assert.assertEquals(expectedValue, CORO0001InvalidStatusLabel.getText());
}

public boolean verifyText_CORO0001InvalidStatusLabel(String expectedValue){
if(CORO0001InvalidStatusLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CORO0001InvalidStatusLabel(String attributeName, String expectedValue){
if(CORO0001InvalidStatusLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CORO0001InvalidStatusLabel(WebDriver driver, Properties properties){
if (getElement_CORO0001InvalidStatusLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "CORO0001InvalidStatusLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CORO0001InvalidStatusLabel(driver, properties)==null) return null;
}
CORO0001InvalidStatusLabel.isDisplayed();
return CORO0001InvalidStatusLabel;
}

public WebElement verifyEnabled_CORO0001InvalidStatusLabel(Properties properties) throws Exception {
try{
CORO0001InvalidStatusLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CORO0001InvalidStatusLabel.isEnabled()) {
throw new Exception("CORO0001InvalidStatusLabel is not Enabled");
}
return CORO0001InvalidStatusLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CORO0001InvalidStatusLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "CORO0001InvalidStatusLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CORO0001InvalidStatusLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CORO0001InvalidStatusLabel).perform();
CORO0001InvalidStatusLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CORO0001InvalidStatusList(String attributeName, String expectedValue){
if(CORO0001InvalidStatusList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CORO0001InvalidStatusList(WebDriver driver, Properties properties){
if (getElement_CORO0001InvalidStatusList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "CORO0001InvalidStatusList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CORO0001InvalidStatusList(driver, properties)==null) return null;
}
CORO0001InvalidStatusList.isDisplayed();
return CORO0001InvalidStatusList;
}

public WebElement verifyEnabled_CORO0001InvalidStatusList(Properties properties) throws Exception {
try{
CORO0001InvalidStatusList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CORO0001InvalidStatusList.isEnabled()) {
throw new Exception("CORO0001InvalidStatusList is not Enabled");
}
return CORO0001InvalidStatusList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CORO0001InvalidStatusList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "CORO0001InvalidStatusList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_CORO0001InvalidStatusList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = CORO0001InvalidStatusList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_CORO0001InvalidStatusList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = CORO0001InvalidStatusList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CORO0001ConsentBoxLabel(Properties properties){
CORO0001ConsentBoxLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CORO0001ConsentBoxLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CORO0001ConsentBoxLabel).click(CORO0001ConsentBoxLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CORO0001ConsentBoxLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CORO0001ConsentBoxLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_CORO0001ConsentBoxLabel(){
return CORO0001ConsentBoxLabel.getText();
}

public void assertText_CORO0001ConsentBoxLabel(String expectedValue){
Assert.assertEquals(expectedValue, CORO0001ConsentBoxLabel.getText());
}

public boolean verifyText_CORO0001ConsentBoxLabel(String expectedValue){
if(CORO0001ConsentBoxLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CORO0001ConsentBoxLabel(String attributeName, String expectedValue){
if(CORO0001ConsentBoxLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CORO0001ConsentBoxLabel(WebDriver driver, Properties properties){
if (getElement_CORO0001ConsentBoxLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "CORO0001ConsentBoxLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CORO0001ConsentBoxLabel(driver, properties)==null) return null;
}
CORO0001ConsentBoxLabel.isDisplayed();
return CORO0001ConsentBoxLabel;
}

public WebElement verifyEnabled_CORO0001ConsentBoxLabel(Properties properties) throws Exception {
try{
CORO0001ConsentBoxLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CORO0001ConsentBoxLabel.isEnabled()) {
throw new Exception("CORO0001ConsentBoxLabel is not Enabled");
}
return CORO0001ConsentBoxLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CORO0001ConsentBoxLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "CORO0001ConsentBoxLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CORO0001ConsentBoxLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CORO0001ConsentBoxLabel).perform();
CORO0001ConsentBoxLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CORO0001ConsentBoxList(String attributeName, String expectedValue){
if(CORO0001ConsentBoxList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CORO0001ConsentBoxList(WebDriver driver, Properties properties){
if (getElement_CORO0001ConsentBoxList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "CORO0001ConsentBoxList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CORO0001ConsentBoxList(driver, properties)==null) return null;
}
CORO0001ConsentBoxList.isDisplayed();
return CORO0001ConsentBoxList;
}

public WebElement verifyEnabled_CORO0001ConsentBoxList(Properties properties) throws Exception {
try{
CORO0001ConsentBoxList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CORO0001ConsentBoxList.isEnabled()) {
throw new Exception("CORO0001ConsentBoxList is not Enabled");
}
return CORO0001ConsentBoxList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CORO0001ConsentBoxList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "CORO0001ConsentBoxList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_CORO0001ConsentBoxList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = CORO0001ConsentBoxList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_CORO0001ConsentBoxList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = CORO0001ConsentBoxList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CORO0001IncludeOIIDLabel(Properties properties){
CORO0001IncludeOIIDLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CORO0001IncludeOIIDLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CORO0001IncludeOIIDLabel).click(CORO0001IncludeOIIDLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CORO0001IncludeOIIDLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CORO0001IncludeOIIDLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_CORO0001IncludeOIIDLabel(){
return CORO0001IncludeOIIDLabel.getText();
}

public void assertText_CORO0001IncludeOIIDLabel(String expectedValue){
Assert.assertEquals(expectedValue, CORO0001IncludeOIIDLabel.getText());
}

public boolean verifyText_CORO0001IncludeOIIDLabel(String expectedValue){
if(CORO0001IncludeOIIDLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CORO0001IncludeOIIDLabel(String attributeName, String expectedValue){
if(CORO0001IncludeOIIDLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CORO0001IncludeOIIDLabel(WebDriver driver, Properties properties){
if (getElement_CORO0001IncludeOIIDLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "CORO0001IncludeOIIDLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CORO0001IncludeOIIDLabel(driver, properties)==null) return null;
}
CORO0001IncludeOIIDLabel.isDisplayed();
return CORO0001IncludeOIIDLabel;
}

public WebElement verifyEnabled_CORO0001IncludeOIIDLabel(Properties properties) throws Exception {
try{
CORO0001IncludeOIIDLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CORO0001IncludeOIIDLabel.isEnabled()) {
throw new Exception("CORO0001IncludeOIIDLabel is not Enabled");
}
return CORO0001IncludeOIIDLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CORO0001IncludeOIIDLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "CORO0001IncludeOIIDLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CORO0001IncludeOIIDLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CORO0001IncludeOIIDLabel).perform();
CORO0001IncludeOIIDLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CORO0001IncludeOIIDList(String attributeName, String expectedValue){
if(CORO0001IncludeOIIDList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CORO0001IncludeOIIDList(WebDriver driver, Properties properties){
if (getElement_CORO0001IncludeOIIDList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "CORO0001IncludeOIIDList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CORO0001IncludeOIIDList(driver, properties)==null) return null;
}
CORO0001IncludeOIIDList.isDisplayed();
return CORO0001IncludeOIIDList;
}

public WebElement verifyEnabled_CORO0001IncludeOIIDList(Properties properties) throws Exception {
try{
CORO0001IncludeOIIDList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CORO0001IncludeOIIDList.isEnabled()) {
throw new Exception("CORO0001IncludeOIIDList is not Enabled");
}
return CORO0001IncludeOIIDList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CORO0001IncludeOIIDList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "CORO0001IncludeOIIDList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_CORO0001IncludeOIIDList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = CORO0001IncludeOIIDList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_CORO0001IncludeOIIDList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = CORO0001IncludeOIIDList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_CORO0001DateFromTextBox(String expectedValue, long millis) throws Exception {
CORO0001DateFromTextBox.clear();
if(expectedValue.trim().length()>0){
CORO0001DateFromTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_CORO0001DateFromTextBox(Properties properties){
CORO0001DateFromTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CORO0001DateFromTextBox(Properties properties){
CORO0001DateFromTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_CORO0001DateFromTextBox(){
return CORO0001DateFromTextBox.getAttribute("value");
}

public void assertText_CORO0001DateFromTextBox(String expectedValue){
Assert.assertEquals(expectedValue, CORO0001DateFromTextBox.getText());
}

public boolean verifyText_CORO0001DateFromTextBox(String expectedValue){
if(CORO0001DateFromTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CORO0001DateFromTextBox(String attributeName, String expectedValue){
if(CORO0001DateFromTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CORO0001DateFromTextBox(WebDriver driver, Properties properties){
if (getElement_CORO0001DateFromTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "CORO0001DateFromTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CORO0001DateFromTextBox(driver, properties)==null) return null;
}
CORO0001DateFromTextBox.isDisplayed();
return CORO0001DateFromTextBox;
}

public WebElement verifyEnabled_CORO0001DateFromTextBox(Properties properties) throws Exception {
try{
CORO0001DateFromTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CORO0001DateFromTextBox.isEnabled()) {
throw new Exception("CORO0001DateFromTextBox is not Enabled");
}
return CORO0001DateFromTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CORO0001DateFromTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "CORO0001DateFromTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CORO0001DateFromTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CORO0001DateFromTextBox).perform();
CORO0001DateFromTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_CORO0001DateToTextBox(String expectedValue, long millis) throws Exception {
CORO0001DateToTextBox.clear();
if(expectedValue.trim().length()>0){
CORO0001DateToTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_CORO0001DateToTextBox(Properties properties){
CORO0001DateToTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CORO0001DateToTextBox(Properties properties){
CORO0001DateToTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_CORO0001DateToTextBox(){
return CORO0001DateToTextBox.getAttribute("value");
}

public void assertText_CORO0001DateToTextBox(String expectedValue){
Assert.assertEquals(expectedValue, CORO0001DateToTextBox.getText());
}

public boolean verifyText_CORO0001DateToTextBox(String expectedValue){
if(CORO0001DateToTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CORO0001DateToTextBox(String attributeName, String expectedValue){
if(CORO0001DateToTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CORO0001DateToTextBox(WebDriver driver, Properties properties){
if (getElement_CORO0001DateToTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "CORO0001DateToTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CORO0001DateToTextBox(driver, properties)==null) return null;
}
CORO0001DateToTextBox.isDisplayed();
return CORO0001DateToTextBox;
}

public WebElement verifyEnabled_CORO0001DateToTextBox(Properties properties) throws Exception {
try{
CORO0001DateToTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CORO0001DateToTextBox.isEnabled()) {
throw new Exception("CORO0001DateToTextBox is not Enabled");
}
return CORO0001DateToTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CORO0001DateToTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "CORO0001DateToTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CORO0001DateToTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CORO0001DateToTextBox).perform();
CORO0001DateToTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CORO0002Link(Properties properties){
CORO0002Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CORO0002Link_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CORO0002Link).click(CORO0002Link).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CORO0002Link_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CORO0002Link);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_CORO0002Link(){
return CORO0002Link.getText();
}

public void assertText_CORO0002Link(String expectedValue){
Assert.assertEquals(expectedValue, CORO0002Link.getText());
}

public boolean verifyText_CORO0002Link(String expectedValue){
if(CORO0002Link.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CORO0002Link(String attributeName, String expectedValue){
if(CORO0002Link.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CORO0002Link(WebDriver driver, Properties properties){
if (getElement_CORO0002Link(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "CORO0002Link");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CORO0002Link(driver, properties)==null) return null;
}
CORO0002Link.isDisplayed();
return CORO0002Link;
}

public WebElement verifyEnabled_CORO0002Link(Properties properties) throws Exception {
try{
CORO0002Link.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CORO0002Link.isEnabled()) {
throw new Exception("CORO0002Link is not Enabled");
}
return CORO0002Link;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CORO0002Link(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "CORO0002Link");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CORO0002Link(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CORO0002Link).perform();
CORO0002Link.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_CORO0002AvailableSchoolTextBox(String expectedValue, long millis) throws Exception {
CORO0002AvailableSchoolTextBox.clear();
if(expectedValue.trim().length()>0){
CORO0002AvailableSchoolTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_CORO0002AvailableSchoolTextBox(Properties properties){
CORO0002AvailableSchoolTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CORO0002AvailableSchoolTextBox(Properties properties){
CORO0002AvailableSchoolTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_CORO0002AvailableSchoolTextBox(){
return CORO0002AvailableSchoolTextBox.getAttribute("value");
}

public void assertText_CORO0002AvailableSchoolTextBox(String expectedValue){
Assert.assertEquals(expectedValue, CORO0002AvailableSchoolTextBox.getText());
}

public boolean verifyText_CORO0002AvailableSchoolTextBox(String expectedValue){
if(CORO0002AvailableSchoolTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CORO0002AvailableSchoolTextBox(String attributeName, String expectedValue){
if(CORO0002AvailableSchoolTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CORO0002AvailableSchoolTextBox(WebDriver driver, Properties properties){
if (getElement_CORO0002AvailableSchoolTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "CORO0002AvailableSchoolTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CORO0002AvailableSchoolTextBox(driver, properties)==null) return null;
}
CORO0002AvailableSchoolTextBox.isDisplayed();
return CORO0002AvailableSchoolTextBox;
}

public WebElement verifyEnabled_CORO0002AvailableSchoolTextBox(Properties properties) throws Exception {
try{
CORO0002AvailableSchoolTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CORO0002AvailableSchoolTextBox.isEnabled()) {
throw new Exception("CORO0002AvailableSchoolTextBox is not Enabled");
}
return CORO0002AvailableSchoolTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CORO0002AvailableSchoolTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "CORO0002AvailableSchoolTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CORO0002AvailableSchoolTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CORO0002AvailableSchoolTextBox).perform();
CORO0002AvailableSchoolTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CORO0002AvailableSchoolList(String attributeName, String expectedValue){
if(CORO0002AvailableSchoolList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CORO0002AvailableSchoolList(WebDriver driver, Properties properties){
if (getElement_CORO0002AvailableSchoolList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "CORO0002AvailableSchoolList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CORO0002AvailableSchoolList(driver, properties)==null) return null;
}
CORO0002AvailableSchoolList.isDisplayed();
return CORO0002AvailableSchoolList;
}

public WebElement verifyEnabled_CORO0002AvailableSchoolList(Properties properties) throws Exception {
try{
CORO0002AvailableSchoolList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CORO0002AvailableSchoolList.isEnabled()) {
throw new Exception("CORO0002AvailableSchoolList is not Enabled");
}
return CORO0002AvailableSchoolList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CORO0002AvailableSchoolList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "CORO0002AvailableSchoolList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_CORO0002AvailableSchoolList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = CORO0002AvailableSchoolList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_CORO0002AvailableSchoolList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = CORO0002AvailableSchoolList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_CORO0002SelectedSchoolTextBox(String expectedValue, long millis) throws Exception {
CORO0002SelectedSchoolTextBox.clear();
if(expectedValue.trim().length()>0){
CORO0002SelectedSchoolTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_CORO0002SelectedSchoolTextBox(Properties properties){
CORO0002SelectedSchoolTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CORO0002SelectedSchoolTextBox(Properties properties){
CORO0002SelectedSchoolTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_CORO0002SelectedSchoolTextBox(){
return CORO0002SelectedSchoolTextBox.getAttribute("value");
}

public void assertText_CORO0002SelectedSchoolTextBox(String expectedValue){
Assert.assertEquals(expectedValue, CORO0002SelectedSchoolTextBox.getText());
}

public boolean verifyText_CORO0002SelectedSchoolTextBox(String expectedValue){
if(CORO0002SelectedSchoolTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CORO0002SelectedSchoolTextBox(String attributeName, String expectedValue){
if(CORO0002SelectedSchoolTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CORO0002SelectedSchoolTextBox(WebDriver driver, Properties properties){
if (getElement_CORO0002SelectedSchoolTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "CORO0002SelectedSchoolTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CORO0002SelectedSchoolTextBox(driver, properties)==null) return null;
}
CORO0002SelectedSchoolTextBox.isDisplayed();
return CORO0002SelectedSchoolTextBox;
}

public WebElement verifyEnabled_CORO0002SelectedSchoolTextBox(Properties properties) throws Exception {
try{
CORO0002SelectedSchoolTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CORO0002SelectedSchoolTextBox.isEnabled()) {
throw new Exception("CORO0002SelectedSchoolTextBox is not Enabled");
}
return CORO0002SelectedSchoolTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CORO0002SelectedSchoolTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "CORO0002SelectedSchoolTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CORO0002SelectedSchoolTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CORO0002SelectedSchoolTextBox).perform();
CORO0002SelectedSchoolTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CORO0002SelectAllSchoolButton(Properties properties){
CORO0002SelectAllSchoolButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CORO0002SelectAllSchoolButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CORO0002SelectAllSchoolButton).click(CORO0002SelectAllSchoolButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CORO0002SelectAllSchoolButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CORO0002SelectAllSchoolButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CORO0002SelectAllSchoolButton(String attributeName, String expectedValue){
if(CORO0002SelectAllSchoolButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CORO0002SelectAllSchoolButton(WebDriver driver, Properties properties){
if (getElement_CORO0002SelectAllSchoolButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "CORO0002SelectAllSchoolButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CORO0002SelectAllSchoolButton(driver, properties)==null) return null;
}
CORO0002SelectAllSchoolButton.isDisplayed();
return CORO0002SelectAllSchoolButton;
}

public WebElement verifyEnabled_CORO0002SelectAllSchoolButton(Properties properties) throws Exception {
try{
CORO0002SelectAllSchoolButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CORO0002SelectAllSchoolButton.isEnabled()) {
throw new Exception("CORO0002SelectAllSchoolButton is not Enabled");
}
return CORO0002SelectAllSchoolButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CORO0002SelectAllSchoolButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "CORO0002SelectAllSchoolButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_CORO0002SelectSchoolList(String attributeName, String expectedValue){
if(CORO0002SelectSchoolList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CORO0002SelectSchoolList(WebDriver driver, Properties properties){
if (getElement_CORO0002SelectSchoolList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "CORO0002SelectSchoolList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CORO0002SelectSchoolList(driver, properties)==null) return null;
}
CORO0002SelectSchoolList.isDisplayed();
return CORO0002SelectSchoolList;
}

public WebElement verifyEnabled_CORO0002SelectSchoolList(Properties properties) throws Exception {
try{
CORO0002SelectSchoolList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CORO0002SelectSchoolList.isEnabled()) {
throw new Exception("CORO0002SelectSchoolList is not Enabled");
}
return CORO0002SelectSchoolList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CORO0002SelectSchoolList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "CORO0002SelectSchoolList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_CORO0002SelectSchoolList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = CORO0002SelectSchoolList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_CORO0002SelectSchoolList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = CORO0002SelectSchoolList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CORO0002SelectSchoolButton(Properties properties){
CORO0002SelectSchoolButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CORO0002SelectSchoolButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CORO0002SelectSchoolButton).click(CORO0002SelectSchoolButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CORO0002SelectSchoolButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CORO0002SelectSchoolButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CORO0002SelectSchoolButton(String attributeName, String expectedValue){
if(CORO0002SelectSchoolButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CORO0002SelectSchoolButton(WebDriver driver, Properties properties){
if (getElement_CORO0002SelectSchoolButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "CORO0002SelectSchoolButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CORO0002SelectSchoolButton(driver, properties)==null) return null;
}
CORO0002SelectSchoolButton.isDisplayed();
return CORO0002SelectSchoolButton;
}

public WebElement verifyEnabled_CORO0002SelectSchoolButton(Properties properties) throws Exception {
try{
CORO0002SelectSchoolButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CORO0002SelectSchoolButton.isEnabled()) {
throw new Exception("CORO0002SelectSchoolButton is not Enabled");
}
return CORO0002SelectSchoolButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CORO0002SelectSchoolButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "CORO0002SelectSchoolButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_CORO0002AvailableClientListTextBox(String expectedValue, long millis) throws Exception {
CORO0002AvailableClientListTextBox.clear();
if(expectedValue.trim().length()>0){
CORO0002AvailableClientListTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_CORO0002AvailableClientListTextBox(Properties properties){
CORO0002AvailableClientListTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CORO0002AvailableClientListTextBox(Properties properties){
CORO0002AvailableClientListTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_CORO0002AvailableClientListTextBox(){
return CORO0002AvailableClientListTextBox.getAttribute("value");
}

public void assertText_CORO0002AvailableClientListTextBox(String expectedValue){
Assert.assertEquals(expectedValue, CORO0002AvailableClientListTextBox.getText());
}

public boolean verifyText_CORO0002AvailableClientListTextBox(String expectedValue){
if(CORO0002AvailableClientListTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CORO0002AvailableClientListTextBox(String attributeName, String expectedValue){
if(CORO0002AvailableClientListTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CORO0002AvailableClientListTextBox(WebDriver driver, Properties properties){
if (getElement_CORO0002AvailableClientListTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "CORO0002AvailableClientListTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CORO0002AvailableClientListTextBox(driver, properties)==null) return null;
}
CORO0002AvailableClientListTextBox.isDisplayed();
return CORO0002AvailableClientListTextBox;
}

public WebElement verifyEnabled_CORO0002AvailableClientListTextBox(Properties properties) throws Exception {
try{
CORO0002AvailableClientListTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CORO0002AvailableClientListTextBox.isEnabled()) {
throw new Exception("CORO0002AvailableClientListTextBox is not Enabled");
}
return CORO0002AvailableClientListTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CORO0002AvailableClientListTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "CORO0002AvailableClientListTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CORO0002AvailableClientListTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CORO0002AvailableClientListTextBox).perform();
CORO0002AvailableClientListTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CORO0002AvailableClientListList(String attributeName, String expectedValue){
if(CORO0002AvailableClientListList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CORO0002AvailableClientListList(WebDriver driver, Properties properties){
if (getElement_CORO0002AvailableClientListList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "CORO0002AvailableClientListList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CORO0002AvailableClientListList(driver, properties)==null) return null;
}
CORO0002AvailableClientListList.isDisplayed();
return CORO0002AvailableClientListList;
}

public WebElement verifyEnabled_CORO0002AvailableClientListList(Properties properties) throws Exception {
try{
CORO0002AvailableClientListList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CORO0002AvailableClientListList.isEnabled()) {
throw new Exception("CORO0002AvailableClientListList is not Enabled");
}
return CORO0002AvailableClientListList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CORO0002AvailableClientListList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "CORO0002AvailableClientListList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_CORO0002AvailableClientListList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = CORO0002AvailableClientListList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_CORO0002AvailableClientListList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = CORO0002AvailableClientListList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CORO0002AvailableClientListWebElement(Properties properties){
CORO0002AvailableClientListWebElement.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_CORO0002AvailableClientListWebElement(){
return CORO0002AvailableClientListWebElement.getText();
}

public void assertText_CORO0002AvailableClientListWebElement(String expectedValue){
Assert.assertEquals(expectedValue, CORO0002AvailableClientListWebElement.getText());
}

public boolean verifyText_CORO0002AvailableClientListWebElement(String expectedValue){
if(CORO0002AvailableClientListWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CORO0002AvailableClientListWebElement(String attributeName, String expectedValue){
if(CORO0002AvailableClientListWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CORO0002AvailableClientListWebElement(WebDriver driver, Properties properties){
if (getElement_CORO0002AvailableClientListWebElement(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "CORO0002AvailableClientListWebElement");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CORO0002AvailableClientListWebElement(driver, properties)==null) return null;
}
CORO0002AvailableClientListWebElement.isDisplayed();
return CORO0002AvailableClientListWebElement;
}

public WebElement verifyEnabled_CORO0002AvailableClientListWebElement(Properties properties) throws Exception {
try{
CORO0002AvailableClientListWebElement.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CORO0002AvailableClientListWebElement.isEnabled()) {
throw new Exception("CORO0002AvailableClientListWebElement is not Enabled");
}
return CORO0002AvailableClientListWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CORO0002AvailableClientListWebElement(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "CORO0002AvailableClientListWebElement");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_CORO0002SelectedClientListTextBox(String expectedValue, long millis) throws Exception {
CORO0002SelectedClientListTextBox.clear();
if(expectedValue.trim().length()>0){
CORO0002SelectedClientListTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_CORO0002SelectedClientListTextBox(Properties properties){
CORO0002SelectedClientListTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CORO0002SelectedClientListTextBox(Properties properties){
CORO0002SelectedClientListTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_CORO0002SelectedClientListTextBox(){
return CORO0002SelectedClientListTextBox.getAttribute("value");
}

public void assertText_CORO0002SelectedClientListTextBox(String expectedValue){
Assert.assertEquals(expectedValue, CORO0002SelectedClientListTextBox.getText());
}

public boolean verifyText_CORO0002SelectedClientListTextBox(String expectedValue){
if(CORO0002SelectedClientListTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CORO0002SelectedClientListTextBox(String attributeName, String expectedValue){
if(CORO0002SelectedClientListTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CORO0002SelectedClientListTextBox(WebDriver driver, Properties properties){
if (getElement_CORO0002SelectedClientListTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "CORO0002SelectedClientListTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CORO0002SelectedClientListTextBox(driver, properties)==null) return null;
}
CORO0002SelectedClientListTextBox.isDisplayed();
return CORO0002SelectedClientListTextBox;
}

public WebElement verifyEnabled_CORO0002SelectedClientListTextBox(Properties properties) throws Exception {
try{
CORO0002SelectedClientListTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CORO0002SelectedClientListTextBox.isEnabled()) {
throw new Exception("CORO0002SelectedClientListTextBox is not Enabled");
}
return CORO0002SelectedClientListTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CORO0002SelectedClientListTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "CORO0002SelectedClientListTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CORO0002SelectedClientListTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CORO0002SelectedClientListTextBox).perform();
CORO0002SelectedClientListTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CORO0002SelectAllClientListButton(Properties properties){
CORO0002SelectAllClientListButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CORO0002SelectAllClientListButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CORO0002SelectAllClientListButton).click(CORO0002SelectAllClientListButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CORO0002SelectAllClientListButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CORO0002SelectAllClientListButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CORO0002SelectAllClientListButton(String attributeName, String expectedValue){
if(CORO0002SelectAllClientListButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CORO0002SelectAllClientListButton(WebDriver driver, Properties properties){
if (getElement_CORO0002SelectAllClientListButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "CORO0002SelectAllClientListButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CORO0002SelectAllClientListButton(driver, properties)==null) return null;
}
CORO0002SelectAllClientListButton.isDisplayed();
return CORO0002SelectAllClientListButton;
}

public WebElement verifyEnabled_CORO0002SelectAllClientListButton(Properties properties) throws Exception {
try{
CORO0002SelectAllClientListButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CORO0002SelectAllClientListButton.isEnabled()) {
throw new Exception("CORO0002SelectAllClientListButton is not Enabled");
}
return CORO0002SelectAllClientListButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CORO0002SelectAllClientListButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "CORO0002SelectAllClientListButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_CORO0002SelectClientListList(String attributeName, String expectedValue){
if(CORO0002SelectClientListList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CORO0002SelectClientListList(WebDriver driver, Properties properties){
if (getElement_CORO0002SelectClientListList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "CORO0002SelectClientListList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CORO0002SelectClientListList(driver, properties)==null) return null;
}
CORO0002SelectClientListList.isDisplayed();
return CORO0002SelectClientListList;
}

public WebElement verifyEnabled_CORO0002SelectClientListList(Properties properties) throws Exception {
try{
CORO0002SelectClientListList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CORO0002SelectClientListList.isEnabled()) {
throw new Exception("CORO0002SelectClientListList is not Enabled");
}
return CORO0002SelectClientListList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CORO0002SelectClientListList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "CORO0002SelectClientListList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_CORO0002SelectClientListList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = CORO0002SelectClientListList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_CORO0002SelectClientListList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = CORO0002SelectClientListList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CORO0002SelectClientListButton(Properties properties){
CORO0002SelectClientListButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CORO0002SelectClientListButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CORO0002SelectClientListButton).click(CORO0002SelectClientListButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CORO0002SelectClientListButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CORO0002SelectClientListButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CORO0002SelectClientListButton(String attributeName, String expectedValue){
if(CORO0002SelectClientListButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CORO0002SelectClientListButton(WebDriver driver, Properties properties){
if (getElement_CORO0002SelectClientListButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "CORO0002SelectClientListButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CORO0002SelectClientListButton(driver, properties)==null) return null;
}
CORO0002SelectClientListButton.isDisplayed();
return CORO0002SelectClientListButton;
}

public WebElement verifyEnabled_CORO0002SelectClientListButton(Properties properties) throws Exception {
try{
CORO0002SelectClientListButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CORO0002SelectClientListButton.isEnabled()) {
throw new Exception("CORO0002SelectClientListButton is not Enabled");
}
return CORO0002SelectClientListButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CORO0002SelectClientListButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "CORO0002SelectClientListButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CORO0002DisplayHeaderFooterLabel(Properties properties){
CORO0002DisplayHeaderFooterLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CORO0002DisplayHeaderFooterLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CORO0002DisplayHeaderFooterLabel).click(CORO0002DisplayHeaderFooterLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CORO0002DisplayHeaderFooterLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CORO0002DisplayHeaderFooterLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_CORO0002DisplayHeaderFooterLabel(){
return CORO0002DisplayHeaderFooterLabel.getText();
}

public void assertText_CORO0002DisplayHeaderFooterLabel(String expectedValue){
Assert.assertEquals(expectedValue, CORO0002DisplayHeaderFooterLabel.getText());
}

public boolean verifyText_CORO0002DisplayHeaderFooterLabel(String expectedValue){
if(CORO0002DisplayHeaderFooterLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CORO0002DisplayHeaderFooterLabel(String attributeName, String expectedValue){
if(CORO0002DisplayHeaderFooterLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CORO0002DisplayHeaderFooterLabel(WebDriver driver, Properties properties){
if (getElement_CORO0002DisplayHeaderFooterLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "CORO0002DisplayHeaderFooterLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CORO0002DisplayHeaderFooterLabel(driver, properties)==null) return null;
}
CORO0002DisplayHeaderFooterLabel.isDisplayed();
return CORO0002DisplayHeaderFooterLabel;
}

public WebElement verifyEnabled_CORO0002DisplayHeaderFooterLabel(Properties properties) throws Exception {
try{
CORO0002DisplayHeaderFooterLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CORO0002DisplayHeaderFooterLabel.isEnabled()) {
throw new Exception("CORO0002DisplayHeaderFooterLabel is not Enabled");
}
return CORO0002DisplayHeaderFooterLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CORO0002DisplayHeaderFooterLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "CORO0002DisplayHeaderFooterLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CORO0002DisplayHeaderFooterLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CORO0002DisplayHeaderFooterLabel).perform();
CORO0002DisplayHeaderFooterLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CORO0002DisplayHeaderFooterList(String attributeName, String expectedValue){
if(CORO0002DisplayHeaderFooterList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CORO0002DisplayHeaderFooterList(WebDriver driver, Properties properties){
if (getElement_CORO0002DisplayHeaderFooterList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "CORO0002DisplayHeaderFooterList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CORO0002DisplayHeaderFooterList(driver, properties)==null) return null;
}
CORO0002DisplayHeaderFooterList.isDisplayed();
return CORO0002DisplayHeaderFooterList;
}

public WebElement verifyEnabled_CORO0002DisplayHeaderFooterList(Properties properties) throws Exception {
try{
CORO0002DisplayHeaderFooterList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CORO0002DisplayHeaderFooterList.isEnabled()) {
throw new Exception("CORO0002DisplayHeaderFooterList is not Enabled");
}
return CORO0002DisplayHeaderFooterList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CORO0002DisplayHeaderFooterList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "CORO0002DisplayHeaderFooterList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_CORO0002DisplayHeaderFooterList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = CORO0002DisplayHeaderFooterList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_CORO0002DisplayHeaderFooterList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = CORO0002DisplayHeaderFooterList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CORO0002StudentAddressLabel(Properties properties){
CORO0002StudentAddressLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CORO0002StudentAddressLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CORO0002StudentAddressLabel).click(CORO0002StudentAddressLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CORO0002StudentAddressLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CORO0002StudentAddressLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_CORO0002StudentAddressLabel(){
return CORO0002StudentAddressLabel.getText();
}

public void assertText_CORO0002StudentAddressLabel(String expectedValue){
Assert.assertEquals(expectedValue, CORO0002StudentAddressLabel.getText());
}

public boolean verifyText_CORO0002StudentAddressLabel(String expectedValue){
if(CORO0002StudentAddressLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CORO0002StudentAddressLabel(String attributeName, String expectedValue){
if(CORO0002StudentAddressLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CORO0002StudentAddressLabel(WebDriver driver, Properties properties){
if (getElement_CORO0002StudentAddressLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "CORO0002StudentAddressLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CORO0002StudentAddressLabel(driver, properties)==null) return null;
}
CORO0002StudentAddressLabel.isDisplayed();
return CORO0002StudentAddressLabel;
}

public WebElement verifyEnabled_CORO0002StudentAddressLabel(Properties properties) throws Exception {
try{
CORO0002StudentAddressLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CORO0002StudentAddressLabel.isEnabled()) {
throw new Exception("CORO0002StudentAddressLabel is not Enabled");
}
return CORO0002StudentAddressLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CORO0002StudentAddressLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "CORO0002StudentAddressLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CORO0002StudentAddressLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CORO0002StudentAddressLabel).perform();
CORO0002StudentAddressLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CORO0002StudentAddressList(String attributeName, String expectedValue){
if(CORO0002StudentAddressList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CORO0002StudentAddressList(WebDriver driver, Properties properties){
if (getElement_CORO0002StudentAddressList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "CORO0002StudentAddressList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CORO0002StudentAddressList(driver, properties)==null) return null;
}
CORO0002StudentAddressList.isDisplayed();
return CORO0002StudentAddressList;
}

public WebElement verifyEnabled_CORO0002StudentAddressList(Properties properties) throws Exception {
try{
CORO0002StudentAddressList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CORO0002StudentAddressList.isEnabled()) {
throw new Exception("CORO0002StudentAddressList is not Enabled");
}
return CORO0002StudentAddressList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CORO0002StudentAddressList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "CORO0002StudentAddressList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_CORO0002StudentAddressList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = CORO0002StudentAddressList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_CORO0002StudentAddressList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = CORO0002StudentAddressList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CORO0002InvalidStatusLabel(Properties properties){
CORO0002InvalidStatusLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CORO0002InvalidStatusLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CORO0002InvalidStatusLabel).click(CORO0002InvalidStatusLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CORO0002InvalidStatusLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CORO0002InvalidStatusLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_CORO0002InvalidStatusLabel(){
return CORO0002InvalidStatusLabel.getText();
}

public void assertText_CORO0002InvalidStatusLabel(String expectedValue){
Assert.assertEquals(expectedValue, CORO0002InvalidStatusLabel.getText());
}

public boolean verifyText_CORO0002InvalidStatusLabel(String expectedValue){
if(CORO0002InvalidStatusLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CORO0002InvalidStatusLabel(String attributeName, String expectedValue){
if(CORO0002InvalidStatusLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CORO0002InvalidStatusLabel(WebDriver driver, Properties properties){
if (getElement_CORO0002InvalidStatusLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "CORO0002InvalidStatusLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CORO0002InvalidStatusLabel(driver, properties)==null) return null;
}
CORO0002InvalidStatusLabel.isDisplayed();
return CORO0002InvalidStatusLabel;
}

public WebElement verifyEnabled_CORO0002InvalidStatusLabel(Properties properties) throws Exception {
try{
CORO0002InvalidStatusLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CORO0002InvalidStatusLabel.isEnabled()) {
throw new Exception("CORO0002InvalidStatusLabel is not Enabled");
}
return CORO0002InvalidStatusLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CORO0002InvalidStatusLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "CORO0002InvalidStatusLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CORO0002InvalidStatusLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CORO0002InvalidStatusLabel).perform();
CORO0002InvalidStatusLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CORO0002InvalidStatusList(String attributeName, String expectedValue){
if(CORO0002InvalidStatusList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CORO0002InvalidStatusList(WebDriver driver, Properties properties){
if (getElement_CORO0002InvalidStatusList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "CORO0002InvalidStatusList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CORO0002InvalidStatusList(driver, properties)==null) return null;
}
CORO0002InvalidStatusList.isDisplayed();
return CORO0002InvalidStatusList;
}

public WebElement verifyEnabled_CORO0002InvalidStatusList(Properties properties) throws Exception {
try{
CORO0002InvalidStatusList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CORO0002InvalidStatusList.isEnabled()) {
throw new Exception("CORO0002InvalidStatusList is not Enabled");
}
return CORO0002InvalidStatusList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CORO0002InvalidStatusList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "CORO0002InvalidStatusList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_CORO0002InvalidStatusList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = CORO0002InvalidStatusList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_CORO0002InvalidStatusList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = CORO0002InvalidStatusList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CORO0002ConsentBoxLabel(Properties properties){
CORO0002ConsentBoxLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CORO0002ConsentBoxLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CORO0002ConsentBoxLabel).click(CORO0002ConsentBoxLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CORO0002ConsentBoxLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CORO0002ConsentBoxLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_CORO0002ConsentBoxLabel(){
return CORO0002ConsentBoxLabel.getText();
}

public void assertText_CORO0002ConsentBoxLabel(String expectedValue){
Assert.assertEquals(expectedValue, CORO0002ConsentBoxLabel.getText());
}

public boolean verifyText_CORO0002ConsentBoxLabel(String expectedValue){
if(CORO0002ConsentBoxLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CORO0002ConsentBoxLabel(String attributeName, String expectedValue){
if(CORO0002ConsentBoxLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CORO0002ConsentBoxLabel(WebDriver driver, Properties properties){
if (getElement_CORO0002ConsentBoxLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "CORO0002ConsentBoxLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CORO0002ConsentBoxLabel(driver, properties)==null) return null;
}
CORO0002ConsentBoxLabel.isDisplayed();
return CORO0002ConsentBoxLabel;
}

public WebElement verifyEnabled_CORO0002ConsentBoxLabel(Properties properties) throws Exception {
try{
CORO0002ConsentBoxLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CORO0002ConsentBoxLabel.isEnabled()) {
throw new Exception("CORO0002ConsentBoxLabel is not Enabled");
}
return CORO0002ConsentBoxLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CORO0002ConsentBoxLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "CORO0002ConsentBoxLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CORO0002ConsentBoxLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CORO0002ConsentBoxLabel).perform();
CORO0002ConsentBoxLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CORO0002ConsentBoxList(String attributeName, String expectedValue){
if(CORO0002ConsentBoxList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CORO0002ConsentBoxList(WebDriver driver, Properties properties){
if (getElement_CORO0002ConsentBoxList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "CORO0002ConsentBoxList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CORO0002ConsentBoxList(driver, properties)==null) return null;
}
CORO0002ConsentBoxList.isDisplayed();
return CORO0002ConsentBoxList;
}

public WebElement verifyEnabled_CORO0002ConsentBoxList(Properties properties) throws Exception {
try{
CORO0002ConsentBoxList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CORO0002ConsentBoxList.isEnabled()) {
throw new Exception("CORO0002ConsentBoxList is not Enabled");
}
return CORO0002ConsentBoxList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CORO0002ConsentBoxList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "CORO0002ConsentBoxList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_CORO0002ConsentBoxList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = CORO0002ConsentBoxList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_CORO0002ConsentBoxList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = CORO0002ConsentBoxList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CORO0002IncludeOIIDLabel(Properties properties){
CORO0002IncludeOIIDLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CORO0002IncludeOIIDLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CORO0002IncludeOIIDLabel).click(CORO0002IncludeOIIDLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CORO0002IncludeOIIDLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CORO0002IncludeOIIDLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_CORO0002IncludeOIIDLabel(){
return CORO0002IncludeOIIDLabel.getText();
}

public void assertText_CORO0002IncludeOIIDLabel(String expectedValue){
Assert.assertEquals(expectedValue, CORO0002IncludeOIIDLabel.getText());
}

public boolean verifyText_CORO0002IncludeOIIDLabel(String expectedValue){
if(CORO0002IncludeOIIDLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CORO0002IncludeOIIDLabel(String attributeName, String expectedValue){
if(CORO0002IncludeOIIDLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CORO0002IncludeOIIDLabel(WebDriver driver, Properties properties){
if (getElement_CORO0002IncludeOIIDLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "CORO0002IncludeOIIDLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CORO0002IncludeOIIDLabel(driver, properties)==null) return null;
}
CORO0002IncludeOIIDLabel.isDisplayed();
return CORO0002IncludeOIIDLabel;
}

public WebElement verifyEnabled_CORO0002IncludeOIIDLabel(Properties properties) throws Exception {
try{
CORO0002IncludeOIIDLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CORO0002IncludeOIIDLabel.isEnabled()) {
throw new Exception("CORO0002IncludeOIIDLabel is not Enabled");
}
return CORO0002IncludeOIIDLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CORO0002IncludeOIIDLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "CORO0002IncludeOIIDLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CORO0002IncludeOIIDLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CORO0002IncludeOIIDLabel).perform();
CORO0002IncludeOIIDLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_CORO0002IncludeOIIDList(String attributeName, String expectedValue){
if(CORO0002IncludeOIIDList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CORO0002IncludeOIIDList(WebDriver driver, Properties properties){
if (getElement_CORO0002IncludeOIIDList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "CORO0002IncludeOIIDList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CORO0002IncludeOIIDList(driver, properties)==null) return null;
}
CORO0002IncludeOIIDList.isDisplayed();
return CORO0002IncludeOIIDList;
}

public WebElement verifyEnabled_CORO0002IncludeOIIDList(Properties properties) throws Exception {
try{
CORO0002IncludeOIIDList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CORO0002IncludeOIIDList.isEnabled()) {
throw new Exception("CORO0002IncludeOIIDList is not Enabled");
}
return CORO0002IncludeOIIDList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CORO0002IncludeOIIDList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "CORO0002IncludeOIIDList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_CORO0002IncludeOIIDList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = CORO0002IncludeOIIDList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_CORO0002IncludeOIIDList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = CORO0002IncludeOIIDList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_CORO0002DateFromTextBox(String expectedValue, long millis) throws Exception {
CORO0002DateFromTextBox.clear();
if(expectedValue.trim().length()>0){
CORO0002DateFromTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_CORO0002DateFromTextBox(Properties properties){
CORO0002DateFromTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CORO0002DateFromTextBox(Properties properties){
CORO0002DateFromTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_CORO0002DateFromTextBox(){
return CORO0002DateFromTextBox.getAttribute("value");
}

public void assertText_CORO0002DateFromTextBox(String expectedValue){
Assert.assertEquals(expectedValue, CORO0002DateFromTextBox.getText());
}

public boolean verifyText_CORO0002DateFromTextBox(String expectedValue){
if(CORO0002DateFromTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CORO0002DateFromTextBox(String attributeName, String expectedValue){
if(CORO0002DateFromTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CORO0002DateFromTextBox(WebDriver driver, Properties properties){
if (getElement_CORO0002DateFromTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "CORO0002DateFromTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CORO0002DateFromTextBox(driver, properties)==null) return null;
}
CORO0002DateFromTextBox.isDisplayed();
return CORO0002DateFromTextBox;
}

public WebElement verifyEnabled_CORO0002DateFromTextBox(Properties properties) throws Exception {
try{
CORO0002DateFromTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CORO0002DateFromTextBox.isEnabled()) {
throw new Exception("CORO0002DateFromTextBox is not Enabled");
}
return CORO0002DateFromTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CORO0002DateFromTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "CORO0002DateFromTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CORO0002DateFromTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CORO0002DateFromTextBox).perform();
CORO0002DateFromTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_CORO0002DateToTextBox(String expectedValue, long millis) throws Exception {
CORO0002DateToTextBox.clear();
if(expectedValue.trim().length()>0){
CORO0002DateToTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_CORO0002DateToTextBox(Properties properties){
CORO0002DateToTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CORO0002DateToTextBox(Properties properties){
CORO0002DateToTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_CORO0002DateToTextBox(){
return CORO0002DateToTextBox.getAttribute("value");
}

public void assertText_CORO0002DateToTextBox(String expectedValue){
Assert.assertEquals(expectedValue, CORO0002DateToTextBox.getText());
}

public boolean verifyText_CORO0002DateToTextBox(String expectedValue){
if(CORO0002DateToTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CORO0002DateToTextBox(String attributeName, String expectedValue){
if(CORO0002DateToTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CORO0002DateToTextBox(WebDriver driver, Properties properties){
if (getElement_CORO0002DateToTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(IMM_Reports.PAGE, "CORO0002DateToTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CORO0002DateToTextBox(driver, properties)==null) return null;
}
CORO0002DateToTextBox.isDisplayed();
return CORO0002DateToTextBox;
}

public WebElement verifyEnabled_CORO0002DateToTextBox(Properties properties) throws Exception {
try{
CORO0002DateToTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CORO0002DateToTextBox.isEnabled()) {
throw new Exception("CORO0002DateToTextBox is not Enabled");
}
return CORO0002DateToTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CORO0002DateToTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, IMM_Reports.PAGE, "CORO0002DateToTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CORO0002DateToTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CORO0002DateToTextBox).perform();
CORO0002DateToTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "IMM_Reports [StandardReportsLabel]";
if (verifyPresent_StandardReportsLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [ShowImmReportButton]";
if (verifyPresent_ShowImmReportButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [GenerateReportButton]";
if (verifyPresent_GenerateReportButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [ScheduleReportButton]";
if (verifyPresent_ScheduleReportButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [ResetButton]";
if (verifyPresent_ResetButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [ReturnButton]";
if (verifyPresent_ReturnButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [ReportFiltersLabel]";
if (verifyPresent_ReportFiltersLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [PDFRadioButton]";
if (verifyPresent_PDFRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [ExcelRadioButton]";
if (verifyPresent_ExcelRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [DataRadioButton]";
if (verifyPresent_DataRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [BExcelRadioButton]";
if (verifyPresent_BExcelRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [BExcelDataRadioButton]";
if (verifyPresent_BExcelDataRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [InDeDucExcelRadioButton]";
if (verifyPresent_InDeDucExcelRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [InDeDucExcelDataRadioButton]";
if (verifyPresent_InDeDucExcelDataRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [DateFromTextBox]";
if (verifyPresent_DateFromTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [DateToTextBox]";
if (verifyPresent_DateToTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [AvailableGenderTextBox]";
if (verifyPresent_AvailableGenderTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [SelectedGenderTextBox]";
if (verifyPresent_SelectedGenderTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [SelectAllGenderButton]";
if (verifyPresent_SelectAllGenderButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [GroupbyLabel]";
if (verifyPresent_GroupbyLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [GroupbyList]";
if (verifyPresent_GroupbyList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO10229Link]";
if (verifyPresent_RO10229Link(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO10229OrgTextBox]";
if (verifyPresent_RO10229OrgTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO10229AccNameTextBox]";
if (verifyPresent_RO10229AccNameTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO10229UserIDTextBox]";
if (verifyPresent_RO10229UserIDTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO10229ClientIDTextBox]";
if (verifyPresent_RO10229ClientIDTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO10229AvailableBussTextBox]";
if (verifyPresent_RO10229AvailableBussTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO10229selectedBussTextBox]";
if (verifyPresent_RO10229selectedBussTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO6000Link]";
if (verifyPresent_RO6000Link(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO6000SchoolLabel]";
if (verifyPresent_RO6000SchoolLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO6000SchoolList]";
if (verifyPresent_RO6000SchoolList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO6000GradeLabel]";
if (verifyPresent_RO6000GradeLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO6000GradeList]";
if (verifyPresent_RO6000GradeList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO6000ClassTextBox]";
if (verifyPresent_RO6000ClassTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO6000PreMappingValuesLabel]";
if (verifyPresent_RO6000PreMappingValuesLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO6000PreMappingValuesList]";
if (verifyPresent_RO6000PreMappingValuesList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO6000GenderOutputLabel]";
if (verifyPresent_RO6000GenderOutputLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO6000GenderOutputList]";
if (verifyPresent_RO6000GenderOutputList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO6016Link]";
if (verifyPresent_RO6016Link(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO6016BabyBirthEventLabel]";
if (verifyPresent_RO6016BabyBirthEventLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO6016BabyBirthEventList]";
if (verifyPresent_RO6016BabyBirthEventList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO6016SDLLabel]";
if (verifyPresent_RO6016SDLLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO6016SDLList]";
if (verifyPresent_RO6016SDLList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO6016SchoolLabel]";
if (verifyPresent_RO6016SchoolLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO6016SchoolList]";
if (verifyPresent_RO6016SchoolList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO6016SchoolYearLabel]";
if (verifyPresent_RO6016SchoolYearLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO6016SchoolYearList]";
if (verifyPresent_RO6016SchoolYearList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO6016GradeLabel]";
if (verifyPresent_RO6016GradeLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO6016GradeList]";
if (verifyPresent_RO6016GradeList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO6016HCNLabel]";
if (verifyPresent_RO6016HCNLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO6016HCNList]";
if (verifyPresent_RO6016HCNList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO6016StudentIDLabel]";
if (verifyPresent_RO6016StudentIDLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO6016StudentIDList]";
if (verifyPresent_RO6016StudentIDList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO6016BLink]";
if (verifyPresent_RO6016BLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO6016BWordRadioButton]";
if (verifyPresent_RO6016BWordRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO6016BSchoolLabel]";
if (verifyPresent_RO6016BSchoolLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO6016BSchoolList]";
if (verifyPresent_RO6016BSchoolList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO6016BSchoolYearLabel]";
if (verifyPresent_RO6016BSchoolYearLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO6016BSchoolYearList]";
if (verifyPresent_RO6016BSchoolYearList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO6016BGradeLabel]";
if (verifyPresent_RO6016BGradeLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO6016BGradeList]";
if (verifyPresent_RO6016BGradeList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO6800Link]";
if (verifyPresent_RO6800Link(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO6800ClientIDTextBox]";
if (verifyPresent_RO6800ClientIDTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO6800MassImmsIDTextBox]";
if (verifyPresent_RO6800MassImmsIDTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO6800ResultSetIDTextBox]";
if (verifyPresent_RO6800ResultSetIDTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7002Link]";
if (verifyPresent_RO7002Link(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7002ClientIDTextBox]";
if (verifyPresent_RO7002ClientIDTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7002HCNTextBox]";
if (verifyPresent_RO7002HCNTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7002UserIDTextBox]";
if (verifyPresent_RO7002UserIDTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7002ActionLabel]";
if (verifyPresent_RO7002ActionLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7002ActionList]";
if (verifyPresent_RO7002ActionList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7002AvailableBussTextBox]";
if (verifyPresent_RO7002AvailableBussTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7002selectedBussTextBox]";
if (verifyPresent_RO7002selectedBussTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7010Link]";
if (verifyPresent_RO7010Link(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7010BabyBirthEventLabel]";
if (verifyPresent_RO7010BabyBirthEventLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7010BabyBirthEventList]";
if (verifyPresent_RO7010BabyBirthEventList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7010SDLLabel]";
if (verifyPresent_RO7010SDLLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7010SDLList]";
if (verifyPresent_RO7010SDLList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7010FromDateTextBox]";
if (verifyPresent_RO7010FromDateTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7010ToDateTextBox]";
if (verifyPresent_RO7010ToDateTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7012Link]";
if (verifyPresent_RO7012Link(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7012SchoolLabel]";
if (verifyPresent_RO7012SchoolLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7012SchoolList]";
if (verifyPresent_RO7012SchoolList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7012BirthYearFromTextBox]";
if (verifyPresent_RO7012BirthYearFromTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7012BirthYearToTextBox]";
if (verifyPresent_RO7012BirthYearToTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7014Link]";
if (verifyPresent_RO7014Link(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7015BLink]";
if (verifyPresent_RO7015BLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7015BSchoolLabel]";
if (verifyPresent_RO7015BSchoolLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7015BSchoolList]";
if (verifyPresent_RO7015BSchoolList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7020BLink]";
if (verifyPresent_RO7020BLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7020BAtRiskDateTextBox]";
if (verifyPresent_RO7020BAtRiskDateTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7020BSchoolLabel]";
if (verifyPresent_RO7020BSchoolLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7020BSchoolList]";
if (verifyPresent_RO7020BSchoolList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7020BGradeLabel]";
if (verifyPresent_RO7020BGradeLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7020BGradeList]";
if (verifyPresent_RO7020BGradeList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7020BDiseaseLabel]";
if (verifyPresent_RO7020BDiseaseLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7020BDiseaseList]";
if (verifyPresent_RO7020BDiseaseList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7020BAntigenLabel]";
if (verifyPresent_RO7020BAntigenLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7020BAntigenList]";
if (verifyPresent_RO7020BAntigenList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7020BUptodateLabel]";
if (verifyPresent_RO7020BUptodateLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7020BUptodateList]";
if (verifyPresent_RO7020BUptodateList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7030Link]";
if (verifyPresent_RO7030Link(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7030SchoolLabel]";
if (verifyPresent_RO7030SchoolLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7030SchoolList]";
if (verifyPresent_RO7030SchoolList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7030GradeLabel]";
if (verifyPresent_RO7030GradeLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7030GradeList]";
if (verifyPresent_RO7030GradeList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7030AvailableDiseaseTextBox]";
if (verifyPresent_RO7030AvailableDiseaseTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7030SelectedDiseaseTextBox]";
if (verifyPresent_RO7030SelectedDiseaseTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7030SelectAllDiseaseButton]";
if (verifyPresent_RO7030SelectAllDiseaseButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7030GroupbyList]";
if (verifyPresent_RO7030GroupbyList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7030NotCompliantLabel]";
if (verifyPresent_RO7030NotCompliantLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7030NotCompliantList]";
if (verifyPresent_RO7030NotCompliantList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7030BLink]";
if (verifyPresent_RO7030BLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7030BAvailableSchoolTextBox]";
if (verifyPresent_RO7030BAvailableSchoolTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7030BSelectedSchoolTextBox]";
if (verifyPresent_RO7030BSelectedSchoolTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7030BSelectAllSchoolButton]";
if (verifyPresent_RO7030BSelectAllSchoolButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7030BSelectSchoolList]";
if (verifyPresent_RO7030BSelectSchoolList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7030BSelectSchoolButton]";
if (verifyPresent_RO7030BSelectSchoolButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7030BGradeLabel]";
if (verifyPresent_RO7030BGradeLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7030BGradeList]";
if (verifyPresent_RO7030BGradeList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7030BAvailableDiseaseTextBox]";
if (verifyPresent_RO7030BAvailableDiseaseTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7030BSelectedDiseaseTextBox]";
if (verifyPresent_RO7030BSelectedDiseaseTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7030BSelectAllDiseaseButton]";
if (verifyPresent_RO7030BSelectAllDiseaseButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7030BGroupbyList]";
if (verifyPresent_RO7030BGroupbyList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7030BNotCompliantLabel]";
if (verifyPresent_RO7030BNotCompliantLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7030BNotCompliantList]";
if (verifyPresent_RO7030BNotCompliantList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7030BShowClientListLabel]";
if (verifyPresent_RO7030BShowClientListLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7030BShowClientListList]";
if (verifyPresent_RO7030BShowClientListList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7040Link]";
if (verifyPresent_RO7040Link(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7040SchoolLabel]";
if (verifyPresent_RO7040SchoolLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7040SchoolList]";
if (verifyPresent_RO7040SchoolList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7040SchoolYearLabel]";
if (verifyPresent_RO7040SchoolYearLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7040SchoolYearList]";
if (verifyPresent_RO7040SchoolYearList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7040GradeLabel]";
if (verifyPresent_RO7040GradeLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7040GradeList]";
if (verifyPresent_RO7040GradeList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7040DiseaseLabel]";
if (verifyPresent_RO7040DiseaseLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7040DiseaseList]";
if (verifyPresent_RO7040DiseaseList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7040AvailableAntigenTextBox]";
if (verifyPresent_RO7040AvailableAntigenTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7040SelectedAntigenTextBox]";
if (verifyPresent_RO7040SelectedAntigenTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7040SelectAllAntigenButton]";
if (verifyPresent_RO7040SelectAllAntigenButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7040IncludeInvalidLabel]";
if (verifyPresent_RO7040IncludeInvalidLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7040IncludeInvalidList]";
if (verifyPresent_RO7040IncludeInvalidList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7040ExcludeDoseAfterTextBox]";
if (verifyPresent_RO7040ExcludeDoseAfterTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7040GroupbyList]";
if (verifyPresent_RO7040GroupbyList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7040BLink]";
if (verifyPresent_RO7040BLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7040BAvailableSchoolTextBox]";
if (verifyPresent_RO7040BAvailableSchoolTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7040BSelectedSchoolTextBox]";
if (verifyPresent_RO7040BSelectedSchoolTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7040BSelectAllSchoolButton]";
if (verifyPresent_RO7040BSelectAllSchoolButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7040BSelectSchoolList]";
if (verifyPresent_RO7040BSelectSchoolList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7040BSelectSchoolButton]";
if (verifyPresent_RO7040BSelectSchoolButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7040BSchoolYearLabel]";
if (verifyPresent_RO7040BSchoolYearLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7040BSchoolYearList]";
if (verifyPresent_RO7040BSchoolYearList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7040BGradeLabel]";
if (verifyPresent_RO7040BGradeLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7040BGradeList]";
if (verifyPresent_RO7040BGradeList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7040BDiseaseLabel]";
if (verifyPresent_RO7040BDiseaseLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7040BDiseaseList]";
if (verifyPresent_RO7040BDiseaseList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7040BAvailableAntigenTextBox]";
if (verifyPresent_RO7040BAvailableAntigenTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7040BSelectedAntigenTextBox]";
if (verifyPresent_RO7040BSelectedAntigenTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7040BSelectAllAntigenButton]";
if (verifyPresent_RO7040BSelectAllAntigenButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7040BIncludeInvalidLabel]";
if (verifyPresent_RO7040BIncludeInvalidLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7040BIncludeInvalidList]";
if (verifyPresent_RO7040BIncludeInvalidList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7040BExcludeDoseAfterTextBox]";
if (verifyPresent_RO7040BExcludeDoseAfterTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7040BGroupbyList]";
if (verifyPresent_RO7040BGroupbyList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7040BShowClientListLabel]";
if (verifyPresent_RO7040BShowClientListLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7040BShowClientListList]";
if (verifyPresent_RO7040BShowClientListList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7070Link]";
if (verifyPresent_RO7070Link(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7070ClientIDTextBox]";
if (verifyPresent_RO7070ClientIDTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7070ResultSetIDTextBox]";
if (verifyPresent_RO7070ResultSetIDTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7070MIEIDTextBox]";
if (verifyPresent_RO7070MIEIDTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7070HCNOrOIIDLabel]";
if (verifyPresent_RO7070HCNOrOIIDLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7070HCNOrOIIDList]";
if (verifyPresent_RO7070HCNOrOIIDList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7070IncludeContraLabel]";
if (verifyPresent_RO7070IncludeContraLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7070IncludeContraList]";
if (verifyPresent_RO7070IncludeContraList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7070FLink]";
if (verifyPresent_RO7070FLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7090Link]";
if (verifyPresent_RO7090Link(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7090DateAdminFromTextBox]";
if (verifyPresent_RO7090DateAdminFromTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7090DateAdminToTextBox]";
if (verifyPresent_RO7090DateAdminToTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7090AvailableAgentTextBox]";
if (verifyPresent_RO7090AvailableAgentTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7090SelectedAgentTextBox]";
if (verifyPresent_RO7090SelectedAgentTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7090SelectAllAgentButton]";
if (verifyPresent_RO7090SelectAllAgentButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7090LocationTypeLabel]";
if (verifyPresent_RO7090LocationTypeLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7090LocationTypeList]";
if (verifyPresent_RO7090LocationTypeList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7090DOBFromTextBox]";
if (verifyPresent_RO7090DOBFromTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7090DOBToTextBox]";
if (verifyPresent_RO7090DOBToTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7090BLink]";
if (verifyPresent_RO7090BLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7090BDateAdminFromTextBox]";
if (verifyPresent_RO7090BDateAdminFromTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7090BDateAdminToTextBox]";
if (verifyPresent_RO7090BDateAdminToTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7090BSDLTextBox]";
if (verifyPresent_RO7090BSDLTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7090BSDLLabel]";
if (verifyPresent_RO7090BSDLLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7090BAvailableAgentTextBox]";
if (verifyPresent_RO7090BAvailableAgentTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7090BSelectedAgentTextBox]";
if (verifyPresent_RO7090BSelectedAgentTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7090BSelectAllAgentButton]";
if (verifyPresent_RO7090BSelectAllAgentButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7110Link]";
if (verifyPresent_RO7110Link(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7110LocationLabel]";
if (verifyPresent_RO7110LocationLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7110LocationList]";
if (verifyPresent_RO7110LocationList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7110StatusLabel]";
if (verifyPresent_RO7110StatusLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7110StatusList]";
if (verifyPresent_RO7110StatusList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7120Link]";
if (verifyPresent_RO7120Link(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7120EventIDTextBox]";
if (verifyPresent_RO7120EventIDTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7130Link]";
if (verifyPresent_RO7130Link(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7130SchoolLabel]";
if (verifyPresent_RO7130SchoolLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7130SchoolList]";
if (verifyPresent_RO7130SchoolList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7130GradeLabel]";
if (verifyPresent_RO7130GradeLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7130GradeList]";
if (verifyPresent_RO7130GradeList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7130HCNLabel]";
if (verifyPresent_RO7130HCNLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7130HCNList]";
if (verifyPresent_RO7130HCNList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7200Link]";
if (verifyPresent_RO7200Link(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7200ClientIDTextBox]";
if (verifyPresent_RO7200ClientIDTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7300BLink]";
if (verifyPresent_RO7300BLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7300BQueryIDTextBox]";
if (verifyPresent_RO7300BQueryIDTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7300BForecastQueryClientLabel]";
if (verifyPresent_RO7300BForecastQueryClientLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7300BForecastQueryClientList]";
if (verifyPresent_RO7300BForecastQueryClientList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7300BHCNLabel]";
if (verifyPresent_RO7300BHCNLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7300BHCNList]";
if (verifyPresent_RO7300BHCNList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7300BClientIDOIIDLabel]";
if (verifyPresent_RO7300BClientIDOIIDLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7300BClientIDOIIDList]";
if (verifyPresent_RO7300BClientIDOIIDList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7300BGradeClassLabel]";
if (verifyPresent_RO7300BGradeClassLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7300BGradeClassList]";
if (verifyPresent_RO7300BGradeClassList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7300BPhoneLabel]";
if (verifyPresent_RO7300BPhoneLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7300BPhoneList]";
if (verifyPresent_RO7300BPhoneList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7300BAddressLabel]";
if (verifyPresent_RO7300BAddressLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7300BAddressList]";
if (verifyPresent_RO7300BAddressList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7300BParentInfoLabel]";
if (verifyPresent_RO7300BParentInfoLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7300BParentInfoList]";
if (verifyPresent_RO7300BParentInfoList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7300BDiseaseLabel]";
if (verifyPresent_RO7300BDiseaseLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7300BDiseaseList]";
if (verifyPresent_RO7300BDiseaseList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7300BHistoryLabel]";
if (verifyPresent_RO7300BHistoryLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7300BHistoryList]";
if (verifyPresent_RO7300BHistoryList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7301Link]";
if (verifyPresent_RO7301Link(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7301QueryIDTextBox]";
if (verifyPresent_RO7301QueryIDTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7301ForecastQueryClientLabel]";
if (verifyPresent_RO7301ForecastQueryClientLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7301ForecastQueryClientList]";
if (verifyPresent_RO7301ForecastQueryClientList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7301DiseaseLabel]";
if (verifyPresent_RO7301DiseaseLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7301DiseaseList]";
if (verifyPresent_RO7301DiseaseList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7400Link]";
if (verifyPresent_RO7400Link(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7400AvailableSchoolTextBox]";
if (verifyPresent_RO7400AvailableSchoolTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7400SelectedSchoolTextBox]";
if (verifyPresent_RO7400SelectedSchoolTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7400SelectAllSchoolButton]";
if (verifyPresent_RO7400SelectAllSchoolButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7400SelectSchoolList]";
if (verifyPresent_RO7400SelectSchoolList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7400SelectSchoolButton]";
if (verifyPresent_RO7400SelectSchoolButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7400SortOrderLabel]";
if (verifyPresent_RO7400SortOrderLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7400SortOrderList]";
if (verifyPresent_RO7400SortOrderList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7400ClientIDLabel]";
if (verifyPresent_RO7400ClientIDLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7400ClientIDList]";
if (verifyPresent_RO7400ClientIDList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7400AgeLabel]";
if (verifyPresent_RO7400AgeLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7400AgeList]";
if (verifyPresent_RO7400AgeList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7400DiseaseLabel]";
if (verifyPresent_RO7400DiseaseLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7400DiseaseList]";
if (verifyPresent_RO7400DiseaseList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7400PhoneLabel]";
if (verifyPresent_RO7400PhoneLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7400PhoneList]";
if (verifyPresent_RO7400PhoneList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7400GuardianInfoLabel]";
if (verifyPresent_RO7400GuardianInfoLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7400GuardianInfoList]";
if (verifyPresent_RO7400GuardianInfoList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [RO7450Link]";
if (verifyPresent_RO7450Link(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [CORO0001Link]";
if (verifyPresent_CORO0001Link(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [CORO0001AvailableSchoolTextBox]";
if (verifyPresent_CORO0001AvailableSchoolTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [CORO0001AvailableSchoolList]";
if (verifyPresent_CORO0001AvailableSchoolList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [CORO0001SelectedSchoolTextBox]";
if (verifyPresent_CORO0001SelectedSchoolTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [CORO0001SelectAllSchoolButton]";
if (verifyPresent_CORO0001SelectAllSchoolButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [CORO0001SelectSchoolList]";
if (verifyPresent_CORO0001SelectSchoolList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [CORO0001SelectSchoolButton]";
if (verifyPresent_CORO0001SelectSchoolButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [CORO0001AvailableClientListTextBox]";
if (verifyPresent_CORO0001AvailableClientListTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [CORO0001AvailableClientListList]";
if (verifyPresent_CORO0001AvailableClientListList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [CORO0001AvailableClientListWebElement]";
if (verifyPresent_CORO0001AvailableClientListWebElement(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [CORO0001SelectedClientListTextBox]";
if (verifyPresent_CORO0001SelectedClientListTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [CORO0001SelectAllClientListButton]";
if (verifyPresent_CORO0001SelectAllClientListButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [CORO0001SelectClientListList]";
if (verifyPresent_CORO0001SelectClientListList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [CORO0001SelectClientListButton]";
if (verifyPresent_CORO0001SelectClientListButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [CORO0001DisplayHeaderFooterLabel]";
if (verifyPresent_CORO0001DisplayHeaderFooterLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [CORO0001DisplayHeaderFooterList]";
if (verifyPresent_CORO0001DisplayHeaderFooterList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [CORO0001StudentAddressLabel]";
if (verifyPresent_CORO0001StudentAddressLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [CORO0001StudentAddressList]";
if (verifyPresent_CORO0001StudentAddressList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [CORO0001InvalidStatusLabel]";
if (verifyPresent_CORO0001InvalidStatusLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [CORO0001InvalidStatusList]";
if (verifyPresent_CORO0001InvalidStatusList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [CORO0001ConsentBoxLabel]";
if (verifyPresent_CORO0001ConsentBoxLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [CORO0001ConsentBoxList]";
if (verifyPresent_CORO0001ConsentBoxList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [CORO0001IncludeOIIDLabel]";
if (verifyPresent_CORO0001IncludeOIIDLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [CORO0001IncludeOIIDList]";
if (verifyPresent_CORO0001IncludeOIIDList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [CORO0001DateFromTextBox]";
if (verifyPresent_CORO0001DateFromTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [CORO0001DateToTextBox]";
if (verifyPresent_CORO0001DateToTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [CORO0002Link]";
if (verifyPresent_CORO0002Link(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [CORO0002AvailableSchoolTextBox]";
if (verifyPresent_CORO0002AvailableSchoolTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [CORO0002AvailableSchoolList]";
if (verifyPresent_CORO0002AvailableSchoolList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [CORO0002SelectedSchoolTextBox]";
if (verifyPresent_CORO0002SelectedSchoolTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [CORO0002SelectAllSchoolButton]";
if (verifyPresent_CORO0002SelectAllSchoolButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [CORO0002SelectSchoolList]";
if (verifyPresent_CORO0002SelectSchoolList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [CORO0002SelectSchoolButton]";
if (verifyPresent_CORO0002SelectSchoolButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [CORO0002AvailableClientListTextBox]";
if (verifyPresent_CORO0002AvailableClientListTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [CORO0002AvailableClientListList]";
if (verifyPresent_CORO0002AvailableClientListList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [CORO0002AvailableClientListWebElement]";
if (verifyPresent_CORO0002AvailableClientListWebElement(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [CORO0002SelectedClientListTextBox]";
if (verifyPresent_CORO0002SelectedClientListTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [CORO0002SelectAllClientListButton]";
if (verifyPresent_CORO0002SelectAllClientListButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [CORO0002SelectClientListList]";
if (verifyPresent_CORO0002SelectClientListList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [CORO0002SelectClientListButton]";
if (verifyPresent_CORO0002SelectClientListButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [CORO0002DisplayHeaderFooterLabel]";
if (verifyPresent_CORO0002DisplayHeaderFooterLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [CORO0002DisplayHeaderFooterList]";
if (verifyPresent_CORO0002DisplayHeaderFooterList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [CORO0002StudentAddressLabel]";
if (verifyPresent_CORO0002StudentAddressLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [CORO0002StudentAddressList]";
if (verifyPresent_CORO0002StudentAddressList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [CORO0002InvalidStatusLabel]";
if (verifyPresent_CORO0002InvalidStatusLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [CORO0002InvalidStatusList]";
if (verifyPresent_CORO0002InvalidStatusList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [CORO0002ConsentBoxLabel]";
if (verifyPresent_CORO0002ConsentBoxLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [CORO0002ConsentBoxList]";
if (verifyPresent_CORO0002ConsentBoxList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [CORO0002IncludeOIIDLabel]";
if (verifyPresent_CORO0002IncludeOIIDLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [CORO0002IncludeOIIDList]";
if (verifyPresent_CORO0002IncludeOIIDList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [CORO0002DateFromTextBox]";
if (verifyPresent_CORO0002DateFromTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "IMM_Reports [CORO0002DateToTextBox]";
if (verifyPresent_CORO0002DateToTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
