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

public class INV_ReportFilterPg extends  pageObjects.BasePage {

public static final String PAGE = "Panorama.INV_ReportFilterPg";
public static final String ObjectRepositoryJSON = "../TAF/common/locators_inv.json";

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReportRO0010Label")
private WebElement ReportRO0010Label;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0010ReportOutputRadioButton")
private WebElement RO0010ReportOutputRadioButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0010HPCLabel")
private WebElement RO0010HPCLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0010HPCList")
private WebElement RO0010HPCList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0010HPLTypeLabel")
private WebElement RO0010HPLTypeLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0010HPLTypeList")
private WebElement RO0010HPLTypeList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0010AvailableLotStatusList")
private WebElement RO0010AvailableLotStatusList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0010SlectAllLotStatusButton")
private WebElement RO0010SlectAllLotStatusButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0010SelectedLotStatusList")
private WebElement RO0010SelectedLotStatusList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0010ProductAltIDLabel")
private WebElement RO0010ProductAltIDLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0010ProductAltIDList")
private WebElement RO0010ProductAltIDList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0010MonthsToExpiryLabel")
private WebElement RO0010MonthsToExpiryLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0010MonthsToExpiryList")
private WebElement RO0010MonthsToExpiryList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "GenerateReportNowButton")
private WebElement GenerateReportNowButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ScheduleReportButton")
private WebElement ScheduleReportButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ResetButton")
private WebElement ResetButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "ReturnButton")
private WebElement ReturnButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0020ReportLabel")
private WebElement RO0020ReportLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0020ReportOutputRadioButton")
private WebElement RO0020ReportOutputRadioButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0020DrillDownOrderDetailsLabel")
private WebElement RO0020DrillDownOrderDetailsLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0020DrillDownOrderDetailsList")
private WebElement RO0020DrillDownOrderDetailsList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0030ReportLabel")
private WebElement RO0030ReportLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0030ReportOutputExcelRadioButton")
private WebElement RO0030ReportOutputExcelRadioButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0030StartDateTextBox")
private WebElement RO0030StartDateTextBox;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0030EndDateTextBox")
private WebElement RO0030EndDateTextBox;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0030HPLabel")
private WebElement RO0030HPLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0030HPList")
private WebElement RO0030HPList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0030AvailableCICategoryList")
private WebElement RO0030AvailableCICategoryList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0030SelectedCICategoryList")
private WebElement RO0030SelectedCICategoryList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0030SelecteAllCICategoryButton")
private WebElement RO0030SelecteAllCICategoryButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0030AvailableProductAlternateIDList")
private WebElement RO0030AvailableProductAlternateIDList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0030SelectedProductAlternateIDList")
private WebElement RO0030SelectedProductAlternateIDList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0030SelecteAllProductAlternateIDButton")
private WebElement RO0030SelecteAllProductAlternateIDButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0040ReportLabel")
private WebElement RO0040ReportLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0040ReportOutputPDFRadioButton")
private WebElement RO0040ReportOutputPDFRadioButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0040AvailableCIList")
private WebElement RO0040AvailableCIList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0040SelectedCIList")
private WebElement RO0040SelectedCIList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0040SelecteAllCIButton")
private WebElement RO0040SelecteAllCIButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0040DrillDownOrderDetailsLabel")
private WebElement RO0040DrillDownOrderDetailsLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0040DrillDownOrderDetailsList")
private WebElement RO0040DrillDownOrderDetailsList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0040HPLabel")
private WebElement RO0040HPLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0040HPList")
private WebElement RO0040HPList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0040ReplenishmentSourceLabel")
private WebElement RO0040ReplenishmentSourceLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0040ReplenishmentSourceList")
private WebElement RO0040ReplenishmentSourceList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0050ReportLabel")
private WebElement RO0050ReportLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0050ReportOutputPDFRadioButton")
private WebElement RO0050ReportOutputPDFRadioButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0050AvailableCIList")
private WebElement RO0050AvailableCIList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0050SelectedCIList")
private WebElement RO0050SelectedCIList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0050SelecteAllCIButton")
private WebElement RO0050SelecteAllCIButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0060ReportLabel")
private WebElement RO0060ReportLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0060ReportOutputPDFRadioButton")
private WebElement RO0060ReportOutputPDFRadioButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0060AvailableSDLList")
private WebElement RO0060AvailableSDLList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0060SelectedSDLList")
private WebElement RO0060SelectedSDLList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0060SelecteAllSDLButton")
private WebElement RO0060SelecteAllSDLButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0060AvailableHPList")
private WebElement RO0060AvailableHPList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0060SelectedHPList")
private WebElement RO0060SelectedHPList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0060SelecteAllHPButton")
private WebElement RO0060SelecteAllHPButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0060RunByLabel")
private WebElement RO0060RunByLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0060RunByList")
private WebElement RO0060RunByList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0070ReportLabel")
private WebElement RO0070ReportLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0070ReportOutputPDFRadioButton")
private WebElement RO0070ReportOutputPDFRadioButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0070ReturnToHPLabel")
private WebElement RO0070ReturnToHPLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0070ReturnToHPList")
private WebElement RO0070ReturnToHPList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0070AvailableDeliveryZonesList")
private WebElement RO0070AvailableDeliveryZonesList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0070SelectedDeliveryZonesList")
private WebElement RO0070SelectedDeliveryZonesList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0070SelecteAllDeliveryZonesButton")
private WebElement RO0070SelecteAllDeliveryZonesButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0090ReportLabel")
private WebElement RO0090ReportLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0090ReportOutputExcelRadioButton")
private WebElement RO0090ReportOutputExcelRadioButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0090GroupByLabel")
private WebElement RO0090GroupByLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0090GroupByList")
private WebElement RO0090GroupByList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0090ReplenishmentSourceLabel")
private WebElement RO0090ReplenishmentSourceLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0090ReplenishmentSourceList")
private WebElement RO0090ReplenishmentSourceList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0100ReportLabel")
private WebElement RO0100ReportLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0100ReportOutputExcelRadioButton")
private WebElement RO0100ReportOutputExcelRadioButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0100AvailableCIList")
private WebElement RO0100AvailableCIList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0100SelectedCIList")
private WebElement RO0100SelectedCIList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0100SelecteAllCIButton")
private WebElement RO0100SelecteAllCIButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0120ReportLabel")
private WebElement RO0120ReportLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0120ReportOutputExcelRadioButton")
private WebElement RO0120ReportOutputExcelRadioButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0120AvailableCIList")
private WebElement RO0120AvailableCIList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0120SelectedCIList")
private WebElement RO0120SelectedCIList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0120SelecteAllCIButton")
private WebElement RO0120SelecteAllCIButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0120HPCodeLabel")
private WebElement RO0120HPCodeLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0120HPCodeList")
private WebElement RO0120HPCodeList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0120NumberofMonthsLabel")
private WebElement RO0120NumberofMonthsLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0120NumberofMonthsList")
private WebElement RO0120NumberofMonthsList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0150ReportLabel")
private WebElement RO0150ReportLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0150ReportOutputPDFRadioButton")
private WebElement RO0150ReportOutputPDFRadioButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0150ReqTypeLabel")
private WebElement RO0150ReqTypeLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0150ReqTypeList")
private WebElement RO0150ReqTypeList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0150AvailableDeliveryZoneList")
private WebElement RO0150AvailableDeliveryZoneList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0150SelectedDeliveryZoneList")
private WebElement RO0150SelectedDeliveryZoneList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0150SelecteAllDeliveryZoneButton")
private WebElement RO0150SelecteAllDeliveryZoneButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0150AvailableReqIDList")
private WebElement RO0150AvailableReqIDList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0150SelectedReqIDList")
private WebElement RO0150SelectedReqIDList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0150SelecteAllReqIDButton")
private WebElement RO0150SelecteAllReqIDButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0150OriginalRePrintLabel")
private WebElement RO0150OriginalRePrintLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0150OriginalRePrintList")
private WebElement RO0150OriginalRePrintList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0150ReqTypeFO2Label")
private WebElement RO0150ReqTypeFO2Label;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0150ReqTypeFO2List")
private WebElement RO0150ReqTypeFO2List;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0150ReqIDTextBox")
private WebElement RO0150ReqIDTextBox;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0155ReportLabel")
private WebElement RO0155ReportLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0155ReportOutputPDFRadioButton")
private WebElement RO0155ReportOutputPDFRadioButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0158ReportLabel")
private WebElement RO0158ReportLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0158ReportOutputExcelRadioButton")
private WebElement RO0158ReportOutputExcelRadioButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0158DrilldownLevelLabel")
private WebElement RO0158DrilldownLevelLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0158DrilldownLevelList")
private WebElement RO0158DrilldownLevelList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0158ReturnToHPLabel")
private WebElement RO0158ReturnToHPLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0158ReturnToHPList")
private WebElement RO0158ReturnToHPList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0158StartDateTextBox")
private WebElement RO0158StartDateTextBox;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0158EndDateTextBox")
private WebElement RO0158EndDateTextBox;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0158ReturnTypeLabel")
private WebElement RO0158ReturnTypeLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0158ReturnTypeList")
private WebElement RO0158ReturnTypeList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0158AvailableReturnStatusList")
private WebElement RO0158AvailableReturnStatusList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0158SelectedReturnStatusList")
private WebElement RO0158SelectedReturnStatusList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0158SelecteAllReturnStatusButton")
private WebElement RO0158SelecteAllReturnStatusButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0158AvailableCatalogueCategoryList")
private WebElement RO0158AvailableCatalogueCategoryList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0158SelectedCatalogueCategoryList")
private WebElement RO0158SelectedCatalogueCategoryList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0158SelecteAllCatalogueCategoryButton")
private WebElement RO0158SelecteAllCatalogueCategoryButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0158AvailableAlternateIDList")
private WebElement RO0158AvailableAlternateIDList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0158SelectedAlternateIDList")
private WebElement RO0158SelectedAlternateIDList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0158SelecteAllAlternateIDButton")
private WebElement RO0158SelecteAllAlternateIDButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0160ReportLabel")
private WebElement RO0160ReportLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0160ReportOutputPDFRadioButton")
private WebElement RO0160ReportOutputPDFRadioButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0160ReqTypeLabel")
private WebElement RO0160ReqTypeLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0160ReqTypeList")
private WebElement RO0160ReqTypeList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0160ReqStatusLabel")
private WebElement RO0160ReqStatusLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0160ReqStatusList")
private WebElement RO0160ReqStatusList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0160AvailableReqIDList")
private WebElement RO0160AvailableReqIDList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0160SelectedReqIDList")
private WebElement RO0160SelectedReqIDList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0160SelecteAllReqIDButton")
private WebElement RO0160SelecteAllReqIDButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0160NumberOfLabelsTextBox")
private WebElement RO0160NumberOfLabelsTextBox;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0180ReportLabel")
private WebElement RO0180ReportLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0180ReportOutputExcelRadioButton")
private WebElement RO0180ReportOutputExcelRadioButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0180StartLabel")
private WebElement RO0180StartLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0180StartList")
private WebElement RO0180StartList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0180EndLabel")
private WebElement RO0180EndLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0180EndList")
private WebElement RO0180EndList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0180ReportUOMLabel")
private WebElement RO0180ReportUOMLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0180ReportUOMList")
private WebElement RO0180ReportUOMList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0180CatalogueCategoryLabel")
private WebElement RO0180CatalogueCategoryLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0180CatalogueCategoryList")
private WebElement RO0180CatalogueCategoryList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0180AgentLabel")
private WebElement RO0180AgentLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0180AgentList")
private WebElement RO0180AgentList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0180AvailableProductAlternateIDList")
private WebElement RO0180AvailableProductAlternateIDList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0180SelectedProductAlternateIDList")
private WebElement RO0180SelectedProductAlternateIDList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0180SelecteAllProductAlternateIDButton")
private WebElement RO0180SelecteAllProductAlternateIDButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0190ReportLabel")
private WebElement RO0190ReportLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0190ReportOutputPDFRadioButton")
private WebElement RO0190ReportOutputPDFRadioButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0190AvailableCatalogueCategoryList")
private WebElement RO0190AvailableCatalogueCategoryList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0190SelectedCatalogueCategoryList")
private WebElement RO0190SelectedCatalogueCategoryList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0190SelecteAllCatalogueCategoryButton")
private WebElement RO0190SelecteAllCatalogueCategoryButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0190AvailableProductAlternateIDList")
private WebElement RO0190AvailableProductAlternateIDList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0190SelectedProductAlternateIDList")
private WebElement RO0190SelectedProductAlternateIDList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0190SelecteAllProductAlternateIDButton")
private WebElement RO0190SelecteAllProductAlternateIDButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0190HPTypeLabel")
private WebElement RO0190HPTypeLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0190HPTypeList")
private WebElement RO0190HPTypeList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0190HPCodeNameLabel")
private WebElement RO0190HPCodeNameLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0190HPCodeNameList")
private WebElement RO0190HPCodeNameList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0200ReportLabel")
private WebElement RO0200ReportLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0200ReportOutputExcelRadioButton")
private WebElement RO0200ReportOutputExcelRadioButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0200ReplenishmentSourceLabel")
private WebElement RO0200ReplenishmentSourceLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0200ReplenishmentSourceList")
private WebElement RO0200ReplenishmentSourceList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0200OSStatusLabel")
private WebElement RO0200OSStatusLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0200OSStatusList")
private WebElement RO0200OSStatusList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0200AvailableOSList")
private WebElement RO0200AvailableOSList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0200SelectedOSList")
private WebElement RO0200SelectedOSList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0200SelecteAllOSButton")
private WebElement RO0200SelecteAllOSButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0210ReportLabel")
private WebElement RO0210ReportLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0210ReportOutputPDFRadioButton")
private WebElement RO0210ReportOutputPDFRadioButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0210ReportOutputExcelRadioButton")
private WebElement RO0210ReportOutputExcelRadioButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0210CatalogueCategoryLabel")
private WebElement RO0210CatalogueCategoryLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0210CatalogueCategoryList")
private WebElement RO0210CatalogueCategoryList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0210ProductAlternateIDLabel")
private WebElement RO0210ProductAlternateIDLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0210ProductAlternateIDList")
private WebElement RO0210ProductAlternateIDList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0210RecallLotNumberLabel")
private WebElement RO0210RecallLotNumberLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0210RecallLotNumberList")
private WebElement RO0210RecallLotNumberList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0210HoldingPointLabel")
private WebElement RO0210HoldingPointLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0210HoldingPointList")
private WebElement RO0210HoldingPointList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0219ReportLabel")
private WebElement RO0219ReportLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0219ReportOutputPDFRadioButton")
private WebElement RO0219ReportOutputPDFRadioButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0219StartDateTextBox")
private WebElement RO0219StartDateTextBox;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0219EndDateTextBox")
private WebElement RO0219EndDateTextBox;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0219HPCodeNameLabel")
private WebElement RO0219HPCodeNameLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0219HPCodeNameList")
private WebElement RO0219HPCodeNameList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0230ReportLabel")
private WebElement RO0230ReportLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0230ReportOutputPDFRadioButton")
private WebElement RO0230ReportOutputPDFRadioButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0230HPNameLabel")
private WebElement RO0230HPNameLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0230HPNameList")
private WebElement RO0230HPNameList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0230StartDateTextBox")
private WebElement RO0230StartDateTextBox;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0230EndDateTextBox")
private WebElement RO0230EndDateTextBox;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0230AvailableCatalogueCategoryList")
private WebElement RO0230AvailableCatalogueCategoryList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0230SelectedCatalogueCategoryList")
private WebElement RO0230SelectedCatalogueCategoryList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0230SelecteAllCatalogueCategoryButton")
private WebElement RO0230SelecteAllCatalogueCategoryButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0230AvailableProductAlternateIDList")
private WebElement RO0230AvailableProductAlternateIDList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0230SelectedProductAlternateIDList")
private WebElement RO0230SelectedProductAlternateIDList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0230SelecteAllProductAlternateIDButton")
private WebElement RO0230SelecteAllProductAlternateIDButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0260ReportLabel")
private WebElement RO0260ReportLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0260ReportOutputPDFRadioButton")
private WebElement RO0260ReportOutputPDFRadioButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0260ReqTypeLabel")
private WebElement RO0260ReqTypeLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0260ReqTypeList")
private WebElement RO0260ReqTypeList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0260ReqIDTextBox")
private WebElement RO0260ReqIDTextBox;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0260AvailableDeliveryZonesList")
private WebElement RO0260AvailableDeliveryZonesList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0260SelectedDeliveryZonesList")
private WebElement RO0260SelectedDeliveryZonesList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0260SelecteAllDeliveryZonesButton")
private WebElement RO0260SelecteAllDeliveryZonesButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0290ReportLabel")
private WebElement RO0290ReportLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0290ReportOutputPDFRadioButton")
private WebElement RO0290ReportOutputPDFRadioButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0290AvailableHPTypesList")
private WebElement RO0290AvailableHPTypesList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0290SelectedHPTypesList")
private WebElement RO0290SelectedHPTypesList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0290SelectHPTypeButton")
private WebElement RO0290SelectHPTypeButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0290SelecteAllHPTypesButton")
private WebElement RO0290SelecteAllHPTypesButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0290AvailableProductAlternateIDList")
private WebElement RO0290AvailableProductAlternateIDList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0290SelectedProductAlternateIDList")
private WebElement RO0290SelectedProductAlternateIDList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0290SelecteAllProductAlternateIDButton")
private WebElement RO0290SelecteAllProductAlternateIDButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0290SelectProductAlternateIDButton")
private WebElement RO0290SelectProductAlternateIDButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0295ReportLabel")
private WebElement RO0295ReportLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0295ReportOutputPDFRadioButton")
private WebElement RO0295ReportOutputPDFRadioButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0295ReportOutputExcelRadioButton")
private WebElement RO0295ReportOutputExcelRadioButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0295AvailableReqStatusList")
private WebElement RO0295AvailableReqStatusList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0295SelectedReqStatusList")
private WebElement RO0295SelectedReqStatusList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0295SelecteAllReqStatusButton")
private WebElement RO0295SelecteAllReqStatusButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0300ReportLabel")
private WebElement RO0300ReportLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0300ReportOutputExcelRadioButton")
private WebElement RO0300ReportOutputExcelRadioButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0300MassReqIDTextBox")
private WebElement RO0300MassReqIDTextBox;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0315ReportLabel")
private WebElement RO0315ReportLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0315ReportOutputExcelRadioButton")
private WebElement RO0315ReportOutputExcelRadioButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0315DrilldownLevelLabel")
private WebElement RO0315DrilldownLevelLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0315DrilldownLevelList")
private WebElement RO0315DrilldownLevelList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0315HPTypeLabel")
private WebElement RO0315HPTypeLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0315HPTypeList")
private WebElement RO0315HPTypeList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0315ReplenishmentSourceLabel")
private WebElement RO0315ReplenishmentSourceLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0315ReplenishmentSourceList")
private WebElement RO0315ReplenishmentSourceList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0315HPLTextBox")
private WebElement RO0315HPLTextBox;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0315ProdAltIDTextBox")
private WebElement RO0315ProdAltIDTextBox;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0315LotNumberTextBox")
private WebElement RO0315LotNumberTextBox;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0350ReportLabel")
private WebElement RO0350ReportLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0350ReportOutputExcelRadioButton")
private WebElement RO0350ReportOutputExcelRadioButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0350StartDateTextBox")
private WebElement RO0350StartDateTextBox;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0350EndDateTextBox")
private WebElement RO0350EndDateTextBox;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0365ReportLabel")
private WebElement RO0365ReportLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0365ReportOutputExcelRadioButton")
private WebElement RO0365ReportOutputExcelRadioButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0365StartDateTextBox")
private WebElement RO0365StartDateTextBox;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0365EndDateTextBox")
private WebElement RO0365EndDateTextBox;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0365PanoramaUserLabel")
private WebElement RO0365PanoramaUserLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0365PanoramaUserList")
private WebElement RO0365PanoramaUserList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0370ReportLabel")
private WebElement RO0370ReportLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0370ReportOutputPDFRadioButton")
private WebElement RO0370ReportOutputPDFRadioButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0370AvailableCatalogueCategoryList")
private WebElement RO0370AvailableCatalogueCategoryList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0370SelectedCatalogueCategoryList")
private WebElement RO0370SelectedCatalogueCategoryList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0370SelecteAllCatalogueCategoryButton")
private WebElement RO0370SelecteAllCatalogueCategoryButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0370AvailableContractStatusList")
private WebElement RO0370AvailableContractStatusList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0370SelectedContractStatusList")
private WebElement RO0370SelectedContractStatusList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0370SelecteAllContractStatusButton")
private WebElement RO0370SelecteAllContractStatusButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0374ReportLabel")
private WebElement RO0374ReportLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0374ReportOutputPDFRadioButton")
private WebElement RO0374ReportOutputPDFRadioButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0374ASCIDTextBox")
private WebElement RO0374ASCIDTextBox;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0380ReportLabel")
private WebElement RO0380ReportLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0380ReportOutputPDFRadioButton")
private WebElement RO0380ReportOutputPDFRadioButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0380IncludeHPLLabel")
private WebElement RO0380IncludeHPLLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0380IncludeHPLList")
private WebElement RO0380IncludeHPLList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0385ReportLabel")
private WebElement RO0385ReportLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0385ReportOutputPDFRadioButton")
private WebElement RO0385ReportOutputPDFRadioButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0385ManufacturerLabel")
private WebElement RO0385ManufacturerLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0385ManufacturerList")
private WebElement RO0385ManufacturerList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0385HPLTypeLabel")
private WebElement RO0385HPLTypeLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0385HPLTypeList")
private WebElement RO0385HPLTypeList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0385AvailableTradeNameList")
private WebElement RO0385AvailableTradeNameList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0385SelectedTradeNameList")
private WebElement RO0385SelectedTradeNameList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0385SelecteAllTradeNameButton")
private WebElement RO0385SelecteAllTradeNameButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0385NotesTextBox")
private WebElement RO0385NotesTextBox;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0385LotStatusLabel")
private WebElement RO0385LotStatusLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0385LotStatusList")
private WebElement RO0385LotStatusList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0387ReportLabel")
private WebElement RO0387ReportLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0387ReportOutputPDFRadioButton")
private WebElement RO0387ReportOutputPDFRadioButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0387StartDateTextBox")
private WebElement RO0387StartDateTextBox;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0387EndDateTextBox")
private WebElement RO0387EndDateTextBox;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0390ReportLabel")
private WebElement RO0390ReportLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0390ReportOutputExcelRadioButton")
private WebElement RO0390ReportOutputExcelRadioButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0390StartDateTextBox")
private WebElement RO0390StartDateTextBox;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0390EndDateTextBox")
private WebElement RO0390EndDateTextBox;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0390AvailableHPChartList")
private WebElement RO0390AvailableHPChartList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0390SelectedHPChartList")
private WebElement RO0390SelectedHPChartList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0390SelecteAllHPChartButton")
private WebElement RO0390SelecteAllHPChartButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0390InvoiceStatusLabel")
private WebElement RO0390InvoiceStatusLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0390InvoiceStatusList")
private WebElement RO0390InvoiceStatusList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0390TransactionLabel")
private WebElement RO0390TransactionLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0390TransactionList")
private WebElement RO0390TransactionList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0400ReportLabel")
private WebElement RO0400ReportLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0400ReportOutputPDFRadioButton")
private WebElement RO0400ReportOutputPDFRadioButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0400SPRNumberTextBox")
private WebElement RO0400SPRNumberTextBox;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0410ReportLabel")
private WebElement RO0410ReportLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0410ReportOutputPDFRadioButton")
private WebElement RO0410ReportOutputPDFRadioButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0410PONumberTextBox")
private WebElement RO0410PONumberTextBox;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0420ReportLabel")
private WebElement RO0420ReportLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0420ReportOutputPDFRadioButton")
private WebElement RO0420ReportOutputPDFRadioButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0420ProdDeliveryRequestNumberTextBox")
private WebElement RO0420ProdDeliveryRequestNumberTextBox;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0430ReportLabel")
private WebElement RO0430ReportLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0430ReportOutputPDFRadioButton")
private WebElement RO0430ReportOutputPDFRadioButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0430ReportOutputExcelRadioButton")
private WebElement RO0430ReportOutputExcelRadioButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0430StartDateTextBox")
private WebElement RO0430StartDateTextBox;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0430EndDateTextBox")
private WebElement RO0430EndDateTextBox;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0440ReportLabel")
private WebElement RO0440ReportLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0440ReportOutputPDFRadioButton")
private WebElement RO0440ReportOutputPDFRadioButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0440PDRNumberTextBox")
private WebElement RO0440PDRNumberTextBox;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO9200AReportLabel")
private WebElement RO9200AReportLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO9200AReportOutputPDFRadioButton")
private WebElement RO9200AReportOutputPDFRadioButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO9200ACountNumberTextBox")
private WebElement RO9200ACountNumberTextBox;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO9200APageBreakLabel")
private WebElement RO9200APageBreakLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO9200APageBreakList")
private WebElement RO9200APageBreakList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO9200AHPLTypeLabel")
private WebElement RO9200AHPLTypeLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO9200AHPLTypeList")
private WebElement RO9200AHPLTypeList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO9200AAvailableHPLCodeList")
private WebElement RO9200AAvailableHPLCodeList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO9200ASelectedHPLCodeList")
private WebElement RO9200ASelectedHPLCodeList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO9200ASelecteAllHPLCodeButton")
private WebElement RO9200ASelecteAllHPLCodeButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO9200BReportLabel")
private WebElement RO9200BReportLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO9200BReportOutputPDFRadioButton")
private WebElement RO9200BReportOutputPDFRadioButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO9200BVarianceBasedOnLabel")
private WebElement RO9200BVarianceBasedOnLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO9200BVarianceBasedOnList")
private WebElement RO9200BVarianceBasedOnList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO9200BCountNumberTextBox")
private WebElement RO9200BCountNumberTextBox;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO9200BDollarVarianceThresholdTextBox")
private WebElement RO9200BDollarVarianceThresholdTextBox;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO9200BQtyVarianceThresholdTextBox")
private WebElement RO9200BQtyVarianceThresholdTextBox;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO9200BPercentVarianceThresholdTextBox")
private WebElement RO9200BPercentVarianceThresholdTextBox;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO9200BSortSequenceLabel")
private WebElement RO9200BSortSequenceLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO9200BSortSequenceList")
private WebElement RO9200BSortSequenceList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO9200BHPLTypeLabel")
private WebElement RO9200BHPLTypeLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO9200BHPLTypeList")
private WebElement RO9200BHPLTypeList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO9200BAvailableHPLCodeList")
private WebElement RO9200BAvailableHPLCodeList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO9200BSelectedHPLCodeList")
private WebElement RO9200BSelectedHPLCodeList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO9200BSelecteAllHPLCodeButton")
private WebElement RO9200BSelecteAllHPLCodeButton;

public void click_ReportRO0010Label(Properties properties){
ReportRO0010Label.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReportRO0010Label_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReportRO0010Label).click(ReportRO0010Label).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_ReportRO0010Label_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReportRO0010Label);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_ReportRO0010Label(){
return ReportRO0010Label.getText();
}

public void assertText_ReportRO0010Label(String expectedValue){
Assert.assertEquals(expectedValue, ReportRO0010Label.getText());
}

public boolean verifyText_ReportRO0010Label(String expectedValue){
if(ReportRO0010Label.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_ReportRO0010Label(String attributeName, String expectedValue){
if(ReportRO0010Label.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReportRO0010Label(WebDriver driver, Properties properties){
if (getElement_ReportRO0010Label(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "ReportRO0010Label");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_ReportRO0010Label(driver, properties)==null) return null;
}
ReportRO0010Label.isDisplayed();
return ReportRO0010Label;
}

public WebElement verifyEnabled_ReportRO0010Label(Properties properties) throws Exception {
try{
ReportRO0010Label.isDisplayed();
Thread.sleep(properties.waitLong);
if(!ReportRO0010Label.isEnabled()) {
throw new Exception("ReportRO0010Label is not Enabled");
}
return ReportRO0010Label;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReportRO0010Label(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "ReportRO0010Label");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ReportRO0010Label(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(ReportRO0010Label).perform();
ReportRO0010Label.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0010ReportOutputRadioButton(String attributeName, String expectedValue){
if(RO0010ReportOutputRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0010ReportOutputRadioButton(WebDriver driver, Properties properties){
if (getElement_RO0010ReportOutputRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0010ReportOutputRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0010ReportOutputRadioButton(driver, properties)==null) return null;
}
RO0010ReportOutputRadioButton.isDisplayed();
return RO0010ReportOutputRadioButton;
}

public WebElement verifyEnabled_RO0010ReportOutputRadioButton(Properties properties) throws Exception {
try{
RO0010ReportOutputRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0010ReportOutputRadioButton.isEnabled()) {
throw new Exception("RO0010ReportOutputRadioButton is not Enabled");
}
return RO0010ReportOutputRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0010ReportOutputRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0010ReportOutputRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0010ReportOutputRadioButton(Properties properties){
if(!RO0010ReportOutputRadioButton.isSelected()){
RO0010ReportOutputRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0010ReportOutputRadioButton(){
return RO0010ReportOutputRadioButton.isSelected();
}

public void click_RO0010HPCLabel(Properties properties){
RO0010HPCLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0010HPCLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0010HPCLabel).click(RO0010HPCLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0010HPCLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0010HPCLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0010HPCLabel(){
return RO0010HPCLabel.getText();
}

public void assertText_RO0010HPCLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0010HPCLabel.getText());
}

public boolean verifyText_RO0010HPCLabel(String expectedValue){
if(RO0010HPCLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0010HPCLabel(String attributeName, String expectedValue){
if(RO0010HPCLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0010HPCLabel(WebDriver driver, Properties properties){
if (getElement_RO0010HPCLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0010HPCLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0010HPCLabel(driver, properties)==null) return null;
}
RO0010HPCLabel.isDisplayed();
return RO0010HPCLabel;
}

public WebElement verifyEnabled_RO0010HPCLabel(Properties properties) throws Exception {
try{
RO0010HPCLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0010HPCLabel.isEnabled()) {
throw new Exception("RO0010HPCLabel is not Enabled");
}
return RO0010HPCLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0010HPCLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0010HPCLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0010HPCLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0010HPCLabel).perform();
RO0010HPCLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0010HPCList(String attributeName, String expectedValue){
if(RO0010HPCList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0010HPCList(WebDriver driver, Properties properties){
if (getElement_RO0010HPCList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0010HPCList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0010HPCList(driver, properties)==null) return null;
}
RO0010HPCList.isDisplayed();
return RO0010HPCList;
}

public WebElement verifyEnabled_RO0010HPCList(Properties properties) throws Exception {
try{
RO0010HPCList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0010HPCList.isEnabled()) {
throw new Exception("RO0010HPCList is not Enabled");
}
return RO0010HPCList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0010HPCList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0010HPCList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0010HPCList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0010HPCList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0010HPCList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0010HPCList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0010HPLTypeLabel(Properties properties){
RO0010HPLTypeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0010HPLTypeLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0010HPLTypeLabel).click(RO0010HPLTypeLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0010HPLTypeLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0010HPLTypeLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0010HPLTypeLabel(){
return RO0010HPLTypeLabel.getText();
}

public void assertText_RO0010HPLTypeLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0010HPLTypeLabel.getText());
}

public boolean verifyText_RO0010HPLTypeLabel(String expectedValue){
if(RO0010HPLTypeLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0010HPLTypeLabel(String attributeName, String expectedValue){
if(RO0010HPLTypeLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0010HPLTypeLabel(WebDriver driver, Properties properties){
if (getElement_RO0010HPLTypeLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0010HPLTypeLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0010HPLTypeLabel(driver, properties)==null) return null;
}
RO0010HPLTypeLabel.isDisplayed();
return RO0010HPLTypeLabel;
}

public WebElement verifyEnabled_RO0010HPLTypeLabel(Properties properties) throws Exception {
try{
RO0010HPLTypeLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0010HPLTypeLabel.isEnabled()) {
throw new Exception("RO0010HPLTypeLabel is not Enabled");
}
return RO0010HPLTypeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0010HPLTypeLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0010HPLTypeLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0010HPLTypeLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0010HPLTypeLabel).perform();
RO0010HPLTypeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0010HPLTypeList(String attributeName, String expectedValue){
if(RO0010HPLTypeList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0010HPLTypeList(WebDriver driver, Properties properties){
if (getElement_RO0010HPLTypeList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0010HPLTypeList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0010HPLTypeList(driver, properties)==null) return null;
}
RO0010HPLTypeList.isDisplayed();
return RO0010HPLTypeList;
}

public WebElement verifyEnabled_RO0010HPLTypeList(Properties properties) throws Exception {
try{
RO0010HPLTypeList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0010HPLTypeList.isEnabled()) {
throw new Exception("RO0010HPLTypeList is not Enabled");
}
return RO0010HPLTypeList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0010HPLTypeList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0010HPLTypeList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0010HPLTypeList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0010HPLTypeList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0010HPLTypeList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0010HPLTypeList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0010AvailableLotStatusList(String attributeName, String expectedValue){
if(RO0010AvailableLotStatusList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0010AvailableLotStatusList(WebDriver driver, Properties properties){
if (getElement_RO0010AvailableLotStatusList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0010AvailableLotStatusList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0010AvailableLotStatusList(driver, properties)==null) return null;
}
RO0010AvailableLotStatusList.isDisplayed();
return RO0010AvailableLotStatusList;
}

public WebElement verifyEnabled_RO0010AvailableLotStatusList(Properties properties) throws Exception {
try{
RO0010AvailableLotStatusList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0010AvailableLotStatusList.isEnabled()) {
throw new Exception("RO0010AvailableLotStatusList is not Enabled");
}
return RO0010AvailableLotStatusList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0010AvailableLotStatusList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0010AvailableLotStatusList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0010AvailableLotStatusList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0010AvailableLotStatusList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0010AvailableLotStatusList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0010AvailableLotStatusList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0010SlectAllLotStatusButton(Properties properties){
RO0010SlectAllLotStatusButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0010SlectAllLotStatusButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0010SlectAllLotStatusButton).click(RO0010SlectAllLotStatusButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0010SlectAllLotStatusButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0010SlectAllLotStatusButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0010SlectAllLotStatusButton(String attributeName, String expectedValue){
if(RO0010SlectAllLotStatusButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0010SlectAllLotStatusButton(WebDriver driver, Properties properties){
if (getElement_RO0010SlectAllLotStatusButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0010SlectAllLotStatusButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0010SlectAllLotStatusButton(driver, properties)==null) return null;
}
RO0010SlectAllLotStatusButton.isDisplayed();
return RO0010SlectAllLotStatusButton;
}

public WebElement verifyEnabled_RO0010SlectAllLotStatusButton(Properties properties) throws Exception {
try{
RO0010SlectAllLotStatusButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0010SlectAllLotStatusButton.isEnabled()) {
throw new Exception("RO0010SlectAllLotStatusButton is not Enabled");
}
return RO0010SlectAllLotStatusButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0010SlectAllLotStatusButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0010SlectAllLotStatusButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_RO0010SelectedLotStatusList(String attributeName, String expectedValue){
if(RO0010SelectedLotStatusList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0010SelectedLotStatusList(WebDriver driver, Properties properties){
if (getElement_RO0010SelectedLotStatusList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0010SelectedLotStatusList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0010SelectedLotStatusList(driver, properties)==null) return null;
}
RO0010SelectedLotStatusList.isDisplayed();
return RO0010SelectedLotStatusList;
}

public WebElement verifyEnabled_RO0010SelectedLotStatusList(Properties properties) throws Exception {
try{
RO0010SelectedLotStatusList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0010SelectedLotStatusList.isEnabled()) {
throw new Exception("RO0010SelectedLotStatusList is not Enabled");
}
return RO0010SelectedLotStatusList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0010SelectedLotStatusList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0010SelectedLotStatusList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0010SelectedLotStatusList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0010SelectedLotStatusList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0010SelectedLotStatusList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0010SelectedLotStatusList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0010ProductAltIDLabel(Properties properties){
RO0010ProductAltIDLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0010ProductAltIDLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0010ProductAltIDLabel).click(RO0010ProductAltIDLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0010ProductAltIDLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0010ProductAltIDLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0010ProductAltIDLabel(){
return RO0010ProductAltIDLabel.getText();
}

public void assertText_RO0010ProductAltIDLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0010ProductAltIDLabel.getText());
}

public boolean verifyText_RO0010ProductAltIDLabel(String expectedValue){
if(RO0010ProductAltIDLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0010ProductAltIDLabel(String attributeName, String expectedValue){
if(RO0010ProductAltIDLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0010ProductAltIDLabel(WebDriver driver, Properties properties){
if (getElement_RO0010ProductAltIDLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0010ProductAltIDLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0010ProductAltIDLabel(driver, properties)==null) return null;
}
RO0010ProductAltIDLabel.isDisplayed();
return RO0010ProductAltIDLabel;
}

public WebElement verifyEnabled_RO0010ProductAltIDLabel(Properties properties) throws Exception {
try{
RO0010ProductAltIDLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0010ProductAltIDLabel.isEnabled()) {
throw new Exception("RO0010ProductAltIDLabel is not Enabled");
}
return RO0010ProductAltIDLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0010ProductAltIDLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0010ProductAltIDLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0010ProductAltIDLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0010ProductAltIDLabel).perform();
RO0010ProductAltIDLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0010ProductAltIDList(String attributeName, String expectedValue){
if(RO0010ProductAltIDList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0010ProductAltIDList(WebDriver driver, Properties properties){
if (getElement_RO0010ProductAltIDList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0010ProductAltIDList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0010ProductAltIDList(driver, properties)==null) return null;
}
RO0010ProductAltIDList.isDisplayed();
return RO0010ProductAltIDList;
}

public WebElement verifyEnabled_RO0010ProductAltIDList(Properties properties) throws Exception {
try{
RO0010ProductAltIDList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0010ProductAltIDList.isEnabled()) {
throw new Exception("RO0010ProductAltIDList is not Enabled");
}
return RO0010ProductAltIDList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0010ProductAltIDList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0010ProductAltIDList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0010ProductAltIDList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0010ProductAltIDList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0010ProductAltIDList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0010ProductAltIDList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0010MonthsToExpiryLabel(Properties properties){
RO0010MonthsToExpiryLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0010MonthsToExpiryLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0010MonthsToExpiryLabel).click(RO0010MonthsToExpiryLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0010MonthsToExpiryLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0010MonthsToExpiryLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0010MonthsToExpiryLabel(){
return RO0010MonthsToExpiryLabel.getText();
}

public void assertText_RO0010MonthsToExpiryLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0010MonthsToExpiryLabel.getText());
}

public boolean verifyText_RO0010MonthsToExpiryLabel(String expectedValue){
if(RO0010MonthsToExpiryLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0010MonthsToExpiryLabel(String attributeName, String expectedValue){
if(RO0010MonthsToExpiryLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0010MonthsToExpiryLabel(WebDriver driver, Properties properties){
if (getElement_RO0010MonthsToExpiryLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0010MonthsToExpiryLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0010MonthsToExpiryLabel(driver, properties)==null) return null;
}
RO0010MonthsToExpiryLabel.isDisplayed();
return RO0010MonthsToExpiryLabel;
}

public WebElement verifyEnabled_RO0010MonthsToExpiryLabel(Properties properties) throws Exception {
try{
RO0010MonthsToExpiryLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0010MonthsToExpiryLabel.isEnabled()) {
throw new Exception("RO0010MonthsToExpiryLabel is not Enabled");
}
return RO0010MonthsToExpiryLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0010MonthsToExpiryLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0010MonthsToExpiryLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0010MonthsToExpiryLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0010MonthsToExpiryLabel).perform();
RO0010MonthsToExpiryLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0010MonthsToExpiryList(String attributeName, String expectedValue){
if(RO0010MonthsToExpiryList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0010MonthsToExpiryList(WebDriver driver, Properties properties){
if (getElement_RO0010MonthsToExpiryList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0010MonthsToExpiryList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0010MonthsToExpiryList(driver, properties)==null) return null;
}
RO0010MonthsToExpiryList.isDisplayed();
return RO0010MonthsToExpiryList;
}

public WebElement verifyEnabled_RO0010MonthsToExpiryList(Properties properties) throws Exception {
try{
RO0010MonthsToExpiryList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0010MonthsToExpiryList.isEnabled()) {
throw new Exception("RO0010MonthsToExpiryList is not Enabled");
}
return RO0010MonthsToExpiryList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0010MonthsToExpiryList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0010MonthsToExpiryList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0010MonthsToExpiryList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0010MonthsToExpiryList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0010MonthsToExpiryList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0010MonthsToExpiryList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_GenerateReportNowButton(Properties properties){
GenerateReportNowButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_GenerateReportNowButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(GenerateReportNowButton).click(GenerateReportNowButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_GenerateReportNowButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", GenerateReportNowButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_GenerateReportNowButton(String attributeName, String expectedValue){
if(GenerateReportNowButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_GenerateReportNowButton(WebDriver driver, Properties properties){
if (getElement_GenerateReportNowButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "GenerateReportNowButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_GenerateReportNowButton(driver, properties)==null) return null;
}
GenerateReportNowButton.isDisplayed();
return GenerateReportNowButton;
}

public WebElement verifyEnabled_GenerateReportNowButton(Properties properties) throws Exception {
try{
GenerateReportNowButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!GenerateReportNowButton.isEnabled()) {
throw new Exception("GenerateReportNowButton is not Enabled");
}
return GenerateReportNowButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_GenerateReportNowButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "GenerateReportNowButton");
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
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "ScheduleReportButton");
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
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "ScheduleReportButton");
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
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "ResetButton");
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
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "ResetButton");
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
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "ReturnButton");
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
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "ReturnButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RO0020ReportLabel(Properties properties){
RO0020ReportLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0020ReportLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0020ReportLabel).click(RO0020ReportLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0020ReportLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0020ReportLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0020ReportLabel(){
return RO0020ReportLabel.getText();
}

public void assertText_RO0020ReportLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0020ReportLabel.getText());
}

public boolean verifyText_RO0020ReportLabel(String expectedValue){
if(RO0020ReportLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0020ReportLabel(String attributeName, String expectedValue){
if(RO0020ReportLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0020ReportLabel(WebDriver driver, Properties properties){
if (getElement_RO0020ReportLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0020ReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0020ReportLabel(driver, properties)==null) return null;
}
RO0020ReportLabel.isDisplayed();
return RO0020ReportLabel;
}

public WebElement verifyEnabled_RO0020ReportLabel(Properties properties) throws Exception {
try{
RO0020ReportLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0020ReportLabel.isEnabled()) {
throw new Exception("RO0020ReportLabel is not Enabled");
}
return RO0020ReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0020ReportLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0020ReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0020ReportLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0020ReportLabel).perform();
RO0020ReportLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0020ReportOutputRadioButton(String attributeName, String expectedValue){
if(RO0020ReportOutputRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0020ReportOutputRadioButton(WebDriver driver, Properties properties){
if (getElement_RO0020ReportOutputRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0020ReportOutputRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0020ReportOutputRadioButton(driver, properties)==null) return null;
}
RO0020ReportOutputRadioButton.isDisplayed();
return RO0020ReportOutputRadioButton;
}

public WebElement verifyEnabled_RO0020ReportOutputRadioButton(Properties properties) throws Exception {
try{
RO0020ReportOutputRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0020ReportOutputRadioButton.isEnabled()) {
throw new Exception("RO0020ReportOutputRadioButton is not Enabled");
}
return RO0020ReportOutputRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0020ReportOutputRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0020ReportOutputRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0020ReportOutputRadioButton(Properties properties){
if(!RO0020ReportOutputRadioButton.isSelected()){
RO0020ReportOutputRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0020ReportOutputRadioButton(){
return RO0020ReportOutputRadioButton.isSelected();
}

public void click_RO0020DrillDownOrderDetailsLabel(Properties properties){
RO0020DrillDownOrderDetailsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0020DrillDownOrderDetailsLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0020DrillDownOrderDetailsLabel).click(RO0020DrillDownOrderDetailsLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0020DrillDownOrderDetailsLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0020DrillDownOrderDetailsLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0020DrillDownOrderDetailsLabel(){
return RO0020DrillDownOrderDetailsLabel.getText();
}

public void assertText_RO0020DrillDownOrderDetailsLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0020DrillDownOrderDetailsLabel.getText());
}

public boolean verifyText_RO0020DrillDownOrderDetailsLabel(String expectedValue){
if(RO0020DrillDownOrderDetailsLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0020DrillDownOrderDetailsLabel(String attributeName, String expectedValue){
if(RO0020DrillDownOrderDetailsLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0020DrillDownOrderDetailsLabel(WebDriver driver, Properties properties){
if (getElement_RO0020DrillDownOrderDetailsLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0020DrillDownOrderDetailsLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0020DrillDownOrderDetailsLabel(driver, properties)==null) return null;
}
RO0020DrillDownOrderDetailsLabel.isDisplayed();
return RO0020DrillDownOrderDetailsLabel;
}

public WebElement verifyEnabled_RO0020DrillDownOrderDetailsLabel(Properties properties) throws Exception {
try{
RO0020DrillDownOrderDetailsLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0020DrillDownOrderDetailsLabel.isEnabled()) {
throw new Exception("RO0020DrillDownOrderDetailsLabel is not Enabled");
}
return RO0020DrillDownOrderDetailsLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0020DrillDownOrderDetailsLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0020DrillDownOrderDetailsLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0020DrillDownOrderDetailsLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0020DrillDownOrderDetailsLabel).perform();
RO0020DrillDownOrderDetailsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0020DrillDownOrderDetailsList(String attributeName, String expectedValue){
if(RO0020DrillDownOrderDetailsList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0020DrillDownOrderDetailsList(WebDriver driver, Properties properties){
if (getElement_RO0020DrillDownOrderDetailsList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0020DrillDownOrderDetailsList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0020DrillDownOrderDetailsList(driver, properties)==null) return null;
}
RO0020DrillDownOrderDetailsList.isDisplayed();
return RO0020DrillDownOrderDetailsList;
}

public WebElement verifyEnabled_RO0020DrillDownOrderDetailsList(Properties properties) throws Exception {
try{
RO0020DrillDownOrderDetailsList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0020DrillDownOrderDetailsList.isEnabled()) {
throw new Exception("RO0020DrillDownOrderDetailsList is not Enabled");
}
return RO0020DrillDownOrderDetailsList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0020DrillDownOrderDetailsList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0020DrillDownOrderDetailsList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0020DrillDownOrderDetailsList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0020DrillDownOrderDetailsList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0020DrillDownOrderDetailsList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0020DrillDownOrderDetailsList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0030ReportLabel(Properties properties){
RO0030ReportLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0030ReportLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0030ReportLabel).click(RO0030ReportLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0030ReportLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0030ReportLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0030ReportLabel(){
return RO0030ReportLabel.getText();
}

public void assertText_RO0030ReportLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0030ReportLabel.getText());
}

public boolean verifyText_RO0030ReportLabel(String expectedValue){
if(RO0030ReportLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0030ReportLabel(String attributeName, String expectedValue){
if(RO0030ReportLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0030ReportLabel(WebDriver driver, Properties properties){
if (getElement_RO0030ReportLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0030ReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0030ReportLabel(driver, properties)==null) return null;
}
RO0030ReportLabel.isDisplayed();
return RO0030ReportLabel;
}

public WebElement verifyEnabled_RO0030ReportLabel(Properties properties) throws Exception {
try{
RO0030ReportLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0030ReportLabel.isEnabled()) {
throw new Exception("RO0030ReportLabel is not Enabled");
}
return RO0030ReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0030ReportLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0030ReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0030ReportLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0030ReportLabel).perform();
RO0030ReportLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0030ReportOutputExcelRadioButton(String attributeName, String expectedValue){
if(RO0030ReportOutputExcelRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0030ReportOutputExcelRadioButton(WebDriver driver, Properties properties){
if (getElement_RO0030ReportOutputExcelRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0030ReportOutputExcelRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0030ReportOutputExcelRadioButton(driver, properties)==null) return null;
}
RO0030ReportOutputExcelRadioButton.isDisplayed();
return RO0030ReportOutputExcelRadioButton;
}

public WebElement verifyEnabled_RO0030ReportOutputExcelRadioButton(Properties properties) throws Exception {
try{
RO0030ReportOutputExcelRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0030ReportOutputExcelRadioButton.isEnabled()) {
throw new Exception("RO0030ReportOutputExcelRadioButton is not Enabled");
}
return RO0030ReportOutputExcelRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0030ReportOutputExcelRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0030ReportOutputExcelRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0030ReportOutputExcelRadioButton(Properties properties){
if(!RO0030ReportOutputExcelRadioButton.isSelected()){
RO0030ReportOutputExcelRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0030ReportOutputExcelRadioButton(){
return RO0030ReportOutputExcelRadioButton.isSelected();
}

public void fill_RO0030StartDateTextBox(String expectedValue, long millis) throws Exception {
RO0030StartDateTextBox.clear();
if(expectedValue.trim().length()>0){
RO0030StartDateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO0030StartDateTextBox(Properties properties){
RO0030StartDateTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0030StartDateTextBox(Properties properties){
RO0030StartDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0030StartDateTextBox(){
return RO0030StartDateTextBox.getAttribute("value");
}

public void assertText_RO0030StartDateTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO0030StartDateTextBox.getText());
}

public boolean verifyText_RO0030StartDateTextBox(String expectedValue){
if(RO0030StartDateTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0030StartDateTextBox(String attributeName, String expectedValue){
if(RO0030StartDateTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0030StartDateTextBox(WebDriver driver, Properties properties){
if (getElement_RO0030StartDateTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0030StartDateTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0030StartDateTextBox(driver, properties)==null) return null;
}
RO0030StartDateTextBox.isDisplayed();
return RO0030StartDateTextBox;
}

public WebElement verifyEnabled_RO0030StartDateTextBox(Properties properties) throws Exception {
try{
RO0030StartDateTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0030StartDateTextBox.isEnabled()) {
throw new Exception("RO0030StartDateTextBox is not Enabled");
}
return RO0030StartDateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0030StartDateTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0030StartDateTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0030StartDateTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0030StartDateTextBox).perform();
RO0030StartDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RO0030EndDateTextBox(String expectedValue, long millis) throws Exception {
RO0030EndDateTextBox.clear();
if(expectedValue.trim().length()>0){
RO0030EndDateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO0030EndDateTextBox(Properties properties){
RO0030EndDateTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0030EndDateTextBox(Properties properties){
RO0030EndDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0030EndDateTextBox(){
return RO0030EndDateTextBox.getAttribute("value");
}

public void assertText_RO0030EndDateTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO0030EndDateTextBox.getText());
}

public boolean verifyText_RO0030EndDateTextBox(String expectedValue){
if(RO0030EndDateTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0030EndDateTextBox(String attributeName, String expectedValue){
if(RO0030EndDateTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0030EndDateTextBox(WebDriver driver, Properties properties){
if (getElement_RO0030EndDateTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0030EndDateTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0030EndDateTextBox(driver, properties)==null) return null;
}
RO0030EndDateTextBox.isDisplayed();
return RO0030EndDateTextBox;
}

public WebElement verifyEnabled_RO0030EndDateTextBox(Properties properties) throws Exception {
try{
RO0030EndDateTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0030EndDateTextBox.isEnabled()) {
throw new Exception("RO0030EndDateTextBox is not Enabled");
}
return RO0030EndDateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0030EndDateTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0030EndDateTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0030EndDateTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0030EndDateTextBox).perform();
RO0030EndDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0030HPLabel(Properties properties){
RO0030HPLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0030HPLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0030HPLabel).click(RO0030HPLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0030HPLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0030HPLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0030HPLabel(){
return RO0030HPLabel.getText();
}

public void assertText_RO0030HPLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0030HPLabel.getText());
}

public boolean verifyText_RO0030HPLabel(String expectedValue){
if(RO0030HPLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0030HPLabel(String attributeName, String expectedValue){
if(RO0030HPLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0030HPLabel(WebDriver driver, Properties properties){
if (getElement_RO0030HPLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0030HPLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0030HPLabel(driver, properties)==null) return null;
}
RO0030HPLabel.isDisplayed();
return RO0030HPLabel;
}

public WebElement verifyEnabled_RO0030HPLabel(Properties properties) throws Exception {
try{
RO0030HPLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0030HPLabel.isEnabled()) {
throw new Exception("RO0030HPLabel is not Enabled");
}
return RO0030HPLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0030HPLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0030HPLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0030HPLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0030HPLabel).perform();
RO0030HPLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0030HPList(String attributeName, String expectedValue){
if(RO0030HPList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0030HPList(WebDriver driver, Properties properties){
if (getElement_RO0030HPList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0030HPList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0030HPList(driver, properties)==null) return null;
}
RO0030HPList.isDisplayed();
return RO0030HPList;
}

public WebElement verifyEnabled_RO0030HPList(Properties properties) throws Exception {
try{
RO0030HPList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0030HPList.isEnabled()) {
throw new Exception("RO0030HPList is not Enabled");
}
return RO0030HPList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0030HPList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0030HPList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0030HPList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0030HPList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0030HPList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0030HPList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0030AvailableCICategoryList(String attributeName, String expectedValue){
if(RO0030AvailableCICategoryList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0030AvailableCICategoryList(WebDriver driver, Properties properties){
if (getElement_RO0030AvailableCICategoryList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0030AvailableCICategoryList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0030AvailableCICategoryList(driver, properties)==null) return null;
}
RO0030AvailableCICategoryList.isDisplayed();
return RO0030AvailableCICategoryList;
}

public WebElement verifyEnabled_RO0030AvailableCICategoryList(Properties properties) throws Exception {
try{
RO0030AvailableCICategoryList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0030AvailableCICategoryList.isEnabled()) {
throw new Exception("RO0030AvailableCICategoryList is not Enabled");
}
return RO0030AvailableCICategoryList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0030AvailableCICategoryList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0030AvailableCICategoryList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0030AvailableCICategoryList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0030AvailableCICategoryList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0030AvailableCICategoryList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0030AvailableCICategoryList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0030SelectedCICategoryList(String attributeName, String expectedValue){
if(RO0030SelectedCICategoryList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0030SelectedCICategoryList(WebDriver driver, Properties properties){
if (getElement_RO0030SelectedCICategoryList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0030SelectedCICategoryList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0030SelectedCICategoryList(driver, properties)==null) return null;
}
RO0030SelectedCICategoryList.isDisplayed();
return RO0030SelectedCICategoryList;
}

public WebElement verifyEnabled_RO0030SelectedCICategoryList(Properties properties) throws Exception {
try{
RO0030SelectedCICategoryList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0030SelectedCICategoryList.isEnabled()) {
throw new Exception("RO0030SelectedCICategoryList is not Enabled");
}
return RO0030SelectedCICategoryList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0030SelectedCICategoryList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0030SelectedCICategoryList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0030SelectedCICategoryList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0030SelectedCICategoryList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0030SelectedCICategoryList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0030SelectedCICategoryList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0030SelecteAllCICategoryButton(Properties properties){
RO0030SelecteAllCICategoryButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0030SelecteAllCICategoryButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0030SelecteAllCICategoryButton).click(RO0030SelecteAllCICategoryButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0030SelecteAllCICategoryButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0030SelecteAllCICategoryButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0030SelecteAllCICategoryButton(String attributeName, String expectedValue){
if(RO0030SelecteAllCICategoryButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0030SelecteAllCICategoryButton(WebDriver driver, Properties properties){
if (getElement_RO0030SelecteAllCICategoryButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0030SelecteAllCICategoryButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0030SelecteAllCICategoryButton(driver, properties)==null) return null;
}
RO0030SelecteAllCICategoryButton.isDisplayed();
return RO0030SelecteAllCICategoryButton;
}

public WebElement verifyEnabled_RO0030SelecteAllCICategoryButton(Properties properties) throws Exception {
try{
RO0030SelecteAllCICategoryButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0030SelecteAllCICategoryButton.isEnabled()) {
throw new Exception("RO0030SelecteAllCICategoryButton is not Enabled");
}
return RO0030SelecteAllCICategoryButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0030SelecteAllCICategoryButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0030SelecteAllCICategoryButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_RO0030AvailableProductAlternateIDList(String attributeName, String expectedValue){
if(RO0030AvailableProductAlternateIDList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0030AvailableProductAlternateIDList(WebDriver driver, Properties properties){
if (getElement_RO0030AvailableProductAlternateIDList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0030AvailableProductAlternateIDList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0030AvailableProductAlternateIDList(driver, properties)==null) return null;
}
RO0030AvailableProductAlternateIDList.isDisplayed();
return RO0030AvailableProductAlternateIDList;
}

public WebElement verifyEnabled_RO0030AvailableProductAlternateIDList(Properties properties) throws Exception {
try{
RO0030AvailableProductAlternateIDList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0030AvailableProductAlternateIDList.isEnabled()) {
throw new Exception("RO0030AvailableProductAlternateIDList is not Enabled");
}
return RO0030AvailableProductAlternateIDList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0030AvailableProductAlternateIDList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0030AvailableProductAlternateIDList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0030AvailableProductAlternateIDList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0030AvailableProductAlternateIDList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0030AvailableProductAlternateIDList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0030AvailableProductAlternateIDList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0030SelectedProductAlternateIDList(String attributeName, String expectedValue){
if(RO0030SelectedProductAlternateIDList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0030SelectedProductAlternateIDList(WebDriver driver, Properties properties){
if (getElement_RO0030SelectedProductAlternateIDList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0030SelectedProductAlternateIDList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0030SelectedProductAlternateIDList(driver, properties)==null) return null;
}
RO0030SelectedProductAlternateIDList.isDisplayed();
return RO0030SelectedProductAlternateIDList;
}

public WebElement verifyEnabled_RO0030SelectedProductAlternateIDList(Properties properties) throws Exception {
try{
RO0030SelectedProductAlternateIDList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0030SelectedProductAlternateIDList.isEnabled()) {
throw new Exception("RO0030SelectedProductAlternateIDList is not Enabled");
}
return RO0030SelectedProductAlternateIDList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0030SelectedProductAlternateIDList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0030SelectedProductAlternateIDList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0030SelectedProductAlternateIDList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0030SelectedProductAlternateIDList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0030SelectedProductAlternateIDList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0030SelectedProductAlternateIDList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0030SelecteAllProductAlternateIDButton(Properties properties){
RO0030SelecteAllProductAlternateIDButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0030SelecteAllProductAlternateIDButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0030SelecteAllProductAlternateIDButton).click(RO0030SelecteAllProductAlternateIDButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0030SelecteAllProductAlternateIDButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0030SelecteAllProductAlternateIDButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0030SelecteAllProductAlternateIDButton(String attributeName, String expectedValue){
if(RO0030SelecteAllProductAlternateIDButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0030SelecteAllProductAlternateIDButton(WebDriver driver, Properties properties){
if (getElement_RO0030SelecteAllProductAlternateIDButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0030SelecteAllProductAlternateIDButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0030SelecteAllProductAlternateIDButton(driver, properties)==null) return null;
}
RO0030SelecteAllProductAlternateIDButton.isDisplayed();
return RO0030SelecteAllProductAlternateIDButton;
}

public WebElement verifyEnabled_RO0030SelecteAllProductAlternateIDButton(Properties properties) throws Exception {
try{
RO0030SelecteAllProductAlternateIDButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0030SelecteAllProductAlternateIDButton.isEnabled()) {
throw new Exception("RO0030SelecteAllProductAlternateIDButton is not Enabled");
}
return RO0030SelecteAllProductAlternateIDButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0030SelecteAllProductAlternateIDButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0030SelecteAllProductAlternateIDButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RO0040ReportLabel(Properties properties){
RO0040ReportLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0040ReportLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0040ReportLabel).click(RO0040ReportLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0040ReportLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0040ReportLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0040ReportLabel(){
return RO0040ReportLabel.getText();
}

public void assertText_RO0040ReportLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0040ReportLabel.getText());
}

public boolean verifyText_RO0040ReportLabel(String expectedValue){
if(RO0040ReportLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0040ReportLabel(String attributeName, String expectedValue){
if(RO0040ReportLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0040ReportLabel(WebDriver driver, Properties properties){
if (getElement_RO0040ReportLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0040ReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0040ReportLabel(driver, properties)==null) return null;
}
RO0040ReportLabel.isDisplayed();
return RO0040ReportLabel;
}

public WebElement verifyEnabled_RO0040ReportLabel(Properties properties) throws Exception {
try{
RO0040ReportLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0040ReportLabel.isEnabled()) {
throw new Exception("RO0040ReportLabel is not Enabled");
}
return RO0040ReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0040ReportLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0040ReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0040ReportLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0040ReportLabel).perform();
RO0040ReportLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0040ReportOutputPDFRadioButton(String attributeName, String expectedValue){
if(RO0040ReportOutputPDFRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0040ReportOutputPDFRadioButton(WebDriver driver, Properties properties){
if (getElement_RO0040ReportOutputPDFRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0040ReportOutputPDFRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0040ReportOutputPDFRadioButton(driver, properties)==null) return null;
}
RO0040ReportOutputPDFRadioButton.isDisplayed();
return RO0040ReportOutputPDFRadioButton;
}

public WebElement verifyEnabled_RO0040ReportOutputPDFRadioButton(Properties properties) throws Exception {
try{
RO0040ReportOutputPDFRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0040ReportOutputPDFRadioButton.isEnabled()) {
throw new Exception("RO0040ReportOutputPDFRadioButton is not Enabled");
}
return RO0040ReportOutputPDFRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0040ReportOutputPDFRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0040ReportOutputPDFRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0040ReportOutputPDFRadioButton(Properties properties){
if(!RO0040ReportOutputPDFRadioButton.isSelected()){
RO0040ReportOutputPDFRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0040ReportOutputPDFRadioButton(){
return RO0040ReportOutputPDFRadioButton.isSelected();
}

public boolean verifyAttribute_RO0040AvailableCIList(String attributeName, String expectedValue){
if(RO0040AvailableCIList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0040AvailableCIList(WebDriver driver, Properties properties){
if (getElement_RO0040AvailableCIList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0040AvailableCIList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0040AvailableCIList(driver, properties)==null) return null;
}
RO0040AvailableCIList.isDisplayed();
return RO0040AvailableCIList;
}

public WebElement verifyEnabled_RO0040AvailableCIList(Properties properties) throws Exception {
try{
RO0040AvailableCIList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0040AvailableCIList.isEnabled()) {
throw new Exception("RO0040AvailableCIList is not Enabled");
}
return RO0040AvailableCIList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0040AvailableCIList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0040AvailableCIList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0040AvailableCIList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0040AvailableCIList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0040AvailableCIList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0040AvailableCIList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0040SelectedCIList(String attributeName, String expectedValue){
if(RO0040SelectedCIList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0040SelectedCIList(WebDriver driver, Properties properties){
if (getElement_RO0040SelectedCIList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0040SelectedCIList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0040SelectedCIList(driver, properties)==null) return null;
}
RO0040SelectedCIList.isDisplayed();
return RO0040SelectedCIList;
}

public WebElement verifyEnabled_RO0040SelectedCIList(Properties properties) throws Exception {
try{
RO0040SelectedCIList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0040SelectedCIList.isEnabled()) {
throw new Exception("RO0040SelectedCIList is not Enabled");
}
return RO0040SelectedCIList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0040SelectedCIList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0040SelectedCIList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0040SelectedCIList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0040SelectedCIList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0040SelectedCIList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0040SelectedCIList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0040SelecteAllCIButton(Properties properties){
RO0040SelecteAllCIButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0040SelecteAllCIButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0040SelecteAllCIButton).click(RO0040SelecteAllCIButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0040SelecteAllCIButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0040SelecteAllCIButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0040SelecteAllCIButton(String attributeName, String expectedValue){
if(RO0040SelecteAllCIButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0040SelecteAllCIButton(WebDriver driver, Properties properties){
if (getElement_RO0040SelecteAllCIButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0040SelecteAllCIButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0040SelecteAllCIButton(driver, properties)==null) return null;
}
RO0040SelecteAllCIButton.isDisplayed();
return RO0040SelecteAllCIButton;
}

public WebElement verifyEnabled_RO0040SelecteAllCIButton(Properties properties) throws Exception {
try{
RO0040SelecteAllCIButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0040SelecteAllCIButton.isEnabled()) {
throw new Exception("RO0040SelecteAllCIButton is not Enabled");
}
return RO0040SelecteAllCIButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0040SelecteAllCIButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0040SelecteAllCIButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RO0040DrillDownOrderDetailsLabel(Properties properties){
RO0040DrillDownOrderDetailsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0040DrillDownOrderDetailsLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0040DrillDownOrderDetailsLabel).click(RO0040DrillDownOrderDetailsLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0040DrillDownOrderDetailsLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0040DrillDownOrderDetailsLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0040DrillDownOrderDetailsLabel(){
return RO0040DrillDownOrderDetailsLabel.getText();
}

public void assertText_RO0040DrillDownOrderDetailsLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0040DrillDownOrderDetailsLabel.getText());
}

public boolean verifyText_RO0040DrillDownOrderDetailsLabel(String expectedValue){
if(RO0040DrillDownOrderDetailsLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0040DrillDownOrderDetailsLabel(String attributeName, String expectedValue){
if(RO0040DrillDownOrderDetailsLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0040DrillDownOrderDetailsLabel(WebDriver driver, Properties properties){
if (getElement_RO0040DrillDownOrderDetailsLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0040DrillDownOrderDetailsLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0040DrillDownOrderDetailsLabel(driver, properties)==null) return null;
}
RO0040DrillDownOrderDetailsLabel.isDisplayed();
return RO0040DrillDownOrderDetailsLabel;
}

public WebElement verifyEnabled_RO0040DrillDownOrderDetailsLabel(Properties properties) throws Exception {
try{
RO0040DrillDownOrderDetailsLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0040DrillDownOrderDetailsLabel.isEnabled()) {
throw new Exception("RO0040DrillDownOrderDetailsLabel is not Enabled");
}
return RO0040DrillDownOrderDetailsLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0040DrillDownOrderDetailsLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0040DrillDownOrderDetailsLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0040DrillDownOrderDetailsLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0040DrillDownOrderDetailsLabel).perform();
RO0040DrillDownOrderDetailsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0040DrillDownOrderDetailsList(String attributeName, String expectedValue){
if(RO0040DrillDownOrderDetailsList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0040DrillDownOrderDetailsList(WebDriver driver, Properties properties){
if (getElement_RO0040DrillDownOrderDetailsList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0040DrillDownOrderDetailsList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0040DrillDownOrderDetailsList(driver, properties)==null) return null;
}
RO0040DrillDownOrderDetailsList.isDisplayed();
return RO0040DrillDownOrderDetailsList;
}

public WebElement verifyEnabled_RO0040DrillDownOrderDetailsList(Properties properties) throws Exception {
try{
RO0040DrillDownOrderDetailsList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0040DrillDownOrderDetailsList.isEnabled()) {
throw new Exception("RO0040DrillDownOrderDetailsList is not Enabled");
}
return RO0040DrillDownOrderDetailsList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0040DrillDownOrderDetailsList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0040DrillDownOrderDetailsList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0040DrillDownOrderDetailsList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0040DrillDownOrderDetailsList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0040DrillDownOrderDetailsList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0040DrillDownOrderDetailsList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0040HPLabel(Properties properties){
RO0040HPLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0040HPLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0040HPLabel).click(RO0040HPLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0040HPLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0040HPLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0040HPLabel(){
return RO0040HPLabel.getText();
}

public void assertText_RO0040HPLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0040HPLabel.getText());
}

public boolean verifyText_RO0040HPLabel(String expectedValue){
if(RO0040HPLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0040HPLabel(String attributeName, String expectedValue){
if(RO0040HPLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0040HPLabel(WebDriver driver, Properties properties){
if (getElement_RO0040HPLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0040HPLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0040HPLabel(driver, properties)==null) return null;
}
RO0040HPLabel.isDisplayed();
return RO0040HPLabel;
}

public WebElement verifyEnabled_RO0040HPLabel(Properties properties) throws Exception {
try{
RO0040HPLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0040HPLabel.isEnabled()) {
throw new Exception("RO0040HPLabel is not Enabled");
}
return RO0040HPLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0040HPLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0040HPLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0040HPLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0040HPLabel).perform();
RO0040HPLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0040HPList(String attributeName, String expectedValue){
if(RO0040HPList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0040HPList(WebDriver driver, Properties properties){
if (getElement_RO0040HPList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0040HPList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0040HPList(driver, properties)==null) return null;
}
RO0040HPList.isDisplayed();
return RO0040HPList;
}

public WebElement verifyEnabled_RO0040HPList(Properties properties) throws Exception {
try{
RO0040HPList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0040HPList.isEnabled()) {
throw new Exception("RO0040HPList is not Enabled");
}
return RO0040HPList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0040HPList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0040HPList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0040HPList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0040HPList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0040HPList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0040HPList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0040ReplenishmentSourceLabel(Properties properties){
RO0040ReplenishmentSourceLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0040ReplenishmentSourceLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0040ReplenishmentSourceLabel).click(RO0040ReplenishmentSourceLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0040ReplenishmentSourceLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0040ReplenishmentSourceLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0040ReplenishmentSourceLabel(){
return RO0040ReplenishmentSourceLabel.getText();
}

public void assertText_RO0040ReplenishmentSourceLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0040ReplenishmentSourceLabel.getText());
}

public boolean verifyText_RO0040ReplenishmentSourceLabel(String expectedValue){
if(RO0040ReplenishmentSourceLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0040ReplenishmentSourceLabel(String attributeName, String expectedValue){
if(RO0040ReplenishmentSourceLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0040ReplenishmentSourceLabel(WebDriver driver, Properties properties){
if (getElement_RO0040ReplenishmentSourceLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0040ReplenishmentSourceLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0040ReplenishmentSourceLabel(driver, properties)==null) return null;
}
RO0040ReplenishmentSourceLabel.isDisplayed();
return RO0040ReplenishmentSourceLabel;
}

public WebElement verifyEnabled_RO0040ReplenishmentSourceLabel(Properties properties) throws Exception {
try{
RO0040ReplenishmentSourceLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0040ReplenishmentSourceLabel.isEnabled()) {
throw new Exception("RO0040ReplenishmentSourceLabel is not Enabled");
}
return RO0040ReplenishmentSourceLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0040ReplenishmentSourceLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0040ReplenishmentSourceLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0040ReplenishmentSourceLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0040ReplenishmentSourceLabel).perform();
RO0040ReplenishmentSourceLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0040ReplenishmentSourceList(String attributeName, String expectedValue){
if(RO0040ReplenishmentSourceList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0040ReplenishmentSourceList(WebDriver driver, Properties properties){
if (getElement_RO0040ReplenishmentSourceList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0040ReplenishmentSourceList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0040ReplenishmentSourceList(driver, properties)==null) return null;
}
RO0040ReplenishmentSourceList.isDisplayed();
return RO0040ReplenishmentSourceList;
}

public WebElement verifyEnabled_RO0040ReplenishmentSourceList(Properties properties) throws Exception {
try{
RO0040ReplenishmentSourceList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0040ReplenishmentSourceList.isEnabled()) {
throw new Exception("RO0040ReplenishmentSourceList is not Enabled");
}
return RO0040ReplenishmentSourceList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0040ReplenishmentSourceList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0040ReplenishmentSourceList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0040ReplenishmentSourceList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0040ReplenishmentSourceList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0040ReplenishmentSourceList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0040ReplenishmentSourceList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0050ReportLabel(Properties properties){
RO0050ReportLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0050ReportLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0050ReportLabel).click(RO0050ReportLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0050ReportLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0050ReportLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0050ReportLabel(){
return RO0050ReportLabel.getText();
}

public void assertText_RO0050ReportLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0050ReportLabel.getText());
}

public boolean verifyText_RO0050ReportLabel(String expectedValue){
if(RO0050ReportLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0050ReportLabel(String attributeName, String expectedValue){
if(RO0050ReportLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0050ReportLabel(WebDriver driver, Properties properties){
if (getElement_RO0050ReportLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0050ReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0050ReportLabel(driver, properties)==null) return null;
}
RO0050ReportLabel.isDisplayed();
return RO0050ReportLabel;
}

public WebElement verifyEnabled_RO0050ReportLabel(Properties properties) throws Exception {
try{
RO0050ReportLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0050ReportLabel.isEnabled()) {
throw new Exception("RO0050ReportLabel is not Enabled");
}
return RO0050ReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0050ReportLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0050ReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0050ReportLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0050ReportLabel).perform();
RO0050ReportLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0050ReportOutputPDFRadioButton(String attributeName, String expectedValue){
if(RO0050ReportOutputPDFRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0050ReportOutputPDFRadioButton(WebDriver driver, Properties properties){
if (getElement_RO0050ReportOutputPDFRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0050ReportOutputPDFRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0050ReportOutputPDFRadioButton(driver, properties)==null) return null;
}
RO0050ReportOutputPDFRadioButton.isDisplayed();
return RO0050ReportOutputPDFRadioButton;
}

public WebElement verifyEnabled_RO0050ReportOutputPDFRadioButton(Properties properties) throws Exception {
try{
RO0050ReportOutputPDFRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0050ReportOutputPDFRadioButton.isEnabled()) {
throw new Exception("RO0050ReportOutputPDFRadioButton is not Enabled");
}
return RO0050ReportOutputPDFRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0050ReportOutputPDFRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0050ReportOutputPDFRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0050ReportOutputPDFRadioButton(Properties properties){
if(!RO0050ReportOutputPDFRadioButton.isSelected()){
RO0050ReportOutputPDFRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0050ReportOutputPDFRadioButton(){
return RO0050ReportOutputPDFRadioButton.isSelected();
}

public boolean verifyAttribute_RO0050AvailableCIList(String attributeName, String expectedValue){
if(RO0050AvailableCIList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0050AvailableCIList(WebDriver driver, Properties properties){
if (getElement_RO0050AvailableCIList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0050AvailableCIList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0050AvailableCIList(driver, properties)==null) return null;
}
RO0050AvailableCIList.isDisplayed();
return RO0050AvailableCIList;
}

public WebElement verifyEnabled_RO0050AvailableCIList(Properties properties) throws Exception {
try{
RO0050AvailableCIList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0050AvailableCIList.isEnabled()) {
throw new Exception("RO0050AvailableCIList is not Enabled");
}
return RO0050AvailableCIList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0050AvailableCIList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0050AvailableCIList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0050AvailableCIList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0050AvailableCIList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0050AvailableCIList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0050AvailableCIList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0050SelectedCIList(String attributeName, String expectedValue){
if(RO0050SelectedCIList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0050SelectedCIList(WebDriver driver, Properties properties){
if (getElement_RO0050SelectedCIList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0050SelectedCIList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0050SelectedCIList(driver, properties)==null) return null;
}
RO0050SelectedCIList.isDisplayed();
return RO0050SelectedCIList;
}

public WebElement verifyEnabled_RO0050SelectedCIList(Properties properties) throws Exception {
try{
RO0050SelectedCIList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0050SelectedCIList.isEnabled()) {
throw new Exception("RO0050SelectedCIList is not Enabled");
}
return RO0050SelectedCIList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0050SelectedCIList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0050SelectedCIList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0050SelectedCIList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0050SelectedCIList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0050SelectedCIList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0050SelectedCIList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0050SelecteAllCIButton(Properties properties){
RO0050SelecteAllCIButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0050SelecteAllCIButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0050SelecteAllCIButton).click(RO0050SelecteAllCIButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0050SelecteAllCIButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0050SelecteAllCIButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0050SelecteAllCIButton(String attributeName, String expectedValue){
if(RO0050SelecteAllCIButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0050SelecteAllCIButton(WebDriver driver, Properties properties){
if (getElement_RO0050SelecteAllCIButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0050SelecteAllCIButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0050SelecteAllCIButton(driver, properties)==null) return null;
}
RO0050SelecteAllCIButton.isDisplayed();
return RO0050SelecteAllCIButton;
}

public WebElement verifyEnabled_RO0050SelecteAllCIButton(Properties properties) throws Exception {
try{
RO0050SelecteAllCIButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0050SelecteAllCIButton.isEnabled()) {
throw new Exception("RO0050SelecteAllCIButton is not Enabled");
}
return RO0050SelecteAllCIButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0050SelecteAllCIButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0050SelecteAllCIButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RO0060ReportLabel(Properties properties){
RO0060ReportLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0060ReportLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0060ReportLabel).click(RO0060ReportLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0060ReportLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0060ReportLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0060ReportLabel(){
return RO0060ReportLabel.getText();
}

public void assertText_RO0060ReportLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0060ReportLabel.getText());
}

public boolean verifyText_RO0060ReportLabel(String expectedValue){
if(RO0060ReportLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0060ReportLabel(String attributeName, String expectedValue){
if(RO0060ReportLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0060ReportLabel(WebDriver driver, Properties properties){
if (getElement_RO0060ReportLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0060ReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0060ReportLabel(driver, properties)==null) return null;
}
RO0060ReportLabel.isDisplayed();
return RO0060ReportLabel;
}

public WebElement verifyEnabled_RO0060ReportLabel(Properties properties) throws Exception {
try{
RO0060ReportLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0060ReportLabel.isEnabled()) {
throw new Exception("RO0060ReportLabel is not Enabled");
}
return RO0060ReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0060ReportLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0060ReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0060ReportLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0060ReportLabel).perform();
RO0060ReportLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0060ReportOutputPDFRadioButton(String attributeName, String expectedValue){
if(RO0060ReportOutputPDFRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0060ReportOutputPDFRadioButton(WebDriver driver, Properties properties){
if (getElement_RO0060ReportOutputPDFRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0060ReportOutputPDFRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0060ReportOutputPDFRadioButton(driver, properties)==null) return null;
}
RO0060ReportOutputPDFRadioButton.isDisplayed();
return RO0060ReportOutputPDFRadioButton;
}

public WebElement verifyEnabled_RO0060ReportOutputPDFRadioButton(Properties properties) throws Exception {
try{
RO0060ReportOutputPDFRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0060ReportOutputPDFRadioButton.isEnabled()) {
throw new Exception("RO0060ReportOutputPDFRadioButton is not Enabled");
}
return RO0060ReportOutputPDFRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0060ReportOutputPDFRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0060ReportOutputPDFRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0060ReportOutputPDFRadioButton(Properties properties){
if(!RO0060ReportOutputPDFRadioButton.isSelected()){
RO0060ReportOutputPDFRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0060ReportOutputPDFRadioButton(){
return RO0060ReportOutputPDFRadioButton.isSelected();
}

public boolean verifyAttribute_RO0060AvailableSDLList(String attributeName, String expectedValue){
if(RO0060AvailableSDLList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0060AvailableSDLList(WebDriver driver, Properties properties){
if (getElement_RO0060AvailableSDLList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0060AvailableSDLList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0060AvailableSDLList(driver, properties)==null) return null;
}
RO0060AvailableSDLList.isDisplayed();
return RO0060AvailableSDLList;
}

public WebElement verifyEnabled_RO0060AvailableSDLList(Properties properties) throws Exception {
try{
RO0060AvailableSDLList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0060AvailableSDLList.isEnabled()) {
throw new Exception("RO0060AvailableSDLList is not Enabled");
}
return RO0060AvailableSDLList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0060AvailableSDLList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0060AvailableSDLList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0060AvailableSDLList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0060AvailableSDLList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0060AvailableSDLList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0060AvailableSDLList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0060SelectedSDLList(String attributeName, String expectedValue){
if(RO0060SelectedSDLList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0060SelectedSDLList(WebDriver driver, Properties properties){
if (getElement_RO0060SelectedSDLList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0060SelectedSDLList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0060SelectedSDLList(driver, properties)==null) return null;
}
RO0060SelectedSDLList.isDisplayed();
return RO0060SelectedSDLList;
}

public WebElement verifyEnabled_RO0060SelectedSDLList(Properties properties) throws Exception {
try{
RO0060SelectedSDLList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0060SelectedSDLList.isEnabled()) {
throw new Exception("RO0060SelectedSDLList is not Enabled");
}
return RO0060SelectedSDLList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0060SelectedSDLList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0060SelectedSDLList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0060SelectedSDLList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0060SelectedSDLList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0060SelectedSDLList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0060SelectedSDLList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0060SelecteAllSDLButton(Properties properties){
RO0060SelecteAllSDLButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0060SelecteAllSDLButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0060SelecteAllSDLButton).click(RO0060SelecteAllSDLButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0060SelecteAllSDLButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0060SelecteAllSDLButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0060SelecteAllSDLButton(String attributeName, String expectedValue){
if(RO0060SelecteAllSDLButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0060SelecteAllSDLButton(WebDriver driver, Properties properties){
if (getElement_RO0060SelecteAllSDLButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0060SelecteAllSDLButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0060SelecteAllSDLButton(driver, properties)==null) return null;
}
RO0060SelecteAllSDLButton.isDisplayed();
return RO0060SelecteAllSDLButton;
}

public WebElement verifyEnabled_RO0060SelecteAllSDLButton(Properties properties) throws Exception {
try{
RO0060SelecteAllSDLButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0060SelecteAllSDLButton.isEnabled()) {
throw new Exception("RO0060SelecteAllSDLButton is not Enabled");
}
return RO0060SelecteAllSDLButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0060SelecteAllSDLButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0060SelecteAllSDLButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_RO0060AvailableHPList(String attributeName, String expectedValue){
if(RO0060AvailableHPList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0060AvailableHPList(WebDriver driver, Properties properties){
if (getElement_RO0060AvailableHPList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0060AvailableHPList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0060AvailableHPList(driver, properties)==null) return null;
}
RO0060AvailableHPList.isDisplayed();
return RO0060AvailableHPList;
}

public WebElement verifyEnabled_RO0060AvailableHPList(Properties properties) throws Exception {
try{
RO0060AvailableHPList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0060AvailableHPList.isEnabled()) {
throw new Exception("RO0060AvailableHPList is not Enabled");
}
return RO0060AvailableHPList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0060AvailableHPList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0060AvailableHPList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0060AvailableHPList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0060AvailableHPList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0060AvailableHPList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0060AvailableHPList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0060SelectedHPList(String attributeName, String expectedValue){
if(RO0060SelectedHPList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0060SelectedHPList(WebDriver driver, Properties properties){
if (getElement_RO0060SelectedHPList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0060SelectedHPList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0060SelectedHPList(driver, properties)==null) return null;
}
RO0060SelectedHPList.isDisplayed();
return RO0060SelectedHPList;
}

public WebElement verifyEnabled_RO0060SelectedHPList(Properties properties) throws Exception {
try{
RO0060SelectedHPList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0060SelectedHPList.isEnabled()) {
throw new Exception("RO0060SelectedHPList is not Enabled");
}
return RO0060SelectedHPList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0060SelectedHPList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0060SelectedHPList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0060SelectedHPList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0060SelectedHPList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0060SelectedHPList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0060SelectedHPList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0060SelecteAllHPButton(Properties properties){
RO0060SelecteAllHPButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0060SelecteAllHPButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0060SelecteAllHPButton).click(RO0060SelecteAllHPButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0060SelecteAllHPButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0060SelecteAllHPButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0060SelecteAllHPButton(String attributeName, String expectedValue){
if(RO0060SelecteAllHPButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0060SelecteAllHPButton(WebDriver driver, Properties properties){
if (getElement_RO0060SelecteAllHPButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0060SelecteAllHPButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0060SelecteAllHPButton(driver, properties)==null) return null;
}
RO0060SelecteAllHPButton.isDisplayed();
return RO0060SelecteAllHPButton;
}

public WebElement verifyEnabled_RO0060SelecteAllHPButton(Properties properties) throws Exception {
try{
RO0060SelecteAllHPButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0060SelecteAllHPButton.isEnabled()) {
throw new Exception("RO0060SelecteAllHPButton is not Enabled");
}
return RO0060SelecteAllHPButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0060SelecteAllHPButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0060SelecteAllHPButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RO0060RunByLabel(Properties properties){
RO0060RunByLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0060RunByLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0060RunByLabel).click(RO0060RunByLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0060RunByLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0060RunByLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0060RunByLabel(){
return RO0060RunByLabel.getText();
}

public void assertText_RO0060RunByLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0060RunByLabel.getText());
}

public boolean verifyText_RO0060RunByLabel(String expectedValue){
if(RO0060RunByLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0060RunByLabel(String attributeName, String expectedValue){
if(RO0060RunByLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0060RunByLabel(WebDriver driver, Properties properties){
if (getElement_RO0060RunByLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0060RunByLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0060RunByLabel(driver, properties)==null) return null;
}
RO0060RunByLabel.isDisplayed();
return RO0060RunByLabel;
}

public WebElement verifyEnabled_RO0060RunByLabel(Properties properties) throws Exception {
try{
RO0060RunByLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0060RunByLabel.isEnabled()) {
throw new Exception("RO0060RunByLabel is not Enabled");
}
return RO0060RunByLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0060RunByLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0060RunByLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0060RunByLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0060RunByLabel).perform();
RO0060RunByLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0060RunByList(String attributeName, String expectedValue){
if(RO0060RunByList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0060RunByList(WebDriver driver, Properties properties){
if (getElement_RO0060RunByList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0060RunByList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0060RunByList(driver, properties)==null) return null;
}
RO0060RunByList.isDisplayed();
return RO0060RunByList;
}

public WebElement verifyEnabled_RO0060RunByList(Properties properties) throws Exception {
try{
RO0060RunByList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0060RunByList.isEnabled()) {
throw new Exception("RO0060RunByList is not Enabled");
}
return RO0060RunByList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0060RunByList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0060RunByList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0060RunByList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0060RunByList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0060RunByList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0060RunByList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0070ReportLabel(Properties properties){
RO0070ReportLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0070ReportLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0070ReportLabel).click(RO0070ReportLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0070ReportLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0070ReportLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0070ReportLabel(){
return RO0070ReportLabel.getText();
}

public void assertText_RO0070ReportLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0070ReportLabel.getText());
}

public boolean verifyText_RO0070ReportLabel(String expectedValue){
if(RO0070ReportLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0070ReportLabel(String attributeName, String expectedValue){
if(RO0070ReportLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0070ReportLabel(WebDriver driver, Properties properties){
if (getElement_RO0070ReportLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0070ReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0070ReportLabel(driver, properties)==null) return null;
}
RO0070ReportLabel.isDisplayed();
return RO0070ReportLabel;
}

public WebElement verifyEnabled_RO0070ReportLabel(Properties properties) throws Exception {
try{
RO0070ReportLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0070ReportLabel.isEnabled()) {
throw new Exception("RO0070ReportLabel is not Enabled");
}
return RO0070ReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0070ReportLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0070ReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0070ReportLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0070ReportLabel).perform();
RO0070ReportLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0070ReportOutputPDFRadioButton(String attributeName, String expectedValue){
if(RO0070ReportOutputPDFRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0070ReportOutputPDFRadioButton(WebDriver driver, Properties properties){
if (getElement_RO0070ReportOutputPDFRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0070ReportOutputPDFRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0070ReportOutputPDFRadioButton(driver, properties)==null) return null;
}
RO0070ReportOutputPDFRadioButton.isDisplayed();
return RO0070ReportOutputPDFRadioButton;
}

public WebElement verifyEnabled_RO0070ReportOutputPDFRadioButton(Properties properties) throws Exception {
try{
RO0070ReportOutputPDFRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0070ReportOutputPDFRadioButton.isEnabled()) {
throw new Exception("RO0070ReportOutputPDFRadioButton is not Enabled");
}
return RO0070ReportOutputPDFRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0070ReportOutputPDFRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0070ReportOutputPDFRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0070ReportOutputPDFRadioButton(Properties properties){
if(!RO0070ReportOutputPDFRadioButton.isSelected()){
RO0070ReportOutputPDFRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0070ReportOutputPDFRadioButton(){
return RO0070ReportOutputPDFRadioButton.isSelected();
}

public void click_RO0070ReturnToHPLabel(Properties properties){
RO0070ReturnToHPLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0070ReturnToHPLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0070ReturnToHPLabel).click(RO0070ReturnToHPLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0070ReturnToHPLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0070ReturnToHPLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0070ReturnToHPLabel(){
return RO0070ReturnToHPLabel.getText();
}

public void assertText_RO0070ReturnToHPLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0070ReturnToHPLabel.getText());
}

public boolean verifyText_RO0070ReturnToHPLabel(String expectedValue){
if(RO0070ReturnToHPLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0070ReturnToHPLabel(String attributeName, String expectedValue){
if(RO0070ReturnToHPLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0070ReturnToHPLabel(WebDriver driver, Properties properties){
if (getElement_RO0070ReturnToHPLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0070ReturnToHPLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0070ReturnToHPLabel(driver, properties)==null) return null;
}
RO0070ReturnToHPLabel.isDisplayed();
return RO0070ReturnToHPLabel;
}

public WebElement verifyEnabled_RO0070ReturnToHPLabel(Properties properties) throws Exception {
try{
RO0070ReturnToHPLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0070ReturnToHPLabel.isEnabled()) {
throw new Exception("RO0070ReturnToHPLabel is not Enabled");
}
return RO0070ReturnToHPLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0070ReturnToHPLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0070ReturnToHPLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0070ReturnToHPLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0070ReturnToHPLabel).perform();
RO0070ReturnToHPLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0070ReturnToHPList(String attributeName, String expectedValue){
if(RO0070ReturnToHPList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0070ReturnToHPList(WebDriver driver, Properties properties){
if (getElement_RO0070ReturnToHPList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0070ReturnToHPList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0070ReturnToHPList(driver, properties)==null) return null;
}
RO0070ReturnToHPList.isDisplayed();
return RO0070ReturnToHPList;
}

public WebElement verifyEnabled_RO0070ReturnToHPList(Properties properties) throws Exception {
try{
RO0070ReturnToHPList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0070ReturnToHPList.isEnabled()) {
throw new Exception("RO0070ReturnToHPList is not Enabled");
}
return RO0070ReturnToHPList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0070ReturnToHPList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0070ReturnToHPList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0070ReturnToHPList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0070ReturnToHPList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0070ReturnToHPList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0070ReturnToHPList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0070AvailableDeliveryZonesList(String attributeName, String expectedValue){
if(RO0070AvailableDeliveryZonesList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0070AvailableDeliveryZonesList(WebDriver driver, Properties properties){
if (getElement_RO0070AvailableDeliveryZonesList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0070AvailableDeliveryZonesList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0070AvailableDeliveryZonesList(driver, properties)==null) return null;
}
RO0070AvailableDeliveryZonesList.isDisplayed();
return RO0070AvailableDeliveryZonesList;
}

public WebElement verifyEnabled_RO0070AvailableDeliveryZonesList(Properties properties) throws Exception {
try{
RO0070AvailableDeliveryZonesList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0070AvailableDeliveryZonesList.isEnabled()) {
throw new Exception("RO0070AvailableDeliveryZonesList is not Enabled");
}
return RO0070AvailableDeliveryZonesList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0070AvailableDeliveryZonesList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0070AvailableDeliveryZonesList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0070AvailableDeliveryZonesList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0070AvailableDeliveryZonesList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0070AvailableDeliveryZonesList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0070AvailableDeliveryZonesList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0070SelectedDeliveryZonesList(String attributeName, String expectedValue){
if(RO0070SelectedDeliveryZonesList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0070SelectedDeliveryZonesList(WebDriver driver, Properties properties){
if (getElement_RO0070SelectedDeliveryZonesList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0070SelectedDeliveryZonesList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0070SelectedDeliveryZonesList(driver, properties)==null) return null;
}
RO0070SelectedDeliveryZonesList.isDisplayed();
return RO0070SelectedDeliveryZonesList;
}

public WebElement verifyEnabled_RO0070SelectedDeliveryZonesList(Properties properties) throws Exception {
try{
RO0070SelectedDeliveryZonesList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0070SelectedDeliveryZonesList.isEnabled()) {
throw new Exception("RO0070SelectedDeliveryZonesList is not Enabled");
}
return RO0070SelectedDeliveryZonesList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0070SelectedDeliveryZonesList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0070SelectedDeliveryZonesList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0070SelectedDeliveryZonesList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0070SelectedDeliveryZonesList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0070SelectedDeliveryZonesList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0070SelectedDeliveryZonesList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0070SelecteAllDeliveryZonesButton(Properties properties){
RO0070SelecteAllDeliveryZonesButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0070SelecteAllDeliveryZonesButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0070SelecteAllDeliveryZonesButton).click(RO0070SelecteAllDeliveryZonesButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0070SelecteAllDeliveryZonesButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0070SelecteAllDeliveryZonesButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0070SelecteAllDeliveryZonesButton(String attributeName, String expectedValue){
if(RO0070SelecteAllDeliveryZonesButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0070SelecteAllDeliveryZonesButton(WebDriver driver, Properties properties){
if (getElement_RO0070SelecteAllDeliveryZonesButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0070SelecteAllDeliveryZonesButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0070SelecteAllDeliveryZonesButton(driver, properties)==null) return null;
}
RO0070SelecteAllDeliveryZonesButton.isDisplayed();
return RO0070SelecteAllDeliveryZonesButton;
}

public WebElement verifyEnabled_RO0070SelecteAllDeliveryZonesButton(Properties properties) throws Exception {
try{
RO0070SelecteAllDeliveryZonesButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0070SelecteAllDeliveryZonesButton.isEnabled()) {
throw new Exception("RO0070SelecteAllDeliveryZonesButton is not Enabled");
}
return RO0070SelecteAllDeliveryZonesButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0070SelecteAllDeliveryZonesButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0070SelecteAllDeliveryZonesButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RO0090ReportLabel(Properties properties){
RO0090ReportLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0090ReportLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0090ReportLabel).click(RO0090ReportLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0090ReportLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0090ReportLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0090ReportLabel(){
return RO0090ReportLabel.getText();
}

public void assertText_RO0090ReportLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0090ReportLabel.getText());
}

public boolean verifyText_RO0090ReportLabel(String expectedValue){
if(RO0090ReportLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0090ReportLabel(String attributeName, String expectedValue){
if(RO0090ReportLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0090ReportLabel(WebDriver driver, Properties properties){
if (getElement_RO0090ReportLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0090ReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0090ReportLabel(driver, properties)==null) return null;
}
RO0090ReportLabel.isDisplayed();
return RO0090ReportLabel;
}

public WebElement verifyEnabled_RO0090ReportLabel(Properties properties) throws Exception {
try{
RO0090ReportLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0090ReportLabel.isEnabled()) {
throw new Exception("RO0090ReportLabel is not Enabled");
}
return RO0090ReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0090ReportLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0090ReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0090ReportLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0090ReportLabel).perform();
RO0090ReportLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0090ReportOutputExcelRadioButton(String attributeName, String expectedValue){
if(RO0090ReportOutputExcelRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0090ReportOutputExcelRadioButton(WebDriver driver, Properties properties){
if (getElement_RO0090ReportOutputExcelRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0090ReportOutputExcelRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0090ReportOutputExcelRadioButton(driver, properties)==null) return null;
}
RO0090ReportOutputExcelRadioButton.isDisplayed();
return RO0090ReportOutputExcelRadioButton;
}

public WebElement verifyEnabled_RO0090ReportOutputExcelRadioButton(Properties properties) throws Exception {
try{
RO0090ReportOutputExcelRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0090ReportOutputExcelRadioButton.isEnabled()) {
throw new Exception("RO0090ReportOutputExcelRadioButton is not Enabled");
}
return RO0090ReportOutputExcelRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0090ReportOutputExcelRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0090ReportOutputExcelRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0090ReportOutputExcelRadioButton(Properties properties){
if(!RO0090ReportOutputExcelRadioButton.isSelected()){
RO0090ReportOutputExcelRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0090ReportOutputExcelRadioButton(){
return RO0090ReportOutputExcelRadioButton.isSelected();
}

public void click_RO0090GroupByLabel(Properties properties){
RO0090GroupByLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0090GroupByLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0090GroupByLabel).click(RO0090GroupByLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0090GroupByLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0090GroupByLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0090GroupByLabel(){
return RO0090GroupByLabel.getText();
}

public void assertText_RO0090GroupByLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0090GroupByLabel.getText());
}

public boolean verifyText_RO0090GroupByLabel(String expectedValue){
if(RO0090GroupByLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0090GroupByLabel(String attributeName, String expectedValue){
if(RO0090GroupByLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0090GroupByLabel(WebDriver driver, Properties properties){
if (getElement_RO0090GroupByLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0090GroupByLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0090GroupByLabel(driver, properties)==null) return null;
}
RO0090GroupByLabel.isDisplayed();
return RO0090GroupByLabel;
}

public WebElement verifyEnabled_RO0090GroupByLabel(Properties properties) throws Exception {
try{
RO0090GroupByLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0090GroupByLabel.isEnabled()) {
throw new Exception("RO0090GroupByLabel is not Enabled");
}
return RO0090GroupByLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0090GroupByLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0090GroupByLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0090GroupByLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0090GroupByLabel).perform();
RO0090GroupByLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0090GroupByList(String attributeName, String expectedValue){
if(RO0090GroupByList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0090GroupByList(WebDriver driver, Properties properties){
if (getElement_RO0090GroupByList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0090GroupByList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0090GroupByList(driver, properties)==null) return null;
}
RO0090GroupByList.isDisplayed();
return RO0090GroupByList;
}

public WebElement verifyEnabled_RO0090GroupByList(Properties properties) throws Exception {
try{
RO0090GroupByList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0090GroupByList.isEnabled()) {
throw new Exception("RO0090GroupByList is not Enabled");
}
return RO0090GroupByList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0090GroupByList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0090GroupByList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0090GroupByList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0090GroupByList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0090GroupByList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0090GroupByList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0090ReplenishmentSourceLabel(Properties properties){
RO0090ReplenishmentSourceLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0090ReplenishmentSourceLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0090ReplenishmentSourceLabel).click(RO0090ReplenishmentSourceLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0090ReplenishmentSourceLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0090ReplenishmentSourceLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0090ReplenishmentSourceLabel(){
return RO0090ReplenishmentSourceLabel.getText();
}

public void assertText_RO0090ReplenishmentSourceLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0090ReplenishmentSourceLabel.getText());
}

public boolean verifyText_RO0090ReplenishmentSourceLabel(String expectedValue){
if(RO0090ReplenishmentSourceLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0090ReplenishmentSourceLabel(String attributeName, String expectedValue){
if(RO0090ReplenishmentSourceLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0090ReplenishmentSourceLabel(WebDriver driver, Properties properties){
if (getElement_RO0090ReplenishmentSourceLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0090ReplenishmentSourceLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0090ReplenishmentSourceLabel(driver, properties)==null) return null;
}
RO0090ReplenishmentSourceLabel.isDisplayed();
return RO0090ReplenishmentSourceLabel;
}

public WebElement verifyEnabled_RO0090ReplenishmentSourceLabel(Properties properties) throws Exception {
try{
RO0090ReplenishmentSourceLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0090ReplenishmentSourceLabel.isEnabled()) {
throw new Exception("RO0090ReplenishmentSourceLabel is not Enabled");
}
return RO0090ReplenishmentSourceLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0090ReplenishmentSourceLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0090ReplenishmentSourceLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0090ReplenishmentSourceLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0090ReplenishmentSourceLabel).perform();
RO0090ReplenishmentSourceLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0090ReplenishmentSourceList(String attributeName, String expectedValue){
if(RO0090ReplenishmentSourceList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0090ReplenishmentSourceList(WebDriver driver, Properties properties){
if (getElement_RO0090ReplenishmentSourceList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0090ReplenishmentSourceList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0090ReplenishmentSourceList(driver, properties)==null) return null;
}
RO0090ReplenishmentSourceList.isDisplayed();
return RO0090ReplenishmentSourceList;
}

public WebElement verifyEnabled_RO0090ReplenishmentSourceList(Properties properties) throws Exception {
try{
RO0090ReplenishmentSourceList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0090ReplenishmentSourceList.isEnabled()) {
throw new Exception("RO0090ReplenishmentSourceList is not Enabled");
}
return RO0090ReplenishmentSourceList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0090ReplenishmentSourceList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0090ReplenishmentSourceList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0090ReplenishmentSourceList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0090ReplenishmentSourceList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0090ReplenishmentSourceList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0090ReplenishmentSourceList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0100ReportLabel(Properties properties){
RO0100ReportLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0100ReportLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0100ReportLabel).click(RO0100ReportLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0100ReportLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0100ReportLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0100ReportLabel(){
return RO0100ReportLabel.getText();
}

public void assertText_RO0100ReportLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0100ReportLabel.getText());
}

public boolean verifyText_RO0100ReportLabel(String expectedValue){
if(RO0100ReportLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0100ReportLabel(String attributeName, String expectedValue){
if(RO0100ReportLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0100ReportLabel(WebDriver driver, Properties properties){
if (getElement_RO0100ReportLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0100ReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0100ReportLabel(driver, properties)==null) return null;
}
RO0100ReportLabel.isDisplayed();
return RO0100ReportLabel;
}

public WebElement verifyEnabled_RO0100ReportLabel(Properties properties) throws Exception {
try{
RO0100ReportLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0100ReportLabel.isEnabled()) {
throw new Exception("RO0100ReportLabel is not Enabled");
}
return RO0100ReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0100ReportLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0100ReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0100ReportLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0100ReportLabel).perform();
RO0100ReportLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0100ReportOutputExcelRadioButton(String attributeName, String expectedValue){
if(RO0100ReportOutputExcelRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0100ReportOutputExcelRadioButton(WebDriver driver, Properties properties){
if (getElement_RO0100ReportOutputExcelRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0100ReportOutputExcelRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0100ReportOutputExcelRadioButton(driver, properties)==null) return null;
}
RO0100ReportOutputExcelRadioButton.isDisplayed();
return RO0100ReportOutputExcelRadioButton;
}

public WebElement verifyEnabled_RO0100ReportOutputExcelRadioButton(Properties properties) throws Exception {
try{
RO0100ReportOutputExcelRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0100ReportOutputExcelRadioButton.isEnabled()) {
throw new Exception("RO0100ReportOutputExcelRadioButton is not Enabled");
}
return RO0100ReportOutputExcelRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0100ReportOutputExcelRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0100ReportOutputExcelRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0100ReportOutputExcelRadioButton(Properties properties){
if(!RO0100ReportOutputExcelRadioButton.isSelected()){
RO0100ReportOutputExcelRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0100ReportOutputExcelRadioButton(){
return RO0100ReportOutputExcelRadioButton.isSelected();
}

public boolean verifyAttribute_RO0100AvailableCIList(String attributeName, String expectedValue){
if(RO0100AvailableCIList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0100AvailableCIList(WebDriver driver, Properties properties){
if (getElement_RO0100AvailableCIList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0100AvailableCIList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0100AvailableCIList(driver, properties)==null) return null;
}
RO0100AvailableCIList.isDisplayed();
return RO0100AvailableCIList;
}

public WebElement verifyEnabled_RO0100AvailableCIList(Properties properties) throws Exception {
try{
RO0100AvailableCIList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0100AvailableCIList.isEnabled()) {
throw new Exception("RO0100AvailableCIList is not Enabled");
}
return RO0100AvailableCIList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0100AvailableCIList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0100AvailableCIList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0100AvailableCIList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0100AvailableCIList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0100AvailableCIList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0100AvailableCIList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0100SelectedCIList(String attributeName, String expectedValue){
if(RO0100SelectedCIList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0100SelectedCIList(WebDriver driver, Properties properties){
if (getElement_RO0100SelectedCIList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0100SelectedCIList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0100SelectedCIList(driver, properties)==null) return null;
}
RO0100SelectedCIList.isDisplayed();
return RO0100SelectedCIList;
}

public WebElement verifyEnabled_RO0100SelectedCIList(Properties properties) throws Exception {
try{
RO0100SelectedCIList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0100SelectedCIList.isEnabled()) {
throw new Exception("RO0100SelectedCIList is not Enabled");
}
return RO0100SelectedCIList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0100SelectedCIList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0100SelectedCIList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0100SelectedCIList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0100SelectedCIList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0100SelectedCIList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0100SelectedCIList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0100SelecteAllCIButton(Properties properties){
RO0100SelecteAllCIButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0100SelecteAllCIButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0100SelecteAllCIButton).click(RO0100SelecteAllCIButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0100SelecteAllCIButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0100SelecteAllCIButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0100SelecteAllCIButton(String attributeName, String expectedValue){
if(RO0100SelecteAllCIButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0100SelecteAllCIButton(WebDriver driver, Properties properties){
if (getElement_RO0100SelecteAllCIButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0100SelecteAllCIButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0100SelecteAllCIButton(driver, properties)==null) return null;
}
RO0100SelecteAllCIButton.isDisplayed();
return RO0100SelecteAllCIButton;
}

public WebElement verifyEnabled_RO0100SelecteAllCIButton(Properties properties) throws Exception {
try{
RO0100SelecteAllCIButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0100SelecteAllCIButton.isEnabled()) {
throw new Exception("RO0100SelecteAllCIButton is not Enabled");
}
return RO0100SelecteAllCIButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0100SelecteAllCIButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0100SelecteAllCIButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RO0120ReportLabel(Properties properties){
RO0120ReportLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0120ReportLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0120ReportLabel).click(RO0120ReportLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0120ReportLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0120ReportLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0120ReportLabel(){
return RO0120ReportLabel.getText();
}

public void assertText_RO0120ReportLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0120ReportLabel.getText());
}

public boolean verifyText_RO0120ReportLabel(String expectedValue){
if(RO0120ReportLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0120ReportLabel(String attributeName, String expectedValue){
if(RO0120ReportLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0120ReportLabel(WebDriver driver, Properties properties){
if (getElement_RO0120ReportLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0120ReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0120ReportLabel(driver, properties)==null) return null;
}
RO0120ReportLabel.isDisplayed();
return RO0120ReportLabel;
}

public WebElement verifyEnabled_RO0120ReportLabel(Properties properties) throws Exception {
try{
RO0120ReportLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0120ReportLabel.isEnabled()) {
throw new Exception("RO0120ReportLabel is not Enabled");
}
return RO0120ReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0120ReportLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0120ReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0120ReportLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0120ReportLabel).perform();
RO0120ReportLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0120ReportOutputExcelRadioButton(String attributeName, String expectedValue){
if(RO0120ReportOutputExcelRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0120ReportOutputExcelRadioButton(WebDriver driver, Properties properties){
if (getElement_RO0120ReportOutputExcelRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0120ReportOutputExcelRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0120ReportOutputExcelRadioButton(driver, properties)==null) return null;
}
RO0120ReportOutputExcelRadioButton.isDisplayed();
return RO0120ReportOutputExcelRadioButton;
}

public WebElement verifyEnabled_RO0120ReportOutputExcelRadioButton(Properties properties) throws Exception {
try{
RO0120ReportOutputExcelRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0120ReportOutputExcelRadioButton.isEnabled()) {
throw new Exception("RO0120ReportOutputExcelRadioButton is not Enabled");
}
return RO0120ReportOutputExcelRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0120ReportOutputExcelRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0120ReportOutputExcelRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0120ReportOutputExcelRadioButton(Properties properties){
if(!RO0120ReportOutputExcelRadioButton.isSelected()){
RO0120ReportOutputExcelRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0120ReportOutputExcelRadioButton(){
return RO0120ReportOutputExcelRadioButton.isSelected();
}

public boolean verifyAttribute_RO0120AvailableCIList(String attributeName, String expectedValue){
if(RO0120AvailableCIList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0120AvailableCIList(WebDriver driver, Properties properties){
if (getElement_RO0120AvailableCIList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0120AvailableCIList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0120AvailableCIList(driver, properties)==null) return null;
}
RO0120AvailableCIList.isDisplayed();
return RO0120AvailableCIList;
}

public WebElement verifyEnabled_RO0120AvailableCIList(Properties properties) throws Exception {
try{
RO0120AvailableCIList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0120AvailableCIList.isEnabled()) {
throw new Exception("RO0120AvailableCIList is not Enabled");
}
return RO0120AvailableCIList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0120AvailableCIList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0120AvailableCIList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0120AvailableCIList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0120AvailableCIList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0120AvailableCIList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0120AvailableCIList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0120SelectedCIList(String attributeName, String expectedValue){
if(RO0120SelectedCIList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0120SelectedCIList(WebDriver driver, Properties properties){
if (getElement_RO0120SelectedCIList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0120SelectedCIList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0120SelectedCIList(driver, properties)==null) return null;
}
RO0120SelectedCIList.isDisplayed();
return RO0120SelectedCIList;
}

public WebElement verifyEnabled_RO0120SelectedCIList(Properties properties) throws Exception {
try{
RO0120SelectedCIList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0120SelectedCIList.isEnabled()) {
throw new Exception("RO0120SelectedCIList is not Enabled");
}
return RO0120SelectedCIList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0120SelectedCIList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0120SelectedCIList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0120SelectedCIList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0120SelectedCIList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0120SelectedCIList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0120SelectedCIList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0120SelecteAllCIButton(Properties properties){
RO0120SelecteAllCIButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0120SelecteAllCIButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0120SelecteAllCIButton).click(RO0120SelecteAllCIButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0120SelecteAllCIButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0120SelecteAllCIButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0120SelecteAllCIButton(String attributeName, String expectedValue){
if(RO0120SelecteAllCIButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0120SelecteAllCIButton(WebDriver driver, Properties properties){
if (getElement_RO0120SelecteAllCIButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0120SelecteAllCIButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0120SelecteAllCIButton(driver, properties)==null) return null;
}
RO0120SelecteAllCIButton.isDisplayed();
return RO0120SelecteAllCIButton;
}

public WebElement verifyEnabled_RO0120SelecteAllCIButton(Properties properties) throws Exception {
try{
RO0120SelecteAllCIButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0120SelecteAllCIButton.isEnabled()) {
throw new Exception("RO0120SelecteAllCIButton is not Enabled");
}
return RO0120SelecteAllCIButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0120SelecteAllCIButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0120SelecteAllCIButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RO0120HPCodeLabel(Properties properties){
RO0120HPCodeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0120HPCodeLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0120HPCodeLabel).click(RO0120HPCodeLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0120HPCodeLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0120HPCodeLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0120HPCodeLabel(){
return RO0120HPCodeLabel.getText();
}

public void assertText_RO0120HPCodeLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0120HPCodeLabel.getText());
}

public boolean verifyText_RO0120HPCodeLabel(String expectedValue){
if(RO0120HPCodeLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0120HPCodeLabel(String attributeName, String expectedValue){
if(RO0120HPCodeLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0120HPCodeLabel(WebDriver driver, Properties properties){
if (getElement_RO0120HPCodeLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0120HPCodeLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0120HPCodeLabel(driver, properties)==null) return null;
}
RO0120HPCodeLabel.isDisplayed();
return RO0120HPCodeLabel;
}

public WebElement verifyEnabled_RO0120HPCodeLabel(Properties properties) throws Exception {
try{
RO0120HPCodeLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0120HPCodeLabel.isEnabled()) {
throw new Exception("RO0120HPCodeLabel is not Enabled");
}
return RO0120HPCodeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0120HPCodeLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0120HPCodeLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0120HPCodeLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0120HPCodeLabel).perform();
RO0120HPCodeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0120HPCodeList(String attributeName, String expectedValue){
if(RO0120HPCodeList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0120HPCodeList(WebDriver driver, Properties properties){
if (getElement_RO0120HPCodeList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0120HPCodeList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0120HPCodeList(driver, properties)==null) return null;
}
RO0120HPCodeList.isDisplayed();
return RO0120HPCodeList;
}

public WebElement verifyEnabled_RO0120HPCodeList(Properties properties) throws Exception {
try{
RO0120HPCodeList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0120HPCodeList.isEnabled()) {
throw new Exception("RO0120HPCodeList is not Enabled");
}
return RO0120HPCodeList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0120HPCodeList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0120HPCodeList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0120HPCodeList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0120HPCodeList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0120HPCodeList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0120HPCodeList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0120NumberofMonthsLabel(Properties properties){
RO0120NumberofMonthsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0120NumberofMonthsLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0120NumberofMonthsLabel).click(RO0120NumberofMonthsLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0120NumberofMonthsLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0120NumberofMonthsLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0120NumberofMonthsLabel(){
return RO0120NumberofMonthsLabel.getText();
}

public void assertText_RO0120NumberofMonthsLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0120NumberofMonthsLabel.getText());
}

public boolean verifyText_RO0120NumberofMonthsLabel(String expectedValue){
if(RO0120NumberofMonthsLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0120NumberofMonthsLabel(String attributeName, String expectedValue){
if(RO0120NumberofMonthsLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0120NumberofMonthsLabel(WebDriver driver, Properties properties){
if (getElement_RO0120NumberofMonthsLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0120NumberofMonthsLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0120NumberofMonthsLabel(driver, properties)==null) return null;
}
RO0120NumberofMonthsLabel.isDisplayed();
return RO0120NumberofMonthsLabel;
}

public WebElement verifyEnabled_RO0120NumberofMonthsLabel(Properties properties) throws Exception {
try{
RO0120NumberofMonthsLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0120NumberofMonthsLabel.isEnabled()) {
throw new Exception("RO0120NumberofMonthsLabel is not Enabled");
}
return RO0120NumberofMonthsLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0120NumberofMonthsLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0120NumberofMonthsLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0120NumberofMonthsLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0120NumberofMonthsLabel).perform();
RO0120NumberofMonthsLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0120NumberofMonthsList(String attributeName, String expectedValue){
if(RO0120NumberofMonthsList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0120NumberofMonthsList(WebDriver driver, Properties properties){
if (getElement_RO0120NumberofMonthsList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0120NumberofMonthsList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0120NumberofMonthsList(driver, properties)==null) return null;
}
RO0120NumberofMonthsList.isDisplayed();
return RO0120NumberofMonthsList;
}

public WebElement verifyEnabled_RO0120NumberofMonthsList(Properties properties) throws Exception {
try{
RO0120NumberofMonthsList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0120NumberofMonthsList.isEnabled()) {
throw new Exception("RO0120NumberofMonthsList is not Enabled");
}
return RO0120NumberofMonthsList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0120NumberofMonthsList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0120NumberofMonthsList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0120NumberofMonthsList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0120NumberofMonthsList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0120NumberofMonthsList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0120NumberofMonthsList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0150ReportLabel(Properties properties){
RO0150ReportLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0150ReportLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0150ReportLabel).click(RO0150ReportLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0150ReportLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0150ReportLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0150ReportLabel(){
return RO0150ReportLabel.getText();
}

public void assertText_RO0150ReportLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0150ReportLabel.getText());
}

public boolean verifyText_RO0150ReportLabel(String expectedValue){
if(RO0150ReportLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0150ReportLabel(String attributeName, String expectedValue){
if(RO0150ReportLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0150ReportLabel(WebDriver driver, Properties properties){
if (getElement_RO0150ReportLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0150ReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0150ReportLabel(driver, properties)==null) return null;
}
RO0150ReportLabel.isDisplayed();
return RO0150ReportLabel;
}

public WebElement verifyEnabled_RO0150ReportLabel(Properties properties) throws Exception {
try{
RO0150ReportLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0150ReportLabel.isEnabled()) {
throw new Exception("RO0150ReportLabel is not Enabled");
}
return RO0150ReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0150ReportLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0150ReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0150ReportLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0150ReportLabel).perform();
RO0150ReportLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0150ReportOutputPDFRadioButton(String attributeName, String expectedValue){
if(RO0150ReportOutputPDFRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0150ReportOutputPDFRadioButton(WebDriver driver, Properties properties){
if (getElement_RO0150ReportOutputPDFRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0150ReportOutputPDFRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0150ReportOutputPDFRadioButton(driver, properties)==null) return null;
}
RO0150ReportOutputPDFRadioButton.isDisplayed();
return RO0150ReportOutputPDFRadioButton;
}

public WebElement verifyEnabled_RO0150ReportOutputPDFRadioButton(Properties properties) throws Exception {
try{
RO0150ReportOutputPDFRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0150ReportOutputPDFRadioButton.isEnabled()) {
throw new Exception("RO0150ReportOutputPDFRadioButton is not Enabled");
}
return RO0150ReportOutputPDFRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0150ReportOutputPDFRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0150ReportOutputPDFRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0150ReportOutputPDFRadioButton(Properties properties){
if(!RO0150ReportOutputPDFRadioButton.isSelected()){
RO0150ReportOutputPDFRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0150ReportOutputPDFRadioButton(){
return RO0150ReportOutputPDFRadioButton.isSelected();
}

public void click_RO0150ReqTypeLabel(Properties properties){
RO0150ReqTypeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0150ReqTypeLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0150ReqTypeLabel).click(RO0150ReqTypeLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0150ReqTypeLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0150ReqTypeLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0150ReqTypeLabel(){
return RO0150ReqTypeLabel.getText();
}

public void assertText_RO0150ReqTypeLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0150ReqTypeLabel.getText());
}

public boolean verifyText_RO0150ReqTypeLabel(String expectedValue){
if(RO0150ReqTypeLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0150ReqTypeLabel(String attributeName, String expectedValue){
if(RO0150ReqTypeLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0150ReqTypeLabel(WebDriver driver, Properties properties){
if (getElement_RO0150ReqTypeLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0150ReqTypeLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0150ReqTypeLabel(driver, properties)==null) return null;
}
RO0150ReqTypeLabel.isDisplayed();
return RO0150ReqTypeLabel;
}

public WebElement verifyEnabled_RO0150ReqTypeLabel(Properties properties) throws Exception {
try{
RO0150ReqTypeLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0150ReqTypeLabel.isEnabled()) {
throw new Exception("RO0150ReqTypeLabel is not Enabled");
}
return RO0150ReqTypeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0150ReqTypeLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0150ReqTypeLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0150ReqTypeLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0150ReqTypeLabel).perform();
RO0150ReqTypeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0150ReqTypeList(String attributeName, String expectedValue){
if(RO0150ReqTypeList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0150ReqTypeList(WebDriver driver, Properties properties){
if (getElement_RO0150ReqTypeList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0150ReqTypeList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0150ReqTypeList(driver, properties)==null) return null;
}
RO0150ReqTypeList.isDisplayed();
return RO0150ReqTypeList;
}

public WebElement verifyEnabled_RO0150ReqTypeList(Properties properties) throws Exception {
try{
RO0150ReqTypeList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0150ReqTypeList.isEnabled()) {
throw new Exception("RO0150ReqTypeList is not Enabled");
}
return RO0150ReqTypeList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0150ReqTypeList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0150ReqTypeList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0150ReqTypeList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0150ReqTypeList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0150ReqTypeList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0150ReqTypeList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0150AvailableDeliveryZoneList(String attributeName, String expectedValue){
if(RO0150AvailableDeliveryZoneList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0150AvailableDeliveryZoneList(WebDriver driver, Properties properties){
if (getElement_RO0150AvailableDeliveryZoneList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0150AvailableDeliveryZoneList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0150AvailableDeliveryZoneList(driver, properties)==null) return null;
}
RO0150AvailableDeliveryZoneList.isDisplayed();
return RO0150AvailableDeliveryZoneList;
}

public WebElement verifyEnabled_RO0150AvailableDeliveryZoneList(Properties properties) throws Exception {
try{
RO0150AvailableDeliveryZoneList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0150AvailableDeliveryZoneList.isEnabled()) {
throw new Exception("RO0150AvailableDeliveryZoneList is not Enabled");
}
return RO0150AvailableDeliveryZoneList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0150AvailableDeliveryZoneList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0150AvailableDeliveryZoneList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0150AvailableDeliveryZoneList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0150AvailableDeliveryZoneList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0150AvailableDeliveryZoneList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0150AvailableDeliveryZoneList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0150SelectedDeliveryZoneList(String attributeName, String expectedValue){
if(RO0150SelectedDeliveryZoneList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0150SelectedDeliveryZoneList(WebDriver driver, Properties properties){
if (getElement_RO0150SelectedDeliveryZoneList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0150SelectedDeliveryZoneList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0150SelectedDeliveryZoneList(driver, properties)==null) return null;
}
RO0150SelectedDeliveryZoneList.isDisplayed();
return RO0150SelectedDeliveryZoneList;
}

public WebElement verifyEnabled_RO0150SelectedDeliveryZoneList(Properties properties) throws Exception {
try{
RO0150SelectedDeliveryZoneList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0150SelectedDeliveryZoneList.isEnabled()) {
throw new Exception("RO0150SelectedDeliveryZoneList is not Enabled");
}
return RO0150SelectedDeliveryZoneList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0150SelectedDeliveryZoneList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0150SelectedDeliveryZoneList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0150SelectedDeliveryZoneList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0150SelectedDeliveryZoneList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0150SelectedDeliveryZoneList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0150SelectedDeliveryZoneList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0150SelecteAllDeliveryZoneButton(Properties properties){
RO0150SelecteAllDeliveryZoneButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0150SelecteAllDeliveryZoneButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0150SelecteAllDeliveryZoneButton).click(RO0150SelecteAllDeliveryZoneButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0150SelecteAllDeliveryZoneButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0150SelecteAllDeliveryZoneButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0150SelecteAllDeliveryZoneButton(String attributeName, String expectedValue){
if(RO0150SelecteAllDeliveryZoneButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0150SelecteAllDeliveryZoneButton(WebDriver driver, Properties properties){
if (getElement_RO0150SelecteAllDeliveryZoneButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0150SelecteAllDeliveryZoneButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0150SelecteAllDeliveryZoneButton(driver, properties)==null) return null;
}
RO0150SelecteAllDeliveryZoneButton.isDisplayed();
return RO0150SelecteAllDeliveryZoneButton;
}

public WebElement verifyEnabled_RO0150SelecteAllDeliveryZoneButton(Properties properties) throws Exception {
try{
RO0150SelecteAllDeliveryZoneButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0150SelecteAllDeliveryZoneButton.isEnabled()) {
throw new Exception("RO0150SelecteAllDeliveryZoneButton is not Enabled");
}
return RO0150SelecteAllDeliveryZoneButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0150SelecteAllDeliveryZoneButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0150SelecteAllDeliveryZoneButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_RO0150AvailableReqIDList(String attributeName, String expectedValue){
if(RO0150AvailableReqIDList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0150AvailableReqIDList(WebDriver driver, Properties properties){
if (getElement_RO0150AvailableReqIDList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0150AvailableReqIDList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0150AvailableReqIDList(driver, properties)==null) return null;
}
RO0150AvailableReqIDList.isDisplayed();
return RO0150AvailableReqIDList;
}

public WebElement verifyEnabled_RO0150AvailableReqIDList(Properties properties) throws Exception {
try{
RO0150AvailableReqIDList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0150AvailableReqIDList.isEnabled()) {
throw new Exception("RO0150AvailableReqIDList is not Enabled");
}
return RO0150AvailableReqIDList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0150AvailableReqIDList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0150AvailableReqIDList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0150AvailableReqIDList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0150AvailableReqIDList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0150AvailableReqIDList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0150AvailableReqIDList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0150SelectedReqIDList(String attributeName, String expectedValue){
if(RO0150SelectedReqIDList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0150SelectedReqIDList(WebDriver driver, Properties properties){
if (getElement_RO0150SelectedReqIDList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0150SelectedReqIDList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0150SelectedReqIDList(driver, properties)==null) return null;
}
RO0150SelectedReqIDList.isDisplayed();
return RO0150SelectedReqIDList;
}

public WebElement verifyEnabled_RO0150SelectedReqIDList(Properties properties) throws Exception {
try{
RO0150SelectedReqIDList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0150SelectedReqIDList.isEnabled()) {
throw new Exception("RO0150SelectedReqIDList is not Enabled");
}
return RO0150SelectedReqIDList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0150SelectedReqIDList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0150SelectedReqIDList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0150SelectedReqIDList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0150SelectedReqIDList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0150SelectedReqIDList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0150SelectedReqIDList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0150SelecteAllReqIDButton(Properties properties){
RO0150SelecteAllReqIDButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0150SelecteAllReqIDButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0150SelecteAllReqIDButton).click(RO0150SelecteAllReqIDButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0150SelecteAllReqIDButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0150SelecteAllReqIDButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0150SelecteAllReqIDButton(String attributeName, String expectedValue){
if(RO0150SelecteAllReqIDButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0150SelecteAllReqIDButton(WebDriver driver, Properties properties){
if (getElement_RO0150SelecteAllReqIDButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0150SelecteAllReqIDButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0150SelecteAllReqIDButton(driver, properties)==null) return null;
}
RO0150SelecteAllReqIDButton.isDisplayed();
return RO0150SelecteAllReqIDButton;
}

public WebElement verifyEnabled_RO0150SelecteAllReqIDButton(Properties properties) throws Exception {
try{
RO0150SelecteAllReqIDButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0150SelecteAllReqIDButton.isEnabled()) {
throw new Exception("RO0150SelecteAllReqIDButton is not Enabled");
}
return RO0150SelecteAllReqIDButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0150SelecteAllReqIDButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0150SelecteAllReqIDButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RO0150OriginalRePrintLabel(Properties properties){
RO0150OriginalRePrintLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0150OriginalRePrintLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0150OriginalRePrintLabel).click(RO0150OriginalRePrintLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0150OriginalRePrintLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0150OriginalRePrintLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0150OriginalRePrintLabel(){
return RO0150OriginalRePrintLabel.getText();
}

public void assertText_RO0150OriginalRePrintLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0150OriginalRePrintLabel.getText());
}

public boolean verifyText_RO0150OriginalRePrintLabel(String expectedValue){
if(RO0150OriginalRePrintLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0150OriginalRePrintLabel(String attributeName, String expectedValue){
if(RO0150OriginalRePrintLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0150OriginalRePrintLabel(WebDriver driver, Properties properties){
if (getElement_RO0150OriginalRePrintLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0150OriginalRePrintLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0150OriginalRePrintLabel(driver, properties)==null) return null;
}
RO0150OriginalRePrintLabel.isDisplayed();
return RO0150OriginalRePrintLabel;
}

public WebElement verifyEnabled_RO0150OriginalRePrintLabel(Properties properties) throws Exception {
try{
RO0150OriginalRePrintLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0150OriginalRePrintLabel.isEnabled()) {
throw new Exception("RO0150OriginalRePrintLabel is not Enabled");
}
return RO0150OriginalRePrintLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0150OriginalRePrintLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0150OriginalRePrintLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0150OriginalRePrintLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0150OriginalRePrintLabel).perform();
RO0150OriginalRePrintLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0150OriginalRePrintList(String attributeName, String expectedValue){
if(RO0150OriginalRePrintList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0150OriginalRePrintList(WebDriver driver, Properties properties){
if (getElement_RO0150OriginalRePrintList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0150OriginalRePrintList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0150OriginalRePrintList(driver, properties)==null) return null;
}
RO0150OriginalRePrintList.isDisplayed();
return RO0150OriginalRePrintList;
}

public WebElement verifyEnabled_RO0150OriginalRePrintList(Properties properties) throws Exception {
try{
RO0150OriginalRePrintList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0150OriginalRePrintList.isEnabled()) {
throw new Exception("RO0150OriginalRePrintList is not Enabled");
}
return RO0150OriginalRePrintList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0150OriginalRePrintList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0150OriginalRePrintList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0150OriginalRePrintList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0150OriginalRePrintList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0150OriginalRePrintList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0150OriginalRePrintList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0150ReqTypeFO2Label(Properties properties){
RO0150ReqTypeFO2Label.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0150ReqTypeFO2Label_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0150ReqTypeFO2Label).click(RO0150ReqTypeFO2Label).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0150ReqTypeFO2Label_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0150ReqTypeFO2Label);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0150ReqTypeFO2Label(){
return RO0150ReqTypeFO2Label.getText();
}

public void assertText_RO0150ReqTypeFO2Label(String expectedValue){
Assert.assertEquals(expectedValue, RO0150ReqTypeFO2Label.getText());
}

public boolean verifyText_RO0150ReqTypeFO2Label(String expectedValue){
if(RO0150ReqTypeFO2Label.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0150ReqTypeFO2Label(String attributeName, String expectedValue){
if(RO0150ReqTypeFO2Label.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0150ReqTypeFO2Label(WebDriver driver, Properties properties){
if (getElement_RO0150ReqTypeFO2Label(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0150ReqTypeFO2Label");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0150ReqTypeFO2Label(driver, properties)==null) return null;
}
RO0150ReqTypeFO2Label.isDisplayed();
return RO0150ReqTypeFO2Label;
}

public WebElement verifyEnabled_RO0150ReqTypeFO2Label(Properties properties) throws Exception {
try{
RO0150ReqTypeFO2Label.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0150ReqTypeFO2Label.isEnabled()) {
throw new Exception("RO0150ReqTypeFO2Label is not Enabled");
}
return RO0150ReqTypeFO2Label;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0150ReqTypeFO2Label(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0150ReqTypeFO2Label");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0150ReqTypeFO2Label(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0150ReqTypeFO2Label).perform();
RO0150ReqTypeFO2Label.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0150ReqTypeFO2List(String attributeName, String expectedValue){
if(RO0150ReqTypeFO2List.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0150ReqTypeFO2List(WebDriver driver, Properties properties){
if (getElement_RO0150ReqTypeFO2List(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0150ReqTypeFO2List");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0150ReqTypeFO2List(driver, properties)==null) return null;
}
RO0150ReqTypeFO2List.isDisplayed();
return RO0150ReqTypeFO2List;
}

public WebElement verifyEnabled_RO0150ReqTypeFO2List(Properties properties) throws Exception {
try{
RO0150ReqTypeFO2List.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0150ReqTypeFO2List.isEnabled()) {
throw new Exception("RO0150ReqTypeFO2List is not Enabled");
}
return RO0150ReqTypeFO2List;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0150ReqTypeFO2List(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0150ReqTypeFO2List");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0150ReqTypeFO2List(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0150ReqTypeFO2List.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0150ReqTypeFO2List(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0150ReqTypeFO2List.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RO0150ReqIDTextBox(String expectedValue, long millis) throws Exception {
RO0150ReqIDTextBox.clear();
if(expectedValue.trim().length()>0){
RO0150ReqIDTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO0150ReqIDTextBox(Properties properties){
RO0150ReqIDTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0150ReqIDTextBox(Properties properties){
RO0150ReqIDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0150ReqIDTextBox(){
return RO0150ReqIDTextBox.getAttribute("value");
}

public void assertText_RO0150ReqIDTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO0150ReqIDTextBox.getText());
}

public boolean verifyText_RO0150ReqIDTextBox(String expectedValue){
if(RO0150ReqIDTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0150ReqIDTextBox(String attributeName, String expectedValue){
if(RO0150ReqIDTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0150ReqIDTextBox(WebDriver driver, Properties properties){
if (getElement_RO0150ReqIDTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0150ReqIDTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0150ReqIDTextBox(driver, properties)==null) return null;
}
RO0150ReqIDTextBox.isDisplayed();
return RO0150ReqIDTextBox;
}

public WebElement verifyEnabled_RO0150ReqIDTextBox(Properties properties) throws Exception {
try{
RO0150ReqIDTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0150ReqIDTextBox.isEnabled()) {
throw new Exception("RO0150ReqIDTextBox is not Enabled");
}
return RO0150ReqIDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0150ReqIDTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0150ReqIDTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0150ReqIDTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0150ReqIDTextBox).perform();
RO0150ReqIDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0155ReportLabel(Properties properties){
RO0155ReportLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0155ReportLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0155ReportLabel).click(RO0155ReportLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0155ReportLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0155ReportLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0155ReportLabel(){
return RO0155ReportLabel.getText();
}

public void assertText_RO0155ReportLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0155ReportLabel.getText());
}

public boolean verifyText_RO0155ReportLabel(String expectedValue){
if(RO0155ReportLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0155ReportLabel(String attributeName, String expectedValue){
if(RO0155ReportLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0155ReportLabel(WebDriver driver, Properties properties){
if (getElement_RO0155ReportLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0155ReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0155ReportLabel(driver, properties)==null) return null;
}
RO0155ReportLabel.isDisplayed();
return RO0155ReportLabel;
}

public WebElement verifyEnabled_RO0155ReportLabel(Properties properties) throws Exception {
try{
RO0155ReportLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0155ReportLabel.isEnabled()) {
throw new Exception("RO0155ReportLabel is not Enabled");
}
return RO0155ReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0155ReportLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0155ReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0155ReportLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0155ReportLabel).perform();
RO0155ReportLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0155ReportOutputPDFRadioButton(String attributeName, String expectedValue){
if(RO0155ReportOutputPDFRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0155ReportOutputPDFRadioButton(WebDriver driver, Properties properties){
if (getElement_RO0155ReportOutputPDFRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0155ReportOutputPDFRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0155ReportOutputPDFRadioButton(driver, properties)==null) return null;
}
RO0155ReportOutputPDFRadioButton.isDisplayed();
return RO0155ReportOutputPDFRadioButton;
}

public WebElement verifyEnabled_RO0155ReportOutputPDFRadioButton(Properties properties) throws Exception {
try{
RO0155ReportOutputPDFRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0155ReportOutputPDFRadioButton.isEnabled()) {
throw new Exception("RO0155ReportOutputPDFRadioButton is not Enabled");
}
return RO0155ReportOutputPDFRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0155ReportOutputPDFRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0155ReportOutputPDFRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0155ReportOutputPDFRadioButton(Properties properties){
if(!RO0155ReportOutputPDFRadioButton.isSelected()){
RO0155ReportOutputPDFRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0155ReportOutputPDFRadioButton(){
return RO0155ReportOutputPDFRadioButton.isSelected();
}

public void click_RO0158ReportLabel(Properties properties){
RO0158ReportLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0158ReportLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0158ReportLabel).click(RO0158ReportLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0158ReportLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0158ReportLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0158ReportLabel(){
return RO0158ReportLabel.getText();
}

public void assertText_RO0158ReportLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0158ReportLabel.getText());
}

public boolean verifyText_RO0158ReportLabel(String expectedValue){
if(RO0158ReportLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0158ReportLabel(String attributeName, String expectedValue){
if(RO0158ReportLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0158ReportLabel(WebDriver driver, Properties properties){
if (getElement_RO0158ReportLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0158ReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0158ReportLabel(driver, properties)==null) return null;
}
RO0158ReportLabel.isDisplayed();
return RO0158ReportLabel;
}

public WebElement verifyEnabled_RO0158ReportLabel(Properties properties) throws Exception {
try{
RO0158ReportLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0158ReportLabel.isEnabled()) {
throw new Exception("RO0158ReportLabel is not Enabled");
}
return RO0158ReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0158ReportLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0158ReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0158ReportLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0158ReportLabel).perform();
RO0158ReportLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0158ReportOutputExcelRadioButton(String attributeName, String expectedValue){
if(RO0158ReportOutputExcelRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0158ReportOutputExcelRadioButton(WebDriver driver, Properties properties){
if (getElement_RO0158ReportOutputExcelRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0158ReportOutputExcelRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0158ReportOutputExcelRadioButton(driver, properties)==null) return null;
}
RO0158ReportOutputExcelRadioButton.isDisplayed();
return RO0158ReportOutputExcelRadioButton;
}

public WebElement verifyEnabled_RO0158ReportOutputExcelRadioButton(Properties properties) throws Exception {
try{
RO0158ReportOutputExcelRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0158ReportOutputExcelRadioButton.isEnabled()) {
throw new Exception("RO0158ReportOutputExcelRadioButton is not Enabled");
}
return RO0158ReportOutputExcelRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0158ReportOutputExcelRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0158ReportOutputExcelRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0158ReportOutputExcelRadioButton(Properties properties){
if(!RO0158ReportOutputExcelRadioButton.isSelected()){
RO0158ReportOutputExcelRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0158ReportOutputExcelRadioButton(){
return RO0158ReportOutputExcelRadioButton.isSelected();
}

public void click_RO0158DrilldownLevelLabel(Properties properties){
RO0158DrilldownLevelLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0158DrilldownLevelLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0158DrilldownLevelLabel).click(RO0158DrilldownLevelLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0158DrilldownLevelLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0158DrilldownLevelLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0158DrilldownLevelLabel(){
return RO0158DrilldownLevelLabel.getText();
}

public void assertText_RO0158DrilldownLevelLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0158DrilldownLevelLabel.getText());
}

public boolean verifyText_RO0158DrilldownLevelLabel(String expectedValue){
if(RO0158DrilldownLevelLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0158DrilldownLevelLabel(String attributeName, String expectedValue){
if(RO0158DrilldownLevelLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0158DrilldownLevelLabel(WebDriver driver, Properties properties){
if (getElement_RO0158DrilldownLevelLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0158DrilldownLevelLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0158DrilldownLevelLabel(driver, properties)==null) return null;
}
RO0158DrilldownLevelLabel.isDisplayed();
return RO0158DrilldownLevelLabel;
}

public WebElement verifyEnabled_RO0158DrilldownLevelLabel(Properties properties) throws Exception {
try{
RO0158DrilldownLevelLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0158DrilldownLevelLabel.isEnabled()) {
throw new Exception("RO0158DrilldownLevelLabel is not Enabled");
}
return RO0158DrilldownLevelLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0158DrilldownLevelLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0158DrilldownLevelLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0158DrilldownLevelLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0158DrilldownLevelLabel).perform();
RO0158DrilldownLevelLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0158DrilldownLevelList(String attributeName, String expectedValue){
if(RO0158DrilldownLevelList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0158DrilldownLevelList(WebDriver driver, Properties properties){
if (getElement_RO0158DrilldownLevelList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0158DrilldownLevelList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0158DrilldownLevelList(driver, properties)==null) return null;
}
RO0158DrilldownLevelList.isDisplayed();
return RO0158DrilldownLevelList;
}

public WebElement verifyEnabled_RO0158DrilldownLevelList(Properties properties) throws Exception {
try{
RO0158DrilldownLevelList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0158DrilldownLevelList.isEnabled()) {
throw new Exception("RO0158DrilldownLevelList is not Enabled");
}
return RO0158DrilldownLevelList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0158DrilldownLevelList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0158DrilldownLevelList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0158DrilldownLevelList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0158DrilldownLevelList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0158DrilldownLevelList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0158DrilldownLevelList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0158ReturnToHPLabel(Properties properties){
RO0158ReturnToHPLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0158ReturnToHPLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0158ReturnToHPLabel).click(RO0158ReturnToHPLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0158ReturnToHPLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0158ReturnToHPLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0158ReturnToHPLabel(){
return RO0158ReturnToHPLabel.getText();
}

public void assertText_RO0158ReturnToHPLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0158ReturnToHPLabel.getText());
}

public boolean verifyText_RO0158ReturnToHPLabel(String expectedValue){
if(RO0158ReturnToHPLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0158ReturnToHPLabel(String attributeName, String expectedValue){
if(RO0158ReturnToHPLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0158ReturnToHPLabel(WebDriver driver, Properties properties){
if (getElement_RO0158ReturnToHPLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0158ReturnToHPLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0158ReturnToHPLabel(driver, properties)==null) return null;
}
RO0158ReturnToHPLabel.isDisplayed();
return RO0158ReturnToHPLabel;
}

public WebElement verifyEnabled_RO0158ReturnToHPLabel(Properties properties) throws Exception {
try{
RO0158ReturnToHPLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0158ReturnToHPLabel.isEnabled()) {
throw new Exception("RO0158ReturnToHPLabel is not Enabled");
}
return RO0158ReturnToHPLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0158ReturnToHPLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0158ReturnToHPLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0158ReturnToHPLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0158ReturnToHPLabel).perform();
RO0158ReturnToHPLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0158ReturnToHPList(String attributeName, String expectedValue){
if(RO0158ReturnToHPList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0158ReturnToHPList(WebDriver driver, Properties properties){
if (getElement_RO0158ReturnToHPList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0158ReturnToHPList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0158ReturnToHPList(driver, properties)==null) return null;
}
RO0158ReturnToHPList.isDisplayed();
return RO0158ReturnToHPList;
}

public WebElement verifyEnabled_RO0158ReturnToHPList(Properties properties) throws Exception {
try{
RO0158ReturnToHPList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0158ReturnToHPList.isEnabled()) {
throw new Exception("RO0158ReturnToHPList is not Enabled");
}
return RO0158ReturnToHPList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0158ReturnToHPList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0158ReturnToHPList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0158ReturnToHPList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0158ReturnToHPList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0158ReturnToHPList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0158ReturnToHPList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RO0158StartDateTextBox(String expectedValue, long millis) throws Exception {
RO0158StartDateTextBox.clear();
if(expectedValue.trim().length()>0){
RO0158StartDateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO0158StartDateTextBox(Properties properties){
RO0158StartDateTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0158StartDateTextBox(Properties properties){
RO0158StartDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0158StartDateTextBox(){
return RO0158StartDateTextBox.getAttribute("value");
}

public void assertText_RO0158StartDateTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO0158StartDateTextBox.getText());
}

public boolean verifyText_RO0158StartDateTextBox(String expectedValue){
if(RO0158StartDateTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0158StartDateTextBox(String attributeName, String expectedValue){
if(RO0158StartDateTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0158StartDateTextBox(WebDriver driver, Properties properties){
if (getElement_RO0158StartDateTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0158StartDateTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0158StartDateTextBox(driver, properties)==null) return null;
}
RO0158StartDateTextBox.isDisplayed();
return RO0158StartDateTextBox;
}

public WebElement verifyEnabled_RO0158StartDateTextBox(Properties properties) throws Exception {
try{
RO0158StartDateTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0158StartDateTextBox.isEnabled()) {
throw new Exception("RO0158StartDateTextBox is not Enabled");
}
return RO0158StartDateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0158StartDateTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0158StartDateTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0158StartDateTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0158StartDateTextBox).perform();
RO0158StartDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RO0158EndDateTextBox(String expectedValue, long millis) throws Exception {
RO0158EndDateTextBox.clear();
if(expectedValue.trim().length()>0){
RO0158EndDateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO0158EndDateTextBox(Properties properties){
RO0158EndDateTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0158EndDateTextBox(Properties properties){
RO0158EndDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0158EndDateTextBox(){
return RO0158EndDateTextBox.getAttribute("value");
}

public void assertText_RO0158EndDateTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO0158EndDateTextBox.getText());
}

public boolean verifyText_RO0158EndDateTextBox(String expectedValue){
if(RO0158EndDateTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0158EndDateTextBox(String attributeName, String expectedValue){
if(RO0158EndDateTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0158EndDateTextBox(WebDriver driver, Properties properties){
if (getElement_RO0158EndDateTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0158EndDateTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0158EndDateTextBox(driver, properties)==null) return null;
}
RO0158EndDateTextBox.isDisplayed();
return RO0158EndDateTextBox;
}

public WebElement verifyEnabled_RO0158EndDateTextBox(Properties properties) throws Exception {
try{
RO0158EndDateTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0158EndDateTextBox.isEnabled()) {
throw new Exception("RO0158EndDateTextBox is not Enabled");
}
return RO0158EndDateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0158EndDateTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0158EndDateTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0158EndDateTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0158EndDateTextBox).perform();
RO0158EndDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0158ReturnTypeLabel(Properties properties){
RO0158ReturnTypeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0158ReturnTypeLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0158ReturnTypeLabel).click(RO0158ReturnTypeLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0158ReturnTypeLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0158ReturnTypeLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0158ReturnTypeLabel(){
return RO0158ReturnTypeLabel.getText();
}

public void assertText_RO0158ReturnTypeLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0158ReturnTypeLabel.getText());
}

public boolean verifyText_RO0158ReturnTypeLabel(String expectedValue){
if(RO0158ReturnTypeLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0158ReturnTypeLabel(String attributeName, String expectedValue){
if(RO0158ReturnTypeLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0158ReturnTypeLabel(WebDriver driver, Properties properties){
if (getElement_RO0158ReturnTypeLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0158ReturnTypeLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0158ReturnTypeLabel(driver, properties)==null) return null;
}
RO0158ReturnTypeLabel.isDisplayed();
return RO0158ReturnTypeLabel;
}

public WebElement verifyEnabled_RO0158ReturnTypeLabel(Properties properties) throws Exception {
try{
RO0158ReturnTypeLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0158ReturnTypeLabel.isEnabled()) {
throw new Exception("RO0158ReturnTypeLabel is not Enabled");
}
return RO0158ReturnTypeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0158ReturnTypeLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0158ReturnTypeLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0158ReturnTypeLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0158ReturnTypeLabel).perform();
RO0158ReturnTypeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0158ReturnTypeList(String attributeName, String expectedValue){
if(RO0158ReturnTypeList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0158ReturnTypeList(WebDriver driver, Properties properties){
if (getElement_RO0158ReturnTypeList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0158ReturnTypeList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0158ReturnTypeList(driver, properties)==null) return null;
}
RO0158ReturnTypeList.isDisplayed();
return RO0158ReturnTypeList;
}

public WebElement verifyEnabled_RO0158ReturnTypeList(Properties properties) throws Exception {
try{
RO0158ReturnTypeList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0158ReturnTypeList.isEnabled()) {
throw new Exception("RO0158ReturnTypeList is not Enabled");
}
return RO0158ReturnTypeList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0158ReturnTypeList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0158ReturnTypeList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0158ReturnTypeList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0158ReturnTypeList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0158ReturnTypeList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0158ReturnTypeList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0158AvailableReturnStatusList(String attributeName, String expectedValue){
if(RO0158AvailableReturnStatusList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0158AvailableReturnStatusList(WebDriver driver, Properties properties){
if (getElement_RO0158AvailableReturnStatusList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0158AvailableReturnStatusList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0158AvailableReturnStatusList(driver, properties)==null) return null;
}
RO0158AvailableReturnStatusList.isDisplayed();
return RO0158AvailableReturnStatusList;
}

public WebElement verifyEnabled_RO0158AvailableReturnStatusList(Properties properties) throws Exception {
try{
RO0158AvailableReturnStatusList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0158AvailableReturnStatusList.isEnabled()) {
throw new Exception("RO0158AvailableReturnStatusList is not Enabled");
}
return RO0158AvailableReturnStatusList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0158AvailableReturnStatusList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0158AvailableReturnStatusList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0158AvailableReturnStatusList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0158AvailableReturnStatusList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0158AvailableReturnStatusList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0158AvailableReturnStatusList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0158SelectedReturnStatusList(String attributeName, String expectedValue){
if(RO0158SelectedReturnStatusList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0158SelectedReturnStatusList(WebDriver driver, Properties properties){
if (getElement_RO0158SelectedReturnStatusList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0158SelectedReturnStatusList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0158SelectedReturnStatusList(driver, properties)==null) return null;
}
RO0158SelectedReturnStatusList.isDisplayed();
return RO0158SelectedReturnStatusList;
}

public WebElement verifyEnabled_RO0158SelectedReturnStatusList(Properties properties) throws Exception {
try{
RO0158SelectedReturnStatusList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0158SelectedReturnStatusList.isEnabled()) {
throw new Exception("RO0158SelectedReturnStatusList is not Enabled");
}
return RO0158SelectedReturnStatusList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0158SelectedReturnStatusList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0158SelectedReturnStatusList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0158SelectedReturnStatusList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0158SelectedReturnStatusList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0158SelectedReturnStatusList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0158SelectedReturnStatusList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0158SelecteAllReturnStatusButton(Properties properties){
RO0158SelecteAllReturnStatusButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0158SelecteAllReturnStatusButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0158SelecteAllReturnStatusButton).click(RO0158SelecteAllReturnStatusButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0158SelecteAllReturnStatusButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0158SelecteAllReturnStatusButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0158SelecteAllReturnStatusButton(String attributeName, String expectedValue){
if(RO0158SelecteAllReturnStatusButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0158SelecteAllReturnStatusButton(WebDriver driver, Properties properties){
if (getElement_RO0158SelecteAllReturnStatusButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0158SelecteAllReturnStatusButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0158SelecteAllReturnStatusButton(driver, properties)==null) return null;
}
RO0158SelecteAllReturnStatusButton.isDisplayed();
return RO0158SelecteAllReturnStatusButton;
}

public WebElement verifyEnabled_RO0158SelecteAllReturnStatusButton(Properties properties) throws Exception {
try{
RO0158SelecteAllReturnStatusButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0158SelecteAllReturnStatusButton.isEnabled()) {
throw new Exception("RO0158SelecteAllReturnStatusButton is not Enabled");
}
return RO0158SelecteAllReturnStatusButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0158SelecteAllReturnStatusButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0158SelecteAllReturnStatusButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_RO0158AvailableCatalogueCategoryList(String attributeName, String expectedValue){
if(RO0158AvailableCatalogueCategoryList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0158AvailableCatalogueCategoryList(WebDriver driver, Properties properties){
if (getElement_RO0158AvailableCatalogueCategoryList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0158AvailableCatalogueCategoryList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0158AvailableCatalogueCategoryList(driver, properties)==null) return null;
}
RO0158AvailableCatalogueCategoryList.isDisplayed();
return RO0158AvailableCatalogueCategoryList;
}

public WebElement verifyEnabled_RO0158AvailableCatalogueCategoryList(Properties properties) throws Exception {
try{
RO0158AvailableCatalogueCategoryList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0158AvailableCatalogueCategoryList.isEnabled()) {
throw new Exception("RO0158AvailableCatalogueCategoryList is not Enabled");
}
return RO0158AvailableCatalogueCategoryList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0158AvailableCatalogueCategoryList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0158AvailableCatalogueCategoryList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0158AvailableCatalogueCategoryList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0158AvailableCatalogueCategoryList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0158AvailableCatalogueCategoryList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0158AvailableCatalogueCategoryList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0158SelectedCatalogueCategoryList(String attributeName, String expectedValue){
if(RO0158SelectedCatalogueCategoryList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0158SelectedCatalogueCategoryList(WebDriver driver, Properties properties){
if (getElement_RO0158SelectedCatalogueCategoryList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0158SelectedCatalogueCategoryList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0158SelectedCatalogueCategoryList(driver, properties)==null) return null;
}
RO0158SelectedCatalogueCategoryList.isDisplayed();
return RO0158SelectedCatalogueCategoryList;
}

public WebElement verifyEnabled_RO0158SelectedCatalogueCategoryList(Properties properties) throws Exception {
try{
RO0158SelectedCatalogueCategoryList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0158SelectedCatalogueCategoryList.isEnabled()) {
throw new Exception("RO0158SelectedCatalogueCategoryList is not Enabled");
}
return RO0158SelectedCatalogueCategoryList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0158SelectedCatalogueCategoryList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0158SelectedCatalogueCategoryList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0158SelectedCatalogueCategoryList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0158SelectedCatalogueCategoryList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0158SelectedCatalogueCategoryList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0158SelectedCatalogueCategoryList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0158SelecteAllCatalogueCategoryButton(Properties properties){
RO0158SelecteAllCatalogueCategoryButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0158SelecteAllCatalogueCategoryButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0158SelecteAllCatalogueCategoryButton).click(RO0158SelecteAllCatalogueCategoryButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0158SelecteAllCatalogueCategoryButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0158SelecteAllCatalogueCategoryButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0158SelecteAllCatalogueCategoryButton(String attributeName, String expectedValue){
if(RO0158SelecteAllCatalogueCategoryButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0158SelecteAllCatalogueCategoryButton(WebDriver driver, Properties properties){
if (getElement_RO0158SelecteAllCatalogueCategoryButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0158SelecteAllCatalogueCategoryButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0158SelecteAllCatalogueCategoryButton(driver, properties)==null) return null;
}
RO0158SelecteAllCatalogueCategoryButton.isDisplayed();
return RO0158SelecteAllCatalogueCategoryButton;
}

public WebElement verifyEnabled_RO0158SelecteAllCatalogueCategoryButton(Properties properties) throws Exception {
try{
RO0158SelecteAllCatalogueCategoryButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0158SelecteAllCatalogueCategoryButton.isEnabled()) {
throw new Exception("RO0158SelecteAllCatalogueCategoryButton is not Enabled");
}
return RO0158SelecteAllCatalogueCategoryButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0158SelecteAllCatalogueCategoryButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0158SelecteAllCatalogueCategoryButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_RO0158AvailableAlternateIDList(String attributeName, String expectedValue){
if(RO0158AvailableAlternateIDList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0158AvailableAlternateIDList(WebDriver driver, Properties properties){
if (getElement_RO0158AvailableAlternateIDList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0158AvailableAlternateIDList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0158AvailableAlternateIDList(driver, properties)==null) return null;
}
RO0158AvailableAlternateIDList.isDisplayed();
return RO0158AvailableAlternateIDList;
}

public WebElement verifyEnabled_RO0158AvailableAlternateIDList(Properties properties) throws Exception {
try{
RO0158AvailableAlternateIDList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0158AvailableAlternateIDList.isEnabled()) {
throw new Exception("RO0158AvailableAlternateIDList is not Enabled");
}
return RO0158AvailableAlternateIDList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0158AvailableAlternateIDList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0158AvailableAlternateIDList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0158AvailableAlternateIDList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0158AvailableAlternateIDList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0158AvailableAlternateIDList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0158AvailableAlternateIDList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0158SelectedAlternateIDList(String attributeName, String expectedValue){
if(RO0158SelectedAlternateIDList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0158SelectedAlternateIDList(WebDriver driver, Properties properties){
if (getElement_RO0158SelectedAlternateIDList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0158SelectedAlternateIDList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0158SelectedAlternateIDList(driver, properties)==null) return null;
}
RO0158SelectedAlternateIDList.isDisplayed();
return RO0158SelectedAlternateIDList;
}

public WebElement verifyEnabled_RO0158SelectedAlternateIDList(Properties properties) throws Exception {
try{
RO0158SelectedAlternateIDList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0158SelectedAlternateIDList.isEnabled()) {
throw new Exception("RO0158SelectedAlternateIDList is not Enabled");
}
return RO0158SelectedAlternateIDList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0158SelectedAlternateIDList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0158SelectedAlternateIDList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0158SelectedAlternateIDList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0158SelectedAlternateIDList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0158SelectedAlternateIDList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0158SelectedAlternateIDList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0158SelecteAllAlternateIDButton(Properties properties){
RO0158SelecteAllAlternateIDButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0158SelecteAllAlternateIDButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0158SelecteAllAlternateIDButton).click(RO0158SelecteAllAlternateIDButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0158SelecteAllAlternateIDButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0158SelecteAllAlternateIDButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0158SelecteAllAlternateIDButton(String attributeName, String expectedValue){
if(RO0158SelecteAllAlternateIDButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0158SelecteAllAlternateIDButton(WebDriver driver, Properties properties){
if (getElement_RO0158SelecteAllAlternateIDButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0158SelecteAllAlternateIDButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0158SelecteAllAlternateIDButton(driver, properties)==null) return null;
}
RO0158SelecteAllAlternateIDButton.isDisplayed();
return RO0158SelecteAllAlternateIDButton;
}

public WebElement verifyEnabled_RO0158SelecteAllAlternateIDButton(Properties properties) throws Exception {
try{
RO0158SelecteAllAlternateIDButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0158SelecteAllAlternateIDButton.isEnabled()) {
throw new Exception("RO0158SelecteAllAlternateIDButton is not Enabled");
}
return RO0158SelecteAllAlternateIDButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0158SelecteAllAlternateIDButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0158SelecteAllAlternateIDButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RO0160ReportLabel(Properties properties){
RO0160ReportLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0160ReportLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0160ReportLabel).click(RO0160ReportLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0160ReportLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0160ReportLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0160ReportLabel(){
return RO0160ReportLabel.getText();
}

public void assertText_RO0160ReportLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0160ReportLabel.getText());
}

public boolean verifyText_RO0160ReportLabel(String expectedValue){
if(RO0160ReportLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0160ReportLabel(String attributeName, String expectedValue){
if(RO0160ReportLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0160ReportLabel(WebDriver driver, Properties properties){
if (getElement_RO0160ReportLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0160ReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0160ReportLabel(driver, properties)==null) return null;
}
RO0160ReportLabel.isDisplayed();
return RO0160ReportLabel;
}

public WebElement verifyEnabled_RO0160ReportLabel(Properties properties) throws Exception {
try{
RO0160ReportLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0160ReportLabel.isEnabled()) {
throw new Exception("RO0160ReportLabel is not Enabled");
}
return RO0160ReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0160ReportLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0160ReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0160ReportLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0160ReportLabel).perform();
RO0160ReportLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0160ReportOutputPDFRadioButton(String attributeName, String expectedValue){
if(RO0160ReportOutputPDFRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0160ReportOutputPDFRadioButton(WebDriver driver, Properties properties){
if (getElement_RO0160ReportOutputPDFRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0160ReportOutputPDFRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0160ReportOutputPDFRadioButton(driver, properties)==null) return null;
}
RO0160ReportOutputPDFRadioButton.isDisplayed();
return RO0160ReportOutputPDFRadioButton;
}

public WebElement verifyEnabled_RO0160ReportOutputPDFRadioButton(Properties properties) throws Exception {
try{
RO0160ReportOutputPDFRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0160ReportOutputPDFRadioButton.isEnabled()) {
throw new Exception("RO0160ReportOutputPDFRadioButton is not Enabled");
}
return RO0160ReportOutputPDFRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0160ReportOutputPDFRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0160ReportOutputPDFRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0160ReportOutputPDFRadioButton(Properties properties){
if(!RO0160ReportOutputPDFRadioButton.isSelected()){
RO0160ReportOutputPDFRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0160ReportOutputPDFRadioButton(){
return RO0160ReportOutputPDFRadioButton.isSelected();
}

public void click_RO0160ReqTypeLabel(Properties properties){
RO0160ReqTypeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0160ReqTypeLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0160ReqTypeLabel).click(RO0160ReqTypeLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0160ReqTypeLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0160ReqTypeLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0160ReqTypeLabel(){
return RO0160ReqTypeLabel.getText();
}

public void assertText_RO0160ReqTypeLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0160ReqTypeLabel.getText());
}

public boolean verifyText_RO0160ReqTypeLabel(String expectedValue){
if(RO0160ReqTypeLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0160ReqTypeLabel(String attributeName, String expectedValue){
if(RO0160ReqTypeLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0160ReqTypeLabel(WebDriver driver, Properties properties){
if (getElement_RO0160ReqTypeLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0160ReqTypeLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0160ReqTypeLabel(driver, properties)==null) return null;
}
RO0160ReqTypeLabel.isDisplayed();
return RO0160ReqTypeLabel;
}

public WebElement verifyEnabled_RO0160ReqTypeLabel(Properties properties) throws Exception {
try{
RO0160ReqTypeLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0160ReqTypeLabel.isEnabled()) {
throw new Exception("RO0160ReqTypeLabel is not Enabled");
}
return RO0160ReqTypeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0160ReqTypeLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0160ReqTypeLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0160ReqTypeLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0160ReqTypeLabel).perform();
RO0160ReqTypeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0160ReqTypeList(String attributeName, String expectedValue){
if(RO0160ReqTypeList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0160ReqTypeList(WebDriver driver, Properties properties){
if (getElement_RO0160ReqTypeList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0160ReqTypeList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0160ReqTypeList(driver, properties)==null) return null;
}
RO0160ReqTypeList.isDisplayed();
return RO0160ReqTypeList;
}

public WebElement verifyEnabled_RO0160ReqTypeList(Properties properties) throws Exception {
try{
RO0160ReqTypeList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0160ReqTypeList.isEnabled()) {
throw new Exception("RO0160ReqTypeList is not Enabled");
}
return RO0160ReqTypeList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0160ReqTypeList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0160ReqTypeList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0160ReqTypeList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0160ReqTypeList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0160ReqTypeList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0160ReqTypeList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0160ReqStatusLabel(Properties properties){
RO0160ReqStatusLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0160ReqStatusLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0160ReqStatusLabel).click(RO0160ReqStatusLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0160ReqStatusLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0160ReqStatusLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0160ReqStatusLabel(){
return RO0160ReqStatusLabel.getText();
}

public void assertText_RO0160ReqStatusLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0160ReqStatusLabel.getText());
}

public boolean verifyText_RO0160ReqStatusLabel(String expectedValue){
if(RO0160ReqStatusLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0160ReqStatusLabel(String attributeName, String expectedValue){
if(RO0160ReqStatusLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0160ReqStatusLabel(WebDriver driver, Properties properties){
if (getElement_RO0160ReqStatusLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0160ReqStatusLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0160ReqStatusLabel(driver, properties)==null) return null;
}
RO0160ReqStatusLabel.isDisplayed();
return RO0160ReqStatusLabel;
}

public WebElement verifyEnabled_RO0160ReqStatusLabel(Properties properties) throws Exception {
try{
RO0160ReqStatusLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0160ReqStatusLabel.isEnabled()) {
throw new Exception("RO0160ReqStatusLabel is not Enabled");
}
return RO0160ReqStatusLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0160ReqStatusLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0160ReqStatusLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0160ReqStatusLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0160ReqStatusLabel).perform();
RO0160ReqStatusLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0160ReqStatusList(String attributeName, String expectedValue){
if(RO0160ReqStatusList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0160ReqStatusList(WebDriver driver, Properties properties){
if (getElement_RO0160ReqStatusList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0160ReqStatusList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0160ReqStatusList(driver, properties)==null) return null;
}
RO0160ReqStatusList.isDisplayed();
return RO0160ReqStatusList;
}

public WebElement verifyEnabled_RO0160ReqStatusList(Properties properties) throws Exception {
try{
RO0160ReqStatusList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0160ReqStatusList.isEnabled()) {
throw new Exception("RO0160ReqStatusList is not Enabled");
}
return RO0160ReqStatusList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0160ReqStatusList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0160ReqStatusList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0160ReqStatusList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0160ReqStatusList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0160ReqStatusList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0160ReqStatusList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0160AvailableReqIDList(String attributeName, String expectedValue){
if(RO0160AvailableReqIDList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0160AvailableReqIDList(WebDriver driver, Properties properties){
if (getElement_RO0160AvailableReqIDList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0160AvailableReqIDList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0160AvailableReqIDList(driver, properties)==null) return null;
}
RO0160AvailableReqIDList.isDisplayed();
return RO0160AvailableReqIDList;
}

public WebElement verifyEnabled_RO0160AvailableReqIDList(Properties properties) throws Exception {
try{
RO0160AvailableReqIDList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0160AvailableReqIDList.isEnabled()) {
throw new Exception("RO0160AvailableReqIDList is not Enabled");
}
return RO0160AvailableReqIDList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0160AvailableReqIDList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0160AvailableReqIDList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0160AvailableReqIDList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0160AvailableReqIDList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0160AvailableReqIDList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0160AvailableReqIDList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0160SelectedReqIDList(String attributeName, String expectedValue){
if(RO0160SelectedReqIDList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0160SelectedReqIDList(WebDriver driver, Properties properties){
if (getElement_RO0160SelectedReqIDList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0160SelectedReqIDList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0160SelectedReqIDList(driver, properties)==null) return null;
}
RO0160SelectedReqIDList.isDisplayed();
return RO0160SelectedReqIDList;
}

public WebElement verifyEnabled_RO0160SelectedReqIDList(Properties properties) throws Exception {
try{
RO0160SelectedReqIDList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0160SelectedReqIDList.isEnabled()) {
throw new Exception("RO0160SelectedReqIDList is not Enabled");
}
return RO0160SelectedReqIDList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0160SelectedReqIDList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0160SelectedReqIDList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0160SelectedReqIDList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0160SelectedReqIDList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0160SelectedReqIDList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0160SelectedReqIDList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0160SelecteAllReqIDButton(Properties properties){
RO0160SelecteAllReqIDButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0160SelecteAllReqIDButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0160SelecteAllReqIDButton).click(RO0160SelecteAllReqIDButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0160SelecteAllReqIDButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0160SelecteAllReqIDButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0160SelecteAllReqIDButton(String attributeName, String expectedValue){
if(RO0160SelecteAllReqIDButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0160SelecteAllReqIDButton(WebDriver driver, Properties properties){
if (getElement_RO0160SelecteAllReqIDButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0160SelecteAllReqIDButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0160SelecteAllReqIDButton(driver, properties)==null) return null;
}
RO0160SelecteAllReqIDButton.isDisplayed();
return RO0160SelecteAllReqIDButton;
}

public WebElement verifyEnabled_RO0160SelecteAllReqIDButton(Properties properties) throws Exception {
try{
RO0160SelecteAllReqIDButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0160SelecteAllReqIDButton.isEnabled()) {
throw new Exception("RO0160SelecteAllReqIDButton is not Enabled");
}
return RO0160SelecteAllReqIDButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0160SelecteAllReqIDButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0160SelecteAllReqIDButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_RO0160NumberOfLabelsTextBox(String expectedValue, long millis) throws Exception {
RO0160NumberOfLabelsTextBox.clear();
if(expectedValue.trim().length()>0){
RO0160NumberOfLabelsTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO0160NumberOfLabelsTextBox(Properties properties){
RO0160NumberOfLabelsTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0160NumberOfLabelsTextBox(Properties properties){
RO0160NumberOfLabelsTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0160NumberOfLabelsTextBox(){
return RO0160NumberOfLabelsTextBox.getAttribute("value");
}

public void assertText_RO0160NumberOfLabelsTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO0160NumberOfLabelsTextBox.getText());
}

public boolean verifyText_RO0160NumberOfLabelsTextBox(String expectedValue){
if(RO0160NumberOfLabelsTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0160NumberOfLabelsTextBox(String attributeName, String expectedValue){
if(RO0160NumberOfLabelsTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0160NumberOfLabelsTextBox(WebDriver driver, Properties properties){
if (getElement_RO0160NumberOfLabelsTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0160NumberOfLabelsTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0160NumberOfLabelsTextBox(driver, properties)==null) return null;
}
RO0160NumberOfLabelsTextBox.isDisplayed();
return RO0160NumberOfLabelsTextBox;
}

public WebElement verifyEnabled_RO0160NumberOfLabelsTextBox(Properties properties) throws Exception {
try{
RO0160NumberOfLabelsTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0160NumberOfLabelsTextBox.isEnabled()) {
throw new Exception("RO0160NumberOfLabelsTextBox is not Enabled");
}
return RO0160NumberOfLabelsTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0160NumberOfLabelsTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0160NumberOfLabelsTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0160NumberOfLabelsTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0160NumberOfLabelsTextBox).perform();
RO0160NumberOfLabelsTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0180ReportLabel(Properties properties){
RO0180ReportLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0180ReportLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0180ReportLabel).click(RO0180ReportLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0180ReportLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0180ReportLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0180ReportLabel(){
return RO0180ReportLabel.getText();
}

public void assertText_RO0180ReportLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0180ReportLabel.getText());
}

public boolean verifyText_RO0180ReportLabel(String expectedValue){
if(RO0180ReportLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0180ReportLabel(String attributeName, String expectedValue){
if(RO0180ReportLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0180ReportLabel(WebDriver driver, Properties properties){
if (getElement_RO0180ReportLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0180ReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0180ReportLabel(driver, properties)==null) return null;
}
RO0180ReportLabel.isDisplayed();
return RO0180ReportLabel;
}

public WebElement verifyEnabled_RO0180ReportLabel(Properties properties) throws Exception {
try{
RO0180ReportLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0180ReportLabel.isEnabled()) {
throw new Exception("RO0180ReportLabel is not Enabled");
}
return RO0180ReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0180ReportLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0180ReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0180ReportLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0180ReportLabel).perform();
RO0180ReportLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0180ReportOutputExcelRadioButton(String attributeName, String expectedValue){
if(RO0180ReportOutputExcelRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0180ReportOutputExcelRadioButton(WebDriver driver, Properties properties){
if (getElement_RO0180ReportOutputExcelRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0180ReportOutputExcelRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0180ReportOutputExcelRadioButton(driver, properties)==null) return null;
}
RO0180ReportOutputExcelRadioButton.isDisplayed();
return RO0180ReportOutputExcelRadioButton;
}

public WebElement verifyEnabled_RO0180ReportOutputExcelRadioButton(Properties properties) throws Exception {
try{
RO0180ReportOutputExcelRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0180ReportOutputExcelRadioButton.isEnabled()) {
throw new Exception("RO0180ReportOutputExcelRadioButton is not Enabled");
}
return RO0180ReportOutputExcelRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0180ReportOutputExcelRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0180ReportOutputExcelRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0180ReportOutputExcelRadioButton(Properties properties){
if(!RO0180ReportOutputExcelRadioButton.isSelected()){
RO0180ReportOutputExcelRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0180ReportOutputExcelRadioButton(){
return RO0180ReportOutputExcelRadioButton.isSelected();
}

public void click_RO0180StartLabel(Properties properties){
RO0180StartLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0180StartLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0180StartLabel).click(RO0180StartLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0180StartLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0180StartLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0180StartLabel(){
return RO0180StartLabel.getText();
}

public void assertText_RO0180StartLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0180StartLabel.getText());
}

public boolean verifyText_RO0180StartLabel(String expectedValue){
if(RO0180StartLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0180StartLabel(String attributeName, String expectedValue){
if(RO0180StartLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0180StartLabel(WebDriver driver, Properties properties){
if (getElement_RO0180StartLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0180StartLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0180StartLabel(driver, properties)==null) return null;
}
RO0180StartLabel.isDisplayed();
return RO0180StartLabel;
}

public WebElement verifyEnabled_RO0180StartLabel(Properties properties) throws Exception {
try{
RO0180StartLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0180StartLabel.isEnabled()) {
throw new Exception("RO0180StartLabel is not Enabled");
}
return RO0180StartLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0180StartLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0180StartLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0180StartLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0180StartLabel).perform();
RO0180StartLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0180StartList(String attributeName, String expectedValue){
if(RO0180StartList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0180StartList(WebDriver driver, Properties properties){
if (getElement_RO0180StartList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0180StartList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0180StartList(driver, properties)==null) return null;
}
RO0180StartList.isDisplayed();
return RO0180StartList;
}

public WebElement verifyEnabled_RO0180StartList(Properties properties) throws Exception {
try{
RO0180StartList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0180StartList.isEnabled()) {
throw new Exception("RO0180StartList is not Enabled");
}
return RO0180StartList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0180StartList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0180StartList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0180StartList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0180StartList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0180StartList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0180StartList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0180EndLabel(Properties properties){
RO0180EndLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0180EndLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0180EndLabel).click(RO0180EndLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0180EndLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0180EndLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0180EndLabel(){
return RO0180EndLabel.getText();
}

public void assertText_RO0180EndLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0180EndLabel.getText());
}

public boolean verifyText_RO0180EndLabel(String expectedValue){
if(RO0180EndLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0180EndLabel(String attributeName, String expectedValue){
if(RO0180EndLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0180EndLabel(WebDriver driver, Properties properties){
if (getElement_RO0180EndLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0180EndLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0180EndLabel(driver, properties)==null) return null;
}
RO0180EndLabel.isDisplayed();
return RO0180EndLabel;
}

public WebElement verifyEnabled_RO0180EndLabel(Properties properties) throws Exception {
try{
RO0180EndLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0180EndLabel.isEnabled()) {
throw new Exception("RO0180EndLabel is not Enabled");
}
return RO0180EndLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0180EndLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0180EndLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0180EndLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0180EndLabel).perform();
RO0180EndLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0180EndList(String attributeName, String expectedValue){
if(RO0180EndList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0180EndList(WebDriver driver, Properties properties){
if (getElement_RO0180EndList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0180EndList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0180EndList(driver, properties)==null) return null;
}
RO0180EndList.isDisplayed();
return RO0180EndList;
}

public WebElement verifyEnabled_RO0180EndList(Properties properties) throws Exception {
try{
RO0180EndList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0180EndList.isEnabled()) {
throw new Exception("RO0180EndList is not Enabled");
}
return RO0180EndList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0180EndList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0180EndList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0180EndList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0180EndList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0180EndList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0180EndList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0180ReportUOMLabel(Properties properties){
RO0180ReportUOMLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0180ReportUOMLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0180ReportUOMLabel).click(RO0180ReportUOMLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0180ReportUOMLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0180ReportUOMLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0180ReportUOMLabel(){
return RO0180ReportUOMLabel.getText();
}

public void assertText_RO0180ReportUOMLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0180ReportUOMLabel.getText());
}

public boolean verifyText_RO0180ReportUOMLabel(String expectedValue){
if(RO0180ReportUOMLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0180ReportUOMLabel(String attributeName, String expectedValue){
if(RO0180ReportUOMLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0180ReportUOMLabel(WebDriver driver, Properties properties){
if (getElement_RO0180ReportUOMLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0180ReportUOMLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0180ReportUOMLabel(driver, properties)==null) return null;
}
RO0180ReportUOMLabel.isDisplayed();
return RO0180ReportUOMLabel;
}

public WebElement verifyEnabled_RO0180ReportUOMLabel(Properties properties) throws Exception {
try{
RO0180ReportUOMLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0180ReportUOMLabel.isEnabled()) {
throw new Exception("RO0180ReportUOMLabel is not Enabled");
}
return RO0180ReportUOMLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0180ReportUOMLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0180ReportUOMLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0180ReportUOMLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0180ReportUOMLabel).perform();
RO0180ReportUOMLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0180ReportUOMList(String attributeName, String expectedValue){
if(RO0180ReportUOMList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0180ReportUOMList(WebDriver driver, Properties properties){
if (getElement_RO0180ReportUOMList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0180ReportUOMList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0180ReportUOMList(driver, properties)==null) return null;
}
RO0180ReportUOMList.isDisplayed();
return RO0180ReportUOMList;
}

public WebElement verifyEnabled_RO0180ReportUOMList(Properties properties) throws Exception {
try{
RO0180ReportUOMList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0180ReportUOMList.isEnabled()) {
throw new Exception("RO0180ReportUOMList is not Enabled");
}
return RO0180ReportUOMList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0180ReportUOMList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0180ReportUOMList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0180ReportUOMList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0180ReportUOMList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0180ReportUOMList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0180ReportUOMList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0180CatalogueCategoryLabel(Properties properties){
RO0180CatalogueCategoryLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0180CatalogueCategoryLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0180CatalogueCategoryLabel).click(RO0180CatalogueCategoryLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0180CatalogueCategoryLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0180CatalogueCategoryLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0180CatalogueCategoryLabel(){
return RO0180CatalogueCategoryLabel.getText();
}

public void assertText_RO0180CatalogueCategoryLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0180CatalogueCategoryLabel.getText());
}

public boolean verifyText_RO0180CatalogueCategoryLabel(String expectedValue){
if(RO0180CatalogueCategoryLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0180CatalogueCategoryLabel(String attributeName, String expectedValue){
if(RO0180CatalogueCategoryLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0180CatalogueCategoryLabel(WebDriver driver, Properties properties){
if (getElement_RO0180CatalogueCategoryLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0180CatalogueCategoryLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0180CatalogueCategoryLabel(driver, properties)==null) return null;
}
RO0180CatalogueCategoryLabel.isDisplayed();
return RO0180CatalogueCategoryLabel;
}

public WebElement verifyEnabled_RO0180CatalogueCategoryLabel(Properties properties) throws Exception {
try{
RO0180CatalogueCategoryLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0180CatalogueCategoryLabel.isEnabled()) {
throw new Exception("RO0180CatalogueCategoryLabel is not Enabled");
}
return RO0180CatalogueCategoryLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0180CatalogueCategoryLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0180CatalogueCategoryLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0180CatalogueCategoryLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0180CatalogueCategoryLabel).perform();
RO0180CatalogueCategoryLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0180CatalogueCategoryList(String attributeName, String expectedValue){
if(RO0180CatalogueCategoryList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0180CatalogueCategoryList(WebDriver driver, Properties properties){
if (getElement_RO0180CatalogueCategoryList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0180CatalogueCategoryList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0180CatalogueCategoryList(driver, properties)==null) return null;
}
RO0180CatalogueCategoryList.isDisplayed();
return RO0180CatalogueCategoryList;
}

public WebElement verifyEnabled_RO0180CatalogueCategoryList(Properties properties) throws Exception {
try{
RO0180CatalogueCategoryList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0180CatalogueCategoryList.isEnabled()) {
throw new Exception("RO0180CatalogueCategoryList is not Enabled");
}
return RO0180CatalogueCategoryList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0180CatalogueCategoryList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0180CatalogueCategoryList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0180CatalogueCategoryList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0180CatalogueCategoryList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0180CatalogueCategoryList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0180CatalogueCategoryList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0180AgentLabel(Properties properties){
RO0180AgentLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0180AgentLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0180AgentLabel).click(RO0180AgentLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0180AgentLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0180AgentLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0180AgentLabel(){
return RO0180AgentLabel.getText();
}

public void assertText_RO0180AgentLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0180AgentLabel.getText());
}

public boolean verifyText_RO0180AgentLabel(String expectedValue){
if(RO0180AgentLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0180AgentLabel(String attributeName, String expectedValue){
if(RO0180AgentLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0180AgentLabel(WebDriver driver, Properties properties){
if (getElement_RO0180AgentLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0180AgentLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0180AgentLabel(driver, properties)==null) return null;
}
RO0180AgentLabel.isDisplayed();
return RO0180AgentLabel;
}

public WebElement verifyEnabled_RO0180AgentLabel(Properties properties) throws Exception {
try{
RO0180AgentLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0180AgentLabel.isEnabled()) {
throw new Exception("RO0180AgentLabel is not Enabled");
}
return RO0180AgentLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0180AgentLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0180AgentLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0180AgentLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0180AgentLabel).perform();
RO0180AgentLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0180AgentList(String attributeName, String expectedValue){
if(RO0180AgentList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0180AgentList(WebDriver driver, Properties properties){
if (getElement_RO0180AgentList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0180AgentList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0180AgentList(driver, properties)==null) return null;
}
RO0180AgentList.isDisplayed();
return RO0180AgentList;
}

public WebElement verifyEnabled_RO0180AgentList(Properties properties) throws Exception {
try{
RO0180AgentList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0180AgentList.isEnabled()) {
throw new Exception("RO0180AgentList is not Enabled");
}
return RO0180AgentList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0180AgentList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0180AgentList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0180AgentList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0180AgentList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0180AgentList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0180AgentList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0180AvailableProductAlternateIDList(String attributeName, String expectedValue){
if(RO0180AvailableProductAlternateIDList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0180AvailableProductAlternateIDList(WebDriver driver, Properties properties){
if (getElement_RO0180AvailableProductAlternateIDList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0180AvailableProductAlternateIDList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0180AvailableProductAlternateIDList(driver, properties)==null) return null;
}
RO0180AvailableProductAlternateIDList.isDisplayed();
return RO0180AvailableProductAlternateIDList;
}

public WebElement verifyEnabled_RO0180AvailableProductAlternateIDList(Properties properties) throws Exception {
try{
RO0180AvailableProductAlternateIDList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0180AvailableProductAlternateIDList.isEnabled()) {
throw new Exception("RO0180AvailableProductAlternateIDList is not Enabled");
}
return RO0180AvailableProductAlternateIDList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0180AvailableProductAlternateIDList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0180AvailableProductAlternateIDList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0180AvailableProductAlternateIDList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0180AvailableProductAlternateIDList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0180AvailableProductAlternateIDList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0180AvailableProductAlternateIDList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0180SelectedProductAlternateIDList(String attributeName, String expectedValue){
if(RO0180SelectedProductAlternateIDList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0180SelectedProductAlternateIDList(WebDriver driver, Properties properties){
if (getElement_RO0180SelectedProductAlternateIDList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0180SelectedProductAlternateIDList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0180SelectedProductAlternateIDList(driver, properties)==null) return null;
}
RO0180SelectedProductAlternateIDList.isDisplayed();
return RO0180SelectedProductAlternateIDList;
}

public WebElement verifyEnabled_RO0180SelectedProductAlternateIDList(Properties properties) throws Exception {
try{
RO0180SelectedProductAlternateIDList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0180SelectedProductAlternateIDList.isEnabled()) {
throw new Exception("RO0180SelectedProductAlternateIDList is not Enabled");
}
return RO0180SelectedProductAlternateIDList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0180SelectedProductAlternateIDList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0180SelectedProductAlternateIDList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0180SelectedProductAlternateIDList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0180SelectedProductAlternateIDList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0180SelectedProductAlternateIDList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0180SelectedProductAlternateIDList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0180SelecteAllProductAlternateIDButton(Properties properties){
RO0180SelecteAllProductAlternateIDButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0180SelecteAllProductAlternateIDButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0180SelecteAllProductAlternateIDButton).click(RO0180SelecteAllProductAlternateIDButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0180SelecteAllProductAlternateIDButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0180SelecteAllProductAlternateIDButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0180SelecteAllProductAlternateIDButton(String attributeName, String expectedValue){
if(RO0180SelecteAllProductAlternateIDButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0180SelecteAllProductAlternateIDButton(WebDriver driver, Properties properties){
if (getElement_RO0180SelecteAllProductAlternateIDButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0180SelecteAllProductAlternateIDButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0180SelecteAllProductAlternateIDButton(driver, properties)==null) return null;
}
RO0180SelecteAllProductAlternateIDButton.isDisplayed();
return RO0180SelecteAllProductAlternateIDButton;
}

public WebElement verifyEnabled_RO0180SelecteAllProductAlternateIDButton(Properties properties) throws Exception {
try{
RO0180SelecteAllProductAlternateIDButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0180SelecteAllProductAlternateIDButton.isEnabled()) {
throw new Exception("RO0180SelecteAllProductAlternateIDButton is not Enabled");
}
return RO0180SelecteAllProductAlternateIDButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0180SelecteAllProductAlternateIDButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0180SelecteAllProductAlternateIDButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RO0190ReportLabel(Properties properties){
RO0190ReportLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0190ReportLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0190ReportLabel).click(RO0190ReportLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0190ReportLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0190ReportLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0190ReportLabel(){
return RO0190ReportLabel.getText();
}

public void assertText_RO0190ReportLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0190ReportLabel.getText());
}

public boolean verifyText_RO0190ReportLabel(String expectedValue){
if(RO0190ReportLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0190ReportLabel(String attributeName, String expectedValue){
if(RO0190ReportLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0190ReportLabel(WebDriver driver, Properties properties){
if (getElement_RO0190ReportLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0190ReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0190ReportLabel(driver, properties)==null) return null;
}
RO0190ReportLabel.isDisplayed();
return RO0190ReportLabel;
}

public WebElement verifyEnabled_RO0190ReportLabel(Properties properties) throws Exception {
try{
RO0190ReportLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0190ReportLabel.isEnabled()) {
throw new Exception("RO0190ReportLabel is not Enabled");
}
return RO0190ReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0190ReportLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0190ReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0190ReportLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0190ReportLabel).perform();
RO0190ReportLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0190ReportOutputPDFRadioButton(String attributeName, String expectedValue){
if(RO0190ReportOutputPDFRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0190ReportOutputPDFRadioButton(WebDriver driver, Properties properties){
if (getElement_RO0190ReportOutputPDFRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0190ReportOutputPDFRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0190ReportOutputPDFRadioButton(driver, properties)==null) return null;
}
RO0190ReportOutputPDFRadioButton.isDisplayed();
return RO0190ReportOutputPDFRadioButton;
}

public WebElement verifyEnabled_RO0190ReportOutputPDFRadioButton(Properties properties) throws Exception {
try{
RO0190ReportOutputPDFRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0190ReportOutputPDFRadioButton.isEnabled()) {
throw new Exception("RO0190ReportOutputPDFRadioButton is not Enabled");
}
return RO0190ReportOutputPDFRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0190ReportOutputPDFRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0190ReportOutputPDFRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0190ReportOutputPDFRadioButton(Properties properties){
if(!RO0190ReportOutputPDFRadioButton.isSelected()){
RO0190ReportOutputPDFRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0190ReportOutputPDFRadioButton(){
return RO0190ReportOutputPDFRadioButton.isSelected();
}

public boolean verifyAttribute_RO0190AvailableCatalogueCategoryList(String attributeName, String expectedValue){
if(RO0190AvailableCatalogueCategoryList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0190AvailableCatalogueCategoryList(WebDriver driver, Properties properties){
if (getElement_RO0190AvailableCatalogueCategoryList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0190AvailableCatalogueCategoryList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0190AvailableCatalogueCategoryList(driver, properties)==null) return null;
}
RO0190AvailableCatalogueCategoryList.isDisplayed();
return RO0190AvailableCatalogueCategoryList;
}

public WebElement verifyEnabled_RO0190AvailableCatalogueCategoryList(Properties properties) throws Exception {
try{
RO0190AvailableCatalogueCategoryList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0190AvailableCatalogueCategoryList.isEnabled()) {
throw new Exception("RO0190AvailableCatalogueCategoryList is not Enabled");
}
return RO0190AvailableCatalogueCategoryList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0190AvailableCatalogueCategoryList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0190AvailableCatalogueCategoryList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0190AvailableCatalogueCategoryList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0190AvailableCatalogueCategoryList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0190AvailableCatalogueCategoryList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0190AvailableCatalogueCategoryList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0190SelectedCatalogueCategoryList(String attributeName, String expectedValue){
if(RO0190SelectedCatalogueCategoryList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0190SelectedCatalogueCategoryList(WebDriver driver, Properties properties){
if (getElement_RO0190SelectedCatalogueCategoryList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0190SelectedCatalogueCategoryList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0190SelectedCatalogueCategoryList(driver, properties)==null) return null;
}
RO0190SelectedCatalogueCategoryList.isDisplayed();
return RO0190SelectedCatalogueCategoryList;
}

public WebElement verifyEnabled_RO0190SelectedCatalogueCategoryList(Properties properties) throws Exception {
try{
RO0190SelectedCatalogueCategoryList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0190SelectedCatalogueCategoryList.isEnabled()) {
throw new Exception("RO0190SelectedCatalogueCategoryList is not Enabled");
}
return RO0190SelectedCatalogueCategoryList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0190SelectedCatalogueCategoryList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0190SelectedCatalogueCategoryList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0190SelectedCatalogueCategoryList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0190SelectedCatalogueCategoryList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0190SelectedCatalogueCategoryList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0190SelectedCatalogueCategoryList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0190SelecteAllCatalogueCategoryButton(Properties properties){
RO0190SelecteAllCatalogueCategoryButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0190SelecteAllCatalogueCategoryButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0190SelecteAllCatalogueCategoryButton).click(RO0190SelecteAllCatalogueCategoryButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0190SelecteAllCatalogueCategoryButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0190SelecteAllCatalogueCategoryButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0190SelecteAllCatalogueCategoryButton(String attributeName, String expectedValue){
if(RO0190SelecteAllCatalogueCategoryButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0190SelecteAllCatalogueCategoryButton(WebDriver driver, Properties properties){
if (getElement_RO0190SelecteAllCatalogueCategoryButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0190SelecteAllCatalogueCategoryButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0190SelecteAllCatalogueCategoryButton(driver, properties)==null) return null;
}
RO0190SelecteAllCatalogueCategoryButton.isDisplayed();
return RO0190SelecteAllCatalogueCategoryButton;
}

public WebElement verifyEnabled_RO0190SelecteAllCatalogueCategoryButton(Properties properties) throws Exception {
try{
RO0190SelecteAllCatalogueCategoryButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0190SelecteAllCatalogueCategoryButton.isEnabled()) {
throw new Exception("RO0190SelecteAllCatalogueCategoryButton is not Enabled");
}
return RO0190SelecteAllCatalogueCategoryButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0190SelecteAllCatalogueCategoryButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0190SelecteAllCatalogueCategoryButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_RO0190AvailableProductAlternateIDList(String attributeName, String expectedValue){
if(RO0190AvailableProductAlternateIDList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0190AvailableProductAlternateIDList(WebDriver driver, Properties properties){
if (getElement_RO0190AvailableProductAlternateIDList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0190AvailableProductAlternateIDList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0190AvailableProductAlternateIDList(driver, properties)==null) return null;
}
RO0190AvailableProductAlternateIDList.isDisplayed();
return RO0190AvailableProductAlternateIDList;
}

public WebElement verifyEnabled_RO0190AvailableProductAlternateIDList(Properties properties) throws Exception {
try{
RO0190AvailableProductAlternateIDList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0190AvailableProductAlternateIDList.isEnabled()) {
throw new Exception("RO0190AvailableProductAlternateIDList is not Enabled");
}
return RO0190AvailableProductAlternateIDList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0190AvailableProductAlternateIDList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0190AvailableProductAlternateIDList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0190AvailableProductAlternateIDList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0190AvailableProductAlternateIDList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0190AvailableProductAlternateIDList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0190AvailableProductAlternateIDList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0190SelectedProductAlternateIDList(String attributeName, String expectedValue){
if(RO0190SelectedProductAlternateIDList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0190SelectedProductAlternateIDList(WebDriver driver, Properties properties){
if (getElement_RO0190SelectedProductAlternateIDList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0190SelectedProductAlternateIDList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0190SelectedProductAlternateIDList(driver, properties)==null) return null;
}
RO0190SelectedProductAlternateIDList.isDisplayed();
return RO0190SelectedProductAlternateIDList;
}

public WebElement verifyEnabled_RO0190SelectedProductAlternateIDList(Properties properties) throws Exception {
try{
RO0190SelectedProductAlternateIDList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0190SelectedProductAlternateIDList.isEnabled()) {
throw new Exception("RO0190SelectedProductAlternateIDList is not Enabled");
}
return RO0190SelectedProductAlternateIDList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0190SelectedProductAlternateIDList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0190SelectedProductAlternateIDList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0190SelectedProductAlternateIDList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0190SelectedProductAlternateIDList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0190SelectedProductAlternateIDList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0190SelectedProductAlternateIDList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0190SelecteAllProductAlternateIDButton(Properties properties){
RO0190SelecteAllProductAlternateIDButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0190SelecteAllProductAlternateIDButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0190SelecteAllProductAlternateIDButton).click(RO0190SelecteAllProductAlternateIDButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0190SelecteAllProductAlternateIDButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0190SelecteAllProductAlternateIDButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0190SelecteAllProductAlternateIDButton(String attributeName, String expectedValue){
if(RO0190SelecteAllProductAlternateIDButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0190SelecteAllProductAlternateIDButton(WebDriver driver, Properties properties){
if (getElement_RO0190SelecteAllProductAlternateIDButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0190SelecteAllProductAlternateIDButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0190SelecteAllProductAlternateIDButton(driver, properties)==null) return null;
}
RO0190SelecteAllProductAlternateIDButton.isDisplayed();
return RO0190SelecteAllProductAlternateIDButton;
}

public WebElement verifyEnabled_RO0190SelecteAllProductAlternateIDButton(Properties properties) throws Exception {
try{
RO0190SelecteAllProductAlternateIDButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0190SelecteAllProductAlternateIDButton.isEnabled()) {
throw new Exception("RO0190SelecteAllProductAlternateIDButton is not Enabled");
}
return RO0190SelecteAllProductAlternateIDButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0190SelecteAllProductAlternateIDButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0190SelecteAllProductAlternateIDButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RO0190HPTypeLabel(Properties properties){
RO0190HPTypeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0190HPTypeLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0190HPTypeLabel).click(RO0190HPTypeLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0190HPTypeLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0190HPTypeLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0190HPTypeLabel(){
return RO0190HPTypeLabel.getText();
}

public void assertText_RO0190HPTypeLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0190HPTypeLabel.getText());
}

public boolean verifyText_RO0190HPTypeLabel(String expectedValue){
if(RO0190HPTypeLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0190HPTypeLabel(String attributeName, String expectedValue){
if(RO0190HPTypeLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0190HPTypeLabel(WebDriver driver, Properties properties){
if (getElement_RO0190HPTypeLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0190HPTypeLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0190HPTypeLabel(driver, properties)==null) return null;
}
RO0190HPTypeLabel.isDisplayed();
return RO0190HPTypeLabel;
}

public WebElement verifyEnabled_RO0190HPTypeLabel(Properties properties) throws Exception {
try{
RO0190HPTypeLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0190HPTypeLabel.isEnabled()) {
throw new Exception("RO0190HPTypeLabel is not Enabled");
}
return RO0190HPTypeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0190HPTypeLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0190HPTypeLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0190HPTypeLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0190HPTypeLabel).perform();
RO0190HPTypeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0190HPTypeList(String attributeName, String expectedValue){
if(RO0190HPTypeList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0190HPTypeList(WebDriver driver, Properties properties){
if (getElement_RO0190HPTypeList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0190HPTypeList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0190HPTypeList(driver, properties)==null) return null;
}
RO0190HPTypeList.isDisplayed();
return RO0190HPTypeList;
}

public WebElement verifyEnabled_RO0190HPTypeList(Properties properties) throws Exception {
try{
RO0190HPTypeList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0190HPTypeList.isEnabled()) {
throw new Exception("RO0190HPTypeList is not Enabled");
}
return RO0190HPTypeList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0190HPTypeList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0190HPTypeList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0190HPTypeList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0190HPTypeList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0190HPTypeList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0190HPTypeList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0190HPCodeNameLabel(Properties properties){
RO0190HPCodeNameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0190HPCodeNameLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0190HPCodeNameLabel).click(RO0190HPCodeNameLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0190HPCodeNameLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0190HPCodeNameLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0190HPCodeNameLabel(){
return RO0190HPCodeNameLabel.getText();
}

public void assertText_RO0190HPCodeNameLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0190HPCodeNameLabel.getText());
}

public boolean verifyText_RO0190HPCodeNameLabel(String expectedValue){
if(RO0190HPCodeNameLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0190HPCodeNameLabel(String attributeName, String expectedValue){
if(RO0190HPCodeNameLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0190HPCodeNameLabel(WebDriver driver, Properties properties){
if (getElement_RO0190HPCodeNameLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0190HPCodeNameLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0190HPCodeNameLabel(driver, properties)==null) return null;
}
RO0190HPCodeNameLabel.isDisplayed();
return RO0190HPCodeNameLabel;
}

public WebElement verifyEnabled_RO0190HPCodeNameLabel(Properties properties) throws Exception {
try{
RO0190HPCodeNameLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0190HPCodeNameLabel.isEnabled()) {
throw new Exception("RO0190HPCodeNameLabel is not Enabled");
}
return RO0190HPCodeNameLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0190HPCodeNameLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0190HPCodeNameLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0190HPCodeNameLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0190HPCodeNameLabel).perform();
RO0190HPCodeNameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0190HPCodeNameList(String attributeName, String expectedValue){
if(RO0190HPCodeNameList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0190HPCodeNameList(WebDriver driver, Properties properties){
if (getElement_RO0190HPCodeNameList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0190HPCodeNameList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0190HPCodeNameList(driver, properties)==null) return null;
}
RO0190HPCodeNameList.isDisplayed();
return RO0190HPCodeNameList;
}

public WebElement verifyEnabled_RO0190HPCodeNameList(Properties properties) throws Exception {
try{
RO0190HPCodeNameList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0190HPCodeNameList.isEnabled()) {
throw new Exception("RO0190HPCodeNameList is not Enabled");
}
return RO0190HPCodeNameList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0190HPCodeNameList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0190HPCodeNameList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0190HPCodeNameList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0190HPCodeNameList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0190HPCodeNameList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0190HPCodeNameList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0200ReportLabel(Properties properties){
RO0200ReportLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0200ReportLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0200ReportLabel).click(RO0200ReportLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0200ReportLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0200ReportLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0200ReportLabel(){
return RO0200ReportLabel.getText();
}

public void assertText_RO0200ReportLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0200ReportLabel.getText());
}

public boolean verifyText_RO0200ReportLabel(String expectedValue){
if(RO0200ReportLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0200ReportLabel(String attributeName, String expectedValue){
if(RO0200ReportLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0200ReportLabel(WebDriver driver, Properties properties){
if (getElement_RO0200ReportLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0200ReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0200ReportLabel(driver, properties)==null) return null;
}
RO0200ReportLabel.isDisplayed();
return RO0200ReportLabel;
}

public WebElement verifyEnabled_RO0200ReportLabel(Properties properties) throws Exception {
try{
RO0200ReportLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0200ReportLabel.isEnabled()) {
throw new Exception("RO0200ReportLabel is not Enabled");
}
return RO0200ReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0200ReportLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0200ReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0200ReportLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0200ReportLabel).perform();
RO0200ReportLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0200ReportOutputExcelRadioButton(String attributeName, String expectedValue){
if(RO0200ReportOutputExcelRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0200ReportOutputExcelRadioButton(WebDriver driver, Properties properties){
if (getElement_RO0200ReportOutputExcelRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0200ReportOutputExcelRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0200ReportOutputExcelRadioButton(driver, properties)==null) return null;
}
RO0200ReportOutputExcelRadioButton.isDisplayed();
return RO0200ReportOutputExcelRadioButton;
}

public WebElement verifyEnabled_RO0200ReportOutputExcelRadioButton(Properties properties) throws Exception {
try{
RO0200ReportOutputExcelRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0200ReportOutputExcelRadioButton.isEnabled()) {
throw new Exception("RO0200ReportOutputExcelRadioButton is not Enabled");
}
return RO0200ReportOutputExcelRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0200ReportOutputExcelRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0200ReportOutputExcelRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0200ReportOutputExcelRadioButton(Properties properties){
if(!RO0200ReportOutputExcelRadioButton.isSelected()){
RO0200ReportOutputExcelRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0200ReportOutputExcelRadioButton(){
return RO0200ReportOutputExcelRadioButton.isSelected();
}

public void click_RO0200ReplenishmentSourceLabel(Properties properties){
RO0200ReplenishmentSourceLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0200ReplenishmentSourceLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0200ReplenishmentSourceLabel).click(RO0200ReplenishmentSourceLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0200ReplenishmentSourceLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0200ReplenishmentSourceLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0200ReplenishmentSourceLabel(){
return RO0200ReplenishmentSourceLabel.getText();
}

public void assertText_RO0200ReplenishmentSourceLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0200ReplenishmentSourceLabel.getText());
}

public boolean verifyText_RO0200ReplenishmentSourceLabel(String expectedValue){
if(RO0200ReplenishmentSourceLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0200ReplenishmentSourceLabel(String attributeName, String expectedValue){
if(RO0200ReplenishmentSourceLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0200ReplenishmentSourceLabel(WebDriver driver, Properties properties){
if (getElement_RO0200ReplenishmentSourceLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0200ReplenishmentSourceLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0200ReplenishmentSourceLabel(driver, properties)==null) return null;
}
RO0200ReplenishmentSourceLabel.isDisplayed();
return RO0200ReplenishmentSourceLabel;
}

public WebElement verifyEnabled_RO0200ReplenishmentSourceLabel(Properties properties) throws Exception {
try{
RO0200ReplenishmentSourceLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0200ReplenishmentSourceLabel.isEnabled()) {
throw new Exception("RO0200ReplenishmentSourceLabel is not Enabled");
}
return RO0200ReplenishmentSourceLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0200ReplenishmentSourceLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0200ReplenishmentSourceLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0200ReplenishmentSourceLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0200ReplenishmentSourceLabel).perform();
RO0200ReplenishmentSourceLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0200ReplenishmentSourceList(String attributeName, String expectedValue){
if(RO0200ReplenishmentSourceList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0200ReplenishmentSourceList(WebDriver driver, Properties properties){
if (getElement_RO0200ReplenishmentSourceList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0200ReplenishmentSourceList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0200ReplenishmentSourceList(driver, properties)==null) return null;
}
RO0200ReplenishmentSourceList.isDisplayed();
return RO0200ReplenishmentSourceList;
}

public WebElement verifyEnabled_RO0200ReplenishmentSourceList(Properties properties) throws Exception {
try{
RO0200ReplenishmentSourceList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0200ReplenishmentSourceList.isEnabled()) {
throw new Exception("RO0200ReplenishmentSourceList is not Enabled");
}
return RO0200ReplenishmentSourceList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0200ReplenishmentSourceList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0200ReplenishmentSourceList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0200ReplenishmentSourceList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0200ReplenishmentSourceList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0200ReplenishmentSourceList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0200ReplenishmentSourceList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0200OSStatusLabel(Properties properties){
RO0200OSStatusLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0200OSStatusLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0200OSStatusLabel).click(RO0200OSStatusLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0200OSStatusLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0200OSStatusLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0200OSStatusLabel(){
return RO0200OSStatusLabel.getText();
}

public void assertText_RO0200OSStatusLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0200OSStatusLabel.getText());
}

public boolean verifyText_RO0200OSStatusLabel(String expectedValue){
if(RO0200OSStatusLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0200OSStatusLabel(String attributeName, String expectedValue){
if(RO0200OSStatusLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0200OSStatusLabel(WebDriver driver, Properties properties){
if (getElement_RO0200OSStatusLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0200OSStatusLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0200OSStatusLabel(driver, properties)==null) return null;
}
RO0200OSStatusLabel.isDisplayed();
return RO0200OSStatusLabel;
}

public WebElement verifyEnabled_RO0200OSStatusLabel(Properties properties) throws Exception {
try{
RO0200OSStatusLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0200OSStatusLabel.isEnabled()) {
throw new Exception("RO0200OSStatusLabel is not Enabled");
}
return RO0200OSStatusLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0200OSStatusLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0200OSStatusLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0200OSStatusLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0200OSStatusLabel).perform();
RO0200OSStatusLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0200OSStatusList(String attributeName, String expectedValue){
if(RO0200OSStatusList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0200OSStatusList(WebDriver driver, Properties properties){
if (getElement_RO0200OSStatusList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0200OSStatusList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0200OSStatusList(driver, properties)==null) return null;
}
RO0200OSStatusList.isDisplayed();
return RO0200OSStatusList;
}

public WebElement verifyEnabled_RO0200OSStatusList(Properties properties) throws Exception {
try{
RO0200OSStatusList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0200OSStatusList.isEnabled()) {
throw new Exception("RO0200OSStatusList is not Enabled");
}
return RO0200OSStatusList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0200OSStatusList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0200OSStatusList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0200OSStatusList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0200OSStatusList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0200OSStatusList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0200OSStatusList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0200AvailableOSList(String attributeName, String expectedValue){
if(RO0200AvailableOSList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0200AvailableOSList(WebDriver driver, Properties properties){
if (getElement_RO0200AvailableOSList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0200AvailableOSList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0200AvailableOSList(driver, properties)==null) return null;
}
RO0200AvailableOSList.isDisplayed();
return RO0200AvailableOSList;
}

public WebElement verifyEnabled_RO0200AvailableOSList(Properties properties) throws Exception {
try{
RO0200AvailableOSList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0200AvailableOSList.isEnabled()) {
throw new Exception("RO0200AvailableOSList is not Enabled");
}
return RO0200AvailableOSList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0200AvailableOSList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0200AvailableOSList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0200AvailableOSList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0200AvailableOSList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0200AvailableOSList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0200AvailableOSList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0200SelectedOSList(String attributeName, String expectedValue){
if(RO0200SelectedOSList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0200SelectedOSList(WebDriver driver, Properties properties){
if (getElement_RO0200SelectedOSList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0200SelectedOSList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0200SelectedOSList(driver, properties)==null) return null;
}
RO0200SelectedOSList.isDisplayed();
return RO0200SelectedOSList;
}

public WebElement verifyEnabled_RO0200SelectedOSList(Properties properties) throws Exception {
try{
RO0200SelectedOSList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0200SelectedOSList.isEnabled()) {
throw new Exception("RO0200SelectedOSList is not Enabled");
}
return RO0200SelectedOSList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0200SelectedOSList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0200SelectedOSList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0200SelectedOSList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0200SelectedOSList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0200SelectedOSList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0200SelectedOSList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0200SelecteAllOSButton(Properties properties){
RO0200SelecteAllOSButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0200SelecteAllOSButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0200SelecteAllOSButton).click(RO0200SelecteAllOSButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0200SelecteAllOSButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0200SelecteAllOSButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0200SelecteAllOSButton(String attributeName, String expectedValue){
if(RO0200SelecteAllOSButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0200SelecteAllOSButton(WebDriver driver, Properties properties){
if (getElement_RO0200SelecteAllOSButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0200SelecteAllOSButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0200SelecteAllOSButton(driver, properties)==null) return null;
}
RO0200SelecteAllOSButton.isDisplayed();
return RO0200SelecteAllOSButton;
}

public WebElement verifyEnabled_RO0200SelecteAllOSButton(Properties properties) throws Exception {
try{
RO0200SelecteAllOSButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0200SelecteAllOSButton.isEnabled()) {
throw new Exception("RO0200SelecteAllOSButton is not Enabled");
}
return RO0200SelecteAllOSButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0200SelecteAllOSButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0200SelecteAllOSButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RO0210ReportLabel(Properties properties){
RO0210ReportLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0210ReportLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0210ReportLabel).click(RO0210ReportLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0210ReportLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0210ReportLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0210ReportLabel(){
return RO0210ReportLabel.getText();
}

public void assertText_RO0210ReportLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0210ReportLabel.getText());
}

public boolean verifyText_RO0210ReportLabel(String expectedValue){
if(RO0210ReportLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0210ReportLabel(String attributeName, String expectedValue){
if(RO0210ReportLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0210ReportLabel(WebDriver driver, Properties properties){
if (getElement_RO0210ReportLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0210ReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0210ReportLabel(driver, properties)==null) return null;
}
RO0210ReportLabel.isDisplayed();
return RO0210ReportLabel;
}

public WebElement verifyEnabled_RO0210ReportLabel(Properties properties) throws Exception {
try{
RO0210ReportLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0210ReportLabel.isEnabled()) {
throw new Exception("RO0210ReportLabel is not Enabled");
}
return RO0210ReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0210ReportLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0210ReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0210ReportLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0210ReportLabel).perform();
RO0210ReportLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0210ReportOutputPDFRadioButton(String attributeName, String expectedValue){
if(RO0210ReportOutputPDFRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0210ReportOutputPDFRadioButton(WebDriver driver, Properties properties){
if (getElement_RO0210ReportOutputPDFRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0210ReportOutputPDFRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0210ReportOutputPDFRadioButton(driver, properties)==null) return null;
}
RO0210ReportOutputPDFRadioButton.isDisplayed();
return RO0210ReportOutputPDFRadioButton;
}

public WebElement verifyEnabled_RO0210ReportOutputPDFRadioButton(Properties properties) throws Exception {
try{
RO0210ReportOutputPDFRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0210ReportOutputPDFRadioButton.isEnabled()) {
throw new Exception("RO0210ReportOutputPDFRadioButton is not Enabled");
}
return RO0210ReportOutputPDFRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0210ReportOutputPDFRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0210ReportOutputPDFRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0210ReportOutputPDFRadioButton(Properties properties){
if(!RO0210ReportOutputPDFRadioButton.isSelected()){
RO0210ReportOutputPDFRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0210ReportOutputPDFRadioButton(){
return RO0210ReportOutputPDFRadioButton.isSelected();
}

public boolean verifyAttribute_RO0210ReportOutputExcelRadioButton(String attributeName, String expectedValue){
if(RO0210ReportOutputExcelRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0210ReportOutputExcelRadioButton(WebDriver driver, Properties properties){
if (getElement_RO0210ReportOutputExcelRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0210ReportOutputExcelRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0210ReportOutputExcelRadioButton(driver, properties)==null) return null;
}
RO0210ReportOutputExcelRadioButton.isDisplayed();
return RO0210ReportOutputExcelRadioButton;
}

public WebElement verifyEnabled_RO0210ReportOutputExcelRadioButton(Properties properties) throws Exception {
try{
RO0210ReportOutputExcelRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0210ReportOutputExcelRadioButton.isEnabled()) {
throw new Exception("RO0210ReportOutputExcelRadioButton is not Enabled");
}
return RO0210ReportOutputExcelRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0210ReportOutputExcelRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0210ReportOutputExcelRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0210ReportOutputExcelRadioButton(Properties properties){
if(!RO0210ReportOutputExcelRadioButton.isSelected()){
RO0210ReportOutputExcelRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0210ReportOutputExcelRadioButton(){
return RO0210ReportOutputExcelRadioButton.isSelected();
}

public void click_RO0210CatalogueCategoryLabel(Properties properties){
RO0210CatalogueCategoryLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0210CatalogueCategoryLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0210CatalogueCategoryLabel).click(RO0210CatalogueCategoryLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0210CatalogueCategoryLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0210CatalogueCategoryLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0210CatalogueCategoryLabel(){
return RO0210CatalogueCategoryLabel.getText();
}

public void assertText_RO0210CatalogueCategoryLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0210CatalogueCategoryLabel.getText());
}

public boolean verifyText_RO0210CatalogueCategoryLabel(String expectedValue){
if(RO0210CatalogueCategoryLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0210CatalogueCategoryLabel(String attributeName, String expectedValue){
if(RO0210CatalogueCategoryLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0210CatalogueCategoryLabel(WebDriver driver, Properties properties){
if (getElement_RO0210CatalogueCategoryLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0210CatalogueCategoryLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0210CatalogueCategoryLabel(driver, properties)==null) return null;
}
RO0210CatalogueCategoryLabel.isDisplayed();
return RO0210CatalogueCategoryLabel;
}

public WebElement verifyEnabled_RO0210CatalogueCategoryLabel(Properties properties) throws Exception {
try{
RO0210CatalogueCategoryLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0210CatalogueCategoryLabel.isEnabled()) {
throw new Exception("RO0210CatalogueCategoryLabel is not Enabled");
}
return RO0210CatalogueCategoryLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0210CatalogueCategoryLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0210CatalogueCategoryLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0210CatalogueCategoryLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0210CatalogueCategoryLabel).perform();
RO0210CatalogueCategoryLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0210CatalogueCategoryList(String attributeName, String expectedValue){
if(RO0210CatalogueCategoryList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0210CatalogueCategoryList(WebDriver driver, Properties properties){
if (getElement_RO0210CatalogueCategoryList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0210CatalogueCategoryList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0210CatalogueCategoryList(driver, properties)==null) return null;
}
RO0210CatalogueCategoryList.isDisplayed();
return RO0210CatalogueCategoryList;
}

public WebElement verifyEnabled_RO0210CatalogueCategoryList(Properties properties) throws Exception {
try{
RO0210CatalogueCategoryList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0210CatalogueCategoryList.isEnabled()) {
throw new Exception("RO0210CatalogueCategoryList is not Enabled");
}
return RO0210CatalogueCategoryList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0210CatalogueCategoryList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0210CatalogueCategoryList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0210CatalogueCategoryList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0210CatalogueCategoryList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0210CatalogueCategoryList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0210CatalogueCategoryList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0210ProductAlternateIDLabel(Properties properties){
RO0210ProductAlternateIDLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0210ProductAlternateIDLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0210ProductAlternateIDLabel).click(RO0210ProductAlternateIDLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0210ProductAlternateIDLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0210ProductAlternateIDLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0210ProductAlternateIDLabel(){
return RO0210ProductAlternateIDLabel.getText();
}

public void assertText_RO0210ProductAlternateIDLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0210ProductAlternateIDLabel.getText());
}

public boolean verifyText_RO0210ProductAlternateIDLabel(String expectedValue){
if(RO0210ProductAlternateIDLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0210ProductAlternateIDLabel(String attributeName, String expectedValue){
if(RO0210ProductAlternateIDLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0210ProductAlternateIDLabel(WebDriver driver, Properties properties){
if (getElement_RO0210ProductAlternateIDLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0210ProductAlternateIDLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0210ProductAlternateIDLabel(driver, properties)==null) return null;
}
RO0210ProductAlternateIDLabel.isDisplayed();
return RO0210ProductAlternateIDLabel;
}

public WebElement verifyEnabled_RO0210ProductAlternateIDLabel(Properties properties) throws Exception {
try{
RO0210ProductAlternateIDLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0210ProductAlternateIDLabel.isEnabled()) {
throw new Exception("RO0210ProductAlternateIDLabel is not Enabled");
}
return RO0210ProductAlternateIDLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0210ProductAlternateIDLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0210ProductAlternateIDLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0210ProductAlternateIDLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0210ProductAlternateIDLabel).perform();
RO0210ProductAlternateIDLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0210ProductAlternateIDList(String attributeName, String expectedValue){
if(RO0210ProductAlternateIDList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0210ProductAlternateIDList(WebDriver driver, Properties properties){
if (getElement_RO0210ProductAlternateIDList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0210ProductAlternateIDList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0210ProductAlternateIDList(driver, properties)==null) return null;
}
RO0210ProductAlternateIDList.isDisplayed();
return RO0210ProductAlternateIDList;
}

public WebElement verifyEnabled_RO0210ProductAlternateIDList(Properties properties) throws Exception {
try{
RO0210ProductAlternateIDList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0210ProductAlternateIDList.isEnabled()) {
throw new Exception("RO0210ProductAlternateIDList is not Enabled");
}
return RO0210ProductAlternateIDList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0210ProductAlternateIDList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0210ProductAlternateIDList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0210ProductAlternateIDList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0210ProductAlternateIDList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0210ProductAlternateIDList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0210ProductAlternateIDList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0210RecallLotNumberLabel(Properties properties){
RO0210RecallLotNumberLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0210RecallLotNumberLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0210RecallLotNumberLabel).click(RO0210RecallLotNumberLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0210RecallLotNumberLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0210RecallLotNumberLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0210RecallLotNumberLabel(){
return RO0210RecallLotNumberLabel.getText();
}

public void assertText_RO0210RecallLotNumberLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0210RecallLotNumberLabel.getText());
}

public boolean verifyText_RO0210RecallLotNumberLabel(String expectedValue){
if(RO0210RecallLotNumberLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0210RecallLotNumberLabel(String attributeName, String expectedValue){
if(RO0210RecallLotNumberLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0210RecallLotNumberLabel(WebDriver driver, Properties properties){
if (getElement_RO0210RecallLotNumberLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0210RecallLotNumberLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0210RecallLotNumberLabel(driver, properties)==null) return null;
}
RO0210RecallLotNumberLabel.isDisplayed();
return RO0210RecallLotNumberLabel;
}

public WebElement verifyEnabled_RO0210RecallLotNumberLabel(Properties properties) throws Exception {
try{
RO0210RecallLotNumberLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0210RecallLotNumberLabel.isEnabled()) {
throw new Exception("RO0210RecallLotNumberLabel is not Enabled");
}
return RO0210RecallLotNumberLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0210RecallLotNumberLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0210RecallLotNumberLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0210RecallLotNumberLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0210RecallLotNumberLabel).perform();
RO0210RecallLotNumberLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0210RecallLotNumberList(String attributeName, String expectedValue){
if(RO0210RecallLotNumberList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0210RecallLotNumberList(WebDriver driver, Properties properties){
if (getElement_RO0210RecallLotNumberList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0210RecallLotNumberList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0210RecallLotNumberList(driver, properties)==null) return null;
}
RO0210RecallLotNumberList.isDisplayed();
return RO0210RecallLotNumberList;
}

public WebElement verifyEnabled_RO0210RecallLotNumberList(Properties properties) throws Exception {
try{
RO0210RecallLotNumberList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0210RecallLotNumberList.isEnabled()) {
throw new Exception("RO0210RecallLotNumberList is not Enabled");
}
return RO0210RecallLotNumberList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0210RecallLotNumberList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0210RecallLotNumberList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0210RecallLotNumberList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0210RecallLotNumberList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0210RecallLotNumberList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0210RecallLotNumberList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0210HoldingPointLabel(Properties properties){
RO0210HoldingPointLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0210HoldingPointLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0210HoldingPointLabel).click(RO0210HoldingPointLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0210HoldingPointLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0210HoldingPointLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0210HoldingPointLabel(){
return RO0210HoldingPointLabel.getText();
}

public void assertText_RO0210HoldingPointLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0210HoldingPointLabel.getText());
}

public boolean verifyText_RO0210HoldingPointLabel(String expectedValue){
if(RO0210HoldingPointLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0210HoldingPointLabel(String attributeName, String expectedValue){
if(RO0210HoldingPointLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0210HoldingPointLabel(WebDriver driver, Properties properties){
if (getElement_RO0210HoldingPointLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0210HoldingPointLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0210HoldingPointLabel(driver, properties)==null) return null;
}
RO0210HoldingPointLabel.isDisplayed();
return RO0210HoldingPointLabel;
}

public WebElement verifyEnabled_RO0210HoldingPointLabel(Properties properties) throws Exception {
try{
RO0210HoldingPointLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0210HoldingPointLabel.isEnabled()) {
throw new Exception("RO0210HoldingPointLabel is not Enabled");
}
return RO0210HoldingPointLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0210HoldingPointLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0210HoldingPointLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0210HoldingPointLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0210HoldingPointLabel).perform();
RO0210HoldingPointLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0210HoldingPointList(String attributeName, String expectedValue){
if(RO0210HoldingPointList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0210HoldingPointList(WebDriver driver, Properties properties){
if (getElement_RO0210HoldingPointList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0210HoldingPointList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0210HoldingPointList(driver, properties)==null) return null;
}
RO0210HoldingPointList.isDisplayed();
return RO0210HoldingPointList;
}

public WebElement verifyEnabled_RO0210HoldingPointList(Properties properties) throws Exception {
try{
RO0210HoldingPointList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0210HoldingPointList.isEnabled()) {
throw new Exception("RO0210HoldingPointList is not Enabled");
}
return RO0210HoldingPointList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0210HoldingPointList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0210HoldingPointList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0210HoldingPointList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0210HoldingPointList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0210HoldingPointList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0210HoldingPointList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0219ReportLabel(Properties properties){
RO0219ReportLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0219ReportLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0219ReportLabel).click(RO0219ReportLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0219ReportLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0219ReportLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0219ReportLabel(){
return RO0219ReportLabel.getText();
}

public void assertText_RO0219ReportLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0219ReportLabel.getText());
}

public boolean verifyText_RO0219ReportLabel(String expectedValue){
if(RO0219ReportLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0219ReportLabel(String attributeName, String expectedValue){
if(RO0219ReportLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0219ReportLabel(WebDriver driver, Properties properties){
if (getElement_RO0219ReportLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0219ReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0219ReportLabel(driver, properties)==null) return null;
}
RO0219ReportLabel.isDisplayed();
return RO0219ReportLabel;
}

public WebElement verifyEnabled_RO0219ReportLabel(Properties properties) throws Exception {
try{
RO0219ReportLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0219ReportLabel.isEnabled()) {
throw new Exception("RO0219ReportLabel is not Enabled");
}
return RO0219ReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0219ReportLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0219ReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0219ReportLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0219ReportLabel).perform();
RO0219ReportLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0219ReportOutputPDFRadioButton(String attributeName, String expectedValue){
if(RO0219ReportOutputPDFRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0219ReportOutputPDFRadioButton(WebDriver driver, Properties properties){
if (getElement_RO0219ReportOutputPDFRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0219ReportOutputPDFRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0219ReportOutputPDFRadioButton(driver, properties)==null) return null;
}
RO0219ReportOutputPDFRadioButton.isDisplayed();
return RO0219ReportOutputPDFRadioButton;
}

public WebElement verifyEnabled_RO0219ReportOutputPDFRadioButton(Properties properties) throws Exception {
try{
RO0219ReportOutputPDFRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0219ReportOutputPDFRadioButton.isEnabled()) {
throw new Exception("RO0219ReportOutputPDFRadioButton is not Enabled");
}
return RO0219ReportOutputPDFRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0219ReportOutputPDFRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0219ReportOutputPDFRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0219ReportOutputPDFRadioButton(Properties properties){
if(!RO0219ReportOutputPDFRadioButton.isSelected()){
RO0219ReportOutputPDFRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0219ReportOutputPDFRadioButton(){
return RO0219ReportOutputPDFRadioButton.isSelected();
}

public void fill_RO0219StartDateTextBox(String expectedValue, long millis) throws Exception {
RO0219StartDateTextBox.clear();
if(expectedValue.trim().length()>0){
RO0219StartDateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO0219StartDateTextBox(Properties properties){
RO0219StartDateTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0219StartDateTextBox(Properties properties){
RO0219StartDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0219StartDateTextBox(){
return RO0219StartDateTextBox.getAttribute("value");
}

public void assertText_RO0219StartDateTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO0219StartDateTextBox.getText());
}

public boolean verifyText_RO0219StartDateTextBox(String expectedValue){
if(RO0219StartDateTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0219StartDateTextBox(String attributeName, String expectedValue){
if(RO0219StartDateTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0219StartDateTextBox(WebDriver driver, Properties properties){
if (getElement_RO0219StartDateTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0219StartDateTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0219StartDateTextBox(driver, properties)==null) return null;
}
RO0219StartDateTextBox.isDisplayed();
return RO0219StartDateTextBox;
}

public WebElement verifyEnabled_RO0219StartDateTextBox(Properties properties) throws Exception {
try{
RO0219StartDateTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0219StartDateTextBox.isEnabled()) {
throw new Exception("RO0219StartDateTextBox is not Enabled");
}
return RO0219StartDateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0219StartDateTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0219StartDateTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0219StartDateTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0219StartDateTextBox).perform();
RO0219StartDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RO0219EndDateTextBox(String expectedValue, long millis) throws Exception {
RO0219EndDateTextBox.clear();
if(expectedValue.trim().length()>0){
RO0219EndDateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO0219EndDateTextBox(Properties properties){
RO0219EndDateTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0219EndDateTextBox(Properties properties){
RO0219EndDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0219EndDateTextBox(){
return RO0219EndDateTextBox.getAttribute("value");
}

public void assertText_RO0219EndDateTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO0219EndDateTextBox.getText());
}

public boolean verifyText_RO0219EndDateTextBox(String expectedValue){
if(RO0219EndDateTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0219EndDateTextBox(String attributeName, String expectedValue){
if(RO0219EndDateTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0219EndDateTextBox(WebDriver driver, Properties properties){
if (getElement_RO0219EndDateTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0219EndDateTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0219EndDateTextBox(driver, properties)==null) return null;
}
RO0219EndDateTextBox.isDisplayed();
return RO0219EndDateTextBox;
}

public WebElement verifyEnabled_RO0219EndDateTextBox(Properties properties) throws Exception {
try{
RO0219EndDateTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0219EndDateTextBox.isEnabled()) {
throw new Exception("RO0219EndDateTextBox is not Enabled");
}
return RO0219EndDateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0219EndDateTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0219EndDateTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0219EndDateTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0219EndDateTextBox).perform();
RO0219EndDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0219HPCodeNameLabel(Properties properties){
RO0219HPCodeNameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0219HPCodeNameLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0219HPCodeNameLabel).click(RO0219HPCodeNameLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0219HPCodeNameLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0219HPCodeNameLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0219HPCodeNameLabel(){
return RO0219HPCodeNameLabel.getText();
}

public void assertText_RO0219HPCodeNameLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0219HPCodeNameLabel.getText());
}

public boolean verifyText_RO0219HPCodeNameLabel(String expectedValue){
if(RO0219HPCodeNameLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0219HPCodeNameLabel(String attributeName, String expectedValue){
if(RO0219HPCodeNameLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0219HPCodeNameLabel(WebDriver driver, Properties properties){
if (getElement_RO0219HPCodeNameLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0219HPCodeNameLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0219HPCodeNameLabel(driver, properties)==null) return null;
}
RO0219HPCodeNameLabel.isDisplayed();
return RO0219HPCodeNameLabel;
}

public WebElement verifyEnabled_RO0219HPCodeNameLabel(Properties properties) throws Exception {
try{
RO0219HPCodeNameLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0219HPCodeNameLabel.isEnabled()) {
throw new Exception("RO0219HPCodeNameLabel is not Enabled");
}
return RO0219HPCodeNameLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0219HPCodeNameLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0219HPCodeNameLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0219HPCodeNameLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0219HPCodeNameLabel).perform();
RO0219HPCodeNameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0219HPCodeNameList(String attributeName, String expectedValue){
if(RO0219HPCodeNameList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0219HPCodeNameList(WebDriver driver, Properties properties){
if (getElement_RO0219HPCodeNameList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0219HPCodeNameList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0219HPCodeNameList(driver, properties)==null) return null;
}
RO0219HPCodeNameList.isDisplayed();
return RO0219HPCodeNameList;
}

public WebElement verifyEnabled_RO0219HPCodeNameList(Properties properties) throws Exception {
try{
RO0219HPCodeNameList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0219HPCodeNameList.isEnabled()) {
throw new Exception("RO0219HPCodeNameList is not Enabled");
}
return RO0219HPCodeNameList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0219HPCodeNameList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0219HPCodeNameList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0219HPCodeNameList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0219HPCodeNameList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0219HPCodeNameList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0219HPCodeNameList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0230ReportLabel(Properties properties){
RO0230ReportLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0230ReportLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0230ReportLabel).click(RO0230ReportLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0230ReportLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0230ReportLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0230ReportLabel(){
return RO0230ReportLabel.getText();
}

public void assertText_RO0230ReportLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0230ReportLabel.getText());
}

public boolean verifyText_RO0230ReportLabel(String expectedValue){
if(RO0230ReportLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0230ReportLabel(String attributeName, String expectedValue){
if(RO0230ReportLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0230ReportLabel(WebDriver driver, Properties properties){
if (getElement_RO0230ReportLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0230ReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0230ReportLabel(driver, properties)==null) return null;
}
RO0230ReportLabel.isDisplayed();
return RO0230ReportLabel;
}

public WebElement verifyEnabled_RO0230ReportLabel(Properties properties) throws Exception {
try{
RO0230ReportLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0230ReportLabel.isEnabled()) {
throw new Exception("RO0230ReportLabel is not Enabled");
}
return RO0230ReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0230ReportLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0230ReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0230ReportLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0230ReportLabel).perform();
RO0230ReportLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0230ReportOutputPDFRadioButton(String attributeName, String expectedValue){
if(RO0230ReportOutputPDFRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0230ReportOutputPDFRadioButton(WebDriver driver, Properties properties){
if (getElement_RO0230ReportOutputPDFRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0230ReportOutputPDFRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0230ReportOutputPDFRadioButton(driver, properties)==null) return null;
}
RO0230ReportOutputPDFRadioButton.isDisplayed();
return RO0230ReportOutputPDFRadioButton;
}

public WebElement verifyEnabled_RO0230ReportOutputPDFRadioButton(Properties properties) throws Exception {
try{
RO0230ReportOutputPDFRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0230ReportOutputPDFRadioButton.isEnabled()) {
throw new Exception("RO0230ReportOutputPDFRadioButton is not Enabled");
}
return RO0230ReportOutputPDFRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0230ReportOutputPDFRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0230ReportOutputPDFRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0230ReportOutputPDFRadioButton(Properties properties){
if(!RO0230ReportOutputPDFRadioButton.isSelected()){
RO0230ReportOutputPDFRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0230ReportOutputPDFRadioButton(){
return RO0230ReportOutputPDFRadioButton.isSelected();
}

public void click_RO0230HPNameLabel(Properties properties){
RO0230HPNameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0230HPNameLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0230HPNameLabel).click(RO0230HPNameLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0230HPNameLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0230HPNameLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0230HPNameLabel(){
return RO0230HPNameLabel.getText();
}

public void assertText_RO0230HPNameLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0230HPNameLabel.getText());
}

public boolean verifyText_RO0230HPNameLabel(String expectedValue){
if(RO0230HPNameLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0230HPNameLabel(String attributeName, String expectedValue){
if(RO0230HPNameLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0230HPNameLabel(WebDriver driver, Properties properties){
if (getElement_RO0230HPNameLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0230HPNameLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0230HPNameLabel(driver, properties)==null) return null;
}
RO0230HPNameLabel.isDisplayed();
return RO0230HPNameLabel;
}

public WebElement verifyEnabled_RO0230HPNameLabel(Properties properties) throws Exception {
try{
RO0230HPNameLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0230HPNameLabel.isEnabled()) {
throw new Exception("RO0230HPNameLabel is not Enabled");
}
return RO0230HPNameLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0230HPNameLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0230HPNameLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0230HPNameLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0230HPNameLabel).perform();
RO0230HPNameLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0230HPNameList(String attributeName, String expectedValue){
if(RO0230HPNameList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0230HPNameList(WebDriver driver, Properties properties){
if (getElement_RO0230HPNameList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0230HPNameList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0230HPNameList(driver, properties)==null) return null;
}
RO0230HPNameList.isDisplayed();
return RO0230HPNameList;
}

public WebElement verifyEnabled_RO0230HPNameList(Properties properties) throws Exception {
try{
RO0230HPNameList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0230HPNameList.isEnabled()) {
throw new Exception("RO0230HPNameList is not Enabled");
}
return RO0230HPNameList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0230HPNameList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0230HPNameList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0230HPNameList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0230HPNameList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0230HPNameList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0230HPNameList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RO0230StartDateTextBox(String expectedValue, long millis) throws Exception {
RO0230StartDateTextBox.clear();
if(expectedValue.trim().length()>0){
RO0230StartDateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO0230StartDateTextBox(Properties properties){
RO0230StartDateTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0230StartDateTextBox(Properties properties){
RO0230StartDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0230StartDateTextBox(){
return RO0230StartDateTextBox.getAttribute("value");
}

public void assertText_RO0230StartDateTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO0230StartDateTextBox.getText());
}

public boolean verifyText_RO0230StartDateTextBox(String expectedValue){
if(RO0230StartDateTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0230StartDateTextBox(String attributeName, String expectedValue){
if(RO0230StartDateTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0230StartDateTextBox(WebDriver driver, Properties properties){
if (getElement_RO0230StartDateTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0230StartDateTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0230StartDateTextBox(driver, properties)==null) return null;
}
RO0230StartDateTextBox.isDisplayed();
return RO0230StartDateTextBox;
}

public WebElement verifyEnabled_RO0230StartDateTextBox(Properties properties) throws Exception {
try{
RO0230StartDateTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0230StartDateTextBox.isEnabled()) {
throw new Exception("RO0230StartDateTextBox is not Enabled");
}
return RO0230StartDateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0230StartDateTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0230StartDateTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0230StartDateTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0230StartDateTextBox).perform();
RO0230StartDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RO0230EndDateTextBox(String expectedValue, long millis) throws Exception {
RO0230EndDateTextBox.clear();
if(expectedValue.trim().length()>0){
RO0230EndDateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO0230EndDateTextBox(Properties properties){
RO0230EndDateTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0230EndDateTextBox(Properties properties){
RO0230EndDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0230EndDateTextBox(){
return RO0230EndDateTextBox.getAttribute("value");
}

public void assertText_RO0230EndDateTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO0230EndDateTextBox.getText());
}

public boolean verifyText_RO0230EndDateTextBox(String expectedValue){
if(RO0230EndDateTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0230EndDateTextBox(String attributeName, String expectedValue){
if(RO0230EndDateTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0230EndDateTextBox(WebDriver driver, Properties properties){
if (getElement_RO0230EndDateTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0230EndDateTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0230EndDateTextBox(driver, properties)==null) return null;
}
RO0230EndDateTextBox.isDisplayed();
return RO0230EndDateTextBox;
}

public WebElement verifyEnabled_RO0230EndDateTextBox(Properties properties) throws Exception {
try{
RO0230EndDateTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0230EndDateTextBox.isEnabled()) {
throw new Exception("RO0230EndDateTextBox is not Enabled");
}
return RO0230EndDateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0230EndDateTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0230EndDateTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0230EndDateTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0230EndDateTextBox).perform();
RO0230EndDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0230AvailableCatalogueCategoryList(String attributeName, String expectedValue){
if(RO0230AvailableCatalogueCategoryList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0230AvailableCatalogueCategoryList(WebDriver driver, Properties properties){
if (getElement_RO0230AvailableCatalogueCategoryList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0230AvailableCatalogueCategoryList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0230AvailableCatalogueCategoryList(driver, properties)==null) return null;
}
RO0230AvailableCatalogueCategoryList.isDisplayed();
return RO0230AvailableCatalogueCategoryList;
}

public WebElement verifyEnabled_RO0230AvailableCatalogueCategoryList(Properties properties) throws Exception {
try{
RO0230AvailableCatalogueCategoryList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0230AvailableCatalogueCategoryList.isEnabled()) {
throw new Exception("RO0230AvailableCatalogueCategoryList is not Enabled");
}
return RO0230AvailableCatalogueCategoryList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0230AvailableCatalogueCategoryList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0230AvailableCatalogueCategoryList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0230AvailableCatalogueCategoryList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0230AvailableCatalogueCategoryList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0230AvailableCatalogueCategoryList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0230AvailableCatalogueCategoryList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0230SelectedCatalogueCategoryList(String attributeName, String expectedValue){
if(RO0230SelectedCatalogueCategoryList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0230SelectedCatalogueCategoryList(WebDriver driver, Properties properties){
if (getElement_RO0230SelectedCatalogueCategoryList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0230SelectedCatalogueCategoryList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0230SelectedCatalogueCategoryList(driver, properties)==null) return null;
}
RO0230SelectedCatalogueCategoryList.isDisplayed();
return RO0230SelectedCatalogueCategoryList;
}

public WebElement verifyEnabled_RO0230SelectedCatalogueCategoryList(Properties properties) throws Exception {
try{
RO0230SelectedCatalogueCategoryList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0230SelectedCatalogueCategoryList.isEnabled()) {
throw new Exception("RO0230SelectedCatalogueCategoryList is not Enabled");
}
return RO0230SelectedCatalogueCategoryList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0230SelectedCatalogueCategoryList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0230SelectedCatalogueCategoryList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0230SelectedCatalogueCategoryList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0230SelectedCatalogueCategoryList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0230SelectedCatalogueCategoryList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0230SelectedCatalogueCategoryList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0230SelecteAllCatalogueCategoryButton(Properties properties){
RO0230SelecteAllCatalogueCategoryButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0230SelecteAllCatalogueCategoryButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0230SelecteAllCatalogueCategoryButton).click(RO0230SelecteAllCatalogueCategoryButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0230SelecteAllCatalogueCategoryButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0230SelecteAllCatalogueCategoryButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0230SelecteAllCatalogueCategoryButton(String attributeName, String expectedValue){
if(RO0230SelecteAllCatalogueCategoryButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0230SelecteAllCatalogueCategoryButton(WebDriver driver, Properties properties){
if (getElement_RO0230SelecteAllCatalogueCategoryButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0230SelecteAllCatalogueCategoryButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0230SelecteAllCatalogueCategoryButton(driver, properties)==null) return null;
}
RO0230SelecteAllCatalogueCategoryButton.isDisplayed();
return RO0230SelecteAllCatalogueCategoryButton;
}

public WebElement verifyEnabled_RO0230SelecteAllCatalogueCategoryButton(Properties properties) throws Exception {
try{
RO0230SelecteAllCatalogueCategoryButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0230SelecteAllCatalogueCategoryButton.isEnabled()) {
throw new Exception("RO0230SelecteAllCatalogueCategoryButton is not Enabled");
}
return RO0230SelecteAllCatalogueCategoryButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0230SelecteAllCatalogueCategoryButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0230SelecteAllCatalogueCategoryButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_RO0230AvailableProductAlternateIDList(String attributeName, String expectedValue){
if(RO0230AvailableProductAlternateIDList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0230AvailableProductAlternateIDList(WebDriver driver, Properties properties){
if (getElement_RO0230AvailableProductAlternateIDList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0230AvailableProductAlternateIDList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0230AvailableProductAlternateIDList(driver, properties)==null) return null;
}
RO0230AvailableProductAlternateIDList.isDisplayed();
return RO0230AvailableProductAlternateIDList;
}

public WebElement verifyEnabled_RO0230AvailableProductAlternateIDList(Properties properties) throws Exception {
try{
RO0230AvailableProductAlternateIDList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0230AvailableProductAlternateIDList.isEnabled()) {
throw new Exception("RO0230AvailableProductAlternateIDList is not Enabled");
}
return RO0230AvailableProductAlternateIDList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0230AvailableProductAlternateIDList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0230AvailableProductAlternateIDList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0230AvailableProductAlternateIDList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0230AvailableProductAlternateIDList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0230AvailableProductAlternateIDList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0230AvailableProductAlternateIDList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0230SelectedProductAlternateIDList(String attributeName, String expectedValue){
if(RO0230SelectedProductAlternateIDList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0230SelectedProductAlternateIDList(WebDriver driver, Properties properties){
if (getElement_RO0230SelectedProductAlternateIDList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0230SelectedProductAlternateIDList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0230SelectedProductAlternateIDList(driver, properties)==null) return null;
}
RO0230SelectedProductAlternateIDList.isDisplayed();
return RO0230SelectedProductAlternateIDList;
}

public WebElement verifyEnabled_RO0230SelectedProductAlternateIDList(Properties properties) throws Exception {
try{
RO0230SelectedProductAlternateIDList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0230SelectedProductAlternateIDList.isEnabled()) {
throw new Exception("RO0230SelectedProductAlternateIDList is not Enabled");
}
return RO0230SelectedProductAlternateIDList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0230SelectedProductAlternateIDList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0230SelectedProductAlternateIDList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0230SelectedProductAlternateIDList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0230SelectedProductAlternateIDList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0230SelectedProductAlternateIDList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0230SelectedProductAlternateIDList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0230SelecteAllProductAlternateIDButton(Properties properties){
RO0230SelecteAllProductAlternateIDButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0230SelecteAllProductAlternateIDButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0230SelecteAllProductAlternateIDButton).click(RO0230SelecteAllProductAlternateIDButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0230SelecteAllProductAlternateIDButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0230SelecteAllProductAlternateIDButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0230SelecteAllProductAlternateIDButton(String attributeName, String expectedValue){
if(RO0230SelecteAllProductAlternateIDButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0230SelecteAllProductAlternateIDButton(WebDriver driver, Properties properties){
if (getElement_RO0230SelecteAllProductAlternateIDButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0230SelecteAllProductAlternateIDButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0230SelecteAllProductAlternateIDButton(driver, properties)==null) return null;
}
RO0230SelecteAllProductAlternateIDButton.isDisplayed();
return RO0230SelecteAllProductAlternateIDButton;
}

public WebElement verifyEnabled_RO0230SelecteAllProductAlternateIDButton(Properties properties) throws Exception {
try{
RO0230SelecteAllProductAlternateIDButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0230SelecteAllProductAlternateIDButton.isEnabled()) {
throw new Exception("RO0230SelecteAllProductAlternateIDButton is not Enabled");
}
return RO0230SelecteAllProductAlternateIDButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0230SelecteAllProductAlternateIDButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0230SelecteAllProductAlternateIDButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RO0260ReportLabel(Properties properties){
RO0260ReportLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0260ReportLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0260ReportLabel).click(RO0260ReportLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0260ReportLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0260ReportLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0260ReportLabel(){
return RO0260ReportLabel.getText();
}

public void assertText_RO0260ReportLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0260ReportLabel.getText());
}

public boolean verifyText_RO0260ReportLabel(String expectedValue){
if(RO0260ReportLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0260ReportLabel(String attributeName, String expectedValue){
if(RO0260ReportLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0260ReportLabel(WebDriver driver, Properties properties){
if (getElement_RO0260ReportLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0260ReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0260ReportLabel(driver, properties)==null) return null;
}
RO0260ReportLabel.isDisplayed();
return RO0260ReportLabel;
}

public WebElement verifyEnabled_RO0260ReportLabel(Properties properties) throws Exception {
try{
RO0260ReportLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0260ReportLabel.isEnabled()) {
throw new Exception("RO0260ReportLabel is not Enabled");
}
return RO0260ReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0260ReportLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0260ReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0260ReportLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0260ReportLabel).perform();
RO0260ReportLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0260ReportOutputPDFRadioButton(String attributeName, String expectedValue){
if(RO0260ReportOutputPDFRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0260ReportOutputPDFRadioButton(WebDriver driver, Properties properties){
if (getElement_RO0260ReportOutputPDFRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0260ReportOutputPDFRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0260ReportOutputPDFRadioButton(driver, properties)==null) return null;
}
RO0260ReportOutputPDFRadioButton.isDisplayed();
return RO0260ReportOutputPDFRadioButton;
}

public WebElement verifyEnabled_RO0260ReportOutputPDFRadioButton(Properties properties) throws Exception {
try{
RO0260ReportOutputPDFRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0260ReportOutputPDFRadioButton.isEnabled()) {
throw new Exception("RO0260ReportOutputPDFRadioButton is not Enabled");
}
return RO0260ReportOutputPDFRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0260ReportOutputPDFRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0260ReportOutputPDFRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0260ReportOutputPDFRadioButton(Properties properties){
if(!RO0260ReportOutputPDFRadioButton.isSelected()){
RO0260ReportOutputPDFRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0260ReportOutputPDFRadioButton(){
return RO0260ReportOutputPDFRadioButton.isSelected();
}

public void click_RO0260ReqTypeLabel(Properties properties){
RO0260ReqTypeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0260ReqTypeLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0260ReqTypeLabel).click(RO0260ReqTypeLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0260ReqTypeLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0260ReqTypeLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0260ReqTypeLabel(){
return RO0260ReqTypeLabel.getText();
}

public void assertText_RO0260ReqTypeLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0260ReqTypeLabel.getText());
}

public boolean verifyText_RO0260ReqTypeLabel(String expectedValue){
if(RO0260ReqTypeLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0260ReqTypeLabel(String attributeName, String expectedValue){
if(RO0260ReqTypeLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0260ReqTypeLabel(WebDriver driver, Properties properties){
if (getElement_RO0260ReqTypeLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0260ReqTypeLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0260ReqTypeLabel(driver, properties)==null) return null;
}
RO0260ReqTypeLabel.isDisplayed();
return RO0260ReqTypeLabel;
}

public WebElement verifyEnabled_RO0260ReqTypeLabel(Properties properties) throws Exception {
try{
RO0260ReqTypeLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0260ReqTypeLabel.isEnabled()) {
throw new Exception("RO0260ReqTypeLabel is not Enabled");
}
return RO0260ReqTypeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0260ReqTypeLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0260ReqTypeLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0260ReqTypeLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0260ReqTypeLabel).perform();
RO0260ReqTypeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0260ReqTypeList(String attributeName, String expectedValue){
if(RO0260ReqTypeList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0260ReqTypeList(WebDriver driver, Properties properties){
if (getElement_RO0260ReqTypeList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0260ReqTypeList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0260ReqTypeList(driver, properties)==null) return null;
}
RO0260ReqTypeList.isDisplayed();
return RO0260ReqTypeList;
}

public WebElement verifyEnabled_RO0260ReqTypeList(Properties properties) throws Exception {
try{
RO0260ReqTypeList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0260ReqTypeList.isEnabled()) {
throw new Exception("RO0260ReqTypeList is not Enabled");
}
return RO0260ReqTypeList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0260ReqTypeList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0260ReqTypeList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0260ReqTypeList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0260ReqTypeList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0260ReqTypeList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0260ReqTypeList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RO0260ReqIDTextBox(String expectedValue, long millis) throws Exception {
RO0260ReqIDTextBox.clear();
if(expectedValue.trim().length()>0){
RO0260ReqIDTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO0260ReqIDTextBox(Properties properties){
RO0260ReqIDTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0260ReqIDTextBox(Properties properties){
RO0260ReqIDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0260ReqIDTextBox(){
return RO0260ReqIDTextBox.getAttribute("value");
}

public void assertText_RO0260ReqIDTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO0260ReqIDTextBox.getText());
}

public boolean verifyText_RO0260ReqIDTextBox(String expectedValue){
if(RO0260ReqIDTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0260ReqIDTextBox(String attributeName, String expectedValue){
if(RO0260ReqIDTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0260ReqIDTextBox(WebDriver driver, Properties properties){
if (getElement_RO0260ReqIDTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0260ReqIDTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0260ReqIDTextBox(driver, properties)==null) return null;
}
RO0260ReqIDTextBox.isDisplayed();
return RO0260ReqIDTextBox;
}

public WebElement verifyEnabled_RO0260ReqIDTextBox(Properties properties) throws Exception {
try{
RO0260ReqIDTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0260ReqIDTextBox.isEnabled()) {
throw new Exception("RO0260ReqIDTextBox is not Enabled");
}
return RO0260ReqIDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0260ReqIDTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0260ReqIDTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0260ReqIDTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0260ReqIDTextBox).perform();
RO0260ReqIDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0260AvailableDeliveryZonesList(String attributeName, String expectedValue){
if(RO0260AvailableDeliveryZonesList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0260AvailableDeliveryZonesList(WebDriver driver, Properties properties){
if (getElement_RO0260AvailableDeliveryZonesList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0260AvailableDeliveryZonesList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0260AvailableDeliveryZonesList(driver, properties)==null) return null;
}
RO0260AvailableDeliveryZonesList.isDisplayed();
return RO0260AvailableDeliveryZonesList;
}

public WebElement verifyEnabled_RO0260AvailableDeliveryZonesList(Properties properties) throws Exception {
try{
RO0260AvailableDeliveryZonesList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0260AvailableDeliveryZonesList.isEnabled()) {
throw new Exception("RO0260AvailableDeliveryZonesList is not Enabled");
}
return RO0260AvailableDeliveryZonesList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0260AvailableDeliveryZonesList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0260AvailableDeliveryZonesList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0260AvailableDeliveryZonesList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0260AvailableDeliveryZonesList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0260AvailableDeliveryZonesList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0260AvailableDeliveryZonesList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0260SelectedDeliveryZonesList(String attributeName, String expectedValue){
if(RO0260SelectedDeliveryZonesList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0260SelectedDeliveryZonesList(WebDriver driver, Properties properties){
if (getElement_RO0260SelectedDeliveryZonesList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0260SelectedDeliveryZonesList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0260SelectedDeliveryZonesList(driver, properties)==null) return null;
}
RO0260SelectedDeliveryZonesList.isDisplayed();
return RO0260SelectedDeliveryZonesList;
}

public WebElement verifyEnabled_RO0260SelectedDeliveryZonesList(Properties properties) throws Exception {
try{
RO0260SelectedDeliveryZonesList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0260SelectedDeliveryZonesList.isEnabled()) {
throw new Exception("RO0260SelectedDeliveryZonesList is not Enabled");
}
return RO0260SelectedDeliveryZonesList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0260SelectedDeliveryZonesList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0260SelectedDeliveryZonesList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0260SelectedDeliveryZonesList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0260SelectedDeliveryZonesList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0260SelectedDeliveryZonesList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0260SelectedDeliveryZonesList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0260SelecteAllDeliveryZonesButton(Properties properties){
RO0260SelecteAllDeliveryZonesButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0260SelecteAllDeliveryZonesButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0260SelecteAllDeliveryZonesButton).click(RO0260SelecteAllDeliveryZonesButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0260SelecteAllDeliveryZonesButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0260SelecteAllDeliveryZonesButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0260SelecteAllDeliveryZonesButton(String attributeName, String expectedValue){
if(RO0260SelecteAllDeliveryZonesButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0260SelecteAllDeliveryZonesButton(WebDriver driver, Properties properties){
if (getElement_RO0260SelecteAllDeliveryZonesButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0260SelecteAllDeliveryZonesButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0260SelecteAllDeliveryZonesButton(driver, properties)==null) return null;
}
RO0260SelecteAllDeliveryZonesButton.isDisplayed();
return RO0260SelecteAllDeliveryZonesButton;
}

public WebElement verifyEnabled_RO0260SelecteAllDeliveryZonesButton(Properties properties) throws Exception {
try{
RO0260SelecteAllDeliveryZonesButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0260SelecteAllDeliveryZonesButton.isEnabled()) {
throw new Exception("RO0260SelecteAllDeliveryZonesButton is not Enabled");
}
return RO0260SelecteAllDeliveryZonesButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0260SelecteAllDeliveryZonesButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0260SelecteAllDeliveryZonesButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RO0290ReportLabel(Properties properties){
RO0290ReportLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0290ReportLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0290ReportLabel).click(RO0290ReportLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0290ReportLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0290ReportLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0290ReportLabel(){
return RO0290ReportLabel.getText();
}

public void assertText_RO0290ReportLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0290ReportLabel.getText());
}

public boolean verifyText_RO0290ReportLabel(String expectedValue){
if(RO0290ReportLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0290ReportLabel(String attributeName, String expectedValue){
if(RO0290ReportLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0290ReportLabel(WebDriver driver, Properties properties){
if (getElement_RO0290ReportLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0290ReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0290ReportLabel(driver, properties)==null) return null;
}
RO0290ReportLabel.isDisplayed();
return RO0290ReportLabel;
}

public WebElement verifyEnabled_RO0290ReportLabel(Properties properties) throws Exception {
try{
RO0290ReportLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0290ReportLabel.isEnabled()) {
throw new Exception("RO0290ReportLabel is not Enabled");
}
return RO0290ReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0290ReportLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0290ReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0290ReportLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0290ReportLabel).perform();
RO0290ReportLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0290ReportOutputPDFRadioButton(String attributeName, String expectedValue){
if(RO0290ReportOutputPDFRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0290ReportOutputPDFRadioButton(WebDriver driver, Properties properties){
if (getElement_RO0290ReportOutputPDFRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0290ReportOutputPDFRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0290ReportOutputPDFRadioButton(driver, properties)==null) return null;
}
RO0290ReportOutputPDFRadioButton.isDisplayed();
return RO0290ReportOutputPDFRadioButton;
}

public WebElement verifyEnabled_RO0290ReportOutputPDFRadioButton(Properties properties) throws Exception {
try{
RO0290ReportOutputPDFRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0290ReportOutputPDFRadioButton.isEnabled()) {
throw new Exception("RO0290ReportOutputPDFRadioButton is not Enabled");
}
return RO0290ReportOutputPDFRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0290ReportOutputPDFRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0290ReportOutputPDFRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0290ReportOutputPDFRadioButton(Properties properties){
if(!RO0290ReportOutputPDFRadioButton.isSelected()){
RO0290ReportOutputPDFRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0290ReportOutputPDFRadioButton(){
return RO0290ReportOutputPDFRadioButton.isSelected();
}

public boolean verifyAttribute_RO0290AvailableHPTypesList(String attributeName, String expectedValue){
if(RO0290AvailableHPTypesList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0290AvailableHPTypesList(WebDriver driver, Properties properties){
if (getElement_RO0290AvailableHPTypesList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0290AvailableHPTypesList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0290AvailableHPTypesList(driver, properties)==null) return null;
}
RO0290AvailableHPTypesList.isDisplayed();
return RO0290AvailableHPTypesList;
}

public WebElement verifyEnabled_RO0290AvailableHPTypesList(Properties properties) throws Exception {
try{
RO0290AvailableHPTypesList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0290AvailableHPTypesList.isEnabled()) {
throw new Exception("RO0290AvailableHPTypesList is not Enabled");
}
return RO0290AvailableHPTypesList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0290AvailableHPTypesList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0290AvailableHPTypesList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0290AvailableHPTypesList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0290AvailableHPTypesList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0290AvailableHPTypesList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0290AvailableHPTypesList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0290SelectedHPTypesList(String attributeName, String expectedValue){
if(RO0290SelectedHPTypesList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0290SelectedHPTypesList(WebDriver driver, Properties properties){
if (getElement_RO0290SelectedHPTypesList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0290SelectedHPTypesList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0290SelectedHPTypesList(driver, properties)==null) return null;
}
RO0290SelectedHPTypesList.isDisplayed();
return RO0290SelectedHPTypesList;
}

public WebElement verifyEnabled_RO0290SelectedHPTypesList(Properties properties) throws Exception {
try{
RO0290SelectedHPTypesList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0290SelectedHPTypesList.isEnabled()) {
throw new Exception("RO0290SelectedHPTypesList is not Enabled");
}
return RO0290SelectedHPTypesList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0290SelectedHPTypesList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0290SelectedHPTypesList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0290SelectedHPTypesList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0290SelectedHPTypesList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0290SelectedHPTypesList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0290SelectedHPTypesList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0290SelectHPTypeButton(Properties properties){
RO0290SelectHPTypeButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0290SelectHPTypeButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0290SelectHPTypeButton).click(RO0290SelectHPTypeButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0290SelectHPTypeButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0290SelectHPTypeButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0290SelectHPTypeButton(String attributeName, String expectedValue){
if(RO0290SelectHPTypeButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0290SelectHPTypeButton(WebDriver driver, Properties properties){
if (getElement_RO0290SelectHPTypeButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0290SelectHPTypeButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0290SelectHPTypeButton(driver, properties)==null) return null;
}
RO0290SelectHPTypeButton.isDisplayed();
return RO0290SelectHPTypeButton;
}

public WebElement verifyEnabled_RO0290SelectHPTypeButton(Properties properties) throws Exception {
try{
RO0290SelectHPTypeButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0290SelectHPTypeButton.isEnabled()) {
throw new Exception("RO0290SelectHPTypeButton is not Enabled");
}
return RO0290SelectHPTypeButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0290SelectHPTypeButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0290SelectHPTypeButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RO0290SelecteAllHPTypesButton(Properties properties){
RO0290SelecteAllHPTypesButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0290SelecteAllHPTypesButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0290SelecteAllHPTypesButton).click(RO0290SelecteAllHPTypesButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0290SelecteAllHPTypesButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0290SelecteAllHPTypesButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0290SelecteAllHPTypesButton(String attributeName, String expectedValue){
if(RO0290SelecteAllHPTypesButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0290SelecteAllHPTypesButton(WebDriver driver, Properties properties){
if (getElement_RO0290SelecteAllHPTypesButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0290SelecteAllHPTypesButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0290SelecteAllHPTypesButton(driver, properties)==null) return null;
}
RO0290SelecteAllHPTypesButton.isDisplayed();
return RO0290SelecteAllHPTypesButton;
}

public WebElement verifyEnabled_RO0290SelecteAllHPTypesButton(Properties properties) throws Exception {
try{
RO0290SelecteAllHPTypesButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0290SelecteAllHPTypesButton.isEnabled()) {
throw new Exception("RO0290SelecteAllHPTypesButton is not Enabled");
}
return RO0290SelecteAllHPTypesButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0290SelecteAllHPTypesButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0290SelecteAllHPTypesButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_RO0290AvailableProductAlternateIDList(String attributeName, String expectedValue){
if(RO0290AvailableProductAlternateIDList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0290AvailableProductAlternateIDList(WebDriver driver, Properties properties){
if (getElement_RO0290AvailableProductAlternateIDList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0290AvailableProductAlternateIDList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0290AvailableProductAlternateIDList(driver, properties)==null) return null;
}
RO0290AvailableProductAlternateIDList.isDisplayed();
return RO0290AvailableProductAlternateIDList;
}

public WebElement verifyEnabled_RO0290AvailableProductAlternateIDList(Properties properties) throws Exception {
try{
RO0290AvailableProductAlternateIDList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0290AvailableProductAlternateIDList.isEnabled()) {
throw new Exception("RO0290AvailableProductAlternateIDList is not Enabled");
}
return RO0290AvailableProductAlternateIDList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0290AvailableProductAlternateIDList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0290AvailableProductAlternateIDList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0290AvailableProductAlternateIDList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0290AvailableProductAlternateIDList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0290AvailableProductAlternateIDList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0290AvailableProductAlternateIDList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0290SelectedProductAlternateIDList(String attributeName, String expectedValue){
if(RO0290SelectedProductAlternateIDList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0290SelectedProductAlternateIDList(WebDriver driver, Properties properties){
if (getElement_RO0290SelectedProductAlternateIDList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0290SelectedProductAlternateIDList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0290SelectedProductAlternateIDList(driver, properties)==null) return null;
}
RO0290SelectedProductAlternateIDList.isDisplayed();
return RO0290SelectedProductAlternateIDList;
}

public WebElement verifyEnabled_RO0290SelectedProductAlternateIDList(Properties properties) throws Exception {
try{
RO0290SelectedProductAlternateIDList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0290SelectedProductAlternateIDList.isEnabled()) {
throw new Exception("RO0290SelectedProductAlternateIDList is not Enabled");
}
return RO0290SelectedProductAlternateIDList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0290SelectedProductAlternateIDList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0290SelectedProductAlternateIDList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0290SelectedProductAlternateIDList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0290SelectedProductAlternateIDList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0290SelectedProductAlternateIDList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0290SelectedProductAlternateIDList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0290SelecteAllProductAlternateIDButton(Properties properties){
RO0290SelecteAllProductAlternateIDButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0290SelecteAllProductAlternateIDButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0290SelecteAllProductAlternateIDButton).click(RO0290SelecteAllProductAlternateIDButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0290SelecteAllProductAlternateIDButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0290SelecteAllProductAlternateIDButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0290SelecteAllProductAlternateIDButton(String attributeName, String expectedValue){
if(RO0290SelecteAllProductAlternateIDButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0290SelecteAllProductAlternateIDButton(WebDriver driver, Properties properties){
if (getElement_RO0290SelecteAllProductAlternateIDButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0290SelecteAllProductAlternateIDButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0290SelecteAllProductAlternateIDButton(driver, properties)==null) return null;
}
RO0290SelecteAllProductAlternateIDButton.isDisplayed();
return RO0290SelecteAllProductAlternateIDButton;
}

public WebElement verifyEnabled_RO0290SelecteAllProductAlternateIDButton(Properties properties) throws Exception {
try{
RO0290SelecteAllProductAlternateIDButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0290SelecteAllProductAlternateIDButton.isEnabled()) {
throw new Exception("RO0290SelecteAllProductAlternateIDButton is not Enabled");
}
return RO0290SelecteAllProductAlternateIDButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0290SelecteAllProductAlternateIDButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0290SelecteAllProductAlternateIDButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RO0290SelectProductAlternateIDButton(Properties properties){
RO0290SelectProductAlternateIDButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0290SelectProductAlternateIDButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0290SelectProductAlternateIDButton).click(RO0290SelectProductAlternateIDButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0290SelectProductAlternateIDButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0290SelectProductAlternateIDButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0290SelectProductAlternateIDButton(String attributeName, String expectedValue){
if(RO0290SelectProductAlternateIDButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0290SelectProductAlternateIDButton(WebDriver driver, Properties properties){
if (getElement_RO0290SelectProductAlternateIDButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0290SelectProductAlternateIDButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0290SelectProductAlternateIDButton(driver, properties)==null) return null;
}
RO0290SelectProductAlternateIDButton.isDisplayed();
return RO0290SelectProductAlternateIDButton;
}

public WebElement verifyEnabled_RO0290SelectProductAlternateIDButton(Properties properties) throws Exception {
try{
RO0290SelectProductAlternateIDButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0290SelectProductAlternateIDButton.isEnabled()) {
throw new Exception("RO0290SelectProductAlternateIDButton is not Enabled");
}
return RO0290SelectProductAlternateIDButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0290SelectProductAlternateIDButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0290SelectProductAlternateIDButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RO0295ReportLabel(Properties properties){
RO0295ReportLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0295ReportLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0295ReportLabel).click(RO0295ReportLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0295ReportLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0295ReportLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0295ReportLabel(){
return RO0295ReportLabel.getText();
}

public void assertText_RO0295ReportLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0295ReportLabel.getText());
}

public boolean verifyText_RO0295ReportLabel(String expectedValue){
if(RO0295ReportLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0295ReportLabel(String attributeName, String expectedValue){
if(RO0295ReportLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0295ReportLabel(WebDriver driver, Properties properties){
if (getElement_RO0295ReportLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0295ReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0295ReportLabel(driver, properties)==null) return null;
}
RO0295ReportLabel.isDisplayed();
return RO0295ReportLabel;
}

public WebElement verifyEnabled_RO0295ReportLabel(Properties properties) throws Exception {
try{
RO0295ReportLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0295ReportLabel.isEnabled()) {
throw new Exception("RO0295ReportLabel is not Enabled");
}
return RO0295ReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0295ReportLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0295ReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0295ReportLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0295ReportLabel).perform();
RO0295ReportLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0295ReportOutputPDFRadioButton(String attributeName, String expectedValue){
if(RO0295ReportOutputPDFRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0295ReportOutputPDFRadioButton(WebDriver driver, Properties properties){
if (getElement_RO0295ReportOutputPDFRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0295ReportOutputPDFRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0295ReportOutputPDFRadioButton(driver, properties)==null) return null;
}
RO0295ReportOutputPDFRadioButton.isDisplayed();
return RO0295ReportOutputPDFRadioButton;
}

public WebElement verifyEnabled_RO0295ReportOutputPDFRadioButton(Properties properties) throws Exception {
try{
RO0295ReportOutputPDFRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0295ReportOutputPDFRadioButton.isEnabled()) {
throw new Exception("RO0295ReportOutputPDFRadioButton is not Enabled");
}
return RO0295ReportOutputPDFRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0295ReportOutputPDFRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0295ReportOutputPDFRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0295ReportOutputPDFRadioButton(Properties properties){
if(!RO0295ReportOutputPDFRadioButton.isSelected()){
RO0295ReportOutputPDFRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0295ReportOutputPDFRadioButton(){
return RO0295ReportOutputPDFRadioButton.isSelected();
}

public boolean verifyAttribute_RO0295ReportOutputExcelRadioButton(String attributeName, String expectedValue){
if(RO0295ReportOutputExcelRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0295ReportOutputExcelRadioButton(WebDriver driver, Properties properties){
if (getElement_RO0295ReportOutputExcelRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0295ReportOutputExcelRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0295ReportOutputExcelRadioButton(driver, properties)==null) return null;
}
RO0295ReportOutputExcelRadioButton.isDisplayed();
return RO0295ReportOutputExcelRadioButton;
}

public WebElement verifyEnabled_RO0295ReportOutputExcelRadioButton(Properties properties) throws Exception {
try{
RO0295ReportOutputExcelRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0295ReportOutputExcelRadioButton.isEnabled()) {
throw new Exception("RO0295ReportOutputExcelRadioButton is not Enabled");
}
return RO0295ReportOutputExcelRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0295ReportOutputExcelRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0295ReportOutputExcelRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0295ReportOutputExcelRadioButton(Properties properties){
if(!RO0295ReportOutputExcelRadioButton.isSelected()){
RO0295ReportOutputExcelRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0295ReportOutputExcelRadioButton(){
return RO0295ReportOutputExcelRadioButton.isSelected();
}

public boolean verifyAttribute_RO0295AvailableReqStatusList(String attributeName, String expectedValue){
if(RO0295AvailableReqStatusList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0295AvailableReqStatusList(WebDriver driver, Properties properties){
if (getElement_RO0295AvailableReqStatusList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0295AvailableReqStatusList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0295AvailableReqStatusList(driver, properties)==null) return null;
}
RO0295AvailableReqStatusList.isDisplayed();
return RO0295AvailableReqStatusList;
}

public WebElement verifyEnabled_RO0295AvailableReqStatusList(Properties properties) throws Exception {
try{
RO0295AvailableReqStatusList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0295AvailableReqStatusList.isEnabled()) {
throw new Exception("RO0295AvailableReqStatusList is not Enabled");
}
return RO0295AvailableReqStatusList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0295AvailableReqStatusList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0295AvailableReqStatusList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0295AvailableReqStatusList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0295AvailableReqStatusList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0295AvailableReqStatusList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0295AvailableReqStatusList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0295SelectedReqStatusList(String attributeName, String expectedValue){
if(RO0295SelectedReqStatusList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0295SelectedReqStatusList(WebDriver driver, Properties properties){
if (getElement_RO0295SelectedReqStatusList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0295SelectedReqStatusList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0295SelectedReqStatusList(driver, properties)==null) return null;
}
RO0295SelectedReqStatusList.isDisplayed();
return RO0295SelectedReqStatusList;
}

public WebElement verifyEnabled_RO0295SelectedReqStatusList(Properties properties) throws Exception {
try{
RO0295SelectedReqStatusList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0295SelectedReqStatusList.isEnabled()) {
throw new Exception("RO0295SelectedReqStatusList is not Enabled");
}
return RO0295SelectedReqStatusList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0295SelectedReqStatusList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0295SelectedReqStatusList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0295SelectedReqStatusList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0295SelectedReqStatusList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0295SelectedReqStatusList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0295SelectedReqStatusList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0295SelecteAllReqStatusButton(Properties properties){
RO0295SelecteAllReqStatusButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0295SelecteAllReqStatusButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0295SelecteAllReqStatusButton).click(RO0295SelecteAllReqStatusButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0295SelecteAllReqStatusButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0295SelecteAllReqStatusButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0295SelecteAllReqStatusButton(String attributeName, String expectedValue){
if(RO0295SelecteAllReqStatusButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0295SelecteAllReqStatusButton(WebDriver driver, Properties properties){
if (getElement_RO0295SelecteAllReqStatusButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0295SelecteAllReqStatusButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0295SelecteAllReqStatusButton(driver, properties)==null) return null;
}
RO0295SelecteAllReqStatusButton.isDisplayed();
return RO0295SelecteAllReqStatusButton;
}

public WebElement verifyEnabled_RO0295SelecteAllReqStatusButton(Properties properties) throws Exception {
try{
RO0295SelecteAllReqStatusButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0295SelecteAllReqStatusButton.isEnabled()) {
throw new Exception("RO0295SelecteAllReqStatusButton is not Enabled");
}
return RO0295SelecteAllReqStatusButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0295SelecteAllReqStatusButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0295SelecteAllReqStatusButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RO0300ReportLabel(Properties properties){
RO0300ReportLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0300ReportLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0300ReportLabel).click(RO0300ReportLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0300ReportLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0300ReportLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0300ReportLabel(){
return RO0300ReportLabel.getText();
}

public void assertText_RO0300ReportLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0300ReportLabel.getText());
}

public boolean verifyText_RO0300ReportLabel(String expectedValue){
if(RO0300ReportLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0300ReportLabel(String attributeName, String expectedValue){
if(RO0300ReportLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0300ReportLabel(WebDriver driver, Properties properties){
if (getElement_RO0300ReportLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0300ReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0300ReportLabel(driver, properties)==null) return null;
}
RO0300ReportLabel.isDisplayed();
return RO0300ReportLabel;
}

public WebElement verifyEnabled_RO0300ReportLabel(Properties properties) throws Exception {
try{
RO0300ReportLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0300ReportLabel.isEnabled()) {
throw new Exception("RO0300ReportLabel is not Enabled");
}
return RO0300ReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0300ReportLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0300ReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0300ReportLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0300ReportLabel).perform();
RO0300ReportLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0300ReportOutputExcelRadioButton(String attributeName, String expectedValue){
if(RO0300ReportOutputExcelRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0300ReportOutputExcelRadioButton(WebDriver driver, Properties properties){
if (getElement_RO0300ReportOutputExcelRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0300ReportOutputExcelRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0300ReportOutputExcelRadioButton(driver, properties)==null) return null;
}
RO0300ReportOutputExcelRadioButton.isDisplayed();
return RO0300ReportOutputExcelRadioButton;
}

public WebElement verifyEnabled_RO0300ReportOutputExcelRadioButton(Properties properties) throws Exception {
try{
RO0300ReportOutputExcelRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0300ReportOutputExcelRadioButton.isEnabled()) {
throw new Exception("RO0300ReportOutputExcelRadioButton is not Enabled");
}
return RO0300ReportOutputExcelRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0300ReportOutputExcelRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0300ReportOutputExcelRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0300ReportOutputExcelRadioButton(Properties properties){
if(!RO0300ReportOutputExcelRadioButton.isSelected()){
RO0300ReportOutputExcelRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0300ReportOutputExcelRadioButton(){
return RO0300ReportOutputExcelRadioButton.isSelected();
}

public void fill_RO0300MassReqIDTextBox(String expectedValue, long millis) throws Exception {
RO0300MassReqIDTextBox.clear();
if(expectedValue.trim().length()>0){
RO0300MassReqIDTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO0300MassReqIDTextBox(Properties properties){
RO0300MassReqIDTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0300MassReqIDTextBox(Properties properties){
RO0300MassReqIDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0300MassReqIDTextBox(){
return RO0300MassReqIDTextBox.getAttribute("value");
}

public void assertText_RO0300MassReqIDTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO0300MassReqIDTextBox.getText());
}

public boolean verifyText_RO0300MassReqIDTextBox(String expectedValue){
if(RO0300MassReqIDTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0300MassReqIDTextBox(String attributeName, String expectedValue){
if(RO0300MassReqIDTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0300MassReqIDTextBox(WebDriver driver, Properties properties){
if (getElement_RO0300MassReqIDTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0300MassReqIDTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0300MassReqIDTextBox(driver, properties)==null) return null;
}
RO0300MassReqIDTextBox.isDisplayed();
return RO0300MassReqIDTextBox;
}

public WebElement verifyEnabled_RO0300MassReqIDTextBox(Properties properties) throws Exception {
try{
RO0300MassReqIDTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0300MassReqIDTextBox.isEnabled()) {
throw new Exception("RO0300MassReqIDTextBox is not Enabled");
}
return RO0300MassReqIDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0300MassReqIDTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0300MassReqIDTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0300MassReqIDTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0300MassReqIDTextBox).perform();
RO0300MassReqIDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0315ReportLabel(Properties properties){
RO0315ReportLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0315ReportLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0315ReportLabel).click(RO0315ReportLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0315ReportLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0315ReportLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0315ReportLabel(){
return RO0315ReportLabel.getText();
}

public void assertText_RO0315ReportLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0315ReportLabel.getText());
}

public boolean verifyText_RO0315ReportLabel(String expectedValue){
if(RO0315ReportLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0315ReportLabel(String attributeName, String expectedValue){
if(RO0315ReportLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0315ReportLabel(WebDriver driver, Properties properties){
if (getElement_RO0315ReportLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0315ReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0315ReportLabel(driver, properties)==null) return null;
}
RO0315ReportLabel.isDisplayed();
return RO0315ReportLabel;
}

public WebElement verifyEnabled_RO0315ReportLabel(Properties properties) throws Exception {
try{
RO0315ReportLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0315ReportLabel.isEnabled()) {
throw new Exception("RO0315ReportLabel is not Enabled");
}
return RO0315ReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0315ReportLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0315ReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0315ReportLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0315ReportLabel).perform();
RO0315ReportLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0315ReportOutputExcelRadioButton(String attributeName, String expectedValue){
if(RO0315ReportOutputExcelRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0315ReportOutputExcelRadioButton(WebDriver driver, Properties properties){
if (getElement_RO0315ReportOutputExcelRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0315ReportOutputExcelRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0315ReportOutputExcelRadioButton(driver, properties)==null) return null;
}
RO0315ReportOutputExcelRadioButton.isDisplayed();
return RO0315ReportOutputExcelRadioButton;
}

public WebElement verifyEnabled_RO0315ReportOutputExcelRadioButton(Properties properties) throws Exception {
try{
RO0315ReportOutputExcelRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0315ReportOutputExcelRadioButton.isEnabled()) {
throw new Exception("RO0315ReportOutputExcelRadioButton is not Enabled");
}
return RO0315ReportOutputExcelRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0315ReportOutputExcelRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0315ReportOutputExcelRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0315ReportOutputExcelRadioButton(Properties properties){
if(!RO0315ReportOutputExcelRadioButton.isSelected()){
RO0315ReportOutputExcelRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0315ReportOutputExcelRadioButton(){
return RO0315ReportOutputExcelRadioButton.isSelected();
}

public void click_RO0315DrilldownLevelLabel(Properties properties){
RO0315DrilldownLevelLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0315DrilldownLevelLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0315DrilldownLevelLabel).click(RO0315DrilldownLevelLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0315DrilldownLevelLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0315DrilldownLevelLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0315DrilldownLevelLabel(){
return RO0315DrilldownLevelLabel.getText();
}

public void assertText_RO0315DrilldownLevelLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0315DrilldownLevelLabel.getText());
}

public boolean verifyText_RO0315DrilldownLevelLabel(String expectedValue){
if(RO0315DrilldownLevelLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0315DrilldownLevelLabel(String attributeName, String expectedValue){
if(RO0315DrilldownLevelLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0315DrilldownLevelLabel(WebDriver driver, Properties properties){
if (getElement_RO0315DrilldownLevelLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0315DrilldownLevelLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0315DrilldownLevelLabel(driver, properties)==null) return null;
}
RO0315DrilldownLevelLabel.isDisplayed();
return RO0315DrilldownLevelLabel;
}

public WebElement verifyEnabled_RO0315DrilldownLevelLabel(Properties properties) throws Exception {
try{
RO0315DrilldownLevelLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0315DrilldownLevelLabel.isEnabled()) {
throw new Exception("RO0315DrilldownLevelLabel is not Enabled");
}
return RO0315DrilldownLevelLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0315DrilldownLevelLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0315DrilldownLevelLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0315DrilldownLevelLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0315DrilldownLevelLabel).perform();
RO0315DrilldownLevelLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0315DrilldownLevelList(String attributeName, String expectedValue){
if(RO0315DrilldownLevelList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0315DrilldownLevelList(WebDriver driver, Properties properties){
if (getElement_RO0315DrilldownLevelList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0315DrilldownLevelList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0315DrilldownLevelList(driver, properties)==null) return null;
}
RO0315DrilldownLevelList.isDisplayed();
return RO0315DrilldownLevelList;
}

public WebElement verifyEnabled_RO0315DrilldownLevelList(Properties properties) throws Exception {
try{
RO0315DrilldownLevelList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0315DrilldownLevelList.isEnabled()) {
throw new Exception("RO0315DrilldownLevelList is not Enabled");
}
return RO0315DrilldownLevelList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0315DrilldownLevelList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0315DrilldownLevelList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0315DrilldownLevelList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0315DrilldownLevelList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0315DrilldownLevelList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0315DrilldownLevelList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0315HPTypeLabel(Properties properties){
RO0315HPTypeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0315HPTypeLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0315HPTypeLabel).click(RO0315HPTypeLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0315HPTypeLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0315HPTypeLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0315HPTypeLabel(){
return RO0315HPTypeLabel.getText();
}

public void assertText_RO0315HPTypeLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0315HPTypeLabel.getText());
}

public boolean verifyText_RO0315HPTypeLabel(String expectedValue){
if(RO0315HPTypeLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0315HPTypeLabel(String attributeName, String expectedValue){
if(RO0315HPTypeLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0315HPTypeLabel(WebDriver driver, Properties properties){
if (getElement_RO0315HPTypeLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0315HPTypeLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0315HPTypeLabel(driver, properties)==null) return null;
}
RO0315HPTypeLabel.isDisplayed();
return RO0315HPTypeLabel;
}

public WebElement verifyEnabled_RO0315HPTypeLabel(Properties properties) throws Exception {
try{
RO0315HPTypeLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0315HPTypeLabel.isEnabled()) {
throw new Exception("RO0315HPTypeLabel is not Enabled");
}
return RO0315HPTypeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0315HPTypeLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0315HPTypeLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0315HPTypeLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0315HPTypeLabel).perform();
RO0315HPTypeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0315HPTypeList(String attributeName, String expectedValue){
if(RO0315HPTypeList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0315HPTypeList(WebDriver driver, Properties properties){
if (getElement_RO0315HPTypeList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0315HPTypeList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0315HPTypeList(driver, properties)==null) return null;
}
RO0315HPTypeList.isDisplayed();
return RO0315HPTypeList;
}

public WebElement verifyEnabled_RO0315HPTypeList(Properties properties) throws Exception {
try{
RO0315HPTypeList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0315HPTypeList.isEnabled()) {
throw new Exception("RO0315HPTypeList is not Enabled");
}
return RO0315HPTypeList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0315HPTypeList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0315HPTypeList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0315HPTypeList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0315HPTypeList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0315HPTypeList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0315HPTypeList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0315ReplenishmentSourceLabel(Properties properties){
RO0315ReplenishmentSourceLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0315ReplenishmentSourceLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0315ReplenishmentSourceLabel).click(RO0315ReplenishmentSourceLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0315ReplenishmentSourceLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0315ReplenishmentSourceLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0315ReplenishmentSourceLabel(){
return RO0315ReplenishmentSourceLabel.getText();
}

public void assertText_RO0315ReplenishmentSourceLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0315ReplenishmentSourceLabel.getText());
}

public boolean verifyText_RO0315ReplenishmentSourceLabel(String expectedValue){
if(RO0315ReplenishmentSourceLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0315ReplenishmentSourceLabel(String attributeName, String expectedValue){
if(RO0315ReplenishmentSourceLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0315ReplenishmentSourceLabel(WebDriver driver, Properties properties){
if (getElement_RO0315ReplenishmentSourceLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0315ReplenishmentSourceLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0315ReplenishmentSourceLabel(driver, properties)==null) return null;
}
RO0315ReplenishmentSourceLabel.isDisplayed();
return RO0315ReplenishmentSourceLabel;
}

public WebElement verifyEnabled_RO0315ReplenishmentSourceLabel(Properties properties) throws Exception {
try{
RO0315ReplenishmentSourceLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0315ReplenishmentSourceLabel.isEnabled()) {
throw new Exception("RO0315ReplenishmentSourceLabel is not Enabled");
}
return RO0315ReplenishmentSourceLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0315ReplenishmentSourceLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0315ReplenishmentSourceLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0315ReplenishmentSourceLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0315ReplenishmentSourceLabel).perform();
RO0315ReplenishmentSourceLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0315ReplenishmentSourceList(String attributeName, String expectedValue){
if(RO0315ReplenishmentSourceList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0315ReplenishmentSourceList(WebDriver driver, Properties properties){
if (getElement_RO0315ReplenishmentSourceList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0315ReplenishmentSourceList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0315ReplenishmentSourceList(driver, properties)==null) return null;
}
RO0315ReplenishmentSourceList.isDisplayed();
return RO0315ReplenishmentSourceList;
}

public WebElement verifyEnabled_RO0315ReplenishmentSourceList(Properties properties) throws Exception {
try{
RO0315ReplenishmentSourceList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0315ReplenishmentSourceList.isEnabled()) {
throw new Exception("RO0315ReplenishmentSourceList is not Enabled");
}
return RO0315ReplenishmentSourceList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0315ReplenishmentSourceList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0315ReplenishmentSourceList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0315ReplenishmentSourceList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0315ReplenishmentSourceList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0315ReplenishmentSourceList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0315ReplenishmentSourceList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RO0315HPLTextBox(String expectedValue, long millis) throws Exception {
RO0315HPLTextBox.clear();
if(expectedValue.trim().length()>0){
RO0315HPLTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO0315HPLTextBox(Properties properties){
RO0315HPLTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0315HPLTextBox(Properties properties){
RO0315HPLTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0315HPLTextBox(){
return RO0315HPLTextBox.getAttribute("value");
}

public void assertText_RO0315HPLTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO0315HPLTextBox.getText());
}

public boolean verifyText_RO0315HPLTextBox(String expectedValue){
if(RO0315HPLTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0315HPLTextBox(String attributeName, String expectedValue){
if(RO0315HPLTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0315HPLTextBox(WebDriver driver, Properties properties){
if (getElement_RO0315HPLTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0315HPLTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0315HPLTextBox(driver, properties)==null) return null;
}
RO0315HPLTextBox.isDisplayed();
return RO0315HPLTextBox;
}

public WebElement verifyEnabled_RO0315HPLTextBox(Properties properties) throws Exception {
try{
RO0315HPLTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0315HPLTextBox.isEnabled()) {
throw new Exception("RO0315HPLTextBox is not Enabled");
}
return RO0315HPLTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0315HPLTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0315HPLTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0315HPLTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0315HPLTextBox).perform();
RO0315HPLTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RO0315ProdAltIDTextBox(String expectedValue, long millis) throws Exception {
RO0315ProdAltIDTextBox.clear();
if(expectedValue.trim().length()>0){
RO0315ProdAltIDTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO0315ProdAltIDTextBox(Properties properties){
RO0315ProdAltIDTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0315ProdAltIDTextBox(Properties properties){
RO0315ProdAltIDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0315ProdAltIDTextBox(){
return RO0315ProdAltIDTextBox.getAttribute("value");
}

public void assertText_RO0315ProdAltIDTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO0315ProdAltIDTextBox.getText());
}

public boolean verifyText_RO0315ProdAltIDTextBox(String expectedValue){
if(RO0315ProdAltIDTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0315ProdAltIDTextBox(String attributeName, String expectedValue){
if(RO0315ProdAltIDTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0315ProdAltIDTextBox(WebDriver driver, Properties properties){
if (getElement_RO0315ProdAltIDTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0315ProdAltIDTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0315ProdAltIDTextBox(driver, properties)==null) return null;
}
RO0315ProdAltIDTextBox.isDisplayed();
return RO0315ProdAltIDTextBox;
}

public WebElement verifyEnabled_RO0315ProdAltIDTextBox(Properties properties) throws Exception {
try{
RO0315ProdAltIDTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0315ProdAltIDTextBox.isEnabled()) {
throw new Exception("RO0315ProdAltIDTextBox is not Enabled");
}
return RO0315ProdAltIDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0315ProdAltIDTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0315ProdAltIDTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0315ProdAltIDTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0315ProdAltIDTextBox).perform();
RO0315ProdAltIDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RO0315LotNumberTextBox(String expectedValue, long millis) throws Exception {
RO0315LotNumberTextBox.clear();
if(expectedValue.trim().length()>0){
RO0315LotNumberTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO0315LotNumberTextBox(Properties properties){
RO0315LotNumberTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0315LotNumberTextBox(Properties properties){
RO0315LotNumberTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0315LotNumberTextBox(){
return RO0315LotNumberTextBox.getAttribute("value");
}

public void assertText_RO0315LotNumberTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO0315LotNumberTextBox.getText());
}

public boolean verifyText_RO0315LotNumberTextBox(String expectedValue){
if(RO0315LotNumberTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0315LotNumberTextBox(String attributeName, String expectedValue){
if(RO0315LotNumberTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0315LotNumberTextBox(WebDriver driver, Properties properties){
if (getElement_RO0315LotNumberTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0315LotNumberTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0315LotNumberTextBox(driver, properties)==null) return null;
}
RO0315LotNumberTextBox.isDisplayed();
return RO0315LotNumberTextBox;
}

public WebElement verifyEnabled_RO0315LotNumberTextBox(Properties properties) throws Exception {
try{
RO0315LotNumberTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0315LotNumberTextBox.isEnabled()) {
throw new Exception("RO0315LotNumberTextBox is not Enabled");
}
return RO0315LotNumberTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0315LotNumberTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0315LotNumberTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0315LotNumberTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0315LotNumberTextBox).perform();
RO0315LotNumberTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0350ReportLabel(Properties properties){
RO0350ReportLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0350ReportLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0350ReportLabel).click(RO0350ReportLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0350ReportLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0350ReportLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0350ReportLabel(){
return RO0350ReportLabel.getText();
}

public void assertText_RO0350ReportLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0350ReportLabel.getText());
}

public boolean verifyText_RO0350ReportLabel(String expectedValue){
if(RO0350ReportLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0350ReportLabel(String attributeName, String expectedValue){
if(RO0350ReportLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0350ReportLabel(WebDriver driver, Properties properties){
if (getElement_RO0350ReportLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0350ReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0350ReportLabel(driver, properties)==null) return null;
}
RO0350ReportLabel.isDisplayed();
return RO0350ReportLabel;
}

public WebElement verifyEnabled_RO0350ReportLabel(Properties properties) throws Exception {
try{
RO0350ReportLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0350ReportLabel.isEnabled()) {
throw new Exception("RO0350ReportLabel is not Enabled");
}
return RO0350ReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0350ReportLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0350ReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0350ReportLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0350ReportLabel).perform();
RO0350ReportLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0350ReportOutputExcelRadioButton(String attributeName, String expectedValue){
if(RO0350ReportOutputExcelRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0350ReportOutputExcelRadioButton(WebDriver driver, Properties properties){
if (getElement_RO0350ReportOutputExcelRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0350ReportOutputExcelRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0350ReportOutputExcelRadioButton(driver, properties)==null) return null;
}
RO0350ReportOutputExcelRadioButton.isDisplayed();
return RO0350ReportOutputExcelRadioButton;
}

public WebElement verifyEnabled_RO0350ReportOutputExcelRadioButton(Properties properties) throws Exception {
try{
RO0350ReportOutputExcelRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0350ReportOutputExcelRadioButton.isEnabled()) {
throw new Exception("RO0350ReportOutputExcelRadioButton is not Enabled");
}
return RO0350ReportOutputExcelRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0350ReportOutputExcelRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0350ReportOutputExcelRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0350ReportOutputExcelRadioButton(Properties properties){
if(!RO0350ReportOutputExcelRadioButton.isSelected()){
RO0350ReportOutputExcelRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0350ReportOutputExcelRadioButton(){
return RO0350ReportOutputExcelRadioButton.isSelected();
}

public void fill_RO0350StartDateTextBox(String expectedValue, long millis) throws Exception {
RO0350StartDateTextBox.clear();
if(expectedValue.trim().length()>0){
RO0350StartDateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO0350StartDateTextBox(Properties properties){
RO0350StartDateTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0350StartDateTextBox(Properties properties){
RO0350StartDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0350StartDateTextBox(){
return RO0350StartDateTextBox.getAttribute("value");
}

public void assertText_RO0350StartDateTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO0350StartDateTextBox.getText());
}

public boolean verifyText_RO0350StartDateTextBox(String expectedValue){
if(RO0350StartDateTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0350StartDateTextBox(String attributeName, String expectedValue){
if(RO0350StartDateTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0350StartDateTextBox(WebDriver driver, Properties properties){
if (getElement_RO0350StartDateTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0350StartDateTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0350StartDateTextBox(driver, properties)==null) return null;
}
RO0350StartDateTextBox.isDisplayed();
return RO0350StartDateTextBox;
}

public WebElement verifyEnabled_RO0350StartDateTextBox(Properties properties) throws Exception {
try{
RO0350StartDateTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0350StartDateTextBox.isEnabled()) {
throw new Exception("RO0350StartDateTextBox is not Enabled");
}
return RO0350StartDateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0350StartDateTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0350StartDateTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0350StartDateTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0350StartDateTextBox).perform();
RO0350StartDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RO0350EndDateTextBox(String expectedValue, long millis) throws Exception {
RO0350EndDateTextBox.clear();
if(expectedValue.trim().length()>0){
RO0350EndDateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO0350EndDateTextBox(Properties properties){
RO0350EndDateTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0350EndDateTextBox(Properties properties){
RO0350EndDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0350EndDateTextBox(){
return RO0350EndDateTextBox.getAttribute("value");
}

public void assertText_RO0350EndDateTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO0350EndDateTextBox.getText());
}

public boolean verifyText_RO0350EndDateTextBox(String expectedValue){
if(RO0350EndDateTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0350EndDateTextBox(String attributeName, String expectedValue){
if(RO0350EndDateTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0350EndDateTextBox(WebDriver driver, Properties properties){
if (getElement_RO0350EndDateTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0350EndDateTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0350EndDateTextBox(driver, properties)==null) return null;
}
RO0350EndDateTextBox.isDisplayed();
return RO0350EndDateTextBox;
}

public WebElement verifyEnabled_RO0350EndDateTextBox(Properties properties) throws Exception {
try{
RO0350EndDateTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0350EndDateTextBox.isEnabled()) {
throw new Exception("RO0350EndDateTextBox is not Enabled");
}
return RO0350EndDateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0350EndDateTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0350EndDateTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0350EndDateTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0350EndDateTextBox).perform();
RO0350EndDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0365ReportLabel(Properties properties){
RO0365ReportLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0365ReportLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0365ReportLabel).click(RO0365ReportLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0365ReportLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0365ReportLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0365ReportLabel(){
return RO0365ReportLabel.getText();
}

public void assertText_RO0365ReportLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0365ReportLabel.getText());
}

public boolean verifyText_RO0365ReportLabel(String expectedValue){
if(RO0365ReportLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0365ReportLabel(String attributeName, String expectedValue){
if(RO0365ReportLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0365ReportLabel(WebDriver driver, Properties properties){
if (getElement_RO0365ReportLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0365ReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0365ReportLabel(driver, properties)==null) return null;
}
RO0365ReportLabel.isDisplayed();
return RO0365ReportLabel;
}

public WebElement verifyEnabled_RO0365ReportLabel(Properties properties) throws Exception {
try{
RO0365ReportLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0365ReportLabel.isEnabled()) {
throw new Exception("RO0365ReportLabel is not Enabled");
}
return RO0365ReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0365ReportLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0365ReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0365ReportLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0365ReportLabel).perform();
RO0365ReportLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0365ReportOutputExcelRadioButton(String attributeName, String expectedValue){
if(RO0365ReportOutputExcelRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0365ReportOutputExcelRadioButton(WebDriver driver, Properties properties){
if (getElement_RO0365ReportOutputExcelRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0365ReportOutputExcelRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0365ReportOutputExcelRadioButton(driver, properties)==null) return null;
}
RO0365ReportOutputExcelRadioButton.isDisplayed();
return RO0365ReportOutputExcelRadioButton;
}

public WebElement verifyEnabled_RO0365ReportOutputExcelRadioButton(Properties properties) throws Exception {
try{
RO0365ReportOutputExcelRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0365ReportOutputExcelRadioButton.isEnabled()) {
throw new Exception("RO0365ReportOutputExcelRadioButton is not Enabled");
}
return RO0365ReportOutputExcelRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0365ReportOutputExcelRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0365ReportOutputExcelRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0365ReportOutputExcelRadioButton(Properties properties){
if(!RO0365ReportOutputExcelRadioButton.isSelected()){
RO0365ReportOutputExcelRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0365ReportOutputExcelRadioButton(){
return RO0365ReportOutputExcelRadioButton.isSelected();
}

public void fill_RO0365StartDateTextBox(String expectedValue, long millis) throws Exception {
RO0365StartDateTextBox.clear();
if(expectedValue.trim().length()>0){
RO0365StartDateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO0365StartDateTextBox(Properties properties){
RO0365StartDateTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0365StartDateTextBox(Properties properties){
RO0365StartDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0365StartDateTextBox(){
return RO0365StartDateTextBox.getAttribute("value");
}

public void assertText_RO0365StartDateTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO0365StartDateTextBox.getText());
}

public boolean verifyText_RO0365StartDateTextBox(String expectedValue){
if(RO0365StartDateTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0365StartDateTextBox(String attributeName, String expectedValue){
if(RO0365StartDateTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0365StartDateTextBox(WebDriver driver, Properties properties){
if (getElement_RO0365StartDateTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0365StartDateTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0365StartDateTextBox(driver, properties)==null) return null;
}
RO0365StartDateTextBox.isDisplayed();
return RO0365StartDateTextBox;
}

public WebElement verifyEnabled_RO0365StartDateTextBox(Properties properties) throws Exception {
try{
RO0365StartDateTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0365StartDateTextBox.isEnabled()) {
throw new Exception("RO0365StartDateTextBox is not Enabled");
}
return RO0365StartDateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0365StartDateTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0365StartDateTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0365StartDateTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0365StartDateTextBox).perform();
RO0365StartDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RO0365EndDateTextBox(String expectedValue, long millis) throws Exception {
RO0365EndDateTextBox.clear();
if(expectedValue.trim().length()>0){
RO0365EndDateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO0365EndDateTextBox(Properties properties){
RO0365EndDateTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0365EndDateTextBox(Properties properties){
RO0365EndDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0365EndDateTextBox(){
return RO0365EndDateTextBox.getAttribute("value");
}

public void assertText_RO0365EndDateTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO0365EndDateTextBox.getText());
}

public boolean verifyText_RO0365EndDateTextBox(String expectedValue){
if(RO0365EndDateTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0365EndDateTextBox(String attributeName, String expectedValue){
if(RO0365EndDateTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0365EndDateTextBox(WebDriver driver, Properties properties){
if (getElement_RO0365EndDateTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0365EndDateTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0365EndDateTextBox(driver, properties)==null) return null;
}
RO0365EndDateTextBox.isDisplayed();
return RO0365EndDateTextBox;
}

public WebElement verifyEnabled_RO0365EndDateTextBox(Properties properties) throws Exception {
try{
RO0365EndDateTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0365EndDateTextBox.isEnabled()) {
throw new Exception("RO0365EndDateTextBox is not Enabled");
}
return RO0365EndDateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0365EndDateTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0365EndDateTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0365EndDateTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0365EndDateTextBox).perform();
RO0365EndDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0365PanoramaUserLabel(Properties properties){
RO0365PanoramaUserLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0365PanoramaUserLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0365PanoramaUserLabel).click(RO0365PanoramaUserLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0365PanoramaUserLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0365PanoramaUserLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0365PanoramaUserLabel(){
return RO0365PanoramaUserLabel.getText();
}

public void assertText_RO0365PanoramaUserLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0365PanoramaUserLabel.getText());
}

public boolean verifyText_RO0365PanoramaUserLabel(String expectedValue){
if(RO0365PanoramaUserLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0365PanoramaUserLabel(String attributeName, String expectedValue){
if(RO0365PanoramaUserLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0365PanoramaUserLabel(WebDriver driver, Properties properties){
if (getElement_RO0365PanoramaUserLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0365PanoramaUserLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0365PanoramaUserLabel(driver, properties)==null) return null;
}
RO0365PanoramaUserLabel.isDisplayed();
return RO0365PanoramaUserLabel;
}

public WebElement verifyEnabled_RO0365PanoramaUserLabel(Properties properties) throws Exception {
try{
RO0365PanoramaUserLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0365PanoramaUserLabel.isEnabled()) {
throw new Exception("RO0365PanoramaUserLabel is not Enabled");
}
return RO0365PanoramaUserLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0365PanoramaUserLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0365PanoramaUserLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0365PanoramaUserLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0365PanoramaUserLabel).perform();
RO0365PanoramaUserLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0365PanoramaUserList(String attributeName, String expectedValue){
if(RO0365PanoramaUserList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0365PanoramaUserList(WebDriver driver, Properties properties){
if (getElement_RO0365PanoramaUserList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0365PanoramaUserList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0365PanoramaUserList(driver, properties)==null) return null;
}
RO0365PanoramaUserList.isDisplayed();
return RO0365PanoramaUserList;
}

public WebElement verifyEnabled_RO0365PanoramaUserList(Properties properties) throws Exception {
try{
RO0365PanoramaUserList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0365PanoramaUserList.isEnabled()) {
throw new Exception("RO0365PanoramaUserList is not Enabled");
}
return RO0365PanoramaUserList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0365PanoramaUserList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0365PanoramaUserList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0365PanoramaUserList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0365PanoramaUserList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0365PanoramaUserList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0365PanoramaUserList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0370ReportLabel(Properties properties){
RO0370ReportLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0370ReportLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0370ReportLabel).click(RO0370ReportLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0370ReportLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0370ReportLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0370ReportLabel(){
return RO0370ReportLabel.getText();
}

public void assertText_RO0370ReportLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0370ReportLabel.getText());
}

public boolean verifyText_RO0370ReportLabel(String expectedValue){
if(RO0370ReportLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0370ReportLabel(String attributeName, String expectedValue){
if(RO0370ReportLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0370ReportLabel(WebDriver driver, Properties properties){
if (getElement_RO0370ReportLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0370ReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0370ReportLabel(driver, properties)==null) return null;
}
RO0370ReportLabel.isDisplayed();
return RO0370ReportLabel;
}

public WebElement verifyEnabled_RO0370ReportLabel(Properties properties) throws Exception {
try{
RO0370ReportLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0370ReportLabel.isEnabled()) {
throw new Exception("RO0370ReportLabel is not Enabled");
}
return RO0370ReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0370ReportLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0370ReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0370ReportLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0370ReportLabel).perform();
RO0370ReportLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0370ReportOutputPDFRadioButton(String attributeName, String expectedValue){
if(RO0370ReportOutputPDFRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0370ReportOutputPDFRadioButton(WebDriver driver, Properties properties){
if (getElement_RO0370ReportOutputPDFRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0370ReportOutputPDFRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0370ReportOutputPDFRadioButton(driver, properties)==null) return null;
}
RO0370ReportOutputPDFRadioButton.isDisplayed();
return RO0370ReportOutputPDFRadioButton;
}

public WebElement verifyEnabled_RO0370ReportOutputPDFRadioButton(Properties properties) throws Exception {
try{
RO0370ReportOutputPDFRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0370ReportOutputPDFRadioButton.isEnabled()) {
throw new Exception("RO0370ReportOutputPDFRadioButton is not Enabled");
}
return RO0370ReportOutputPDFRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0370ReportOutputPDFRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0370ReportOutputPDFRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0370ReportOutputPDFRadioButton(Properties properties){
if(!RO0370ReportOutputPDFRadioButton.isSelected()){
RO0370ReportOutputPDFRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0370ReportOutputPDFRadioButton(){
return RO0370ReportOutputPDFRadioButton.isSelected();
}

public boolean verifyAttribute_RO0370AvailableCatalogueCategoryList(String attributeName, String expectedValue){
if(RO0370AvailableCatalogueCategoryList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0370AvailableCatalogueCategoryList(WebDriver driver, Properties properties){
if (getElement_RO0370AvailableCatalogueCategoryList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0370AvailableCatalogueCategoryList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0370AvailableCatalogueCategoryList(driver, properties)==null) return null;
}
RO0370AvailableCatalogueCategoryList.isDisplayed();
return RO0370AvailableCatalogueCategoryList;
}

public WebElement verifyEnabled_RO0370AvailableCatalogueCategoryList(Properties properties) throws Exception {
try{
RO0370AvailableCatalogueCategoryList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0370AvailableCatalogueCategoryList.isEnabled()) {
throw new Exception("RO0370AvailableCatalogueCategoryList is not Enabled");
}
return RO0370AvailableCatalogueCategoryList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0370AvailableCatalogueCategoryList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0370AvailableCatalogueCategoryList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0370AvailableCatalogueCategoryList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0370AvailableCatalogueCategoryList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0370AvailableCatalogueCategoryList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0370AvailableCatalogueCategoryList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0370SelectedCatalogueCategoryList(String attributeName, String expectedValue){
if(RO0370SelectedCatalogueCategoryList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0370SelectedCatalogueCategoryList(WebDriver driver, Properties properties){
if (getElement_RO0370SelectedCatalogueCategoryList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0370SelectedCatalogueCategoryList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0370SelectedCatalogueCategoryList(driver, properties)==null) return null;
}
RO0370SelectedCatalogueCategoryList.isDisplayed();
return RO0370SelectedCatalogueCategoryList;
}

public WebElement verifyEnabled_RO0370SelectedCatalogueCategoryList(Properties properties) throws Exception {
try{
RO0370SelectedCatalogueCategoryList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0370SelectedCatalogueCategoryList.isEnabled()) {
throw new Exception("RO0370SelectedCatalogueCategoryList is not Enabled");
}
return RO0370SelectedCatalogueCategoryList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0370SelectedCatalogueCategoryList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0370SelectedCatalogueCategoryList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0370SelectedCatalogueCategoryList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0370SelectedCatalogueCategoryList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0370SelectedCatalogueCategoryList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0370SelectedCatalogueCategoryList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0370SelecteAllCatalogueCategoryButton(Properties properties){
RO0370SelecteAllCatalogueCategoryButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0370SelecteAllCatalogueCategoryButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0370SelecteAllCatalogueCategoryButton).click(RO0370SelecteAllCatalogueCategoryButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0370SelecteAllCatalogueCategoryButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0370SelecteAllCatalogueCategoryButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0370SelecteAllCatalogueCategoryButton(String attributeName, String expectedValue){
if(RO0370SelecteAllCatalogueCategoryButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0370SelecteAllCatalogueCategoryButton(WebDriver driver, Properties properties){
if (getElement_RO0370SelecteAllCatalogueCategoryButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0370SelecteAllCatalogueCategoryButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0370SelecteAllCatalogueCategoryButton(driver, properties)==null) return null;
}
RO0370SelecteAllCatalogueCategoryButton.isDisplayed();
return RO0370SelecteAllCatalogueCategoryButton;
}

public WebElement verifyEnabled_RO0370SelecteAllCatalogueCategoryButton(Properties properties) throws Exception {
try{
RO0370SelecteAllCatalogueCategoryButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0370SelecteAllCatalogueCategoryButton.isEnabled()) {
throw new Exception("RO0370SelecteAllCatalogueCategoryButton is not Enabled");
}
return RO0370SelecteAllCatalogueCategoryButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0370SelecteAllCatalogueCategoryButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0370SelecteAllCatalogueCategoryButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public boolean verifyAttribute_RO0370AvailableContractStatusList(String attributeName, String expectedValue){
if(RO0370AvailableContractStatusList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0370AvailableContractStatusList(WebDriver driver, Properties properties){
if (getElement_RO0370AvailableContractStatusList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0370AvailableContractStatusList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0370AvailableContractStatusList(driver, properties)==null) return null;
}
RO0370AvailableContractStatusList.isDisplayed();
return RO0370AvailableContractStatusList;
}

public WebElement verifyEnabled_RO0370AvailableContractStatusList(Properties properties) throws Exception {
try{
RO0370AvailableContractStatusList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0370AvailableContractStatusList.isEnabled()) {
throw new Exception("RO0370AvailableContractStatusList is not Enabled");
}
return RO0370AvailableContractStatusList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0370AvailableContractStatusList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0370AvailableContractStatusList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0370AvailableContractStatusList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0370AvailableContractStatusList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0370AvailableContractStatusList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0370AvailableContractStatusList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0370SelectedContractStatusList(String attributeName, String expectedValue){
if(RO0370SelectedContractStatusList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0370SelectedContractStatusList(WebDriver driver, Properties properties){
if (getElement_RO0370SelectedContractStatusList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0370SelectedContractStatusList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0370SelectedContractStatusList(driver, properties)==null) return null;
}
RO0370SelectedContractStatusList.isDisplayed();
return RO0370SelectedContractStatusList;
}

public WebElement verifyEnabled_RO0370SelectedContractStatusList(Properties properties) throws Exception {
try{
RO0370SelectedContractStatusList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0370SelectedContractStatusList.isEnabled()) {
throw new Exception("RO0370SelectedContractStatusList is not Enabled");
}
return RO0370SelectedContractStatusList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0370SelectedContractStatusList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0370SelectedContractStatusList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0370SelectedContractStatusList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0370SelectedContractStatusList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0370SelectedContractStatusList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0370SelectedContractStatusList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0370SelecteAllContractStatusButton(Properties properties){
RO0370SelecteAllContractStatusButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0370SelecteAllContractStatusButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0370SelecteAllContractStatusButton).click(RO0370SelecteAllContractStatusButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0370SelecteAllContractStatusButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0370SelecteAllContractStatusButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0370SelecteAllContractStatusButton(String attributeName, String expectedValue){
if(RO0370SelecteAllContractStatusButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0370SelecteAllContractStatusButton(WebDriver driver, Properties properties){
if (getElement_RO0370SelecteAllContractStatusButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0370SelecteAllContractStatusButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0370SelecteAllContractStatusButton(driver, properties)==null) return null;
}
RO0370SelecteAllContractStatusButton.isDisplayed();
return RO0370SelecteAllContractStatusButton;
}

public WebElement verifyEnabled_RO0370SelecteAllContractStatusButton(Properties properties) throws Exception {
try{
RO0370SelecteAllContractStatusButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0370SelecteAllContractStatusButton.isEnabled()) {
throw new Exception("RO0370SelecteAllContractStatusButton is not Enabled");
}
return RO0370SelecteAllContractStatusButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0370SelecteAllContractStatusButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0370SelecteAllContractStatusButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RO0374ReportLabel(Properties properties){
RO0374ReportLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0374ReportLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0374ReportLabel).click(RO0374ReportLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0374ReportLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0374ReportLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0374ReportLabel(){
return RO0374ReportLabel.getText();
}

public void assertText_RO0374ReportLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0374ReportLabel.getText());
}

public boolean verifyText_RO0374ReportLabel(String expectedValue){
if(RO0374ReportLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0374ReportLabel(String attributeName, String expectedValue){
if(RO0374ReportLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0374ReportLabel(WebDriver driver, Properties properties){
if (getElement_RO0374ReportLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0374ReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0374ReportLabel(driver, properties)==null) return null;
}
RO0374ReportLabel.isDisplayed();
return RO0374ReportLabel;
}

public WebElement verifyEnabled_RO0374ReportLabel(Properties properties) throws Exception {
try{
RO0374ReportLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0374ReportLabel.isEnabled()) {
throw new Exception("RO0374ReportLabel is not Enabled");
}
return RO0374ReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0374ReportLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0374ReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0374ReportLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0374ReportLabel).perform();
RO0374ReportLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0374ReportOutputPDFRadioButton(String attributeName, String expectedValue){
if(RO0374ReportOutputPDFRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0374ReportOutputPDFRadioButton(WebDriver driver, Properties properties){
if (getElement_RO0374ReportOutputPDFRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0374ReportOutputPDFRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0374ReportOutputPDFRadioButton(driver, properties)==null) return null;
}
RO0374ReportOutputPDFRadioButton.isDisplayed();
return RO0374ReportOutputPDFRadioButton;
}

public WebElement verifyEnabled_RO0374ReportOutputPDFRadioButton(Properties properties) throws Exception {
try{
RO0374ReportOutputPDFRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0374ReportOutputPDFRadioButton.isEnabled()) {
throw new Exception("RO0374ReportOutputPDFRadioButton is not Enabled");
}
return RO0374ReportOutputPDFRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0374ReportOutputPDFRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0374ReportOutputPDFRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0374ReportOutputPDFRadioButton(Properties properties){
if(!RO0374ReportOutputPDFRadioButton.isSelected()){
RO0374ReportOutputPDFRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0374ReportOutputPDFRadioButton(){
return RO0374ReportOutputPDFRadioButton.isSelected();
}

public void fill_RO0374ASCIDTextBox(String expectedValue, long millis) throws Exception {
RO0374ASCIDTextBox.clear();
if(expectedValue.trim().length()>0){
RO0374ASCIDTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO0374ASCIDTextBox(Properties properties){
RO0374ASCIDTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0374ASCIDTextBox(Properties properties){
RO0374ASCIDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0374ASCIDTextBox(){
return RO0374ASCIDTextBox.getAttribute("value");
}

public void assertText_RO0374ASCIDTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO0374ASCIDTextBox.getText());
}

public boolean verifyText_RO0374ASCIDTextBox(String expectedValue){
if(RO0374ASCIDTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0374ASCIDTextBox(String attributeName, String expectedValue){
if(RO0374ASCIDTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0374ASCIDTextBox(WebDriver driver, Properties properties){
if (getElement_RO0374ASCIDTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0374ASCIDTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0374ASCIDTextBox(driver, properties)==null) return null;
}
RO0374ASCIDTextBox.isDisplayed();
return RO0374ASCIDTextBox;
}

public WebElement verifyEnabled_RO0374ASCIDTextBox(Properties properties) throws Exception {
try{
RO0374ASCIDTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0374ASCIDTextBox.isEnabled()) {
throw new Exception("RO0374ASCIDTextBox is not Enabled");
}
return RO0374ASCIDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0374ASCIDTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0374ASCIDTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0374ASCIDTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0374ASCIDTextBox).perform();
RO0374ASCIDTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0380ReportLabel(Properties properties){
RO0380ReportLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0380ReportLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0380ReportLabel).click(RO0380ReportLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0380ReportLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0380ReportLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0380ReportLabel(){
return RO0380ReportLabel.getText();
}

public void assertText_RO0380ReportLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0380ReportLabel.getText());
}

public boolean verifyText_RO0380ReportLabel(String expectedValue){
if(RO0380ReportLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0380ReportLabel(String attributeName, String expectedValue){
if(RO0380ReportLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0380ReportLabel(WebDriver driver, Properties properties){
if (getElement_RO0380ReportLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0380ReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0380ReportLabel(driver, properties)==null) return null;
}
RO0380ReportLabel.isDisplayed();
return RO0380ReportLabel;
}

public WebElement verifyEnabled_RO0380ReportLabel(Properties properties) throws Exception {
try{
RO0380ReportLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0380ReportLabel.isEnabled()) {
throw new Exception("RO0380ReportLabel is not Enabled");
}
return RO0380ReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0380ReportLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0380ReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0380ReportLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0380ReportLabel).perform();
RO0380ReportLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0380ReportOutputPDFRadioButton(String attributeName, String expectedValue){
if(RO0380ReportOutputPDFRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0380ReportOutputPDFRadioButton(WebDriver driver, Properties properties){
if (getElement_RO0380ReportOutputPDFRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0380ReportOutputPDFRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0380ReportOutputPDFRadioButton(driver, properties)==null) return null;
}
RO0380ReportOutputPDFRadioButton.isDisplayed();
return RO0380ReportOutputPDFRadioButton;
}

public WebElement verifyEnabled_RO0380ReportOutputPDFRadioButton(Properties properties) throws Exception {
try{
RO0380ReportOutputPDFRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0380ReportOutputPDFRadioButton.isEnabled()) {
throw new Exception("RO0380ReportOutputPDFRadioButton is not Enabled");
}
return RO0380ReportOutputPDFRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0380ReportOutputPDFRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0380ReportOutputPDFRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0380ReportOutputPDFRadioButton(Properties properties){
if(!RO0380ReportOutputPDFRadioButton.isSelected()){
RO0380ReportOutputPDFRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0380ReportOutputPDFRadioButton(){
return RO0380ReportOutputPDFRadioButton.isSelected();
}

public void click_RO0380IncludeHPLLabel(Properties properties){
RO0380IncludeHPLLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0380IncludeHPLLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0380IncludeHPLLabel).click(RO0380IncludeHPLLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0380IncludeHPLLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0380IncludeHPLLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0380IncludeHPLLabel(){
return RO0380IncludeHPLLabel.getText();
}

public void assertText_RO0380IncludeHPLLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0380IncludeHPLLabel.getText());
}

public boolean verifyText_RO0380IncludeHPLLabel(String expectedValue){
if(RO0380IncludeHPLLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0380IncludeHPLLabel(String attributeName, String expectedValue){
if(RO0380IncludeHPLLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0380IncludeHPLLabel(WebDriver driver, Properties properties){
if (getElement_RO0380IncludeHPLLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0380IncludeHPLLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0380IncludeHPLLabel(driver, properties)==null) return null;
}
RO0380IncludeHPLLabel.isDisplayed();
return RO0380IncludeHPLLabel;
}

public WebElement verifyEnabled_RO0380IncludeHPLLabel(Properties properties) throws Exception {
try{
RO0380IncludeHPLLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0380IncludeHPLLabel.isEnabled()) {
throw new Exception("RO0380IncludeHPLLabel is not Enabled");
}
return RO0380IncludeHPLLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0380IncludeHPLLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0380IncludeHPLLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0380IncludeHPLLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0380IncludeHPLLabel).perform();
RO0380IncludeHPLLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0380IncludeHPLList(String attributeName, String expectedValue){
if(RO0380IncludeHPLList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0380IncludeHPLList(WebDriver driver, Properties properties){
if (getElement_RO0380IncludeHPLList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0380IncludeHPLList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0380IncludeHPLList(driver, properties)==null) return null;
}
RO0380IncludeHPLList.isDisplayed();
return RO0380IncludeHPLList;
}

public WebElement verifyEnabled_RO0380IncludeHPLList(Properties properties) throws Exception {
try{
RO0380IncludeHPLList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0380IncludeHPLList.isEnabled()) {
throw new Exception("RO0380IncludeHPLList is not Enabled");
}
return RO0380IncludeHPLList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0380IncludeHPLList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0380IncludeHPLList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0380IncludeHPLList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0380IncludeHPLList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0380IncludeHPLList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0380IncludeHPLList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0385ReportLabel(Properties properties){
RO0385ReportLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0385ReportLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0385ReportLabel).click(RO0385ReportLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0385ReportLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0385ReportLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0385ReportLabel(){
return RO0385ReportLabel.getText();
}

public void assertText_RO0385ReportLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0385ReportLabel.getText());
}

public boolean verifyText_RO0385ReportLabel(String expectedValue){
if(RO0385ReportLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0385ReportLabel(String attributeName, String expectedValue){
if(RO0385ReportLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0385ReportLabel(WebDriver driver, Properties properties){
if (getElement_RO0385ReportLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0385ReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0385ReportLabel(driver, properties)==null) return null;
}
RO0385ReportLabel.isDisplayed();
return RO0385ReportLabel;
}

public WebElement verifyEnabled_RO0385ReportLabel(Properties properties) throws Exception {
try{
RO0385ReportLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0385ReportLabel.isEnabled()) {
throw new Exception("RO0385ReportLabel is not Enabled");
}
return RO0385ReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0385ReportLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0385ReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0385ReportLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0385ReportLabel).perform();
RO0385ReportLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0385ReportOutputPDFRadioButton(String attributeName, String expectedValue){
if(RO0385ReportOutputPDFRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0385ReportOutputPDFRadioButton(WebDriver driver, Properties properties){
if (getElement_RO0385ReportOutputPDFRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0385ReportOutputPDFRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0385ReportOutputPDFRadioButton(driver, properties)==null) return null;
}
RO0385ReportOutputPDFRadioButton.isDisplayed();
return RO0385ReportOutputPDFRadioButton;
}

public WebElement verifyEnabled_RO0385ReportOutputPDFRadioButton(Properties properties) throws Exception {
try{
RO0385ReportOutputPDFRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0385ReportOutputPDFRadioButton.isEnabled()) {
throw new Exception("RO0385ReportOutputPDFRadioButton is not Enabled");
}
return RO0385ReportOutputPDFRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0385ReportOutputPDFRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0385ReportOutputPDFRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0385ReportOutputPDFRadioButton(Properties properties){
if(!RO0385ReportOutputPDFRadioButton.isSelected()){
RO0385ReportOutputPDFRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0385ReportOutputPDFRadioButton(){
return RO0385ReportOutputPDFRadioButton.isSelected();
}

public void click_RO0385ManufacturerLabel(Properties properties){
RO0385ManufacturerLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0385ManufacturerLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0385ManufacturerLabel).click(RO0385ManufacturerLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0385ManufacturerLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0385ManufacturerLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0385ManufacturerLabel(){
return RO0385ManufacturerLabel.getText();
}

public void assertText_RO0385ManufacturerLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0385ManufacturerLabel.getText());
}

public boolean verifyText_RO0385ManufacturerLabel(String expectedValue){
if(RO0385ManufacturerLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0385ManufacturerLabel(String attributeName, String expectedValue){
if(RO0385ManufacturerLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0385ManufacturerLabel(WebDriver driver, Properties properties){
if (getElement_RO0385ManufacturerLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0385ManufacturerLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0385ManufacturerLabel(driver, properties)==null) return null;
}
RO0385ManufacturerLabel.isDisplayed();
return RO0385ManufacturerLabel;
}

public WebElement verifyEnabled_RO0385ManufacturerLabel(Properties properties) throws Exception {
try{
RO0385ManufacturerLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0385ManufacturerLabel.isEnabled()) {
throw new Exception("RO0385ManufacturerLabel is not Enabled");
}
return RO0385ManufacturerLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0385ManufacturerLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0385ManufacturerLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0385ManufacturerLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0385ManufacturerLabel).perform();
RO0385ManufacturerLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0385ManufacturerList(String attributeName, String expectedValue){
if(RO0385ManufacturerList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0385ManufacturerList(WebDriver driver, Properties properties){
if (getElement_RO0385ManufacturerList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0385ManufacturerList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0385ManufacturerList(driver, properties)==null) return null;
}
RO0385ManufacturerList.isDisplayed();
return RO0385ManufacturerList;
}

public WebElement verifyEnabled_RO0385ManufacturerList(Properties properties) throws Exception {
try{
RO0385ManufacturerList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0385ManufacturerList.isEnabled()) {
throw new Exception("RO0385ManufacturerList is not Enabled");
}
return RO0385ManufacturerList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0385ManufacturerList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0385ManufacturerList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0385ManufacturerList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0385ManufacturerList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0385ManufacturerList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0385ManufacturerList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0385HPLTypeLabel(Properties properties){
RO0385HPLTypeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0385HPLTypeLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0385HPLTypeLabel).click(RO0385HPLTypeLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0385HPLTypeLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0385HPLTypeLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0385HPLTypeLabel(){
return RO0385HPLTypeLabel.getText();
}

public void assertText_RO0385HPLTypeLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0385HPLTypeLabel.getText());
}

public boolean verifyText_RO0385HPLTypeLabel(String expectedValue){
if(RO0385HPLTypeLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0385HPLTypeLabel(String attributeName, String expectedValue){
if(RO0385HPLTypeLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0385HPLTypeLabel(WebDriver driver, Properties properties){
if (getElement_RO0385HPLTypeLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0385HPLTypeLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0385HPLTypeLabel(driver, properties)==null) return null;
}
RO0385HPLTypeLabel.isDisplayed();
return RO0385HPLTypeLabel;
}

public WebElement verifyEnabled_RO0385HPLTypeLabel(Properties properties) throws Exception {
try{
RO0385HPLTypeLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0385HPLTypeLabel.isEnabled()) {
throw new Exception("RO0385HPLTypeLabel is not Enabled");
}
return RO0385HPLTypeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0385HPLTypeLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0385HPLTypeLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0385HPLTypeLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0385HPLTypeLabel).perform();
RO0385HPLTypeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0385HPLTypeList(String attributeName, String expectedValue){
if(RO0385HPLTypeList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0385HPLTypeList(WebDriver driver, Properties properties){
if (getElement_RO0385HPLTypeList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0385HPLTypeList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0385HPLTypeList(driver, properties)==null) return null;
}
RO0385HPLTypeList.isDisplayed();
return RO0385HPLTypeList;
}

public WebElement verifyEnabled_RO0385HPLTypeList(Properties properties) throws Exception {
try{
RO0385HPLTypeList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0385HPLTypeList.isEnabled()) {
throw new Exception("RO0385HPLTypeList is not Enabled");
}
return RO0385HPLTypeList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0385HPLTypeList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0385HPLTypeList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0385HPLTypeList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0385HPLTypeList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0385HPLTypeList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0385HPLTypeList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0385AvailableTradeNameList(String attributeName, String expectedValue){
if(RO0385AvailableTradeNameList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0385AvailableTradeNameList(WebDriver driver, Properties properties){
if (getElement_RO0385AvailableTradeNameList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0385AvailableTradeNameList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0385AvailableTradeNameList(driver, properties)==null) return null;
}
RO0385AvailableTradeNameList.isDisplayed();
return RO0385AvailableTradeNameList;
}

public WebElement verifyEnabled_RO0385AvailableTradeNameList(Properties properties) throws Exception {
try{
RO0385AvailableTradeNameList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0385AvailableTradeNameList.isEnabled()) {
throw new Exception("RO0385AvailableTradeNameList is not Enabled");
}
return RO0385AvailableTradeNameList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0385AvailableTradeNameList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0385AvailableTradeNameList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0385AvailableTradeNameList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0385AvailableTradeNameList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0385AvailableTradeNameList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0385AvailableTradeNameList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0385SelectedTradeNameList(String attributeName, String expectedValue){
if(RO0385SelectedTradeNameList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0385SelectedTradeNameList(WebDriver driver, Properties properties){
if (getElement_RO0385SelectedTradeNameList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0385SelectedTradeNameList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0385SelectedTradeNameList(driver, properties)==null) return null;
}
RO0385SelectedTradeNameList.isDisplayed();
return RO0385SelectedTradeNameList;
}

public WebElement verifyEnabled_RO0385SelectedTradeNameList(Properties properties) throws Exception {
try{
RO0385SelectedTradeNameList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0385SelectedTradeNameList.isEnabled()) {
throw new Exception("RO0385SelectedTradeNameList is not Enabled");
}
return RO0385SelectedTradeNameList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0385SelectedTradeNameList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0385SelectedTradeNameList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0385SelectedTradeNameList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0385SelectedTradeNameList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0385SelectedTradeNameList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0385SelectedTradeNameList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0385SelecteAllTradeNameButton(Properties properties){
RO0385SelecteAllTradeNameButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0385SelecteAllTradeNameButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0385SelecteAllTradeNameButton).click(RO0385SelecteAllTradeNameButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0385SelecteAllTradeNameButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0385SelecteAllTradeNameButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0385SelecteAllTradeNameButton(String attributeName, String expectedValue){
if(RO0385SelecteAllTradeNameButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0385SelecteAllTradeNameButton(WebDriver driver, Properties properties){
if (getElement_RO0385SelecteAllTradeNameButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0385SelecteAllTradeNameButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0385SelecteAllTradeNameButton(driver, properties)==null) return null;
}
RO0385SelecteAllTradeNameButton.isDisplayed();
return RO0385SelecteAllTradeNameButton;
}

public WebElement verifyEnabled_RO0385SelecteAllTradeNameButton(Properties properties) throws Exception {
try{
RO0385SelecteAllTradeNameButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0385SelecteAllTradeNameButton.isEnabled()) {
throw new Exception("RO0385SelecteAllTradeNameButton is not Enabled");
}
return RO0385SelecteAllTradeNameButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0385SelecteAllTradeNameButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0385SelecteAllTradeNameButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void fill_RO0385NotesTextBox(String expectedValue, long millis) throws Exception {
RO0385NotesTextBox.clear();
if(expectedValue.trim().length()>0){
RO0385NotesTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO0385NotesTextBox(Properties properties){
RO0385NotesTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0385NotesTextBox(Properties properties){
RO0385NotesTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0385NotesTextBox(){
return RO0385NotesTextBox.getAttribute("value");
}

public void assertText_RO0385NotesTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO0385NotesTextBox.getText());
}

public boolean verifyText_RO0385NotesTextBox(String expectedValue){
if(RO0385NotesTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0385NotesTextBox(String attributeName, String expectedValue){
if(RO0385NotesTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0385NotesTextBox(WebDriver driver, Properties properties){
if (getElement_RO0385NotesTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0385NotesTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0385NotesTextBox(driver, properties)==null) return null;
}
RO0385NotesTextBox.isDisplayed();
return RO0385NotesTextBox;
}

public WebElement verifyEnabled_RO0385NotesTextBox(Properties properties) throws Exception {
try{
RO0385NotesTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0385NotesTextBox.isEnabled()) {
throw new Exception("RO0385NotesTextBox is not Enabled");
}
return RO0385NotesTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0385NotesTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0385NotesTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0385NotesTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0385NotesTextBox).perform();
RO0385NotesTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0385LotStatusLabel(Properties properties){
RO0385LotStatusLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0385LotStatusLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0385LotStatusLabel).click(RO0385LotStatusLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0385LotStatusLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0385LotStatusLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0385LotStatusLabel(){
return RO0385LotStatusLabel.getText();
}

public void assertText_RO0385LotStatusLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0385LotStatusLabel.getText());
}

public boolean verifyText_RO0385LotStatusLabel(String expectedValue){
if(RO0385LotStatusLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0385LotStatusLabel(String attributeName, String expectedValue){
if(RO0385LotStatusLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0385LotStatusLabel(WebDriver driver, Properties properties){
if (getElement_RO0385LotStatusLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0385LotStatusLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0385LotStatusLabel(driver, properties)==null) return null;
}
RO0385LotStatusLabel.isDisplayed();
return RO0385LotStatusLabel;
}

public WebElement verifyEnabled_RO0385LotStatusLabel(Properties properties) throws Exception {
try{
RO0385LotStatusLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0385LotStatusLabel.isEnabled()) {
throw new Exception("RO0385LotStatusLabel is not Enabled");
}
return RO0385LotStatusLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0385LotStatusLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0385LotStatusLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0385LotStatusLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0385LotStatusLabel).perform();
RO0385LotStatusLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0385LotStatusList(String attributeName, String expectedValue){
if(RO0385LotStatusList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0385LotStatusList(WebDriver driver, Properties properties){
if (getElement_RO0385LotStatusList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0385LotStatusList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0385LotStatusList(driver, properties)==null) return null;
}
RO0385LotStatusList.isDisplayed();
return RO0385LotStatusList;
}

public WebElement verifyEnabled_RO0385LotStatusList(Properties properties) throws Exception {
try{
RO0385LotStatusList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0385LotStatusList.isEnabled()) {
throw new Exception("RO0385LotStatusList is not Enabled");
}
return RO0385LotStatusList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0385LotStatusList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0385LotStatusList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0385LotStatusList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0385LotStatusList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0385LotStatusList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0385LotStatusList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0387ReportLabel(Properties properties){
RO0387ReportLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0387ReportLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0387ReportLabel).click(RO0387ReportLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0387ReportLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0387ReportLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0387ReportLabel(){
return RO0387ReportLabel.getText();
}

public void assertText_RO0387ReportLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0387ReportLabel.getText());
}

public boolean verifyText_RO0387ReportLabel(String expectedValue){
if(RO0387ReportLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0387ReportLabel(String attributeName, String expectedValue){
if(RO0387ReportLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0387ReportLabel(WebDriver driver, Properties properties){
if (getElement_RO0387ReportLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0387ReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0387ReportLabel(driver, properties)==null) return null;
}
RO0387ReportLabel.isDisplayed();
return RO0387ReportLabel;
}

public WebElement verifyEnabled_RO0387ReportLabel(Properties properties) throws Exception {
try{
RO0387ReportLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0387ReportLabel.isEnabled()) {
throw new Exception("RO0387ReportLabel is not Enabled");
}
return RO0387ReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0387ReportLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0387ReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0387ReportLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0387ReportLabel).perform();
RO0387ReportLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0387ReportOutputPDFRadioButton(String attributeName, String expectedValue){
if(RO0387ReportOutputPDFRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0387ReportOutputPDFRadioButton(WebDriver driver, Properties properties){
if (getElement_RO0387ReportOutputPDFRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0387ReportOutputPDFRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0387ReportOutputPDFRadioButton(driver, properties)==null) return null;
}
RO0387ReportOutputPDFRadioButton.isDisplayed();
return RO0387ReportOutputPDFRadioButton;
}

public WebElement verifyEnabled_RO0387ReportOutputPDFRadioButton(Properties properties) throws Exception {
try{
RO0387ReportOutputPDFRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0387ReportOutputPDFRadioButton.isEnabled()) {
throw new Exception("RO0387ReportOutputPDFRadioButton is not Enabled");
}
return RO0387ReportOutputPDFRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0387ReportOutputPDFRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0387ReportOutputPDFRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0387ReportOutputPDFRadioButton(Properties properties){
if(!RO0387ReportOutputPDFRadioButton.isSelected()){
RO0387ReportOutputPDFRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0387ReportOutputPDFRadioButton(){
return RO0387ReportOutputPDFRadioButton.isSelected();
}

public void fill_RO0387StartDateTextBox(String expectedValue, long millis) throws Exception {
RO0387StartDateTextBox.clear();
if(expectedValue.trim().length()>0){
RO0387StartDateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO0387StartDateTextBox(Properties properties){
RO0387StartDateTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0387StartDateTextBox(Properties properties){
RO0387StartDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0387StartDateTextBox(){
return RO0387StartDateTextBox.getAttribute("value");
}

public void assertText_RO0387StartDateTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO0387StartDateTextBox.getText());
}

public boolean verifyText_RO0387StartDateTextBox(String expectedValue){
if(RO0387StartDateTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0387StartDateTextBox(String attributeName, String expectedValue){
if(RO0387StartDateTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0387StartDateTextBox(WebDriver driver, Properties properties){
if (getElement_RO0387StartDateTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0387StartDateTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0387StartDateTextBox(driver, properties)==null) return null;
}
RO0387StartDateTextBox.isDisplayed();
return RO0387StartDateTextBox;
}

public WebElement verifyEnabled_RO0387StartDateTextBox(Properties properties) throws Exception {
try{
RO0387StartDateTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0387StartDateTextBox.isEnabled()) {
throw new Exception("RO0387StartDateTextBox is not Enabled");
}
return RO0387StartDateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0387StartDateTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0387StartDateTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0387StartDateTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0387StartDateTextBox).perform();
RO0387StartDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RO0387EndDateTextBox(String expectedValue, long millis) throws Exception {
RO0387EndDateTextBox.clear();
if(expectedValue.trim().length()>0){
RO0387EndDateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO0387EndDateTextBox(Properties properties){
RO0387EndDateTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0387EndDateTextBox(Properties properties){
RO0387EndDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0387EndDateTextBox(){
return RO0387EndDateTextBox.getAttribute("value");
}

public void assertText_RO0387EndDateTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO0387EndDateTextBox.getText());
}

public boolean verifyText_RO0387EndDateTextBox(String expectedValue){
if(RO0387EndDateTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0387EndDateTextBox(String attributeName, String expectedValue){
if(RO0387EndDateTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0387EndDateTextBox(WebDriver driver, Properties properties){
if (getElement_RO0387EndDateTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0387EndDateTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0387EndDateTextBox(driver, properties)==null) return null;
}
RO0387EndDateTextBox.isDisplayed();
return RO0387EndDateTextBox;
}

public WebElement verifyEnabled_RO0387EndDateTextBox(Properties properties) throws Exception {
try{
RO0387EndDateTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0387EndDateTextBox.isEnabled()) {
throw new Exception("RO0387EndDateTextBox is not Enabled");
}
return RO0387EndDateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0387EndDateTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0387EndDateTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0387EndDateTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0387EndDateTextBox).perform();
RO0387EndDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0390ReportLabel(Properties properties){
RO0390ReportLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0390ReportLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0390ReportLabel).click(RO0390ReportLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0390ReportLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0390ReportLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0390ReportLabel(){
return RO0390ReportLabel.getText();
}

public void assertText_RO0390ReportLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0390ReportLabel.getText());
}

public boolean verifyText_RO0390ReportLabel(String expectedValue){
if(RO0390ReportLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0390ReportLabel(String attributeName, String expectedValue){
if(RO0390ReportLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0390ReportLabel(WebDriver driver, Properties properties){
if (getElement_RO0390ReportLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0390ReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0390ReportLabel(driver, properties)==null) return null;
}
RO0390ReportLabel.isDisplayed();
return RO0390ReportLabel;
}

public WebElement verifyEnabled_RO0390ReportLabel(Properties properties) throws Exception {
try{
RO0390ReportLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0390ReportLabel.isEnabled()) {
throw new Exception("RO0390ReportLabel is not Enabled");
}
return RO0390ReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0390ReportLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0390ReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0390ReportLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0390ReportLabel).perform();
RO0390ReportLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0390ReportOutputExcelRadioButton(String attributeName, String expectedValue){
if(RO0390ReportOutputExcelRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0390ReportOutputExcelRadioButton(WebDriver driver, Properties properties){
if (getElement_RO0390ReportOutputExcelRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0390ReportOutputExcelRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0390ReportOutputExcelRadioButton(driver, properties)==null) return null;
}
RO0390ReportOutputExcelRadioButton.isDisplayed();
return RO0390ReportOutputExcelRadioButton;
}

public WebElement verifyEnabled_RO0390ReportOutputExcelRadioButton(Properties properties) throws Exception {
try{
RO0390ReportOutputExcelRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0390ReportOutputExcelRadioButton.isEnabled()) {
throw new Exception("RO0390ReportOutputExcelRadioButton is not Enabled");
}
return RO0390ReportOutputExcelRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0390ReportOutputExcelRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0390ReportOutputExcelRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0390ReportOutputExcelRadioButton(Properties properties){
if(!RO0390ReportOutputExcelRadioButton.isSelected()){
RO0390ReportOutputExcelRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0390ReportOutputExcelRadioButton(){
return RO0390ReportOutputExcelRadioButton.isSelected();
}

public void fill_RO0390StartDateTextBox(String expectedValue, long millis) throws Exception {
RO0390StartDateTextBox.clear();
if(expectedValue.trim().length()>0){
RO0390StartDateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO0390StartDateTextBox(Properties properties){
RO0390StartDateTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0390StartDateTextBox(Properties properties){
RO0390StartDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0390StartDateTextBox(){
return RO0390StartDateTextBox.getAttribute("value");
}

public void assertText_RO0390StartDateTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO0390StartDateTextBox.getText());
}

public boolean verifyText_RO0390StartDateTextBox(String expectedValue){
if(RO0390StartDateTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0390StartDateTextBox(String attributeName, String expectedValue){
if(RO0390StartDateTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0390StartDateTextBox(WebDriver driver, Properties properties){
if (getElement_RO0390StartDateTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0390StartDateTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0390StartDateTextBox(driver, properties)==null) return null;
}
RO0390StartDateTextBox.isDisplayed();
return RO0390StartDateTextBox;
}

public WebElement verifyEnabled_RO0390StartDateTextBox(Properties properties) throws Exception {
try{
RO0390StartDateTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0390StartDateTextBox.isEnabled()) {
throw new Exception("RO0390StartDateTextBox is not Enabled");
}
return RO0390StartDateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0390StartDateTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0390StartDateTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0390StartDateTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0390StartDateTextBox).perform();
RO0390StartDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RO0390EndDateTextBox(String expectedValue, long millis) throws Exception {
RO0390EndDateTextBox.clear();
if(expectedValue.trim().length()>0){
RO0390EndDateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO0390EndDateTextBox(Properties properties){
RO0390EndDateTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0390EndDateTextBox(Properties properties){
RO0390EndDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0390EndDateTextBox(){
return RO0390EndDateTextBox.getAttribute("value");
}

public void assertText_RO0390EndDateTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO0390EndDateTextBox.getText());
}

public boolean verifyText_RO0390EndDateTextBox(String expectedValue){
if(RO0390EndDateTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0390EndDateTextBox(String attributeName, String expectedValue){
if(RO0390EndDateTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0390EndDateTextBox(WebDriver driver, Properties properties){
if (getElement_RO0390EndDateTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0390EndDateTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0390EndDateTextBox(driver, properties)==null) return null;
}
RO0390EndDateTextBox.isDisplayed();
return RO0390EndDateTextBox;
}

public WebElement verifyEnabled_RO0390EndDateTextBox(Properties properties) throws Exception {
try{
RO0390EndDateTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0390EndDateTextBox.isEnabled()) {
throw new Exception("RO0390EndDateTextBox is not Enabled");
}
return RO0390EndDateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0390EndDateTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0390EndDateTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0390EndDateTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0390EndDateTextBox).perform();
RO0390EndDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0390AvailableHPChartList(String attributeName, String expectedValue){
if(RO0390AvailableHPChartList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0390AvailableHPChartList(WebDriver driver, Properties properties){
if (getElement_RO0390AvailableHPChartList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0390AvailableHPChartList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0390AvailableHPChartList(driver, properties)==null) return null;
}
RO0390AvailableHPChartList.isDisplayed();
return RO0390AvailableHPChartList;
}

public WebElement verifyEnabled_RO0390AvailableHPChartList(Properties properties) throws Exception {
try{
RO0390AvailableHPChartList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0390AvailableHPChartList.isEnabled()) {
throw new Exception("RO0390AvailableHPChartList is not Enabled");
}
return RO0390AvailableHPChartList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0390AvailableHPChartList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0390AvailableHPChartList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0390AvailableHPChartList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0390AvailableHPChartList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0390AvailableHPChartList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0390AvailableHPChartList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0390SelectedHPChartList(String attributeName, String expectedValue){
if(RO0390SelectedHPChartList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0390SelectedHPChartList(WebDriver driver, Properties properties){
if (getElement_RO0390SelectedHPChartList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0390SelectedHPChartList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0390SelectedHPChartList(driver, properties)==null) return null;
}
RO0390SelectedHPChartList.isDisplayed();
return RO0390SelectedHPChartList;
}

public WebElement verifyEnabled_RO0390SelectedHPChartList(Properties properties) throws Exception {
try{
RO0390SelectedHPChartList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0390SelectedHPChartList.isEnabled()) {
throw new Exception("RO0390SelectedHPChartList is not Enabled");
}
return RO0390SelectedHPChartList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0390SelectedHPChartList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0390SelectedHPChartList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0390SelectedHPChartList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0390SelectedHPChartList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0390SelectedHPChartList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0390SelectedHPChartList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0390SelecteAllHPChartButton(Properties properties){
RO0390SelecteAllHPChartButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0390SelecteAllHPChartButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0390SelecteAllHPChartButton).click(RO0390SelecteAllHPChartButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0390SelecteAllHPChartButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0390SelecteAllHPChartButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0390SelecteAllHPChartButton(String attributeName, String expectedValue){
if(RO0390SelecteAllHPChartButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0390SelecteAllHPChartButton(WebDriver driver, Properties properties){
if (getElement_RO0390SelecteAllHPChartButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0390SelecteAllHPChartButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0390SelecteAllHPChartButton(driver, properties)==null) return null;
}
RO0390SelecteAllHPChartButton.isDisplayed();
return RO0390SelecteAllHPChartButton;
}

public WebElement verifyEnabled_RO0390SelecteAllHPChartButton(Properties properties) throws Exception {
try{
RO0390SelecteAllHPChartButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0390SelecteAllHPChartButton.isEnabled()) {
throw new Exception("RO0390SelecteAllHPChartButton is not Enabled");
}
return RO0390SelecteAllHPChartButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0390SelecteAllHPChartButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0390SelecteAllHPChartButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RO0390InvoiceStatusLabel(Properties properties){
RO0390InvoiceStatusLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0390InvoiceStatusLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0390InvoiceStatusLabel).click(RO0390InvoiceStatusLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0390InvoiceStatusLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0390InvoiceStatusLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0390InvoiceStatusLabel(){
return RO0390InvoiceStatusLabel.getText();
}

public void assertText_RO0390InvoiceStatusLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0390InvoiceStatusLabel.getText());
}

public boolean verifyText_RO0390InvoiceStatusLabel(String expectedValue){
if(RO0390InvoiceStatusLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0390InvoiceStatusLabel(String attributeName, String expectedValue){
if(RO0390InvoiceStatusLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0390InvoiceStatusLabel(WebDriver driver, Properties properties){
if (getElement_RO0390InvoiceStatusLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0390InvoiceStatusLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0390InvoiceStatusLabel(driver, properties)==null) return null;
}
RO0390InvoiceStatusLabel.isDisplayed();
return RO0390InvoiceStatusLabel;
}

public WebElement verifyEnabled_RO0390InvoiceStatusLabel(Properties properties) throws Exception {
try{
RO0390InvoiceStatusLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0390InvoiceStatusLabel.isEnabled()) {
throw new Exception("RO0390InvoiceStatusLabel is not Enabled");
}
return RO0390InvoiceStatusLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0390InvoiceStatusLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0390InvoiceStatusLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0390InvoiceStatusLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0390InvoiceStatusLabel).perform();
RO0390InvoiceStatusLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0390InvoiceStatusList(String attributeName, String expectedValue){
if(RO0390InvoiceStatusList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0390InvoiceStatusList(WebDriver driver, Properties properties){
if (getElement_RO0390InvoiceStatusList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0390InvoiceStatusList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0390InvoiceStatusList(driver, properties)==null) return null;
}
RO0390InvoiceStatusList.isDisplayed();
return RO0390InvoiceStatusList;
}

public WebElement verifyEnabled_RO0390InvoiceStatusList(Properties properties) throws Exception {
try{
RO0390InvoiceStatusList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0390InvoiceStatusList.isEnabled()) {
throw new Exception("RO0390InvoiceStatusList is not Enabled");
}
return RO0390InvoiceStatusList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0390InvoiceStatusList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0390InvoiceStatusList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0390InvoiceStatusList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0390InvoiceStatusList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0390InvoiceStatusList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0390InvoiceStatusList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0390TransactionLabel(Properties properties){
RO0390TransactionLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0390TransactionLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0390TransactionLabel).click(RO0390TransactionLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0390TransactionLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0390TransactionLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0390TransactionLabel(){
return RO0390TransactionLabel.getText();
}

public void assertText_RO0390TransactionLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0390TransactionLabel.getText());
}

public boolean verifyText_RO0390TransactionLabel(String expectedValue){
if(RO0390TransactionLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0390TransactionLabel(String attributeName, String expectedValue){
if(RO0390TransactionLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0390TransactionLabel(WebDriver driver, Properties properties){
if (getElement_RO0390TransactionLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0390TransactionLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0390TransactionLabel(driver, properties)==null) return null;
}
RO0390TransactionLabel.isDisplayed();
return RO0390TransactionLabel;
}

public WebElement verifyEnabled_RO0390TransactionLabel(Properties properties) throws Exception {
try{
RO0390TransactionLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0390TransactionLabel.isEnabled()) {
throw new Exception("RO0390TransactionLabel is not Enabled");
}
return RO0390TransactionLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0390TransactionLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0390TransactionLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0390TransactionLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0390TransactionLabel).perform();
RO0390TransactionLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0390TransactionList(String attributeName, String expectedValue){
if(RO0390TransactionList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0390TransactionList(WebDriver driver, Properties properties){
if (getElement_RO0390TransactionList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0390TransactionList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0390TransactionList(driver, properties)==null) return null;
}
RO0390TransactionList.isDisplayed();
return RO0390TransactionList;
}

public WebElement verifyEnabled_RO0390TransactionList(Properties properties) throws Exception {
try{
RO0390TransactionList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0390TransactionList.isEnabled()) {
throw new Exception("RO0390TransactionList is not Enabled");
}
return RO0390TransactionList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0390TransactionList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0390TransactionList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0390TransactionList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0390TransactionList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0390TransactionList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0390TransactionList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0400ReportLabel(Properties properties){
RO0400ReportLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0400ReportLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0400ReportLabel).click(RO0400ReportLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0400ReportLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0400ReportLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0400ReportLabel(){
return RO0400ReportLabel.getText();
}

public void assertText_RO0400ReportLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0400ReportLabel.getText());
}

public boolean verifyText_RO0400ReportLabel(String expectedValue){
if(RO0400ReportLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0400ReportLabel(String attributeName, String expectedValue){
if(RO0400ReportLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0400ReportLabel(WebDriver driver, Properties properties){
if (getElement_RO0400ReportLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0400ReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0400ReportLabel(driver, properties)==null) return null;
}
RO0400ReportLabel.isDisplayed();
return RO0400ReportLabel;
}

public WebElement verifyEnabled_RO0400ReportLabel(Properties properties) throws Exception {
try{
RO0400ReportLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0400ReportLabel.isEnabled()) {
throw new Exception("RO0400ReportLabel is not Enabled");
}
return RO0400ReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0400ReportLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0400ReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0400ReportLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0400ReportLabel).perform();
RO0400ReportLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0400ReportOutputPDFRadioButton(String attributeName, String expectedValue){
if(RO0400ReportOutputPDFRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0400ReportOutputPDFRadioButton(WebDriver driver, Properties properties){
if (getElement_RO0400ReportOutputPDFRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0400ReportOutputPDFRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0400ReportOutputPDFRadioButton(driver, properties)==null) return null;
}
RO0400ReportOutputPDFRadioButton.isDisplayed();
return RO0400ReportOutputPDFRadioButton;
}

public WebElement verifyEnabled_RO0400ReportOutputPDFRadioButton(Properties properties) throws Exception {
try{
RO0400ReportOutputPDFRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0400ReportOutputPDFRadioButton.isEnabled()) {
throw new Exception("RO0400ReportOutputPDFRadioButton is not Enabled");
}
return RO0400ReportOutputPDFRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0400ReportOutputPDFRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0400ReportOutputPDFRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0400ReportOutputPDFRadioButton(Properties properties){
if(!RO0400ReportOutputPDFRadioButton.isSelected()){
RO0400ReportOutputPDFRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0400ReportOutputPDFRadioButton(){
return RO0400ReportOutputPDFRadioButton.isSelected();
}

public void fill_RO0400SPRNumberTextBox(String expectedValue, long millis) throws Exception {
RO0400SPRNumberTextBox.clear();
if(expectedValue.trim().length()>0){
RO0400SPRNumberTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO0400SPRNumberTextBox(Properties properties){
RO0400SPRNumberTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0400SPRNumberTextBox(Properties properties){
RO0400SPRNumberTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0400SPRNumberTextBox(){
return RO0400SPRNumberTextBox.getAttribute("value");
}

public void assertText_RO0400SPRNumberTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO0400SPRNumberTextBox.getText());
}

public boolean verifyText_RO0400SPRNumberTextBox(String expectedValue){
if(RO0400SPRNumberTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0400SPRNumberTextBox(String attributeName, String expectedValue){
if(RO0400SPRNumberTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0400SPRNumberTextBox(WebDriver driver, Properties properties){
if (getElement_RO0400SPRNumberTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0400SPRNumberTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0400SPRNumberTextBox(driver, properties)==null) return null;
}
RO0400SPRNumberTextBox.isDisplayed();
return RO0400SPRNumberTextBox;
}

public WebElement verifyEnabled_RO0400SPRNumberTextBox(Properties properties) throws Exception {
try{
RO0400SPRNumberTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0400SPRNumberTextBox.isEnabled()) {
throw new Exception("RO0400SPRNumberTextBox is not Enabled");
}
return RO0400SPRNumberTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0400SPRNumberTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0400SPRNumberTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0400SPRNumberTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0400SPRNumberTextBox).perform();
RO0400SPRNumberTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0410ReportLabel(Properties properties){
RO0410ReportLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0410ReportLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0410ReportLabel).click(RO0410ReportLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0410ReportLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0410ReportLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0410ReportLabel(){
return RO0410ReportLabel.getText();
}

public void assertText_RO0410ReportLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0410ReportLabel.getText());
}

public boolean verifyText_RO0410ReportLabel(String expectedValue){
if(RO0410ReportLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0410ReportLabel(String attributeName, String expectedValue){
if(RO0410ReportLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0410ReportLabel(WebDriver driver, Properties properties){
if (getElement_RO0410ReportLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0410ReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0410ReportLabel(driver, properties)==null) return null;
}
RO0410ReportLabel.isDisplayed();
return RO0410ReportLabel;
}

public WebElement verifyEnabled_RO0410ReportLabel(Properties properties) throws Exception {
try{
RO0410ReportLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0410ReportLabel.isEnabled()) {
throw new Exception("RO0410ReportLabel is not Enabled");
}
return RO0410ReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0410ReportLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0410ReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0410ReportLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0410ReportLabel).perform();
RO0410ReportLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0410ReportOutputPDFRadioButton(String attributeName, String expectedValue){
if(RO0410ReportOutputPDFRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0410ReportOutputPDFRadioButton(WebDriver driver, Properties properties){
if (getElement_RO0410ReportOutputPDFRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0410ReportOutputPDFRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0410ReportOutputPDFRadioButton(driver, properties)==null) return null;
}
RO0410ReportOutputPDFRadioButton.isDisplayed();
return RO0410ReportOutputPDFRadioButton;
}

public WebElement verifyEnabled_RO0410ReportOutputPDFRadioButton(Properties properties) throws Exception {
try{
RO0410ReportOutputPDFRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0410ReportOutputPDFRadioButton.isEnabled()) {
throw new Exception("RO0410ReportOutputPDFRadioButton is not Enabled");
}
return RO0410ReportOutputPDFRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0410ReportOutputPDFRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0410ReportOutputPDFRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0410ReportOutputPDFRadioButton(Properties properties){
if(!RO0410ReportOutputPDFRadioButton.isSelected()){
RO0410ReportOutputPDFRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0410ReportOutputPDFRadioButton(){
return RO0410ReportOutputPDFRadioButton.isSelected();
}

public void fill_RO0410PONumberTextBox(String expectedValue, long millis) throws Exception {
RO0410PONumberTextBox.clear();
if(expectedValue.trim().length()>0){
RO0410PONumberTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO0410PONumberTextBox(Properties properties){
RO0410PONumberTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0410PONumberTextBox(Properties properties){
RO0410PONumberTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0410PONumberTextBox(){
return RO0410PONumberTextBox.getAttribute("value");
}

public void assertText_RO0410PONumberTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO0410PONumberTextBox.getText());
}

public boolean verifyText_RO0410PONumberTextBox(String expectedValue){
if(RO0410PONumberTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0410PONumberTextBox(String attributeName, String expectedValue){
if(RO0410PONumberTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0410PONumberTextBox(WebDriver driver, Properties properties){
if (getElement_RO0410PONumberTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0410PONumberTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0410PONumberTextBox(driver, properties)==null) return null;
}
RO0410PONumberTextBox.isDisplayed();
return RO0410PONumberTextBox;
}

public WebElement verifyEnabled_RO0410PONumberTextBox(Properties properties) throws Exception {
try{
RO0410PONumberTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0410PONumberTextBox.isEnabled()) {
throw new Exception("RO0410PONumberTextBox is not Enabled");
}
return RO0410PONumberTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0410PONumberTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0410PONumberTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0410PONumberTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0410PONumberTextBox).perform();
RO0410PONumberTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0420ReportLabel(Properties properties){
RO0420ReportLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0420ReportLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0420ReportLabel).click(RO0420ReportLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0420ReportLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0420ReportLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0420ReportLabel(){
return RO0420ReportLabel.getText();
}

public void assertText_RO0420ReportLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0420ReportLabel.getText());
}

public boolean verifyText_RO0420ReportLabel(String expectedValue){
if(RO0420ReportLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0420ReportLabel(String attributeName, String expectedValue){
if(RO0420ReportLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0420ReportLabel(WebDriver driver, Properties properties){
if (getElement_RO0420ReportLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0420ReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0420ReportLabel(driver, properties)==null) return null;
}
RO0420ReportLabel.isDisplayed();
return RO0420ReportLabel;
}

public WebElement verifyEnabled_RO0420ReportLabel(Properties properties) throws Exception {
try{
RO0420ReportLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0420ReportLabel.isEnabled()) {
throw new Exception("RO0420ReportLabel is not Enabled");
}
return RO0420ReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0420ReportLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0420ReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0420ReportLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0420ReportLabel).perform();
RO0420ReportLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0420ReportOutputPDFRadioButton(String attributeName, String expectedValue){
if(RO0420ReportOutputPDFRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0420ReportOutputPDFRadioButton(WebDriver driver, Properties properties){
if (getElement_RO0420ReportOutputPDFRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0420ReportOutputPDFRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0420ReportOutputPDFRadioButton(driver, properties)==null) return null;
}
RO0420ReportOutputPDFRadioButton.isDisplayed();
return RO0420ReportOutputPDFRadioButton;
}

public WebElement verifyEnabled_RO0420ReportOutputPDFRadioButton(Properties properties) throws Exception {
try{
RO0420ReportOutputPDFRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0420ReportOutputPDFRadioButton.isEnabled()) {
throw new Exception("RO0420ReportOutputPDFRadioButton is not Enabled");
}
return RO0420ReportOutputPDFRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0420ReportOutputPDFRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0420ReportOutputPDFRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0420ReportOutputPDFRadioButton(Properties properties){
if(!RO0420ReportOutputPDFRadioButton.isSelected()){
RO0420ReportOutputPDFRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0420ReportOutputPDFRadioButton(){
return RO0420ReportOutputPDFRadioButton.isSelected();
}

public void fill_RO0420ProdDeliveryRequestNumberTextBox(String expectedValue, long millis) throws Exception {
RO0420ProdDeliveryRequestNumberTextBox.clear();
if(expectedValue.trim().length()>0){
RO0420ProdDeliveryRequestNumberTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO0420ProdDeliveryRequestNumberTextBox(Properties properties){
RO0420ProdDeliveryRequestNumberTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0420ProdDeliveryRequestNumberTextBox(Properties properties){
RO0420ProdDeliveryRequestNumberTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0420ProdDeliveryRequestNumberTextBox(){
return RO0420ProdDeliveryRequestNumberTextBox.getAttribute("value");
}

public void assertText_RO0420ProdDeliveryRequestNumberTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO0420ProdDeliveryRequestNumberTextBox.getText());
}

public boolean verifyText_RO0420ProdDeliveryRequestNumberTextBox(String expectedValue){
if(RO0420ProdDeliveryRequestNumberTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0420ProdDeliveryRequestNumberTextBox(String attributeName, String expectedValue){
if(RO0420ProdDeliveryRequestNumberTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0420ProdDeliveryRequestNumberTextBox(WebDriver driver, Properties properties){
if (getElement_RO0420ProdDeliveryRequestNumberTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0420ProdDeliveryRequestNumberTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0420ProdDeliveryRequestNumberTextBox(driver, properties)==null) return null;
}
RO0420ProdDeliveryRequestNumberTextBox.isDisplayed();
return RO0420ProdDeliveryRequestNumberTextBox;
}

public WebElement verifyEnabled_RO0420ProdDeliveryRequestNumberTextBox(Properties properties) throws Exception {
try{
RO0420ProdDeliveryRequestNumberTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0420ProdDeliveryRequestNumberTextBox.isEnabled()) {
throw new Exception("RO0420ProdDeliveryRequestNumberTextBox is not Enabled");
}
return RO0420ProdDeliveryRequestNumberTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0420ProdDeliveryRequestNumberTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0420ProdDeliveryRequestNumberTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0420ProdDeliveryRequestNumberTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0420ProdDeliveryRequestNumberTextBox).perform();
RO0420ProdDeliveryRequestNumberTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0430ReportLabel(Properties properties){
RO0430ReportLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0430ReportLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0430ReportLabel).click(RO0430ReportLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0430ReportLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0430ReportLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0430ReportLabel(){
return RO0430ReportLabel.getText();
}

public void assertText_RO0430ReportLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0430ReportLabel.getText());
}

public boolean verifyText_RO0430ReportLabel(String expectedValue){
if(RO0430ReportLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0430ReportLabel(String attributeName, String expectedValue){
if(RO0430ReportLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0430ReportLabel(WebDriver driver, Properties properties){
if (getElement_RO0430ReportLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0430ReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0430ReportLabel(driver, properties)==null) return null;
}
RO0430ReportLabel.isDisplayed();
return RO0430ReportLabel;
}

public WebElement verifyEnabled_RO0430ReportLabel(Properties properties) throws Exception {
try{
RO0430ReportLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0430ReportLabel.isEnabled()) {
throw new Exception("RO0430ReportLabel is not Enabled");
}
return RO0430ReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0430ReportLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0430ReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0430ReportLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0430ReportLabel).perform();
RO0430ReportLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0430ReportOutputPDFRadioButton(String attributeName, String expectedValue){
if(RO0430ReportOutputPDFRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0430ReportOutputPDFRadioButton(WebDriver driver, Properties properties){
if (getElement_RO0430ReportOutputPDFRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0430ReportOutputPDFRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0430ReportOutputPDFRadioButton(driver, properties)==null) return null;
}
RO0430ReportOutputPDFRadioButton.isDisplayed();
return RO0430ReportOutputPDFRadioButton;
}

public WebElement verifyEnabled_RO0430ReportOutputPDFRadioButton(Properties properties) throws Exception {
try{
RO0430ReportOutputPDFRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0430ReportOutputPDFRadioButton.isEnabled()) {
throw new Exception("RO0430ReportOutputPDFRadioButton is not Enabled");
}
return RO0430ReportOutputPDFRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0430ReportOutputPDFRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0430ReportOutputPDFRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0430ReportOutputPDFRadioButton(Properties properties){
if(!RO0430ReportOutputPDFRadioButton.isSelected()){
RO0430ReportOutputPDFRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0430ReportOutputPDFRadioButton(){
return RO0430ReportOutputPDFRadioButton.isSelected();
}

public boolean verifyAttribute_RO0430ReportOutputExcelRadioButton(String attributeName, String expectedValue){
if(RO0430ReportOutputExcelRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0430ReportOutputExcelRadioButton(WebDriver driver, Properties properties){
if (getElement_RO0430ReportOutputExcelRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0430ReportOutputExcelRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0430ReportOutputExcelRadioButton(driver, properties)==null) return null;
}
RO0430ReportOutputExcelRadioButton.isDisplayed();
return RO0430ReportOutputExcelRadioButton;
}

public WebElement verifyEnabled_RO0430ReportOutputExcelRadioButton(Properties properties) throws Exception {
try{
RO0430ReportOutputExcelRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0430ReportOutputExcelRadioButton.isEnabled()) {
throw new Exception("RO0430ReportOutputExcelRadioButton is not Enabled");
}
return RO0430ReportOutputExcelRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0430ReportOutputExcelRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0430ReportOutputExcelRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0430ReportOutputExcelRadioButton(Properties properties){
if(!RO0430ReportOutputExcelRadioButton.isSelected()){
RO0430ReportOutputExcelRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0430ReportOutputExcelRadioButton(){
return RO0430ReportOutputExcelRadioButton.isSelected();
}

public void fill_RO0430StartDateTextBox(String expectedValue, long millis) throws Exception {
RO0430StartDateTextBox.clear();
if(expectedValue.trim().length()>0){
RO0430StartDateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO0430StartDateTextBox(Properties properties){
RO0430StartDateTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0430StartDateTextBox(Properties properties){
RO0430StartDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0430StartDateTextBox(){
return RO0430StartDateTextBox.getAttribute("value");
}

public void assertText_RO0430StartDateTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO0430StartDateTextBox.getText());
}

public boolean verifyText_RO0430StartDateTextBox(String expectedValue){
if(RO0430StartDateTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0430StartDateTextBox(String attributeName, String expectedValue){
if(RO0430StartDateTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0430StartDateTextBox(WebDriver driver, Properties properties){
if (getElement_RO0430StartDateTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0430StartDateTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0430StartDateTextBox(driver, properties)==null) return null;
}
RO0430StartDateTextBox.isDisplayed();
return RO0430StartDateTextBox;
}

public WebElement verifyEnabled_RO0430StartDateTextBox(Properties properties) throws Exception {
try{
RO0430StartDateTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0430StartDateTextBox.isEnabled()) {
throw new Exception("RO0430StartDateTextBox is not Enabled");
}
return RO0430StartDateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0430StartDateTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0430StartDateTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0430StartDateTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0430StartDateTextBox).perform();
RO0430StartDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RO0430EndDateTextBox(String expectedValue, long millis) throws Exception {
RO0430EndDateTextBox.clear();
if(expectedValue.trim().length()>0){
RO0430EndDateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO0430EndDateTextBox(Properties properties){
RO0430EndDateTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0430EndDateTextBox(Properties properties){
RO0430EndDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0430EndDateTextBox(){
return RO0430EndDateTextBox.getAttribute("value");
}

public void assertText_RO0430EndDateTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO0430EndDateTextBox.getText());
}

public boolean verifyText_RO0430EndDateTextBox(String expectedValue){
if(RO0430EndDateTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0430EndDateTextBox(String attributeName, String expectedValue){
if(RO0430EndDateTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0430EndDateTextBox(WebDriver driver, Properties properties){
if (getElement_RO0430EndDateTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0430EndDateTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0430EndDateTextBox(driver, properties)==null) return null;
}
RO0430EndDateTextBox.isDisplayed();
return RO0430EndDateTextBox;
}

public WebElement verifyEnabled_RO0430EndDateTextBox(Properties properties) throws Exception {
try{
RO0430EndDateTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0430EndDateTextBox.isEnabled()) {
throw new Exception("RO0430EndDateTextBox is not Enabled");
}
return RO0430EndDateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0430EndDateTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0430EndDateTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0430EndDateTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0430EndDateTextBox).perform();
RO0430EndDateTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0440ReportLabel(Properties properties){
RO0440ReportLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0440ReportLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0440ReportLabel).click(RO0440ReportLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0440ReportLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0440ReportLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0440ReportLabel(){
return RO0440ReportLabel.getText();
}

public void assertText_RO0440ReportLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO0440ReportLabel.getText());
}

public boolean verifyText_RO0440ReportLabel(String expectedValue){
if(RO0440ReportLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0440ReportLabel(String attributeName, String expectedValue){
if(RO0440ReportLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0440ReportLabel(WebDriver driver, Properties properties){
if (getElement_RO0440ReportLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0440ReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0440ReportLabel(driver, properties)==null) return null;
}
RO0440ReportLabel.isDisplayed();
return RO0440ReportLabel;
}

public WebElement verifyEnabled_RO0440ReportLabel(Properties properties) throws Exception {
try{
RO0440ReportLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0440ReportLabel.isEnabled()) {
throw new Exception("RO0440ReportLabel is not Enabled");
}
return RO0440ReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0440ReportLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0440ReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0440ReportLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0440ReportLabel).perform();
RO0440ReportLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0440ReportOutputPDFRadioButton(String attributeName, String expectedValue){
if(RO0440ReportOutputPDFRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0440ReportOutputPDFRadioButton(WebDriver driver, Properties properties){
if (getElement_RO0440ReportOutputPDFRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0440ReportOutputPDFRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0440ReportOutputPDFRadioButton(driver, properties)==null) return null;
}
RO0440ReportOutputPDFRadioButton.isDisplayed();
return RO0440ReportOutputPDFRadioButton;
}

public WebElement verifyEnabled_RO0440ReportOutputPDFRadioButton(Properties properties) throws Exception {
try{
RO0440ReportOutputPDFRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0440ReportOutputPDFRadioButton.isEnabled()) {
throw new Exception("RO0440ReportOutputPDFRadioButton is not Enabled");
}
return RO0440ReportOutputPDFRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0440ReportOutputPDFRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0440ReportOutputPDFRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0440ReportOutputPDFRadioButton(Properties properties){
if(!RO0440ReportOutputPDFRadioButton.isSelected()){
RO0440ReportOutputPDFRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0440ReportOutputPDFRadioButton(){
return RO0440ReportOutputPDFRadioButton.isSelected();
}

public void fill_RO0440PDRNumberTextBox(String expectedValue, long millis) throws Exception {
RO0440PDRNumberTextBox.clear();
if(expectedValue.trim().length()>0){
RO0440PDRNumberTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO0440PDRNumberTextBox(Properties properties){
RO0440PDRNumberTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO0440PDRNumberTextBox(Properties properties){
RO0440PDRNumberTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO0440PDRNumberTextBox(){
return RO0440PDRNumberTextBox.getAttribute("value");
}

public void assertText_RO0440PDRNumberTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO0440PDRNumberTextBox.getText());
}

public boolean verifyText_RO0440PDRNumberTextBox(String expectedValue){
if(RO0440PDRNumberTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO0440PDRNumberTextBox(String attributeName, String expectedValue){
if(RO0440PDRNumberTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0440PDRNumberTextBox(WebDriver driver, Properties properties){
if (getElement_RO0440PDRNumberTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO0440PDRNumberTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO0440PDRNumberTextBox(driver, properties)==null) return null;
}
RO0440PDRNumberTextBox.isDisplayed();
return RO0440PDRNumberTextBox;
}

public WebElement verifyEnabled_RO0440PDRNumberTextBox(Properties properties) throws Exception {
try{
RO0440PDRNumberTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO0440PDRNumberTextBox.isEnabled()) {
throw new Exception("RO0440PDRNumberTextBox is not Enabled");
}
return RO0440PDRNumberTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0440PDRNumberTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO0440PDRNumberTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0440PDRNumberTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO0440PDRNumberTextBox).perform();
RO0440PDRNumberTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO9200AReportLabel(Properties properties){
RO9200AReportLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO9200AReportLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO9200AReportLabel).click(RO9200AReportLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO9200AReportLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO9200AReportLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO9200AReportLabel(){
return RO9200AReportLabel.getText();
}

public void assertText_RO9200AReportLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO9200AReportLabel.getText());
}

public boolean verifyText_RO9200AReportLabel(String expectedValue){
if(RO9200AReportLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO9200AReportLabel(String attributeName, String expectedValue){
if(RO9200AReportLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO9200AReportLabel(WebDriver driver, Properties properties){
if (getElement_RO9200AReportLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO9200AReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO9200AReportLabel(driver, properties)==null) return null;
}
RO9200AReportLabel.isDisplayed();
return RO9200AReportLabel;
}

public WebElement verifyEnabled_RO9200AReportLabel(Properties properties) throws Exception {
try{
RO9200AReportLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO9200AReportLabel.isEnabled()) {
throw new Exception("RO9200AReportLabel is not Enabled");
}
return RO9200AReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO9200AReportLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO9200AReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO9200AReportLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO9200AReportLabel).perform();
RO9200AReportLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO9200AReportOutputPDFRadioButton(String attributeName, String expectedValue){
if(RO9200AReportOutputPDFRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO9200AReportOutputPDFRadioButton(WebDriver driver, Properties properties){
if (getElement_RO9200AReportOutputPDFRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO9200AReportOutputPDFRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO9200AReportOutputPDFRadioButton(driver, properties)==null) return null;
}
RO9200AReportOutputPDFRadioButton.isDisplayed();
return RO9200AReportOutputPDFRadioButton;
}

public WebElement verifyEnabled_RO9200AReportOutputPDFRadioButton(Properties properties) throws Exception {
try{
RO9200AReportOutputPDFRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO9200AReportOutputPDFRadioButton.isEnabled()) {
throw new Exception("RO9200AReportOutputPDFRadioButton is not Enabled");
}
return RO9200AReportOutputPDFRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO9200AReportOutputPDFRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO9200AReportOutputPDFRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO9200AReportOutputPDFRadioButton(Properties properties){
if(!RO9200AReportOutputPDFRadioButton.isSelected()){
RO9200AReportOutputPDFRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO9200AReportOutputPDFRadioButton(){
return RO9200AReportOutputPDFRadioButton.isSelected();
}

public void fill_RO9200ACountNumberTextBox(String expectedValue, long millis) throws Exception {
RO9200ACountNumberTextBox.clear();
if(expectedValue.trim().length()>0){
RO9200ACountNumberTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO9200ACountNumberTextBox(Properties properties){
RO9200ACountNumberTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO9200ACountNumberTextBox(Properties properties){
RO9200ACountNumberTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO9200ACountNumberTextBox(){
return RO9200ACountNumberTextBox.getAttribute("value");
}

public void assertText_RO9200ACountNumberTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO9200ACountNumberTextBox.getText());
}

public boolean verifyText_RO9200ACountNumberTextBox(String expectedValue){
if(RO9200ACountNumberTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO9200ACountNumberTextBox(String attributeName, String expectedValue){
if(RO9200ACountNumberTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO9200ACountNumberTextBox(WebDriver driver, Properties properties){
if (getElement_RO9200ACountNumberTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO9200ACountNumberTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO9200ACountNumberTextBox(driver, properties)==null) return null;
}
RO9200ACountNumberTextBox.isDisplayed();
return RO9200ACountNumberTextBox;
}

public WebElement verifyEnabled_RO9200ACountNumberTextBox(Properties properties) throws Exception {
try{
RO9200ACountNumberTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO9200ACountNumberTextBox.isEnabled()) {
throw new Exception("RO9200ACountNumberTextBox is not Enabled");
}
return RO9200ACountNumberTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO9200ACountNumberTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO9200ACountNumberTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO9200ACountNumberTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO9200ACountNumberTextBox).perform();
RO9200ACountNumberTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO9200APageBreakLabel(Properties properties){
RO9200APageBreakLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO9200APageBreakLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO9200APageBreakLabel).click(RO9200APageBreakLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO9200APageBreakLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO9200APageBreakLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO9200APageBreakLabel(){
return RO9200APageBreakLabel.getText();
}

public void assertText_RO9200APageBreakLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO9200APageBreakLabel.getText());
}

public boolean verifyText_RO9200APageBreakLabel(String expectedValue){
if(RO9200APageBreakLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO9200APageBreakLabel(String attributeName, String expectedValue){
if(RO9200APageBreakLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO9200APageBreakLabel(WebDriver driver, Properties properties){
if (getElement_RO9200APageBreakLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO9200APageBreakLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO9200APageBreakLabel(driver, properties)==null) return null;
}
RO9200APageBreakLabel.isDisplayed();
return RO9200APageBreakLabel;
}

public WebElement verifyEnabled_RO9200APageBreakLabel(Properties properties) throws Exception {
try{
RO9200APageBreakLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO9200APageBreakLabel.isEnabled()) {
throw new Exception("RO9200APageBreakLabel is not Enabled");
}
return RO9200APageBreakLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO9200APageBreakLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO9200APageBreakLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO9200APageBreakLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO9200APageBreakLabel).perform();
RO9200APageBreakLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO9200APageBreakList(String attributeName, String expectedValue){
if(RO9200APageBreakList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO9200APageBreakList(WebDriver driver, Properties properties){
if (getElement_RO9200APageBreakList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO9200APageBreakList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO9200APageBreakList(driver, properties)==null) return null;
}
RO9200APageBreakList.isDisplayed();
return RO9200APageBreakList;
}

public WebElement verifyEnabled_RO9200APageBreakList(Properties properties) throws Exception {
try{
RO9200APageBreakList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO9200APageBreakList.isEnabled()) {
throw new Exception("RO9200APageBreakList is not Enabled");
}
return RO9200APageBreakList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO9200APageBreakList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO9200APageBreakList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO9200APageBreakList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO9200APageBreakList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO9200APageBreakList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO9200APageBreakList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO9200AHPLTypeLabel(Properties properties){
RO9200AHPLTypeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO9200AHPLTypeLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO9200AHPLTypeLabel).click(RO9200AHPLTypeLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO9200AHPLTypeLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO9200AHPLTypeLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO9200AHPLTypeLabel(){
return RO9200AHPLTypeLabel.getText();
}

public void assertText_RO9200AHPLTypeLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO9200AHPLTypeLabel.getText());
}

public boolean verifyText_RO9200AHPLTypeLabel(String expectedValue){
if(RO9200AHPLTypeLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO9200AHPLTypeLabel(String attributeName, String expectedValue){
if(RO9200AHPLTypeLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO9200AHPLTypeLabel(WebDriver driver, Properties properties){
if (getElement_RO9200AHPLTypeLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO9200AHPLTypeLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO9200AHPLTypeLabel(driver, properties)==null) return null;
}
RO9200AHPLTypeLabel.isDisplayed();
return RO9200AHPLTypeLabel;
}

public WebElement verifyEnabled_RO9200AHPLTypeLabel(Properties properties) throws Exception {
try{
RO9200AHPLTypeLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO9200AHPLTypeLabel.isEnabled()) {
throw new Exception("RO9200AHPLTypeLabel is not Enabled");
}
return RO9200AHPLTypeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO9200AHPLTypeLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO9200AHPLTypeLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO9200AHPLTypeLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO9200AHPLTypeLabel).perform();
RO9200AHPLTypeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO9200AHPLTypeList(String attributeName, String expectedValue){
if(RO9200AHPLTypeList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO9200AHPLTypeList(WebDriver driver, Properties properties){
if (getElement_RO9200AHPLTypeList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO9200AHPLTypeList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO9200AHPLTypeList(driver, properties)==null) return null;
}
RO9200AHPLTypeList.isDisplayed();
return RO9200AHPLTypeList;
}

public WebElement verifyEnabled_RO9200AHPLTypeList(Properties properties) throws Exception {
try{
RO9200AHPLTypeList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO9200AHPLTypeList.isEnabled()) {
throw new Exception("RO9200AHPLTypeList is not Enabled");
}
return RO9200AHPLTypeList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO9200AHPLTypeList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO9200AHPLTypeList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO9200AHPLTypeList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO9200AHPLTypeList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO9200AHPLTypeList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO9200AHPLTypeList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO9200AAvailableHPLCodeList(String attributeName, String expectedValue){
if(RO9200AAvailableHPLCodeList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO9200AAvailableHPLCodeList(WebDriver driver, Properties properties){
if (getElement_RO9200AAvailableHPLCodeList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO9200AAvailableHPLCodeList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO9200AAvailableHPLCodeList(driver, properties)==null) return null;
}
RO9200AAvailableHPLCodeList.isDisplayed();
return RO9200AAvailableHPLCodeList;
}

public WebElement verifyEnabled_RO9200AAvailableHPLCodeList(Properties properties) throws Exception {
try{
RO9200AAvailableHPLCodeList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO9200AAvailableHPLCodeList.isEnabled()) {
throw new Exception("RO9200AAvailableHPLCodeList is not Enabled");
}
return RO9200AAvailableHPLCodeList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO9200AAvailableHPLCodeList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO9200AAvailableHPLCodeList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO9200AAvailableHPLCodeList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO9200AAvailableHPLCodeList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO9200AAvailableHPLCodeList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO9200AAvailableHPLCodeList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO9200ASelectedHPLCodeList(String attributeName, String expectedValue){
if(RO9200ASelectedHPLCodeList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO9200ASelectedHPLCodeList(WebDriver driver, Properties properties){
if (getElement_RO9200ASelectedHPLCodeList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO9200ASelectedHPLCodeList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO9200ASelectedHPLCodeList(driver, properties)==null) return null;
}
RO9200ASelectedHPLCodeList.isDisplayed();
return RO9200ASelectedHPLCodeList;
}

public WebElement verifyEnabled_RO9200ASelectedHPLCodeList(Properties properties) throws Exception {
try{
RO9200ASelectedHPLCodeList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO9200ASelectedHPLCodeList.isEnabled()) {
throw new Exception("RO9200ASelectedHPLCodeList is not Enabled");
}
return RO9200ASelectedHPLCodeList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO9200ASelectedHPLCodeList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO9200ASelectedHPLCodeList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO9200ASelectedHPLCodeList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO9200ASelectedHPLCodeList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO9200ASelectedHPLCodeList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO9200ASelectedHPLCodeList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO9200ASelecteAllHPLCodeButton(Properties properties){
RO9200ASelecteAllHPLCodeButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO9200ASelecteAllHPLCodeButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO9200ASelecteAllHPLCodeButton).click(RO9200ASelecteAllHPLCodeButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO9200ASelecteAllHPLCodeButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO9200ASelecteAllHPLCodeButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO9200ASelecteAllHPLCodeButton(String attributeName, String expectedValue){
if(RO9200ASelecteAllHPLCodeButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO9200ASelecteAllHPLCodeButton(WebDriver driver, Properties properties){
if (getElement_RO9200ASelecteAllHPLCodeButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO9200ASelecteAllHPLCodeButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO9200ASelecteAllHPLCodeButton(driver, properties)==null) return null;
}
RO9200ASelecteAllHPLCodeButton.isDisplayed();
return RO9200ASelecteAllHPLCodeButton;
}

public WebElement verifyEnabled_RO9200ASelecteAllHPLCodeButton(Properties properties) throws Exception {
try{
RO9200ASelecteAllHPLCodeButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO9200ASelecteAllHPLCodeButton.isEnabled()) {
throw new Exception("RO9200ASelecteAllHPLCodeButton is not Enabled");
}
return RO9200ASelecteAllHPLCodeButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO9200ASelecteAllHPLCodeButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO9200ASelecteAllHPLCodeButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RO9200BReportLabel(Properties properties){
RO9200BReportLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO9200BReportLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO9200BReportLabel).click(RO9200BReportLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO9200BReportLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO9200BReportLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO9200BReportLabel(){
return RO9200BReportLabel.getText();
}

public void assertText_RO9200BReportLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO9200BReportLabel.getText());
}

public boolean verifyText_RO9200BReportLabel(String expectedValue){
if(RO9200BReportLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO9200BReportLabel(String attributeName, String expectedValue){
if(RO9200BReportLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO9200BReportLabel(WebDriver driver, Properties properties){
if (getElement_RO9200BReportLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO9200BReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO9200BReportLabel(driver, properties)==null) return null;
}
RO9200BReportLabel.isDisplayed();
return RO9200BReportLabel;
}

public WebElement verifyEnabled_RO9200BReportLabel(Properties properties) throws Exception {
try{
RO9200BReportLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO9200BReportLabel.isEnabled()) {
throw new Exception("RO9200BReportLabel is not Enabled");
}
return RO9200BReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO9200BReportLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO9200BReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO9200BReportLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO9200BReportLabel).perform();
RO9200BReportLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO9200BReportOutputPDFRadioButton(String attributeName, String expectedValue){
if(RO9200BReportOutputPDFRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO9200BReportOutputPDFRadioButton(WebDriver driver, Properties properties){
if (getElement_RO9200BReportOutputPDFRadioButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO9200BReportOutputPDFRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO9200BReportOutputPDFRadioButton(driver, properties)==null) return null;
}
RO9200BReportOutputPDFRadioButton.isDisplayed();
return RO9200BReportOutputPDFRadioButton;
}

public WebElement verifyEnabled_RO9200BReportOutputPDFRadioButton(Properties properties) throws Exception {
try{
RO9200BReportOutputPDFRadioButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO9200BReportOutputPDFRadioButton.isEnabled()) {
throw new Exception("RO9200BReportOutputPDFRadioButton is not Enabled");
}
return RO9200BReportOutputPDFRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO9200BReportOutputPDFRadioButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO9200BReportOutputPDFRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO9200BReportOutputPDFRadioButton(Properties properties){
if(!RO9200BReportOutputPDFRadioButton.isSelected()){
RO9200BReportOutputPDFRadioButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO9200BReportOutputPDFRadioButton(){
return RO9200BReportOutputPDFRadioButton.isSelected();
}

public void click_RO9200BVarianceBasedOnLabel(Properties properties){
RO9200BVarianceBasedOnLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO9200BVarianceBasedOnLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO9200BVarianceBasedOnLabel).click(RO9200BVarianceBasedOnLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO9200BVarianceBasedOnLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO9200BVarianceBasedOnLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO9200BVarianceBasedOnLabel(){
return RO9200BVarianceBasedOnLabel.getText();
}

public void assertText_RO9200BVarianceBasedOnLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO9200BVarianceBasedOnLabel.getText());
}

public boolean verifyText_RO9200BVarianceBasedOnLabel(String expectedValue){
if(RO9200BVarianceBasedOnLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO9200BVarianceBasedOnLabel(String attributeName, String expectedValue){
if(RO9200BVarianceBasedOnLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO9200BVarianceBasedOnLabel(WebDriver driver, Properties properties){
if (getElement_RO9200BVarianceBasedOnLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO9200BVarianceBasedOnLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO9200BVarianceBasedOnLabel(driver, properties)==null) return null;
}
RO9200BVarianceBasedOnLabel.isDisplayed();
return RO9200BVarianceBasedOnLabel;
}

public WebElement verifyEnabled_RO9200BVarianceBasedOnLabel(Properties properties) throws Exception {
try{
RO9200BVarianceBasedOnLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO9200BVarianceBasedOnLabel.isEnabled()) {
throw new Exception("RO9200BVarianceBasedOnLabel is not Enabled");
}
return RO9200BVarianceBasedOnLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO9200BVarianceBasedOnLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO9200BVarianceBasedOnLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO9200BVarianceBasedOnLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO9200BVarianceBasedOnLabel).perform();
RO9200BVarianceBasedOnLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO9200BVarianceBasedOnList(String attributeName, String expectedValue){
if(RO9200BVarianceBasedOnList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO9200BVarianceBasedOnList(WebDriver driver, Properties properties){
if (getElement_RO9200BVarianceBasedOnList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO9200BVarianceBasedOnList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO9200BVarianceBasedOnList(driver, properties)==null) return null;
}
RO9200BVarianceBasedOnList.isDisplayed();
return RO9200BVarianceBasedOnList;
}

public WebElement verifyEnabled_RO9200BVarianceBasedOnList(Properties properties) throws Exception {
try{
RO9200BVarianceBasedOnList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO9200BVarianceBasedOnList.isEnabled()) {
throw new Exception("RO9200BVarianceBasedOnList is not Enabled");
}
return RO9200BVarianceBasedOnList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO9200BVarianceBasedOnList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO9200BVarianceBasedOnList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO9200BVarianceBasedOnList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO9200BVarianceBasedOnList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO9200BVarianceBasedOnList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO9200BVarianceBasedOnList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RO9200BCountNumberTextBox(String expectedValue, long millis) throws Exception {
RO9200BCountNumberTextBox.clear();
if(expectedValue.trim().length()>0){
RO9200BCountNumberTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO9200BCountNumberTextBox(Properties properties){
RO9200BCountNumberTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO9200BCountNumberTextBox(Properties properties){
RO9200BCountNumberTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO9200BCountNumberTextBox(){
return RO9200BCountNumberTextBox.getAttribute("value");
}

public void assertText_RO9200BCountNumberTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO9200BCountNumberTextBox.getText());
}

public boolean verifyText_RO9200BCountNumberTextBox(String expectedValue){
if(RO9200BCountNumberTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO9200BCountNumberTextBox(String attributeName, String expectedValue){
if(RO9200BCountNumberTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO9200BCountNumberTextBox(WebDriver driver, Properties properties){
if (getElement_RO9200BCountNumberTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO9200BCountNumberTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO9200BCountNumberTextBox(driver, properties)==null) return null;
}
RO9200BCountNumberTextBox.isDisplayed();
return RO9200BCountNumberTextBox;
}

public WebElement verifyEnabled_RO9200BCountNumberTextBox(Properties properties) throws Exception {
try{
RO9200BCountNumberTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO9200BCountNumberTextBox.isEnabled()) {
throw new Exception("RO9200BCountNumberTextBox is not Enabled");
}
return RO9200BCountNumberTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO9200BCountNumberTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO9200BCountNumberTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO9200BCountNumberTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO9200BCountNumberTextBox).perform();
RO9200BCountNumberTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RO9200BDollarVarianceThresholdTextBox(String expectedValue, long millis) throws Exception {
RO9200BDollarVarianceThresholdTextBox.clear();
if(expectedValue.trim().length()>0){
RO9200BDollarVarianceThresholdTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO9200BDollarVarianceThresholdTextBox(Properties properties){
RO9200BDollarVarianceThresholdTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO9200BDollarVarianceThresholdTextBox(Properties properties){
RO9200BDollarVarianceThresholdTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO9200BDollarVarianceThresholdTextBox(){
return RO9200BDollarVarianceThresholdTextBox.getAttribute("value");
}

public void assertText_RO9200BDollarVarianceThresholdTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO9200BDollarVarianceThresholdTextBox.getText());
}

public boolean verifyText_RO9200BDollarVarianceThresholdTextBox(String expectedValue){
if(RO9200BDollarVarianceThresholdTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO9200BDollarVarianceThresholdTextBox(String attributeName, String expectedValue){
if(RO9200BDollarVarianceThresholdTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO9200BDollarVarianceThresholdTextBox(WebDriver driver, Properties properties){
if (getElement_RO9200BDollarVarianceThresholdTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO9200BDollarVarianceThresholdTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO9200BDollarVarianceThresholdTextBox(driver, properties)==null) return null;
}
RO9200BDollarVarianceThresholdTextBox.isDisplayed();
return RO9200BDollarVarianceThresholdTextBox;
}

public WebElement verifyEnabled_RO9200BDollarVarianceThresholdTextBox(Properties properties) throws Exception {
try{
RO9200BDollarVarianceThresholdTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO9200BDollarVarianceThresholdTextBox.isEnabled()) {
throw new Exception("RO9200BDollarVarianceThresholdTextBox is not Enabled");
}
return RO9200BDollarVarianceThresholdTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO9200BDollarVarianceThresholdTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO9200BDollarVarianceThresholdTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO9200BDollarVarianceThresholdTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO9200BDollarVarianceThresholdTextBox).perform();
RO9200BDollarVarianceThresholdTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RO9200BQtyVarianceThresholdTextBox(String expectedValue, long millis) throws Exception {
RO9200BQtyVarianceThresholdTextBox.clear();
if(expectedValue.trim().length()>0){
RO9200BQtyVarianceThresholdTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO9200BQtyVarianceThresholdTextBox(Properties properties){
RO9200BQtyVarianceThresholdTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO9200BQtyVarianceThresholdTextBox(Properties properties){
RO9200BQtyVarianceThresholdTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO9200BQtyVarianceThresholdTextBox(){
return RO9200BQtyVarianceThresholdTextBox.getAttribute("value");
}

public void assertText_RO9200BQtyVarianceThresholdTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO9200BQtyVarianceThresholdTextBox.getText());
}

public boolean verifyText_RO9200BQtyVarianceThresholdTextBox(String expectedValue){
if(RO9200BQtyVarianceThresholdTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO9200BQtyVarianceThresholdTextBox(String attributeName, String expectedValue){
if(RO9200BQtyVarianceThresholdTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO9200BQtyVarianceThresholdTextBox(WebDriver driver, Properties properties){
if (getElement_RO9200BQtyVarianceThresholdTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO9200BQtyVarianceThresholdTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO9200BQtyVarianceThresholdTextBox(driver, properties)==null) return null;
}
RO9200BQtyVarianceThresholdTextBox.isDisplayed();
return RO9200BQtyVarianceThresholdTextBox;
}

public WebElement verifyEnabled_RO9200BQtyVarianceThresholdTextBox(Properties properties) throws Exception {
try{
RO9200BQtyVarianceThresholdTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO9200BQtyVarianceThresholdTextBox.isEnabled()) {
throw new Exception("RO9200BQtyVarianceThresholdTextBox is not Enabled");
}
return RO9200BQtyVarianceThresholdTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO9200BQtyVarianceThresholdTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO9200BQtyVarianceThresholdTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO9200BQtyVarianceThresholdTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO9200BQtyVarianceThresholdTextBox).perform();
RO9200BQtyVarianceThresholdTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void fill_RO9200BPercentVarianceThresholdTextBox(String expectedValue, long millis) throws Exception {
RO9200BPercentVarianceThresholdTextBox.clear();
if(expectedValue.trim().length()>0){
RO9200BPercentVarianceThresholdTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO9200BPercentVarianceThresholdTextBox(Properties properties){
RO9200BPercentVarianceThresholdTextBox.clear();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO9200BPercentVarianceThresholdTextBox(Properties properties){
RO9200BPercentVarianceThresholdTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO9200BPercentVarianceThresholdTextBox(){
return RO9200BPercentVarianceThresholdTextBox.getAttribute("value");
}

public void assertText_RO9200BPercentVarianceThresholdTextBox(String expectedValue){
Assert.assertEquals(expectedValue, RO9200BPercentVarianceThresholdTextBox.getText());
}

public boolean verifyText_RO9200BPercentVarianceThresholdTextBox(String expectedValue){
if(RO9200BPercentVarianceThresholdTextBox.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO9200BPercentVarianceThresholdTextBox(String attributeName, String expectedValue){
if(RO9200BPercentVarianceThresholdTextBox.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO9200BPercentVarianceThresholdTextBox(WebDriver driver, Properties properties){
if (getElement_RO9200BPercentVarianceThresholdTextBox(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO9200BPercentVarianceThresholdTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO9200BPercentVarianceThresholdTextBox(driver, properties)==null) return null;
}
RO9200BPercentVarianceThresholdTextBox.isDisplayed();
return RO9200BPercentVarianceThresholdTextBox;
}

public WebElement verifyEnabled_RO9200BPercentVarianceThresholdTextBox(Properties properties) throws Exception {
try{
RO9200BPercentVarianceThresholdTextBox.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO9200BPercentVarianceThresholdTextBox.isEnabled()) {
throw new Exception("RO9200BPercentVarianceThresholdTextBox is not Enabled");
}
return RO9200BPercentVarianceThresholdTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO9200BPercentVarianceThresholdTextBox(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO9200BPercentVarianceThresholdTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO9200BPercentVarianceThresholdTextBox(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO9200BPercentVarianceThresholdTextBox).perform();
RO9200BPercentVarianceThresholdTextBox.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO9200BSortSequenceLabel(Properties properties){
RO9200BSortSequenceLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO9200BSortSequenceLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO9200BSortSequenceLabel).click(RO9200BSortSequenceLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO9200BSortSequenceLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO9200BSortSequenceLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO9200BSortSequenceLabel(){
return RO9200BSortSequenceLabel.getText();
}

public void assertText_RO9200BSortSequenceLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO9200BSortSequenceLabel.getText());
}

public boolean verifyText_RO9200BSortSequenceLabel(String expectedValue){
if(RO9200BSortSequenceLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO9200BSortSequenceLabel(String attributeName, String expectedValue){
if(RO9200BSortSequenceLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO9200BSortSequenceLabel(WebDriver driver, Properties properties){
if (getElement_RO9200BSortSequenceLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO9200BSortSequenceLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO9200BSortSequenceLabel(driver, properties)==null) return null;
}
RO9200BSortSequenceLabel.isDisplayed();
return RO9200BSortSequenceLabel;
}

public WebElement verifyEnabled_RO9200BSortSequenceLabel(Properties properties) throws Exception {
try{
RO9200BSortSequenceLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO9200BSortSequenceLabel.isEnabled()) {
throw new Exception("RO9200BSortSequenceLabel is not Enabled");
}
return RO9200BSortSequenceLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO9200BSortSequenceLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO9200BSortSequenceLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO9200BSortSequenceLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO9200BSortSequenceLabel).perform();
RO9200BSortSequenceLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO9200BSortSequenceList(String attributeName, String expectedValue){
if(RO9200BSortSequenceList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO9200BSortSequenceList(WebDriver driver, Properties properties){
if (getElement_RO9200BSortSequenceList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO9200BSortSequenceList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO9200BSortSequenceList(driver, properties)==null) return null;
}
RO9200BSortSequenceList.isDisplayed();
return RO9200BSortSequenceList;
}

public WebElement verifyEnabled_RO9200BSortSequenceList(Properties properties) throws Exception {
try{
RO9200BSortSequenceList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO9200BSortSequenceList.isEnabled()) {
throw new Exception("RO9200BSortSequenceList is not Enabled");
}
return RO9200BSortSequenceList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO9200BSortSequenceList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO9200BSortSequenceList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO9200BSortSequenceList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO9200BSortSequenceList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO9200BSortSequenceList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO9200BSortSequenceList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO9200BHPLTypeLabel(Properties properties){
RO9200BHPLTypeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO9200BHPLTypeLabel_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO9200BHPLTypeLabel).click(RO9200BHPLTypeLabel).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO9200BHPLTypeLabel_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO9200BHPLTypeLabel);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public String getText_RO9200BHPLTypeLabel(){
return RO9200BHPLTypeLabel.getText();
}

public void assertText_RO9200BHPLTypeLabel(String expectedValue){
Assert.assertEquals(expectedValue, RO9200BHPLTypeLabel.getText());
}

public boolean verifyText_RO9200BHPLTypeLabel(String expectedValue){
if(RO9200BHPLTypeLabel.getText().equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public boolean verifyAttribute_RO9200BHPLTypeLabel(String attributeName, String expectedValue){
if(RO9200BHPLTypeLabel.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO9200BHPLTypeLabel(WebDriver driver, Properties properties){
if (getElement_RO9200BHPLTypeLabel(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO9200BHPLTypeLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO9200BHPLTypeLabel(driver, properties)==null) return null;
}
RO9200BHPLTypeLabel.isDisplayed();
return RO9200BHPLTypeLabel;
}

public WebElement verifyEnabled_RO9200BHPLTypeLabel(Properties properties) throws Exception {
try{
RO9200BHPLTypeLabel.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO9200BHPLTypeLabel.isEnabled()) {
throw new Exception("RO9200BHPLTypeLabel is not Enabled");
}
return RO9200BHPLTypeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO9200BHPLTypeLabel(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO9200BHPLTypeLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO9200BHPLTypeLabel(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO9200BHPLTypeLabel).perform();
RO9200BHPLTypeLabel.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO9200BHPLTypeList(String attributeName, String expectedValue){
if(RO9200BHPLTypeList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO9200BHPLTypeList(WebDriver driver, Properties properties){
if (getElement_RO9200BHPLTypeList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO9200BHPLTypeList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO9200BHPLTypeList(driver, properties)==null) return null;
}
RO9200BHPLTypeList.isDisplayed();
return RO9200BHPLTypeList;
}

public WebElement verifyEnabled_RO9200BHPLTypeList(Properties properties) throws Exception {
try{
RO9200BHPLTypeList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO9200BHPLTypeList.isEnabled()) {
throw new Exception("RO9200BHPLTypeList is not Enabled");
}
return RO9200BHPLTypeList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO9200BHPLTypeList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO9200BHPLTypeList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO9200BHPLTypeList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO9200BHPLTypeList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO9200BHPLTypeList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO9200BHPLTypeList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO9200BAvailableHPLCodeList(String attributeName, String expectedValue){
if(RO9200BAvailableHPLCodeList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO9200BAvailableHPLCodeList(WebDriver driver, Properties properties){
if (getElement_RO9200BAvailableHPLCodeList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO9200BAvailableHPLCodeList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO9200BAvailableHPLCodeList(driver, properties)==null) return null;
}
RO9200BAvailableHPLCodeList.isDisplayed();
return RO9200BAvailableHPLCodeList;
}

public WebElement verifyEnabled_RO9200BAvailableHPLCodeList(Properties properties) throws Exception {
try{
RO9200BAvailableHPLCodeList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO9200BAvailableHPLCodeList.isEnabled()) {
throw new Exception("RO9200BAvailableHPLCodeList is not Enabled");
}
return RO9200BAvailableHPLCodeList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO9200BAvailableHPLCodeList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO9200BAvailableHPLCodeList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO9200BAvailableHPLCodeList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO9200BAvailableHPLCodeList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO9200BAvailableHPLCodeList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO9200BAvailableHPLCodeList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO9200BSelectedHPLCodeList(String attributeName, String expectedValue){
if(RO9200BSelectedHPLCodeList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO9200BSelectedHPLCodeList(WebDriver driver, Properties properties){
if (getElement_RO9200BSelectedHPLCodeList(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO9200BSelectedHPLCodeList");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO9200BSelectedHPLCodeList(driver, properties)==null) return null;
}
RO9200BSelectedHPLCodeList.isDisplayed();
return RO9200BSelectedHPLCodeList;
}

public WebElement verifyEnabled_RO9200BSelectedHPLCodeList(Properties properties) throws Exception {
try{
RO9200BSelectedHPLCodeList.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO9200BSelectedHPLCodeList.isEnabled()) {
throw new Exception("RO9200BSelectedHPLCodeList is not Enabled");
}
return RO9200BSelectedHPLCodeList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO9200BSelectedHPLCodeList(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO9200BSelectedHPLCodeList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO9200BSelectedHPLCodeList(String inputdata, Properties properties){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO9200BSelectedHPLCodeList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO9200BSelectedHPLCodeList(int inputdata, Properties properties) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO9200BSelectedHPLCodeList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO9200BSelecteAllHPLCodeButton(Properties properties){
RO9200BSelecteAllHPLCodeButton.click();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO9200BSelecteAllHPLCodeButton_Actions(WebDriver driver, Properties properties){
Actions builder = new Actions(driver);
builder.moveToElement(RO9200BSelecteAllHPLCodeButton).click(RO9200BSelecteAllHPLCodeButton).perform();
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public void click_RO9200BSelecteAllHPLCodeButton_JavascriptExecutor(WebDriver driver, Properties properties){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO9200BSelecteAllHPLCodeButton);
try{Thread.sleep(properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO9200BSelecteAllHPLCodeButton(String attributeName, String expectedValue){
if(RO9200BSelecteAllHPLCodeButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO9200BSelecteAllHPLCodeButton(WebDriver driver, Properties properties){
if (getElement_RO9200BSelecteAllHPLCodeButton(driver, properties) == null) {
if(properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(INV_ReportFilterPg.PAGE, "RO9200BSelecteAllHPLCodeButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(driver), this);
if (getElement_RO9200BSelecteAllHPLCodeButton(driver, properties)==null) return null;
}
RO9200BSelecteAllHPLCodeButton.isDisplayed();
return RO9200BSelecteAllHPLCodeButton;
}

public WebElement verifyEnabled_RO9200BSelecteAllHPLCodeButton(Properties properties) throws Exception {
try{
RO9200BSelecteAllHPLCodeButton.isDisplayed();
Thread.sleep(properties.waitLong);
if(!RO9200BSelecteAllHPLCodeButton.isEnabled()) {
throw new Exception("RO9200BSelecteAllHPLCodeButton is not Enabled");
}
return RO9200BSelecteAllHPLCodeButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO9200BSelecteAllHPLCodeButton(WebDriver driver, Properties properties){
try{
return waitForObject(driver, properties, INV_ReportFilterPg.PAGE, "RO9200BSelecteAllHPLCodeButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test, Properties properties) throws Exception {
String action = "";
try {
action = "INV_ReportFilterPg [ReportRO0010Label]";
if (verifyPresent_ReportRO0010Label(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0010ReportOutputRadioButton]";
if (verifyPresent_RO0010ReportOutputRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0010HPCLabel]";
if (verifyPresent_RO0010HPCLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0010HPLTypeLabel]";
if (verifyPresent_RO0010HPLTypeLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0010AvailableLotStatusList]";
if (verifyPresent_RO0010AvailableLotStatusList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0010SlectAllLotStatusButton]";
if (verifyPresent_RO0010SlectAllLotStatusButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0010SelectedLotStatusList]";
if (verifyPresent_RO0010SelectedLotStatusList(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0010ProductAltIDLabel]";
if (verifyPresent_RO0010ProductAltIDLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0010MonthsToExpiryLabel]";
if (verifyPresent_RO0010MonthsToExpiryLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [GenerateReportNowButton]";
if (verifyPresent_GenerateReportNowButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [ScheduleReportButton]";
if (verifyPresent_ScheduleReportButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [ResetButton]";
if (verifyPresent_ResetButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [ReturnButton]";
if (verifyPresent_ReturnButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0020ReportLabel]";
if (verifyPresent_RO0020ReportLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0020ReportOutputRadioButton]";
if (verifyPresent_RO0020ReportOutputRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0020DrillDownOrderDetailsLabel]";
if (verifyPresent_RO0020DrillDownOrderDetailsLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0030ReportLabel]";
if (verifyPresent_RO0030ReportLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0030ReportOutputExcelRadioButton]";
if (verifyPresent_RO0030ReportOutputExcelRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0030StartDateTextBox]";
if (verifyPresent_RO0030StartDateTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0030EndDateTextBox]";
if (verifyPresent_RO0030EndDateTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0030HPLabel]";
if (verifyPresent_RO0030HPLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0030SelecteAllCICategoryButton]";
if (verifyPresent_RO0030SelecteAllCICategoryButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0030SelecteAllProductAlternateIDButton]";
if (verifyPresent_RO0030SelecteAllProductAlternateIDButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0040ReportLabel]";
if (verifyPresent_RO0040ReportLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0040ReportOutputPDFRadioButton]";
if (verifyPresent_RO0040ReportOutputPDFRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0040SelecteAllCIButton]";
if (verifyPresent_RO0040SelecteAllCIButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0040DrillDownOrderDetailsLabel]";
if (verifyPresent_RO0040DrillDownOrderDetailsLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0040HPLabel]";
if (verifyPresent_RO0040HPLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0040ReplenishmentSourceLabel]";
if (verifyPresent_RO0040ReplenishmentSourceLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0050ReportLabel]";
if (verifyPresent_RO0050ReportLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0050ReportOutputPDFRadioButton]";
if (verifyPresent_RO0050ReportOutputPDFRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0050SelecteAllCIButton]";
if (verifyPresent_RO0050SelecteAllCIButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0060ReportLabel]";
if (verifyPresent_RO0060ReportLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0060ReportOutputPDFRadioButton]";
if (verifyPresent_RO0060ReportOutputPDFRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0060SelecteAllSDLButton]";
if (verifyPresent_RO0060SelecteAllSDLButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0060SelecteAllHPButton]";
if (verifyPresent_RO0060SelecteAllHPButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0060RunByLabel]";
if (verifyPresent_RO0060RunByLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0070ReportLabel]";
if (verifyPresent_RO0070ReportLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0070ReportOutputPDFRadioButton]";
if (verifyPresent_RO0070ReportOutputPDFRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0070ReturnToHPLabel]";
if (verifyPresent_RO0070ReturnToHPLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0070SelecteAllDeliveryZonesButton]";
if (verifyPresent_RO0070SelecteAllDeliveryZonesButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0090ReportLabel]";
if (verifyPresent_RO0090ReportLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0090ReportOutputExcelRadioButton]";
if (verifyPresent_RO0090ReportOutputExcelRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0090GroupByLabel]";
if (verifyPresent_RO0090GroupByLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0090ReplenishmentSourceLabel]";
if (verifyPresent_RO0090ReplenishmentSourceLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0100ReportLabel]";
if (verifyPresent_RO0100ReportLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0100ReportOutputExcelRadioButton]";
if (verifyPresent_RO0100ReportOutputExcelRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0100SelecteAllCIButton]";
if (verifyPresent_RO0100SelecteAllCIButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0120ReportLabel]";
if (verifyPresent_RO0120ReportLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0120ReportOutputExcelRadioButton]";
if (verifyPresent_RO0120ReportOutputExcelRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0120SelecteAllCIButton]";
if (verifyPresent_RO0120SelecteAllCIButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0120HPCodeLabel]";
if (verifyPresent_RO0120HPCodeLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0120NumberofMonthsLabel]";
if (verifyPresent_RO0120NumberofMonthsLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0150ReportLabel]";
if (verifyPresent_RO0150ReportLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0150ReportOutputPDFRadioButton]";
if (verifyPresent_RO0150ReportOutputPDFRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0150ReqTypeLabel]";
if (verifyPresent_RO0150ReqTypeLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0150SelecteAllDeliveryZoneButton]";
if (verifyPresent_RO0150SelecteAllDeliveryZoneButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0150SelecteAllReqIDButton]";
if (verifyPresent_RO0150SelecteAllReqIDButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0150OriginalRePrintLabel]";
if (verifyPresent_RO0150OriginalRePrintLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0150ReqTypeFO2Label]";
if (verifyPresent_RO0150ReqTypeFO2Label(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0150ReqIDTextBox]";
if (verifyPresent_RO0150ReqIDTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0155ReportLabel]";
if (verifyPresent_RO0155ReportLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0155ReportOutputPDFRadioButton]";
if (verifyPresent_RO0155ReportOutputPDFRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0158ReportLabel]";
if (verifyPresent_RO0158ReportLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0158ReportOutputExcelRadioButton]";
if (verifyPresent_RO0158ReportOutputExcelRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0158DrilldownLevelLabel]";
if (verifyPresent_RO0158DrilldownLevelLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0158ReturnToHPLabel]";
if (verifyPresent_RO0158ReturnToHPLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0158StartDateTextBox]";
if (verifyPresent_RO0158StartDateTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0158EndDateTextBox]";
if (verifyPresent_RO0158EndDateTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0158ReturnTypeLabel]";
if (verifyPresent_RO0158ReturnTypeLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0158SelecteAllReturnStatusButton]";
if (verifyPresent_RO0158SelecteAllReturnStatusButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0158SelecteAllCatalogueCategoryButton]";
if (verifyPresent_RO0158SelecteAllCatalogueCategoryButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0158SelecteAllAlternateIDButton]";
if (verifyPresent_RO0158SelecteAllAlternateIDButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0160ReportLabel]";
if (verifyPresent_RO0160ReportLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0160ReportOutputPDFRadioButton]";
if (verifyPresent_RO0160ReportOutputPDFRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0160ReqTypeLabel]";
if (verifyPresent_RO0160ReqTypeLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0160ReqStatusLabel]";
if (verifyPresent_RO0160ReqStatusLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0160SelecteAllReqIDButton]";
if (verifyPresent_RO0160SelecteAllReqIDButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0160NumberOfLabelsTextBox]";
if (verifyPresent_RO0160NumberOfLabelsTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0180ReportLabel]";
if (verifyPresent_RO0180ReportLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0180ReportOutputExcelRadioButton]";
if (verifyPresent_RO0180ReportOutputExcelRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0180StartLabel]";
if (verifyPresent_RO0180StartLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0180EndLabel]";
if (verifyPresent_RO0180EndLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0180ReportUOMLabel]";
if (verifyPresent_RO0180ReportUOMLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0180CatalogueCategoryLabel]";
if (verifyPresent_RO0180CatalogueCategoryLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0180AgentLabel]";
if (verifyPresent_RO0180AgentLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0180SelecteAllProductAlternateIDButton]";
if (verifyPresent_RO0180SelecteAllProductAlternateIDButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0190ReportLabel]";
if (verifyPresent_RO0190ReportLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0190ReportOutputPDFRadioButton]";
if (verifyPresent_RO0190ReportOutputPDFRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0190SelecteAllCatalogueCategoryButton]";
if (verifyPresent_RO0190SelecteAllCatalogueCategoryButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0190SelecteAllProductAlternateIDButton]";
if (verifyPresent_RO0190SelecteAllProductAlternateIDButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0190HPTypeLabel]";
if (verifyPresent_RO0190HPTypeLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0190HPCodeNameLabel]";
if (verifyPresent_RO0190HPCodeNameLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0200ReportLabel]";
if (verifyPresent_RO0200ReportLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0200ReportOutputExcelRadioButton]";
if (verifyPresent_RO0200ReportOutputExcelRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0200ReplenishmentSourceLabel]";
if (verifyPresent_RO0200ReplenishmentSourceLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0200OSStatusLabel]";
if (verifyPresent_RO0200OSStatusLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0200SelecteAllOSButton]";
if (verifyPresent_RO0200SelecteAllOSButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0210ReportLabel]";
if (verifyPresent_RO0210ReportLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0210ReportOutputPDFRadioButton]";
if (verifyPresent_RO0210ReportOutputPDFRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0210ReportOutputExcelRadioButton]";
if (verifyPresent_RO0210ReportOutputExcelRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0210CatalogueCategoryLabel]";
if (verifyPresent_RO0210CatalogueCategoryLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0210ProductAlternateIDLabel]";
if (verifyPresent_RO0210ProductAlternateIDLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0210RecallLotNumberLabel]";
if (verifyPresent_RO0210RecallLotNumberLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0210HoldingPointLabel]";
if (verifyPresent_RO0210HoldingPointLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0219ReportLabel]";
if (verifyPresent_RO0219ReportLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0219ReportOutputPDFRadioButton]";
if (verifyPresent_RO0219ReportOutputPDFRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0219StartDateTextBox]";
if (verifyPresent_RO0219StartDateTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0219EndDateTextBox]";
if (verifyPresent_RO0219EndDateTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0219HPCodeNameLabel]";
if (verifyPresent_RO0219HPCodeNameLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0230ReportLabel]";
if (verifyPresent_RO0230ReportLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0230ReportOutputPDFRadioButton]";
if (verifyPresent_RO0230ReportOutputPDFRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0230HPNameLabel]";
if (verifyPresent_RO0230HPNameLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0230StartDateTextBox]";
if (verifyPresent_RO0230StartDateTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0230EndDateTextBox]";
if (verifyPresent_RO0230EndDateTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0230SelecteAllCatalogueCategoryButton]";
if (verifyPresent_RO0230SelecteAllCatalogueCategoryButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0230SelecteAllProductAlternateIDButton]";
if (verifyPresent_RO0230SelecteAllProductAlternateIDButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0260ReportLabel]";
if (verifyPresent_RO0260ReportLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0260ReportOutputPDFRadioButton]";
if (verifyPresent_RO0260ReportOutputPDFRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0260ReqTypeLabel]";
if (verifyPresent_RO0260ReqTypeLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0260ReqIDTextBox]";
if (verifyPresent_RO0260ReqIDTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0260SelecteAllDeliveryZonesButton]";
if (verifyPresent_RO0260SelecteAllDeliveryZonesButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0290ReportLabel]";
if (verifyPresent_RO0290ReportLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0290ReportOutputPDFRadioButton]";
if (verifyPresent_RO0290ReportOutputPDFRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0290SelectHPTypeButton]";
if (verifyPresent_RO0290SelectHPTypeButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0290SelecteAllHPTypesButton]";
if (verifyPresent_RO0290SelecteAllHPTypesButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0290SelecteAllProductAlternateIDButton]";
if (verifyPresent_RO0290SelecteAllProductAlternateIDButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0290SelectProductAlternateIDButton]";
if (verifyPresent_RO0290SelectProductAlternateIDButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0295ReportLabel]";
if (verifyPresent_RO0295ReportLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0295ReportOutputPDFRadioButton]";
if (verifyPresent_RO0295ReportOutputPDFRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0295ReportOutputExcelRadioButton]";
if (verifyPresent_RO0295ReportOutputExcelRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0295SelecteAllReqStatusButton]";
if (verifyPresent_RO0295SelecteAllReqStatusButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0300ReportLabel]";
if (verifyPresent_RO0300ReportLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0300ReportOutputExcelRadioButton]";
if (verifyPresent_RO0300ReportOutputExcelRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0300MassReqIDTextBox]";
if (verifyPresent_RO0300MassReqIDTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0315ReportLabel]";
if (verifyPresent_RO0315ReportLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0315ReportOutputExcelRadioButton]";
if (verifyPresent_RO0315ReportOutputExcelRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0315DrilldownLevelLabel]";
if (verifyPresent_RO0315DrilldownLevelLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0315HPTypeLabel]";
if (verifyPresent_RO0315HPTypeLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0315ReplenishmentSourceLabel]";
if (verifyPresent_RO0315ReplenishmentSourceLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0315HPLTextBox]";
if (verifyPresent_RO0315HPLTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0315ProdAltIDTextBox]";
if (verifyPresent_RO0315ProdAltIDTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0315LotNumberTextBox]";
if (verifyPresent_RO0315LotNumberTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0350ReportLabel]";
if (verifyPresent_RO0350ReportLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0350ReportOutputExcelRadioButton]";
if (verifyPresent_RO0350ReportOutputExcelRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0350StartDateTextBox]";
if (verifyPresent_RO0350StartDateTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0350EndDateTextBox]";
if (verifyPresent_RO0350EndDateTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0365ReportLabel]";
if (verifyPresent_RO0365ReportLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0365ReportOutputExcelRadioButton]";
if (verifyPresent_RO0365ReportOutputExcelRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0365StartDateTextBox]";
if (verifyPresent_RO0365StartDateTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0365EndDateTextBox]";
if (verifyPresent_RO0365EndDateTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0365PanoramaUserLabel]";
if (verifyPresent_RO0365PanoramaUserLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0370ReportLabel]";
if (verifyPresent_RO0370ReportLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0370ReportOutputPDFRadioButton]";
if (verifyPresent_RO0370ReportOutputPDFRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0370SelecteAllCatalogueCategoryButton]";
if (verifyPresent_RO0370SelecteAllCatalogueCategoryButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0370SelecteAllContractStatusButton]";
if (verifyPresent_RO0370SelecteAllContractStatusButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0374ReportLabel]";
if (verifyPresent_RO0374ReportLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0374ReportOutputPDFRadioButton]";
if (verifyPresent_RO0374ReportOutputPDFRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0374ASCIDTextBox]";
if (verifyPresent_RO0374ASCIDTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0380ReportLabel]";
if (verifyPresent_RO0380ReportLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0380ReportOutputPDFRadioButton]";
if (verifyPresent_RO0380ReportOutputPDFRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0380IncludeHPLLabel]";
if (verifyPresent_RO0380IncludeHPLLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0385ReportLabel]";
if (verifyPresent_RO0385ReportLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0385ReportOutputPDFRadioButton]";
if (verifyPresent_RO0385ReportOutputPDFRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0385ManufacturerLabel]";
if (verifyPresent_RO0385ManufacturerLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0385HPLTypeLabel]";
if (verifyPresent_RO0385HPLTypeLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0385SelecteAllTradeNameButton]";
if (verifyPresent_RO0385SelecteAllTradeNameButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0385NotesTextBox]";
if (verifyPresent_RO0385NotesTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0385LotStatusLabel]";
if (verifyPresent_RO0385LotStatusLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0387ReportLabel]";
if (verifyPresent_RO0387ReportLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0387ReportOutputPDFRadioButton]";
if (verifyPresent_RO0387ReportOutputPDFRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0387StartDateTextBox]";
if (verifyPresent_RO0387StartDateTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0387EndDateTextBox]";
if (verifyPresent_RO0387EndDateTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0390ReportLabel]";
if (verifyPresent_RO0390ReportLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0390ReportOutputExcelRadioButton]";
if (verifyPresent_RO0390ReportOutputExcelRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0390StartDateTextBox]";
if (verifyPresent_RO0390StartDateTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0390EndDateTextBox]";
if (verifyPresent_RO0390EndDateTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0390SelecteAllHPChartButton]";
if (verifyPresent_RO0390SelecteAllHPChartButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0390InvoiceStatusLabel]";
if (verifyPresent_RO0390InvoiceStatusLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0390TransactionLabel]";
if (verifyPresent_RO0390TransactionLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0400ReportLabel]";
if (verifyPresent_RO0400ReportLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0400ReportOutputPDFRadioButton]";
if (verifyPresent_RO0400ReportOutputPDFRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0400SPRNumberTextBox]";
if (verifyPresent_RO0400SPRNumberTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0410ReportLabel]";
if (verifyPresent_RO0410ReportLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0410ReportOutputPDFRadioButton]";
if (verifyPresent_RO0410ReportOutputPDFRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0410PONumberTextBox]";
if (verifyPresent_RO0410PONumberTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0420ReportLabel]";
if (verifyPresent_RO0420ReportLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0420ReportOutputPDFRadioButton]";
if (verifyPresent_RO0420ReportOutputPDFRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0420ProdDeliveryRequestNumberTextBox]";
if (verifyPresent_RO0420ProdDeliveryRequestNumberTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0430ReportLabel]";
if (verifyPresent_RO0430ReportLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0430ReportOutputPDFRadioButton]";
if (verifyPresent_RO0430ReportOutputPDFRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0430ReportOutputExcelRadioButton]";
if (verifyPresent_RO0430ReportOutputExcelRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0430StartDateTextBox]";
if (verifyPresent_RO0430StartDateTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0430EndDateTextBox]";
if (verifyPresent_RO0430EndDateTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0440ReportLabel]";
if (verifyPresent_RO0440ReportLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0440ReportOutputPDFRadioButton]";
if (verifyPresent_RO0440ReportOutputPDFRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0440PDRNumberTextBox]";
if (verifyPresent_RO0440PDRNumberTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO9200AReportLabel]";
if (verifyPresent_RO9200AReportLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO9200AReportOutputPDFRadioButton]";
if (verifyPresent_RO9200AReportOutputPDFRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO9200ACountNumberTextBox]";
if (verifyPresent_RO9200ACountNumberTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO9200APageBreakLabel]";
if (verifyPresent_RO9200APageBreakLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO9200AHPLTypeLabel]";
if (verifyPresent_RO9200AHPLTypeLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO9200ASelecteAllHPLCodeButton]";
if (verifyPresent_RO9200ASelecteAllHPLCodeButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO9200BReportLabel]";
if (verifyPresent_RO9200BReportLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO9200BReportOutputPDFRadioButton]";
if (verifyPresent_RO9200BReportOutputPDFRadioButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO9200BVarianceBasedOnLabel]";
if (verifyPresent_RO9200BVarianceBasedOnLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO9200BCountNumberTextBox]";
if (verifyPresent_RO9200BCountNumberTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO9200BDollarVarianceThresholdTextBox]";
if (verifyPresent_RO9200BDollarVarianceThresholdTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO9200BQtyVarianceThresholdTextBox]";
if (verifyPresent_RO9200BQtyVarianceThresholdTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO9200BPercentVarianceThresholdTextBox]";
if (verifyPresent_RO9200BPercentVarianceThresholdTextBox(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO9200BSortSequenceLabel]";
if (verifyPresent_RO9200BSortSequenceLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO9200BHPLTypeLabel]";
if (verifyPresent_RO9200BHPLTypeLabel(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO9200BSelecteAllHPLCodeButton]";
if (verifyPresent_RO9200BSelecteAllHPLCodeButton(driver, properties) == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
