package pageObjects.CCM;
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

public class Investigations extends  pageObjects.BasePage {

public static final String PAGE = "CCM.Investigations";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_CCM.json";

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "InvestigationTitleLink")
private WebElement InvestigationTitleLink;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EditButton")
private WebElement EditButton;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddEditAddressButton")
private WebElement AddEditAddressButton;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "StatusLabel")
private WebElement StatusLabel;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RecordTypeLabel")
private WebElement RecordTypeLabel;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DetailsLabel")
private WebElement DetailsLabel;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "InvestigationOriginTextBox")
private WebElement InvestigationOriginTextBox;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EditInvestigationOriginButton")
private WebElement EditInvestigationOriginButton;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClassificationTextBox")
private WebElement ClassificationTextBox;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EditClassificationButton")
private WebElement EditClassificationButton;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReportedDateTextBox")
private WebElement ReportedDateTextBox;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EditReportedDateButton")
private WebElement EditReportedDateButton;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "StartDateTextBox")
private WebElement StartDateTextBox;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EditStartDateButton")
private WebElement EditStartDateButton;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DateTimeOpenTextBox")
private WebElement DateTimeOpenTextBox;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RiskCategoryTextBox")
private WebElement RiskCategoryTextBox;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EditRiskCategoryButton")
private WebElement EditRiskCategoryButton;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EpisodeDateTypeTextBox")
private WebElement EpisodeDateTypeTextBox;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EditEpisodeDateTypeButton")
private WebElement EditEpisodeDateTypeButton;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EpisodeDateTextBox")
private WebElement EpisodeDateTextBox;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EditEpisodeDateButton")
private WebElement EditEpisodeDateButton;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NewLabResultReviewCheckBox")
private WebElement NewLabResultReviewCheckBox;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EditNewLabResultReviewButton")
private WebElement EditNewLabResultReviewButton;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EndIsolationTextBox")
private WebElement EndIsolationTextBox;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DiseaseGroupTextBox")
private WebElement DiseaseGroupTextBox;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EditDiseaseGroupButton")
private WebElement EditDiseaseGroupButton;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DiseaseTextBox")
private WebElement DiseaseTextBox;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EditDiseaseButton")
private WebElement EditDiseaseButton;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AetiologicAgentTextBox")
private WebElement AetiologicAgentTextBox;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EditAetiologicAgentButton")
private WebElement EditAetiologicAgentButton;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SubtypeTextBox")
private WebElement SubtypeTextBox;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EditSubtypeButton")
private WebElement EditSubtypeButton;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "GroupTextBox")
private WebElement GroupTextBox;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EditGroupButton")
private WebElement EditGroupButton;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "TeamsTextBox")
private WebElement TeamsTextBox;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EditTeamsButton")
private WebElement EditTeamsButton;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "VirtualAssistantLabel")
private WebElement VirtualAssistantLabel;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "VASurveySentCheckBox")
private WebElement VASurveySentCheckBox;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EditVASurveySentButton")
private WebElement EditVASurveySentButton;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "VASurveySentDateTextBox")
private WebElement VASurveySentDateTextBox;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EditVASurveySentDateButton")
private WebElement EditVASurveySentDateButton;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "VASurveyCompletedDateTextBox")
private WebElement VASurveyCompletedDateTextBox;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EditVASurveyCompletedDateButton")
private WebElement EditVASurveyCompletedDateButton;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "VATermsAcceptedCheckBox")
private WebElement VATermsAcceptedCheckBox;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EditVATermsAcceptedButton")
private WebElement EditVATermsAcceptedButton;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "VASurveyPartiallyCompletedCheckBox")
private WebElement VASurveyPartiallyCompletedCheckBox;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "VASurveyPartiallyCompletedDateTextBox")
private WebElement VASurveyPartiallyCompletedDateTextBox;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AbleToSelfIsolateTextBox")
private WebElement AbleToSelfIsolateTextBox;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "FollowUpLabel")
private WebElement FollowUpLabel;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "FollowUpOutcomeTextBox")
private WebElement FollowUpOutcomeTextBox;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EditFollowUpOutcomeButton")
private WebElement EditFollowUpOutcomeButton;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "InterviewCompletedDateTextBox")
private WebElement InterviewCompletedDateTextBox;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EditInterviewCompletedDateButton")
private WebElement EditInterviewCompletedDateButton;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ProvidedIsolationInstructionsCheckBox")
private WebElement ProvidedIsolationInstructionsCheckBox;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EditProvidedIsolationInstructionsButton")
private WebElement EditProvidedIsolationInstructionsButton;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NoContactsCheckBox")
private WebElement NoContactsCheckBox;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EditNoContactsButton")
private WebElement EditNoContactsButton;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClientConsentsCheckBox")
private WebElement ClientConsentsCheckBox;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EditClientConsentsButton")
private WebElement EditClientConsentsButton;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClientRefusedCheckBox")
private WebElement ClientRefusedCheckBox;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EditClientRefusedButton")
private WebElement EditClientRefusedButton;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DispositionTextBox")
private WebElement DispositionTextBox;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EditDispositionButton")
private WebElement EditDispositionButton;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DispositionDateTextBox")
private WebElement DispositionDateTextBox;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EditDispositionDateButton")
private WebElement EditDispositionDateButton;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RelatedObjectsLabel")
private WebElement RelatedObjectsLabel;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "InvestigationOutbreakTextBox")
private WebElement InvestigationOutbreakTextBox;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EditInvestigationOutbreakButton")
private WebElement EditInvestigationOutbreakButton;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LocationTextBox")
private WebElement LocationTextBox;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EditLocationButton")
private WebElement EditLocationButton;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PermanentAddressLabel")
private WebElement PermanentAddressLabel;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DHUTextBox")
private WebElement DHUTextBox;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PermanentAdditionalAddressTextBox")
private WebElement PermanentAdditionalAddressTextBox;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EditPermanentAdditionalAddressButton")
private WebElement EditPermanentAdditionalAddressButton;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PermanentStreetTextBox")
private WebElement PermanentStreetTextBox;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EditPermanentStreetButton")
private WebElement EditPermanentStreetButton;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PermanentProvinceTextBox")
private WebElement PermanentProvinceTextBox;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EditPermanentProvinceButton")
private WebElement EditPermanentProvinceButton;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PermanentCityTextBox")
private WebElement PermanentCityTextBox;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EditPermanentCityButton")
private WebElement EditPermanentCityButton;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PermanentPostalCodeTextBox")
private WebElement PermanentPostalCodeTextBox;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EditPermanentPostalCodeButton")
private WebElement EditPermanentPostalCodeButton;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PermanentCountryTextBox")
private WebElement PermanentCountryTextBox;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EditPermanentCountryButton")
private WebElement EditPermanentCountryButton;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CurrentAddressLabel")
private WebElement CurrentAddressLabel;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RHUTextBox")
private WebElement RHUTextBox;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CurrentAdditionalAddressTextBox")
private WebElement CurrentAdditionalAddressTextBox;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EditCurrentAdditionalAddressButton")
private WebElement EditCurrentAdditionalAddressButton;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CurrentStreetTextBox")
private WebElement CurrentStreetTextBox;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EditCurrentStreetButton")
private WebElement EditCurrentStreetButton;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CurrentProvinceTextBox")
private WebElement CurrentProvinceTextBox;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EditCurrentProvinceButton")
private WebElement EditCurrentProvinceButton;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CurrentCityTextBox")
private WebElement CurrentCityTextBox;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EditCurrentCityButton")
private WebElement EditCurrentCityButton;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CurrentPostalCodeTextBox")
private WebElement CurrentPostalCodeTextBox;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EditCurrentPostalCodeButton")
private WebElement EditCurrentPostalCodeButton;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CurrentCountryTextBox")
private WebElement CurrentCountryTextBox;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EditCurrentCountryButton")
private WebElement EditCurrentCountryButton;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EpidemiologicalInfoLabel")
private WebElement EpidemiologicalInfoLabel;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HadConfirmedExposureCheckBox")
private WebElement HadConfirmedExposureCheckBox;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EditHadConfirmedExposureButton")
private WebElement EditHadConfirmedExposureButton;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "TypeOfExposureTextBox")
private WebElement TypeOfExposureTextBox;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EditTypeOfExposureButton")
private WebElement EditTypeOfExposureButton;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EpidemiologiclinkageTextBox")
private WebElement EpidemiologiclinkageTextBox;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EditEpidemiologiclinkageButton")
private WebElement EditEpidemiologiclinkageButton;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EpidemiologiclinkStatusTextBox")
private WebElement EpidemiologiclinkStatusTextBox;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EditEpidemiologiclinkStatusButton")
private WebElement EditEpidemiologiclinkStatusButton;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RePositiveTextBox")
private WebElement RePositiveTextBox;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EditRePositiveButton")
private WebElement EditRePositiveButton;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RemotePositiveTextBox")
private WebElement RemotePositiveTextBox;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EditRemotePositiveButton")
private WebElement EditRemotePositiveButton;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "InvestigationClosureLabel")
private WebElement InvestigationClosureLabel;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClosedReasonTextBox")
private WebElement ClosedReasonTextBox;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EditClosedReasonButton")
private WebElement EditClosedReasonButton;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClosedReasonOtherTextBox")
private WebElement ClosedReasonOtherTextBox;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EditClosedReasonOtherButton")
private WebElement EditClosedReasonOtherButton;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DateTimeClosedTextBox")
private WebElement DateTimeClosedTextBox;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "InvestigationClosureStatusTextBox")
private WebElement InvestigationClosureStatusTextBox;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EditInvestigationClosureStatusButton")
private WebElement EditInvestigationClosureStatusButton;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "OutcomeTextBox")
private WebElement OutcomeTextBox;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EditOutcomeButton")
private WebElement EditOutcomeButton;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "OutcomeDateTextBox")
private WebElement OutcomeDateTextBox;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EditOutcomeDateButton")
private WebElement EditOutcomeDateButton;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "TypeOfDeathTextBox")
private WebElement TypeOfDeathTextBox;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EditTypeOfDeathButton")
private WebElement EditTypeOfDeathButton;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DateOfDeathTextBox")
private WebElement DateOfDeathTextBox;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EditDateOfDeathButton")
private WebElement EditDateOfDeathButton;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SystemInfoLabel")
private WebElement SystemInfoLabel;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "InvestigationOwnerTextBox")
private WebElement InvestigationOwnerTextBox;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ChangeOwnerButton")
private WebElement ChangeOwnerButton;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ContactNameTextBox")
private WebElement ContactNameTextBox;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EditContactNameButton")
private WebElement EditContactNameButton;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "CreatedByTextBox")
private WebElement CreatedByTextBox;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PriorityTextBox")
private WebElement PriorityTextBox;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EditPriorityButton")
private WebElement EditPriorityButton;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LastModifiedByTextBox")
private WebElement LastModifiedByTextBox;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "WebEmailTextBox")
private WebElement WebEmailTextBox;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EditWebEmailButton")
private WebElement EditWebEmailButton;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "IPHISCaseIDTextBox")
private WebElement IPHISCaseIDTextBox;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EditIPHISCaseIDButton")
private WebElement EditIPHISCaseIDButton;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SubjectTextBox")
private WebElement SubjectTextBox;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EditSubjectButton")
private WebElement EditSubjectButton;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClientNameTextBox")
private WebElement ClientNameTextBox;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EditClientNameButton")
private WebElement EditClientNameButton;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DescriptionTextBox")
private WebElement DescriptionTextBox;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EditDescriptionButton")
private WebElement EditDescriptionButton;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SourceSystemTextBox")
private WebElement SourceSystemTextBox;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EditSourceSystemButton")
private WebElement EditSourceSystemButton;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "VANotesLabel")
private WebElement VANotesLabel;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClinicalNotesLabel")
private WebElement ClinicalNotesLabel;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "LabResultsLabel")
private WebElement LabResultsLabel;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "SymptomsLabel")
private WebElement SymptomsLabel;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "InterventionsLabel")
private WebElement InterventionsLabel;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RiskFactorsLabel")
private WebElement RiskFactorsLabel;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ComplicationsLabel")
private WebElement ComplicationsLabel;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "OpenActivitiesLabel")
private WebElement OpenActivitiesLabel;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ActivityHistoryLabel")
private WebElement ActivityHistoryLabel;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AttachmentsLabel")
private WebElement AttachmentsLabel;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RelatedInvestigationsLabel")
private WebElement RelatedInvestigationsLabel;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "InvestigationHistoryLabel")
private WebElement InvestigationHistoryLabel;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ClientDetailsLink")
private WebElement ClientDetailsLink;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NameLabel")
private WebElement NameLabel;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "NewInfoAvailableWebElement")
private WebElement NewInfoAvailableWebElement;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AliasLabel")
private WebElement AliasLabel;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EmailLabel")
private WebElement EmailLabel;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "EmailTextLink")
private WebElement EmailTextLink;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HomePhoneLabel")
private WebElement HomePhoneLabel;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "DOBLabel")
private WebElement DOBLabel;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "MobileLabel")
private WebElement MobileLabel;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AgeLabel")
private WebElement AgeLabel;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PhoneLabel")
private WebElement PhoneLabel;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "WorkPhoneLabel")
private WebElement WorkPhoneLabel;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "IsHighRiskWebElement")
private WebElement IsHighRiskWebElement;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "PreferredLanguageLabel")
private WebElement PreferredLanguageLabel;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "IsHealthCareWorkerWebElement")
private WebElement IsHealthCareWorkerWebElement;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "IsinCongregateSettingWebElement")
private WebElement IsinCongregateSettingWebElement;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "HCNLabel")
private WebElement HCNLabel;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "VAReportedResultLabel")
private WebElement VAReportedResultLabel;

@SearchWith (inPage = Investigations.PAGE, locatorsFile = ObjectRepositoryJSON, name = "AddressLabel")
private WebElement AddressLabel;

public void click_InvestigationTitleLink(Properties properties){
InvestigationTitleLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_InvestigationTitleLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(InvestigationTitleLink).click(InvestigationTitleLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_InvestigationTitleLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", InvestigationTitleLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_InvestigationTitleLink(){
return InvestigationTitleLink.getText();
}

public void assertText_InvestigationTitleLink(String expectedValue){
Assert.assertEquals(expectedValue, InvestigationTitleLink.getText());
}

public boolean verifyText_InvestigationTitleLink(String expectedValue){
if(InvestigationTitleLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_InvestigationTitleLink(String attributeName, String expectedValue){
if(InvestigationTitleLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_InvestigationTitleLink(WebDriver driver, Properties properties){
if (getElement_InvestigationTitleLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "InvestigationTitleLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_InvestigationTitleLink(driver, properties)==null) return null;
}
InvestigationTitleLink.isDisplayed();
return InvestigationTitleLink;
}

public WebElement verifyEnabled_InvestigationTitleLink(Properties properties) throws Exception {
try{
InvestigationTitleLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!InvestigationTitleLink.isEnabled()) {
throw new Exception("InvestigationTitleLink is not Enabled");
}
return InvestigationTitleLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_InvestigationTitleLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "InvestigationTitleLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_InvestigationTitleLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(InvestigationTitleLink).perform();
InvestigationTitleLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditButton(Properties properties){
EditButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EditButton).click(EditButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EditButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_EditButton(String attributeName, String expectedValue){
if(EditButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EditButton(WebDriver driver, Properties properties){
if (getElement_EditButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "EditButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EditButton(driver, properties)==null) return null;
}
EditButton.isDisplayed();
return EditButton;
}

public WebElement verifyEnabled_EditButton(Properties properties) throws Exception {
try{
EditButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EditButton.isEnabled()) {
throw new Exception("EditButton is not Enabled");
}
return EditButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EditButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "EditButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AddEditAddressButton(Properties properties){
AddEditAddressButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddEditAddressButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddEditAddressButton).click(AddEditAddressButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddEditAddressButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddEditAddressButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_AddEditAddressButton(String attributeName, String expectedValue){
if(AddEditAddressButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddEditAddressButton(WebDriver driver, Properties properties){
if (getElement_AddEditAddressButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "AddEditAddressButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddEditAddressButton(driver, properties)==null) return null;
}
AddEditAddressButton.isDisplayed();
return AddEditAddressButton;
}

public WebElement verifyEnabled_AddEditAddressButton(Properties properties) throws Exception {
try{
AddEditAddressButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddEditAddressButton.isEnabled()) {
throw new Exception("AddEditAddressButton is not Enabled");
}
return AddEditAddressButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddEditAddressButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "AddEditAddressButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_StatusLabel(Properties properties){
StatusLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_StatusLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(StatusLabel).click(StatusLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_StatusLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", StatusLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_StatusLabel(){
return StatusLabel.getText();
}

public void assertText_StatusLabel(String expectedValue){
Assert.assertEquals(expectedValue, StatusLabel.getText());
}

public boolean verifyText_StatusLabel(String expectedValue){
if(StatusLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_StatusLabel(String attributeName, String expectedValue){
if(StatusLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_StatusLabel(WebDriver driver, Properties properties){
if (getElement_StatusLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "StatusLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_StatusLabel(driver, properties)==null) return null;
}
StatusLabel.isDisplayed();
return StatusLabel;
}

public WebElement verifyEnabled_StatusLabel(Properties properties) throws Exception {
try{
StatusLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!StatusLabel.isEnabled()) {
throw new Exception("StatusLabel is not Enabled");
}
return StatusLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_StatusLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "StatusLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_StatusLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(StatusLabel).perform();
StatusLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RecordTypeLabel(Properties properties){
RecordTypeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RecordTypeLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RecordTypeLabel).click(RecordTypeLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RecordTypeLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RecordTypeLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RecordTypeLabel(){
return RecordTypeLabel.getText();
}

public void assertText_RecordTypeLabel(String expectedValue){
Assert.assertEquals(expectedValue, RecordTypeLabel.getText());
}

public boolean verifyText_RecordTypeLabel(String expectedValue){
if(RecordTypeLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RecordTypeLabel(String attributeName, String expectedValue){
if(RecordTypeLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RecordTypeLabel(WebDriver driver, Properties properties){
if (getElement_RecordTypeLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "RecordTypeLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RecordTypeLabel(driver, properties)==null) return null;
}
RecordTypeLabel.isDisplayed();
return RecordTypeLabel;
}

public WebElement verifyEnabled_RecordTypeLabel(Properties properties) throws Exception {
try{
RecordTypeLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RecordTypeLabel.isEnabled()) {
throw new Exception("RecordTypeLabel is not Enabled");
}
return RecordTypeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RecordTypeLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "RecordTypeLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RecordTypeLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RecordTypeLabel).perform();
RecordTypeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DetailsLabel(Properties properties){
DetailsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DetailsLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DetailsLabel).click(DetailsLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DetailsLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DetailsLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_DetailsLabel(){
return DetailsLabel.getText();
}

public void assertText_DetailsLabel(String expectedValue){
Assert.assertEquals(expectedValue, DetailsLabel.getText());
}

public boolean verifyText_DetailsLabel(String expectedValue){
if(DetailsLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DetailsLabel(String attributeName, String expectedValue){
if(DetailsLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DetailsLabel(WebDriver driver, Properties properties){
if (getElement_DetailsLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "DetailsLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DetailsLabel(driver, properties)==null) return null;
}
DetailsLabel.isDisplayed();
return DetailsLabel;
}

public WebElement verifyEnabled_DetailsLabel(Properties properties) throws Exception {
try{
DetailsLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DetailsLabel.isEnabled()) {
throw new Exception("DetailsLabel is not Enabled");
}
return DetailsLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DetailsLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "DetailsLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DetailsLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DetailsLabel).perform();
DetailsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_InvestigationOriginTextBox(String expectedValue, long millis) throws Exception {
InvestigationOriginTextBox.clear();
if(expectedValue.trim().length()>0){
InvestigationOriginTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_InvestigationOriginTextBox(Properties properties){
InvestigationOriginTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_InvestigationOriginTextBox(Properties properties){
InvestigationOriginTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_InvestigationOriginTextBox(){
return InvestigationOriginTextBox.getAttribute("value");
}

public void assertText_InvestigationOriginTextBox(String expectedValue){
Assert.assertEquals(expectedValue, InvestigationOriginTextBox.getText());
}

public boolean verifyText_InvestigationOriginTextBox(String expectedValue){
if(InvestigationOriginTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_InvestigationOriginTextBox(String attributeName, String expectedValue){
if(InvestigationOriginTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_InvestigationOriginTextBox(WebDriver driver, Properties properties){
if (getElement_InvestigationOriginTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "InvestigationOriginTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_InvestigationOriginTextBox(driver, properties)==null) return null;
}
InvestigationOriginTextBox.isDisplayed();
return InvestigationOriginTextBox;
}

public WebElement verifyEnabled_InvestigationOriginTextBox(Properties properties) throws Exception {
try{
InvestigationOriginTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!InvestigationOriginTextBox.isEnabled()) {
throw new Exception("InvestigationOriginTextBox is not Enabled");
}
return InvestigationOriginTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_InvestigationOriginTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "InvestigationOriginTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_InvestigationOriginTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(InvestigationOriginTextBox).perform();
InvestigationOriginTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditInvestigationOriginButton(Properties properties){
EditInvestigationOriginButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditInvestigationOriginButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EditInvestigationOriginButton).click(EditInvestigationOriginButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditInvestigationOriginButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EditInvestigationOriginButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_EditInvestigationOriginButton(String attributeName, String expectedValue){
if(EditInvestigationOriginButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EditInvestigationOriginButton(WebDriver driver, Properties properties){
if (getElement_EditInvestigationOriginButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "EditInvestigationOriginButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EditInvestigationOriginButton(driver, properties)==null) return null;
}
EditInvestigationOriginButton.isDisplayed();
return EditInvestigationOriginButton;
}

public WebElement verifyEnabled_EditInvestigationOriginButton(Properties properties) throws Exception {
try{
EditInvestigationOriginButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EditInvestigationOriginButton.isEnabled()) {
throw new Exception("EditInvestigationOriginButton is not Enabled");
}
return EditInvestigationOriginButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EditInvestigationOriginButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "EditInvestigationOriginButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_ClassificationTextBox(String expectedValue, long millis) throws Exception {
ClassificationTextBox.clear();
if(expectedValue.trim().length()>0){
ClassificationTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ClassificationTextBox(Properties properties){
ClassificationTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClassificationTextBox(Properties properties){
ClassificationTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ClassificationTextBox(){
return ClassificationTextBox.getAttribute("value");
}

public void assertText_ClassificationTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ClassificationTextBox.getText());
}

public boolean verifyText_ClassificationTextBox(String expectedValue){
if(ClassificationTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ClassificationTextBox(String attributeName, String expectedValue){
if(ClassificationTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClassificationTextBox(WebDriver driver, Properties properties){
if (getElement_ClassificationTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "ClassificationTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClassificationTextBox(driver, properties)==null) return null;
}
ClassificationTextBox.isDisplayed();
return ClassificationTextBox;
}

public WebElement verifyEnabled_ClassificationTextBox(Properties properties) throws Exception {
try{
ClassificationTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClassificationTextBox.isEnabled()) {
throw new Exception("ClassificationTextBox is not Enabled");
}
return ClassificationTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClassificationTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "ClassificationTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClassificationTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClassificationTextBox).perform();
ClassificationTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditClassificationButton(Properties properties){
EditClassificationButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditClassificationButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EditClassificationButton).click(EditClassificationButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditClassificationButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EditClassificationButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_EditClassificationButton(String attributeName, String expectedValue){
if(EditClassificationButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EditClassificationButton(WebDriver driver, Properties properties){
if (getElement_EditClassificationButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "EditClassificationButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EditClassificationButton(driver, properties)==null) return null;
}
EditClassificationButton.isDisplayed();
return EditClassificationButton;
}

public WebElement verifyEnabled_EditClassificationButton(Properties properties) throws Exception {
try{
EditClassificationButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EditClassificationButton.isEnabled()) {
throw new Exception("EditClassificationButton is not Enabled");
}
return EditClassificationButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EditClassificationButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "EditClassificationButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_ReportedDateTextBox(String expectedValue, long millis) throws Exception {
ReportedDateTextBox.clear();
if(expectedValue.trim().length()>0){
ReportedDateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ReportedDateTextBox(Properties properties){
ReportedDateTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReportedDateTextBox(Properties properties){
ReportedDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ReportedDateTextBox(){
return ReportedDateTextBox.getAttribute("value");
}

public void assertText_ReportedDateTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ReportedDateTextBox.getText());
}

public boolean verifyText_ReportedDateTextBox(String expectedValue){
if(ReportedDateTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ReportedDateTextBox(String attributeName, String expectedValue){
if(ReportedDateTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReportedDateTextBox(WebDriver driver, Properties properties){
if (getElement_ReportedDateTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "ReportedDateTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ReportedDateTextBox(driver, properties)==null) return null;
}
ReportedDateTextBox.isDisplayed();
return ReportedDateTextBox;
}

public WebElement verifyEnabled_ReportedDateTextBox(Properties properties) throws Exception {
try{
ReportedDateTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ReportedDateTextBox.isEnabled()) {
throw new Exception("ReportedDateTextBox is not Enabled");
}
return ReportedDateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReportedDateTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "ReportedDateTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ReportedDateTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReportedDateTextBox).perform();
ReportedDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditReportedDateButton(Properties properties){
EditReportedDateButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditReportedDateButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EditReportedDateButton).click(EditReportedDateButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditReportedDateButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EditReportedDateButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_EditReportedDateButton(String attributeName, String expectedValue){
if(EditReportedDateButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EditReportedDateButton(WebDriver driver, Properties properties){
if (getElement_EditReportedDateButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "EditReportedDateButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EditReportedDateButton(driver, properties)==null) return null;
}
EditReportedDateButton.isDisplayed();
return EditReportedDateButton;
}

public WebElement verifyEnabled_EditReportedDateButton(Properties properties) throws Exception {
try{
EditReportedDateButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EditReportedDateButton.isEnabled()) {
throw new Exception("EditReportedDateButton is not Enabled");
}
return EditReportedDateButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EditReportedDateButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "EditReportedDateButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_StartDateTextBox(String expectedValue, long millis) throws Exception {
StartDateTextBox.clear();
if(expectedValue.trim().length()>0){
StartDateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_StartDateTextBox(Properties properties){
StartDateTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_StartDateTextBox(Properties properties){
StartDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_StartDateTextBox(){
return StartDateTextBox.getAttribute("value");
}

public void assertText_StartDateTextBox(String expectedValue){
Assert.assertEquals(expectedValue, StartDateTextBox.getText());
}

public boolean verifyText_StartDateTextBox(String expectedValue){
if(StartDateTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_StartDateTextBox(String attributeName, String expectedValue){
if(StartDateTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_StartDateTextBox(WebDriver driver, Properties properties){
if (getElement_StartDateTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "StartDateTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_StartDateTextBox(driver, properties)==null) return null;
}
StartDateTextBox.isDisplayed();
return StartDateTextBox;
}

public WebElement verifyEnabled_StartDateTextBox(Properties properties) throws Exception {
try{
StartDateTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!StartDateTextBox.isEnabled()) {
throw new Exception("StartDateTextBox is not Enabled");
}
return StartDateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_StartDateTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "StartDateTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_StartDateTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(StartDateTextBox).perform();
StartDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditStartDateButton(Properties properties){
EditStartDateButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditStartDateButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EditStartDateButton).click(EditStartDateButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditStartDateButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EditStartDateButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_EditStartDateButton(String attributeName, String expectedValue){
if(EditStartDateButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EditStartDateButton(WebDriver driver, Properties properties){
if (getElement_EditStartDateButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "EditStartDateButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EditStartDateButton(driver, properties)==null) return null;
}
EditStartDateButton.isDisplayed();
return EditStartDateButton;
}

public WebElement verifyEnabled_EditStartDateButton(Properties properties) throws Exception {
try{
EditStartDateButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EditStartDateButton.isEnabled()) {
throw new Exception("EditStartDateButton is not Enabled");
}
return EditStartDateButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EditStartDateButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "EditStartDateButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_DateTimeOpenTextBox(String expectedValue, long millis) throws Exception {
DateTimeOpenTextBox.clear();
if(expectedValue.trim().length()>0){
DateTimeOpenTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_DateTimeOpenTextBox(Properties properties){
DateTimeOpenTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DateTimeOpenTextBox(Properties properties){
DateTimeOpenTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_DateTimeOpenTextBox(){
return DateTimeOpenTextBox.getAttribute("value");
}

public void assertText_DateTimeOpenTextBox(String expectedValue){
Assert.assertEquals(expectedValue, DateTimeOpenTextBox.getText());
}

public boolean verifyText_DateTimeOpenTextBox(String expectedValue){
if(DateTimeOpenTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DateTimeOpenTextBox(String attributeName, String expectedValue){
if(DateTimeOpenTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DateTimeOpenTextBox(WebDriver driver, Properties properties){
if (getElement_DateTimeOpenTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "DateTimeOpenTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DateTimeOpenTextBox(driver, properties)==null) return null;
}
DateTimeOpenTextBox.isDisplayed();
return DateTimeOpenTextBox;
}

public WebElement verifyEnabled_DateTimeOpenTextBox(Properties properties) throws Exception {
try{
DateTimeOpenTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DateTimeOpenTextBox.isEnabled()) {
throw new Exception("DateTimeOpenTextBox is not Enabled");
}
return DateTimeOpenTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DateTimeOpenTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "DateTimeOpenTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DateTimeOpenTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DateTimeOpenTextBox).perform();
DateTimeOpenTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RiskCategoryTextBox(String expectedValue, long millis) throws Exception {
RiskCategoryTextBox.clear();
if(expectedValue.trim().length()>0){
RiskCategoryTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RiskCategoryTextBox(Properties properties){
RiskCategoryTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RiskCategoryTextBox(Properties properties){
RiskCategoryTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RiskCategoryTextBox(){
return RiskCategoryTextBox.getAttribute("value");
}

public void assertText_RiskCategoryTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RiskCategoryTextBox.getText());
}

public boolean verifyText_RiskCategoryTextBox(String expectedValue){
if(RiskCategoryTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RiskCategoryTextBox(String attributeName, String expectedValue){
if(RiskCategoryTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RiskCategoryTextBox(WebDriver driver, Properties properties){
if (getElement_RiskCategoryTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "RiskCategoryTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RiskCategoryTextBox(driver, properties)==null) return null;
}
RiskCategoryTextBox.isDisplayed();
return RiskCategoryTextBox;
}

public WebElement verifyEnabled_RiskCategoryTextBox(Properties properties) throws Exception {
try{
RiskCategoryTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RiskCategoryTextBox.isEnabled()) {
throw new Exception("RiskCategoryTextBox is not Enabled");
}
return RiskCategoryTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RiskCategoryTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "RiskCategoryTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RiskCategoryTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RiskCategoryTextBox).perform();
RiskCategoryTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditRiskCategoryButton(Properties properties){
EditRiskCategoryButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditRiskCategoryButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EditRiskCategoryButton).click(EditRiskCategoryButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditRiskCategoryButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EditRiskCategoryButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_EditRiskCategoryButton(String attributeName, String expectedValue){
if(EditRiskCategoryButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EditRiskCategoryButton(WebDriver driver, Properties properties){
if (getElement_EditRiskCategoryButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "EditRiskCategoryButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EditRiskCategoryButton(driver, properties)==null) return null;
}
EditRiskCategoryButton.isDisplayed();
return EditRiskCategoryButton;
}

public WebElement verifyEnabled_EditRiskCategoryButton(Properties properties) throws Exception {
try{
EditRiskCategoryButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EditRiskCategoryButton.isEnabled()) {
throw new Exception("EditRiskCategoryButton is not Enabled");
}
return EditRiskCategoryButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EditRiskCategoryButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "EditRiskCategoryButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_EpisodeDateTypeTextBox(String expectedValue, long millis) throws Exception {
EpisodeDateTypeTextBox.clear();
if(expectedValue.trim().length()>0){
EpisodeDateTypeTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_EpisodeDateTypeTextBox(Properties properties){
EpisodeDateTypeTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EpisodeDateTypeTextBox(Properties properties){
EpisodeDateTypeTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_EpisodeDateTypeTextBox(){
return EpisodeDateTypeTextBox.getAttribute("value");
}

public void assertText_EpisodeDateTypeTextBox(String expectedValue){
Assert.assertEquals(expectedValue, EpisodeDateTypeTextBox.getText());
}

public boolean verifyText_EpisodeDateTypeTextBox(String expectedValue){
if(EpisodeDateTypeTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_EpisodeDateTypeTextBox(String attributeName, String expectedValue){
if(EpisodeDateTypeTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EpisodeDateTypeTextBox(WebDriver driver, Properties properties){
if (getElement_EpisodeDateTypeTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "EpisodeDateTypeTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EpisodeDateTypeTextBox(driver, properties)==null) return null;
}
EpisodeDateTypeTextBox.isDisplayed();
return EpisodeDateTypeTextBox;
}

public WebElement verifyEnabled_EpisodeDateTypeTextBox(Properties properties) throws Exception {
try{
EpisodeDateTypeTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EpisodeDateTypeTextBox.isEnabled()) {
throw new Exception("EpisodeDateTypeTextBox is not Enabled");
}
return EpisodeDateTypeTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EpisodeDateTypeTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "EpisodeDateTypeTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_EpisodeDateTypeTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EpisodeDateTypeTextBox).perform();
EpisodeDateTypeTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditEpisodeDateTypeButton(Properties properties){
EditEpisodeDateTypeButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditEpisodeDateTypeButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EditEpisodeDateTypeButton).click(EditEpisodeDateTypeButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditEpisodeDateTypeButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EditEpisodeDateTypeButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_EditEpisodeDateTypeButton(String attributeName, String expectedValue){
if(EditEpisodeDateTypeButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EditEpisodeDateTypeButton(WebDriver driver, Properties properties){
if (getElement_EditEpisodeDateTypeButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "EditEpisodeDateTypeButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EditEpisodeDateTypeButton(driver, properties)==null) return null;
}
EditEpisodeDateTypeButton.isDisplayed();
return EditEpisodeDateTypeButton;
}

public WebElement verifyEnabled_EditEpisodeDateTypeButton(Properties properties) throws Exception {
try{
EditEpisodeDateTypeButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EditEpisodeDateTypeButton.isEnabled()) {
throw new Exception("EditEpisodeDateTypeButton is not Enabled");
}
return EditEpisodeDateTypeButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EditEpisodeDateTypeButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "EditEpisodeDateTypeButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_EpisodeDateTextBox(String expectedValue, long millis) throws Exception {
EpisodeDateTextBox.clear();
if(expectedValue.trim().length()>0){
EpisodeDateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_EpisodeDateTextBox(Properties properties){
EpisodeDateTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EpisodeDateTextBox(Properties properties){
EpisodeDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_EpisodeDateTextBox(){
return EpisodeDateTextBox.getAttribute("value");
}

public void assertText_EpisodeDateTextBox(String expectedValue){
Assert.assertEquals(expectedValue, EpisodeDateTextBox.getText());
}

public boolean verifyText_EpisodeDateTextBox(String expectedValue){
if(EpisodeDateTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_EpisodeDateTextBox(String attributeName, String expectedValue){
if(EpisodeDateTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EpisodeDateTextBox(WebDriver driver, Properties properties){
if (getElement_EpisodeDateTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "EpisodeDateTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EpisodeDateTextBox(driver, properties)==null) return null;
}
EpisodeDateTextBox.isDisplayed();
return EpisodeDateTextBox;
}

public WebElement verifyEnabled_EpisodeDateTextBox(Properties properties) throws Exception {
try{
EpisodeDateTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EpisodeDateTextBox.isEnabled()) {
throw new Exception("EpisodeDateTextBox is not Enabled");
}
return EpisodeDateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EpisodeDateTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "EpisodeDateTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_EpisodeDateTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EpisodeDateTextBox).perform();
EpisodeDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditEpisodeDateButton(Properties properties){
EditEpisodeDateButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditEpisodeDateButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EditEpisodeDateButton).click(EditEpisodeDateButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditEpisodeDateButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EditEpisodeDateButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_EditEpisodeDateButton(String attributeName, String expectedValue){
if(EditEpisodeDateButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EditEpisodeDateButton(WebDriver driver, Properties properties){
if (getElement_EditEpisodeDateButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "EditEpisodeDateButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EditEpisodeDateButton(driver, properties)==null) return null;
}
EditEpisodeDateButton.isDisplayed();
return EditEpisodeDateButton;
}

public WebElement verifyEnabled_EditEpisodeDateButton(Properties properties) throws Exception {
try{
EditEpisodeDateButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EditEpisodeDateButton.isEnabled()) {
throw new Exception("EditEpisodeDateButton is not Enabled");
}
return EditEpisodeDateButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EditEpisodeDateButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "EditEpisodeDateButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_NewLabResultReviewCheckBox(String attributeName, String expectedValue){
if(NewLabResultReviewCheckBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NewLabResultReviewCheckBox(WebDriver driver, Properties properties){
if (getElement_NewLabResultReviewCheckBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "NewLabResultReviewCheckBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_NewLabResultReviewCheckBox(driver, properties)==null) return null;
}
NewLabResultReviewCheckBox.isDisplayed();
return NewLabResultReviewCheckBox;
}

public WebElement verifyEnabled_NewLabResultReviewCheckBox(Properties properties) throws Exception {
try{
NewLabResultReviewCheckBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!NewLabResultReviewCheckBox.isEnabled()) {
throw new Exception("NewLabResultReviewCheckBox is not Enabled");
}
return NewLabResultReviewCheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NewLabResultReviewCheckBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "NewLabResultReviewCheckBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_NewLabResultReviewCheckBox(Properties properties){
if(!NewLabResultReviewCheckBox.isSelected()){
NewLabResultReviewCheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public void deSelect_NewLabResultReviewCheckBox(Properties properties){
if(NewLabResultReviewCheckBox.isSelected()){
NewLabResultReviewCheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_NewLabResultReviewCheckBox(){
return NewLabResultReviewCheckBox.isSelected();
}

public void click_EditNewLabResultReviewButton(Properties properties){
EditNewLabResultReviewButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditNewLabResultReviewButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EditNewLabResultReviewButton).click(EditNewLabResultReviewButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditNewLabResultReviewButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EditNewLabResultReviewButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_EditNewLabResultReviewButton(String attributeName, String expectedValue){
if(EditNewLabResultReviewButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EditNewLabResultReviewButton(WebDriver driver, Properties properties){
if (getElement_EditNewLabResultReviewButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "EditNewLabResultReviewButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EditNewLabResultReviewButton(driver, properties)==null) return null;
}
EditNewLabResultReviewButton.isDisplayed();
return EditNewLabResultReviewButton;
}

public WebElement verifyEnabled_EditNewLabResultReviewButton(Properties properties) throws Exception {
try{
EditNewLabResultReviewButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EditNewLabResultReviewButton.isEnabled()) {
throw new Exception("EditNewLabResultReviewButton is not Enabled");
}
return EditNewLabResultReviewButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EditNewLabResultReviewButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "EditNewLabResultReviewButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_EndIsolationTextBox(String expectedValue, long millis) throws Exception {
EndIsolationTextBox.clear();
if(expectedValue.trim().length()>0){
EndIsolationTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_EndIsolationTextBox(Properties properties){
EndIsolationTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EndIsolationTextBox(Properties properties){
EndIsolationTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_EndIsolationTextBox(){
return EndIsolationTextBox.getAttribute("value");
}

public void assertText_EndIsolationTextBox(String expectedValue){
Assert.assertEquals(expectedValue, EndIsolationTextBox.getText());
}

public boolean verifyText_EndIsolationTextBox(String expectedValue){
if(EndIsolationTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_EndIsolationTextBox(String attributeName, String expectedValue){
if(EndIsolationTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EndIsolationTextBox(WebDriver driver, Properties properties){
if (getElement_EndIsolationTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "EndIsolationTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EndIsolationTextBox(driver, properties)==null) return null;
}
EndIsolationTextBox.isDisplayed();
return EndIsolationTextBox;
}

public WebElement verifyEnabled_EndIsolationTextBox(Properties properties) throws Exception {
try{
EndIsolationTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EndIsolationTextBox.isEnabled()) {
throw new Exception("EndIsolationTextBox is not Enabled");
}
return EndIsolationTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EndIsolationTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "EndIsolationTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_EndIsolationTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EndIsolationTextBox).perform();
EndIsolationTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_DiseaseGroupTextBox(String expectedValue, long millis) throws Exception {
DiseaseGroupTextBox.clear();
if(expectedValue.trim().length()>0){
DiseaseGroupTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_DiseaseGroupTextBox(Properties properties){
DiseaseGroupTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DiseaseGroupTextBox(Properties properties){
DiseaseGroupTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_DiseaseGroupTextBox(){
return DiseaseGroupTextBox.getAttribute("value");
}

public void assertText_DiseaseGroupTextBox(String expectedValue){
Assert.assertEquals(expectedValue, DiseaseGroupTextBox.getText());
}

public boolean verifyText_DiseaseGroupTextBox(String expectedValue){
if(DiseaseGroupTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DiseaseGroupTextBox(String attributeName, String expectedValue){
if(DiseaseGroupTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DiseaseGroupTextBox(WebDriver driver, Properties properties){
if (getElement_DiseaseGroupTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "DiseaseGroupTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DiseaseGroupTextBox(driver, properties)==null) return null;
}
DiseaseGroupTextBox.isDisplayed();
return DiseaseGroupTextBox;
}

public WebElement verifyEnabled_DiseaseGroupTextBox(Properties properties) throws Exception {
try{
DiseaseGroupTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DiseaseGroupTextBox.isEnabled()) {
throw new Exception("DiseaseGroupTextBox is not Enabled");
}
return DiseaseGroupTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DiseaseGroupTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "DiseaseGroupTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DiseaseGroupTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DiseaseGroupTextBox).perform();
DiseaseGroupTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditDiseaseGroupButton(Properties properties){
EditDiseaseGroupButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditDiseaseGroupButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EditDiseaseGroupButton).click(EditDiseaseGroupButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditDiseaseGroupButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EditDiseaseGroupButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_EditDiseaseGroupButton(String attributeName, String expectedValue){
if(EditDiseaseGroupButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EditDiseaseGroupButton(WebDriver driver, Properties properties){
if (getElement_EditDiseaseGroupButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "EditDiseaseGroupButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EditDiseaseGroupButton(driver, properties)==null) return null;
}
EditDiseaseGroupButton.isDisplayed();
return EditDiseaseGroupButton;
}

public WebElement verifyEnabled_EditDiseaseGroupButton(Properties properties) throws Exception {
try{
EditDiseaseGroupButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EditDiseaseGroupButton.isEnabled()) {
throw new Exception("EditDiseaseGroupButton is not Enabled");
}
return EditDiseaseGroupButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EditDiseaseGroupButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "EditDiseaseGroupButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_DiseaseTextBox(String expectedValue, long millis) throws Exception {
DiseaseTextBox.clear();
if(expectedValue.trim().length()>0){
DiseaseTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_DiseaseTextBox(Properties properties){
DiseaseTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DiseaseTextBox(Properties properties){
DiseaseTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_DiseaseTextBox(){
return DiseaseTextBox.getAttribute("value");
}

public void assertText_DiseaseTextBox(String expectedValue){
Assert.assertEquals(expectedValue, DiseaseTextBox.getText());
}

public boolean verifyText_DiseaseTextBox(String expectedValue){
if(DiseaseTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DiseaseTextBox(String attributeName, String expectedValue){
if(DiseaseTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DiseaseTextBox(WebDriver driver, Properties properties){
if (getElement_DiseaseTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "DiseaseTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DiseaseTextBox(driver, properties)==null) return null;
}
DiseaseTextBox.isDisplayed();
return DiseaseTextBox;
}

public WebElement verifyEnabled_DiseaseTextBox(Properties properties) throws Exception {
try{
DiseaseTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DiseaseTextBox.isEnabled()) {
throw new Exception("DiseaseTextBox is not Enabled");
}
return DiseaseTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DiseaseTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "DiseaseTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DiseaseTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DiseaseTextBox).perform();
DiseaseTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditDiseaseButton(Properties properties){
EditDiseaseButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditDiseaseButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EditDiseaseButton).click(EditDiseaseButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditDiseaseButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EditDiseaseButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_EditDiseaseButton(String attributeName, String expectedValue){
if(EditDiseaseButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EditDiseaseButton(WebDriver driver, Properties properties){
if (getElement_EditDiseaseButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "EditDiseaseButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EditDiseaseButton(driver, properties)==null) return null;
}
EditDiseaseButton.isDisplayed();
return EditDiseaseButton;
}

public WebElement verifyEnabled_EditDiseaseButton(Properties properties) throws Exception {
try{
EditDiseaseButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EditDiseaseButton.isEnabled()) {
throw new Exception("EditDiseaseButton is not Enabled");
}
return EditDiseaseButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EditDiseaseButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "EditDiseaseButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_AetiologicAgentTextBox(String expectedValue, long millis) throws Exception {
AetiologicAgentTextBox.clear();
if(expectedValue.trim().length()>0){
AetiologicAgentTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_AetiologicAgentTextBox(Properties properties){
AetiologicAgentTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AetiologicAgentTextBox(Properties properties){
AetiologicAgentTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AetiologicAgentTextBox(){
return AetiologicAgentTextBox.getAttribute("value");
}

public void assertText_AetiologicAgentTextBox(String expectedValue){
Assert.assertEquals(expectedValue, AetiologicAgentTextBox.getText());
}

public boolean verifyText_AetiologicAgentTextBox(String expectedValue){
if(AetiologicAgentTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AetiologicAgentTextBox(String attributeName, String expectedValue){
if(AetiologicAgentTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AetiologicAgentTextBox(WebDriver driver, Properties properties){
if (getElement_AetiologicAgentTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "AetiologicAgentTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AetiologicAgentTextBox(driver, properties)==null) return null;
}
AetiologicAgentTextBox.isDisplayed();
return AetiologicAgentTextBox;
}

public WebElement verifyEnabled_AetiologicAgentTextBox(Properties properties) throws Exception {
try{
AetiologicAgentTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AetiologicAgentTextBox.isEnabled()) {
throw new Exception("AetiologicAgentTextBox is not Enabled");
}
return AetiologicAgentTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AetiologicAgentTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "AetiologicAgentTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AetiologicAgentTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AetiologicAgentTextBox).perform();
AetiologicAgentTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditAetiologicAgentButton(Properties properties){
EditAetiologicAgentButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditAetiologicAgentButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EditAetiologicAgentButton).click(EditAetiologicAgentButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditAetiologicAgentButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EditAetiologicAgentButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_EditAetiologicAgentButton(String attributeName, String expectedValue){
if(EditAetiologicAgentButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EditAetiologicAgentButton(WebDriver driver, Properties properties){
if (getElement_EditAetiologicAgentButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "EditAetiologicAgentButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EditAetiologicAgentButton(driver, properties)==null) return null;
}
EditAetiologicAgentButton.isDisplayed();
return EditAetiologicAgentButton;
}

public WebElement verifyEnabled_EditAetiologicAgentButton(Properties properties) throws Exception {
try{
EditAetiologicAgentButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EditAetiologicAgentButton.isEnabled()) {
throw new Exception("EditAetiologicAgentButton is not Enabled");
}
return EditAetiologicAgentButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EditAetiologicAgentButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "EditAetiologicAgentButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_SubtypeTextBox(String expectedValue, long millis) throws Exception {
SubtypeTextBox.clear();
if(expectedValue.trim().length()>0){
SubtypeTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_SubtypeTextBox(Properties properties){
SubtypeTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SubtypeTextBox(Properties properties){
SubtypeTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SubtypeTextBox(){
return SubtypeTextBox.getAttribute("value");
}

public void assertText_SubtypeTextBox(String expectedValue){
Assert.assertEquals(expectedValue, SubtypeTextBox.getText());
}

public boolean verifyText_SubtypeTextBox(String expectedValue){
if(SubtypeTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SubtypeTextBox(String attributeName, String expectedValue){
if(SubtypeTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SubtypeTextBox(WebDriver driver, Properties properties){
if (getElement_SubtypeTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "SubtypeTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SubtypeTextBox(driver, properties)==null) return null;
}
SubtypeTextBox.isDisplayed();
return SubtypeTextBox;
}

public WebElement verifyEnabled_SubtypeTextBox(Properties properties) throws Exception {
try{
SubtypeTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SubtypeTextBox.isEnabled()) {
throw new Exception("SubtypeTextBox is not Enabled");
}
return SubtypeTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SubtypeTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "SubtypeTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SubtypeTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SubtypeTextBox).perform();
SubtypeTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditSubtypeButton(Properties properties){
EditSubtypeButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditSubtypeButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EditSubtypeButton).click(EditSubtypeButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditSubtypeButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EditSubtypeButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_EditSubtypeButton(String attributeName, String expectedValue){
if(EditSubtypeButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EditSubtypeButton(WebDriver driver, Properties properties){
if (getElement_EditSubtypeButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "EditSubtypeButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EditSubtypeButton(driver, properties)==null) return null;
}
EditSubtypeButton.isDisplayed();
return EditSubtypeButton;
}

public WebElement verifyEnabled_EditSubtypeButton(Properties properties) throws Exception {
try{
EditSubtypeButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EditSubtypeButton.isEnabled()) {
throw new Exception("EditSubtypeButton is not Enabled");
}
return EditSubtypeButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EditSubtypeButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "EditSubtypeButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_GroupTextBox(String expectedValue, long millis) throws Exception {
GroupTextBox.clear();
if(expectedValue.trim().length()>0){
GroupTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_GroupTextBox(Properties properties){
GroupTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_GroupTextBox(Properties properties){
GroupTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_GroupTextBox(){
return GroupTextBox.getAttribute("value");
}

public void assertText_GroupTextBox(String expectedValue){
Assert.assertEquals(expectedValue, GroupTextBox.getText());
}

public boolean verifyText_GroupTextBox(String expectedValue){
if(GroupTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_GroupTextBox(String attributeName, String expectedValue){
if(GroupTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_GroupTextBox(WebDriver driver, Properties properties){
if (getElement_GroupTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "GroupTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_GroupTextBox(driver, properties)==null) return null;
}
GroupTextBox.isDisplayed();
return GroupTextBox;
}

public WebElement verifyEnabled_GroupTextBox(Properties properties) throws Exception {
try{
GroupTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!GroupTextBox.isEnabled()) {
throw new Exception("GroupTextBox is not Enabled");
}
return GroupTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_GroupTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "GroupTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_GroupTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(GroupTextBox).perform();
GroupTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditGroupButton(Properties properties){
EditGroupButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditGroupButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EditGroupButton).click(EditGroupButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditGroupButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EditGroupButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_EditGroupButton(String attributeName, String expectedValue){
if(EditGroupButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EditGroupButton(WebDriver driver, Properties properties){
if (getElement_EditGroupButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "EditGroupButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EditGroupButton(driver, properties)==null) return null;
}
EditGroupButton.isDisplayed();
return EditGroupButton;
}

public WebElement verifyEnabled_EditGroupButton(Properties properties) throws Exception {
try{
EditGroupButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EditGroupButton.isEnabled()) {
throw new Exception("EditGroupButton is not Enabled");
}
return EditGroupButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EditGroupButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "EditGroupButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_TeamsTextBox(String expectedValue, long millis) throws Exception {
TeamsTextBox.clear();
if(expectedValue.trim().length()>0){
TeamsTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_TeamsTextBox(Properties properties){
TeamsTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_TeamsTextBox(Properties properties){
TeamsTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_TeamsTextBox(){
return TeamsTextBox.getAttribute("value");
}

public void assertText_TeamsTextBox(String expectedValue){
Assert.assertEquals(expectedValue, TeamsTextBox.getText());
}

public boolean verifyText_TeamsTextBox(String expectedValue){
if(TeamsTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_TeamsTextBox(String attributeName, String expectedValue){
if(TeamsTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_TeamsTextBox(WebDriver driver, Properties properties){
if (getElement_TeamsTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "TeamsTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_TeamsTextBox(driver, properties)==null) return null;
}
TeamsTextBox.isDisplayed();
return TeamsTextBox;
}

public WebElement verifyEnabled_TeamsTextBox(Properties properties) throws Exception {
try{
TeamsTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!TeamsTextBox.isEnabled()) {
throw new Exception("TeamsTextBox is not Enabled");
}
return TeamsTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_TeamsTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "TeamsTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_TeamsTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(TeamsTextBox).perform();
TeamsTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditTeamsButton(Properties properties){
EditTeamsButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditTeamsButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EditTeamsButton).click(EditTeamsButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditTeamsButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EditTeamsButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_EditTeamsButton(String attributeName, String expectedValue){
if(EditTeamsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EditTeamsButton(WebDriver driver, Properties properties){
if (getElement_EditTeamsButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "EditTeamsButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EditTeamsButton(driver, properties)==null) return null;
}
EditTeamsButton.isDisplayed();
return EditTeamsButton;
}

public WebElement verifyEnabled_EditTeamsButton(Properties properties) throws Exception {
try{
EditTeamsButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EditTeamsButton.isEnabled()) {
throw new Exception("EditTeamsButton is not Enabled");
}
return EditTeamsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EditTeamsButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "EditTeamsButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_VirtualAssistantLabel(Properties properties){
VirtualAssistantLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_VirtualAssistantLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(VirtualAssistantLabel).click(VirtualAssistantLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_VirtualAssistantLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", VirtualAssistantLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_VirtualAssistantLabel(){
return VirtualAssistantLabel.getText();
}

public void assertText_VirtualAssistantLabel(String expectedValue){
Assert.assertEquals(expectedValue, VirtualAssistantLabel.getText());
}

public boolean verifyText_VirtualAssistantLabel(String expectedValue){
if(VirtualAssistantLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_VirtualAssistantLabel(String attributeName, String expectedValue){
if(VirtualAssistantLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_VirtualAssistantLabel(WebDriver driver, Properties properties){
if (getElement_VirtualAssistantLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "VirtualAssistantLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_VirtualAssistantLabel(driver, properties)==null) return null;
}
VirtualAssistantLabel.isDisplayed();
return VirtualAssistantLabel;
}

public WebElement verifyEnabled_VirtualAssistantLabel(Properties properties) throws Exception {
try{
VirtualAssistantLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!VirtualAssistantLabel.isEnabled()) {
throw new Exception("VirtualAssistantLabel is not Enabled");
}
return VirtualAssistantLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_VirtualAssistantLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "VirtualAssistantLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_VirtualAssistantLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(VirtualAssistantLabel).perform();
VirtualAssistantLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_VASurveySentCheckBox(String attributeName, String expectedValue){
if(VASurveySentCheckBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_VASurveySentCheckBox(WebDriver driver, Properties properties){
if (getElement_VASurveySentCheckBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "VASurveySentCheckBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_VASurveySentCheckBox(driver, properties)==null) return null;
}
VASurveySentCheckBox.isDisplayed();
return VASurveySentCheckBox;
}

public WebElement verifyEnabled_VASurveySentCheckBox(Properties properties) throws Exception {
try{
VASurveySentCheckBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!VASurveySentCheckBox.isEnabled()) {
throw new Exception("VASurveySentCheckBox is not Enabled");
}
return VASurveySentCheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_VASurveySentCheckBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "VASurveySentCheckBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_VASurveySentCheckBox(Properties properties){
if(!VASurveySentCheckBox.isSelected()){
VASurveySentCheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public void deSelect_VASurveySentCheckBox(Properties properties){
if(VASurveySentCheckBox.isSelected()){
VASurveySentCheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_VASurveySentCheckBox(){
return VASurveySentCheckBox.isSelected();
}

public void click_EditVASurveySentButton(Properties properties){
EditVASurveySentButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditVASurveySentButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EditVASurveySentButton).click(EditVASurveySentButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditVASurveySentButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EditVASurveySentButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_EditVASurveySentButton(String attributeName, String expectedValue){
if(EditVASurveySentButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EditVASurveySentButton(WebDriver driver, Properties properties){
if (getElement_EditVASurveySentButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "EditVASurveySentButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EditVASurveySentButton(driver, properties)==null) return null;
}
EditVASurveySentButton.isDisplayed();
return EditVASurveySentButton;
}

public WebElement verifyEnabled_EditVASurveySentButton(Properties properties) throws Exception {
try{
EditVASurveySentButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EditVASurveySentButton.isEnabled()) {
throw new Exception("EditVASurveySentButton is not Enabled");
}
return EditVASurveySentButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EditVASurveySentButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "EditVASurveySentButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_VASurveySentDateTextBox(String expectedValue, long millis) throws Exception {
VASurveySentDateTextBox.clear();
if(expectedValue.trim().length()>0){
VASurveySentDateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_VASurveySentDateTextBox(Properties properties){
VASurveySentDateTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_VASurveySentDateTextBox(Properties properties){
VASurveySentDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_VASurveySentDateTextBox(){
return VASurveySentDateTextBox.getAttribute("value");
}

public void assertText_VASurveySentDateTextBox(String expectedValue){
Assert.assertEquals(expectedValue, VASurveySentDateTextBox.getText());
}

public boolean verifyText_VASurveySentDateTextBox(String expectedValue){
if(VASurveySentDateTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_VASurveySentDateTextBox(String attributeName, String expectedValue){
if(VASurveySentDateTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_VASurveySentDateTextBox(WebDriver driver, Properties properties){
if (getElement_VASurveySentDateTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "VASurveySentDateTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_VASurveySentDateTextBox(driver, properties)==null) return null;
}
VASurveySentDateTextBox.isDisplayed();
return VASurveySentDateTextBox;
}

public WebElement verifyEnabled_VASurveySentDateTextBox(Properties properties) throws Exception {
try{
VASurveySentDateTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!VASurveySentDateTextBox.isEnabled()) {
throw new Exception("VASurveySentDateTextBox is not Enabled");
}
return VASurveySentDateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_VASurveySentDateTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "VASurveySentDateTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_VASurveySentDateTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(VASurveySentDateTextBox).perform();
VASurveySentDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditVASurveySentDateButton(Properties properties){
EditVASurveySentDateButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditVASurveySentDateButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EditVASurveySentDateButton).click(EditVASurveySentDateButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditVASurveySentDateButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EditVASurveySentDateButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_EditVASurveySentDateButton(String attributeName, String expectedValue){
if(EditVASurveySentDateButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EditVASurveySentDateButton(WebDriver driver, Properties properties){
if (getElement_EditVASurveySentDateButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "EditVASurveySentDateButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EditVASurveySentDateButton(driver, properties)==null) return null;
}
EditVASurveySentDateButton.isDisplayed();
return EditVASurveySentDateButton;
}

public WebElement verifyEnabled_EditVASurveySentDateButton(Properties properties) throws Exception {
try{
EditVASurveySentDateButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EditVASurveySentDateButton.isEnabled()) {
throw new Exception("EditVASurveySentDateButton is not Enabled");
}
return EditVASurveySentDateButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EditVASurveySentDateButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "EditVASurveySentDateButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_VASurveyCompletedDateTextBox(String expectedValue, long millis) throws Exception {
VASurveyCompletedDateTextBox.clear();
if(expectedValue.trim().length()>0){
VASurveyCompletedDateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_VASurveyCompletedDateTextBox(Properties properties){
VASurveyCompletedDateTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_VASurveyCompletedDateTextBox(Properties properties){
VASurveyCompletedDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_VASurveyCompletedDateTextBox(){
return VASurveyCompletedDateTextBox.getAttribute("value");
}

public void assertText_VASurveyCompletedDateTextBox(String expectedValue){
Assert.assertEquals(expectedValue, VASurveyCompletedDateTextBox.getText());
}

public boolean verifyText_VASurveyCompletedDateTextBox(String expectedValue){
if(VASurveyCompletedDateTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_VASurveyCompletedDateTextBox(String attributeName, String expectedValue){
if(VASurveyCompletedDateTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_VASurveyCompletedDateTextBox(WebDriver driver, Properties properties){
if (getElement_VASurveyCompletedDateTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "VASurveyCompletedDateTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_VASurveyCompletedDateTextBox(driver, properties)==null) return null;
}
VASurveyCompletedDateTextBox.isDisplayed();
return VASurveyCompletedDateTextBox;
}

public WebElement verifyEnabled_VASurveyCompletedDateTextBox(Properties properties) throws Exception {
try{
VASurveyCompletedDateTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!VASurveyCompletedDateTextBox.isEnabled()) {
throw new Exception("VASurveyCompletedDateTextBox is not Enabled");
}
return VASurveyCompletedDateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_VASurveyCompletedDateTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "VASurveyCompletedDateTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_VASurveyCompletedDateTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(VASurveyCompletedDateTextBox).perform();
VASurveyCompletedDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditVASurveyCompletedDateButton(Properties properties){
EditVASurveyCompletedDateButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditVASurveyCompletedDateButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EditVASurveyCompletedDateButton).click(EditVASurveyCompletedDateButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditVASurveyCompletedDateButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EditVASurveyCompletedDateButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_EditVASurveyCompletedDateButton(String attributeName, String expectedValue){
if(EditVASurveyCompletedDateButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EditVASurveyCompletedDateButton(WebDriver driver, Properties properties){
if (getElement_EditVASurveyCompletedDateButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "EditVASurveyCompletedDateButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EditVASurveyCompletedDateButton(driver, properties)==null) return null;
}
EditVASurveyCompletedDateButton.isDisplayed();
return EditVASurveyCompletedDateButton;
}

public WebElement verifyEnabled_EditVASurveyCompletedDateButton(Properties properties) throws Exception {
try{
EditVASurveyCompletedDateButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EditVASurveyCompletedDateButton.isEnabled()) {
throw new Exception("EditVASurveyCompletedDateButton is not Enabled");
}
return EditVASurveyCompletedDateButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EditVASurveyCompletedDateButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "EditVASurveyCompletedDateButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_VATermsAcceptedCheckBox(String attributeName, String expectedValue){
if(VATermsAcceptedCheckBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_VATermsAcceptedCheckBox(WebDriver driver, Properties properties){
if (getElement_VATermsAcceptedCheckBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "VATermsAcceptedCheckBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_VATermsAcceptedCheckBox(driver, properties)==null) return null;
}
VATermsAcceptedCheckBox.isDisplayed();
return VATermsAcceptedCheckBox;
}

public WebElement verifyEnabled_VATermsAcceptedCheckBox(Properties properties) throws Exception {
try{
VATermsAcceptedCheckBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!VATermsAcceptedCheckBox.isEnabled()) {
throw new Exception("VATermsAcceptedCheckBox is not Enabled");
}
return VATermsAcceptedCheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_VATermsAcceptedCheckBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "VATermsAcceptedCheckBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_VATermsAcceptedCheckBox(Properties properties){
if(!VATermsAcceptedCheckBox.isSelected()){
VATermsAcceptedCheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public void deSelect_VATermsAcceptedCheckBox(Properties properties){
if(VATermsAcceptedCheckBox.isSelected()){
VATermsAcceptedCheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_VATermsAcceptedCheckBox(){
return VATermsAcceptedCheckBox.isSelected();
}

public void click_EditVATermsAcceptedButton(Properties properties){
EditVATermsAcceptedButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditVATermsAcceptedButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EditVATermsAcceptedButton).click(EditVATermsAcceptedButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditVATermsAcceptedButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EditVATermsAcceptedButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_EditVATermsAcceptedButton(String attributeName, String expectedValue){
if(EditVATermsAcceptedButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EditVATermsAcceptedButton(WebDriver driver, Properties properties){
if (getElement_EditVATermsAcceptedButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "EditVATermsAcceptedButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EditVATermsAcceptedButton(driver, properties)==null) return null;
}
EditVATermsAcceptedButton.isDisplayed();
return EditVATermsAcceptedButton;
}

public WebElement verifyEnabled_EditVATermsAcceptedButton(Properties properties) throws Exception {
try{
EditVATermsAcceptedButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EditVATermsAcceptedButton.isEnabled()) {
throw new Exception("EditVATermsAcceptedButton is not Enabled");
}
return EditVATermsAcceptedButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EditVATermsAcceptedButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "EditVATermsAcceptedButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_VASurveyPartiallyCompletedCheckBox(String attributeName, String expectedValue){
if(VASurveyPartiallyCompletedCheckBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_VASurveyPartiallyCompletedCheckBox(WebDriver driver, Properties properties){
if (getElement_VASurveyPartiallyCompletedCheckBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "VASurveyPartiallyCompletedCheckBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_VASurveyPartiallyCompletedCheckBox(driver, properties)==null) return null;
}
VASurveyPartiallyCompletedCheckBox.isDisplayed();
return VASurveyPartiallyCompletedCheckBox;
}

public WebElement verifyEnabled_VASurveyPartiallyCompletedCheckBox(Properties properties) throws Exception {
try{
VASurveyPartiallyCompletedCheckBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!VASurveyPartiallyCompletedCheckBox.isEnabled()) {
throw new Exception("VASurveyPartiallyCompletedCheckBox is not Enabled");
}
return VASurveyPartiallyCompletedCheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_VASurveyPartiallyCompletedCheckBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "VASurveyPartiallyCompletedCheckBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_VASurveyPartiallyCompletedCheckBox(Properties properties){
if(!VASurveyPartiallyCompletedCheckBox.isSelected()){
VASurveyPartiallyCompletedCheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public void deSelect_VASurveyPartiallyCompletedCheckBox(Properties properties){
if(VASurveyPartiallyCompletedCheckBox.isSelected()){
VASurveyPartiallyCompletedCheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_VASurveyPartiallyCompletedCheckBox(){
return VASurveyPartiallyCompletedCheckBox.isSelected();
}

public void fill_VASurveyPartiallyCompletedDateTextBox(String expectedValue, long millis) throws Exception {
VASurveyPartiallyCompletedDateTextBox.clear();
if(expectedValue.trim().length()>0){
VASurveyPartiallyCompletedDateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_VASurveyPartiallyCompletedDateTextBox(Properties properties){
VASurveyPartiallyCompletedDateTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_VASurveyPartiallyCompletedDateTextBox(Properties properties){
VASurveyPartiallyCompletedDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_VASurveyPartiallyCompletedDateTextBox(){
return VASurveyPartiallyCompletedDateTextBox.getAttribute("value");
}

public void assertText_VASurveyPartiallyCompletedDateTextBox(String expectedValue){
Assert.assertEquals(expectedValue, VASurveyPartiallyCompletedDateTextBox.getText());
}

public boolean verifyText_VASurveyPartiallyCompletedDateTextBox(String expectedValue){
if(VASurveyPartiallyCompletedDateTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_VASurveyPartiallyCompletedDateTextBox(String attributeName, String expectedValue){
if(VASurveyPartiallyCompletedDateTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_VASurveyPartiallyCompletedDateTextBox(WebDriver driver, Properties properties){
if (getElement_VASurveyPartiallyCompletedDateTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "VASurveyPartiallyCompletedDateTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_VASurveyPartiallyCompletedDateTextBox(driver, properties)==null) return null;
}
VASurveyPartiallyCompletedDateTextBox.isDisplayed();
return VASurveyPartiallyCompletedDateTextBox;
}

public WebElement verifyEnabled_VASurveyPartiallyCompletedDateTextBox(Properties properties) throws Exception {
try{
VASurveyPartiallyCompletedDateTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!VASurveyPartiallyCompletedDateTextBox.isEnabled()) {
throw new Exception("VASurveyPartiallyCompletedDateTextBox is not Enabled");
}
return VASurveyPartiallyCompletedDateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_VASurveyPartiallyCompletedDateTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "VASurveyPartiallyCompletedDateTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_VASurveyPartiallyCompletedDateTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(VASurveyPartiallyCompletedDateTextBox).perform();
VASurveyPartiallyCompletedDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_AbleToSelfIsolateTextBox(String expectedValue, long millis) throws Exception {
AbleToSelfIsolateTextBox.clear();
if(expectedValue.trim().length()>0){
AbleToSelfIsolateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_AbleToSelfIsolateTextBox(Properties properties){
AbleToSelfIsolateTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AbleToSelfIsolateTextBox(Properties properties){
AbleToSelfIsolateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AbleToSelfIsolateTextBox(){
return AbleToSelfIsolateTextBox.getAttribute("value");
}

public void assertText_AbleToSelfIsolateTextBox(String expectedValue){
Assert.assertEquals(expectedValue, AbleToSelfIsolateTextBox.getText());
}

public boolean verifyText_AbleToSelfIsolateTextBox(String expectedValue){
if(AbleToSelfIsolateTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AbleToSelfIsolateTextBox(String attributeName, String expectedValue){
if(AbleToSelfIsolateTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AbleToSelfIsolateTextBox(WebDriver driver, Properties properties){
if (getElement_AbleToSelfIsolateTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "AbleToSelfIsolateTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AbleToSelfIsolateTextBox(driver, properties)==null) return null;
}
AbleToSelfIsolateTextBox.isDisplayed();
return AbleToSelfIsolateTextBox;
}

public WebElement verifyEnabled_AbleToSelfIsolateTextBox(Properties properties) throws Exception {
try{
AbleToSelfIsolateTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AbleToSelfIsolateTextBox.isEnabled()) {
throw new Exception("AbleToSelfIsolateTextBox is not Enabled");
}
return AbleToSelfIsolateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AbleToSelfIsolateTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "AbleToSelfIsolateTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AbleToSelfIsolateTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AbleToSelfIsolateTextBox).perform();
AbleToSelfIsolateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FollowUpLabel(Properties properties){
FollowUpLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FollowUpLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FollowUpLabel).click(FollowUpLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FollowUpLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", FollowUpLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_FollowUpLabel(){
return FollowUpLabel.getText();
}

public void assertText_FollowUpLabel(String expectedValue){
Assert.assertEquals(expectedValue, FollowUpLabel.getText());
}

public boolean verifyText_FollowUpLabel(String expectedValue){
if(FollowUpLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_FollowUpLabel(String attributeName, String expectedValue){
if(FollowUpLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_FollowUpLabel(WebDriver driver, Properties properties){
if (getElement_FollowUpLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "FollowUpLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_FollowUpLabel(driver, properties)==null) return null;
}
FollowUpLabel.isDisplayed();
return FollowUpLabel;
}

public WebElement verifyEnabled_FollowUpLabel(Properties properties) throws Exception {
try{
FollowUpLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!FollowUpLabel.isEnabled()) {
throw new Exception("FollowUpLabel is not Enabled");
}
return FollowUpLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_FollowUpLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "FollowUpLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_FollowUpLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FollowUpLabel).perform();
FollowUpLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_FollowUpOutcomeTextBox(String expectedValue, long millis) throws Exception {
FollowUpOutcomeTextBox.clear();
if(expectedValue.trim().length()>0){
FollowUpOutcomeTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_FollowUpOutcomeTextBox(Properties properties){
FollowUpOutcomeTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_FollowUpOutcomeTextBox(Properties properties){
FollowUpOutcomeTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_FollowUpOutcomeTextBox(){
return FollowUpOutcomeTextBox.getAttribute("value");
}

public void assertText_FollowUpOutcomeTextBox(String expectedValue){
Assert.assertEquals(expectedValue, FollowUpOutcomeTextBox.getText());
}

public boolean verifyText_FollowUpOutcomeTextBox(String expectedValue){
if(FollowUpOutcomeTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_FollowUpOutcomeTextBox(String attributeName, String expectedValue){
if(FollowUpOutcomeTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_FollowUpOutcomeTextBox(WebDriver driver, Properties properties){
if (getElement_FollowUpOutcomeTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "FollowUpOutcomeTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_FollowUpOutcomeTextBox(driver, properties)==null) return null;
}
FollowUpOutcomeTextBox.isDisplayed();
return FollowUpOutcomeTextBox;
}

public WebElement verifyEnabled_FollowUpOutcomeTextBox(Properties properties) throws Exception {
try{
FollowUpOutcomeTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!FollowUpOutcomeTextBox.isEnabled()) {
throw new Exception("FollowUpOutcomeTextBox is not Enabled");
}
return FollowUpOutcomeTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_FollowUpOutcomeTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "FollowUpOutcomeTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_FollowUpOutcomeTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(FollowUpOutcomeTextBox).perform();
FollowUpOutcomeTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditFollowUpOutcomeButton(Properties properties){
EditFollowUpOutcomeButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditFollowUpOutcomeButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EditFollowUpOutcomeButton).click(EditFollowUpOutcomeButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditFollowUpOutcomeButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EditFollowUpOutcomeButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_EditFollowUpOutcomeButton(String attributeName, String expectedValue){
if(EditFollowUpOutcomeButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EditFollowUpOutcomeButton(WebDriver driver, Properties properties){
if (getElement_EditFollowUpOutcomeButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "EditFollowUpOutcomeButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EditFollowUpOutcomeButton(driver, properties)==null) return null;
}
EditFollowUpOutcomeButton.isDisplayed();
return EditFollowUpOutcomeButton;
}

public WebElement verifyEnabled_EditFollowUpOutcomeButton(Properties properties) throws Exception {
try{
EditFollowUpOutcomeButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EditFollowUpOutcomeButton.isEnabled()) {
throw new Exception("EditFollowUpOutcomeButton is not Enabled");
}
return EditFollowUpOutcomeButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EditFollowUpOutcomeButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "EditFollowUpOutcomeButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_InterviewCompletedDateTextBox(String expectedValue, long millis) throws Exception {
InterviewCompletedDateTextBox.clear();
if(expectedValue.trim().length()>0){
InterviewCompletedDateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_InterviewCompletedDateTextBox(Properties properties){
InterviewCompletedDateTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_InterviewCompletedDateTextBox(Properties properties){
InterviewCompletedDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_InterviewCompletedDateTextBox(){
return InterviewCompletedDateTextBox.getAttribute("value");
}

public void assertText_InterviewCompletedDateTextBox(String expectedValue){
Assert.assertEquals(expectedValue, InterviewCompletedDateTextBox.getText());
}

public boolean verifyText_InterviewCompletedDateTextBox(String expectedValue){
if(InterviewCompletedDateTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_InterviewCompletedDateTextBox(String attributeName, String expectedValue){
if(InterviewCompletedDateTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_InterviewCompletedDateTextBox(WebDriver driver, Properties properties){
if (getElement_InterviewCompletedDateTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "InterviewCompletedDateTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_InterviewCompletedDateTextBox(driver, properties)==null) return null;
}
InterviewCompletedDateTextBox.isDisplayed();
return InterviewCompletedDateTextBox;
}

public WebElement verifyEnabled_InterviewCompletedDateTextBox(Properties properties) throws Exception {
try{
InterviewCompletedDateTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!InterviewCompletedDateTextBox.isEnabled()) {
throw new Exception("InterviewCompletedDateTextBox is not Enabled");
}
return InterviewCompletedDateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_InterviewCompletedDateTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "InterviewCompletedDateTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_InterviewCompletedDateTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(InterviewCompletedDateTextBox).perform();
InterviewCompletedDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditInterviewCompletedDateButton(Properties properties){
EditInterviewCompletedDateButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditInterviewCompletedDateButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EditInterviewCompletedDateButton).click(EditInterviewCompletedDateButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditInterviewCompletedDateButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EditInterviewCompletedDateButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_EditInterviewCompletedDateButton(String attributeName, String expectedValue){
if(EditInterviewCompletedDateButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EditInterviewCompletedDateButton(WebDriver driver, Properties properties){
if (getElement_EditInterviewCompletedDateButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "EditInterviewCompletedDateButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EditInterviewCompletedDateButton(driver, properties)==null) return null;
}
EditInterviewCompletedDateButton.isDisplayed();
return EditInterviewCompletedDateButton;
}

public WebElement verifyEnabled_EditInterviewCompletedDateButton(Properties properties) throws Exception {
try{
EditInterviewCompletedDateButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EditInterviewCompletedDateButton.isEnabled()) {
throw new Exception("EditInterviewCompletedDateButton is not Enabled");
}
return EditInterviewCompletedDateButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EditInterviewCompletedDateButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "EditInterviewCompletedDateButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_ProvidedIsolationInstructionsCheckBox(String attributeName, String expectedValue){
if(ProvidedIsolationInstructionsCheckBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ProvidedIsolationInstructionsCheckBox(WebDriver driver, Properties properties){
if (getElement_ProvidedIsolationInstructionsCheckBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "ProvidedIsolationInstructionsCheckBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ProvidedIsolationInstructionsCheckBox(driver, properties)==null) return null;
}
ProvidedIsolationInstructionsCheckBox.isDisplayed();
return ProvidedIsolationInstructionsCheckBox;
}

public WebElement verifyEnabled_ProvidedIsolationInstructionsCheckBox(Properties properties) throws Exception {
try{
ProvidedIsolationInstructionsCheckBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ProvidedIsolationInstructionsCheckBox.isEnabled()) {
throw new Exception("ProvidedIsolationInstructionsCheckBox is not Enabled");
}
return ProvidedIsolationInstructionsCheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ProvidedIsolationInstructionsCheckBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "ProvidedIsolationInstructionsCheckBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ProvidedIsolationInstructionsCheckBox(Properties properties){
if(!ProvidedIsolationInstructionsCheckBox.isSelected()){
ProvidedIsolationInstructionsCheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public void deSelect_ProvidedIsolationInstructionsCheckBox(Properties properties){
if(ProvidedIsolationInstructionsCheckBox.isSelected()){
ProvidedIsolationInstructionsCheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_ProvidedIsolationInstructionsCheckBox(){
return ProvidedIsolationInstructionsCheckBox.isSelected();
}

public void click_EditProvidedIsolationInstructionsButton(Properties properties){
EditProvidedIsolationInstructionsButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditProvidedIsolationInstructionsButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EditProvidedIsolationInstructionsButton).click(EditProvidedIsolationInstructionsButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditProvidedIsolationInstructionsButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EditProvidedIsolationInstructionsButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_EditProvidedIsolationInstructionsButton(String attributeName, String expectedValue){
if(EditProvidedIsolationInstructionsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EditProvidedIsolationInstructionsButton(WebDriver driver, Properties properties){
if (getElement_EditProvidedIsolationInstructionsButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "EditProvidedIsolationInstructionsButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EditProvidedIsolationInstructionsButton(driver, properties)==null) return null;
}
EditProvidedIsolationInstructionsButton.isDisplayed();
return EditProvidedIsolationInstructionsButton;
}

public WebElement verifyEnabled_EditProvidedIsolationInstructionsButton(Properties properties) throws Exception {
try{
EditProvidedIsolationInstructionsButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EditProvidedIsolationInstructionsButton.isEnabled()) {
throw new Exception("EditProvidedIsolationInstructionsButton is not Enabled");
}
return EditProvidedIsolationInstructionsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EditProvidedIsolationInstructionsButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "EditProvidedIsolationInstructionsButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_NoContactsCheckBox(String attributeName, String expectedValue){
if(NoContactsCheckBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NoContactsCheckBox(WebDriver driver, Properties properties){
if (getElement_NoContactsCheckBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "NoContactsCheckBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_NoContactsCheckBox(driver, properties)==null) return null;
}
NoContactsCheckBox.isDisplayed();
return NoContactsCheckBox;
}

public WebElement verifyEnabled_NoContactsCheckBox(Properties properties) throws Exception {
try{
NoContactsCheckBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!NoContactsCheckBox.isEnabled()) {
throw new Exception("NoContactsCheckBox is not Enabled");
}
return NoContactsCheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NoContactsCheckBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "NoContactsCheckBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_NoContactsCheckBox(Properties properties){
if(!NoContactsCheckBox.isSelected()){
NoContactsCheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public void deSelect_NoContactsCheckBox(Properties properties){
if(NoContactsCheckBox.isSelected()){
NoContactsCheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_NoContactsCheckBox(){
return NoContactsCheckBox.isSelected();
}

public void click_EditNoContactsButton(Properties properties){
EditNoContactsButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditNoContactsButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EditNoContactsButton).click(EditNoContactsButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditNoContactsButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EditNoContactsButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_EditNoContactsButton(String attributeName, String expectedValue){
if(EditNoContactsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EditNoContactsButton(WebDriver driver, Properties properties){
if (getElement_EditNoContactsButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "EditNoContactsButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EditNoContactsButton(driver, properties)==null) return null;
}
EditNoContactsButton.isDisplayed();
return EditNoContactsButton;
}

public WebElement verifyEnabled_EditNoContactsButton(Properties properties) throws Exception {
try{
EditNoContactsButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EditNoContactsButton.isEnabled()) {
throw new Exception("EditNoContactsButton is not Enabled");
}
return EditNoContactsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EditNoContactsButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "EditNoContactsButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_ClientConsentsCheckBox(String attributeName, String expectedValue){
if(ClientConsentsCheckBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientConsentsCheckBox(WebDriver driver, Properties properties){
if (getElement_ClientConsentsCheckBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "ClientConsentsCheckBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClientConsentsCheckBox(driver, properties)==null) return null;
}
ClientConsentsCheckBox.isDisplayed();
return ClientConsentsCheckBox;
}

public WebElement verifyEnabled_ClientConsentsCheckBox(Properties properties) throws Exception {
try{
ClientConsentsCheckBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClientConsentsCheckBox.isEnabled()) {
throw new Exception("ClientConsentsCheckBox is not Enabled");
}
return ClientConsentsCheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientConsentsCheckBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "ClientConsentsCheckBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ClientConsentsCheckBox(Properties properties){
if(!ClientConsentsCheckBox.isSelected()){
ClientConsentsCheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public void deSelect_ClientConsentsCheckBox(Properties properties){
if(ClientConsentsCheckBox.isSelected()){
ClientConsentsCheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_ClientConsentsCheckBox(){
return ClientConsentsCheckBox.isSelected();
}

public void click_EditClientConsentsButton(Properties properties){
EditClientConsentsButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditClientConsentsButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EditClientConsentsButton).click(EditClientConsentsButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditClientConsentsButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EditClientConsentsButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_EditClientConsentsButton(String attributeName, String expectedValue){
if(EditClientConsentsButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EditClientConsentsButton(WebDriver driver, Properties properties){
if (getElement_EditClientConsentsButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "EditClientConsentsButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EditClientConsentsButton(driver, properties)==null) return null;
}
EditClientConsentsButton.isDisplayed();
return EditClientConsentsButton;
}

public WebElement verifyEnabled_EditClientConsentsButton(Properties properties) throws Exception {
try{
EditClientConsentsButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EditClientConsentsButton.isEnabled()) {
throw new Exception("EditClientConsentsButton is not Enabled");
}
return EditClientConsentsButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EditClientConsentsButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "EditClientConsentsButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_ClientRefusedCheckBox(String attributeName, String expectedValue){
if(ClientRefusedCheckBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientRefusedCheckBox(WebDriver driver, Properties properties){
if (getElement_ClientRefusedCheckBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "ClientRefusedCheckBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClientRefusedCheckBox(driver, properties)==null) return null;
}
ClientRefusedCheckBox.isDisplayed();
return ClientRefusedCheckBox;
}

public WebElement verifyEnabled_ClientRefusedCheckBox(Properties properties) throws Exception {
try{
ClientRefusedCheckBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClientRefusedCheckBox.isEnabled()) {
throw new Exception("ClientRefusedCheckBox is not Enabled");
}
return ClientRefusedCheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientRefusedCheckBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "ClientRefusedCheckBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_ClientRefusedCheckBox(Properties properties){
if(!ClientRefusedCheckBox.isSelected()){
ClientRefusedCheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public void deSelect_ClientRefusedCheckBox(Properties properties){
if(ClientRefusedCheckBox.isSelected()){
ClientRefusedCheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_ClientRefusedCheckBox(){
return ClientRefusedCheckBox.isSelected();
}

public void click_EditClientRefusedButton(Properties properties){
EditClientRefusedButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditClientRefusedButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EditClientRefusedButton).click(EditClientRefusedButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditClientRefusedButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EditClientRefusedButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_EditClientRefusedButton(String attributeName, String expectedValue){
if(EditClientRefusedButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EditClientRefusedButton(WebDriver driver, Properties properties){
if (getElement_EditClientRefusedButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "EditClientRefusedButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EditClientRefusedButton(driver, properties)==null) return null;
}
EditClientRefusedButton.isDisplayed();
return EditClientRefusedButton;
}

public WebElement verifyEnabled_EditClientRefusedButton(Properties properties) throws Exception {
try{
EditClientRefusedButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EditClientRefusedButton.isEnabled()) {
throw new Exception("EditClientRefusedButton is not Enabled");
}
return EditClientRefusedButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EditClientRefusedButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "EditClientRefusedButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_DispositionTextBox(String expectedValue, long millis) throws Exception {
DispositionTextBox.clear();
if(expectedValue.trim().length()>0){
DispositionTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_DispositionTextBox(Properties properties){
DispositionTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DispositionTextBox(Properties properties){
DispositionTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_DispositionTextBox(){
return DispositionTextBox.getAttribute("value");
}

public void assertText_DispositionTextBox(String expectedValue){
Assert.assertEquals(expectedValue, DispositionTextBox.getText());
}

public boolean verifyText_DispositionTextBox(String expectedValue){
if(DispositionTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DispositionTextBox(String attributeName, String expectedValue){
if(DispositionTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DispositionTextBox(WebDriver driver, Properties properties){
if (getElement_DispositionTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "DispositionTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DispositionTextBox(driver, properties)==null) return null;
}
DispositionTextBox.isDisplayed();
return DispositionTextBox;
}

public WebElement verifyEnabled_DispositionTextBox(Properties properties) throws Exception {
try{
DispositionTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DispositionTextBox.isEnabled()) {
throw new Exception("DispositionTextBox is not Enabled");
}
return DispositionTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DispositionTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "DispositionTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DispositionTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DispositionTextBox).perform();
DispositionTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditDispositionButton(Properties properties){
EditDispositionButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditDispositionButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EditDispositionButton).click(EditDispositionButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditDispositionButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EditDispositionButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_EditDispositionButton(String attributeName, String expectedValue){
if(EditDispositionButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EditDispositionButton(WebDriver driver, Properties properties){
if (getElement_EditDispositionButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "EditDispositionButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EditDispositionButton(driver, properties)==null) return null;
}
EditDispositionButton.isDisplayed();
return EditDispositionButton;
}

public WebElement verifyEnabled_EditDispositionButton(Properties properties) throws Exception {
try{
EditDispositionButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EditDispositionButton.isEnabled()) {
throw new Exception("EditDispositionButton is not Enabled");
}
return EditDispositionButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EditDispositionButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "EditDispositionButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_DispositionDateTextBox(String expectedValue, long millis) throws Exception {
DispositionDateTextBox.clear();
if(expectedValue.trim().length()>0){
DispositionDateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_DispositionDateTextBox(Properties properties){
DispositionDateTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DispositionDateTextBox(Properties properties){
DispositionDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_DispositionDateTextBox(){
return DispositionDateTextBox.getAttribute("value");
}

public void assertText_DispositionDateTextBox(String expectedValue){
Assert.assertEquals(expectedValue, DispositionDateTextBox.getText());
}

public boolean verifyText_DispositionDateTextBox(String expectedValue){
if(DispositionDateTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DispositionDateTextBox(String attributeName, String expectedValue){
if(DispositionDateTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DispositionDateTextBox(WebDriver driver, Properties properties){
if (getElement_DispositionDateTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "DispositionDateTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DispositionDateTextBox(driver, properties)==null) return null;
}
DispositionDateTextBox.isDisplayed();
return DispositionDateTextBox;
}

public WebElement verifyEnabled_DispositionDateTextBox(Properties properties) throws Exception {
try{
DispositionDateTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DispositionDateTextBox.isEnabled()) {
throw new Exception("DispositionDateTextBox is not Enabled");
}
return DispositionDateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DispositionDateTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "DispositionDateTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DispositionDateTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DispositionDateTextBox).perform();
DispositionDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditDispositionDateButton(Properties properties){
EditDispositionDateButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditDispositionDateButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EditDispositionDateButton).click(EditDispositionDateButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditDispositionDateButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EditDispositionDateButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_EditDispositionDateButton(String attributeName, String expectedValue){
if(EditDispositionDateButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EditDispositionDateButton(WebDriver driver, Properties properties){
if (getElement_EditDispositionDateButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "EditDispositionDateButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EditDispositionDateButton(driver, properties)==null) return null;
}
EditDispositionDateButton.isDisplayed();
return EditDispositionDateButton;
}

public WebElement verifyEnabled_EditDispositionDateButton(Properties properties) throws Exception {
try{
EditDispositionDateButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EditDispositionDateButton.isEnabled()) {
throw new Exception("EditDispositionDateButton is not Enabled");
}
return EditDispositionDateButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EditDispositionDateButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "EditDispositionDateButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RelatedObjectsLabel(Properties properties){
RelatedObjectsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RelatedObjectsLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RelatedObjectsLabel).click(RelatedObjectsLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RelatedObjectsLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RelatedObjectsLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RelatedObjectsLabel(){
return RelatedObjectsLabel.getText();
}

public void assertText_RelatedObjectsLabel(String expectedValue){
Assert.assertEquals(expectedValue, RelatedObjectsLabel.getText());
}

public boolean verifyText_RelatedObjectsLabel(String expectedValue){
if(RelatedObjectsLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RelatedObjectsLabel(String attributeName, String expectedValue){
if(RelatedObjectsLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RelatedObjectsLabel(WebDriver driver, Properties properties){
if (getElement_RelatedObjectsLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "RelatedObjectsLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RelatedObjectsLabel(driver, properties)==null) return null;
}
RelatedObjectsLabel.isDisplayed();
return RelatedObjectsLabel;
}

public WebElement verifyEnabled_RelatedObjectsLabel(Properties properties) throws Exception {
try{
RelatedObjectsLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RelatedObjectsLabel.isEnabled()) {
throw new Exception("RelatedObjectsLabel is not Enabled");
}
return RelatedObjectsLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RelatedObjectsLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "RelatedObjectsLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RelatedObjectsLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RelatedObjectsLabel).perform();
RelatedObjectsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_InvestigationOutbreakTextBox(String expectedValue, long millis) throws Exception {
InvestigationOutbreakTextBox.clear();
if(expectedValue.trim().length()>0){
InvestigationOutbreakTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_InvestigationOutbreakTextBox(Properties properties){
InvestigationOutbreakTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_InvestigationOutbreakTextBox(Properties properties){
InvestigationOutbreakTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_InvestigationOutbreakTextBox(){
return InvestigationOutbreakTextBox.getAttribute("value");
}

public void assertText_InvestigationOutbreakTextBox(String expectedValue){
Assert.assertEquals(expectedValue, InvestigationOutbreakTextBox.getText());
}

public boolean verifyText_InvestigationOutbreakTextBox(String expectedValue){
if(InvestigationOutbreakTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_InvestigationOutbreakTextBox(String attributeName, String expectedValue){
if(InvestigationOutbreakTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_InvestigationOutbreakTextBox(WebDriver driver, Properties properties){
if (getElement_InvestigationOutbreakTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "InvestigationOutbreakTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_InvestigationOutbreakTextBox(driver, properties)==null) return null;
}
InvestigationOutbreakTextBox.isDisplayed();
return InvestigationOutbreakTextBox;
}

public WebElement verifyEnabled_InvestigationOutbreakTextBox(Properties properties) throws Exception {
try{
InvestigationOutbreakTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!InvestigationOutbreakTextBox.isEnabled()) {
throw new Exception("InvestigationOutbreakTextBox is not Enabled");
}
return InvestigationOutbreakTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_InvestigationOutbreakTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "InvestigationOutbreakTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_InvestigationOutbreakTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(InvestigationOutbreakTextBox).perform();
InvestigationOutbreakTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditInvestigationOutbreakButton(Properties properties){
EditInvestigationOutbreakButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditInvestigationOutbreakButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EditInvestigationOutbreakButton).click(EditInvestigationOutbreakButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditInvestigationOutbreakButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EditInvestigationOutbreakButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_EditInvestigationOutbreakButton(String attributeName, String expectedValue){
if(EditInvestigationOutbreakButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EditInvestigationOutbreakButton(WebDriver driver, Properties properties){
if (getElement_EditInvestigationOutbreakButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "EditInvestigationOutbreakButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EditInvestigationOutbreakButton(driver, properties)==null) return null;
}
EditInvestigationOutbreakButton.isDisplayed();
return EditInvestigationOutbreakButton;
}

public WebElement verifyEnabled_EditInvestigationOutbreakButton(Properties properties) throws Exception {
try{
EditInvestigationOutbreakButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EditInvestigationOutbreakButton.isEnabled()) {
throw new Exception("EditInvestigationOutbreakButton is not Enabled");
}
return EditInvestigationOutbreakButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EditInvestigationOutbreakButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "EditInvestigationOutbreakButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_LocationTextBox(String expectedValue, long millis) throws Exception {
LocationTextBox.clear();
if(expectedValue.trim().length()>0){
LocationTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_LocationTextBox(Properties properties){
LocationTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LocationTextBox(Properties properties){
LocationTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_LocationTextBox(){
return LocationTextBox.getAttribute("value");
}

public void assertText_LocationTextBox(String expectedValue){
Assert.assertEquals(expectedValue, LocationTextBox.getText());
}

public boolean verifyText_LocationTextBox(String expectedValue){
if(LocationTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_LocationTextBox(String attributeName, String expectedValue){
if(LocationTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LocationTextBox(WebDriver driver, Properties properties){
if (getElement_LocationTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "LocationTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_LocationTextBox(driver, properties)==null) return null;
}
LocationTextBox.isDisplayed();
return LocationTextBox;
}

public WebElement verifyEnabled_LocationTextBox(Properties properties) throws Exception {
try{
LocationTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!LocationTextBox.isEnabled()) {
throw new Exception("LocationTextBox is not Enabled");
}
return LocationTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LocationTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "LocationTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_LocationTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LocationTextBox).perform();
LocationTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditLocationButton(Properties properties){
EditLocationButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditLocationButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EditLocationButton).click(EditLocationButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditLocationButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EditLocationButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_EditLocationButton(String attributeName, String expectedValue){
if(EditLocationButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EditLocationButton(WebDriver driver, Properties properties){
if (getElement_EditLocationButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "EditLocationButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EditLocationButton(driver, properties)==null) return null;
}
EditLocationButton.isDisplayed();
return EditLocationButton;
}

public WebElement verifyEnabled_EditLocationButton(Properties properties) throws Exception {
try{
EditLocationButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EditLocationButton.isEnabled()) {
throw new Exception("EditLocationButton is not Enabled");
}
return EditLocationButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EditLocationButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "EditLocationButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_PermanentAddressLabel(Properties properties){
PermanentAddressLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PermanentAddressLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PermanentAddressLabel).click(PermanentAddressLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PermanentAddressLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PermanentAddressLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PermanentAddressLabel(){
return PermanentAddressLabel.getText();
}

public void assertText_PermanentAddressLabel(String expectedValue){
Assert.assertEquals(expectedValue, PermanentAddressLabel.getText());
}

public boolean verifyText_PermanentAddressLabel(String expectedValue){
if(PermanentAddressLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PermanentAddressLabel(String attributeName, String expectedValue){
if(PermanentAddressLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PermanentAddressLabel(WebDriver driver, Properties properties){
if (getElement_PermanentAddressLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "PermanentAddressLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PermanentAddressLabel(driver, properties)==null) return null;
}
PermanentAddressLabel.isDisplayed();
return PermanentAddressLabel;
}

public WebElement verifyEnabled_PermanentAddressLabel(Properties properties) throws Exception {
try{
PermanentAddressLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PermanentAddressLabel.isEnabled()) {
throw new Exception("PermanentAddressLabel is not Enabled");
}
return PermanentAddressLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PermanentAddressLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "PermanentAddressLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PermanentAddressLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PermanentAddressLabel).perform();
PermanentAddressLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_DHUTextBox(String expectedValue, long millis) throws Exception {
DHUTextBox.clear();
if(expectedValue.trim().length()>0){
DHUTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_DHUTextBox(Properties properties){
DHUTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DHUTextBox(Properties properties){
DHUTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_DHUTextBox(){
return DHUTextBox.getAttribute("value");
}

public void assertText_DHUTextBox(String expectedValue){
Assert.assertEquals(expectedValue, DHUTextBox.getText());
}

public boolean verifyText_DHUTextBox(String expectedValue){
if(DHUTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DHUTextBox(String attributeName, String expectedValue){
if(DHUTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DHUTextBox(WebDriver driver, Properties properties){
if (getElement_DHUTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "DHUTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DHUTextBox(driver, properties)==null) return null;
}
DHUTextBox.isDisplayed();
return DHUTextBox;
}

public WebElement verifyEnabled_DHUTextBox(Properties properties) throws Exception {
try{
DHUTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DHUTextBox.isEnabled()) {
throw new Exception("DHUTextBox is not Enabled");
}
return DHUTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DHUTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "DHUTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DHUTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DHUTextBox).perform();
DHUTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_PermanentAdditionalAddressTextBox(String expectedValue, long millis) throws Exception {
PermanentAdditionalAddressTextBox.clear();
if(expectedValue.trim().length()>0){
PermanentAdditionalAddressTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_PermanentAdditionalAddressTextBox(Properties properties){
PermanentAdditionalAddressTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PermanentAdditionalAddressTextBox(Properties properties){
PermanentAdditionalAddressTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PermanentAdditionalAddressTextBox(){
return PermanentAdditionalAddressTextBox.getAttribute("value");
}

public void assertText_PermanentAdditionalAddressTextBox(String expectedValue){
Assert.assertEquals(expectedValue, PermanentAdditionalAddressTextBox.getText());
}

public boolean verifyText_PermanentAdditionalAddressTextBox(String expectedValue){
if(PermanentAdditionalAddressTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PermanentAdditionalAddressTextBox(String attributeName, String expectedValue){
if(PermanentAdditionalAddressTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PermanentAdditionalAddressTextBox(WebDriver driver, Properties properties){
if (getElement_PermanentAdditionalAddressTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "PermanentAdditionalAddressTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PermanentAdditionalAddressTextBox(driver, properties)==null) return null;
}
PermanentAdditionalAddressTextBox.isDisplayed();
return PermanentAdditionalAddressTextBox;
}

public WebElement verifyEnabled_PermanentAdditionalAddressTextBox(Properties properties) throws Exception {
try{
PermanentAdditionalAddressTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PermanentAdditionalAddressTextBox.isEnabled()) {
throw new Exception("PermanentAdditionalAddressTextBox is not Enabled");
}
return PermanentAdditionalAddressTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PermanentAdditionalAddressTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "PermanentAdditionalAddressTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PermanentAdditionalAddressTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PermanentAdditionalAddressTextBox).perform();
PermanentAdditionalAddressTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditPermanentAdditionalAddressButton(Properties properties){
EditPermanentAdditionalAddressButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditPermanentAdditionalAddressButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EditPermanentAdditionalAddressButton).click(EditPermanentAdditionalAddressButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditPermanentAdditionalAddressButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EditPermanentAdditionalAddressButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_EditPermanentAdditionalAddressButton(String attributeName, String expectedValue){
if(EditPermanentAdditionalAddressButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EditPermanentAdditionalAddressButton(WebDriver driver, Properties properties){
if (getElement_EditPermanentAdditionalAddressButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "EditPermanentAdditionalAddressButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EditPermanentAdditionalAddressButton(driver, properties)==null) return null;
}
EditPermanentAdditionalAddressButton.isDisplayed();
return EditPermanentAdditionalAddressButton;
}

public WebElement verifyEnabled_EditPermanentAdditionalAddressButton(Properties properties) throws Exception {
try{
EditPermanentAdditionalAddressButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EditPermanentAdditionalAddressButton.isEnabled()) {
throw new Exception("EditPermanentAdditionalAddressButton is not Enabled");
}
return EditPermanentAdditionalAddressButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EditPermanentAdditionalAddressButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "EditPermanentAdditionalAddressButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_PermanentStreetTextBox(String expectedValue, long millis) throws Exception {
PermanentStreetTextBox.clear();
if(expectedValue.trim().length()>0){
PermanentStreetTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_PermanentStreetTextBox(Properties properties){
PermanentStreetTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PermanentStreetTextBox(Properties properties){
PermanentStreetTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PermanentStreetTextBox(){
return PermanentStreetTextBox.getAttribute("value");
}

public void assertText_PermanentStreetTextBox(String expectedValue){
Assert.assertEquals(expectedValue, PermanentStreetTextBox.getText());
}

public boolean verifyText_PermanentStreetTextBox(String expectedValue){
if(PermanentStreetTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PermanentStreetTextBox(String attributeName, String expectedValue){
if(PermanentStreetTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PermanentStreetTextBox(WebDriver driver, Properties properties){
if (getElement_PermanentStreetTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "PermanentStreetTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PermanentStreetTextBox(driver, properties)==null) return null;
}
PermanentStreetTextBox.isDisplayed();
return PermanentStreetTextBox;
}

public WebElement verifyEnabled_PermanentStreetTextBox(Properties properties) throws Exception {
try{
PermanentStreetTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PermanentStreetTextBox.isEnabled()) {
throw new Exception("PermanentStreetTextBox is not Enabled");
}
return PermanentStreetTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PermanentStreetTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "PermanentStreetTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PermanentStreetTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PermanentStreetTextBox).perform();
PermanentStreetTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditPermanentStreetButton(Properties properties){
EditPermanentStreetButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditPermanentStreetButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EditPermanentStreetButton).click(EditPermanentStreetButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditPermanentStreetButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EditPermanentStreetButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_EditPermanentStreetButton(String attributeName, String expectedValue){
if(EditPermanentStreetButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EditPermanentStreetButton(WebDriver driver, Properties properties){
if (getElement_EditPermanentStreetButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "EditPermanentStreetButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EditPermanentStreetButton(driver, properties)==null) return null;
}
EditPermanentStreetButton.isDisplayed();
return EditPermanentStreetButton;
}

public WebElement verifyEnabled_EditPermanentStreetButton(Properties properties) throws Exception {
try{
EditPermanentStreetButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EditPermanentStreetButton.isEnabled()) {
throw new Exception("EditPermanentStreetButton is not Enabled");
}
return EditPermanentStreetButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EditPermanentStreetButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "EditPermanentStreetButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_PermanentProvinceTextBox(String expectedValue, long millis) throws Exception {
PermanentProvinceTextBox.clear();
if(expectedValue.trim().length()>0){
PermanentProvinceTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_PermanentProvinceTextBox(Properties properties){
PermanentProvinceTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PermanentProvinceTextBox(Properties properties){
PermanentProvinceTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PermanentProvinceTextBox(){
return PermanentProvinceTextBox.getAttribute("value");
}

public void assertText_PermanentProvinceTextBox(String expectedValue){
Assert.assertEquals(expectedValue, PermanentProvinceTextBox.getText());
}

public boolean verifyText_PermanentProvinceTextBox(String expectedValue){
if(PermanentProvinceTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PermanentProvinceTextBox(String attributeName, String expectedValue){
if(PermanentProvinceTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PermanentProvinceTextBox(WebDriver driver, Properties properties){
if (getElement_PermanentProvinceTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "PermanentProvinceTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PermanentProvinceTextBox(driver, properties)==null) return null;
}
PermanentProvinceTextBox.isDisplayed();
return PermanentProvinceTextBox;
}

public WebElement verifyEnabled_PermanentProvinceTextBox(Properties properties) throws Exception {
try{
PermanentProvinceTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PermanentProvinceTextBox.isEnabled()) {
throw new Exception("PermanentProvinceTextBox is not Enabled");
}
return PermanentProvinceTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PermanentProvinceTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "PermanentProvinceTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PermanentProvinceTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PermanentProvinceTextBox).perform();
PermanentProvinceTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditPermanentProvinceButton(Properties properties){
EditPermanentProvinceButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditPermanentProvinceButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EditPermanentProvinceButton).click(EditPermanentProvinceButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditPermanentProvinceButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EditPermanentProvinceButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_EditPermanentProvinceButton(String attributeName, String expectedValue){
if(EditPermanentProvinceButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EditPermanentProvinceButton(WebDriver driver, Properties properties){
if (getElement_EditPermanentProvinceButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "EditPermanentProvinceButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EditPermanentProvinceButton(driver, properties)==null) return null;
}
EditPermanentProvinceButton.isDisplayed();
return EditPermanentProvinceButton;
}

public WebElement verifyEnabled_EditPermanentProvinceButton(Properties properties) throws Exception {
try{
EditPermanentProvinceButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EditPermanentProvinceButton.isEnabled()) {
throw new Exception("EditPermanentProvinceButton is not Enabled");
}
return EditPermanentProvinceButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EditPermanentProvinceButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "EditPermanentProvinceButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_PermanentCityTextBox(String expectedValue, long millis) throws Exception {
PermanentCityTextBox.clear();
if(expectedValue.trim().length()>0){
PermanentCityTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_PermanentCityTextBox(Properties properties){
PermanentCityTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PermanentCityTextBox(Properties properties){
PermanentCityTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PermanentCityTextBox(){
return PermanentCityTextBox.getAttribute("value");
}

public void assertText_PermanentCityTextBox(String expectedValue){
Assert.assertEquals(expectedValue, PermanentCityTextBox.getText());
}

public boolean verifyText_PermanentCityTextBox(String expectedValue){
if(PermanentCityTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PermanentCityTextBox(String attributeName, String expectedValue){
if(PermanentCityTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PermanentCityTextBox(WebDriver driver, Properties properties){
if (getElement_PermanentCityTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "PermanentCityTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PermanentCityTextBox(driver, properties)==null) return null;
}
PermanentCityTextBox.isDisplayed();
return PermanentCityTextBox;
}

public WebElement verifyEnabled_PermanentCityTextBox(Properties properties) throws Exception {
try{
PermanentCityTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PermanentCityTextBox.isEnabled()) {
throw new Exception("PermanentCityTextBox is not Enabled");
}
return PermanentCityTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PermanentCityTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "PermanentCityTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PermanentCityTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PermanentCityTextBox).perform();
PermanentCityTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditPermanentCityButton(Properties properties){
EditPermanentCityButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditPermanentCityButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EditPermanentCityButton).click(EditPermanentCityButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditPermanentCityButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EditPermanentCityButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_EditPermanentCityButton(String attributeName, String expectedValue){
if(EditPermanentCityButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EditPermanentCityButton(WebDriver driver, Properties properties){
if (getElement_EditPermanentCityButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "EditPermanentCityButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EditPermanentCityButton(driver, properties)==null) return null;
}
EditPermanentCityButton.isDisplayed();
return EditPermanentCityButton;
}

public WebElement verifyEnabled_EditPermanentCityButton(Properties properties) throws Exception {
try{
EditPermanentCityButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EditPermanentCityButton.isEnabled()) {
throw new Exception("EditPermanentCityButton is not Enabled");
}
return EditPermanentCityButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EditPermanentCityButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "EditPermanentCityButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_PermanentPostalCodeTextBox(String expectedValue, long millis) throws Exception {
PermanentPostalCodeTextBox.clear();
if(expectedValue.trim().length()>0){
PermanentPostalCodeTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_PermanentPostalCodeTextBox(Properties properties){
PermanentPostalCodeTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PermanentPostalCodeTextBox(Properties properties){
PermanentPostalCodeTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PermanentPostalCodeTextBox(){
return PermanentPostalCodeTextBox.getAttribute("value");
}

public void assertText_PermanentPostalCodeTextBox(String expectedValue){
Assert.assertEquals(expectedValue, PermanentPostalCodeTextBox.getText());
}

public boolean verifyText_PermanentPostalCodeTextBox(String expectedValue){
if(PermanentPostalCodeTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PermanentPostalCodeTextBox(String attributeName, String expectedValue){
if(PermanentPostalCodeTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PermanentPostalCodeTextBox(WebDriver driver, Properties properties){
if (getElement_PermanentPostalCodeTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "PermanentPostalCodeTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PermanentPostalCodeTextBox(driver, properties)==null) return null;
}
PermanentPostalCodeTextBox.isDisplayed();
return PermanentPostalCodeTextBox;
}

public WebElement verifyEnabled_PermanentPostalCodeTextBox(Properties properties) throws Exception {
try{
PermanentPostalCodeTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PermanentPostalCodeTextBox.isEnabled()) {
throw new Exception("PermanentPostalCodeTextBox is not Enabled");
}
return PermanentPostalCodeTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PermanentPostalCodeTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "PermanentPostalCodeTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PermanentPostalCodeTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PermanentPostalCodeTextBox).perform();
PermanentPostalCodeTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditPermanentPostalCodeButton(Properties properties){
EditPermanentPostalCodeButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditPermanentPostalCodeButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EditPermanentPostalCodeButton).click(EditPermanentPostalCodeButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditPermanentPostalCodeButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EditPermanentPostalCodeButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_EditPermanentPostalCodeButton(String attributeName, String expectedValue){
if(EditPermanentPostalCodeButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EditPermanentPostalCodeButton(WebDriver driver, Properties properties){
if (getElement_EditPermanentPostalCodeButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "EditPermanentPostalCodeButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EditPermanentPostalCodeButton(driver, properties)==null) return null;
}
EditPermanentPostalCodeButton.isDisplayed();
return EditPermanentPostalCodeButton;
}

public WebElement verifyEnabled_EditPermanentPostalCodeButton(Properties properties) throws Exception {
try{
EditPermanentPostalCodeButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EditPermanentPostalCodeButton.isEnabled()) {
throw new Exception("EditPermanentPostalCodeButton is not Enabled");
}
return EditPermanentPostalCodeButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EditPermanentPostalCodeButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "EditPermanentPostalCodeButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_PermanentCountryTextBox(String expectedValue, long millis) throws Exception {
PermanentCountryTextBox.clear();
if(expectedValue.trim().length()>0){
PermanentCountryTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_PermanentCountryTextBox(Properties properties){
PermanentCountryTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PermanentCountryTextBox(Properties properties){
PermanentCountryTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PermanentCountryTextBox(){
return PermanentCountryTextBox.getAttribute("value");
}

public void assertText_PermanentCountryTextBox(String expectedValue){
Assert.assertEquals(expectedValue, PermanentCountryTextBox.getText());
}

public boolean verifyText_PermanentCountryTextBox(String expectedValue){
if(PermanentCountryTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PermanentCountryTextBox(String attributeName, String expectedValue){
if(PermanentCountryTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PermanentCountryTextBox(WebDriver driver, Properties properties){
if (getElement_PermanentCountryTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "PermanentCountryTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PermanentCountryTextBox(driver, properties)==null) return null;
}
PermanentCountryTextBox.isDisplayed();
return PermanentCountryTextBox;
}

public WebElement verifyEnabled_PermanentCountryTextBox(Properties properties) throws Exception {
try{
PermanentCountryTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PermanentCountryTextBox.isEnabled()) {
throw new Exception("PermanentCountryTextBox is not Enabled");
}
return PermanentCountryTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PermanentCountryTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "PermanentCountryTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PermanentCountryTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PermanentCountryTextBox).perform();
PermanentCountryTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditPermanentCountryButton(Properties properties){
EditPermanentCountryButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditPermanentCountryButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EditPermanentCountryButton).click(EditPermanentCountryButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditPermanentCountryButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EditPermanentCountryButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_EditPermanentCountryButton(String attributeName, String expectedValue){
if(EditPermanentCountryButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EditPermanentCountryButton(WebDriver driver, Properties properties){
if (getElement_EditPermanentCountryButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "EditPermanentCountryButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EditPermanentCountryButton(driver, properties)==null) return null;
}
EditPermanentCountryButton.isDisplayed();
return EditPermanentCountryButton;
}

public WebElement verifyEnabled_EditPermanentCountryButton(Properties properties) throws Exception {
try{
EditPermanentCountryButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EditPermanentCountryButton.isEnabled()) {
throw new Exception("EditPermanentCountryButton is not Enabled");
}
return EditPermanentCountryButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EditPermanentCountryButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "EditPermanentCountryButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_CurrentAddressLabel(Properties properties){
CurrentAddressLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CurrentAddressLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CurrentAddressLabel).click(CurrentAddressLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CurrentAddressLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", CurrentAddressLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_CurrentAddressLabel(){
return CurrentAddressLabel.getText();
}

public void assertText_CurrentAddressLabel(String expectedValue){
Assert.assertEquals(expectedValue, CurrentAddressLabel.getText());
}

public boolean verifyText_CurrentAddressLabel(String expectedValue){
if(CurrentAddressLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CurrentAddressLabel(String attributeName, String expectedValue){
if(CurrentAddressLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CurrentAddressLabel(WebDriver driver, Properties properties){
if (getElement_CurrentAddressLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "CurrentAddressLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CurrentAddressLabel(driver, properties)==null) return null;
}
CurrentAddressLabel.isDisplayed();
return CurrentAddressLabel;
}

public WebElement verifyEnabled_CurrentAddressLabel(Properties properties) throws Exception {
try{
CurrentAddressLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CurrentAddressLabel.isEnabled()) {
throw new Exception("CurrentAddressLabel is not Enabled");
}
return CurrentAddressLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CurrentAddressLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "CurrentAddressLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CurrentAddressLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CurrentAddressLabel).perform();
CurrentAddressLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RHUTextBox(String expectedValue, long millis) throws Exception {
RHUTextBox.clear();
if(expectedValue.trim().length()>0){
RHUTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RHUTextBox(Properties properties){
RHUTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RHUTextBox(Properties properties){
RHUTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RHUTextBox(){
return RHUTextBox.getAttribute("value");
}

public void assertText_RHUTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RHUTextBox.getText());
}

public boolean verifyText_RHUTextBox(String expectedValue){
if(RHUTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RHUTextBox(String attributeName, String expectedValue){
if(RHUTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RHUTextBox(WebDriver driver, Properties properties){
if (getElement_RHUTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "RHUTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RHUTextBox(driver, properties)==null) return null;
}
RHUTextBox.isDisplayed();
return RHUTextBox;
}

public WebElement verifyEnabled_RHUTextBox(Properties properties) throws Exception {
try{
RHUTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RHUTextBox.isEnabled()) {
throw new Exception("RHUTextBox is not Enabled");
}
return RHUTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RHUTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "RHUTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RHUTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RHUTextBox).perform();
RHUTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_CurrentAdditionalAddressTextBox(String expectedValue, long millis) throws Exception {
CurrentAdditionalAddressTextBox.clear();
if(expectedValue.trim().length()>0){
CurrentAdditionalAddressTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_CurrentAdditionalAddressTextBox(Properties properties){
CurrentAdditionalAddressTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CurrentAdditionalAddressTextBox(Properties properties){
CurrentAdditionalAddressTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_CurrentAdditionalAddressTextBox(){
return CurrentAdditionalAddressTextBox.getAttribute("value");
}

public void assertText_CurrentAdditionalAddressTextBox(String expectedValue){
Assert.assertEquals(expectedValue, CurrentAdditionalAddressTextBox.getText());
}

public boolean verifyText_CurrentAdditionalAddressTextBox(String expectedValue){
if(CurrentAdditionalAddressTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CurrentAdditionalAddressTextBox(String attributeName, String expectedValue){
if(CurrentAdditionalAddressTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CurrentAdditionalAddressTextBox(WebDriver driver, Properties properties){
if (getElement_CurrentAdditionalAddressTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "CurrentAdditionalAddressTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CurrentAdditionalAddressTextBox(driver, properties)==null) return null;
}
CurrentAdditionalAddressTextBox.isDisplayed();
return CurrentAdditionalAddressTextBox;
}

public WebElement verifyEnabled_CurrentAdditionalAddressTextBox(Properties properties) throws Exception {
try{
CurrentAdditionalAddressTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CurrentAdditionalAddressTextBox.isEnabled()) {
throw new Exception("CurrentAdditionalAddressTextBox is not Enabled");
}
return CurrentAdditionalAddressTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CurrentAdditionalAddressTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "CurrentAdditionalAddressTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CurrentAdditionalAddressTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CurrentAdditionalAddressTextBox).perform();
CurrentAdditionalAddressTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditCurrentAdditionalAddressButton(Properties properties){
EditCurrentAdditionalAddressButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditCurrentAdditionalAddressButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EditCurrentAdditionalAddressButton).click(EditCurrentAdditionalAddressButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditCurrentAdditionalAddressButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EditCurrentAdditionalAddressButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_EditCurrentAdditionalAddressButton(String attributeName, String expectedValue){
if(EditCurrentAdditionalAddressButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EditCurrentAdditionalAddressButton(WebDriver driver, Properties properties){
if (getElement_EditCurrentAdditionalAddressButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "EditCurrentAdditionalAddressButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EditCurrentAdditionalAddressButton(driver, properties)==null) return null;
}
EditCurrentAdditionalAddressButton.isDisplayed();
return EditCurrentAdditionalAddressButton;
}

public WebElement verifyEnabled_EditCurrentAdditionalAddressButton(Properties properties) throws Exception {
try{
EditCurrentAdditionalAddressButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EditCurrentAdditionalAddressButton.isEnabled()) {
throw new Exception("EditCurrentAdditionalAddressButton is not Enabled");
}
return EditCurrentAdditionalAddressButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EditCurrentAdditionalAddressButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "EditCurrentAdditionalAddressButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_CurrentStreetTextBox(String expectedValue, long millis) throws Exception {
CurrentStreetTextBox.clear();
if(expectedValue.trim().length()>0){
CurrentStreetTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_CurrentStreetTextBox(Properties properties){
CurrentStreetTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CurrentStreetTextBox(Properties properties){
CurrentStreetTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_CurrentStreetTextBox(){
return CurrentStreetTextBox.getAttribute("value");
}

public void assertText_CurrentStreetTextBox(String expectedValue){
Assert.assertEquals(expectedValue, CurrentStreetTextBox.getText());
}

public boolean verifyText_CurrentStreetTextBox(String expectedValue){
if(CurrentStreetTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CurrentStreetTextBox(String attributeName, String expectedValue){
if(CurrentStreetTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CurrentStreetTextBox(WebDriver driver, Properties properties){
if (getElement_CurrentStreetTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "CurrentStreetTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CurrentStreetTextBox(driver, properties)==null) return null;
}
CurrentStreetTextBox.isDisplayed();
return CurrentStreetTextBox;
}

public WebElement verifyEnabled_CurrentStreetTextBox(Properties properties) throws Exception {
try{
CurrentStreetTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CurrentStreetTextBox.isEnabled()) {
throw new Exception("CurrentStreetTextBox is not Enabled");
}
return CurrentStreetTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CurrentStreetTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "CurrentStreetTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CurrentStreetTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CurrentStreetTextBox).perform();
CurrentStreetTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditCurrentStreetButton(Properties properties){
EditCurrentStreetButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditCurrentStreetButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EditCurrentStreetButton).click(EditCurrentStreetButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditCurrentStreetButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EditCurrentStreetButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_EditCurrentStreetButton(String attributeName, String expectedValue){
if(EditCurrentStreetButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EditCurrentStreetButton(WebDriver driver, Properties properties){
if (getElement_EditCurrentStreetButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "EditCurrentStreetButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EditCurrentStreetButton(driver, properties)==null) return null;
}
EditCurrentStreetButton.isDisplayed();
return EditCurrentStreetButton;
}

public WebElement verifyEnabled_EditCurrentStreetButton(Properties properties) throws Exception {
try{
EditCurrentStreetButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EditCurrentStreetButton.isEnabled()) {
throw new Exception("EditCurrentStreetButton is not Enabled");
}
return EditCurrentStreetButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EditCurrentStreetButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "EditCurrentStreetButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_CurrentProvinceTextBox(String expectedValue, long millis) throws Exception {
CurrentProvinceTextBox.clear();
if(expectedValue.trim().length()>0){
CurrentProvinceTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_CurrentProvinceTextBox(Properties properties){
CurrentProvinceTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CurrentProvinceTextBox(Properties properties){
CurrentProvinceTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_CurrentProvinceTextBox(){
return CurrentProvinceTextBox.getAttribute("value");
}

public void assertText_CurrentProvinceTextBox(String expectedValue){
Assert.assertEquals(expectedValue, CurrentProvinceTextBox.getText());
}

public boolean verifyText_CurrentProvinceTextBox(String expectedValue){
if(CurrentProvinceTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CurrentProvinceTextBox(String attributeName, String expectedValue){
if(CurrentProvinceTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CurrentProvinceTextBox(WebDriver driver, Properties properties){
if (getElement_CurrentProvinceTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "CurrentProvinceTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CurrentProvinceTextBox(driver, properties)==null) return null;
}
CurrentProvinceTextBox.isDisplayed();
return CurrentProvinceTextBox;
}

public WebElement verifyEnabled_CurrentProvinceTextBox(Properties properties) throws Exception {
try{
CurrentProvinceTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CurrentProvinceTextBox.isEnabled()) {
throw new Exception("CurrentProvinceTextBox is not Enabled");
}
return CurrentProvinceTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CurrentProvinceTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "CurrentProvinceTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CurrentProvinceTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CurrentProvinceTextBox).perform();
CurrentProvinceTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditCurrentProvinceButton(Properties properties){
EditCurrentProvinceButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditCurrentProvinceButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EditCurrentProvinceButton).click(EditCurrentProvinceButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditCurrentProvinceButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EditCurrentProvinceButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_EditCurrentProvinceButton(String attributeName, String expectedValue){
if(EditCurrentProvinceButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EditCurrentProvinceButton(WebDriver driver, Properties properties){
if (getElement_EditCurrentProvinceButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "EditCurrentProvinceButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EditCurrentProvinceButton(driver, properties)==null) return null;
}
EditCurrentProvinceButton.isDisplayed();
return EditCurrentProvinceButton;
}

public WebElement verifyEnabled_EditCurrentProvinceButton(Properties properties) throws Exception {
try{
EditCurrentProvinceButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EditCurrentProvinceButton.isEnabled()) {
throw new Exception("EditCurrentProvinceButton is not Enabled");
}
return EditCurrentProvinceButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EditCurrentProvinceButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "EditCurrentProvinceButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_CurrentCityTextBox(String expectedValue, long millis) throws Exception {
CurrentCityTextBox.clear();
if(expectedValue.trim().length()>0){
CurrentCityTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_CurrentCityTextBox(Properties properties){
CurrentCityTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CurrentCityTextBox(Properties properties){
CurrentCityTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_CurrentCityTextBox(){
return CurrentCityTextBox.getAttribute("value");
}

public void assertText_CurrentCityTextBox(String expectedValue){
Assert.assertEquals(expectedValue, CurrentCityTextBox.getText());
}

public boolean verifyText_CurrentCityTextBox(String expectedValue){
if(CurrentCityTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CurrentCityTextBox(String attributeName, String expectedValue){
if(CurrentCityTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CurrentCityTextBox(WebDriver driver, Properties properties){
if (getElement_CurrentCityTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "CurrentCityTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CurrentCityTextBox(driver, properties)==null) return null;
}
CurrentCityTextBox.isDisplayed();
return CurrentCityTextBox;
}

public WebElement verifyEnabled_CurrentCityTextBox(Properties properties) throws Exception {
try{
CurrentCityTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CurrentCityTextBox.isEnabled()) {
throw new Exception("CurrentCityTextBox is not Enabled");
}
return CurrentCityTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CurrentCityTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "CurrentCityTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CurrentCityTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CurrentCityTextBox).perform();
CurrentCityTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditCurrentCityButton(Properties properties){
EditCurrentCityButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditCurrentCityButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EditCurrentCityButton).click(EditCurrentCityButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditCurrentCityButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EditCurrentCityButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_EditCurrentCityButton(String attributeName, String expectedValue){
if(EditCurrentCityButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EditCurrentCityButton(WebDriver driver, Properties properties){
if (getElement_EditCurrentCityButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "EditCurrentCityButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EditCurrentCityButton(driver, properties)==null) return null;
}
EditCurrentCityButton.isDisplayed();
return EditCurrentCityButton;
}

public WebElement verifyEnabled_EditCurrentCityButton(Properties properties) throws Exception {
try{
EditCurrentCityButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EditCurrentCityButton.isEnabled()) {
throw new Exception("EditCurrentCityButton is not Enabled");
}
return EditCurrentCityButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EditCurrentCityButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "EditCurrentCityButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_CurrentPostalCodeTextBox(String expectedValue, long millis) throws Exception {
CurrentPostalCodeTextBox.clear();
if(expectedValue.trim().length()>0){
CurrentPostalCodeTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_CurrentPostalCodeTextBox(Properties properties){
CurrentPostalCodeTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CurrentPostalCodeTextBox(Properties properties){
CurrentPostalCodeTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_CurrentPostalCodeTextBox(){
return CurrentPostalCodeTextBox.getAttribute("value");
}

public void assertText_CurrentPostalCodeTextBox(String expectedValue){
Assert.assertEquals(expectedValue, CurrentPostalCodeTextBox.getText());
}

public boolean verifyText_CurrentPostalCodeTextBox(String expectedValue){
if(CurrentPostalCodeTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CurrentPostalCodeTextBox(String attributeName, String expectedValue){
if(CurrentPostalCodeTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CurrentPostalCodeTextBox(WebDriver driver, Properties properties){
if (getElement_CurrentPostalCodeTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "CurrentPostalCodeTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CurrentPostalCodeTextBox(driver, properties)==null) return null;
}
CurrentPostalCodeTextBox.isDisplayed();
return CurrentPostalCodeTextBox;
}

public WebElement verifyEnabled_CurrentPostalCodeTextBox(Properties properties) throws Exception {
try{
CurrentPostalCodeTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CurrentPostalCodeTextBox.isEnabled()) {
throw new Exception("CurrentPostalCodeTextBox is not Enabled");
}
return CurrentPostalCodeTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CurrentPostalCodeTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "CurrentPostalCodeTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CurrentPostalCodeTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CurrentPostalCodeTextBox).perform();
CurrentPostalCodeTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditCurrentPostalCodeButton(Properties properties){
EditCurrentPostalCodeButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditCurrentPostalCodeButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EditCurrentPostalCodeButton).click(EditCurrentPostalCodeButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditCurrentPostalCodeButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EditCurrentPostalCodeButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_EditCurrentPostalCodeButton(String attributeName, String expectedValue){
if(EditCurrentPostalCodeButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EditCurrentPostalCodeButton(WebDriver driver, Properties properties){
if (getElement_EditCurrentPostalCodeButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "EditCurrentPostalCodeButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EditCurrentPostalCodeButton(driver, properties)==null) return null;
}
EditCurrentPostalCodeButton.isDisplayed();
return EditCurrentPostalCodeButton;
}

public WebElement verifyEnabled_EditCurrentPostalCodeButton(Properties properties) throws Exception {
try{
EditCurrentPostalCodeButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EditCurrentPostalCodeButton.isEnabled()) {
throw new Exception("EditCurrentPostalCodeButton is not Enabled");
}
return EditCurrentPostalCodeButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EditCurrentPostalCodeButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "EditCurrentPostalCodeButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_CurrentCountryTextBox(String expectedValue, long millis) throws Exception {
CurrentCountryTextBox.clear();
if(expectedValue.trim().length()>0){
CurrentCountryTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_CurrentCountryTextBox(Properties properties){
CurrentCountryTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CurrentCountryTextBox(Properties properties){
CurrentCountryTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_CurrentCountryTextBox(){
return CurrentCountryTextBox.getAttribute("value");
}

public void assertText_CurrentCountryTextBox(String expectedValue){
Assert.assertEquals(expectedValue, CurrentCountryTextBox.getText());
}

public boolean verifyText_CurrentCountryTextBox(String expectedValue){
if(CurrentCountryTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CurrentCountryTextBox(String attributeName, String expectedValue){
if(CurrentCountryTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CurrentCountryTextBox(WebDriver driver, Properties properties){
if (getElement_CurrentCountryTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "CurrentCountryTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CurrentCountryTextBox(driver, properties)==null) return null;
}
CurrentCountryTextBox.isDisplayed();
return CurrentCountryTextBox;
}

public WebElement verifyEnabled_CurrentCountryTextBox(Properties properties) throws Exception {
try{
CurrentCountryTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CurrentCountryTextBox.isEnabled()) {
throw new Exception("CurrentCountryTextBox is not Enabled");
}
return CurrentCountryTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CurrentCountryTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "CurrentCountryTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CurrentCountryTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CurrentCountryTextBox).perform();
CurrentCountryTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditCurrentCountryButton(Properties properties){
EditCurrentCountryButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditCurrentCountryButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EditCurrentCountryButton).click(EditCurrentCountryButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditCurrentCountryButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EditCurrentCountryButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_EditCurrentCountryButton(String attributeName, String expectedValue){
if(EditCurrentCountryButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EditCurrentCountryButton(WebDriver driver, Properties properties){
if (getElement_EditCurrentCountryButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "EditCurrentCountryButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EditCurrentCountryButton(driver, properties)==null) return null;
}
EditCurrentCountryButton.isDisplayed();
return EditCurrentCountryButton;
}

public WebElement verifyEnabled_EditCurrentCountryButton(Properties properties) throws Exception {
try{
EditCurrentCountryButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EditCurrentCountryButton.isEnabled()) {
throw new Exception("EditCurrentCountryButton is not Enabled");
}
return EditCurrentCountryButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EditCurrentCountryButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "EditCurrentCountryButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_EpidemiologicalInfoLabel(Properties properties){
EpidemiologicalInfoLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EpidemiologicalInfoLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EpidemiologicalInfoLabel).click(EpidemiologicalInfoLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EpidemiologicalInfoLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EpidemiologicalInfoLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_EpidemiologicalInfoLabel(){
return EpidemiologicalInfoLabel.getText();
}

public void assertText_EpidemiologicalInfoLabel(String expectedValue){
Assert.assertEquals(expectedValue, EpidemiologicalInfoLabel.getText());
}

public boolean verifyText_EpidemiologicalInfoLabel(String expectedValue){
if(EpidemiologicalInfoLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_EpidemiologicalInfoLabel(String attributeName, String expectedValue){
if(EpidemiologicalInfoLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EpidemiologicalInfoLabel(WebDriver driver, Properties properties){
if (getElement_EpidemiologicalInfoLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "EpidemiologicalInfoLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EpidemiologicalInfoLabel(driver, properties)==null) return null;
}
EpidemiologicalInfoLabel.isDisplayed();
return EpidemiologicalInfoLabel;
}

public WebElement verifyEnabled_EpidemiologicalInfoLabel(Properties properties) throws Exception {
try{
EpidemiologicalInfoLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EpidemiologicalInfoLabel.isEnabled()) {
throw new Exception("EpidemiologicalInfoLabel is not Enabled");
}
return EpidemiologicalInfoLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EpidemiologicalInfoLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "EpidemiologicalInfoLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_EpidemiologicalInfoLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EpidemiologicalInfoLabel).perform();
EpidemiologicalInfoLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_HadConfirmedExposureCheckBox(String attributeName, String expectedValue){
if(HadConfirmedExposureCheckBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HadConfirmedExposureCheckBox(WebDriver driver, Properties properties){
if (getElement_HadConfirmedExposureCheckBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "HadConfirmedExposureCheckBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_HadConfirmedExposureCheckBox(driver, properties)==null) return null;
}
HadConfirmedExposureCheckBox.isDisplayed();
return HadConfirmedExposureCheckBox;
}

public WebElement verifyEnabled_HadConfirmedExposureCheckBox(Properties properties) throws Exception {
try{
HadConfirmedExposureCheckBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!HadConfirmedExposureCheckBox.isEnabled()) {
throw new Exception("HadConfirmedExposureCheckBox is not Enabled");
}
return HadConfirmedExposureCheckBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HadConfirmedExposureCheckBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "HadConfirmedExposureCheckBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_HadConfirmedExposureCheckBox(Properties properties){
if(!HadConfirmedExposureCheckBox.isSelected()){
HadConfirmedExposureCheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public void deSelect_HadConfirmedExposureCheckBox(Properties properties){
if(HadConfirmedExposureCheckBox.isSelected()){
HadConfirmedExposureCheckBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_HadConfirmedExposureCheckBox(){
return HadConfirmedExposureCheckBox.isSelected();
}

public void click_EditHadConfirmedExposureButton(Properties properties){
EditHadConfirmedExposureButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditHadConfirmedExposureButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EditHadConfirmedExposureButton).click(EditHadConfirmedExposureButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditHadConfirmedExposureButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EditHadConfirmedExposureButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_EditHadConfirmedExposureButton(String attributeName, String expectedValue){
if(EditHadConfirmedExposureButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EditHadConfirmedExposureButton(WebDriver driver, Properties properties){
if (getElement_EditHadConfirmedExposureButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "EditHadConfirmedExposureButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EditHadConfirmedExposureButton(driver, properties)==null) return null;
}
EditHadConfirmedExposureButton.isDisplayed();
return EditHadConfirmedExposureButton;
}

public WebElement verifyEnabled_EditHadConfirmedExposureButton(Properties properties) throws Exception {
try{
EditHadConfirmedExposureButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EditHadConfirmedExposureButton.isEnabled()) {
throw new Exception("EditHadConfirmedExposureButton is not Enabled");
}
return EditHadConfirmedExposureButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EditHadConfirmedExposureButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "EditHadConfirmedExposureButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_TypeOfExposureTextBox(String expectedValue, long millis) throws Exception {
TypeOfExposureTextBox.clear();
if(expectedValue.trim().length()>0){
TypeOfExposureTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_TypeOfExposureTextBox(Properties properties){
TypeOfExposureTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_TypeOfExposureTextBox(Properties properties){
TypeOfExposureTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_TypeOfExposureTextBox(){
return TypeOfExposureTextBox.getAttribute("value");
}

public void assertText_TypeOfExposureTextBox(String expectedValue){
Assert.assertEquals(expectedValue, TypeOfExposureTextBox.getText());
}

public boolean verifyText_TypeOfExposureTextBox(String expectedValue){
if(TypeOfExposureTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_TypeOfExposureTextBox(String attributeName, String expectedValue){
if(TypeOfExposureTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_TypeOfExposureTextBox(WebDriver driver, Properties properties){
if (getElement_TypeOfExposureTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "TypeOfExposureTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_TypeOfExposureTextBox(driver, properties)==null) return null;
}
TypeOfExposureTextBox.isDisplayed();
return TypeOfExposureTextBox;
}

public WebElement verifyEnabled_TypeOfExposureTextBox(Properties properties) throws Exception {
try{
TypeOfExposureTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!TypeOfExposureTextBox.isEnabled()) {
throw new Exception("TypeOfExposureTextBox is not Enabled");
}
return TypeOfExposureTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_TypeOfExposureTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "TypeOfExposureTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_TypeOfExposureTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(TypeOfExposureTextBox).perform();
TypeOfExposureTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditTypeOfExposureButton(Properties properties){
EditTypeOfExposureButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditTypeOfExposureButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EditTypeOfExposureButton).click(EditTypeOfExposureButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditTypeOfExposureButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EditTypeOfExposureButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_EditTypeOfExposureButton(String attributeName, String expectedValue){
if(EditTypeOfExposureButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EditTypeOfExposureButton(WebDriver driver, Properties properties){
if (getElement_EditTypeOfExposureButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "EditTypeOfExposureButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EditTypeOfExposureButton(driver, properties)==null) return null;
}
EditTypeOfExposureButton.isDisplayed();
return EditTypeOfExposureButton;
}

public WebElement verifyEnabled_EditTypeOfExposureButton(Properties properties) throws Exception {
try{
EditTypeOfExposureButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EditTypeOfExposureButton.isEnabled()) {
throw new Exception("EditTypeOfExposureButton is not Enabled");
}
return EditTypeOfExposureButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EditTypeOfExposureButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "EditTypeOfExposureButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_EpidemiologiclinkageTextBox(String expectedValue, long millis) throws Exception {
EpidemiologiclinkageTextBox.clear();
if(expectedValue.trim().length()>0){
EpidemiologiclinkageTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_EpidemiologiclinkageTextBox(Properties properties){
EpidemiologiclinkageTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EpidemiologiclinkageTextBox(Properties properties){
EpidemiologiclinkageTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_EpidemiologiclinkageTextBox(){
return EpidemiologiclinkageTextBox.getAttribute("value");
}

public void assertText_EpidemiologiclinkageTextBox(String expectedValue){
Assert.assertEquals(expectedValue, EpidemiologiclinkageTextBox.getText());
}

public boolean verifyText_EpidemiologiclinkageTextBox(String expectedValue){
if(EpidemiologiclinkageTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_EpidemiologiclinkageTextBox(String attributeName, String expectedValue){
if(EpidemiologiclinkageTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EpidemiologiclinkageTextBox(WebDriver driver, Properties properties){
if (getElement_EpidemiologiclinkageTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "EpidemiologiclinkageTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EpidemiologiclinkageTextBox(driver, properties)==null) return null;
}
EpidemiologiclinkageTextBox.isDisplayed();
return EpidemiologiclinkageTextBox;
}

public WebElement verifyEnabled_EpidemiologiclinkageTextBox(Properties properties) throws Exception {
try{
EpidemiologiclinkageTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EpidemiologiclinkageTextBox.isEnabled()) {
throw new Exception("EpidemiologiclinkageTextBox is not Enabled");
}
return EpidemiologiclinkageTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EpidemiologiclinkageTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "EpidemiologiclinkageTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_EpidemiologiclinkageTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EpidemiologiclinkageTextBox).perform();
EpidemiologiclinkageTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditEpidemiologiclinkageButton(Properties properties){
EditEpidemiologiclinkageButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditEpidemiologiclinkageButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EditEpidemiologiclinkageButton).click(EditEpidemiologiclinkageButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditEpidemiologiclinkageButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EditEpidemiologiclinkageButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_EditEpidemiologiclinkageButton(String attributeName, String expectedValue){
if(EditEpidemiologiclinkageButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EditEpidemiologiclinkageButton(WebDriver driver, Properties properties){
if (getElement_EditEpidemiologiclinkageButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "EditEpidemiologiclinkageButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EditEpidemiologiclinkageButton(driver, properties)==null) return null;
}
EditEpidemiologiclinkageButton.isDisplayed();
return EditEpidemiologiclinkageButton;
}

public WebElement verifyEnabled_EditEpidemiologiclinkageButton(Properties properties) throws Exception {
try{
EditEpidemiologiclinkageButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EditEpidemiologiclinkageButton.isEnabled()) {
throw new Exception("EditEpidemiologiclinkageButton is not Enabled");
}
return EditEpidemiologiclinkageButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EditEpidemiologiclinkageButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "EditEpidemiologiclinkageButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_EpidemiologiclinkStatusTextBox(String expectedValue, long millis) throws Exception {
EpidemiologiclinkStatusTextBox.clear();
if(expectedValue.trim().length()>0){
EpidemiologiclinkStatusTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_EpidemiologiclinkStatusTextBox(Properties properties){
EpidemiologiclinkStatusTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EpidemiologiclinkStatusTextBox(Properties properties){
EpidemiologiclinkStatusTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_EpidemiologiclinkStatusTextBox(){
return EpidemiologiclinkStatusTextBox.getAttribute("value");
}

public void assertText_EpidemiologiclinkStatusTextBox(String expectedValue){
Assert.assertEquals(expectedValue, EpidemiologiclinkStatusTextBox.getText());
}

public boolean verifyText_EpidemiologiclinkStatusTextBox(String expectedValue){
if(EpidemiologiclinkStatusTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_EpidemiologiclinkStatusTextBox(String attributeName, String expectedValue){
if(EpidemiologiclinkStatusTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EpidemiologiclinkStatusTextBox(WebDriver driver, Properties properties){
if (getElement_EpidemiologiclinkStatusTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "EpidemiologiclinkStatusTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EpidemiologiclinkStatusTextBox(driver, properties)==null) return null;
}
EpidemiologiclinkStatusTextBox.isDisplayed();
return EpidemiologiclinkStatusTextBox;
}

public WebElement verifyEnabled_EpidemiologiclinkStatusTextBox(Properties properties) throws Exception {
try{
EpidemiologiclinkStatusTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EpidemiologiclinkStatusTextBox.isEnabled()) {
throw new Exception("EpidemiologiclinkStatusTextBox is not Enabled");
}
return EpidemiologiclinkStatusTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EpidemiologiclinkStatusTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "EpidemiologiclinkStatusTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_EpidemiologiclinkStatusTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EpidemiologiclinkStatusTextBox).perform();
EpidemiologiclinkStatusTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditEpidemiologiclinkStatusButton(Properties properties){
EditEpidemiologiclinkStatusButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditEpidemiologiclinkStatusButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EditEpidemiologiclinkStatusButton).click(EditEpidemiologiclinkStatusButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditEpidemiologiclinkStatusButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EditEpidemiologiclinkStatusButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_EditEpidemiologiclinkStatusButton(String attributeName, String expectedValue){
if(EditEpidemiologiclinkStatusButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EditEpidemiologiclinkStatusButton(WebDriver driver, Properties properties){
if (getElement_EditEpidemiologiclinkStatusButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "EditEpidemiologiclinkStatusButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EditEpidemiologiclinkStatusButton(driver, properties)==null) return null;
}
EditEpidemiologiclinkStatusButton.isDisplayed();
return EditEpidemiologiclinkStatusButton;
}

public WebElement verifyEnabled_EditEpidemiologiclinkStatusButton(Properties properties) throws Exception {
try{
EditEpidemiologiclinkStatusButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EditEpidemiologiclinkStatusButton.isEnabled()) {
throw new Exception("EditEpidemiologiclinkStatusButton is not Enabled");
}
return EditEpidemiologiclinkStatusButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EditEpidemiologiclinkStatusButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "EditEpidemiologiclinkStatusButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_RePositiveTextBox(String expectedValue, long millis) throws Exception {
RePositiveTextBox.clear();
if(expectedValue.trim().length()>0){
RePositiveTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RePositiveTextBox(Properties properties){
RePositiveTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RePositiveTextBox(Properties properties){
RePositiveTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RePositiveTextBox(){
return RePositiveTextBox.getAttribute("value");
}

public void assertText_RePositiveTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RePositiveTextBox.getText());
}

public boolean verifyText_RePositiveTextBox(String expectedValue){
if(RePositiveTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RePositiveTextBox(String attributeName, String expectedValue){
if(RePositiveTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RePositiveTextBox(WebDriver driver, Properties properties){
if (getElement_RePositiveTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "RePositiveTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RePositiveTextBox(driver, properties)==null) return null;
}
RePositiveTextBox.isDisplayed();
return RePositiveTextBox;
}

public WebElement verifyEnabled_RePositiveTextBox(Properties properties) throws Exception {
try{
RePositiveTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RePositiveTextBox.isEnabled()) {
throw new Exception("RePositiveTextBox is not Enabled");
}
return RePositiveTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RePositiveTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "RePositiveTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RePositiveTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RePositiveTextBox).perform();
RePositiveTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditRePositiveButton(Properties properties){
EditRePositiveButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditRePositiveButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EditRePositiveButton).click(EditRePositiveButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditRePositiveButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EditRePositiveButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_EditRePositiveButton(String attributeName, String expectedValue){
if(EditRePositiveButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EditRePositiveButton(WebDriver driver, Properties properties){
if (getElement_EditRePositiveButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "EditRePositiveButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EditRePositiveButton(driver, properties)==null) return null;
}
EditRePositiveButton.isDisplayed();
return EditRePositiveButton;
}

public WebElement verifyEnabled_EditRePositiveButton(Properties properties) throws Exception {
try{
EditRePositiveButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EditRePositiveButton.isEnabled()) {
throw new Exception("EditRePositiveButton is not Enabled");
}
return EditRePositiveButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EditRePositiveButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "EditRePositiveButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_RemotePositiveTextBox(String expectedValue, long millis) throws Exception {
RemotePositiveTextBox.clear();
if(expectedValue.trim().length()>0){
RemotePositiveTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RemotePositiveTextBox(Properties properties){
RemotePositiveTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RemotePositiveTextBox(Properties properties){
RemotePositiveTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RemotePositiveTextBox(){
return RemotePositiveTextBox.getAttribute("value");
}

public void assertText_RemotePositiveTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RemotePositiveTextBox.getText());
}

public boolean verifyText_RemotePositiveTextBox(String expectedValue){
if(RemotePositiveTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RemotePositiveTextBox(String attributeName, String expectedValue){
if(RemotePositiveTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RemotePositiveTextBox(WebDriver driver, Properties properties){
if (getElement_RemotePositiveTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "RemotePositiveTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RemotePositiveTextBox(driver, properties)==null) return null;
}
RemotePositiveTextBox.isDisplayed();
return RemotePositiveTextBox;
}

public WebElement verifyEnabled_RemotePositiveTextBox(Properties properties) throws Exception {
try{
RemotePositiveTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RemotePositiveTextBox.isEnabled()) {
throw new Exception("RemotePositiveTextBox is not Enabled");
}
return RemotePositiveTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RemotePositiveTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "RemotePositiveTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RemotePositiveTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RemotePositiveTextBox).perform();
RemotePositiveTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditRemotePositiveButton(Properties properties){
EditRemotePositiveButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditRemotePositiveButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EditRemotePositiveButton).click(EditRemotePositiveButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditRemotePositiveButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EditRemotePositiveButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_EditRemotePositiveButton(String attributeName, String expectedValue){
if(EditRemotePositiveButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EditRemotePositiveButton(WebDriver driver, Properties properties){
if (getElement_EditRemotePositiveButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "EditRemotePositiveButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EditRemotePositiveButton(driver, properties)==null) return null;
}
EditRemotePositiveButton.isDisplayed();
return EditRemotePositiveButton;
}

public WebElement verifyEnabled_EditRemotePositiveButton(Properties properties) throws Exception {
try{
EditRemotePositiveButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EditRemotePositiveButton.isEnabled()) {
throw new Exception("EditRemotePositiveButton is not Enabled");
}
return EditRemotePositiveButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EditRemotePositiveButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "EditRemotePositiveButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_InvestigationClosureLabel(Properties properties){
InvestigationClosureLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_InvestigationClosureLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(InvestigationClosureLabel).click(InvestigationClosureLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_InvestigationClosureLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", InvestigationClosureLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_InvestigationClosureLabel(){
return InvestigationClosureLabel.getText();
}

public void assertText_InvestigationClosureLabel(String expectedValue){
Assert.assertEquals(expectedValue, InvestigationClosureLabel.getText());
}

public boolean verifyText_InvestigationClosureLabel(String expectedValue){
if(InvestigationClosureLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_InvestigationClosureLabel(String attributeName, String expectedValue){
if(InvestigationClosureLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_InvestigationClosureLabel(WebDriver driver, Properties properties){
if (getElement_InvestigationClosureLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "InvestigationClosureLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_InvestigationClosureLabel(driver, properties)==null) return null;
}
InvestigationClosureLabel.isDisplayed();
return InvestigationClosureLabel;
}

public WebElement verifyEnabled_InvestigationClosureLabel(Properties properties) throws Exception {
try{
InvestigationClosureLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!InvestigationClosureLabel.isEnabled()) {
throw new Exception("InvestigationClosureLabel is not Enabled");
}
return InvestigationClosureLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_InvestigationClosureLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "InvestigationClosureLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_InvestigationClosureLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(InvestigationClosureLabel).perform();
InvestigationClosureLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_ClosedReasonTextBox(String expectedValue, long millis) throws Exception {
ClosedReasonTextBox.clear();
if(expectedValue.trim().length()>0){
ClosedReasonTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ClosedReasonTextBox(Properties properties){
ClosedReasonTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClosedReasonTextBox(Properties properties){
ClosedReasonTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ClosedReasonTextBox(){
return ClosedReasonTextBox.getAttribute("value");
}

public void assertText_ClosedReasonTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ClosedReasonTextBox.getText());
}

public boolean verifyText_ClosedReasonTextBox(String expectedValue){
if(ClosedReasonTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ClosedReasonTextBox(String attributeName, String expectedValue){
if(ClosedReasonTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClosedReasonTextBox(WebDriver driver, Properties properties){
if (getElement_ClosedReasonTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "ClosedReasonTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClosedReasonTextBox(driver, properties)==null) return null;
}
ClosedReasonTextBox.isDisplayed();
return ClosedReasonTextBox;
}

public WebElement verifyEnabled_ClosedReasonTextBox(Properties properties) throws Exception {
try{
ClosedReasonTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClosedReasonTextBox.isEnabled()) {
throw new Exception("ClosedReasonTextBox is not Enabled");
}
return ClosedReasonTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClosedReasonTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "ClosedReasonTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClosedReasonTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClosedReasonTextBox).perform();
ClosedReasonTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditClosedReasonButton(Properties properties){
EditClosedReasonButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditClosedReasonButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EditClosedReasonButton).click(EditClosedReasonButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditClosedReasonButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EditClosedReasonButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_EditClosedReasonButton(String attributeName, String expectedValue){
if(EditClosedReasonButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EditClosedReasonButton(WebDriver driver, Properties properties){
if (getElement_EditClosedReasonButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "EditClosedReasonButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EditClosedReasonButton(driver, properties)==null) return null;
}
EditClosedReasonButton.isDisplayed();
return EditClosedReasonButton;
}

public WebElement verifyEnabled_EditClosedReasonButton(Properties properties) throws Exception {
try{
EditClosedReasonButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EditClosedReasonButton.isEnabled()) {
throw new Exception("EditClosedReasonButton is not Enabled");
}
return EditClosedReasonButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EditClosedReasonButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "EditClosedReasonButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_ClosedReasonOtherTextBox(String expectedValue, long millis) throws Exception {
ClosedReasonOtherTextBox.clear();
if(expectedValue.trim().length()>0){
ClosedReasonOtherTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ClosedReasonOtherTextBox(Properties properties){
ClosedReasonOtherTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClosedReasonOtherTextBox(Properties properties){
ClosedReasonOtherTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ClosedReasonOtherTextBox(){
return ClosedReasonOtherTextBox.getAttribute("value");
}

public void assertText_ClosedReasonOtherTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ClosedReasonOtherTextBox.getText());
}

public boolean verifyText_ClosedReasonOtherTextBox(String expectedValue){
if(ClosedReasonOtherTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ClosedReasonOtherTextBox(String attributeName, String expectedValue){
if(ClosedReasonOtherTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClosedReasonOtherTextBox(WebDriver driver, Properties properties){
if (getElement_ClosedReasonOtherTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "ClosedReasonOtherTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClosedReasonOtherTextBox(driver, properties)==null) return null;
}
ClosedReasonOtherTextBox.isDisplayed();
return ClosedReasonOtherTextBox;
}

public WebElement verifyEnabled_ClosedReasonOtherTextBox(Properties properties) throws Exception {
try{
ClosedReasonOtherTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClosedReasonOtherTextBox.isEnabled()) {
throw new Exception("ClosedReasonOtherTextBox is not Enabled");
}
return ClosedReasonOtherTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClosedReasonOtherTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "ClosedReasonOtherTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClosedReasonOtherTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClosedReasonOtherTextBox).perform();
ClosedReasonOtherTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditClosedReasonOtherButton(Properties properties){
EditClosedReasonOtherButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditClosedReasonOtherButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EditClosedReasonOtherButton).click(EditClosedReasonOtherButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditClosedReasonOtherButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EditClosedReasonOtherButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_EditClosedReasonOtherButton(String attributeName, String expectedValue){
if(EditClosedReasonOtherButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EditClosedReasonOtherButton(WebDriver driver, Properties properties){
if (getElement_EditClosedReasonOtherButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "EditClosedReasonOtherButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EditClosedReasonOtherButton(driver, properties)==null) return null;
}
EditClosedReasonOtherButton.isDisplayed();
return EditClosedReasonOtherButton;
}

public WebElement verifyEnabled_EditClosedReasonOtherButton(Properties properties) throws Exception {
try{
EditClosedReasonOtherButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EditClosedReasonOtherButton.isEnabled()) {
throw new Exception("EditClosedReasonOtherButton is not Enabled");
}
return EditClosedReasonOtherButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EditClosedReasonOtherButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "EditClosedReasonOtherButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_DateTimeClosedTextBox(String expectedValue, long millis) throws Exception {
DateTimeClosedTextBox.clear();
if(expectedValue.trim().length()>0){
DateTimeClosedTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_DateTimeClosedTextBox(Properties properties){
DateTimeClosedTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DateTimeClosedTextBox(Properties properties){
DateTimeClosedTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_DateTimeClosedTextBox(){
return DateTimeClosedTextBox.getAttribute("value");
}

public void assertText_DateTimeClosedTextBox(String expectedValue){
Assert.assertEquals(expectedValue, DateTimeClosedTextBox.getText());
}

public boolean verifyText_DateTimeClosedTextBox(String expectedValue){
if(DateTimeClosedTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DateTimeClosedTextBox(String attributeName, String expectedValue){
if(DateTimeClosedTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DateTimeClosedTextBox(WebDriver driver, Properties properties){
if (getElement_DateTimeClosedTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "DateTimeClosedTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DateTimeClosedTextBox(driver, properties)==null) return null;
}
DateTimeClosedTextBox.isDisplayed();
return DateTimeClosedTextBox;
}

public WebElement verifyEnabled_DateTimeClosedTextBox(Properties properties) throws Exception {
try{
DateTimeClosedTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DateTimeClosedTextBox.isEnabled()) {
throw new Exception("DateTimeClosedTextBox is not Enabled");
}
return DateTimeClosedTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DateTimeClosedTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "DateTimeClosedTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DateTimeClosedTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DateTimeClosedTextBox).perform();
DateTimeClosedTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_InvestigationClosureStatusTextBox(String expectedValue, long millis) throws Exception {
InvestigationClosureStatusTextBox.clear();
if(expectedValue.trim().length()>0){
InvestigationClosureStatusTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_InvestigationClosureStatusTextBox(Properties properties){
InvestigationClosureStatusTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_InvestigationClosureStatusTextBox(Properties properties){
InvestigationClosureStatusTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_InvestigationClosureStatusTextBox(){
return InvestigationClosureStatusTextBox.getAttribute("value");
}

public void assertText_InvestigationClosureStatusTextBox(String expectedValue){
Assert.assertEquals(expectedValue, InvestigationClosureStatusTextBox.getText());
}

public boolean verifyText_InvestigationClosureStatusTextBox(String expectedValue){
if(InvestigationClosureStatusTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_InvestigationClosureStatusTextBox(String attributeName, String expectedValue){
if(InvestigationClosureStatusTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_InvestigationClosureStatusTextBox(WebDriver driver, Properties properties){
if (getElement_InvestigationClosureStatusTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "InvestigationClosureStatusTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_InvestigationClosureStatusTextBox(driver, properties)==null) return null;
}
InvestigationClosureStatusTextBox.isDisplayed();
return InvestigationClosureStatusTextBox;
}

public WebElement verifyEnabled_InvestigationClosureStatusTextBox(Properties properties) throws Exception {
try{
InvestigationClosureStatusTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!InvestigationClosureStatusTextBox.isEnabled()) {
throw new Exception("InvestigationClosureStatusTextBox is not Enabled");
}
return InvestigationClosureStatusTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_InvestigationClosureStatusTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "InvestigationClosureStatusTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_InvestigationClosureStatusTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(InvestigationClosureStatusTextBox).perform();
InvestigationClosureStatusTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditInvestigationClosureStatusButton(Properties properties){
EditInvestigationClosureStatusButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditInvestigationClosureStatusButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EditInvestigationClosureStatusButton).click(EditInvestigationClosureStatusButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditInvestigationClosureStatusButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EditInvestigationClosureStatusButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_EditInvestigationClosureStatusButton(String attributeName, String expectedValue){
if(EditInvestigationClosureStatusButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EditInvestigationClosureStatusButton(WebDriver driver, Properties properties){
if (getElement_EditInvestigationClosureStatusButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "EditInvestigationClosureStatusButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EditInvestigationClosureStatusButton(driver, properties)==null) return null;
}
EditInvestigationClosureStatusButton.isDisplayed();
return EditInvestigationClosureStatusButton;
}

public WebElement verifyEnabled_EditInvestigationClosureStatusButton(Properties properties) throws Exception {
try{
EditInvestigationClosureStatusButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EditInvestigationClosureStatusButton.isEnabled()) {
throw new Exception("EditInvestigationClosureStatusButton is not Enabled");
}
return EditInvestigationClosureStatusButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EditInvestigationClosureStatusButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "EditInvestigationClosureStatusButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_OutcomeTextBox(String expectedValue, long millis) throws Exception {
OutcomeTextBox.clear();
if(expectedValue.trim().length()>0){
OutcomeTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_OutcomeTextBox(Properties properties){
OutcomeTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OutcomeTextBox(Properties properties){
OutcomeTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_OutcomeTextBox(){
return OutcomeTextBox.getAttribute("value");
}

public void assertText_OutcomeTextBox(String expectedValue){
Assert.assertEquals(expectedValue, OutcomeTextBox.getText());
}

public boolean verifyText_OutcomeTextBox(String expectedValue){
if(OutcomeTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_OutcomeTextBox(String attributeName, String expectedValue){
if(OutcomeTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OutcomeTextBox(WebDriver driver, Properties properties){
if (getElement_OutcomeTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "OutcomeTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_OutcomeTextBox(driver, properties)==null) return null;
}
OutcomeTextBox.isDisplayed();
return OutcomeTextBox;
}

public WebElement verifyEnabled_OutcomeTextBox(Properties properties) throws Exception {
try{
OutcomeTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!OutcomeTextBox.isEnabled()) {
throw new Exception("OutcomeTextBox is not Enabled");
}
return OutcomeTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_OutcomeTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "OutcomeTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_OutcomeTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(OutcomeTextBox).perform();
OutcomeTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditOutcomeButton(Properties properties){
EditOutcomeButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditOutcomeButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EditOutcomeButton).click(EditOutcomeButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditOutcomeButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EditOutcomeButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_EditOutcomeButton(String attributeName, String expectedValue){
if(EditOutcomeButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EditOutcomeButton(WebDriver driver, Properties properties){
if (getElement_EditOutcomeButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "EditOutcomeButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EditOutcomeButton(driver, properties)==null) return null;
}
EditOutcomeButton.isDisplayed();
return EditOutcomeButton;
}

public WebElement verifyEnabled_EditOutcomeButton(Properties properties) throws Exception {
try{
EditOutcomeButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EditOutcomeButton.isEnabled()) {
throw new Exception("EditOutcomeButton is not Enabled");
}
return EditOutcomeButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EditOutcomeButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "EditOutcomeButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_OutcomeDateTextBox(String expectedValue, long millis) throws Exception {
OutcomeDateTextBox.clear();
if(expectedValue.trim().length()>0){
OutcomeDateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_OutcomeDateTextBox(Properties properties){
OutcomeDateTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OutcomeDateTextBox(Properties properties){
OutcomeDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_OutcomeDateTextBox(){
return OutcomeDateTextBox.getAttribute("value");
}

public void assertText_OutcomeDateTextBox(String expectedValue){
Assert.assertEquals(expectedValue, OutcomeDateTextBox.getText());
}

public boolean verifyText_OutcomeDateTextBox(String expectedValue){
if(OutcomeDateTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_OutcomeDateTextBox(String attributeName, String expectedValue){
if(OutcomeDateTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OutcomeDateTextBox(WebDriver driver, Properties properties){
if (getElement_OutcomeDateTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "OutcomeDateTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_OutcomeDateTextBox(driver, properties)==null) return null;
}
OutcomeDateTextBox.isDisplayed();
return OutcomeDateTextBox;
}

public WebElement verifyEnabled_OutcomeDateTextBox(Properties properties) throws Exception {
try{
OutcomeDateTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!OutcomeDateTextBox.isEnabled()) {
throw new Exception("OutcomeDateTextBox is not Enabled");
}
return OutcomeDateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_OutcomeDateTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "OutcomeDateTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_OutcomeDateTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(OutcomeDateTextBox).perform();
OutcomeDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditOutcomeDateButton(Properties properties){
EditOutcomeDateButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditOutcomeDateButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EditOutcomeDateButton).click(EditOutcomeDateButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditOutcomeDateButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EditOutcomeDateButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_EditOutcomeDateButton(String attributeName, String expectedValue){
if(EditOutcomeDateButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EditOutcomeDateButton(WebDriver driver, Properties properties){
if (getElement_EditOutcomeDateButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "EditOutcomeDateButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EditOutcomeDateButton(driver, properties)==null) return null;
}
EditOutcomeDateButton.isDisplayed();
return EditOutcomeDateButton;
}

public WebElement verifyEnabled_EditOutcomeDateButton(Properties properties) throws Exception {
try{
EditOutcomeDateButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EditOutcomeDateButton.isEnabled()) {
throw new Exception("EditOutcomeDateButton is not Enabled");
}
return EditOutcomeDateButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EditOutcomeDateButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "EditOutcomeDateButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_TypeOfDeathTextBox(String expectedValue, long millis) throws Exception {
TypeOfDeathTextBox.clear();
if(expectedValue.trim().length()>0){
TypeOfDeathTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_TypeOfDeathTextBox(Properties properties){
TypeOfDeathTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_TypeOfDeathTextBox(Properties properties){
TypeOfDeathTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_TypeOfDeathTextBox(){
return TypeOfDeathTextBox.getAttribute("value");
}

public void assertText_TypeOfDeathTextBox(String expectedValue){
Assert.assertEquals(expectedValue, TypeOfDeathTextBox.getText());
}

public boolean verifyText_TypeOfDeathTextBox(String expectedValue){
if(TypeOfDeathTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_TypeOfDeathTextBox(String attributeName, String expectedValue){
if(TypeOfDeathTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_TypeOfDeathTextBox(WebDriver driver, Properties properties){
if (getElement_TypeOfDeathTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "TypeOfDeathTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_TypeOfDeathTextBox(driver, properties)==null) return null;
}
TypeOfDeathTextBox.isDisplayed();
return TypeOfDeathTextBox;
}

public WebElement verifyEnabled_TypeOfDeathTextBox(Properties properties) throws Exception {
try{
TypeOfDeathTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!TypeOfDeathTextBox.isEnabled()) {
throw new Exception("TypeOfDeathTextBox is not Enabled");
}
return TypeOfDeathTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_TypeOfDeathTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "TypeOfDeathTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_TypeOfDeathTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(TypeOfDeathTextBox).perform();
TypeOfDeathTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditTypeOfDeathButton(Properties properties){
EditTypeOfDeathButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditTypeOfDeathButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EditTypeOfDeathButton).click(EditTypeOfDeathButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditTypeOfDeathButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EditTypeOfDeathButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_EditTypeOfDeathButton(String attributeName, String expectedValue){
if(EditTypeOfDeathButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EditTypeOfDeathButton(WebDriver driver, Properties properties){
if (getElement_EditTypeOfDeathButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "EditTypeOfDeathButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EditTypeOfDeathButton(driver, properties)==null) return null;
}
EditTypeOfDeathButton.isDisplayed();
return EditTypeOfDeathButton;
}

public WebElement verifyEnabled_EditTypeOfDeathButton(Properties properties) throws Exception {
try{
EditTypeOfDeathButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EditTypeOfDeathButton.isEnabled()) {
throw new Exception("EditTypeOfDeathButton is not Enabled");
}
return EditTypeOfDeathButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EditTypeOfDeathButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "EditTypeOfDeathButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_DateOfDeathTextBox(String expectedValue, long millis) throws Exception {
DateOfDeathTextBox.clear();
if(expectedValue.trim().length()>0){
DateOfDeathTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_DateOfDeathTextBox(Properties properties){
DateOfDeathTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DateOfDeathTextBox(Properties properties){
DateOfDeathTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_DateOfDeathTextBox(){
return DateOfDeathTextBox.getAttribute("value");
}

public void assertText_DateOfDeathTextBox(String expectedValue){
Assert.assertEquals(expectedValue, DateOfDeathTextBox.getText());
}

public boolean verifyText_DateOfDeathTextBox(String expectedValue){
if(DateOfDeathTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DateOfDeathTextBox(String attributeName, String expectedValue){
if(DateOfDeathTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DateOfDeathTextBox(WebDriver driver, Properties properties){
if (getElement_DateOfDeathTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "DateOfDeathTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DateOfDeathTextBox(driver, properties)==null) return null;
}
DateOfDeathTextBox.isDisplayed();
return DateOfDeathTextBox;
}

public WebElement verifyEnabled_DateOfDeathTextBox(Properties properties) throws Exception {
try{
DateOfDeathTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DateOfDeathTextBox.isEnabled()) {
throw new Exception("DateOfDeathTextBox is not Enabled");
}
return DateOfDeathTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DateOfDeathTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "DateOfDeathTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DateOfDeathTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DateOfDeathTextBox).perform();
DateOfDeathTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditDateOfDeathButton(Properties properties){
EditDateOfDeathButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditDateOfDeathButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EditDateOfDeathButton).click(EditDateOfDeathButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditDateOfDeathButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EditDateOfDeathButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_EditDateOfDeathButton(String attributeName, String expectedValue){
if(EditDateOfDeathButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EditDateOfDeathButton(WebDriver driver, Properties properties){
if (getElement_EditDateOfDeathButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "EditDateOfDeathButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EditDateOfDeathButton(driver, properties)==null) return null;
}
EditDateOfDeathButton.isDisplayed();
return EditDateOfDeathButton;
}

public WebElement verifyEnabled_EditDateOfDeathButton(Properties properties) throws Exception {
try{
EditDateOfDeathButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EditDateOfDeathButton.isEnabled()) {
throw new Exception("EditDateOfDeathButton is not Enabled");
}
return EditDateOfDeathButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EditDateOfDeathButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "EditDateOfDeathButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_SystemInfoLabel(Properties properties){
SystemInfoLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SystemInfoLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SystemInfoLabel).click(SystemInfoLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SystemInfoLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SystemInfoLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SystemInfoLabel(){
return SystemInfoLabel.getText();
}

public void assertText_SystemInfoLabel(String expectedValue){
Assert.assertEquals(expectedValue, SystemInfoLabel.getText());
}

public boolean verifyText_SystemInfoLabel(String expectedValue){
if(SystemInfoLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SystemInfoLabel(String attributeName, String expectedValue){
if(SystemInfoLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SystemInfoLabel(WebDriver driver, Properties properties){
if (getElement_SystemInfoLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "SystemInfoLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SystemInfoLabel(driver, properties)==null) return null;
}
SystemInfoLabel.isDisplayed();
return SystemInfoLabel;
}

public WebElement verifyEnabled_SystemInfoLabel(Properties properties) throws Exception {
try{
SystemInfoLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SystemInfoLabel.isEnabled()) {
throw new Exception("SystemInfoLabel is not Enabled");
}
return SystemInfoLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SystemInfoLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "SystemInfoLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SystemInfoLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SystemInfoLabel).perform();
SystemInfoLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_InvestigationOwnerTextBox(String expectedValue, long millis) throws Exception {
InvestigationOwnerTextBox.clear();
if(expectedValue.trim().length()>0){
InvestigationOwnerTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_InvestigationOwnerTextBox(Properties properties){
InvestigationOwnerTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_InvestigationOwnerTextBox(Properties properties){
InvestigationOwnerTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_InvestigationOwnerTextBox(){
return InvestigationOwnerTextBox.getAttribute("value");
}

public void assertText_InvestigationOwnerTextBox(String expectedValue){
Assert.assertEquals(expectedValue, InvestigationOwnerTextBox.getText());
}

public boolean verifyText_InvestigationOwnerTextBox(String expectedValue){
if(InvestigationOwnerTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_InvestigationOwnerTextBox(String attributeName, String expectedValue){
if(InvestigationOwnerTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_InvestigationOwnerTextBox(WebDriver driver, Properties properties){
if (getElement_InvestigationOwnerTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "InvestigationOwnerTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_InvestigationOwnerTextBox(driver, properties)==null) return null;
}
InvestigationOwnerTextBox.isDisplayed();
return InvestigationOwnerTextBox;
}

public WebElement verifyEnabled_InvestigationOwnerTextBox(Properties properties) throws Exception {
try{
InvestigationOwnerTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!InvestigationOwnerTextBox.isEnabled()) {
throw new Exception("InvestigationOwnerTextBox is not Enabled");
}
return InvestigationOwnerTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_InvestigationOwnerTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "InvestigationOwnerTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_InvestigationOwnerTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(InvestigationOwnerTextBox).perform();
InvestigationOwnerTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ChangeOwnerButton(Properties properties){
ChangeOwnerButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ChangeOwnerButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ChangeOwnerButton).click(ChangeOwnerButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ChangeOwnerButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ChangeOwnerButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ChangeOwnerButton(String attributeName, String expectedValue){
if(ChangeOwnerButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ChangeOwnerButton(WebDriver driver, Properties properties){
if (getElement_ChangeOwnerButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "ChangeOwnerButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ChangeOwnerButton(driver, properties)==null) return null;
}
ChangeOwnerButton.isDisplayed();
return ChangeOwnerButton;
}

public WebElement verifyEnabled_ChangeOwnerButton(Properties properties) throws Exception {
try{
ChangeOwnerButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ChangeOwnerButton.isEnabled()) {
throw new Exception("ChangeOwnerButton is not Enabled");
}
return ChangeOwnerButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ChangeOwnerButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "ChangeOwnerButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_ContactNameTextBox(String expectedValue, long millis) throws Exception {
ContactNameTextBox.clear();
if(expectedValue.trim().length()>0){
ContactNameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ContactNameTextBox(Properties properties){
ContactNameTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ContactNameTextBox(Properties properties){
ContactNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ContactNameTextBox(){
return ContactNameTextBox.getAttribute("value");
}

public void assertText_ContactNameTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ContactNameTextBox.getText());
}

public boolean verifyText_ContactNameTextBox(String expectedValue){
if(ContactNameTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ContactNameTextBox(String attributeName, String expectedValue){
if(ContactNameTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ContactNameTextBox(WebDriver driver, Properties properties){
if (getElement_ContactNameTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "ContactNameTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ContactNameTextBox(driver, properties)==null) return null;
}
ContactNameTextBox.isDisplayed();
return ContactNameTextBox;
}

public WebElement verifyEnabled_ContactNameTextBox(Properties properties) throws Exception {
try{
ContactNameTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ContactNameTextBox.isEnabled()) {
throw new Exception("ContactNameTextBox is not Enabled");
}
return ContactNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ContactNameTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "ContactNameTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ContactNameTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ContactNameTextBox).perform();
ContactNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditContactNameButton(Properties properties){
EditContactNameButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditContactNameButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EditContactNameButton).click(EditContactNameButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditContactNameButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EditContactNameButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_EditContactNameButton(String attributeName, String expectedValue){
if(EditContactNameButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EditContactNameButton(WebDriver driver, Properties properties){
if (getElement_EditContactNameButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "EditContactNameButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EditContactNameButton(driver, properties)==null) return null;
}
EditContactNameButton.isDisplayed();
return EditContactNameButton;
}

public WebElement verifyEnabled_EditContactNameButton(Properties properties) throws Exception {
try{
EditContactNameButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EditContactNameButton.isEnabled()) {
throw new Exception("EditContactNameButton is not Enabled");
}
return EditContactNameButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EditContactNameButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "EditContactNameButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_CreatedByTextBox(String expectedValue, long millis) throws Exception {
CreatedByTextBox.clear();
if(expectedValue.trim().length()>0){
CreatedByTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_CreatedByTextBox(Properties properties){
CreatedByTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_CreatedByTextBox(Properties properties){
CreatedByTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_CreatedByTextBox(){
return CreatedByTextBox.getAttribute("value");
}

public void assertText_CreatedByTextBox(String expectedValue){
Assert.assertEquals(expectedValue, CreatedByTextBox.getText());
}

public boolean verifyText_CreatedByTextBox(String expectedValue){
if(CreatedByTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_CreatedByTextBox(String attributeName, String expectedValue){
if(CreatedByTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_CreatedByTextBox(WebDriver driver, Properties properties){
if (getElement_CreatedByTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "CreatedByTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_CreatedByTextBox(driver, properties)==null) return null;
}
CreatedByTextBox.isDisplayed();
return CreatedByTextBox;
}

public WebElement verifyEnabled_CreatedByTextBox(Properties properties) throws Exception {
try{
CreatedByTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!CreatedByTextBox.isEnabled()) {
throw new Exception("CreatedByTextBox is not Enabled");
}
return CreatedByTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_CreatedByTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "CreatedByTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_CreatedByTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(CreatedByTextBox).perform();
CreatedByTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_PriorityTextBox(String expectedValue, long millis) throws Exception {
PriorityTextBox.clear();
if(expectedValue.trim().length()>0){
PriorityTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_PriorityTextBox(Properties properties){
PriorityTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PriorityTextBox(Properties properties){
PriorityTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PriorityTextBox(){
return PriorityTextBox.getAttribute("value");
}

public void assertText_PriorityTextBox(String expectedValue){
Assert.assertEquals(expectedValue, PriorityTextBox.getText());
}

public boolean verifyText_PriorityTextBox(String expectedValue){
if(PriorityTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PriorityTextBox(String attributeName, String expectedValue){
if(PriorityTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PriorityTextBox(WebDriver driver, Properties properties){
if (getElement_PriorityTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "PriorityTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PriorityTextBox(driver, properties)==null) return null;
}
PriorityTextBox.isDisplayed();
return PriorityTextBox;
}

public WebElement verifyEnabled_PriorityTextBox(Properties properties) throws Exception {
try{
PriorityTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PriorityTextBox.isEnabled()) {
throw new Exception("PriorityTextBox is not Enabled");
}
return PriorityTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PriorityTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "PriorityTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PriorityTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PriorityTextBox).perform();
PriorityTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditPriorityButton(Properties properties){
EditPriorityButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditPriorityButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EditPriorityButton).click(EditPriorityButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditPriorityButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EditPriorityButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_EditPriorityButton(String attributeName, String expectedValue){
if(EditPriorityButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EditPriorityButton(WebDriver driver, Properties properties){
if (getElement_EditPriorityButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "EditPriorityButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EditPriorityButton(driver, properties)==null) return null;
}
EditPriorityButton.isDisplayed();
return EditPriorityButton;
}

public WebElement verifyEnabled_EditPriorityButton(Properties properties) throws Exception {
try{
EditPriorityButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EditPriorityButton.isEnabled()) {
throw new Exception("EditPriorityButton is not Enabled");
}
return EditPriorityButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EditPriorityButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "EditPriorityButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_LastModifiedByTextBox(String expectedValue, long millis) throws Exception {
LastModifiedByTextBox.clear();
if(expectedValue.trim().length()>0){
LastModifiedByTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_LastModifiedByTextBox(Properties properties){
LastModifiedByTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LastModifiedByTextBox(Properties properties){
LastModifiedByTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_LastModifiedByTextBox(){
return LastModifiedByTextBox.getAttribute("value");
}

public void assertText_LastModifiedByTextBox(String expectedValue){
Assert.assertEquals(expectedValue, LastModifiedByTextBox.getText());
}

public boolean verifyText_LastModifiedByTextBox(String expectedValue){
if(LastModifiedByTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_LastModifiedByTextBox(String attributeName, String expectedValue){
if(LastModifiedByTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LastModifiedByTextBox(WebDriver driver, Properties properties){
if (getElement_LastModifiedByTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "LastModifiedByTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_LastModifiedByTextBox(driver, properties)==null) return null;
}
LastModifiedByTextBox.isDisplayed();
return LastModifiedByTextBox;
}

public WebElement verifyEnabled_LastModifiedByTextBox(Properties properties) throws Exception {
try{
LastModifiedByTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!LastModifiedByTextBox.isEnabled()) {
throw new Exception("LastModifiedByTextBox is not Enabled");
}
return LastModifiedByTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LastModifiedByTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "LastModifiedByTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_LastModifiedByTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LastModifiedByTextBox).perform();
LastModifiedByTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_WebEmailTextBox(String expectedValue, long millis) throws Exception {
WebEmailTextBox.clear();
if(expectedValue.trim().length()>0){
WebEmailTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_WebEmailTextBox(Properties properties){
WebEmailTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_WebEmailTextBox(Properties properties){
WebEmailTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_WebEmailTextBox(){
return WebEmailTextBox.getAttribute("value");
}

public void assertText_WebEmailTextBox(String expectedValue){
Assert.assertEquals(expectedValue, WebEmailTextBox.getText());
}

public boolean verifyText_WebEmailTextBox(String expectedValue){
if(WebEmailTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_WebEmailTextBox(String attributeName, String expectedValue){
if(WebEmailTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_WebEmailTextBox(WebDriver driver, Properties properties){
if (getElement_WebEmailTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "WebEmailTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_WebEmailTextBox(driver, properties)==null) return null;
}
WebEmailTextBox.isDisplayed();
return WebEmailTextBox;
}

public WebElement verifyEnabled_WebEmailTextBox(Properties properties) throws Exception {
try{
WebEmailTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!WebEmailTextBox.isEnabled()) {
throw new Exception("WebEmailTextBox is not Enabled");
}
return WebEmailTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_WebEmailTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "WebEmailTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_WebEmailTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(WebEmailTextBox).perform();
WebEmailTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditWebEmailButton(Properties properties){
EditWebEmailButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditWebEmailButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EditWebEmailButton).click(EditWebEmailButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditWebEmailButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EditWebEmailButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_EditWebEmailButton(String attributeName, String expectedValue){
if(EditWebEmailButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EditWebEmailButton(WebDriver driver, Properties properties){
if (getElement_EditWebEmailButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "EditWebEmailButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EditWebEmailButton(driver, properties)==null) return null;
}
EditWebEmailButton.isDisplayed();
return EditWebEmailButton;
}

public WebElement verifyEnabled_EditWebEmailButton(Properties properties) throws Exception {
try{
EditWebEmailButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EditWebEmailButton.isEnabled()) {
throw new Exception("EditWebEmailButton is not Enabled");
}
return EditWebEmailButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EditWebEmailButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "EditWebEmailButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_IPHISCaseIDTextBox(String expectedValue, long millis) throws Exception {
IPHISCaseIDTextBox.clear();
if(expectedValue.trim().length()>0){
IPHISCaseIDTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_IPHISCaseIDTextBox(Properties properties){
IPHISCaseIDTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_IPHISCaseIDTextBox(Properties properties){
IPHISCaseIDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_IPHISCaseIDTextBox(){
return IPHISCaseIDTextBox.getAttribute("value");
}

public void assertText_IPHISCaseIDTextBox(String expectedValue){
Assert.assertEquals(expectedValue, IPHISCaseIDTextBox.getText());
}

public boolean verifyText_IPHISCaseIDTextBox(String expectedValue){
if(IPHISCaseIDTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_IPHISCaseIDTextBox(String attributeName, String expectedValue){
if(IPHISCaseIDTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_IPHISCaseIDTextBox(WebDriver driver, Properties properties){
if (getElement_IPHISCaseIDTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "IPHISCaseIDTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_IPHISCaseIDTextBox(driver, properties)==null) return null;
}
IPHISCaseIDTextBox.isDisplayed();
return IPHISCaseIDTextBox;
}

public WebElement verifyEnabled_IPHISCaseIDTextBox(Properties properties) throws Exception {
try{
IPHISCaseIDTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!IPHISCaseIDTextBox.isEnabled()) {
throw new Exception("IPHISCaseIDTextBox is not Enabled");
}
return IPHISCaseIDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_IPHISCaseIDTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "IPHISCaseIDTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_IPHISCaseIDTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(IPHISCaseIDTextBox).perform();
IPHISCaseIDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditIPHISCaseIDButton(Properties properties){
EditIPHISCaseIDButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditIPHISCaseIDButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EditIPHISCaseIDButton).click(EditIPHISCaseIDButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditIPHISCaseIDButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EditIPHISCaseIDButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_EditIPHISCaseIDButton(String attributeName, String expectedValue){
if(EditIPHISCaseIDButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EditIPHISCaseIDButton(WebDriver driver, Properties properties){
if (getElement_EditIPHISCaseIDButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "EditIPHISCaseIDButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EditIPHISCaseIDButton(driver, properties)==null) return null;
}
EditIPHISCaseIDButton.isDisplayed();
return EditIPHISCaseIDButton;
}

public WebElement verifyEnabled_EditIPHISCaseIDButton(Properties properties) throws Exception {
try{
EditIPHISCaseIDButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EditIPHISCaseIDButton.isEnabled()) {
throw new Exception("EditIPHISCaseIDButton is not Enabled");
}
return EditIPHISCaseIDButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EditIPHISCaseIDButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "EditIPHISCaseIDButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_SubjectTextBox(String expectedValue, long millis) throws Exception {
SubjectTextBox.clear();
if(expectedValue.trim().length()>0){
SubjectTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_SubjectTextBox(Properties properties){
SubjectTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SubjectTextBox(Properties properties){
SubjectTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SubjectTextBox(){
return SubjectTextBox.getAttribute("value");
}

public void assertText_SubjectTextBox(String expectedValue){
Assert.assertEquals(expectedValue, SubjectTextBox.getText());
}

public boolean verifyText_SubjectTextBox(String expectedValue){
if(SubjectTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SubjectTextBox(String attributeName, String expectedValue){
if(SubjectTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SubjectTextBox(WebDriver driver, Properties properties){
if (getElement_SubjectTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "SubjectTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SubjectTextBox(driver, properties)==null) return null;
}
SubjectTextBox.isDisplayed();
return SubjectTextBox;
}

public WebElement verifyEnabled_SubjectTextBox(Properties properties) throws Exception {
try{
SubjectTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SubjectTextBox.isEnabled()) {
throw new Exception("SubjectTextBox is not Enabled");
}
return SubjectTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SubjectTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "SubjectTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SubjectTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SubjectTextBox).perform();
SubjectTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditSubjectButton(Properties properties){
EditSubjectButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditSubjectButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EditSubjectButton).click(EditSubjectButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditSubjectButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EditSubjectButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_EditSubjectButton(String attributeName, String expectedValue){
if(EditSubjectButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EditSubjectButton(WebDriver driver, Properties properties){
if (getElement_EditSubjectButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "EditSubjectButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EditSubjectButton(driver, properties)==null) return null;
}
EditSubjectButton.isDisplayed();
return EditSubjectButton;
}

public WebElement verifyEnabled_EditSubjectButton(Properties properties) throws Exception {
try{
EditSubjectButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EditSubjectButton.isEnabled()) {
throw new Exception("EditSubjectButton is not Enabled");
}
return EditSubjectButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EditSubjectButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "EditSubjectButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_ClientNameTextBox(String expectedValue, long millis) throws Exception {
ClientNameTextBox.clear();
if(expectedValue.trim().length()>0){
ClientNameTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_ClientNameTextBox(Properties properties){
ClientNameTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientNameTextBox(Properties properties){
ClientNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ClientNameTextBox(){
return ClientNameTextBox.getAttribute("value");
}

public void assertText_ClientNameTextBox(String expectedValue){
Assert.assertEquals(expectedValue, ClientNameTextBox.getText());
}

public boolean verifyText_ClientNameTextBox(String expectedValue){
if(ClientNameTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ClientNameTextBox(String attributeName, String expectedValue){
if(ClientNameTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientNameTextBox(WebDriver driver, Properties properties){
if (getElement_ClientNameTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "ClientNameTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClientNameTextBox(driver, properties)==null) return null;
}
ClientNameTextBox.isDisplayed();
return ClientNameTextBox;
}

public WebElement verifyEnabled_ClientNameTextBox(Properties properties) throws Exception {
try{
ClientNameTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClientNameTextBox.isEnabled()) {
throw new Exception("ClientNameTextBox is not Enabled");
}
return ClientNameTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientNameTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "ClientNameTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClientNameTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientNameTextBox).perform();
ClientNameTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditClientNameButton(Properties properties){
EditClientNameButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditClientNameButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EditClientNameButton).click(EditClientNameButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditClientNameButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EditClientNameButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_EditClientNameButton(String attributeName, String expectedValue){
if(EditClientNameButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EditClientNameButton(WebDriver driver, Properties properties){
if (getElement_EditClientNameButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "EditClientNameButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EditClientNameButton(driver, properties)==null) return null;
}
EditClientNameButton.isDisplayed();
return EditClientNameButton;
}

public WebElement verifyEnabled_EditClientNameButton(Properties properties) throws Exception {
try{
EditClientNameButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EditClientNameButton.isEnabled()) {
throw new Exception("EditClientNameButton is not Enabled");
}
return EditClientNameButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EditClientNameButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "EditClientNameButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_DescriptionTextBox(String expectedValue, long millis) throws Exception {
DescriptionTextBox.clear();
if(expectedValue.trim().length()>0){
DescriptionTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_DescriptionTextBox(Properties properties){
DescriptionTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DescriptionTextBox(Properties properties){
DescriptionTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_DescriptionTextBox(){
return DescriptionTextBox.getAttribute("value");
}

public void assertText_DescriptionTextBox(String expectedValue){
Assert.assertEquals(expectedValue, DescriptionTextBox.getText());
}

public boolean verifyText_DescriptionTextBox(String expectedValue){
if(DescriptionTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DescriptionTextBox(String attributeName, String expectedValue){
if(DescriptionTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DescriptionTextBox(WebDriver driver, Properties properties){
if (getElement_DescriptionTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "DescriptionTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DescriptionTextBox(driver, properties)==null) return null;
}
DescriptionTextBox.isDisplayed();
return DescriptionTextBox;
}

public WebElement verifyEnabled_DescriptionTextBox(Properties properties) throws Exception {
try{
DescriptionTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DescriptionTextBox.isEnabled()) {
throw new Exception("DescriptionTextBox is not Enabled");
}
return DescriptionTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DescriptionTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "DescriptionTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DescriptionTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DescriptionTextBox).perform();
DescriptionTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditDescriptionButton(Properties properties){
EditDescriptionButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditDescriptionButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EditDescriptionButton).click(EditDescriptionButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditDescriptionButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EditDescriptionButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_EditDescriptionButton(String attributeName, String expectedValue){
if(EditDescriptionButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EditDescriptionButton(WebDriver driver, Properties properties){
if (getElement_EditDescriptionButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "EditDescriptionButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EditDescriptionButton(driver, properties)==null) return null;
}
EditDescriptionButton.isDisplayed();
return EditDescriptionButton;
}

public WebElement verifyEnabled_EditDescriptionButton(Properties properties) throws Exception {
try{
EditDescriptionButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EditDescriptionButton.isEnabled()) {
throw new Exception("EditDescriptionButton is not Enabled");
}
return EditDescriptionButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EditDescriptionButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "EditDescriptionButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_SourceSystemTextBox(String expectedValue, long millis) throws Exception {
SourceSystemTextBox.clear();
if(expectedValue.trim().length()>0){
SourceSystemTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_SourceSystemTextBox(Properties properties){
SourceSystemTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SourceSystemTextBox(Properties properties){
SourceSystemTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SourceSystemTextBox(){
return SourceSystemTextBox.getAttribute("value");
}

public void assertText_SourceSystemTextBox(String expectedValue){
Assert.assertEquals(expectedValue, SourceSystemTextBox.getText());
}

public boolean verifyText_SourceSystemTextBox(String expectedValue){
if(SourceSystemTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SourceSystemTextBox(String attributeName, String expectedValue){
if(SourceSystemTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SourceSystemTextBox(WebDriver driver, Properties properties){
if (getElement_SourceSystemTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "SourceSystemTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SourceSystemTextBox(driver, properties)==null) return null;
}
SourceSystemTextBox.isDisplayed();
return SourceSystemTextBox;
}

public WebElement verifyEnabled_SourceSystemTextBox(Properties properties) throws Exception {
try{
SourceSystemTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SourceSystemTextBox.isEnabled()) {
throw new Exception("SourceSystemTextBox is not Enabled");
}
return SourceSystemTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SourceSystemTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "SourceSystemTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SourceSystemTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SourceSystemTextBox).perform();
SourceSystemTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditSourceSystemButton(Properties properties){
EditSourceSystemButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditSourceSystemButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EditSourceSystemButton).click(EditSourceSystemButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EditSourceSystemButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EditSourceSystemButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_EditSourceSystemButton(String attributeName, String expectedValue){
if(EditSourceSystemButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EditSourceSystemButton(WebDriver driver, Properties properties){
if (getElement_EditSourceSystemButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "EditSourceSystemButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EditSourceSystemButton(driver, properties)==null) return null;
}
EditSourceSystemButton.isDisplayed();
return EditSourceSystemButton;
}

public WebElement verifyEnabled_EditSourceSystemButton(Properties properties) throws Exception {
try{
EditSourceSystemButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EditSourceSystemButton.isEnabled()) {
throw new Exception("EditSourceSystemButton is not Enabled");
}
return EditSourceSystemButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EditSourceSystemButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "EditSourceSystemButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_VANotesLabel(Properties properties){
VANotesLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_VANotesLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(VANotesLabel).click(VANotesLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_VANotesLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", VANotesLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_VANotesLabel(){
return VANotesLabel.getText();
}

public void assertText_VANotesLabel(String expectedValue){
Assert.assertEquals(expectedValue, VANotesLabel.getText());
}

public boolean verifyText_VANotesLabel(String expectedValue){
if(VANotesLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_VANotesLabel(String attributeName, String expectedValue){
if(VANotesLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_VANotesLabel(WebDriver driver, Properties properties){
if (getElement_VANotesLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "VANotesLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_VANotesLabel(driver, properties)==null) return null;
}
VANotesLabel.isDisplayed();
return VANotesLabel;
}

public WebElement verifyEnabled_VANotesLabel(Properties properties) throws Exception {
try{
VANotesLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!VANotesLabel.isEnabled()) {
throw new Exception("VANotesLabel is not Enabled");
}
return VANotesLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_VANotesLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "VANotesLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_VANotesLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(VANotesLabel).perform();
VANotesLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClinicalNotesLabel(Properties properties){
ClinicalNotesLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClinicalNotesLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClinicalNotesLabel).click(ClinicalNotesLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClinicalNotesLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ClinicalNotesLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ClinicalNotesLabel(){
return ClinicalNotesLabel.getText();
}

public void assertText_ClinicalNotesLabel(String expectedValue){
Assert.assertEquals(expectedValue, ClinicalNotesLabel.getText());
}

public boolean verifyText_ClinicalNotesLabel(String expectedValue){
if(ClinicalNotesLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ClinicalNotesLabel(String attributeName, String expectedValue){
if(ClinicalNotesLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClinicalNotesLabel(WebDriver driver, Properties properties){
if (getElement_ClinicalNotesLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "ClinicalNotesLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClinicalNotesLabel(driver, properties)==null) return null;
}
ClinicalNotesLabel.isDisplayed();
return ClinicalNotesLabel;
}

public WebElement verifyEnabled_ClinicalNotesLabel(Properties properties) throws Exception {
try{
ClinicalNotesLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClinicalNotesLabel.isEnabled()) {
throw new Exception("ClinicalNotesLabel is not Enabled");
}
return ClinicalNotesLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClinicalNotesLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "ClinicalNotesLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClinicalNotesLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClinicalNotesLabel).perform();
ClinicalNotesLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LabResultsLabel(Properties properties){
LabResultsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LabResultsLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LabResultsLabel).click(LabResultsLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_LabResultsLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", LabResultsLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_LabResultsLabel(){
return LabResultsLabel.getText();
}

public void assertText_LabResultsLabel(String expectedValue){
Assert.assertEquals(expectedValue, LabResultsLabel.getText());
}

public boolean verifyText_LabResultsLabel(String expectedValue){
if(LabResultsLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_LabResultsLabel(String attributeName, String expectedValue){
if(LabResultsLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_LabResultsLabel(WebDriver driver, Properties properties){
if (getElement_LabResultsLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "LabResultsLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_LabResultsLabel(driver, properties)==null) return null;
}
LabResultsLabel.isDisplayed();
return LabResultsLabel;
}

public WebElement verifyEnabled_LabResultsLabel(Properties properties) throws Exception {
try{
LabResultsLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!LabResultsLabel.isEnabled()) {
throw new Exception("LabResultsLabel is not Enabled");
}
return LabResultsLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_LabResultsLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "LabResultsLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_LabResultsLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(LabResultsLabel).perform();
LabResultsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SymptomsLabel(Properties properties){
SymptomsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SymptomsLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SymptomsLabel).click(SymptomsLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_SymptomsLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", SymptomsLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_SymptomsLabel(){
return SymptomsLabel.getText();
}

public void assertText_SymptomsLabel(String expectedValue){
Assert.assertEquals(expectedValue, SymptomsLabel.getText());
}

public boolean verifyText_SymptomsLabel(String expectedValue){
if(SymptomsLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_SymptomsLabel(String attributeName, String expectedValue){
if(SymptomsLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_SymptomsLabel(WebDriver driver, Properties properties){
if (getElement_SymptomsLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "SymptomsLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_SymptomsLabel(driver, properties)==null) return null;
}
SymptomsLabel.isDisplayed();
return SymptomsLabel;
}

public WebElement verifyEnabled_SymptomsLabel(Properties properties) throws Exception {
try{
SymptomsLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!SymptomsLabel.isEnabled()) {
throw new Exception("SymptomsLabel is not Enabled");
}
return SymptomsLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_SymptomsLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "SymptomsLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_SymptomsLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(SymptomsLabel).perform();
SymptomsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_InterventionsLabel(Properties properties){
InterventionsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_InterventionsLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(InterventionsLabel).click(InterventionsLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_InterventionsLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", InterventionsLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_InterventionsLabel(){
return InterventionsLabel.getText();
}

public void assertText_InterventionsLabel(String expectedValue){
Assert.assertEquals(expectedValue, InterventionsLabel.getText());
}

public boolean verifyText_InterventionsLabel(String expectedValue){
if(InterventionsLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_InterventionsLabel(String attributeName, String expectedValue){
if(InterventionsLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_InterventionsLabel(WebDriver driver, Properties properties){
if (getElement_InterventionsLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "InterventionsLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_InterventionsLabel(driver, properties)==null) return null;
}
InterventionsLabel.isDisplayed();
return InterventionsLabel;
}

public WebElement verifyEnabled_InterventionsLabel(Properties properties) throws Exception {
try{
InterventionsLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!InterventionsLabel.isEnabled()) {
throw new Exception("InterventionsLabel is not Enabled");
}
return InterventionsLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_InterventionsLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "InterventionsLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_InterventionsLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(InterventionsLabel).perform();
InterventionsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RiskFactorsLabel(Properties properties){
RiskFactorsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RiskFactorsLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RiskFactorsLabel).click(RiskFactorsLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RiskFactorsLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RiskFactorsLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RiskFactorsLabel(){
return RiskFactorsLabel.getText();
}

public void assertText_RiskFactorsLabel(String expectedValue){
Assert.assertEquals(expectedValue, RiskFactorsLabel.getText());
}

public boolean verifyText_RiskFactorsLabel(String expectedValue){
if(RiskFactorsLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RiskFactorsLabel(String attributeName, String expectedValue){
if(RiskFactorsLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RiskFactorsLabel(WebDriver driver, Properties properties){
if (getElement_RiskFactorsLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "RiskFactorsLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RiskFactorsLabel(driver, properties)==null) return null;
}
RiskFactorsLabel.isDisplayed();
return RiskFactorsLabel;
}

public WebElement verifyEnabled_RiskFactorsLabel(Properties properties) throws Exception {
try{
RiskFactorsLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RiskFactorsLabel.isEnabled()) {
throw new Exception("RiskFactorsLabel is not Enabled");
}
return RiskFactorsLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RiskFactorsLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "RiskFactorsLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RiskFactorsLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RiskFactorsLabel).perform();
RiskFactorsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ComplicationsLabel(Properties properties){
ComplicationsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ComplicationsLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ComplicationsLabel).click(ComplicationsLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ComplicationsLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ComplicationsLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ComplicationsLabel(){
return ComplicationsLabel.getText();
}

public void assertText_ComplicationsLabel(String expectedValue){
Assert.assertEquals(expectedValue, ComplicationsLabel.getText());
}

public boolean verifyText_ComplicationsLabel(String expectedValue){
if(ComplicationsLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ComplicationsLabel(String attributeName, String expectedValue){
if(ComplicationsLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ComplicationsLabel(WebDriver driver, Properties properties){
if (getElement_ComplicationsLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "ComplicationsLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ComplicationsLabel(driver, properties)==null) return null;
}
ComplicationsLabel.isDisplayed();
return ComplicationsLabel;
}

public WebElement verifyEnabled_ComplicationsLabel(Properties properties) throws Exception {
try{
ComplicationsLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ComplicationsLabel.isEnabled()) {
throw new Exception("ComplicationsLabel is not Enabled");
}
return ComplicationsLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ComplicationsLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "ComplicationsLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ComplicationsLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ComplicationsLabel).perform();
ComplicationsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OpenActivitiesLabel(Properties properties){
OpenActivitiesLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OpenActivitiesLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(OpenActivitiesLabel).click(OpenActivitiesLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_OpenActivitiesLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", OpenActivitiesLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_OpenActivitiesLabel(){
return OpenActivitiesLabel.getText();
}

public void assertText_OpenActivitiesLabel(String expectedValue){
Assert.assertEquals(expectedValue, OpenActivitiesLabel.getText());
}

public boolean verifyText_OpenActivitiesLabel(String expectedValue){
if(OpenActivitiesLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_OpenActivitiesLabel(String attributeName, String expectedValue){
if(OpenActivitiesLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_OpenActivitiesLabel(WebDriver driver, Properties properties){
if (getElement_OpenActivitiesLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "OpenActivitiesLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_OpenActivitiesLabel(driver, properties)==null) return null;
}
OpenActivitiesLabel.isDisplayed();
return OpenActivitiesLabel;
}

public WebElement verifyEnabled_OpenActivitiesLabel(Properties properties) throws Exception {
try{
OpenActivitiesLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!OpenActivitiesLabel.isEnabled()) {
throw new Exception("OpenActivitiesLabel is not Enabled");
}
return OpenActivitiesLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_OpenActivitiesLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "OpenActivitiesLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_OpenActivitiesLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(OpenActivitiesLabel).perform();
OpenActivitiesLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ActivityHistoryLabel(Properties properties){
ActivityHistoryLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ActivityHistoryLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ActivityHistoryLabel).click(ActivityHistoryLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ActivityHistoryLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ActivityHistoryLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ActivityHistoryLabel(){
return ActivityHistoryLabel.getText();
}

public void assertText_ActivityHistoryLabel(String expectedValue){
Assert.assertEquals(expectedValue, ActivityHistoryLabel.getText());
}

public boolean verifyText_ActivityHistoryLabel(String expectedValue){
if(ActivityHistoryLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ActivityHistoryLabel(String attributeName, String expectedValue){
if(ActivityHistoryLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ActivityHistoryLabel(WebDriver driver, Properties properties){
if (getElement_ActivityHistoryLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "ActivityHistoryLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ActivityHistoryLabel(driver, properties)==null) return null;
}
ActivityHistoryLabel.isDisplayed();
return ActivityHistoryLabel;
}

public WebElement verifyEnabled_ActivityHistoryLabel(Properties properties) throws Exception {
try{
ActivityHistoryLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ActivityHistoryLabel.isEnabled()) {
throw new Exception("ActivityHistoryLabel is not Enabled");
}
return ActivityHistoryLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ActivityHistoryLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "ActivityHistoryLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ActivityHistoryLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ActivityHistoryLabel).perform();
ActivityHistoryLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AttachmentsLabel(Properties properties){
AttachmentsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AttachmentsLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AttachmentsLabel).click(AttachmentsLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AttachmentsLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AttachmentsLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AttachmentsLabel(){
return AttachmentsLabel.getText();
}

public void assertText_AttachmentsLabel(String expectedValue){
Assert.assertEquals(expectedValue, AttachmentsLabel.getText());
}

public boolean verifyText_AttachmentsLabel(String expectedValue){
if(AttachmentsLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AttachmentsLabel(String attributeName, String expectedValue){
if(AttachmentsLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AttachmentsLabel(WebDriver driver, Properties properties){
if (getElement_AttachmentsLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "AttachmentsLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AttachmentsLabel(driver, properties)==null) return null;
}
AttachmentsLabel.isDisplayed();
return AttachmentsLabel;
}

public WebElement verifyEnabled_AttachmentsLabel(Properties properties) throws Exception {
try{
AttachmentsLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AttachmentsLabel.isEnabled()) {
throw new Exception("AttachmentsLabel is not Enabled");
}
return AttachmentsLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AttachmentsLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "AttachmentsLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AttachmentsLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AttachmentsLabel).perform();
AttachmentsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RelatedInvestigationsLabel(Properties properties){
RelatedInvestigationsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RelatedInvestigationsLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RelatedInvestigationsLabel).click(RelatedInvestigationsLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RelatedInvestigationsLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RelatedInvestigationsLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RelatedInvestigationsLabel(){
return RelatedInvestigationsLabel.getText();
}

public void assertText_RelatedInvestigationsLabel(String expectedValue){
Assert.assertEquals(expectedValue, RelatedInvestigationsLabel.getText());
}

public boolean verifyText_RelatedInvestigationsLabel(String expectedValue){
if(RelatedInvestigationsLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RelatedInvestigationsLabel(String attributeName, String expectedValue){
if(RelatedInvestigationsLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RelatedInvestigationsLabel(WebDriver driver, Properties properties){
if (getElement_RelatedInvestigationsLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "RelatedInvestigationsLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RelatedInvestigationsLabel(driver, properties)==null) return null;
}
RelatedInvestigationsLabel.isDisplayed();
return RelatedInvestigationsLabel;
}

public WebElement verifyEnabled_RelatedInvestigationsLabel(Properties properties) throws Exception {
try{
RelatedInvestigationsLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RelatedInvestigationsLabel.isEnabled()) {
throw new Exception("RelatedInvestigationsLabel is not Enabled");
}
return RelatedInvestigationsLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RelatedInvestigationsLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "RelatedInvestigationsLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RelatedInvestigationsLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RelatedInvestigationsLabel).perform();
RelatedInvestigationsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_InvestigationHistoryLabel(Properties properties){
InvestigationHistoryLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_InvestigationHistoryLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(InvestigationHistoryLabel).click(InvestigationHistoryLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_InvestigationHistoryLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", InvestigationHistoryLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_InvestigationHistoryLabel(){
return InvestigationHistoryLabel.getText();
}

public void assertText_InvestigationHistoryLabel(String expectedValue){
Assert.assertEquals(expectedValue, InvestigationHistoryLabel.getText());
}

public boolean verifyText_InvestigationHistoryLabel(String expectedValue){
if(InvestigationHistoryLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_InvestigationHistoryLabel(String attributeName, String expectedValue){
if(InvestigationHistoryLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_InvestigationHistoryLabel(WebDriver driver, Properties properties){
if (getElement_InvestigationHistoryLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "InvestigationHistoryLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_InvestigationHistoryLabel(driver, properties)==null) return null;
}
InvestigationHistoryLabel.isDisplayed();
return InvestigationHistoryLabel;
}

public WebElement verifyEnabled_InvestigationHistoryLabel(Properties properties) throws Exception {
try{
InvestigationHistoryLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!InvestigationHistoryLabel.isEnabled()) {
throw new Exception("InvestigationHistoryLabel is not Enabled");
}
return InvestigationHistoryLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_InvestigationHistoryLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "InvestigationHistoryLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_InvestigationHistoryLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(InvestigationHistoryLabel).perform();
InvestigationHistoryLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientDetailsLink(Properties properties){
ClientDetailsLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientDetailsLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientDetailsLink).click(ClientDetailsLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ClientDetailsLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ClientDetailsLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ClientDetailsLink(){
return ClientDetailsLink.getText();
}

public void assertText_ClientDetailsLink(String expectedValue){
Assert.assertEquals(expectedValue, ClientDetailsLink.getText());
}

public boolean verifyText_ClientDetailsLink(String expectedValue){
if(ClientDetailsLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ClientDetailsLink(String attributeName, String expectedValue){
if(ClientDetailsLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ClientDetailsLink(WebDriver driver, Properties properties){
if (getElement_ClientDetailsLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "ClientDetailsLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ClientDetailsLink(driver, properties)==null) return null;
}
ClientDetailsLink.isDisplayed();
return ClientDetailsLink;
}

public WebElement verifyEnabled_ClientDetailsLink(Properties properties) throws Exception {
try{
ClientDetailsLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ClientDetailsLink.isEnabled()) {
throw new Exception("ClientDetailsLink is not Enabled");
}
return ClientDetailsLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ClientDetailsLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "ClientDetailsLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ClientDetailsLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ClientDetailsLink).perform();
ClientDetailsLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NameLabel(Properties properties){
NameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NameLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NameLabel).click(NameLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NameLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", NameLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_NameLabel(){
return NameLabel.getText();
}

public void assertText_NameLabel(String expectedValue){
Assert.assertEquals(expectedValue, NameLabel.getText());
}

public boolean verifyText_NameLabel(String expectedValue){
if(NameLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_NameLabel(String attributeName, String expectedValue){
if(NameLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NameLabel(WebDriver driver, Properties properties){
if (getElement_NameLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "NameLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_NameLabel(driver, properties)==null) return null;
}
NameLabel.isDisplayed();
return NameLabel;
}

public WebElement verifyEnabled_NameLabel(Properties properties) throws Exception {
try{
NameLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!NameLabel.isEnabled()) {
throw new Exception("NameLabel is not Enabled");
}
return NameLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NameLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "NameLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_NameLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(NameLabel).perform();
NameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_NewInfoAvailableWebElement(Properties properties){
NewInfoAvailableWebElement.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_NewInfoAvailableWebElement(){
return NewInfoAvailableWebElement.getText();
}

public void assertText_NewInfoAvailableWebElement(String expectedValue){
Assert.assertEquals(expectedValue, NewInfoAvailableWebElement.getText());
}

public boolean verifyText_NewInfoAvailableWebElement(String expectedValue){
if(NewInfoAvailableWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_NewInfoAvailableWebElement(String attributeName, String expectedValue){
if(NewInfoAvailableWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_NewInfoAvailableWebElement(WebDriver driver, Properties properties){
if (getElement_NewInfoAvailableWebElement(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "NewInfoAvailableWebElement");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_NewInfoAvailableWebElement(driver, properties)==null) return null;
}
NewInfoAvailableWebElement.isDisplayed();
return NewInfoAvailableWebElement;
}

public WebElement verifyEnabled_NewInfoAvailableWebElement(Properties properties) throws Exception {
try{
NewInfoAvailableWebElement.isDisplayed();
Thread.sleep(properties.waitLong);
if(!NewInfoAvailableWebElement.isEnabled()) {
throw new Exception("NewInfoAvailableWebElement is not Enabled");
}
return NewInfoAvailableWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_NewInfoAvailableWebElement(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "NewInfoAvailableWebElement");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_AliasLabel(Properties properties){
AliasLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AliasLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AliasLabel).click(AliasLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AliasLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AliasLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AliasLabel(){
return AliasLabel.getText();
}

public void assertText_AliasLabel(String expectedValue){
Assert.assertEquals(expectedValue, AliasLabel.getText());
}

public boolean verifyText_AliasLabel(String expectedValue){
if(AliasLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AliasLabel(String attributeName, String expectedValue){
if(AliasLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AliasLabel(WebDriver driver, Properties properties){
if (getElement_AliasLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "AliasLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AliasLabel(driver, properties)==null) return null;
}
AliasLabel.isDisplayed();
return AliasLabel;
}

public WebElement verifyEnabled_AliasLabel(Properties properties) throws Exception {
try{
AliasLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AliasLabel.isEnabled()) {
throw new Exception("AliasLabel is not Enabled");
}
return AliasLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AliasLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "AliasLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AliasLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AliasLabel).perform();
AliasLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EmailLabel(Properties properties){
EmailLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EmailLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EmailLabel).click(EmailLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EmailLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EmailLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_EmailLabel(){
return EmailLabel.getText();
}

public void assertText_EmailLabel(String expectedValue){
Assert.assertEquals(expectedValue, EmailLabel.getText());
}

public boolean verifyText_EmailLabel(String expectedValue){
if(EmailLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_EmailLabel(String attributeName, String expectedValue){
if(EmailLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EmailLabel(WebDriver driver, Properties properties){
if (getElement_EmailLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "EmailLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EmailLabel(driver, properties)==null) return null;
}
EmailLabel.isDisplayed();
return EmailLabel;
}

public WebElement verifyEnabled_EmailLabel(Properties properties) throws Exception {
try{
EmailLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EmailLabel.isEnabled()) {
throw new Exception("EmailLabel is not Enabled");
}
return EmailLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EmailLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "EmailLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_EmailLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EmailLabel).perform();
EmailLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EmailTextLink(Properties properties){
EmailTextLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EmailTextLink_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EmailTextLink).click(EmailTextLink).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_EmailTextLink_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", EmailTextLink);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_EmailTextLink(){
return EmailTextLink.getText();
}

public void assertText_EmailTextLink(String expectedValue){
Assert.assertEquals(expectedValue, EmailTextLink.getText());
}

public boolean verifyText_EmailTextLink(String expectedValue){
if(EmailTextLink.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_EmailTextLink(String attributeName, String expectedValue){
if(EmailTextLink.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_EmailTextLink(WebDriver driver, Properties properties){
if (getElement_EmailTextLink(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "EmailTextLink");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_EmailTextLink(driver, properties)==null) return null;
}
EmailTextLink.isDisplayed();
return EmailTextLink;
}

public WebElement verifyEnabled_EmailTextLink(Properties properties) throws Exception {
try{
EmailTextLink.isDisplayed();
Thread.sleep(properties.waitLong);
if(!EmailTextLink.isEnabled()) {
throw new Exception("EmailTextLink is not Enabled");
}
return EmailTextLink;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_EmailTextLink(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "EmailTextLink");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_EmailTextLink(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(EmailTextLink).perform();
EmailTextLink.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HomePhoneLabel(Properties properties){
HomePhoneLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HomePhoneLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(HomePhoneLabel).click(HomePhoneLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HomePhoneLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", HomePhoneLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_HomePhoneLabel(){
return HomePhoneLabel.getText();
}

public void assertText_HomePhoneLabel(String expectedValue){
Assert.assertEquals(expectedValue, HomePhoneLabel.getText());
}

public boolean verifyText_HomePhoneLabel(String expectedValue){
if(HomePhoneLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_HomePhoneLabel(String attributeName, String expectedValue){
if(HomePhoneLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HomePhoneLabel(WebDriver driver, Properties properties){
if (getElement_HomePhoneLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "HomePhoneLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_HomePhoneLabel(driver, properties)==null) return null;
}
HomePhoneLabel.isDisplayed();
return HomePhoneLabel;
}

public WebElement verifyEnabled_HomePhoneLabel(Properties properties) throws Exception {
try{
HomePhoneLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!HomePhoneLabel.isEnabled()) {
throw new Exception("HomePhoneLabel is not Enabled");
}
return HomePhoneLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HomePhoneLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "HomePhoneLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_HomePhoneLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(HomePhoneLabel).perform();
HomePhoneLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DOBLabel(Properties properties){
DOBLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DOBLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DOBLabel).click(DOBLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_DOBLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", DOBLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_DOBLabel(){
return DOBLabel.getText();
}

public void assertText_DOBLabel(String expectedValue){
Assert.assertEquals(expectedValue, DOBLabel.getText());
}

public boolean verifyText_DOBLabel(String expectedValue){
if(DOBLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_DOBLabel(String attributeName, String expectedValue){
if(DOBLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_DOBLabel(WebDriver driver, Properties properties){
if (getElement_DOBLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "DOBLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_DOBLabel(driver, properties)==null) return null;
}
DOBLabel.isDisplayed();
return DOBLabel;
}

public WebElement verifyEnabled_DOBLabel(Properties properties) throws Exception {
try{
DOBLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!DOBLabel.isEnabled()) {
throw new Exception("DOBLabel is not Enabled");
}
return DOBLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_DOBLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "DOBLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_DOBLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(DOBLabel).perform();
DOBLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_MobileLabel(Properties properties){
MobileLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_MobileLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(MobileLabel).click(MobileLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_MobileLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", MobileLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_MobileLabel(){
return MobileLabel.getText();
}

public void assertText_MobileLabel(String expectedValue){
Assert.assertEquals(expectedValue, MobileLabel.getText());
}

public boolean verifyText_MobileLabel(String expectedValue){
if(MobileLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_MobileLabel(String attributeName, String expectedValue){
if(MobileLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_MobileLabel(WebDriver driver, Properties properties){
if (getElement_MobileLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "MobileLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_MobileLabel(driver, properties)==null) return null;
}
MobileLabel.isDisplayed();
return MobileLabel;
}

public WebElement verifyEnabled_MobileLabel(Properties properties) throws Exception {
try{
MobileLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!MobileLabel.isEnabled()) {
throw new Exception("MobileLabel is not Enabled");
}
return MobileLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_MobileLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "MobileLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_MobileLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(MobileLabel).perform();
MobileLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AgeLabel(Properties properties){
AgeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AgeLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AgeLabel).click(AgeLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AgeLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AgeLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AgeLabel(){
return AgeLabel.getText();
}

public void assertText_AgeLabel(String expectedValue){
Assert.assertEquals(expectedValue, AgeLabel.getText());
}

public boolean verifyText_AgeLabel(String expectedValue){
if(AgeLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AgeLabel(String attributeName, String expectedValue){
if(AgeLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AgeLabel(WebDriver driver, Properties properties){
if (getElement_AgeLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "AgeLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AgeLabel(driver, properties)==null) return null;
}
AgeLabel.isDisplayed();
return AgeLabel;
}

public WebElement verifyEnabled_AgeLabel(Properties properties) throws Exception {
try{
AgeLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AgeLabel.isEnabled()) {
throw new Exception("AgeLabel is not Enabled");
}
return AgeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AgeLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "AgeLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AgeLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AgeLabel).perform();
AgeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PhoneLabel(Properties properties){
PhoneLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PhoneLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PhoneLabel).click(PhoneLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PhoneLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PhoneLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PhoneLabel(){
return PhoneLabel.getText();
}

public void assertText_PhoneLabel(String expectedValue){
Assert.assertEquals(expectedValue, PhoneLabel.getText());
}

public boolean verifyText_PhoneLabel(String expectedValue){
if(PhoneLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PhoneLabel(String attributeName, String expectedValue){
if(PhoneLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PhoneLabel(WebDriver driver, Properties properties){
if (getElement_PhoneLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "PhoneLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PhoneLabel(driver, properties)==null) return null;
}
PhoneLabel.isDisplayed();
return PhoneLabel;
}

public WebElement verifyEnabled_PhoneLabel(Properties properties) throws Exception {
try{
PhoneLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PhoneLabel.isEnabled()) {
throw new Exception("PhoneLabel is not Enabled");
}
return PhoneLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PhoneLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "PhoneLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PhoneLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PhoneLabel).perform();
PhoneLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_WorkPhoneLabel(Properties properties){
WorkPhoneLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_WorkPhoneLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(WorkPhoneLabel).click(WorkPhoneLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_WorkPhoneLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", WorkPhoneLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_WorkPhoneLabel(){
return WorkPhoneLabel.getText();
}

public void assertText_WorkPhoneLabel(String expectedValue){
Assert.assertEquals(expectedValue, WorkPhoneLabel.getText());
}

public boolean verifyText_WorkPhoneLabel(String expectedValue){
if(WorkPhoneLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_WorkPhoneLabel(String attributeName, String expectedValue){
if(WorkPhoneLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_WorkPhoneLabel(WebDriver driver, Properties properties){
if (getElement_WorkPhoneLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "WorkPhoneLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_WorkPhoneLabel(driver, properties)==null) return null;
}
WorkPhoneLabel.isDisplayed();
return WorkPhoneLabel;
}

public WebElement verifyEnabled_WorkPhoneLabel(Properties properties) throws Exception {
try{
WorkPhoneLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!WorkPhoneLabel.isEnabled()) {
throw new Exception("WorkPhoneLabel is not Enabled");
}
return WorkPhoneLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_WorkPhoneLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "WorkPhoneLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_WorkPhoneLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(WorkPhoneLabel).perform();
WorkPhoneLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_IsHighRiskWebElement(Properties properties){
IsHighRiskWebElement.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_IsHighRiskWebElement(){
return IsHighRiskWebElement.getText();
}

public void assertText_IsHighRiskWebElement(String expectedValue){
Assert.assertEquals(expectedValue, IsHighRiskWebElement.getText());
}

public boolean verifyText_IsHighRiskWebElement(String expectedValue){
if(IsHighRiskWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_IsHighRiskWebElement(String attributeName, String expectedValue){
if(IsHighRiskWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_IsHighRiskWebElement(WebDriver driver, Properties properties){
if (getElement_IsHighRiskWebElement(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "IsHighRiskWebElement");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_IsHighRiskWebElement(driver, properties)==null) return null;
}
IsHighRiskWebElement.isDisplayed();
return IsHighRiskWebElement;
}

public WebElement verifyEnabled_IsHighRiskWebElement(Properties properties) throws Exception {
try{
IsHighRiskWebElement.isDisplayed();
Thread.sleep(properties.waitLong);
if(!IsHighRiskWebElement.isEnabled()) {
throw new Exception("IsHighRiskWebElement is not Enabled");
}
return IsHighRiskWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_IsHighRiskWebElement(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "IsHighRiskWebElement");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_PreferredLanguageLabel(Properties properties){
PreferredLanguageLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PreferredLanguageLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PreferredLanguageLabel).click(PreferredLanguageLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_PreferredLanguageLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", PreferredLanguageLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_PreferredLanguageLabel(){
return PreferredLanguageLabel.getText();
}

public void assertText_PreferredLanguageLabel(String expectedValue){
Assert.assertEquals(expectedValue, PreferredLanguageLabel.getText());
}

public boolean verifyText_PreferredLanguageLabel(String expectedValue){
if(PreferredLanguageLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_PreferredLanguageLabel(String attributeName, String expectedValue){
if(PreferredLanguageLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_PreferredLanguageLabel(WebDriver driver, Properties properties){
if (getElement_PreferredLanguageLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "PreferredLanguageLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_PreferredLanguageLabel(driver, properties)==null) return null;
}
PreferredLanguageLabel.isDisplayed();
return PreferredLanguageLabel;
}

public WebElement verifyEnabled_PreferredLanguageLabel(Properties properties) throws Exception {
try{
PreferredLanguageLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!PreferredLanguageLabel.isEnabled()) {
throw new Exception("PreferredLanguageLabel is not Enabled");
}
return PreferredLanguageLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_PreferredLanguageLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "PreferredLanguageLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_PreferredLanguageLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(PreferredLanguageLabel).perform();
PreferredLanguageLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_IsHealthCareWorkerWebElement(Properties properties){
IsHealthCareWorkerWebElement.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_IsHealthCareWorkerWebElement(){
return IsHealthCareWorkerWebElement.getText();
}

public void assertText_IsHealthCareWorkerWebElement(String expectedValue){
Assert.assertEquals(expectedValue, IsHealthCareWorkerWebElement.getText());
}

public boolean verifyText_IsHealthCareWorkerWebElement(String expectedValue){
if(IsHealthCareWorkerWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_IsHealthCareWorkerWebElement(String attributeName, String expectedValue){
if(IsHealthCareWorkerWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_IsHealthCareWorkerWebElement(WebDriver driver, Properties properties){
if (getElement_IsHealthCareWorkerWebElement(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "IsHealthCareWorkerWebElement");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_IsHealthCareWorkerWebElement(driver, properties)==null) return null;
}
IsHealthCareWorkerWebElement.isDisplayed();
return IsHealthCareWorkerWebElement;
}

public WebElement verifyEnabled_IsHealthCareWorkerWebElement(Properties properties) throws Exception {
try{
IsHealthCareWorkerWebElement.isDisplayed();
Thread.sleep(properties.waitLong);
if(!IsHealthCareWorkerWebElement.isEnabled()) {
throw new Exception("IsHealthCareWorkerWebElement is not Enabled");
}
return IsHealthCareWorkerWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_IsHealthCareWorkerWebElement(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "IsHealthCareWorkerWebElement");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_IsinCongregateSettingWebElement(Properties properties){
IsinCongregateSettingWebElement.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_IsinCongregateSettingWebElement(){
return IsinCongregateSettingWebElement.getText();
}

public void assertText_IsinCongregateSettingWebElement(String expectedValue){
Assert.assertEquals(expectedValue, IsinCongregateSettingWebElement.getText());
}

public boolean verifyText_IsinCongregateSettingWebElement(String expectedValue){
if(IsinCongregateSettingWebElement.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_IsinCongregateSettingWebElement(String attributeName, String expectedValue){
if(IsinCongregateSettingWebElement.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_IsinCongregateSettingWebElement(WebDriver driver, Properties properties){
if (getElement_IsinCongregateSettingWebElement(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "IsinCongregateSettingWebElement");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_IsinCongregateSettingWebElement(driver, properties)==null) return null;
}
IsinCongregateSettingWebElement.isDisplayed();
return IsinCongregateSettingWebElement;
}

public WebElement verifyEnabled_IsinCongregateSettingWebElement(Properties properties) throws Exception {
try{
IsinCongregateSettingWebElement.isDisplayed();
Thread.sleep(properties.waitLong);
if(!IsinCongregateSettingWebElement.isEnabled()) {
throw new Exception("IsinCongregateSettingWebElement is not Enabled");
}
return IsinCongregateSettingWebElement;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_IsinCongregateSettingWebElement(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "IsinCongregateSettingWebElement");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_HCNLabel(Properties properties){
HCNLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HCNLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(HCNLabel).click(HCNLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_HCNLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", HCNLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_HCNLabel(){
return HCNLabel.getText();
}

public void assertText_HCNLabel(String expectedValue){
Assert.assertEquals(expectedValue, HCNLabel.getText());
}

public boolean verifyText_HCNLabel(String expectedValue){
if(HCNLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_HCNLabel(String attributeName, String expectedValue){
if(HCNLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_HCNLabel(WebDriver driver, Properties properties){
if (getElement_HCNLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "HCNLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_HCNLabel(driver, properties)==null) return null;
}
HCNLabel.isDisplayed();
return HCNLabel;
}

public WebElement verifyEnabled_HCNLabel(Properties properties) throws Exception {
try{
HCNLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!HCNLabel.isEnabled()) {
throw new Exception("HCNLabel is not Enabled");
}
return HCNLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_HCNLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "HCNLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_HCNLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(HCNLabel).perform();
HCNLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_VAReportedResultLabel(Properties properties){
VAReportedResultLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_VAReportedResultLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(VAReportedResultLabel).click(VAReportedResultLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_VAReportedResultLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", VAReportedResultLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_VAReportedResultLabel(){
return VAReportedResultLabel.getText();
}

public void assertText_VAReportedResultLabel(String expectedValue){
Assert.assertEquals(expectedValue, VAReportedResultLabel.getText());
}

public boolean verifyText_VAReportedResultLabel(String expectedValue){
if(VAReportedResultLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_VAReportedResultLabel(String attributeName, String expectedValue){
if(VAReportedResultLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_VAReportedResultLabel(WebDriver driver, Properties properties){
if (getElement_VAReportedResultLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "VAReportedResultLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_VAReportedResultLabel(driver, properties)==null) return null;
}
VAReportedResultLabel.isDisplayed();
return VAReportedResultLabel;
}

public WebElement verifyEnabled_VAReportedResultLabel(Properties properties) throws Exception {
try{
VAReportedResultLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!VAReportedResultLabel.isEnabled()) {
throw new Exception("VAReportedResultLabel is not Enabled");
}
return VAReportedResultLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_VAReportedResultLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "VAReportedResultLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_VAReportedResultLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(VAReportedResultLabel).perform();
VAReportedResultLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddressLabel(Properties properties){
AddressLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddressLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddressLabel).click(AddressLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_AddressLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", AddressLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_AddressLabel(){
return AddressLabel.getText();
}

public void assertText_AddressLabel(String expectedValue){
Assert.assertEquals(expectedValue, AddressLabel.getText());
}

public boolean verifyText_AddressLabel(String expectedValue){
if(AddressLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_AddressLabel(String attributeName, String expectedValue){
if(AddressLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_AddressLabel(WebDriver driver, Properties properties){
if (getElement_AddressLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(Investigations.PAGE, "AddressLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_AddressLabel(driver, properties)==null) return null;
}
AddressLabel.isDisplayed();
return AddressLabel;
}

public WebElement verifyEnabled_AddressLabel(Properties properties) throws Exception {
try{
AddressLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!AddressLabel.isEnabled()) {
throw new Exception("AddressLabel is not Enabled");
}
return AddressLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_AddressLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, Investigations.PAGE, "AddressLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_AddressLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(AddressLabel).perform();
AddressLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "Investigations [InvestigationTitleLink]";
if (verifyPresent_InvestigationTitleLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [EditButton]";
if (verifyPresent_EditButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [AddEditAddressButton]";
if (verifyPresent_AddEditAddressButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [StatusLabel]";
if (verifyPresent_StatusLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [RecordTypeLabel]";
if (verifyPresent_RecordTypeLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [DetailsLabel]";
if (verifyPresent_DetailsLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [InvestigationOriginTextBox]";
if (verifyPresent_InvestigationOriginTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [EditInvestigationOriginButton]";
if (verifyPresent_EditInvestigationOriginButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [ClassificationTextBox]";
if (verifyPresent_ClassificationTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [EditClassificationButton]";
if (verifyPresent_EditClassificationButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [ReportedDateTextBox]";
if (verifyPresent_ReportedDateTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [EditReportedDateButton]";
if (verifyPresent_EditReportedDateButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [StartDateTextBox]";
if (verifyPresent_StartDateTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [EditStartDateButton]";
if (verifyPresent_EditStartDateButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [DateTimeOpenTextBox]";
if (verifyPresent_DateTimeOpenTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [RiskCategoryTextBox]";
if (verifyPresent_RiskCategoryTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [EditRiskCategoryButton]";
if (verifyPresent_EditRiskCategoryButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [EpisodeDateTypeTextBox]";
if (verifyPresent_EpisodeDateTypeTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [EditEpisodeDateTypeButton]";
if (verifyPresent_EditEpisodeDateTypeButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [EpisodeDateTextBox]";
if (verifyPresent_EpisodeDateTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [EditEpisodeDateButton]";
if (verifyPresent_EditEpisodeDateButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [NewLabResultReviewCheckBox]";
if (verifyPresent_NewLabResultReviewCheckBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [EditNewLabResultReviewButton]";
if (verifyPresent_EditNewLabResultReviewButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [EndIsolationTextBox]";
if (verifyPresent_EndIsolationTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [DiseaseGroupTextBox]";
if (verifyPresent_DiseaseGroupTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [EditDiseaseGroupButton]";
if (verifyPresent_EditDiseaseGroupButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [DiseaseTextBox]";
if (verifyPresent_DiseaseTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [EditDiseaseButton]";
if (verifyPresent_EditDiseaseButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [AetiologicAgentTextBox]";
if (verifyPresent_AetiologicAgentTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [EditAetiologicAgentButton]";
if (verifyPresent_EditAetiologicAgentButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [SubtypeTextBox]";
if (verifyPresent_SubtypeTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [EditSubtypeButton]";
if (verifyPresent_EditSubtypeButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [GroupTextBox]";
if (verifyPresent_GroupTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [EditGroupButton]";
if (verifyPresent_EditGroupButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [TeamsTextBox]";
if (verifyPresent_TeamsTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [EditTeamsButton]";
if (verifyPresent_EditTeamsButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [VirtualAssistantLabel]";
if (verifyPresent_VirtualAssistantLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [VASurveySentCheckBox]";
if (verifyPresent_VASurveySentCheckBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [EditVASurveySentButton]";
if (verifyPresent_EditVASurveySentButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [VASurveySentDateTextBox]";
if (verifyPresent_VASurveySentDateTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [EditVASurveySentDateButton]";
if (verifyPresent_EditVASurveySentDateButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [VASurveyCompletedDateTextBox]";
if (verifyPresent_VASurveyCompletedDateTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [EditVASurveyCompletedDateButton]";
if (verifyPresent_EditVASurveyCompletedDateButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [VATermsAcceptedCheckBox]";
if (verifyPresent_VATermsAcceptedCheckBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [EditVATermsAcceptedButton]";
if (verifyPresent_EditVATermsAcceptedButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [VASurveyPartiallyCompletedCheckBox]";
if (verifyPresent_VASurveyPartiallyCompletedCheckBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [VASurveyPartiallyCompletedDateTextBox]";
if (verifyPresent_VASurveyPartiallyCompletedDateTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [AbleToSelfIsolateTextBox]";
if (verifyPresent_AbleToSelfIsolateTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [FollowUpLabel]";
if (verifyPresent_FollowUpLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [FollowUpOutcomeTextBox]";
if (verifyPresent_FollowUpOutcomeTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [EditFollowUpOutcomeButton]";
if (verifyPresent_EditFollowUpOutcomeButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [InterviewCompletedDateTextBox]";
if (verifyPresent_InterviewCompletedDateTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [EditInterviewCompletedDateButton]";
if (verifyPresent_EditInterviewCompletedDateButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [ProvidedIsolationInstructionsCheckBox]";
if (verifyPresent_ProvidedIsolationInstructionsCheckBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [EditProvidedIsolationInstructionsButton]";
if (verifyPresent_EditProvidedIsolationInstructionsButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [NoContactsCheckBox]";
if (verifyPresent_NoContactsCheckBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [EditNoContactsButton]";
if (verifyPresent_EditNoContactsButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [ClientConsentsCheckBox]";
if (verifyPresent_ClientConsentsCheckBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [EditClientConsentsButton]";
if (verifyPresent_EditClientConsentsButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [ClientRefusedCheckBox]";
if (verifyPresent_ClientRefusedCheckBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [EditClientRefusedButton]";
if (verifyPresent_EditClientRefusedButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [DispositionTextBox]";
if (verifyPresent_DispositionTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [EditDispositionButton]";
if (verifyPresent_EditDispositionButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [DispositionDateTextBox]";
if (verifyPresent_DispositionDateTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [EditDispositionDateButton]";
if (verifyPresent_EditDispositionDateButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [RelatedObjectsLabel]";
if (verifyPresent_RelatedObjectsLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [InvestigationOutbreakTextBox]";
if (verifyPresent_InvestigationOutbreakTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [EditInvestigationOutbreakButton]";
if (verifyPresent_EditInvestigationOutbreakButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [LocationTextBox]";
if (verifyPresent_LocationTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [EditLocationButton]";
if (verifyPresent_EditLocationButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [PermanentAddressLabel]";
if (verifyPresent_PermanentAddressLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [DHUTextBox]";
if (verifyPresent_DHUTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [PermanentAdditionalAddressTextBox]";
if (verifyPresent_PermanentAdditionalAddressTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [EditPermanentAdditionalAddressButton]";
if (verifyPresent_EditPermanentAdditionalAddressButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [PermanentStreetTextBox]";
if (verifyPresent_PermanentStreetTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [EditPermanentStreetButton]";
if (verifyPresent_EditPermanentStreetButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [PermanentProvinceTextBox]";
if (verifyPresent_PermanentProvinceTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [EditPermanentProvinceButton]";
if (verifyPresent_EditPermanentProvinceButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [PermanentCityTextBox]";
if (verifyPresent_PermanentCityTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [EditPermanentCityButton]";
if (verifyPresent_EditPermanentCityButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [PermanentPostalCodeTextBox]";
if (verifyPresent_PermanentPostalCodeTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [EditPermanentPostalCodeButton]";
if (verifyPresent_EditPermanentPostalCodeButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [PermanentCountryTextBox]";
if (verifyPresent_PermanentCountryTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [EditPermanentCountryButton]";
if (verifyPresent_EditPermanentCountryButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [CurrentAddressLabel]";
if (verifyPresent_CurrentAddressLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [RHUTextBox]";
if (verifyPresent_RHUTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [CurrentAdditionalAddressTextBox]";
if (verifyPresent_CurrentAdditionalAddressTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [EditCurrentAdditionalAddressButton]";
if (verifyPresent_EditCurrentAdditionalAddressButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [CurrentStreetTextBox]";
if (verifyPresent_CurrentStreetTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [EditCurrentStreetButton]";
if (verifyPresent_EditCurrentStreetButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [CurrentProvinceTextBox]";
if (verifyPresent_CurrentProvinceTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [EditCurrentProvinceButton]";
if (verifyPresent_EditCurrentProvinceButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [CurrentCityTextBox]";
if (verifyPresent_CurrentCityTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [EditCurrentCityButton]";
if (verifyPresent_EditCurrentCityButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [CurrentPostalCodeTextBox]";
if (verifyPresent_CurrentPostalCodeTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [EditCurrentPostalCodeButton]";
if (verifyPresent_EditCurrentPostalCodeButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [CurrentCountryTextBox]";
if (verifyPresent_CurrentCountryTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [EditCurrentCountryButton]";
if (verifyPresent_EditCurrentCountryButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [EpidemiologicalInfoLabel]";
if (verifyPresent_EpidemiologicalInfoLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [HadConfirmedExposureCheckBox]";
if (verifyPresent_HadConfirmedExposureCheckBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [EditHadConfirmedExposureButton]";
if (verifyPresent_EditHadConfirmedExposureButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [TypeOfExposureTextBox]";
if (verifyPresent_TypeOfExposureTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [EditTypeOfExposureButton]";
if (verifyPresent_EditTypeOfExposureButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [EpidemiologiclinkageTextBox]";
if (verifyPresent_EpidemiologiclinkageTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [EditEpidemiologiclinkageButton]";
if (verifyPresent_EditEpidemiologiclinkageButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [EpidemiologiclinkStatusTextBox]";
if (verifyPresent_EpidemiologiclinkStatusTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [EditEpidemiologiclinkStatusButton]";
if (verifyPresent_EditEpidemiologiclinkStatusButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [RePositiveTextBox]";
if (verifyPresent_RePositiveTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [EditRePositiveButton]";
if (verifyPresent_EditRePositiveButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [RemotePositiveTextBox]";
if (verifyPresent_RemotePositiveTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [EditRemotePositiveButton]";
if (verifyPresent_EditRemotePositiveButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [InvestigationClosureLabel]";
if (verifyPresent_InvestigationClosureLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [ClosedReasonTextBox]";
if (verifyPresent_ClosedReasonTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [EditClosedReasonButton]";
if (verifyPresent_EditClosedReasonButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [ClosedReasonOtherTextBox]";
if (verifyPresent_ClosedReasonOtherTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [EditClosedReasonOtherButton]";
if (verifyPresent_EditClosedReasonOtherButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [DateTimeClosedTextBox]";
if (verifyPresent_DateTimeClosedTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [InvestigationClosureStatusTextBox]";
if (verifyPresent_InvestigationClosureStatusTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [EditInvestigationClosureStatusButton]";
if (verifyPresent_EditInvestigationClosureStatusButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [OutcomeTextBox]";
if (verifyPresent_OutcomeTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [EditOutcomeButton]";
if (verifyPresent_EditOutcomeButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [OutcomeDateTextBox]";
if (verifyPresent_OutcomeDateTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [EditOutcomeDateButton]";
if (verifyPresent_EditOutcomeDateButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [TypeOfDeathTextBox]";
if (verifyPresent_TypeOfDeathTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [EditTypeOfDeathButton]";
if (verifyPresent_EditTypeOfDeathButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [DateOfDeathTextBox]";
if (verifyPresent_DateOfDeathTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [EditDateOfDeathButton]";
if (verifyPresent_EditDateOfDeathButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [SystemInfoLabel]";
if (verifyPresent_SystemInfoLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [InvestigationOwnerTextBox]";
if (verifyPresent_InvestigationOwnerTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [ChangeOwnerButton]";
if (verifyPresent_ChangeOwnerButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [ContactNameTextBox]";
if (verifyPresent_ContactNameTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [EditContactNameButton]";
if (verifyPresent_EditContactNameButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [CreatedByTextBox]";
if (verifyPresent_CreatedByTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [PriorityTextBox]";
if (verifyPresent_PriorityTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [EditPriorityButton]";
if (verifyPresent_EditPriorityButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [LastModifiedByTextBox]";
if (verifyPresent_LastModifiedByTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [WebEmailTextBox]";
if (verifyPresent_WebEmailTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [EditWebEmailButton]";
if (verifyPresent_EditWebEmailButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [IPHISCaseIDTextBox]";
if (verifyPresent_IPHISCaseIDTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [EditIPHISCaseIDButton]";
if (verifyPresent_EditIPHISCaseIDButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [SubjectTextBox]";
if (verifyPresent_SubjectTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [EditSubjectButton]";
if (verifyPresent_EditSubjectButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [ClientNameTextBox]";
if (verifyPresent_ClientNameTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [EditClientNameButton]";
if (verifyPresent_EditClientNameButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [DescriptionTextBox]";
if (verifyPresent_DescriptionTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [EditDescriptionButton]";
if (verifyPresent_EditDescriptionButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [SourceSystemTextBox]";
if (verifyPresent_SourceSystemTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [EditSourceSystemButton]";
if (verifyPresent_EditSourceSystemButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [VANotesLabel]";
if (verifyPresent_VANotesLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [ClinicalNotesLabel]";
if (verifyPresent_ClinicalNotesLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [LabResultsLabel]";
if (verifyPresent_LabResultsLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [SymptomsLabel]";
if (verifyPresent_SymptomsLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [InterventionsLabel]";
if (verifyPresent_InterventionsLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [RiskFactorsLabel]";
if (verifyPresent_RiskFactorsLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [ComplicationsLabel]";
if (verifyPresent_ComplicationsLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [OpenActivitiesLabel]";
if (verifyPresent_OpenActivitiesLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [ActivityHistoryLabel]";
if (verifyPresent_ActivityHistoryLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [AttachmentsLabel]";
if (verifyPresent_AttachmentsLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [RelatedInvestigationsLabel]";
if (verifyPresent_RelatedInvestigationsLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [InvestigationHistoryLabel]";
if (verifyPresent_InvestigationHistoryLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [ClientDetailsLink]";
if (verifyPresent_ClientDetailsLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [NameLabel]";
if (verifyPresent_NameLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [NewInfoAvailableWebElement]";
if (verifyPresent_NewInfoAvailableWebElement(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [AliasLabel]";
if (verifyPresent_AliasLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [EmailLabel]";
if (verifyPresent_EmailLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [EmailTextLink]";
if (verifyPresent_EmailTextLink(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [HomePhoneLabel]";
if (verifyPresent_HomePhoneLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [DOBLabel]";
if (verifyPresent_DOBLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [MobileLabel]";
if (verifyPresent_MobileLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [AgeLabel]";
if (verifyPresent_AgeLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [PhoneLabel]";
if (verifyPresent_PhoneLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [WorkPhoneLabel]";
if (verifyPresent_WorkPhoneLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [IsHighRiskWebElement]";
if (verifyPresent_IsHighRiskWebElement(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [PreferredLanguageLabel]";
if (verifyPresent_PreferredLanguageLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [IsHealthCareWorkerWebElement]";
if (verifyPresent_IsHealthCareWorkerWebElement(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [IsinCongregateSettingWebElement]";
if (verifyPresent_IsinCongregateSettingWebElement(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [HCNLabel]";
if (verifyPresent_HCNLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [VAReportedResultLabel]";
if (verifyPresent_VAReportedResultLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "Investigations [AddressLabel]";
if (verifyPresent_AddressLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
