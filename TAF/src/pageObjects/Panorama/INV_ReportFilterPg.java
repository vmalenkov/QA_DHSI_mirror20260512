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

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0030ReportOutputExcelDataOnlyRadioButton")
private WebElement RO0030ReportOutputExcelDataOnlyRadioButton;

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

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0090ReportOutputExcelDataOnlyRadioButton")
private WebElement RO0090ReportOutputExcelDataOnlyRadioButton;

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

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0100ReportOutputExcelDataOnlyRadioButton")
private WebElement RO0100ReportOutputExcelDataOnlyRadioButton;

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

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0120ReportOutputExcelDataOnlyRadioButton")
private WebElement RO0120ReportOutputExcelDataOnlyRadioButton;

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

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0158ReportOutputExcelDataOnlyRadioButton")
private WebElement RO0158ReportOutputExcelDataOnlyRadioButton;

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

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0180ReportOutputExcelDataOnlyRadioButton")
private WebElement RO0180ReportOutputExcelDataOnlyRadioButton;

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

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0200ReportOutputExcelDataOnlyRadioButton")
private WebElement RO0200ReportOutputExcelDataOnlyRadioButton;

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

public void click_ReportRO0010Label(){
ReportRO0010Label.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReportRO0010Label_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ReportRO0010Label).click(ReportRO0010Label).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReportRO0010Label_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReportRO0010Label);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_ReportRO0010Label(){
if (getElement_ReportRO0010Label() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ReportRO0010Label");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ReportRO0010Label()==null) return null;
}
ReportRO0010Label.isDisplayed();
return ReportRO0010Label;
}

public WebElement verifyEnabled_ReportRO0010Label() throws Exception {
try{
ReportRO0010Label.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ReportRO0010Label.isEnabled()) {
throw new Exception("ReportRO0010Label is not Enabled");
}
return ReportRO0010Label;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReportRO0010Label(){
try{
return waitForObject(this.PAGE, "ReportRO0010Label");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_ReportRO0010Label(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ReportRO0010Label).perform();
ReportRO0010Label.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0010ReportOutputRadioButton(String attributeName, String expectedValue){
if(RO0010ReportOutputRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0010ReportOutputRadioButton(){
if (getElement_RO0010ReportOutputRadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0010ReportOutputRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0010ReportOutputRadioButton()==null) return null;
}
RO0010ReportOutputRadioButton.isDisplayed();
return RO0010ReportOutputRadioButton;
}

public WebElement verifyEnabled_RO0010ReportOutputRadioButton() throws Exception {
try{
RO0010ReportOutputRadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0010ReportOutputRadioButton.isEnabled()) {
throw new Exception("RO0010ReportOutputRadioButton is not Enabled");
}
return RO0010ReportOutputRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0010ReportOutputRadioButton(){
try{
return waitForObject(this.PAGE, "RO0010ReportOutputRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0010ReportOutputRadioButton(){
if(!RO0010ReportOutputRadioButton.isSelected()){
RO0010ReportOutputRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0010ReportOutputRadioButton(){
return RO0010ReportOutputRadioButton.isSelected();
}

public void click_RO0010HPCLabel(){
RO0010HPCLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0010HPCLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0010HPCLabel).click(RO0010HPCLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0010HPCLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0010HPCLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0010HPCLabel(){
if (getElement_RO0010HPCLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0010HPCLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0010HPCLabel()==null) return null;
}
RO0010HPCLabel.isDisplayed();
return RO0010HPCLabel;
}

public WebElement verifyEnabled_RO0010HPCLabel() throws Exception {
try{
RO0010HPCLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0010HPCLabel.isEnabled()) {
throw new Exception("RO0010HPCLabel is not Enabled");
}
return RO0010HPCLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0010HPCLabel(){
try{
return waitForObject(this.PAGE, "RO0010HPCLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0010HPCLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0010HPCLabel).perform();
RO0010HPCLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0010HPCList(String attributeName, String expectedValue){
if(RO0010HPCList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0010HPCList(){
if (getElement_RO0010HPCList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0010HPCList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0010HPCList()==null) return null;
}
RO0010HPCList.isDisplayed();
return RO0010HPCList;
}

public WebElement verifyEnabled_RO0010HPCList() throws Exception {
try{
RO0010HPCList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0010HPCList.isEnabled()) {
throw new Exception("RO0010HPCList is not Enabled");
}
return RO0010HPCList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0010HPCList(){
try{
return waitForObject(this.PAGE, "RO0010HPCList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0010HPCList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0010HPCList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0010HPCList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0010HPCList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0010HPLTypeLabel(){
RO0010HPLTypeLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0010HPLTypeLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0010HPLTypeLabel).click(RO0010HPLTypeLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0010HPLTypeLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0010HPLTypeLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0010HPLTypeLabel(){
if (getElement_RO0010HPLTypeLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0010HPLTypeLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0010HPLTypeLabel()==null) return null;
}
RO0010HPLTypeLabel.isDisplayed();
return RO0010HPLTypeLabel;
}

public WebElement verifyEnabled_RO0010HPLTypeLabel() throws Exception {
try{
RO0010HPLTypeLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0010HPLTypeLabel.isEnabled()) {
throw new Exception("RO0010HPLTypeLabel is not Enabled");
}
return RO0010HPLTypeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0010HPLTypeLabel(){
try{
return waitForObject(this.PAGE, "RO0010HPLTypeLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0010HPLTypeLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0010HPLTypeLabel).perform();
RO0010HPLTypeLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0010HPLTypeList(String attributeName, String expectedValue){
if(RO0010HPLTypeList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0010HPLTypeList(){
if (getElement_RO0010HPLTypeList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0010HPLTypeList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0010HPLTypeList()==null) return null;
}
RO0010HPLTypeList.isDisplayed();
return RO0010HPLTypeList;
}

public WebElement verifyEnabled_RO0010HPLTypeList() throws Exception {
try{
RO0010HPLTypeList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0010HPLTypeList.isEnabled()) {
throw new Exception("RO0010HPLTypeList is not Enabled");
}
return RO0010HPLTypeList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0010HPLTypeList(){
try{
return waitForObject(this.PAGE, "RO0010HPLTypeList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0010HPLTypeList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0010HPLTypeList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0010HPLTypeList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0010HPLTypeList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0010AvailableLotStatusList(String attributeName, String expectedValue){
if(RO0010AvailableLotStatusList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0010AvailableLotStatusList(){
if (getElement_RO0010AvailableLotStatusList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0010AvailableLotStatusList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0010AvailableLotStatusList()==null) return null;
}
RO0010AvailableLotStatusList.isDisplayed();
return RO0010AvailableLotStatusList;
}

public WebElement verifyEnabled_RO0010AvailableLotStatusList() throws Exception {
try{
RO0010AvailableLotStatusList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0010AvailableLotStatusList.isEnabled()) {
throw new Exception("RO0010AvailableLotStatusList is not Enabled");
}
return RO0010AvailableLotStatusList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0010AvailableLotStatusList(){
try{
return waitForObject(this.PAGE, "RO0010AvailableLotStatusList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0010AvailableLotStatusList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0010AvailableLotStatusList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0010AvailableLotStatusList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0010AvailableLotStatusList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0010SlectAllLotStatusButton(){
RO0010SlectAllLotStatusButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0010SlectAllLotStatusButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0010SlectAllLotStatusButton).click(RO0010SlectAllLotStatusButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0010SlectAllLotStatusButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0010SlectAllLotStatusButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0010SlectAllLotStatusButton(String attributeName, String expectedValue){
if(RO0010SlectAllLotStatusButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0010SlectAllLotStatusButton(){
if (getElement_RO0010SlectAllLotStatusButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0010SlectAllLotStatusButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0010SlectAllLotStatusButton()==null) return null;
}
RO0010SlectAllLotStatusButton.isDisplayed();
return RO0010SlectAllLotStatusButton;
}

public WebElement verifyEnabled_RO0010SlectAllLotStatusButton() throws Exception {
try{
RO0010SlectAllLotStatusButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0010SlectAllLotStatusButton.isEnabled()) {
throw new Exception("RO0010SlectAllLotStatusButton is not Enabled");
}
return RO0010SlectAllLotStatusButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0010SlectAllLotStatusButton(){
try{
return waitForObject(this.PAGE, "RO0010SlectAllLotStatusButton");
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

public WebElement verifyPresent_RO0010SelectedLotStatusList(){
if (getElement_RO0010SelectedLotStatusList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0010SelectedLotStatusList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0010SelectedLotStatusList()==null) return null;
}
RO0010SelectedLotStatusList.isDisplayed();
return RO0010SelectedLotStatusList;
}

public WebElement verifyEnabled_RO0010SelectedLotStatusList() throws Exception {
try{
RO0010SelectedLotStatusList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0010SelectedLotStatusList.isEnabled()) {
throw new Exception("RO0010SelectedLotStatusList is not Enabled");
}
return RO0010SelectedLotStatusList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0010SelectedLotStatusList(){
try{
return waitForObject(this.PAGE, "RO0010SelectedLotStatusList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0010SelectedLotStatusList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0010SelectedLotStatusList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0010SelectedLotStatusList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0010SelectedLotStatusList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0010ProductAltIDLabel(){
RO0010ProductAltIDLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0010ProductAltIDLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0010ProductAltIDLabel).click(RO0010ProductAltIDLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0010ProductAltIDLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0010ProductAltIDLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0010ProductAltIDLabel(){
if (getElement_RO0010ProductAltIDLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0010ProductAltIDLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0010ProductAltIDLabel()==null) return null;
}
RO0010ProductAltIDLabel.isDisplayed();
return RO0010ProductAltIDLabel;
}

public WebElement verifyEnabled_RO0010ProductAltIDLabel() throws Exception {
try{
RO0010ProductAltIDLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0010ProductAltIDLabel.isEnabled()) {
throw new Exception("RO0010ProductAltIDLabel is not Enabled");
}
return RO0010ProductAltIDLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0010ProductAltIDLabel(){
try{
return waitForObject(this.PAGE, "RO0010ProductAltIDLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0010ProductAltIDLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0010ProductAltIDLabel).perform();
RO0010ProductAltIDLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0010ProductAltIDList(String attributeName, String expectedValue){
if(RO0010ProductAltIDList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0010ProductAltIDList(){
if (getElement_RO0010ProductAltIDList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0010ProductAltIDList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0010ProductAltIDList()==null) return null;
}
RO0010ProductAltIDList.isDisplayed();
return RO0010ProductAltIDList;
}

public WebElement verifyEnabled_RO0010ProductAltIDList() throws Exception {
try{
RO0010ProductAltIDList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0010ProductAltIDList.isEnabled()) {
throw new Exception("RO0010ProductAltIDList is not Enabled");
}
return RO0010ProductAltIDList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0010ProductAltIDList(){
try{
return waitForObject(this.PAGE, "RO0010ProductAltIDList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0010ProductAltIDList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0010ProductAltIDList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0010ProductAltIDList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0010ProductAltIDList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0010MonthsToExpiryLabel(){
RO0010MonthsToExpiryLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0010MonthsToExpiryLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0010MonthsToExpiryLabel).click(RO0010MonthsToExpiryLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0010MonthsToExpiryLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0010MonthsToExpiryLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0010MonthsToExpiryLabel(){
if (getElement_RO0010MonthsToExpiryLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0010MonthsToExpiryLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0010MonthsToExpiryLabel()==null) return null;
}
RO0010MonthsToExpiryLabel.isDisplayed();
return RO0010MonthsToExpiryLabel;
}

public WebElement verifyEnabled_RO0010MonthsToExpiryLabel() throws Exception {
try{
RO0010MonthsToExpiryLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0010MonthsToExpiryLabel.isEnabled()) {
throw new Exception("RO0010MonthsToExpiryLabel is not Enabled");
}
return RO0010MonthsToExpiryLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0010MonthsToExpiryLabel(){
try{
return waitForObject(this.PAGE, "RO0010MonthsToExpiryLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0010MonthsToExpiryLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0010MonthsToExpiryLabel).perform();
RO0010MonthsToExpiryLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0010MonthsToExpiryList(String attributeName, String expectedValue){
if(RO0010MonthsToExpiryList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0010MonthsToExpiryList(){
if (getElement_RO0010MonthsToExpiryList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0010MonthsToExpiryList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0010MonthsToExpiryList()==null) return null;
}
RO0010MonthsToExpiryList.isDisplayed();
return RO0010MonthsToExpiryList;
}

public WebElement verifyEnabled_RO0010MonthsToExpiryList() throws Exception {
try{
RO0010MonthsToExpiryList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0010MonthsToExpiryList.isEnabled()) {
throw new Exception("RO0010MonthsToExpiryList is not Enabled");
}
return RO0010MonthsToExpiryList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0010MonthsToExpiryList(){
try{
return waitForObject(this.PAGE, "RO0010MonthsToExpiryList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0010MonthsToExpiryList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0010MonthsToExpiryList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0010MonthsToExpiryList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0010MonthsToExpiryList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_GenerateReportNowButton(){
GenerateReportNowButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_GenerateReportNowButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(GenerateReportNowButton).click(GenerateReportNowButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_GenerateReportNowButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", GenerateReportNowButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_GenerateReportNowButton(String attributeName, String expectedValue){
if(GenerateReportNowButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_GenerateReportNowButton(){
if (getElement_GenerateReportNowButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "GenerateReportNowButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_GenerateReportNowButton()==null) return null;
}
GenerateReportNowButton.isDisplayed();
return GenerateReportNowButton;
}

public WebElement verifyEnabled_GenerateReportNowButton() throws Exception {
try{
GenerateReportNowButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!GenerateReportNowButton.isEnabled()) {
throw new Exception("GenerateReportNowButton is not Enabled");
}
return GenerateReportNowButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_GenerateReportNowButton(){
try{
return waitForObject(this.PAGE, "GenerateReportNowButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ScheduleReportButton(){
ScheduleReportButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ScheduleReportButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ScheduleReportButton).click(ScheduleReportButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ScheduleReportButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ScheduleReportButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ScheduleReportButton(String attributeName, String expectedValue){
if(ScheduleReportButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ScheduleReportButton(){
if (getElement_ScheduleReportButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ScheduleReportButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ScheduleReportButton()==null) return null;
}
ScheduleReportButton.isDisplayed();
return ScheduleReportButton;
}

public WebElement verifyEnabled_ScheduleReportButton() throws Exception {
try{
ScheduleReportButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ScheduleReportButton.isEnabled()) {
throw new Exception("ScheduleReportButton is not Enabled");
}
return ScheduleReportButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ScheduleReportButton(){
try{
return waitForObject(this.PAGE, "ScheduleReportButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ResetButton(){
ResetButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ResetButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ResetButton).click(ResetButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ResetButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ResetButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ResetButton(String attributeName, String expectedValue){
if(ResetButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ResetButton(){
if (getElement_ResetButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ResetButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ResetButton()==null) return null;
}
ResetButton.isDisplayed();
return ResetButton;
}

public WebElement verifyEnabled_ResetButton() throws Exception {
try{
ResetButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ResetButton.isEnabled()) {
throw new Exception("ResetButton is not Enabled");
}
return ResetButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ResetButton(){
try{
return waitForObject(this.PAGE, "ResetButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_ReturnButton(){
ReturnButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReturnButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(ReturnButton).click(ReturnButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_ReturnButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", ReturnButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_ReturnButton(String attributeName, String expectedValue){
if(ReturnButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_ReturnButton(){
if (getElement_ReturnButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "ReturnButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_ReturnButton()==null) return null;
}
ReturnButton.isDisplayed();
return ReturnButton;
}

public WebElement verifyEnabled_ReturnButton() throws Exception {
try{
ReturnButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!ReturnButton.isEnabled()) {
throw new Exception("ReturnButton is not Enabled");
}
return ReturnButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_ReturnButton(){
try{
return waitForObject(this.PAGE, "ReturnButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RO0020ReportLabel(){
RO0020ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0020ReportLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0020ReportLabel).click(RO0020ReportLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0020ReportLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0020ReportLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0020ReportLabel(){
if (getElement_RO0020ReportLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0020ReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0020ReportLabel()==null) return null;
}
RO0020ReportLabel.isDisplayed();
return RO0020ReportLabel;
}

public WebElement verifyEnabled_RO0020ReportLabel() throws Exception {
try{
RO0020ReportLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0020ReportLabel.isEnabled()) {
throw new Exception("RO0020ReportLabel is not Enabled");
}
return RO0020ReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0020ReportLabel(){
try{
return waitForObject(this.PAGE, "RO0020ReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0020ReportLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0020ReportLabel).perform();
RO0020ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0020ReportOutputRadioButton(String attributeName, String expectedValue){
if(RO0020ReportOutputRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0020ReportOutputRadioButton(){
if (getElement_RO0020ReportOutputRadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0020ReportOutputRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0020ReportOutputRadioButton()==null) return null;
}
RO0020ReportOutputRadioButton.isDisplayed();
return RO0020ReportOutputRadioButton;
}

public WebElement verifyEnabled_RO0020ReportOutputRadioButton() throws Exception {
try{
RO0020ReportOutputRadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0020ReportOutputRadioButton.isEnabled()) {
throw new Exception("RO0020ReportOutputRadioButton is not Enabled");
}
return RO0020ReportOutputRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0020ReportOutputRadioButton(){
try{
return waitForObject(this.PAGE, "RO0020ReportOutputRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0020ReportOutputRadioButton(){
if(!RO0020ReportOutputRadioButton.isSelected()){
RO0020ReportOutputRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0020ReportOutputRadioButton(){
return RO0020ReportOutputRadioButton.isSelected();
}

public void click_RO0020DrillDownOrderDetailsLabel(){
RO0020DrillDownOrderDetailsLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0020DrillDownOrderDetailsLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0020DrillDownOrderDetailsLabel).click(RO0020DrillDownOrderDetailsLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0020DrillDownOrderDetailsLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0020DrillDownOrderDetailsLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0020DrillDownOrderDetailsLabel(){
if (getElement_RO0020DrillDownOrderDetailsLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0020DrillDownOrderDetailsLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0020DrillDownOrderDetailsLabel()==null) return null;
}
RO0020DrillDownOrderDetailsLabel.isDisplayed();
return RO0020DrillDownOrderDetailsLabel;
}

public WebElement verifyEnabled_RO0020DrillDownOrderDetailsLabel() throws Exception {
try{
RO0020DrillDownOrderDetailsLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0020DrillDownOrderDetailsLabel.isEnabled()) {
throw new Exception("RO0020DrillDownOrderDetailsLabel is not Enabled");
}
return RO0020DrillDownOrderDetailsLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0020DrillDownOrderDetailsLabel(){
try{
return waitForObject(this.PAGE, "RO0020DrillDownOrderDetailsLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0020DrillDownOrderDetailsLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0020DrillDownOrderDetailsLabel).perform();
RO0020DrillDownOrderDetailsLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0020DrillDownOrderDetailsList(String attributeName, String expectedValue){
if(RO0020DrillDownOrderDetailsList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0020DrillDownOrderDetailsList(){
if (getElement_RO0020DrillDownOrderDetailsList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0020DrillDownOrderDetailsList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0020DrillDownOrderDetailsList()==null) return null;
}
RO0020DrillDownOrderDetailsList.isDisplayed();
return RO0020DrillDownOrderDetailsList;
}

public WebElement verifyEnabled_RO0020DrillDownOrderDetailsList() throws Exception {
try{
RO0020DrillDownOrderDetailsList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0020DrillDownOrderDetailsList.isEnabled()) {
throw new Exception("RO0020DrillDownOrderDetailsList is not Enabled");
}
return RO0020DrillDownOrderDetailsList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0020DrillDownOrderDetailsList(){
try{
return waitForObject(this.PAGE, "RO0020DrillDownOrderDetailsList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0020DrillDownOrderDetailsList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0020DrillDownOrderDetailsList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0020DrillDownOrderDetailsList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0020DrillDownOrderDetailsList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0030ReportLabel(){
RO0030ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0030ReportLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0030ReportLabel).click(RO0030ReportLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0030ReportLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0030ReportLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0030ReportLabel(){
if (getElement_RO0030ReportLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0030ReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0030ReportLabel()==null) return null;
}
RO0030ReportLabel.isDisplayed();
return RO0030ReportLabel;
}

public WebElement verifyEnabled_RO0030ReportLabel() throws Exception {
try{
RO0030ReportLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0030ReportLabel.isEnabled()) {
throw new Exception("RO0030ReportLabel is not Enabled");
}
return RO0030ReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0030ReportLabel(){
try{
return waitForObject(this.PAGE, "RO0030ReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0030ReportLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0030ReportLabel).perform();
RO0030ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0030ReportOutputExcelRadioButton(String attributeName, String expectedValue){
if(RO0030ReportOutputExcelRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0030ReportOutputExcelRadioButton(){
if (getElement_RO0030ReportOutputExcelRadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0030ReportOutputExcelRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0030ReportOutputExcelRadioButton()==null) return null;
}
RO0030ReportOutputExcelRadioButton.isDisplayed();
return RO0030ReportOutputExcelRadioButton;
}

public WebElement verifyEnabled_RO0030ReportOutputExcelRadioButton() throws Exception {
try{
RO0030ReportOutputExcelRadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0030ReportOutputExcelRadioButton.isEnabled()) {
throw new Exception("RO0030ReportOutputExcelRadioButton is not Enabled");
}
return RO0030ReportOutputExcelRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0030ReportOutputExcelRadioButton(){
try{
return waitForObject(this.PAGE, "RO0030ReportOutputExcelRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0030ReportOutputExcelRadioButton(){
if(!RO0030ReportOutputExcelRadioButton.isSelected()){
RO0030ReportOutputExcelRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0030ReportOutputExcelRadioButton(){
return RO0030ReportOutputExcelRadioButton.isSelected();
}

public boolean verifyAttribute_RO0030ReportOutputExcelDataOnlyRadioButton(String attributeName, String expectedValue){
if(RO0030ReportOutputExcelDataOnlyRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0030ReportOutputExcelDataOnlyRadioButton(){
if (getElement_RO0030ReportOutputExcelDataOnlyRadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0030ReportOutputExcelDataOnlyRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0030ReportOutputExcelDataOnlyRadioButton()==null) return null;
}
RO0030ReportOutputExcelDataOnlyRadioButton.isDisplayed();
return RO0030ReportOutputExcelDataOnlyRadioButton;
}

public WebElement verifyEnabled_RO0030ReportOutputExcelDataOnlyRadioButton() throws Exception {
try{
RO0030ReportOutputExcelDataOnlyRadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0030ReportOutputExcelDataOnlyRadioButton.isEnabled()) {
throw new Exception("RO0030ReportOutputExcelDataOnlyRadioButton is not Enabled");
}
return RO0030ReportOutputExcelDataOnlyRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0030ReportOutputExcelDataOnlyRadioButton(){
try{
return waitForObject(this.PAGE, "RO0030ReportOutputExcelDataOnlyRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0030ReportOutputExcelDataOnlyRadioButton(){
if(!RO0030ReportOutputExcelDataOnlyRadioButton.isSelected()){
RO0030ReportOutputExcelDataOnlyRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0030ReportOutputExcelDataOnlyRadioButton(){
return RO0030ReportOutputExcelDataOnlyRadioButton.isSelected();
}

public void fill_RO0030StartDateTextBox(String expectedValue, long millis) throws Exception {
RO0030StartDateTextBox.clear();
if(expectedValue.trim().length()>0){
RO0030StartDateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO0030StartDateTextBox(){
RO0030StartDateTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0030StartDateTextBox(){
RO0030StartDateTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0030StartDateTextBox(){
if (getElement_RO0030StartDateTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0030StartDateTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0030StartDateTextBox()==null) return null;
}
RO0030StartDateTextBox.isDisplayed();
return RO0030StartDateTextBox;
}

public WebElement verifyEnabled_RO0030StartDateTextBox() throws Exception {
try{
RO0030StartDateTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0030StartDateTextBox.isEnabled()) {
throw new Exception("RO0030StartDateTextBox is not Enabled");
}
return RO0030StartDateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0030StartDateTextBox(){
try{
return waitForObject(this.PAGE, "RO0030StartDateTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0030StartDateTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0030StartDateTextBox).perform();
RO0030StartDateTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_RO0030EndDateTextBox(String expectedValue, long millis) throws Exception {
RO0030EndDateTextBox.clear();
if(expectedValue.trim().length()>0){
RO0030EndDateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO0030EndDateTextBox(){
RO0030EndDateTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0030EndDateTextBox(){
RO0030EndDateTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0030EndDateTextBox(){
if (getElement_RO0030EndDateTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0030EndDateTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0030EndDateTextBox()==null) return null;
}
RO0030EndDateTextBox.isDisplayed();
return RO0030EndDateTextBox;
}

public WebElement verifyEnabled_RO0030EndDateTextBox() throws Exception {
try{
RO0030EndDateTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0030EndDateTextBox.isEnabled()) {
throw new Exception("RO0030EndDateTextBox is not Enabled");
}
return RO0030EndDateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0030EndDateTextBox(){
try{
return waitForObject(this.PAGE, "RO0030EndDateTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0030EndDateTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0030EndDateTextBox).perform();
RO0030EndDateTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0030HPLabel(){
RO0030HPLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0030HPLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0030HPLabel).click(RO0030HPLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0030HPLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0030HPLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0030HPLabel(){
if (getElement_RO0030HPLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0030HPLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0030HPLabel()==null) return null;
}
RO0030HPLabel.isDisplayed();
return RO0030HPLabel;
}

public WebElement verifyEnabled_RO0030HPLabel() throws Exception {
try{
RO0030HPLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0030HPLabel.isEnabled()) {
throw new Exception("RO0030HPLabel is not Enabled");
}
return RO0030HPLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0030HPLabel(){
try{
return waitForObject(this.PAGE, "RO0030HPLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0030HPLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0030HPLabel).perform();
RO0030HPLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0030HPList(String attributeName, String expectedValue){
if(RO0030HPList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0030HPList(){
if (getElement_RO0030HPList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0030HPList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0030HPList()==null) return null;
}
RO0030HPList.isDisplayed();
return RO0030HPList;
}

public WebElement verifyEnabled_RO0030HPList() throws Exception {
try{
RO0030HPList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0030HPList.isEnabled()) {
throw new Exception("RO0030HPList is not Enabled");
}
return RO0030HPList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0030HPList(){
try{
return waitForObject(this.PAGE, "RO0030HPList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0030HPList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0030HPList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0030HPList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0030HPList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0030AvailableCICategoryList(String attributeName, String expectedValue){
if(RO0030AvailableCICategoryList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0030AvailableCICategoryList(){
if (getElement_RO0030AvailableCICategoryList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0030AvailableCICategoryList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0030AvailableCICategoryList()==null) return null;
}
RO0030AvailableCICategoryList.isDisplayed();
return RO0030AvailableCICategoryList;
}

public WebElement verifyEnabled_RO0030AvailableCICategoryList() throws Exception {
try{
RO0030AvailableCICategoryList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0030AvailableCICategoryList.isEnabled()) {
throw new Exception("RO0030AvailableCICategoryList is not Enabled");
}
return RO0030AvailableCICategoryList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0030AvailableCICategoryList(){
try{
return waitForObject(this.PAGE, "RO0030AvailableCICategoryList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0030AvailableCICategoryList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0030AvailableCICategoryList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0030AvailableCICategoryList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0030AvailableCICategoryList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0030SelectedCICategoryList(String attributeName, String expectedValue){
if(RO0030SelectedCICategoryList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0030SelectedCICategoryList(){
if (getElement_RO0030SelectedCICategoryList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0030SelectedCICategoryList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0030SelectedCICategoryList()==null) return null;
}
RO0030SelectedCICategoryList.isDisplayed();
return RO0030SelectedCICategoryList;
}

public WebElement verifyEnabled_RO0030SelectedCICategoryList() throws Exception {
try{
RO0030SelectedCICategoryList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0030SelectedCICategoryList.isEnabled()) {
throw new Exception("RO0030SelectedCICategoryList is not Enabled");
}
return RO0030SelectedCICategoryList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0030SelectedCICategoryList(){
try{
return waitForObject(this.PAGE, "RO0030SelectedCICategoryList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0030SelectedCICategoryList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0030SelectedCICategoryList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0030SelectedCICategoryList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0030SelectedCICategoryList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0030SelecteAllCICategoryButton(){
RO0030SelecteAllCICategoryButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0030SelecteAllCICategoryButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0030SelecteAllCICategoryButton).click(RO0030SelecteAllCICategoryButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0030SelecteAllCICategoryButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0030SelecteAllCICategoryButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0030SelecteAllCICategoryButton(String attributeName, String expectedValue){
if(RO0030SelecteAllCICategoryButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0030SelecteAllCICategoryButton(){
if (getElement_RO0030SelecteAllCICategoryButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0030SelecteAllCICategoryButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0030SelecteAllCICategoryButton()==null) return null;
}
RO0030SelecteAllCICategoryButton.isDisplayed();
return RO0030SelecteAllCICategoryButton;
}

public WebElement verifyEnabled_RO0030SelecteAllCICategoryButton() throws Exception {
try{
RO0030SelecteAllCICategoryButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0030SelecteAllCICategoryButton.isEnabled()) {
throw new Exception("RO0030SelecteAllCICategoryButton is not Enabled");
}
return RO0030SelecteAllCICategoryButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0030SelecteAllCICategoryButton(){
try{
return waitForObject(this.PAGE, "RO0030SelecteAllCICategoryButton");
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

public WebElement verifyPresent_RO0030AvailableProductAlternateIDList(){
if (getElement_RO0030AvailableProductAlternateIDList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0030AvailableProductAlternateIDList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0030AvailableProductAlternateIDList()==null) return null;
}
RO0030AvailableProductAlternateIDList.isDisplayed();
return RO0030AvailableProductAlternateIDList;
}

public WebElement verifyEnabled_RO0030AvailableProductAlternateIDList() throws Exception {
try{
RO0030AvailableProductAlternateIDList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0030AvailableProductAlternateIDList.isEnabled()) {
throw new Exception("RO0030AvailableProductAlternateIDList is not Enabled");
}
return RO0030AvailableProductAlternateIDList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0030AvailableProductAlternateIDList(){
try{
return waitForObject(this.PAGE, "RO0030AvailableProductAlternateIDList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0030AvailableProductAlternateIDList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0030AvailableProductAlternateIDList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0030AvailableProductAlternateIDList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0030AvailableProductAlternateIDList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0030SelectedProductAlternateIDList(String attributeName, String expectedValue){
if(RO0030SelectedProductAlternateIDList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0030SelectedProductAlternateIDList(){
if (getElement_RO0030SelectedProductAlternateIDList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0030SelectedProductAlternateIDList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0030SelectedProductAlternateIDList()==null) return null;
}
RO0030SelectedProductAlternateIDList.isDisplayed();
return RO0030SelectedProductAlternateIDList;
}

public WebElement verifyEnabled_RO0030SelectedProductAlternateIDList() throws Exception {
try{
RO0030SelectedProductAlternateIDList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0030SelectedProductAlternateIDList.isEnabled()) {
throw new Exception("RO0030SelectedProductAlternateIDList is not Enabled");
}
return RO0030SelectedProductAlternateIDList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0030SelectedProductAlternateIDList(){
try{
return waitForObject(this.PAGE, "RO0030SelectedProductAlternateIDList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0030SelectedProductAlternateIDList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0030SelectedProductAlternateIDList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0030SelectedProductAlternateIDList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0030SelectedProductAlternateIDList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0030SelecteAllProductAlternateIDButton(){
RO0030SelecteAllProductAlternateIDButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0030SelecteAllProductAlternateIDButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0030SelecteAllProductAlternateIDButton).click(RO0030SelecteAllProductAlternateIDButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0030SelecteAllProductAlternateIDButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0030SelecteAllProductAlternateIDButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0030SelecteAllProductAlternateIDButton(String attributeName, String expectedValue){
if(RO0030SelecteAllProductAlternateIDButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0030SelecteAllProductAlternateIDButton(){
if (getElement_RO0030SelecteAllProductAlternateIDButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0030SelecteAllProductAlternateIDButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0030SelecteAllProductAlternateIDButton()==null) return null;
}
RO0030SelecteAllProductAlternateIDButton.isDisplayed();
return RO0030SelecteAllProductAlternateIDButton;
}

public WebElement verifyEnabled_RO0030SelecteAllProductAlternateIDButton() throws Exception {
try{
RO0030SelecteAllProductAlternateIDButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0030SelecteAllProductAlternateIDButton.isEnabled()) {
throw new Exception("RO0030SelecteAllProductAlternateIDButton is not Enabled");
}
return RO0030SelecteAllProductAlternateIDButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0030SelecteAllProductAlternateIDButton(){
try{
return waitForObject(this.PAGE, "RO0030SelecteAllProductAlternateIDButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RO0040ReportLabel(){
RO0040ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0040ReportLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0040ReportLabel).click(RO0040ReportLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0040ReportLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0040ReportLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0040ReportLabel(){
if (getElement_RO0040ReportLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0040ReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0040ReportLabel()==null) return null;
}
RO0040ReportLabel.isDisplayed();
return RO0040ReportLabel;
}

public WebElement verifyEnabled_RO0040ReportLabel() throws Exception {
try{
RO0040ReportLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0040ReportLabel.isEnabled()) {
throw new Exception("RO0040ReportLabel is not Enabled");
}
return RO0040ReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0040ReportLabel(){
try{
return waitForObject(this.PAGE, "RO0040ReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0040ReportLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0040ReportLabel).perform();
RO0040ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0040ReportOutputPDFRadioButton(String attributeName, String expectedValue){
if(RO0040ReportOutputPDFRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0040ReportOutputPDFRadioButton(){
if (getElement_RO0040ReportOutputPDFRadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0040ReportOutputPDFRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0040ReportOutputPDFRadioButton()==null) return null;
}
RO0040ReportOutputPDFRadioButton.isDisplayed();
return RO0040ReportOutputPDFRadioButton;
}

public WebElement verifyEnabled_RO0040ReportOutputPDFRadioButton() throws Exception {
try{
RO0040ReportOutputPDFRadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0040ReportOutputPDFRadioButton.isEnabled()) {
throw new Exception("RO0040ReportOutputPDFRadioButton is not Enabled");
}
return RO0040ReportOutputPDFRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0040ReportOutputPDFRadioButton(){
try{
return waitForObject(this.PAGE, "RO0040ReportOutputPDFRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0040ReportOutputPDFRadioButton(){
if(!RO0040ReportOutputPDFRadioButton.isSelected()){
RO0040ReportOutputPDFRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0040AvailableCIList(){
if (getElement_RO0040AvailableCIList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0040AvailableCIList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0040AvailableCIList()==null) return null;
}
RO0040AvailableCIList.isDisplayed();
return RO0040AvailableCIList;
}

public WebElement verifyEnabled_RO0040AvailableCIList() throws Exception {
try{
RO0040AvailableCIList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0040AvailableCIList.isEnabled()) {
throw new Exception("RO0040AvailableCIList is not Enabled");
}
return RO0040AvailableCIList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0040AvailableCIList(){
try{
return waitForObject(this.PAGE, "RO0040AvailableCIList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0040AvailableCIList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0040AvailableCIList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0040AvailableCIList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0040AvailableCIList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0040SelectedCIList(String attributeName, String expectedValue){
if(RO0040SelectedCIList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0040SelectedCIList(){
if (getElement_RO0040SelectedCIList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0040SelectedCIList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0040SelectedCIList()==null) return null;
}
RO0040SelectedCIList.isDisplayed();
return RO0040SelectedCIList;
}

public WebElement verifyEnabled_RO0040SelectedCIList() throws Exception {
try{
RO0040SelectedCIList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0040SelectedCIList.isEnabled()) {
throw new Exception("RO0040SelectedCIList is not Enabled");
}
return RO0040SelectedCIList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0040SelectedCIList(){
try{
return waitForObject(this.PAGE, "RO0040SelectedCIList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0040SelectedCIList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0040SelectedCIList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0040SelectedCIList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0040SelectedCIList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0040SelecteAllCIButton(){
RO0040SelecteAllCIButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0040SelecteAllCIButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0040SelecteAllCIButton).click(RO0040SelecteAllCIButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0040SelecteAllCIButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0040SelecteAllCIButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0040SelecteAllCIButton(String attributeName, String expectedValue){
if(RO0040SelecteAllCIButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0040SelecteAllCIButton(){
if (getElement_RO0040SelecteAllCIButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0040SelecteAllCIButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0040SelecteAllCIButton()==null) return null;
}
RO0040SelecteAllCIButton.isDisplayed();
return RO0040SelecteAllCIButton;
}

public WebElement verifyEnabled_RO0040SelecteAllCIButton() throws Exception {
try{
RO0040SelecteAllCIButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0040SelecteAllCIButton.isEnabled()) {
throw new Exception("RO0040SelecteAllCIButton is not Enabled");
}
return RO0040SelecteAllCIButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0040SelecteAllCIButton(){
try{
return waitForObject(this.PAGE, "RO0040SelecteAllCIButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RO0040DrillDownOrderDetailsLabel(){
RO0040DrillDownOrderDetailsLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0040DrillDownOrderDetailsLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0040DrillDownOrderDetailsLabel).click(RO0040DrillDownOrderDetailsLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0040DrillDownOrderDetailsLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0040DrillDownOrderDetailsLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0040DrillDownOrderDetailsLabel(){
if (getElement_RO0040DrillDownOrderDetailsLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0040DrillDownOrderDetailsLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0040DrillDownOrderDetailsLabel()==null) return null;
}
RO0040DrillDownOrderDetailsLabel.isDisplayed();
return RO0040DrillDownOrderDetailsLabel;
}

public WebElement verifyEnabled_RO0040DrillDownOrderDetailsLabel() throws Exception {
try{
RO0040DrillDownOrderDetailsLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0040DrillDownOrderDetailsLabel.isEnabled()) {
throw new Exception("RO0040DrillDownOrderDetailsLabel is not Enabled");
}
return RO0040DrillDownOrderDetailsLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0040DrillDownOrderDetailsLabel(){
try{
return waitForObject(this.PAGE, "RO0040DrillDownOrderDetailsLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0040DrillDownOrderDetailsLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0040DrillDownOrderDetailsLabel).perform();
RO0040DrillDownOrderDetailsLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0040DrillDownOrderDetailsList(String attributeName, String expectedValue){
if(RO0040DrillDownOrderDetailsList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0040DrillDownOrderDetailsList(){
if (getElement_RO0040DrillDownOrderDetailsList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0040DrillDownOrderDetailsList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0040DrillDownOrderDetailsList()==null) return null;
}
RO0040DrillDownOrderDetailsList.isDisplayed();
return RO0040DrillDownOrderDetailsList;
}

public WebElement verifyEnabled_RO0040DrillDownOrderDetailsList() throws Exception {
try{
RO0040DrillDownOrderDetailsList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0040DrillDownOrderDetailsList.isEnabled()) {
throw new Exception("RO0040DrillDownOrderDetailsList is not Enabled");
}
return RO0040DrillDownOrderDetailsList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0040DrillDownOrderDetailsList(){
try{
return waitForObject(this.PAGE, "RO0040DrillDownOrderDetailsList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0040DrillDownOrderDetailsList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0040DrillDownOrderDetailsList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0040DrillDownOrderDetailsList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0040DrillDownOrderDetailsList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0040HPLabel(){
RO0040HPLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0040HPLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0040HPLabel).click(RO0040HPLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0040HPLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0040HPLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0040HPLabel(){
if (getElement_RO0040HPLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0040HPLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0040HPLabel()==null) return null;
}
RO0040HPLabel.isDisplayed();
return RO0040HPLabel;
}

public WebElement verifyEnabled_RO0040HPLabel() throws Exception {
try{
RO0040HPLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0040HPLabel.isEnabled()) {
throw new Exception("RO0040HPLabel is not Enabled");
}
return RO0040HPLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0040HPLabel(){
try{
return waitForObject(this.PAGE, "RO0040HPLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0040HPLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0040HPLabel).perform();
RO0040HPLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0040HPList(String attributeName, String expectedValue){
if(RO0040HPList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0040HPList(){
if (getElement_RO0040HPList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0040HPList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0040HPList()==null) return null;
}
RO0040HPList.isDisplayed();
return RO0040HPList;
}

public WebElement verifyEnabled_RO0040HPList() throws Exception {
try{
RO0040HPList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0040HPList.isEnabled()) {
throw new Exception("RO0040HPList is not Enabled");
}
return RO0040HPList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0040HPList(){
try{
return waitForObject(this.PAGE, "RO0040HPList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0040HPList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0040HPList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0040HPList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0040HPList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0040ReplenishmentSourceLabel(){
RO0040ReplenishmentSourceLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0040ReplenishmentSourceLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0040ReplenishmentSourceLabel).click(RO0040ReplenishmentSourceLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0040ReplenishmentSourceLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0040ReplenishmentSourceLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0040ReplenishmentSourceLabel(){
if (getElement_RO0040ReplenishmentSourceLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0040ReplenishmentSourceLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0040ReplenishmentSourceLabel()==null) return null;
}
RO0040ReplenishmentSourceLabel.isDisplayed();
return RO0040ReplenishmentSourceLabel;
}

public WebElement verifyEnabled_RO0040ReplenishmentSourceLabel() throws Exception {
try{
RO0040ReplenishmentSourceLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0040ReplenishmentSourceLabel.isEnabled()) {
throw new Exception("RO0040ReplenishmentSourceLabel is not Enabled");
}
return RO0040ReplenishmentSourceLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0040ReplenishmentSourceLabel(){
try{
return waitForObject(this.PAGE, "RO0040ReplenishmentSourceLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0040ReplenishmentSourceLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0040ReplenishmentSourceLabel).perform();
RO0040ReplenishmentSourceLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0040ReplenishmentSourceList(String attributeName, String expectedValue){
if(RO0040ReplenishmentSourceList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0040ReplenishmentSourceList(){
if (getElement_RO0040ReplenishmentSourceList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0040ReplenishmentSourceList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0040ReplenishmentSourceList()==null) return null;
}
RO0040ReplenishmentSourceList.isDisplayed();
return RO0040ReplenishmentSourceList;
}

public WebElement verifyEnabled_RO0040ReplenishmentSourceList() throws Exception {
try{
RO0040ReplenishmentSourceList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0040ReplenishmentSourceList.isEnabled()) {
throw new Exception("RO0040ReplenishmentSourceList is not Enabled");
}
return RO0040ReplenishmentSourceList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0040ReplenishmentSourceList(){
try{
return waitForObject(this.PAGE, "RO0040ReplenishmentSourceList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0040ReplenishmentSourceList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0040ReplenishmentSourceList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0040ReplenishmentSourceList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0040ReplenishmentSourceList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0050ReportLabel(){
RO0050ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0050ReportLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0050ReportLabel).click(RO0050ReportLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0050ReportLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0050ReportLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0050ReportLabel(){
if (getElement_RO0050ReportLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0050ReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0050ReportLabel()==null) return null;
}
RO0050ReportLabel.isDisplayed();
return RO0050ReportLabel;
}

public WebElement verifyEnabled_RO0050ReportLabel() throws Exception {
try{
RO0050ReportLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0050ReportLabel.isEnabled()) {
throw new Exception("RO0050ReportLabel is not Enabled");
}
return RO0050ReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0050ReportLabel(){
try{
return waitForObject(this.PAGE, "RO0050ReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0050ReportLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0050ReportLabel).perform();
RO0050ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0050ReportOutputPDFRadioButton(String attributeName, String expectedValue){
if(RO0050ReportOutputPDFRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0050ReportOutputPDFRadioButton(){
if (getElement_RO0050ReportOutputPDFRadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0050ReportOutputPDFRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0050ReportOutputPDFRadioButton()==null) return null;
}
RO0050ReportOutputPDFRadioButton.isDisplayed();
return RO0050ReportOutputPDFRadioButton;
}

public WebElement verifyEnabled_RO0050ReportOutputPDFRadioButton() throws Exception {
try{
RO0050ReportOutputPDFRadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0050ReportOutputPDFRadioButton.isEnabled()) {
throw new Exception("RO0050ReportOutputPDFRadioButton is not Enabled");
}
return RO0050ReportOutputPDFRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0050ReportOutputPDFRadioButton(){
try{
return waitForObject(this.PAGE, "RO0050ReportOutputPDFRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0050ReportOutputPDFRadioButton(){
if(!RO0050ReportOutputPDFRadioButton.isSelected()){
RO0050ReportOutputPDFRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0050AvailableCIList(){
if (getElement_RO0050AvailableCIList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0050AvailableCIList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0050AvailableCIList()==null) return null;
}
RO0050AvailableCIList.isDisplayed();
return RO0050AvailableCIList;
}

public WebElement verifyEnabled_RO0050AvailableCIList() throws Exception {
try{
RO0050AvailableCIList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0050AvailableCIList.isEnabled()) {
throw new Exception("RO0050AvailableCIList is not Enabled");
}
return RO0050AvailableCIList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0050AvailableCIList(){
try{
return waitForObject(this.PAGE, "RO0050AvailableCIList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0050AvailableCIList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0050AvailableCIList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0050AvailableCIList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0050AvailableCIList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0050SelectedCIList(String attributeName, String expectedValue){
if(RO0050SelectedCIList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0050SelectedCIList(){
if (getElement_RO0050SelectedCIList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0050SelectedCIList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0050SelectedCIList()==null) return null;
}
RO0050SelectedCIList.isDisplayed();
return RO0050SelectedCIList;
}

public WebElement verifyEnabled_RO0050SelectedCIList() throws Exception {
try{
RO0050SelectedCIList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0050SelectedCIList.isEnabled()) {
throw new Exception("RO0050SelectedCIList is not Enabled");
}
return RO0050SelectedCIList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0050SelectedCIList(){
try{
return waitForObject(this.PAGE, "RO0050SelectedCIList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0050SelectedCIList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0050SelectedCIList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0050SelectedCIList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0050SelectedCIList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0050SelecteAllCIButton(){
RO0050SelecteAllCIButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0050SelecteAllCIButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0050SelecteAllCIButton).click(RO0050SelecteAllCIButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0050SelecteAllCIButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0050SelecteAllCIButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0050SelecteAllCIButton(String attributeName, String expectedValue){
if(RO0050SelecteAllCIButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0050SelecteAllCIButton(){
if (getElement_RO0050SelecteAllCIButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0050SelecteAllCIButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0050SelecteAllCIButton()==null) return null;
}
RO0050SelecteAllCIButton.isDisplayed();
return RO0050SelecteAllCIButton;
}

public WebElement verifyEnabled_RO0050SelecteAllCIButton() throws Exception {
try{
RO0050SelecteAllCIButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0050SelecteAllCIButton.isEnabled()) {
throw new Exception("RO0050SelecteAllCIButton is not Enabled");
}
return RO0050SelecteAllCIButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0050SelecteAllCIButton(){
try{
return waitForObject(this.PAGE, "RO0050SelecteAllCIButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RO0060ReportLabel(){
RO0060ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0060ReportLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0060ReportLabel).click(RO0060ReportLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0060ReportLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0060ReportLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0060ReportLabel(){
if (getElement_RO0060ReportLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0060ReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0060ReportLabel()==null) return null;
}
RO0060ReportLabel.isDisplayed();
return RO0060ReportLabel;
}

public WebElement verifyEnabled_RO0060ReportLabel() throws Exception {
try{
RO0060ReportLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0060ReportLabel.isEnabled()) {
throw new Exception("RO0060ReportLabel is not Enabled");
}
return RO0060ReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0060ReportLabel(){
try{
return waitForObject(this.PAGE, "RO0060ReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0060ReportLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0060ReportLabel).perform();
RO0060ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0060ReportOutputPDFRadioButton(String attributeName, String expectedValue){
if(RO0060ReportOutputPDFRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0060ReportOutputPDFRadioButton(){
if (getElement_RO0060ReportOutputPDFRadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0060ReportOutputPDFRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0060ReportOutputPDFRadioButton()==null) return null;
}
RO0060ReportOutputPDFRadioButton.isDisplayed();
return RO0060ReportOutputPDFRadioButton;
}

public WebElement verifyEnabled_RO0060ReportOutputPDFRadioButton() throws Exception {
try{
RO0060ReportOutputPDFRadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0060ReportOutputPDFRadioButton.isEnabled()) {
throw new Exception("RO0060ReportOutputPDFRadioButton is not Enabled");
}
return RO0060ReportOutputPDFRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0060ReportOutputPDFRadioButton(){
try{
return waitForObject(this.PAGE, "RO0060ReportOutputPDFRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0060ReportOutputPDFRadioButton(){
if(!RO0060ReportOutputPDFRadioButton.isSelected()){
RO0060ReportOutputPDFRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0060AvailableSDLList(){
if (getElement_RO0060AvailableSDLList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0060AvailableSDLList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0060AvailableSDLList()==null) return null;
}
RO0060AvailableSDLList.isDisplayed();
return RO0060AvailableSDLList;
}

public WebElement verifyEnabled_RO0060AvailableSDLList() throws Exception {
try{
RO0060AvailableSDLList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0060AvailableSDLList.isEnabled()) {
throw new Exception("RO0060AvailableSDLList is not Enabled");
}
return RO0060AvailableSDLList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0060AvailableSDLList(){
try{
return waitForObject(this.PAGE, "RO0060AvailableSDLList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0060AvailableSDLList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0060AvailableSDLList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0060AvailableSDLList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0060AvailableSDLList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0060SelectedSDLList(String attributeName, String expectedValue){
if(RO0060SelectedSDLList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0060SelectedSDLList(){
if (getElement_RO0060SelectedSDLList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0060SelectedSDLList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0060SelectedSDLList()==null) return null;
}
RO0060SelectedSDLList.isDisplayed();
return RO0060SelectedSDLList;
}

public WebElement verifyEnabled_RO0060SelectedSDLList() throws Exception {
try{
RO0060SelectedSDLList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0060SelectedSDLList.isEnabled()) {
throw new Exception("RO0060SelectedSDLList is not Enabled");
}
return RO0060SelectedSDLList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0060SelectedSDLList(){
try{
return waitForObject(this.PAGE, "RO0060SelectedSDLList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0060SelectedSDLList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0060SelectedSDLList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0060SelectedSDLList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0060SelectedSDLList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0060SelecteAllSDLButton(){
RO0060SelecteAllSDLButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0060SelecteAllSDLButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0060SelecteAllSDLButton).click(RO0060SelecteAllSDLButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0060SelecteAllSDLButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0060SelecteAllSDLButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0060SelecteAllSDLButton(String attributeName, String expectedValue){
if(RO0060SelecteAllSDLButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0060SelecteAllSDLButton(){
if (getElement_RO0060SelecteAllSDLButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0060SelecteAllSDLButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0060SelecteAllSDLButton()==null) return null;
}
RO0060SelecteAllSDLButton.isDisplayed();
return RO0060SelecteAllSDLButton;
}

public WebElement verifyEnabled_RO0060SelecteAllSDLButton() throws Exception {
try{
RO0060SelecteAllSDLButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0060SelecteAllSDLButton.isEnabled()) {
throw new Exception("RO0060SelecteAllSDLButton is not Enabled");
}
return RO0060SelecteAllSDLButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0060SelecteAllSDLButton(){
try{
return waitForObject(this.PAGE, "RO0060SelecteAllSDLButton");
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

public WebElement verifyPresent_RO0060AvailableHPList(){
if (getElement_RO0060AvailableHPList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0060AvailableHPList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0060AvailableHPList()==null) return null;
}
RO0060AvailableHPList.isDisplayed();
return RO0060AvailableHPList;
}

public WebElement verifyEnabled_RO0060AvailableHPList() throws Exception {
try{
RO0060AvailableHPList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0060AvailableHPList.isEnabled()) {
throw new Exception("RO0060AvailableHPList is not Enabled");
}
return RO0060AvailableHPList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0060AvailableHPList(){
try{
return waitForObject(this.PAGE, "RO0060AvailableHPList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0060AvailableHPList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0060AvailableHPList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0060AvailableHPList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0060AvailableHPList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0060SelectedHPList(String attributeName, String expectedValue){
if(RO0060SelectedHPList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0060SelectedHPList(){
if (getElement_RO0060SelectedHPList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0060SelectedHPList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0060SelectedHPList()==null) return null;
}
RO0060SelectedHPList.isDisplayed();
return RO0060SelectedHPList;
}

public WebElement verifyEnabled_RO0060SelectedHPList() throws Exception {
try{
RO0060SelectedHPList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0060SelectedHPList.isEnabled()) {
throw new Exception("RO0060SelectedHPList is not Enabled");
}
return RO0060SelectedHPList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0060SelectedHPList(){
try{
return waitForObject(this.PAGE, "RO0060SelectedHPList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0060SelectedHPList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0060SelectedHPList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0060SelectedHPList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0060SelectedHPList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0060SelecteAllHPButton(){
RO0060SelecteAllHPButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0060SelecteAllHPButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0060SelecteAllHPButton).click(RO0060SelecteAllHPButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0060SelecteAllHPButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0060SelecteAllHPButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0060SelecteAllHPButton(String attributeName, String expectedValue){
if(RO0060SelecteAllHPButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0060SelecteAllHPButton(){
if (getElement_RO0060SelecteAllHPButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0060SelecteAllHPButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0060SelecteAllHPButton()==null) return null;
}
RO0060SelecteAllHPButton.isDisplayed();
return RO0060SelecteAllHPButton;
}

public WebElement verifyEnabled_RO0060SelecteAllHPButton() throws Exception {
try{
RO0060SelecteAllHPButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0060SelecteAllHPButton.isEnabled()) {
throw new Exception("RO0060SelecteAllHPButton is not Enabled");
}
return RO0060SelecteAllHPButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0060SelecteAllHPButton(){
try{
return waitForObject(this.PAGE, "RO0060SelecteAllHPButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RO0060RunByLabel(){
RO0060RunByLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0060RunByLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0060RunByLabel).click(RO0060RunByLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0060RunByLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0060RunByLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0060RunByLabel(){
if (getElement_RO0060RunByLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0060RunByLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0060RunByLabel()==null) return null;
}
RO0060RunByLabel.isDisplayed();
return RO0060RunByLabel;
}

public WebElement verifyEnabled_RO0060RunByLabel() throws Exception {
try{
RO0060RunByLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0060RunByLabel.isEnabled()) {
throw new Exception("RO0060RunByLabel is not Enabled");
}
return RO0060RunByLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0060RunByLabel(){
try{
return waitForObject(this.PAGE, "RO0060RunByLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0060RunByLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0060RunByLabel).perform();
RO0060RunByLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0060RunByList(String attributeName, String expectedValue){
if(RO0060RunByList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0060RunByList(){
if (getElement_RO0060RunByList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0060RunByList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0060RunByList()==null) return null;
}
RO0060RunByList.isDisplayed();
return RO0060RunByList;
}

public WebElement verifyEnabled_RO0060RunByList() throws Exception {
try{
RO0060RunByList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0060RunByList.isEnabled()) {
throw new Exception("RO0060RunByList is not Enabled");
}
return RO0060RunByList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0060RunByList(){
try{
return waitForObject(this.PAGE, "RO0060RunByList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0060RunByList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0060RunByList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0060RunByList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0060RunByList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0070ReportLabel(){
RO0070ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0070ReportLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0070ReportLabel).click(RO0070ReportLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0070ReportLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0070ReportLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0070ReportLabel(){
if (getElement_RO0070ReportLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0070ReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0070ReportLabel()==null) return null;
}
RO0070ReportLabel.isDisplayed();
return RO0070ReportLabel;
}

public WebElement verifyEnabled_RO0070ReportLabel() throws Exception {
try{
RO0070ReportLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0070ReportLabel.isEnabled()) {
throw new Exception("RO0070ReportLabel is not Enabled");
}
return RO0070ReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0070ReportLabel(){
try{
return waitForObject(this.PAGE, "RO0070ReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0070ReportLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0070ReportLabel).perform();
RO0070ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0070ReportOutputPDFRadioButton(String attributeName, String expectedValue){
if(RO0070ReportOutputPDFRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0070ReportOutputPDFRadioButton(){
if (getElement_RO0070ReportOutputPDFRadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0070ReportOutputPDFRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0070ReportOutputPDFRadioButton()==null) return null;
}
RO0070ReportOutputPDFRadioButton.isDisplayed();
return RO0070ReportOutputPDFRadioButton;
}

public WebElement verifyEnabled_RO0070ReportOutputPDFRadioButton() throws Exception {
try{
RO0070ReportOutputPDFRadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0070ReportOutputPDFRadioButton.isEnabled()) {
throw new Exception("RO0070ReportOutputPDFRadioButton is not Enabled");
}
return RO0070ReportOutputPDFRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0070ReportOutputPDFRadioButton(){
try{
return waitForObject(this.PAGE, "RO0070ReportOutputPDFRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0070ReportOutputPDFRadioButton(){
if(!RO0070ReportOutputPDFRadioButton.isSelected()){
RO0070ReportOutputPDFRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0070ReportOutputPDFRadioButton(){
return RO0070ReportOutputPDFRadioButton.isSelected();
}

public void click_RO0070ReturnToHPLabel(){
RO0070ReturnToHPLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0070ReturnToHPLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0070ReturnToHPLabel).click(RO0070ReturnToHPLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0070ReturnToHPLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0070ReturnToHPLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0070ReturnToHPLabel(){
if (getElement_RO0070ReturnToHPLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0070ReturnToHPLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0070ReturnToHPLabel()==null) return null;
}
RO0070ReturnToHPLabel.isDisplayed();
return RO0070ReturnToHPLabel;
}

public WebElement verifyEnabled_RO0070ReturnToHPLabel() throws Exception {
try{
RO0070ReturnToHPLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0070ReturnToHPLabel.isEnabled()) {
throw new Exception("RO0070ReturnToHPLabel is not Enabled");
}
return RO0070ReturnToHPLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0070ReturnToHPLabel(){
try{
return waitForObject(this.PAGE, "RO0070ReturnToHPLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0070ReturnToHPLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0070ReturnToHPLabel).perform();
RO0070ReturnToHPLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0070ReturnToHPList(String attributeName, String expectedValue){
if(RO0070ReturnToHPList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0070ReturnToHPList(){
if (getElement_RO0070ReturnToHPList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0070ReturnToHPList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0070ReturnToHPList()==null) return null;
}
RO0070ReturnToHPList.isDisplayed();
return RO0070ReturnToHPList;
}

public WebElement verifyEnabled_RO0070ReturnToHPList() throws Exception {
try{
RO0070ReturnToHPList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0070ReturnToHPList.isEnabled()) {
throw new Exception("RO0070ReturnToHPList is not Enabled");
}
return RO0070ReturnToHPList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0070ReturnToHPList(){
try{
return waitForObject(this.PAGE, "RO0070ReturnToHPList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0070ReturnToHPList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0070ReturnToHPList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0070ReturnToHPList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0070ReturnToHPList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0070AvailableDeliveryZonesList(String attributeName, String expectedValue){
if(RO0070AvailableDeliveryZonesList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0070AvailableDeliveryZonesList(){
if (getElement_RO0070AvailableDeliveryZonesList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0070AvailableDeliveryZonesList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0070AvailableDeliveryZonesList()==null) return null;
}
RO0070AvailableDeliveryZonesList.isDisplayed();
return RO0070AvailableDeliveryZonesList;
}

public WebElement verifyEnabled_RO0070AvailableDeliveryZonesList() throws Exception {
try{
RO0070AvailableDeliveryZonesList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0070AvailableDeliveryZonesList.isEnabled()) {
throw new Exception("RO0070AvailableDeliveryZonesList is not Enabled");
}
return RO0070AvailableDeliveryZonesList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0070AvailableDeliveryZonesList(){
try{
return waitForObject(this.PAGE, "RO0070AvailableDeliveryZonesList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0070AvailableDeliveryZonesList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0070AvailableDeliveryZonesList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0070AvailableDeliveryZonesList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0070AvailableDeliveryZonesList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0070SelectedDeliveryZonesList(String attributeName, String expectedValue){
if(RO0070SelectedDeliveryZonesList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0070SelectedDeliveryZonesList(){
if (getElement_RO0070SelectedDeliveryZonesList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0070SelectedDeliveryZonesList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0070SelectedDeliveryZonesList()==null) return null;
}
RO0070SelectedDeliveryZonesList.isDisplayed();
return RO0070SelectedDeliveryZonesList;
}

public WebElement verifyEnabled_RO0070SelectedDeliveryZonesList() throws Exception {
try{
RO0070SelectedDeliveryZonesList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0070SelectedDeliveryZonesList.isEnabled()) {
throw new Exception("RO0070SelectedDeliveryZonesList is not Enabled");
}
return RO0070SelectedDeliveryZonesList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0070SelectedDeliveryZonesList(){
try{
return waitForObject(this.PAGE, "RO0070SelectedDeliveryZonesList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0070SelectedDeliveryZonesList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0070SelectedDeliveryZonesList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0070SelectedDeliveryZonesList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0070SelectedDeliveryZonesList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0070SelecteAllDeliveryZonesButton(){
RO0070SelecteAllDeliveryZonesButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0070SelecteAllDeliveryZonesButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0070SelecteAllDeliveryZonesButton).click(RO0070SelecteAllDeliveryZonesButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0070SelecteAllDeliveryZonesButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0070SelecteAllDeliveryZonesButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0070SelecteAllDeliveryZonesButton(String attributeName, String expectedValue){
if(RO0070SelecteAllDeliveryZonesButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0070SelecteAllDeliveryZonesButton(){
if (getElement_RO0070SelecteAllDeliveryZonesButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0070SelecteAllDeliveryZonesButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0070SelecteAllDeliveryZonesButton()==null) return null;
}
RO0070SelecteAllDeliveryZonesButton.isDisplayed();
return RO0070SelecteAllDeliveryZonesButton;
}

public WebElement verifyEnabled_RO0070SelecteAllDeliveryZonesButton() throws Exception {
try{
RO0070SelecteAllDeliveryZonesButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0070SelecteAllDeliveryZonesButton.isEnabled()) {
throw new Exception("RO0070SelecteAllDeliveryZonesButton is not Enabled");
}
return RO0070SelecteAllDeliveryZonesButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0070SelecteAllDeliveryZonesButton(){
try{
return waitForObject(this.PAGE, "RO0070SelecteAllDeliveryZonesButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RO0090ReportLabel(){
RO0090ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0090ReportLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0090ReportLabel).click(RO0090ReportLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0090ReportLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0090ReportLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0090ReportLabel(){
if (getElement_RO0090ReportLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0090ReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0090ReportLabel()==null) return null;
}
RO0090ReportLabel.isDisplayed();
return RO0090ReportLabel;
}

public WebElement verifyEnabled_RO0090ReportLabel() throws Exception {
try{
RO0090ReportLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0090ReportLabel.isEnabled()) {
throw new Exception("RO0090ReportLabel is not Enabled");
}
return RO0090ReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0090ReportLabel(){
try{
return waitForObject(this.PAGE, "RO0090ReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0090ReportLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0090ReportLabel).perform();
RO0090ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0090ReportOutputExcelRadioButton(String attributeName, String expectedValue){
if(RO0090ReportOutputExcelRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0090ReportOutputExcelRadioButton(){
if (getElement_RO0090ReportOutputExcelRadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0090ReportOutputExcelRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0090ReportOutputExcelRadioButton()==null) return null;
}
RO0090ReportOutputExcelRadioButton.isDisplayed();
return RO0090ReportOutputExcelRadioButton;
}

public WebElement verifyEnabled_RO0090ReportOutputExcelRadioButton() throws Exception {
try{
RO0090ReportOutputExcelRadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0090ReportOutputExcelRadioButton.isEnabled()) {
throw new Exception("RO0090ReportOutputExcelRadioButton is not Enabled");
}
return RO0090ReportOutputExcelRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0090ReportOutputExcelRadioButton(){
try{
return waitForObject(this.PAGE, "RO0090ReportOutputExcelRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0090ReportOutputExcelRadioButton(){
if(!RO0090ReportOutputExcelRadioButton.isSelected()){
RO0090ReportOutputExcelRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0090ReportOutputExcelRadioButton(){
return RO0090ReportOutputExcelRadioButton.isSelected();
}

public boolean verifyAttribute_RO0090ReportOutputExcelDataOnlyRadioButton(String attributeName, String expectedValue){
if(RO0090ReportOutputExcelDataOnlyRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0090ReportOutputExcelDataOnlyRadioButton(){
if (getElement_RO0090ReportOutputExcelDataOnlyRadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0090ReportOutputExcelDataOnlyRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0090ReportOutputExcelDataOnlyRadioButton()==null) return null;
}
RO0090ReportOutputExcelDataOnlyRadioButton.isDisplayed();
return RO0090ReportOutputExcelDataOnlyRadioButton;
}

public WebElement verifyEnabled_RO0090ReportOutputExcelDataOnlyRadioButton() throws Exception {
try{
RO0090ReportOutputExcelDataOnlyRadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0090ReportOutputExcelDataOnlyRadioButton.isEnabled()) {
throw new Exception("RO0090ReportOutputExcelDataOnlyRadioButton is not Enabled");
}
return RO0090ReportOutputExcelDataOnlyRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0090ReportOutputExcelDataOnlyRadioButton(){
try{
return waitForObject(this.PAGE, "RO0090ReportOutputExcelDataOnlyRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0090ReportOutputExcelDataOnlyRadioButton(){
if(!RO0090ReportOutputExcelDataOnlyRadioButton.isSelected()){
RO0090ReportOutputExcelDataOnlyRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0090ReportOutputExcelDataOnlyRadioButton(){
return RO0090ReportOutputExcelDataOnlyRadioButton.isSelected();
}

public void click_RO0090GroupByLabel(){
RO0090GroupByLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0090GroupByLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0090GroupByLabel).click(RO0090GroupByLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0090GroupByLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0090GroupByLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0090GroupByLabel(){
if (getElement_RO0090GroupByLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0090GroupByLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0090GroupByLabel()==null) return null;
}
RO0090GroupByLabel.isDisplayed();
return RO0090GroupByLabel;
}

public WebElement verifyEnabled_RO0090GroupByLabel() throws Exception {
try{
RO0090GroupByLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0090GroupByLabel.isEnabled()) {
throw new Exception("RO0090GroupByLabel is not Enabled");
}
return RO0090GroupByLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0090GroupByLabel(){
try{
return waitForObject(this.PAGE, "RO0090GroupByLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0090GroupByLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0090GroupByLabel).perform();
RO0090GroupByLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0090GroupByList(String attributeName, String expectedValue){
if(RO0090GroupByList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0090GroupByList(){
if (getElement_RO0090GroupByList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0090GroupByList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0090GroupByList()==null) return null;
}
RO0090GroupByList.isDisplayed();
return RO0090GroupByList;
}

public WebElement verifyEnabled_RO0090GroupByList() throws Exception {
try{
RO0090GroupByList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0090GroupByList.isEnabled()) {
throw new Exception("RO0090GroupByList is not Enabled");
}
return RO0090GroupByList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0090GroupByList(){
try{
return waitForObject(this.PAGE, "RO0090GroupByList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0090GroupByList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0090GroupByList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0090GroupByList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0090GroupByList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0090ReplenishmentSourceLabel(){
RO0090ReplenishmentSourceLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0090ReplenishmentSourceLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0090ReplenishmentSourceLabel).click(RO0090ReplenishmentSourceLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0090ReplenishmentSourceLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0090ReplenishmentSourceLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0090ReplenishmentSourceLabel(){
if (getElement_RO0090ReplenishmentSourceLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0090ReplenishmentSourceLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0090ReplenishmentSourceLabel()==null) return null;
}
RO0090ReplenishmentSourceLabel.isDisplayed();
return RO0090ReplenishmentSourceLabel;
}

public WebElement verifyEnabled_RO0090ReplenishmentSourceLabel() throws Exception {
try{
RO0090ReplenishmentSourceLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0090ReplenishmentSourceLabel.isEnabled()) {
throw new Exception("RO0090ReplenishmentSourceLabel is not Enabled");
}
return RO0090ReplenishmentSourceLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0090ReplenishmentSourceLabel(){
try{
return waitForObject(this.PAGE, "RO0090ReplenishmentSourceLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0090ReplenishmentSourceLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0090ReplenishmentSourceLabel).perform();
RO0090ReplenishmentSourceLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0090ReplenishmentSourceList(String attributeName, String expectedValue){
if(RO0090ReplenishmentSourceList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0090ReplenishmentSourceList(){
if (getElement_RO0090ReplenishmentSourceList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0090ReplenishmentSourceList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0090ReplenishmentSourceList()==null) return null;
}
RO0090ReplenishmentSourceList.isDisplayed();
return RO0090ReplenishmentSourceList;
}

public WebElement verifyEnabled_RO0090ReplenishmentSourceList() throws Exception {
try{
RO0090ReplenishmentSourceList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0090ReplenishmentSourceList.isEnabled()) {
throw new Exception("RO0090ReplenishmentSourceList is not Enabled");
}
return RO0090ReplenishmentSourceList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0090ReplenishmentSourceList(){
try{
return waitForObject(this.PAGE, "RO0090ReplenishmentSourceList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0090ReplenishmentSourceList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0090ReplenishmentSourceList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0090ReplenishmentSourceList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0090ReplenishmentSourceList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0100ReportLabel(){
RO0100ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0100ReportLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0100ReportLabel).click(RO0100ReportLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0100ReportLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0100ReportLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0100ReportLabel(){
if (getElement_RO0100ReportLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0100ReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0100ReportLabel()==null) return null;
}
RO0100ReportLabel.isDisplayed();
return RO0100ReportLabel;
}

public WebElement verifyEnabled_RO0100ReportLabel() throws Exception {
try{
RO0100ReportLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0100ReportLabel.isEnabled()) {
throw new Exception("RO0100ReportLabel is not Enabled");
}
return RO0100ReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0100ReportLabel(){
try{
return waitForObject(this.PAGE, "RO0100ReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0100ReportLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0100ReportLabel).perform();
RO0100ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0100ReportOutputExcelRadioButton(String attributeName, String expectedValue){
if(RO0100ReportOutputExcelRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0100ReportOutputExcelRadioButton(){
if (getElement_RO0100ReportOutputExcelRadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0100ReportOutputExcelRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0100ReportOutputExcelRadioButton()==null) return null;
}
RO0100ReportOutputExcelRadioButton.isDisplayed();
return RO0100ReportOutputExcelRadioButton;
}

public WebElement verifyEnabled_RO0100ReportOutputExcelRadioButton() throws Exception {
try{
RO0100ReportOutputExcelRadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0100ReportOutputExcelRadioButton.isEnabled()) {
throw new Exception("RO0100ReportOutputExcelRadioButton is not Enabled");
}
return RO0100ReportOutputExcelRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0100ReportOutputExcelRadioButton(){
try{
return waitForObject(this.PAGE, "RO0100ReportOutputExcelRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0100ReportOutputExcelRadioButton(){
if(!RO0100ReportOutputExcelRadioButton.isSelected()){
RO0100ReportOutputExcelRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0100ReportOutputExcelRadioButton(){
return RO0100ReportOutputExcelRadioButton.isSelected();
}

public boolean verifyAttribute_RO0100ReportOutputExcelDataOnlyRadioButton(String attributeName, String expectedValue){
if(RO0100ReportOutputExcelDataOnlyRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0100ReportOutputExcelDataOnlyRadioButton(){
if (getElement_RO0100ReportOutputExcelDataOnlyRadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0100ReportOutputExcelDataOnlyRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0100ReportOutputExcelDataOnlyRadioButton()==null) return null;
}
RO0100ReportOutputExcelDataOnlyRadioButton.isDisplayed();
return RO0100ReportOutputExcelDataOnlyRadioButton;
}

public WebElement verifyEnabled_RO0100ReportOutputExcelDataOnlyRadioButton() throws Exception {
try{
RO0100ReportOutputExcelDataOnlyRadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0100ReportOutputExcelDataOnlyRadioButton.isEnabled()) {
throw new Exception("RO0100ReportOutputExcelDataOnlyRadioButton is not Enabled");
}
return RO0100ReportOutputExcelDataOnlyRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0100ReportOutputExcelDataOnlyRadioButton(){
try{
return waitForObject(this.PAGE, "RO0100ReportOutputExcelDataOnlyRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0100ReportOutputExcelDataOnlyRadioButton(){
if(!RO0100ReportOutputExcelDataOnlyRadioButton.isSelected()){
RO0100ReportOutputExcelDataOnlyRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0100ReportOutputExcelDataOnlyRadioButton(){
return RO0100ReportOutputExcelDataOnlyRadioButton.isSelected();
}

public boolean verifyAttribute_RO0100AvailableCIList(String attributeName, String expectedValue){
if(RO0100AvailableCIList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0100AvailableCIList(){
if (getElement_RO0100AvailableCIList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0100AvailableCIList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0100AvailableCIList()==null) return null;
}
RO0100AvailableCIList.isDisplayed();
return RO0100AvailableCIList;
}

public WebElement verifyEnabled_RO0100AvailableCIList() throws Exception {
try{
RO0100AvailableCIList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0100AvailableCIList.isEnabled()) {
throw new Exception("RO0100AvailableCIList is not Enabled");
}
return RO0100AvailableCIList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0100AvailableCIList(){
try{
return waitForObject(this.PAGE, "RO0100AvailableCIList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0100AvailableCIList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0100AvailableCIList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0100AvailableCIList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0100AvailableCIList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0100SelectedCIList(String attributeName, String expectedValue){
if(RO0100SelectedCIList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0100SelectedCIList(){
if (getElement_RO0100SelectedCIList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0100SelectedCIList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0100SelectedCIList()==null) return null;
}
RO0100SelectedCIList.isDisplayed();
return RO0100SelectedCIList;
}

public WebElement verifyEnabled_RO0100SelectedCIList() throws Exception {
try{
RO0100SelectedCIList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0100SelectedCIList.isEnabled()) {
throw new Exception("RO0100SelectedCIList is not Enabled");
}
return RO0100SelectedCIList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0100SelectedCIList(){
try{
return waitForObject(this.PAGE, "RO0100SelectedCIList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0100SelectedCIList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0100SelectedCIList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0100SelectedCIList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0100SelectedCIList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0100SelecteAllCIButton(){
RO0100SelecteAllCIButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0100SelecteAllCIButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0100SelecteAllCIButton).click(RO0100SelecteAllCIButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0100SelecteAllCIButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0100SelecteAllCIButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0100SelecteAllCIButton(String attributeName, String expectedValue){
if(RO0100SelecteAllCIButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0100SelecteAllCIButton(){
if (getElement_RO0100SelecteAllCIButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0100SelecteAllCIButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0100SelecteAllCIButton()==null) return null;
}
RO0100SelecteAllCIButton.isDisplayed();
return RO0100SelecteAllCIButton;
}

public WebElement verifyEnabled_RO0100SelecteAllCIButton() throws Exception {
try{
RO0100SelecteAllCIButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0100SelecteAllCIButton.isEnabled()) {
throw new Exception("RO0100SelecteAllCIButton is not Enabled");
}
return RO0100SelecteAllCIButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0100SelecteAllCIButton(){
try{
return waitForObject(this.PAGE, "RO0100SelecteAllCIButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RO0120ReportLabel(){
RO0120ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0120ReportLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0120ReportLabel).click(RO0120ReportLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0120ReportLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0120ReportLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0120ReportLabel(){
if (getElement_RO0120ReportLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0120ReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0120ReportLabel()==null) return null;
}
RO0120ReportLabel.isDisplayed();
return RO0120ReportLabel;
}

public WebElement verifyEnabled_RO0120ReportLabel() throws Exception {
try{
RO0120ReportLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0120ReportLabel.isEnabled()) {
throw new Exception("RO0120ReportLabel is not Enabled");
}
return RO0120ReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0120ReportLabel(){
try{
return waitForObject(this.PAGE, "RO0120ReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0120ReportLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0120ReportLabel).perform();
RO0120ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0120ReportOutputExcelRadioButton(String attributeName, String expectedValue){
if(RO0120ReportOutputExcelRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0120ReportOutputExcelRadioButton(){
if (getElement_RO0120ReportOutputExcelRadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0120ReportOutputExcelRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0120ReportOutputExcelRadioButton()==null) return null;
}
RO0120ReportOutputExcelRadioButton.isDisplayed();
return RO0120ReportOutputExcelRadioButton;
}

public WebElement verifyEnabled_RO0120ReportOutputExcelRadioButton() throws Exception {
try{
RO0120ReportOutputExcelRadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0120ReportOutputExcelRadioButton.isEnabled()) {
throw new Exception("RO0120ReportOutputExcelRadioButton is not Enabled");
}
return RO0120ReportOutputExcelRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0120ReportOutputExcelRadioButton(){
try{
return waitForObject(this.PAGE, "RO0120ReportOutputExcelRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0120ReportOutputExcelRadioButton(){
if(!RO0120ReportOutputExcelRadioButton.isSelected()){
RO0120ReportOutputExcelRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0120ReportOutputExcelRadioButton(){
return RO0120ReportOutputExcelRadioButton.isSelected();
}

public boolean verifyAttribute_RO0120ReportOutputExcelDataOnlyRadioButton(String attributeName, String expectedValue){
if(RO0120ReportOutputExcelDataOnlyRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0120ReportOutputExcelDataOnlyRadioButton(){
if (getElement_RO0120ReportOutputExcelDataOnlyRadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0120ReportOutputExcelDataOnlyRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0120ReportOutputExcelDataOnlyRadioButton()==null) return null;
}
RO0120ReportOutputExcelDataOnlyRadioButton.isDisplayed();
return RO0120ReportOutputExcelDataOnlyRadioButton;
}

public WebElement verifyEnabled_RO0120ReportOutputExcelDataOnlyRadioButton() throws Exception {
try{
RO0120ReportOutputExcelDataOnlyRadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0120ReportOutputExcelDataOnlyRadioButton.isEnabled()) {
throw new Exception("RO0120ReportOutputExcelDataOnlyRadioButton is not Enabled");
}
return RO0120ReportOutputExcelDataOnlyRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0120ReportOutputExcelDataOnlyRadioButton(){
try{
return waitForObject(this.PAGE, "RO0120ReportOutputExcelDataOnlyRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0120ReportOutputExcelDataOnlyRadioButton(){
if(!RO0120ReportOutputExcelDataOnlyRadioButton.isSelected()){
RO0120ReportOutputExcelDataOnlyRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0120ReportOutputExcelDataOnlyRadioButton(){
return RO0120ReportOutputExcelDataOnlyRadioButton.isSelected();
}

public boolean verifyAttribute_RO0120AvailableCIList(String attributeName, String expectedValue){
if(RO0120AvailableCIList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0120AvailableCIList(){
if (getElement_RO0120AvailableCIList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0120AvailableCIList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0120AvailableCIList()==null) return null;
}
RO0120AvailableCIList.isDisplayed();
return RO0120AvailableCIList;
}

public WebElement verifyEnabled_RO0120AvailableCIList() throws Exception {
try{
RO0120AvailableCIList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0120AvailableCIList.isEnabled()) {
throw new Exception("RO0120AvailableCIList is not Enabled");
}
return RO0120AvailableCIList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0120AvailableCIList(){
try{
return waitForObject(this.PAGE, "RO0120AvailableCIList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0120AvailableCIList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0120AvailableCIList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0120AvailableCIList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0120AvailableCIList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0120SelectedCIList(String attributeName, String expectedValue){
if(RO0120SelectedCIList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0120SelectedCIList(){
if (getElement_RO0120SelectedCIList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0120SelectedCIList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0120SelectedCIList()==null) return null;
}
RO0120SelectedCIList.isDisplayed();
return RO0120SelectedCIList;
}

public WebElement verifyEnabled_RO0120SelectedCIList() throws Exception {
try{
RO0120SelectedCIList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0120SelectedCIList.isEnabled()) {
throw new Exception("RO0120SelectedCIList is not Enabled");
}
return RO0120SelectedCIList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0120SelectedCIList(){
try{
return waitForObject(this.PAGE, "RO0120SelectedCIList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0120SelectedCIList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0120SelectedCIList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0120SelectedCIList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0120SelectedCIList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0120SelecteAllCIButton(){
RO0120SelecteAllCIButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0120SelecteAllCIButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0120SelecteAllCIButton).click(RO0120SelecteAllCIButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0120SelecteAllCIButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0120SelecteAllCIButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0120SelecteAllCIButton(String attributeName, String expectedValue){
if(RO0120SelecteAllCIButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0120SelecteAllCIButton(){
if (getElement_RO0120SelecteAllCIButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0120SelecteAllCIButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0120SelecteAllCIButton()==null) return null;
}
RO0120SelecteAllCIButton.isDisplayed();
return RO0120SelecteAllCIButton;
}

public WebElement verifyEnabled_RO0120SelecteAllCIButton() throws Exception {
try{
RO0120SelecteAllCIButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0120SelecteAllCIButton.isEnabled()) {
throw new Exception("RO0120SelecteAllCIButton is not Enabled");
}
return RO0120SelecteAllCIButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0120SelecteAllCIButton(){
try{
return waitForObject(this.PAGE, "RO0120SelecteAllCIButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RO0120HPCodeLabel(){
RO0120HPCodeLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0120HPCodeLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0120HPCodeLabel).click(RO0120HPCodeLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0120HPCodeLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0120HPCodeLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0120HPCodeLabel(){
if (getElement_RO0120HPCodeLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0120HPCodeLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0120HPCodeLabel()==null) return null;
}
RO0120HPCodeLabel.isDisplayed();
return RO0120HPCodeLabel;
}

public WebElement verifyEnabled_RO0120HPCodeLabel() throws Exception {
try{
RO0120HPCodeLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0120HPCodeLabel.isEnabled()) {
throw new Exception("RO0120HPCodeLabel is not Enabled");
}
return RO0120HPCodeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0120HPCodeLabel(){
try{
return waitForObject(this.PAGE, "RO0120HPCodeLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0120HPCodeLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0120HPCodeLabel).perform();
RO0120HPCodeLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0120HPCodeList(String attributeName, String expectedValue){
if(RO0120HPCodeList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0120HPCodeList(){
if (getElement_RO0120HPCodeList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0120HPCodeList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0120HPCodeList()==null) return null;
}
RO0120HPCodeList.isDisplayed();
return RO0120HPCodeList;
}

public WebElement verifyEnabled_RO0120HPCodeList() throws Exception {
try{
RO0120HPCodeList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0120HPCodeList.isEnabled()) {
throw new Exception("RO0120HPCodeList is not Enabled");
}
return RO0120HPCodeList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0120HPCodeList(){
try{
return waitForObject(this.PAGE, "RO0120HPCodeList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0120HPCodeList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0120HPCodeList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0120HPCodeList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0120HPCodeList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0120NumberofMonthsLabel(){
RO0120NumberofMonthsLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0120NumberofMonthsLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0120NumberofMonthsLabel).click(RO0120NumberofMonthsLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0120NumberofMonthsLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0120NumberofMonthsLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0120NumberofMonthsLabel(){
if (getElement_RO0120NumberofMonthsLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0120NumberofMonthsLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0120NumberofMonthsLabel()==null) return null;
}
RO0120NumberofMonthsLabel.isDisplayed();
return RO0120NumberofMonthsLabel;
}

public WebElement verifyEnabled_RO0120NumberofMonthsLabel() throws Exception {
try{
RO0120NumberofMonthsLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0120NumberofMonthsLabel.isEnabled()) {
throw new Exception("RO0120NumberofMonthsLabel is not Enabled");
}
return RO0120NumberofMonthsLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0120NumberofMonthsLabel(){
try{
return waitForObject(this.PAGE, "RO0120NumberofMonthsLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0120NumberofMonthsLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0120NumberofMonthsLabel).perform();
RO0120NumberofMonthsLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0120NumberofMonthsList(String attributeName, String expectedValue){
if(RO0120NumberofMonthsList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0120NumberofMonthsList(){
if (getElement_RO0120NumberofMonthsList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0120NumberofMonthsList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0120NumberofMonthsList()==null) return null;
}
RO0120NumberofMonthsList.isDisplayed();
return RO0120NumberofMonthsList;
}

public WebElement verifyEnabled_RO0120NumberofMonthsList() throws Exception {
try{
RO0120NumberofMonthsList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0120NumberofMonthsList.isEnabled()) {
throw new Exception("RO0120NumberofMonthsList is not Enabled");
}
return RO0120NumberofMonthsList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0120NumberofMonthsList(){
try{
return waitForObject(this.PAGE, "RO0120NumberofMonthsList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0120NumberofMonthsList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0120NumberofMonthsList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0120NumberofMonthsList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0120NumberofMonthsList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0150ReportLabel(){
RO0150ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0150ReportLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0150ReportLabel).click(RO0150ReportLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0150ReportLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0150ReportLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0150ReportLabel(){
if (getElement_RO0150ReportLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0150ReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0150ReportLabel()==null) return null;
}
RO0150ReportLabel.isDisplayed();
return RO0150ReportLabel;
}

public WebElement verifyEnabled_RO0150ReportLabel() throws Exception {
try{
RO0150ReportLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0150ReportLabel.isEnabled()) {
throw new Exception("RO0150ReportLabel is not Enabled");
}
return RO0150ReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0150ReportLabel(){
try{
return waitForObject(this.PAGE, "RO0150ReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0150ReportLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0150ReportLabel).perform();
RO0150ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0150ReportOutputPDFRadioButton(String attributeName, String expectedValue){
if(RO0150ReportOutputPDFRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0150ReportOutputPDFRadioButton(){
if (getElement_RO0150ReportOutputPDFRadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0150ReportOutputPDFRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0150ReportOutputPDFRadioButton()==null) return null;
}
RO0150ReportOutputPDFRadioButton.isDisplayed();
return RO0150ReportOutputPDFRadioButton;
}

public WebElement verifyEnabled_RO0150ReportOutputPDFRadioButton() throws Exception {
try{
RO0150ReportOutputPDFRadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0150ReportOutputPDFRadioButton.isEnabled()) {
throw new Exception("RO0150ReportOutputPDFRadioButton is not Enabled");
}
return RO0150ReportOutputPDFRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0150ReportOutputPDFRadioButton(){
try{
return waitForObject(this.PAGE, "RO0150ReportOutputPDFRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0150ReportOutputPDFRadioButton(){
if(!RO0150ReportOutputPDFRadioButton.isSelected()){
RO0150ReportOutputPDFRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0150ReportOutputPDFRadioButton(){
return RO0150ReportOutputPDFRadioButton.isSelected();
}

public void click_RO0150ReqTypeLabel(){
RO0150ReqTypeLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0150ReqTypeLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0150ReqTypeLabel).click(RO0150ReqTypeLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0150ReqTypeLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0150ReqTypeLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0150ReqTypeLabel(){
if (getElement_RO0150ReqTypeLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0150ReqTypeLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0150ReqTypeLabel()==null) return null;
}
RO0150ReqTypeLabel.isDisplayed();
return RO0150ReqTypeLabel;
}

public WebElement verifyEnabled_RO0150ReqTypeLabel() throws Exception {
try{
RO0150ReqTypeLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0150ReqTypeLabel.isEnabled()) {
throw new Exception("RO0150ReqTypeLabel is not Enabled");
}
return RO0150ReqTypeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0150ReqTypeLabel(){
try{
return waitForObject(this.PAGE, "RO0150ReqTypeLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0150ReqTypeLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0150ReqTypeLabel).perform();
RO0150ReqTypeLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0150ReqTypeList(String attributeName, String expectedValue){
if(RO0150ReqTypeList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0150ReqTypeList(){
if (getElement_RO0150ReqTypeList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0150ReqTypeList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0150ReqTypeList()==null) return null;
}
RO0150ReqTypeList.isDisplayed();
return RO0150ReqTypeList;
}

public WebElement verifyEnabled_RO0150ReqTypeList() throws Exception {
try{
RO0150ReqTypeList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0150ReqTypeList.isEnabled()) {
throw new Exception("RO0150ReqTypeList is not Enabled");
}
return RO0150ReqTypeList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0150ReqTypeList(){
try{
return waitForObject(this.PAGE, "RO0150ReqTypeList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0150ReqTypeList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0150ReqTypeList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0150ReqTypeList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0150ReqTypeList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0150AvailableDeliveryZoneList(String attributeName, String expectedValue){
if(RO0150AvailableDeliveryZoneList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0150AvailableDeliveryZoneList(){
if (getElement_RO0150AvailableDeliveryZoneList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0150AvailableDeliveryZoneList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0150AvailableDeliveryZoneList()==null) return null;
}
RO0150AvailableDeliveryZoneList.isDisplayed();
return RO0150AvailableDeliveryZoneList;
}

public WebElement verifyEnabled_RO0150AvailableDeliveryZoneList() throws Exception {
try{
RO0150AvailableDeliveryZoneList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0150AvailableDeliveryZoneList.isEnabled()) {
throw new Exception("RO0150AvailableDeliveryZoneList is not Enabled");
}
return RO0150AvailableDeliveryZoneList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0150AvailableDeliveryZoneList(){
try{
return waitForObject(this.PAGE, "RO0150AvailableDeliveryZoneList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0150AvailableDeliveryZoneList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0150AvailableDeliveryZoneList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0150AvailableDeliveryZoneList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0150AvailableDeliveryZoneList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0150SelectedDeliveryZoneList(String attributeName, String expectedValue){
if(RO0150SelectedDeliveryZoneList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0150SelectedDeliveryZoneList(){
if (getElement_RO0150SelectedDeliveryZoneList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0150SelectedDeliveryZoneList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0150SelectedDeliveryZoneList()==null) return null;
}
RO0150SelectedDeliveryZoneList.isDisplayed();
return RO0150SelectedDeliveryZoneList;
}

public WebElement verifyEnabled_RO0150SelectedDeliveryZoneList() throws Exception {
try{
RO0150SelectedDeliveryZoneList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0150SelectedDeliveryZoneList.isEnabled()) {
throw new Exception("RO0150SelectedDeliveryZoneList is not Enabled");
}
return RO0150SelectedDeliveryZoneList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0150SelectedDeliveryZoneList(){
try{
return waitForObject(this.PAGE, "RO0150SelectedDeliveryZoneList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0150SelectedDeliveryZoneList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0150SelectedDeliveryZoneList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0150SelectedDeliveryZoneList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0150SelectedDeliveryZoneList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0150SelecteAllDeliveryZoneButton(){
RO0150SelecteAllDeliveryZoneButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0150SelecteAllDeliveryZoneButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0150SelecteAllDeliveryZoneButton).click(RO0150SelecteAllDeliveryZoneButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0150SelecteAllDeliveryZoneButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0150SelecteAllDeliveryZoneButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0150SelecteAllDeliveryZoneButton(String attributeName, String expectedValue){
if(RO0150SelecteAllDeliveryZoneButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0150SelecteAllDeliveryZoneButton(){
if (getElement_RO0150SelecteAllDeliveryZoneButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0150SelecteAllDeliveryZoneButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0150SelecteAllDeliveryZoneButton()==null) return null;
}
RO0150SelecteAllDeliveryZoneButton.isDisplayed();
return RO0150SelecteAllDeliveryZoneButton;
}

public WebElement verifyEnabled_RO0150SelecteAllDeliveryZoneButton() throws Exception {
try{
RO0150SelecteAllDeliveryZoneButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0150SelecteAllDeliveryZoneButton.isEnabled()) {
throw new Exception("RO0150SelecteAllDeliveryZoneButton is not Enabled");
}
return RO0150SelecteAllDeliveryZoneButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0150SelecteAllDeliveryZoneButton(){
try{
return waitForObject(this.PAGE, "RO0150SelecteAllDeliveryZoneButton");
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

public WebElement verifyPresent_RO0150AvailableReqIDList(){
if (getElement_RO0150AvailableReqIDList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0150AvailableReqIDList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0150AvailableReqIDList()==null) return null;
}
RO0150AvailableReqIDList.isDisplayed();
return RO0150AvailableReqIDList;
}

public WebElement verifyEnabled_RO0150AvailableReqIDList() throws Exception {
try{
RO0150AvailableReqIDList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0150AvailableReqIDList.isEnabled()) {
throw new Exception("RO0150AvailableReqIDList is not Enabled");
}
return RO0150AvailableReqIDList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0150AvailableReqIDList(){
try{
return waitForObject(this.PAGE, "RO0150AvailableReqIDList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0150AvailableReqIDList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0150AvailableReqIDList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0150AvailableReqIDList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0150AvailableReqIDList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0150SelectedReqIDList(String attributeName, String expectedValue){
if(RO0150SelectedReqIDList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0150SelectedReqIDList(){
if (getElement_RO0150SelectedReqIDList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0150SelectedReqIDList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0150SelectedReqIDList()==null) return null;
}
RO0150SelectedReqIDList.isDisplayed();
return RO0150SelectedReqIDList;
}

public WebElement verifyEnabled_RO0150SelectedReqIDList() throws Exception {
try{
RO0150SelectedReqIDList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0150SelectedReqIDList.isEnabled()) {
throw new Exception("RO0150SelectedReqIDList is not Enabled");
}
return RO0150SelectedReqIDList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0150SelectedReqIDList(){
try{
return waitForObject(this.PAGE, "RO0150SelectedReqIDList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0150SelectedReqIDList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0150SelectedReqIDList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0150SelectedReqIDList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0150SelectedReqIDList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0150SelecteAllReqIDButton(){
RO0150SelecteAllReqIDButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0150SelecteAllReqIDButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0150SelecteAllReqIDButton).click(RO0150SelecteAllReqIDButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0150SelecteAllReqIDButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0150SelecteAllReqIDButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0150SelecteAllReqIDButton(String attributeName, String expectedValue){
if(RO0150SelecteAllReqIDButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0150SelecteAllReqIDButton(){
if (getElement_RO0150SelecteAllReqIDButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0150SelecteAllReqIDButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0150SelecteAllReqIDButton()==null) return null;
}
RO0150SelecteAllReqIDButton.isDisplayed();
return RO0150SelecteAllReqIDButton;
}

public WebElement verifyEnabled_RO0150SelecteAllReqIDButton() throws Exception {
try{
RO0150SelecteAllReqIDButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0150SelecteAllReqIDButton.isEnabled()) {
throw new Exception("RO0150SelecteAllReqIDButton is not Enabled");
}
return RO0150SelecteAllReqIDButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0150SelecteAllReqIDButton(){
try{
return waitForObject(this.PAGE, "RO0150SelecteAllReqIDButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RO0150OriginalRePrintLabel(){
RO0150OriginalRePrintLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0150OriginalRePrintLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0150OriginalRePrintLabel).click(RO0150OriginalRePrintLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0150OriginalRePrintLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0150OriginalRePrintLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0150OriginalRePrintLabel(){
if (getElement_RO0150OriginalRePrintLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0150OriginalRePrintLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0150OriginalRePrintLabel()==null) return null;
}
RO0150OriginalRePrintLabel.isDisplayed();
return RO0150OriginalRePrintLabel;
}

public WebElement verifyEnabled_RO0150OriginalRePrintLabel() throws Exception {
try{
RO0150OriginalRePrintLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0150OriginalRePrintLabel.isEnabled()) {
throw new Exception("RO0150OriginalRePrintLabel is not Enabled");
}
return RO0150OriginalRePrintLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0150OriginalRePrintLabel(){
try{
return waitForObject(this.PAGE, "RO0150OriginalRePrintLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0150OriginalRePrintLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0150OriginalRePrintLabel).perform();
RO0150OriginalRePrintLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0150OriginalRePrintList(String attributeName, String expectedValue){
if(RO0150OriginalRePrintList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0150OriginalRePrintList(){
if (getElement_RO0150OriginalRePrintList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0150OriginalRePrintList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0150OriginalRePrintList()==null) return null;
}
RO0150OriginalRePrintList.isDisplayed();
return RO0150OriginalRePrintList;
}

public WebElement verifyEnabled_RO0150OriginalRePrintList() throws Exception {
try{
RO0150OriginalRePrintList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0150OriginalRePrintList.isEnabled()) {
throw new Exception("RO0150OriginalRePrintList is not Enabled");
}
return RO0150OriginalRePrintList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0150OriginalRePrintList(){
try{
return waitForObject(this.PAGE, "RO0150OriginalRePrintList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0150OriginalRePrintList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0150OriginalRePrintList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0150OriginalRePrintList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0150OriginalRePrintList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0150ReqTypeFO2Label(){
RO0150ReqTypeFO2Label.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0150ReqTypeFO2Label_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0150ReqTypeFO2Label).click(RO0150ReqTypeFO2Label).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0150ReqTypeFO2Label_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0150ReqTypeFO2Label);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0150ReqTypeFO2Label(){
if (getElement_RO0150ReqTypeFO2Label() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0150ReqTypeFO2Label");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0150ReqTypeFO2Label()==null) return null;
}
RO0150ReqTypeFO2Label.isDisplayed();
return RO0150ReqTypeFO2Label;
}

public WebElement verifyEnabled_RO0150ReqTypeFO2Label() throws Exception {
try{
RO0150ReqTypeFO2Label.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0150ReqTypeFO2Label.isEnabled()) {
throw new Exception("RO0150ReqTypeFO2Label is not Enabled");
}
return RO0150ReqTypeFO2Label;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0150ReqTypeFO2Label(){
try{
return waitForObject(this.PAGE, "RO0150ReqTypeFO2Label");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0150ReqTypeFO2Label(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0150ReqTypeFO2Label).perform();
RO0150ReqTypeFO2Label.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0150ReqTypeFO2List(String attributeName, String expectedValue){
if(RO0150ReqTypeFO2List.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0150ReqTypeFO2List(){
if (getElement_RO0150ReqTypeFO2List() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0150ReqTypeFO2List");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0150ReqTypeFO2List()==null) return null;
}
RO0150ReqTypeFO2List.isDisplayed();
return RO0150ReqTypeFO2List;
}

public WebElement verifyEnabled_RO0150ReqTypeFO2List() throws Exception {
try{
RO0150ReqTypeFO2List.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0150ReqTypeFO2List.isEnabled()) {
throw new Exception("RO0150ReqTypeFO2List is not Enabled");
}
return RO0150ReqTypeFO2List;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0150ReqTypeFO2List(){
try{
return waitForObject(this.PAGE, "RO0150ReqTypeFO2List");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0150ReqTypeFO2List(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0150ReqTypeFO2List.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0150ReqTypeFO2List(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0150ReqTypeFO2List.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_RO0150ReqIDTextBox(String expectedValue, long millis) throws Exception {
RO0150ReqIDTextBox.clear();
if(expectedValue.trim().length()>0){
RO0150ReqIDTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO0150ReqIDTextBox(){
RO0150ReqIDTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0150ReqIDTextBox(){
RO0150ReqIDTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0150ReqIDTextBox(){
if (getElement_RO0150ReqIDTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0150ReqIDTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0150ReqIDTextBox()==null) return null;
}
RO0150ReqIDTextBox.isDisplayed();
return RO0150ReqIDTextBox;
}

public WebElement verifyEnabled_RO0150ReqIDTextBox() throws Exception {
try{
RO0150ReqIDTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0150ReqIDTextBox.isEnabled()) {
throw new Exception("RO0150ReqIDTextBox is not Enabled");
}
return RO0150ReqIDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0150ReqIDTextBox(){
try{
return waitForObject(this.PAGE, "RO0150ReqIDTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0150ReqIDTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0150ReqIDTextBox).perform();
RO0150ReqIDTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0155ReportLabel(){
RO0155ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0155ReportLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0155ReportLabel).click(RO0155ReportLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0155ReportLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0155ReportLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0155ReportLabel(){
if (getElement_RO0155ReportLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0155ReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0155ReportLabel()==null) return null;
}
RO0155ReportLabel.isDisplayed();
return RO0155ReportLabel;
}

public WebElement verifyEnabled_RO0155ReportLabel() throws Exception {
try{
RO0155ReportLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0155ReportLabel.isEnabled()) {
throw new Exception("RO0155ReportLabel is not Enabled");
}
return RO0155ReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0155ReportLabel(){
try{
return waitForObject(this.PAGE, "RO0155ReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0155ReportLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0155ReportLabel).perform();
RO0155ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0155ReportOutputPDFRadioButton(String attributeName, String expectedValue){
if(RO0155ReportOutputPDFRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0155ReportOutputPDFRadioButton(){
if (getElement_RO0155ReportOutputPDFRadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0155ReportOutputPDFRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0155ReportOutputPDFRadioButton()==null) return null;
}
RO0155ReportOutputPDFRadioButton.isDisplayed();
return RO0155ReportOutputPDFRadioButton;
}

public WebElement verifyEnabled_RO0155ReportOutputPDFRadioButton() throws Exception {
try{
RO0155ReportOutputPDFRadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0155ReportOutputPDFRadioButton.isEnabled()) {
throw new Exception("RO0155ReportOutputPDFRadioButton is not Enabled");
}
return RO0155ReportOutputPDFRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0155ReportOutputPDFRadioButton(){
try{
return waitForObject(this.PAGE, "RO0155ReportOutputPDFRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0155ReportOutputPDFRadioButton(){
if(!RO0155ReportOutputPDFRadioButton.isSelected()){
RO0155ReportOutputPDFRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0155ReportOutputPDFRadioButton(){
return RO0155ReportOutputPDFRadioButton.isSelected();
}

public void click_RO0158ReportLabel(){
RO0158ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0158ReportLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0158ReportLabel).click(RO0158ReportLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0158ReportLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0158ReportLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0158ReportLabel(){
if (getElement_RO0158ReportLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0158ReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0158ReportLabel()==null) return null;
}
RO0158ReportLabel.isDisplayed();
return RO0158ReportLabel;
}

public WebElement verifyEnabled_RO0158ReportLabel() throws Exception {
try{
RO0158ReportLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0158ReportLabel.isEnabled()) {
throw new Exception("RO0158ReportLabel is not Enabled");
}
return RO0158ReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0158ReportLabel(){
try{
return waitForObject(this.PAGE, "RO0158ReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0158ReportLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0158ReportLabel).perform();
RO0158ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0158ReportOutputExcelRadioButton(String attributeName, String expectedValue){
if(RO0158ReportOutputExcelRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0158ReportOutputExcelRadioButton(){
if (getElement_RO0158ReportOutputExcelRadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0158ReportOutputExcelRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0158ReportOutputExcelRadioButton()==null) return null;
}
RO0158ReportOutputExcelRadioButton.isDisplayed();
return RO0158ReportOutputExcelRadioButton;
}

public WebElement verifyEnabled_RO0158ReportOutputExcelRadioButton() throws Exception {
try{
RO0158ReportOutputExcelRadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0158ReportOutputExcelRadioButton.isEnabled()) {
throw new Exception("RO0158ReportOutputExcelRadioButton is not Enabled");
}
return RO0158ReportOutputExcelRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0158ReportOutputExcelRadioButton(){
try{
return waitForObject(this.PAGE, "RO0158ReportOutputExcelRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0158ReportOutputExcelRadioButton(){
if(!RO0158ReportOutputExcelRadioButton.isSelected()){
RO0158ReportOutputExcelRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0158ReportOutputExcelRadioButton(){
return RO0158ReportOutputExcelRadioButton.isSelected();
}

public boolean verifyAttribute_RO0158ReportOutputExcelDataOnlyRadioButton(String attributeName, String expectedValue){
if(RO0158ReportOutputExcelDataOnlyRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0158ReportOutputExcelDataOnlyRadioButton(){
if (getElement_RO0158ReportOutputExcelDataOnlyRadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0158ReportOutputExcelDataOnlyRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0158ReportOutputExcelDataOnlyRadioButton()==null) return null;
}
RO0158ReportOutputExcelDataOnlyRadioButton.isDisplayed();
return RO0158ReportOutputExcelDataOnlyRadioButton;
}

public WebElement verifyEnabled_RO0158ReportOutputExcelDataOnlyRadioButton() throws Exception {
try{
RO0158ReportOutputExcelDataOnlyRadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0158ReportOutputExcelDataOnlyRadioButton.isEnabled()) {
throw new Exception("RO0158ReportOutputExcelDataOnlyRadioButton is not Enabled");
}
return RO0158ReportOutputExcelDataOnlyRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0158ReportOutputExcelDataOnlyRadioButton(){
try{
return waitForObject(this.PAGE, "RO0158ReportOutputExcelDataOnlyRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0158ReportOutputExcelDataOnlyRadioButton(){
if(!RO0158ReportOutputExcelDataOnlyRadioButton.isSelected()){
RO0158ReportOutputExcelDataOnlyRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0158ReportOutputExcelDataOnlyRadioButton(){
return RO0158ReportOutputExcelDataOnlyRadioButton.isSelected();
}

public void click_RO0158DrilldownLevelLabel(){
RO0158DrilldownLevelLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0158DrilldownLevelLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0158DrilldownLevelLabel).click(RO0158DrilldownLevelLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0158DrilldownLevelLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0158DrilldownLevelLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0158DrilldownLevelLabel(){
if (getElement_RO0158DrilldownLevelLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0158DrilldownLevelLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0158DrilldownLevelLabel()==null) return null;
}
RO0158DrilldownLevelLabel.isDisplayed();
return RO0158DrilldownLevelLabel;
}

public WebElement verifyEnabled_RO0158DrilldownLevelLabel() throws Exception {
try{
RO0158DrilldownLevelLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0158DrilldownLevelLabel.isEnabled()) {
throw new Exception("RO0158DrilldownLevelLabel is not Enabled");
}
return RO0158DrilldownLevelLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0158DrilldownLevelLabel(){
try{
return waitForObject(this.PAGE, "RO0158DrilldownLevelLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0158DrilldownLevelLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0158DrilldownLevelLabel).perform();
RO0158DrilldownLevelLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0158DrilldownLevelList(String attributeName, String expectedValue){
if(RO0158DrilldownLevelList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0158DrilldownLevelList(){
if (getElement_RO0158DrilldownLevelList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0158DrilldownLevelList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0158DrilldownLevelList()==null) return null;
}
RO0158DrilldownLevelList.isDisplayed();
return RO0158DrilldownLevelList;
}

public WebElement verifyEnabled_RO0158DrilldownLevelList() throws Exception {
try{
RO0158DrilldownLevelList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0158DrilldownLevelList.isEnabled()) {
throw new Exception("RO0158DrilldownLevelList is not Enabled");
}
return RO0158DrilldownLevelList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0158DrilldownLevelList(){
try{
return waitForObject(this.PAGE, "RO0158DrilldownLevelList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0158DrilldownLevelList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0158DrilldownLevelList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0158DrilldownLevelList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0158DrilldownLevelList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0158ReturnToHPLabel(){
RO0158ReturnToHPLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0158ReturnToHPLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0158ReturnToHPLabel).click(RO0158ReturnToHPLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0158ReturnToHPLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0158ReturnToHPLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0158ReturnToHPLabel(){
if (getElement_RO0158ReturnToHPLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0158ReturnToHPLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0158ReturnToHPLabel()==null) return null;
}
RO0158ReturnToHPLabel.isDisplayed();
return RO0158ReturnToHPLabel;
}

public WebElement verifyEnabled_RO0158ReturnToHPLabel() throws Exception {
try{
RO0158ReturnToHPLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0158ReturnToHPLabel.isEnabled()) {
throw new Exception("RO0158ReturnToHPLabel is not Enabled");
}
return RO0158ReturnToHPLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0158ReturnToHPLabel(){
try{
return waitForObject(this.PAGE, "RO0158ReturnToHPLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0158ReturnToHPLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0158ReturnToHPLabel).perform();
RO0158ReturnToHPLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0158ReturnToHPList(String attributeName, String expectedValue){
if(RO0158ReturnToHPList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0158ReturnToHPList(){
if (getElement_RO0158ReturnToHPList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0158ReturnToHPList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0158ReturnToHPList()==null) return null;
}
RO0158ReturnToHPList.isDisplayed();
return RO0158ReturnToHPList;
}

public WebElement verifyEnabled_RO0158ReturnToHPList() throws Exception {
try{
RO0158ReturnToHPList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0158ReturnToHPList.isEnabled()) {
throw new Exception("RO0158ReturnToHPList is not Enabled");
}
return RO0158ReturnToHPList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0158ReturnToHPList(){
try{
return waitForObject(this.PAGE, "RO0158ReturnToHPList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0158ReturnToHPList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0158ReturnToHPList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0158ReturnToHPList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0158ReturnToHPList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_RO0158StartDateTextBox(String expectedValue, long millis) throws Exception {
RO0158StartDateTextBox.clear();
if(expectedValue.trim().length()>0){
RO0158StartDateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO0158StartDateTextBox(){
RO0158StartDateTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0158StartDateTextBox(){
RO0158StartDateTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0158StartDateTextBox(){
if (getElement_RO0158StartDateTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0158StartDateTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0158StartDateTextBox()==null) return null;
}
RO0158StartDateTextBox.isDisplayed();
return RO0158StartDateTextBox;
}

public WebElement verifyEnabled_RO0158StartDateTextBox() throws Exception {
try{
RO0158StartDateTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0158StartDateTextBox.isEnabled()) {
throw new Exception("RO0158StartDateTextBox is not Enabled");
}
return RO0158StartDateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0158StartDateTextBox(){
try{
return waitForObject(this.PAGE, "RO0158StartDateTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0158StartDateTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0158StartDateTextBox).perform();
RO0158StartDateTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_RO0158EndDateTextBox(String expectedValue, long millis) throws Exception {
RO0158EndDateTextBox.clear();
if(expectedValue.trim().length()>0){
RO0158EndDateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO0158EndDateTextBox(){
RO0158EndDateTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0158EndDateTextBox(){
RO0158EndDateTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0158EndDateTextBox(){
if (getElement_RO0158EndDateTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0158EndDateTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0158EndDateTextBox()==null) return null;
}
RO0158EndDateTextBox.isDisplayed();
return RO0158EndDateTextBox;
}

public WebElement verifyEnabled_RO0158EndDateTextBox() throws Exception {
try{
RO0158EndDateTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0158EndDateTextBox.isEnabled()) {
throw new Exception("RO0158EndDateTextBox is not Enabled");
}
return RO0158EndDateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0158EndDateTextBox(){
try{
return waitForObject(this.PAGE, "RO0158EndDateTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0158EndDateTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0158EndDateTextBox).perform();
RO0158EndDateTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0158ReturnTypeLabel(){
RO0158ReturnTypeLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0158ReturnTypeLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0158ReturnTypeLabel).click(RO0158ReturnTypeLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0158ReturnTypeLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0158ReturnTypeLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0158ReturnTypeLabel(){
if (getElement_RO0158ReturnTypeLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0158ReturnTypeLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0158ReturnTypeLabel()==null) return null;
}
RO0158ReturnTypeLabel.isDisplayed();
return RO0158ReturnTypeLabel;
}

public WebElement verifyEnabled_RO0158ReturnTypeLabel() throws Exception {
try{
RO0158ReturnTypeLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0158ReturnTypeLabel.isEnabled()) {
throw new Exception("RO0158ReturnTypeLabel is not Enabled");
}
return RO0158ReturnTypeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0158ReturnTypeLabel(){
try{
return waitForObject(this.PAGE, "RO0158ReturnTypeLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0158ReturnTypeLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0158ReturnTypeLabel).perform();
RO0158ReturnTypeLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0158ReturnTypeList(String attributeName, String expectedValue){
if(RO0158ReturnTypeList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0158ReturnTypeList(){
if (getElement_RO0158ReturnTypeList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0158ReturnTypeList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0158ReturnTypeList()==null) return null;
}
RO0158ReturnTypeList.isDisplayed();
return RO0158ReturnTypeList;
}

public WebElement verifyEnabled_RO0158ReturnTypeList() throws Exception {
try{
RO0158ReturnTypeList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0158ReturnTypeList.isEnabled()) {
throw new Exception("RO0158ReturnTypeList is not Enabled");
}
return RO0158ReturnTypeList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0158ReturnTypeList(){
try{
return waitForObject(this.PAGE, "RO0158ReturnTypeList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0158ReturnTypeList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0158ReturnTypeList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0158ReturnTypeList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0158ReturnTypeList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0158AvailableReturnStatusList(String attributeName, String expectedValue){
if(RO0158AvailableReturnStatusList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0158AvailableReturnStatusList(){
if (getElement_RO0158AvailableReturnStatusList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0158AvailableReturnStatusList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0158AvailableReturnStatusList()==null) return null;
}
RO0158AvailableReturnStatusList.isDisplayed();
return RO0158AvailableReturnStatusList;
}

public WebElement verifyEnabled_RO0158AvailableReturnStatusList() throws Exception {
try{
RO0158AvailableReturnStatusList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0158AvailableReturnStatusList.isEnabled()) {
throw new Exception("RO0158AvailableReturnStatusList is not Enabled");
}
return RO0158AvailableReturnStatusList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0158AvailableReturnStatusList(){
try{
return waitForObject(this.PAGE, "RO0158AvailableReturnStatusList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0158AvailableReturnStatusList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0158AvailableReturnStatusList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0158AvailableReturnStatusList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0158AvailableReturnStatusList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0158SelectedReturnStatusList(String attributeName, String expectedValue){
if(RO0158SelectedReturnStatusList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0158SelectedReturnStatusList(){
if (getElement_RO0158SelectedReturnStatusList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0158SelectedReturnStatusList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0158SelectedReturnStatusList()==null) return null;
}
RO0158SelectedReturnStatusList.isDisplayed();
return RO0158SelectedReturnStatusList;
}

public WebElement verifyEnabled_RO0158SelectedReturnStatusList() throws Exception {
try{
RO0158SelectedReturnStatusList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0158SelectedReturnStatusList.isEnabled()) {
throw new Exception("RO0158SelectedReturnStatusList is not Enabled");
}
return RO0158SelectedReturnStatusList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0158SelectedReturnStatusList(){
try{
return waitForObject(this.PAGE, "RO0158SelectedReturnStatusList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0158SelectedReturnStatusList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0158SelectedReturnStatusList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0158SelectedReturnStatusList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0158SelectedReturnStatusList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0158SelecteAllReturnStatusButton(){
RO0158SelecteAllReturnStatusButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0158SelecteAllReturnStatusButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0158SelecteAllReturnStatusButton).click(RO0158SelecteAllReturnStatusButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0158SelecteAllReturnStatusButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0158SelecteAllReturnStatusButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0158SelecteAllReturnStatusButton(String attributeName, String expectedValue){
if(RO0158SelecteAllReturnStatusButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0158SelecteAllReturnStatusButton(){
if (getElement_RO0158SelecteAllReturnStatusButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0158SelecteAllReturnStatusButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0158SelecteAllReturnStatusButton()==null) return null;
}
RO0158SelecteAllReturnStatusButton.isDisplayed();
return RO0158SelecteAllReturnStatusButton;
}

public WebElement verifyEnabled_RO0158SelecteAllReturnStatusButton() throws Exception {
try{
RO0158SelecteAllReturnStatusButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0158SelecteAllReturnStatusButton.isEnabled()) {
throw new Exception("RO0158SelecteAllReturnStatusButton is not Enabled");
}
return RO0158SelecteAllReturnStatusButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0158SelecteAllReturnStatusButton(){
try{
return waitForObject(this.PAGE, "RO0158SelecteAllReturnStatusButton");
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

public WebElement verifyPresent_RO0158AvailableCatalogueCategoryList(){
if (getElement_RO0158AvailableCatalogueCategoryList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0158AvailableCatalogueCategoryList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0158AvailableCatalogueCategoryList()==null) return null;
}
RO0158AvailableCatalogueCategoryList.isDisplayed();
return RO0158AvailableCatalogueCategoryList;
}

public WebElement verifyEnabled_RO0158AvailableCatalogueCategoryList() throws Exception {
try{
RO0158AvailableCatalogueCategoryList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0158AvailableCatalogueCategoryList.isEnabled()) {
throw new Exception("RO0158AvailableCatalogueCategoryList is not Enabled");
}
return RO0158AvailableCatalogueCategoryList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0158AvailableCatalogueCategoryList(){
try{
return waitForObject(this.PAGE, "RO0158AvailableCatalogueCategoryList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0158AvailableCatalogueCategoryList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0158AvailableCatalogueCategoryList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0158AvailableCatalogueCategoryList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0158AvailableCatalogueCategoryList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0158SelectedCatalogueCategoryList(String attributeName, String expectedValue){
if(RO0158SelectedCatalogueCategoryList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0158SelectedCatalogueCategoryList(){
if (getElement_RO0158SelectedCatalogueCategoryList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0158SelectedCatalogueCategoryList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0158SelectedCatalogueCategoryList()==null) return null;
}
RO0158SelectedCatalogueCategoryList.isDisplayed();
return RO0158SelectedCatalogueCategoryList;
}

public WebElement verifyEnabled_RO0158SelectedCatalogueCategoryList() throws Exception {
try{
RO0158SelectedCatalogueCategoryList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0158SelectedCatalogueCategoryList.isEnabled()) {
throw new Exception("RO0158SelectedCatalogueCategoryList is not Enabled");
}
return RO0158SelectedCatalogueCategoryList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0158SelectedCatalogueCategoryList(){
try{
return waitForObject(this.PAGE, "RO0158SelectedCatalogueCategoryList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0158SelectedCatalogueCategoryList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0158SelectedCatalogueCategoryList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0158SelectedCatalogueCategoryList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0158SelectedCatalogueCategoryList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0158SelecteAllCatalogueCategoryButton(){
RO0158SelecteAllCatalogueCategoryButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0158SelecteAllCatalogueCategoryButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0158SelecteAllCatalogueCategoryButton).click(RO0158SelecteAllCatalogueCategoryButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0158SelecteAllCatalogueCategoryButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0158SelecteAllCatalogueCategoryButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0158SelecteAllCatalogueCategoryButton(String attributeName, String expectedValue){
if(RO0158SelecteAllCatalogueCategoryButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0158SelecteAllCatalogueCategoryButton(){
if (getElement_RO0158SelecteAllCatalogueCategoryButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0158SelecteAllCatalogueCategoryButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0158SelecteAllCatalogueCategoryButton()==null) return null;
}
RO0158SelecteAllCatalogueCategoryButton.isDisplayed();
return RO0158SelecteAllCatalogueCategoryButton;
}

public WebElement verifyEnabled_RO0158SelecteAllCatalogueCategoryButton() throws Exception {
try{
RO0158SelecteAllCatalogueCategoryButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0158SelecteAllCatalogueCategoryButton.isEnabled()) {
throw new Exception("RO0158SelecteAllCatalogueCategoryButton is not Enabled");
}
return RO0158SelecteAllCatalogueCategoryButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0158SelecteAllCatalogueCategoryButton(){
try{
return waitForObject(this.PAGE, "RO0158SelecteAllCatalogueCategoryButton");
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

public WebElement verifyPresent_RO0158AvailableAlternateIDList(){
if (getElement_RO0158AvailableAlternateIDList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0158AvailableAlternateIDList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0158AvailableAlternateIDList()==null) return null;
}
RO0158AvailableAlternateIDList.isDisplayed();
return RO0158AvailableAlternateIDList;
}

public WebElement verifyEnabled_RO0158AvailableAlternateIDList() throws Exception {
try{
RO0158AvailableAlternateIDList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0158AvailableAlternateIDList.isEnabled()) {
throw new Exception("RO0158AvailableAlternateIDList is not Enabled");
}
return RO0158AvailableAlternateIDList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0158AvailableAlternateIDList(){
try{
return waitForObject(this.PAGE, "RO0158AvailableAlternateIDList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0158AvailableAlternateIDList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0158AvailableAlternateIDList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0158AvailableAlternateIDList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0158AvailableAlternateIDList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0158SelectedAlternateIDList(String attributeName, String expectedValue){
if(RO0158SelectedAlternateIDList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0158SelectedAlternateIDList(){
if (getElement_RO0158SelectedAlternateIDList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0158SelectedAlternateIDList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0158SelectedAlternateIDList()==null) return null;
}
RO0158SelectedAlternateIDList.isDisplayed();
return RO0158SelectedAlternateIDList;
}

public WebElement verifyEnabled_RO0158SelectedAlternateIDList() throws Exception {
try{
RO0158SelectedAlternateIDList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0158SelectedAlternateIDList.isEnabled()) {
throw new Exception("RO0158SelectedAlternateIDList is not Enabled");
}
return RO0158SelectedAlternateIDList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0158SelectedAlternateIDList(){
try{
return waitForObject(this.PAGE, "RO0158SelectedAlternateIDList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0158SelectedAlternateIDList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0158SelectedAlternateIDList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0158SelectedAlternateIDList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0158SelectedAlternateIDList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0158SelecteAllAlternateIDButton(){
RO0158SelecteAllAlternateIDButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0158SelecteAllAlternateIDButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0158SelecteAllAlternateIDButton).click(RO0158SelecteAllAlternateIDButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0158SelecteAllAlternateIDButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0158SelecteAllAlternateIDButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0158SelecteAllAlternateIDButton(String attributeName, String expectedValue){
if(RO0158SelecteAllAlternateIDButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0158SelecteAllAlternateIDButton(){
if (getElement_RO0158SelecteAllAlternateIDButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0158SelecteAllAlternateIDButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0158SelecteAllAlternateIDButton()==null) return null;
}
RO0158SelecteAllAlternateIDButton.isDisplayed();
return RO0158SelecteAllAlternateIDButton;
}

public WebElement verifyEnabled_RO0158SelecteAllAlternateIDButton() throws Exception {
try{
RO0158SelecteAllAlternateIDButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0158SelecteAllAlternateIDButton.isEnabled()) {
throw new Exception("RO0158SelecteAllAlternateIDButton is not Enabled");
}
return RO0158SelecteAllAlternateIDButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0158SelecteAllAlternateIDButton(){
try{
return waitForObject(this.PAGE, "RO0158SelecteAllAlternateIDButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RO0160ReportLabel(){
RO0160ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0160ReportLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0160ReportLabel).click(RO0160ReportLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0160ReportLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0160ReportLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0160ReportLabel(){
if (getElement_RO0160ReportLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0160ReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0160ReportLabel()==null) return null;
}
RO0160ReportLabel.isDisplayed();
return RO0160ReportLabel;
}

public WebElement verifyEnabled_RO0160ReportLabel() throws Exception {
try{
RO0160ReportLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0160ReportLabel.isEnabled()) {
throw new Exception("RO0160ReportLabel is not Enabled");
}
return RO0160ReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0160ReportLabel(){
try{
return waitForObject(this.PAGE, "RO0160ReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0160ReportLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0160ReportLabel).perform();
RO0160ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0160ReportOutputPDFRadioButton(String attributeName, String expectedValue){
if(RO0160ReportOutputPDFRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0160ReportOutputPDFRadioButton(){
if (getElement_RO0160ReportOutputPDFRadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0160ReportOutputPDFRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0160ReportOutputPDFRadioButton()==null) return null;
}
RO0160ReportOutputPDFRadioButton.isDisplayed();
return RO0160ReportOutputPDFRadioButton;
}

public WebElement verifyEnabled_RO0160ReportOutputPDFRadioButton() throws Exception {
try{
RO0160ReportOutputPDFRadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0160ReportOutputPDFRadioButton.isEnabled()) {
throw new Exception("RO0160ReportOutputPDFRadioButton is not Enabled");
}
return RO0160ReportOutputPDFRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0160ReportOutputPDFRadioButton(){
try{
return waitForObject(this.PAGE, "RO0160ReportOutputPDFRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0160ReportOutputPDFRadioButton(){
if(!RO0160ReportOutputPDFRadioButton.isSelected()){
RO0160ReportOutputPDFRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0160ReportOutputPDFRadioButton(){
return RO0160ReportOutputPDFRadioButton.isSelected();
}

public void click_RO0160ReqTypeLabel(){
RO0160ReqTypeLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0160ReqTypeLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0160ReqTypeLabel).click(RO0160ReqTypeLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0160ReqTypeLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0160ReqTypeLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0160ReqTypeLabel(){
if (getElement_RO0160ReqTypeLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0160ReqTypeLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0160ReqTypeLabel()==null) return null;
}
RO0160ReqTypeLabel.isDisplayed();
return RO0160ReqTypeLabel;
}

public WebElement verifyEnabled_RO0160ReqTypeLabel() throws Exception {
try{
RO0160ReqTypeLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0160ReqTypeLabel.isEnabled()) {
throw new Exception("RO0160ReqTypeLabel is not Enabled");
}
return RO0160ReqTypeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0160ReqTypeLabel(){
try{
return waitForObject(this.PAGE, "RO0160ReqTypeLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0160ReqTypeLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0160ReqTypeLabel).perform();
RO0160ReqTypeLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0160ReqTypeList(String attributeName, String expectedValue){
if(RO0160ReqTypeList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0160ReqTypeList(){
if (getElement_RO0160ReqTypeList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0160ReqTypeList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0160ReqTypeList()==null) return null;
}
RO0160ReqTypeList.isDisplayed();
return RO0160ReqTypeList;
}

public WebElement verifyEnabled_RO0160ReqTypeList() throws Exception {
try{
RO0160ReqTypeList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0160ReqTypeList.isEnabled()) {
throw new Exception("RO0160ReqTypeList is not Enabled");
}
return RO0160ReqTypeList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0160ReqTypeList(){
try{
return waitForObject(this.PAGE, "RO0160ReqTypeList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0160ReqTypeList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0160ReqTypeList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0160ReqTypeList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0160ReqTypeList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0160ReqStatusLabel(){
RO0160ReqStatusLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0160ReqStatusLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0160ReqStatusLabel).click(RO0160ReqStatusLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0160ReqStatusLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0160ReqStatusLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0160ReqStatusLabel(){
if (getElement_RO0160ReqStatusLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0160ReqStatusLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0160ReqStatusLabel()==null) return null;
}
RO0160ReqStatusLabel.isDisplayed();
return RO0160ReqStatusLabel;
}

public WebElement verifyEnabled_RO0160ReqStatusLabel() throws Exception {
try{
RO0160ReqStatusLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0160ReqStatusLabel.isEnabled()) {
throw new Exception("RO0160ReqStatusLabel is not Enabled");
}
return RO0160ReqStatusLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0160ReqStatusLabel(){
try{
return waitForObject(this.PAGE, "RO0160ReqStatusLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0160ReqStatusLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0160ReqStatusLabel).perform();
RO0160ReqStatusLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0160ReqStatusList(String attributeName, String expectedValue){
if(RO0160ReqStatusList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0160ReqStatusList(){
if (getElement_RO0160ReqStatusList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0160ReqStatusList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0160ReqStatusList()==null) return null;
}
RO0160ReqStatusList.isDisplayed();
return RO0160ReqStatusList;
}

public WebElement verifyEnabled_RO0160ReqStatusList() throws Exception {
try{
RO0160ReqStatusList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0160ReqStatusList.isEnabled()) {
throw new Exception("RO0160ReqStatusList is not Enabled");
}
return RO0160ReqStatusList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0160ReqStatusList(){
try{
return waitForObject(this.PAGE, "RO0160ReqStatusList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0160ReqStatusList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0160ReqStatusList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0160ReqStatusList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0160ReqStatusList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0160AvailableReqIDList(String attributeName, String expectedValue){
if(RO0160AvailableReqIDList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0160AvailableReqIDList(){
if (getElement_RO0160AvailableReqIDList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0160AvailableReqIDList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0160AvailableReqIDList()==null) return null;
}
RO0160AvailableReqIDList.isDisplayed();
return RO0160AvailableReqIDList;
}

public WebElement verifyEnabled_RO0160AvailableReqIDList() throws Exception {
try{
RO0160AvailableReqIDList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0160AvailableReqIDList.isEnabled()) {
throw new Exception("RO0160AvailableReqIDList is not Enabled");
}
return RO0160AvailableReqIDList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0160AvailableReqIDList(){
try{
return waitForObject(this.PAGE, "RO0160AvailableReqIDList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0160AvailableReqIDList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0160AvailableReqIDList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0160AvailableReqIDList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0160AvailableReqIDList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0160SelectedReqIDList(String attributeName, String expectedValue){
if(RO0160SelectedReqIDList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0160SelectedReqIDList(){
if (getElement_RO0160SelectedReqIDList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0160SelectedReqIDList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0160SelectedReqIDList()==null) return null;
}
RO0160SelectedReqIDList.isDisplayed();
return RO0160SelectedReqIDList;
}

public WebElement verifyEnabled_RO0160SelectedReqIDList() throws Exception {
try{
RO0160SelectedReqIDList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0160SelectedReqIDList.isEnabled()) {
throw new Exception("RO0160SelectedReqIDList is not Enabled");
}
return RO0160SelectedReqIDList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0160SelectedReqIDList(){
try{
return waitForObject(this.PAGE, "RO0160SelectedReqIDList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0160SelectedReqIDList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0160SelectedReqIDList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0160SelectedReqIDList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0160SelectedReqIDList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0160SelecteAllReqIDButton(){
RO0160SelecteAllReqIDButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0160SelecteAllReqIDButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0160SelecteAllReqIDButton).click(RO0160SelecteAllReqIDButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0160SelecteAllReqIDButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0160SelecteAllReqIDButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0160SelecteAllReqIDButton(String attributeName, String expectedValue){
if(RO0160SelecteAllReqIDButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0160SelecteAllReqIDButton(){
if (getElement_RO0160SelecteAllReqIDButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0160SelecteAllReqIDButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0160SelecteAllReqIDButton()==null) return null;
}
RO0160SelecteAllReqIDButton.isDisplayed();
return RO0160SelecteAllReqIDButton;
}

public WebElement verifyEnabled_RO0160SelecteAllReqIDButton() throws Exception {
try{
RO0160SelecteAllReqIDButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0160SelecteAllReqIDButton.isEnabled()) {
throw new Exception("RO0160SelecteAllReqIDButton is not Enabled");
}
return RO0160SelecteAllReqIDButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0160SelecteAllReqIDButton(){
try{
return waitForObject(this.PAGE, "RO0160SelecteAllReqIDButton");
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

public  void clear_RO0160NumberOfLabelsTextBox(){
RO0160NumberOfLabelsTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0160NumberOfLabelsTextBox(){
RO0160NumberOfLabelsTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0160NumberOfLabelsTextBox(){
if (getElement_RO0160NumberOfLabelsTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0160NumberOfLabelsTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0160NumberOfLabelsTextBox()==null) return null;
}
RO0160NumberOfLabelsTextBox.isDisplayed();
return RO0160NumberOfLabelsTextBox;
}

public WebElement verifyEnabled_RO0160NumberOfLabelsTextBox() throws Exception {
try{
RO0160NumberOfLabelsTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0160NumberOfLabelsTextBox.isEnabled()) {
throw new Exception("RO0160NumberOfLabelsTextBox is not Enabled");
}
return RO0160NumberOfLabelsTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0160NumberOfLabelsTextBox(){
try{
return waitForObject(this.PAGE, "RO0160NumberOfLabelsTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0160NumberOfLabelsTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0160NumberOfLabelsTextBox).perform();
RO0160NumberOfLabelsTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0180ReportLabel(){
RO0180ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0180ReportLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0180ReportLabel).click(RO0180ReportLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0180ReportLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0180ReportLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0180ReportLabel(){
if (getElement_RO0180ReportLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0180ReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0180ReportLabel()==null) return null;
}
RO0180ReportLabel.isDisplayed();
return RO0180ReportLabel;
}

public WebElement verifyEnabled_RO0180ReportLabel() throws Exception {
try{
RO0180ReportLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0180ReportLabel.isEnabled()) {
throw new Exception("RO0180ReportLabel is not Enabled");
}
return RO0180ReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0180ReportLabel(){
try{
return waitForObject(this.PAGE, "RO0180ReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0180ReportLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0180ReportLabel).perform();
RO0180ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0180ReportOutputExcelRadioButton(String attributeName, String expectedValue){
if(RO0180ReportOutputExcelRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0180ReportOutputExcelRadioButton(){
if (getElement_RO0180ReportOutputExcelRadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0180ReportOutputExcelRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0180ReportOutputExcelRadioButton()==null) return null;
}
RO0180ReportOutputExcelRadioButton.isDisplayed();
return RO0180ReportOutputExcelRadioButton;
}

public WebElement verifyEnabled_RO0180ReportOutputExcelRadioButton() throws Exception {
try{
RO0180ReportOutputExcelRadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0180ReportOutputExcelRadioButton.isEnabled()) {
throw new Exception("RO0180ReportOutputExcelRadioButton is not Enabled");
}
return RO0180ReportOutputExcelRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0180ReportOutputExcelRadioButton(){
try{
return waitForObject(this.PAGE, "RO0180ReportOutputExcelRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0180ReportOutputExcelRadioButton(){
if(!RO0180ReportOutputExcelRadioButton.isSelected()){
RO0180ReportOutputExcelRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0180ReportOutputExcelRadioButton(){
return RO0180ReportOutputExcelRadioButton.isSelected();
}

public boolean verifyAttribute_RO0180ReportOutputExcelDataOnlyRadioButton(String attributeName, String expectedValue){
if(RO0180ReportOutputExcelDataOnlyRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0180ReportOutputExcelDataOnlyRadioButton(){
if (getElement_RO0180ReportOutputExcelDataOnlyRadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0180ReportOutputExcelDataOnlyRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0180ReportOutputExcelDataOnlyRadioButton()==null) return null;
}
RO0180ReportOutputExcelDataOnlyRadioButton.isDisplayed();
return RO0180ReportOutputExcelDataOnlyRadioButton;
}

public WebElement verifyEnabled_RO0180ReportOutputExcelDataOnlyRadioButton() throws Exception {
try{
RO0180ReportOutputExcelDataOnlyRadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0180ReportOutputExcelDataOnlyRadioButton.isEnabled()) {
throw new Exception("RO0180ReportOutputExcelDataOnlyRadioButton is not Enabled");
}
return RO0180ReportOutputExcelDataOnlyRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0180ReportOutputExcelDataOnlyRadioButton(){
try{
return waitForObject(this.PAGE, "RO0180ReportOutputExcelDataOnlyRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0180ReportOutputExcelDataOnlyRadioButton(){
if(!RO0180ReportOutputExcelDataOnlyRadioButton.isSelected()){
RO0180ReportOutputExcelDataOnlyRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0180ReportOutputExcelDataOnlyRadioButton(){
return RO0180ReportOutputExcelDataOnlyRadioButton.isSelected();
}

public void click_RO0180StartLabel(){
RO0180StartLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0180StartLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0180StartLabel).click(RO0180StartLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0180StartLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0180StartLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0180StartLabel(){
if (getElement_RO0180StartLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0180StartLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0180StartLabel()==null) return null;
}
RO0180StartLabel.isDisplayed();
return RO0180StartLabel;
}

public WebElement verifyEnabled_RO0180StartLabel() throws Exception {
try{
RO0180StartLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0180StartLabel.isEnabled()) {
throw new Exception("RO0180StartLabel is not Enabled");
}
return RO0180StartLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0180StartLabel(){
try{
return waitForObject(this.PAGE, "RO0180StartLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0180StartLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0180StartLabel).perform();
RO0180StartLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0180StartList(String attributeName, String expectedValue){
if(RO0180StartList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0180StartList(){
if (getElement_RO0180StartList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0180StartList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0180StartList()==null) return null;
}
RO0180StartList.isDisplayed();
return RO0180StartList;
}

public WebElement verifyEnabled_RO0180StartList() throws Exception {
try{
RO0180StartList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0180StartList.isEnabled()) {
throw new Exception("RO0180StartList is not Enabled");
}
return RO0180StartList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0180StartList(){
try{
return waitForObject(this.PAGE, "RO0180StartList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0180StartList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0180StartList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0180StartList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0180StartList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0180EndLabel(){
RO0180EndLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0180EndLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0180EndLabel).click(RO0180EndLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0180EndLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0180EndLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0180EndLabel(){
if (getElement_RO0180EndLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0180EndLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0180EndLabel()==null) return null;
}
RO0180EndLabel.isDisplayed();
return RO0180EndLabel;
}

public WebElement verifyEnabled_RO0180EndLabel() throws Exception {
try{
RO0180EndLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0180EndLabel.isEnabled()) {
throw new Exception("RO0180EndLabel is not Enabled");
}
return RO0180EndLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0180EndLabel(){
try{
return waitForObject(this.PAGE, "RO0180EndLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0180EndLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0180EndLabel).perform();
RO0180EndLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0180EndList(String attributeName, String expectedValue){
if(RO0180EndList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0180EndList(){
if (getElement_RO0180EndList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0180EndList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0180EndList()==null) return null;
}
RO0180EndList.isDisplayed();
return RO0180EndList;
}

public WebElement verifyEnabled_RO0180EndList() throws Exception {
try{
RO0180EndList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0180EndList.isEnabled()) {
throw new Exception("RO0180EndList is not Enabled");
}
return RO0180EndList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0180EndList(){
try{
return waitForObject(this.PAGE, "RO0180EndList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0180EndList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0180EndList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0180EndList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0180EndList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0180ReportUOMLabel(){
RO0180ReportUOMLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0180ReportUOMLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0180ReportUOMLabel).click(RO0180ReportUOMLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0180ReportUOMLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0180ReportUOMLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0180ReportUOMLabel(){
if (getElement_RO0180ReportUOMLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0180ReportUOMLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0180ReportUOMLabel()==null) return null;
}
RO0180ReportUOMLabel.isDisplayed();
return RO0180ReportUOMLabel;
}

public WebElement verifyEnabled_RO0180ReportUOMLabel() throws Exception {
try{
RO0180ReportUOMLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0180ReportUOMLabel.isEnabled()) {
throw new Exception("RO0180ReportUOMLabel is not Enabled");
}
return RO0180ReportUOMLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0180ReportUOMLabel(){
try{
return waitForObject(this.PAGE, "RO0180ReportUOMLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0180ReportUOMLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0180ReportUOMLabel).perform();
RO0180ReportUOMLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0180ReportUOMList(String attributeName, String expectedValue){
if(RO0180ReportUOMList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0180ReportUOMList(){
if (getElement_RO0180ReportUOMList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0180ReportUOMList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0180ReportUOMList()==null) return null;
}
RO0180ReportUOMList.isDisplayed();
return RO0180ReportUOMList;
}

public WebElement verifyEnabled_RO0180ReportUOMList() throws Exception {
try{
RO0180ReportUOMList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0180ReportUOMList.isEnabled()) {
throw new Exception("RO0180ReportUOMList is not Enabled");
}
return RO0180ReportUOMList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0180ReportUOMList(){
try{
return waitForObject(this.PAGE, "RO0180ReportUOMList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0180ReportUOMList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0180ReportUOMList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0180ReportUOMList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0180ReportUOMList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0180CatalogueCategoryLabel(){
RO0180CatalogueCategoryLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0180CatalogueCategoryLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0180CatalogueCategoryLabel).click(RO0180CatalogueCategoryLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0180CatalogueCategoryLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0180CatalogueCategoryLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0180CatalogueCategoryLabel(){
if (getElement_RO0180CatalogueCategoryLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0180CatalogueCategoryLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0180CatalogueCategoryLabel()==null) return null;
}
RO0180CatalogueCategoryLabel.isDisplayed();
return RO0180CatalogueCategoryLabel;
}

public WebElement verifyEnabled_RO0180CatalogueCategoryLabel() throws Exception {
try{
RO0180CatalogueCategoryLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0180CatalogueCategoryLabel.isEnabled()) {
throw new Exception("RO0180CatalogueCategoryLabel is not Enabled");
}
return RO0180CatalogueCategoryLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0180CatalogueCategoryLabel(){
try{
return waitForObject(this.PAGE, "RO0180CatalogueCategoryLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0180CatalogueCategoryLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0180CatalogueCategoryLabel).perform();
RO0180CatalogueCategoryLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0180CatalogueCategoryList(String attributeName, String expectedValue){
if(RO0180CatalogueCategoryList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0180CatalogueCategoryList(){
if (getElement_RO0180CatalogueCategoryList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0180CatalogueCategoryList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0180CatalogueCategoryList()==null) return null;
}
RO0180CatalogueCategoryList.isDisplayed();
return RO0180CatalogueCategoryList;
}

public WebElement verifyEnabled_RO0180CatalogueCategoryList() throws Exception {
try{
RO0180CatalogueCategoryList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0180CatalogueCategoryList.isEnabled()) {
throw new Exception("RO0180CatalogueCategoryList is not Enabled");
}
return RO0180CatalogueCategoryList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0180CatalogueCategoryList(){
try{
return waitForObject(this.PAGE, "RO0180CatalogueCategoryList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0180CatalogueCategoryList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0180CatalogueCategoryList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0180CatalogueCategoryList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0180CatalogueCategoryList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0180AgentLabel(){
RO0180AgentLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0180AgentLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0180AgentLabel).click(RO0180AgentLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0180AgentLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0180AgentLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0180AgentLabel(){
if (getElement_RO0180AgentLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0180AgentLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0180AgentLabel()==null) return null;
}
RO0180AgentLabel.isDisplayed();
return RO0180AgentLabel;
}

public WebElement verifyEnabled_RO0180AgentLabel() throws Exception {
try{
RO0180AgentLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0180AgentLabel.isEnabled()) {
throw new Exception("RO0180AgentLabel is not Enabled");
}
return RO0180AgentLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0180AgentLabel(){
try{
return waitForObject(this.PAGE, "RO0180AgentLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0180AgentLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0180AgentLabel).perform();
RO0180AgentLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0180AgentList(String attributeName, String expectedValue){
if(RO0180AgentList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0180AgentList(){
if (getElement_RO0180AgentList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0180AgentList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0180AgentList()==null) return null;
}
RO0180AgentList.isDisplayed();
return RO0180AgentList;
}

public WebElement verifyEnabled_RO0180AgentList() throws Exception {
try{
RO0180AgentList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0180AgentList.isEnabled()) {
throw new Exception("RO0180AgentList is not Enabled");
}
return RO0180AgentList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0180AgentList(){
try{
return waitForObject(this.PAGE, "RO0180AgentList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0180AgentList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0180AgentList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0180AgentList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0180AgentList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0180AvailableProductAlternateIDList(String attributeName, String expectedValue){
if(RO0180AvailableProductAlternateIDList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0180AvailableProductAlternateIDList(){
if (getElement_RO0180AvailableProductAlternateIDList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0180AvailableProductAlternateIDList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0180AvailableProductAlternateIDList()==null) return null;
}
RO0180AvailableProductAlternateIDList.isDisplayed();
return RO0180AvailableProductAlternateIDList;
}

public WebElement verifyEnabled_RO0180AvailableProductAlternateIDList() throws Exception {
try{
RO0180AvailableProductAlternateIDList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0180AvailableProductAlternateIDList.isEnabled()) {
throw new Exception("RO0180AvailableProductAlternateIDList is not Enabled");
}
return RO0180AvailableProductAlternateIDList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0180AvailableProductAlternateIDList(){
try{
return waitForObject(this.PAGE, "RO0180AvailableProductAlternateIDList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0180AvailableProductAlternateIDList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0180AvailableProductAlternateIDList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0180AvailableProductAlternateIDList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0180AvailableProductAlternateIDList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0180SelectedProductAlternateIDList(String attributeName, String expectedValue){
if(RO0180SelectedProductAlternateIDList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0180SelectedProductAlternateIDList(){
if (getElement_RO0180SelectedProductAlternateIDList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0180SelectedProductAlternateIDList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0180SelectedProductAlternateIDList()==null) return null;
}
RO0180SelectedProductAlternateIDList.isDisplayed();
return RO0180SelectedProductAlternateIDList;
}

public WebElement verifyEnabled_RO0180SelectedProductAlternateIDList() throws Exception {
try{
RO0180SelectedProductAlternateIDList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0180SelectedProductAlternateIDList.isEnabled()) {
throw new Exception("RO0180SelectedProductAlternateIDList is not Enabled");
}
return RO0180SelectedProductAlternateIDList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0180SelectedProductAlternateIDList(){
try{
return waitForObject(this.PAGE, "RO0180SelectedProductAlternateIDList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0180SelectedProductAlternateIDList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0180SelectedProductAlternateIDList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0180SelectedProductAlternateIDList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0180SelectedProductAlternateIDList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0180SelecteAllProductAlternateIDButton(){
RO0180SelecteAllProductAlternateIDButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0180SelecteAllProductAlternateIDButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0180SelecteAllProductAlternateIDButton).click(RO0180SelecteAllProductAlternateIDButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0180SelecteAllProductAlternateIDButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0180SelecteAllProductAlternateIDButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0180SelecteAllProductAlternateIDButton(String attributeName, String expectedValue){
if(RO0180SelecteAllProductAlternateIDButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0180SelecteAllProductAlternateIDButton(){
if (getElement_RO0180SelecteAllProductAlternateIDButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0180SelecteAllProductAlternateIDButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0180SelecteAllProductAlternateIDButton()==null) return null;
}
RO0180SelecteAllProductAlternateIDButton.isDisplayed();
return RO0180SelecteAllProductAlternateIDButton;
}

public WebElement verifyEnabled_RO0180SelecteAllProductAlternateIDButton() throws Exception {
try{
RO0180SelecteAllProductAlternateIDButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0180SelecteAllProductAlternateIDButton.isEnabled()) {
throw new Exception("RO0180SelecteAllProductAlternateIDButton is not Enabled");
}
return RO0180SelecteAllProductAlternateIDButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0180SelecteAllProductAlternateIDButton(){
try{
return waitForObject(this.PAGE, "RO0180SelecteAllProductAlternateIDButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RO0190ReportLabel(){
RO0190ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0190ReportLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0190ReportLabel).click(RO0190ReportLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0190ReportLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0190ReportLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0190ReportLabel(){
if (getElement_RO0190ReportLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0190ReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0190ReportLabel()==null) return null;
}
RO0190ReportLabel.isDisplayed();
return RO0190ReportLabel;
}

public WebElement verifyEnabled_RO0190ReportLabel() throws Exception {
try{
RO0190ReportLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0190ReportLabel.isEnabled()) {
throw new Exception("RO0190ReportLabel is not Enabled");
}
return RO0190ReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0190ReportLabel(){
try{
return waitForObject(this.PAGE, "RO0190ReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0190ReportLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0190ReportLabel).perform();
RO0190ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0190ReportOutputPDFRadioButton(String attributeName, String expectedValue){
if(RO0190ReportOutputPDFRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0190ReportOutputPDFRadioButton(){
if (getElement_RO0190ReportOutputPDFRadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0190ReportOutputPDFRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0190ReportOutputPDFRadioButton()==null) return null;
}
RO0190ReportOutputPDFRadioButton.isDisplayed();
return RO0190ReportOutputPDFRadioButton;
}

public WebElement verifyEnabled_RO0190ReportOutputPDFRadioButton() throws Exception {
try{
RO0190ReportOutputPDFRadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0190ReportOutputPDFRadioButton.isEnabled()) {
throw new Exception("RO0190ReportOutputPDFRadioButton is not Enabled");
}
return RO0190ReportOutputPDFRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0190ReportOutputPDFRadioButton(){
try{
return waitForObject(this.PAGE, "RO0190ReportOutputPDFRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0190ReportOutputPDFRadioButton(){
if(!RO0190ReportOutputPDFRadioButton.isSelected()){
RO0190ReportOutputPDFRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0190AvailableCatalogueCategoryList(){
if (getElement_RO0190AvailableCatalogueCategoryList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0190AvailableCatalogueCategoryList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0190AvailableCatalogueCategoryList()==null) return null;
}
RO0190AvailableCatalogueCategoryList.isDisplayed();
return RO0190AvailableCatalogueCategoryList;
}

public WebElement verifyEnabled_RO0190AvailableCatalogueCategoryList() throws Exception {
try{
RO0190AvailableCatalogueCategoryList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0190AvailableCatalogueCategoryList.isEnabled()) {
throw new Exception("RO0190AvailableCatalogueCategoryList is not Enabled");
}
return RO0190AvailableCatalogueCategoryList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0190AvailableCatalogueCategoryList(){
try{
return waitForObject(this.PAGE, "RO0190AvailableCatalogueCategoryList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0190AvailableCatalogueCategoryList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0190AvailableCatalogueCategoryList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0190AvailableCatalogueCategoryList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0190AvailableCatalogueCategoryList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0190SelectedCatalogueCategoryList(String attributeName, String expectedValue){
if(RO0190SelectedCatalogueCategoryList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0190SelectedCatalogueCategoryList(){
if (getElement_RO0190SelectedCatalogueCategoryList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0190SelectedCatalogueCategoryList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0190SelectedCatalogueCategoryList()==null) return null;
}
RO0190SelectedCatalogueCategoryList.isDisplayed();
return RO0190SelectedCatalogueCategoryList;
}

public WebElement verifyEnabled_RO0190SelectedCatalogueCategoryList() throws Exception {
try{
RO0190SelectedCatalogueCategoryList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0190SelectedCatalogueCategoryList.isEnabled()) {
throw new Exception("RO0190SelectedCatalogueCategoryList is not Enabled");
}
return RO0190SelectedCatalogueCategoryList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0190SelectedCatalogueCategoryList(){
try{
return waitForObject(this.PAGE, "RO0190SelectedCatalogueCategoryList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0190SelectedCatalogueCategoryList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0190SelectedCatalogueCategoryList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0190SelectedCatalogueCategoryList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0190SelectedCatalogueCategoryList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0190SelecteAllCatalogueCategoryButton(){
RO0190SelecteAllCatalogueCategoryButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0190SelecteAllCatalogueCategoryButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0190SelecteAllCatalogueCategoryButton).click(RO0190SelecteAllCatalogueCategoryButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0190SelecteAllCatalogueCategoryButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0190SelecteAllCatalogueCategoryButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0190SelecteAllCatalogueCategoryButton(String attributeName, String expectedValue){
if(RO0190SelecteAllCatalogueCategoryButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0190SelecteAllCatalogueCategoryButton(){
if (getElement_RO0190SelecteAllCatalogueCategoryButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0190SelecteAllCatalogueCategoryButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0190SelecteAllCatalogueCategoryButton()==null) return null;
}
RO0190SelecteAllCatalogueCategoryButton.isDisplayed();
return RO0190SelecteAllCatalogueCategoryButton;
}

public WebElement verifyEnabled_RO0190SelecteAllCatalogueCategoryButton() throws Exception {
try{
RO0190SelecteAllCatalogueCategoryButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0190SelecteAllCatalogueCategoryButton.isEnabled()) {
throw new Exception("RO0190SelecteAllCatalogueCategoryButton is not Enabled");
}
return RO0190SelecteAllCatalogueCategoryButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0190SelecteAllCatalogueCategoryButton(){
try{
return waitForObject(this.PAGE, "RO0190SelecteAllCatalogueCategoryButton");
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

public WebElement verifyPresent_RO0190AvailableProductAlternateIDList(){
if (getElement_RO0190AvailableProductAlternateIDList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0190AvailableProductAlternateIDList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0190AvailableProductAlternateIDList()==null) return null;
}
RO0190AvailableProductAlternateIDList.isDisplayed();
return RO0190AvailableProductAlternateIDList;
}

public WebElement verifyEnabled_RO0190AvailableProductAlternateIDList() throws Exception {
try{
RO0190AvailableProductAlternateIDList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0190AvailableProductAlternateIDList.isEnabled()) {
throw new Exception("RO0190AvailableProductAlternateIDList is not Enabled");
}
return RO0190AvailableProductAlternateIDList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0190AvailableProductAlternateIDList(){
try{
return waitForObject(this.PAGE, "RO0190AvailableProductAlternateIDList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0190AvailableProductAlternateIDList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0190AvailableProductAlternateIDList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0190AvailableProductAlternateIDList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0190AvailableProductAlternateIDList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0190SelectedProductAlternateIDList(String attributeName, String expectedValue){
if(RO0190SelectedProductAlternateIDList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0190SelectedProductAlternateIDList(){
if (getElement_RO0190SelectedProductAlternateIDList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0190SelectedProductAlternateIDList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0190SelectedProductAlternateIDList()==null) return null;
}
RO0190SelectedProductAlternateIDList.isDisplayed();
return RO0190SelectedProductAlternateIDList;
}

public WebElement verifyEnabled_RO0190SelectedProductAlternateIDList() throws Exception {
try{
RO0190SelectedProductAlternateIDList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0190SelectedProductAlternateIDList.isEnabled()) {
throw new Exception("RO0190SelectedProductAlternateIDList is not Enabled");
}
return RO0190SelectedProductAlternateIDList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0190SelectedProductAlternateIDList(){
try{
return waitForObject(this.PAGE, "RO0190SelectedProductAlternateIDList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0190SelectedProductAlternateIDList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0190SelectedProductAlternateIDList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0190SelectedProductAlternateIDList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0190SelectedProductAlternateIDList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0190SelecteAllProductAlternateIDButton(){
RO0190SelecteAllProductAlternateIDButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0190SelecteAllProductAlternateIDButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0190SelecteAllProductAlternateIDButton).click(RO0190SelecteAllProductAlternateIDButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0190SelecteAllProductAlternateIDButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0190SelecteAllProductAlternateIDButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0190SelecteAllProductAlternateIDButton(String attributeName, String expectedValue){
if(RO0190SelecteAllProductAlternateIDButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0190SelecteAllProductAlternateIDButton(){
if (getElement_RO0190SelecteAllProductAlternateIDButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0190SelecteAllProductAlternateIDButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0190SelecteAllProductAlternateIDButton()==null) return null;
}
RO0190SelecteAllProductAlternateIDButton.isDisplayed();
return RO0190SelecteAllProductAlternateIDButton;
}

public WebElement verifyEnabled_RO0190SelecteAllProductAlternateIDButton() throws Exception {
try{
RO0190SelecteAllProductAlternateIDButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0190SelecteAllProductAlternateIDButton.isEnabled()) {
throw new Exception("RO0190SelecteAllProductAlternateIDButton is not Enabled");
}
return RO0190SelecteAllProductAlternateIDButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0190SelecteAllProductAlternateIDButton(){
try{
return waitForObject(this.PAGE, "RO0190SelecteAllProductAlternateIDButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RO0190HPTypeLabel(){
RO0190HPTypeLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0190HPTypeLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0190HPTypeLabel).click(RO0190HPTypeLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0190HPTypeLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0190HPTypeLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0190HPTypeLabel(){
if (getElement_RO0190HPTypeLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0190HPTypeLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0190HPTypeLabel()==null) return null;
}
RO0190HPTypeLabel.isDisplayed();
return RO0190HPTypeLabel;
}

public WebElement verifyEnabled_RO0190HPTypeLabel() throws Exception {
try{
RO0190HPTypeLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0190HPTypeLabel.isEnabled()) {
throw new Exception("RO0190HPTypeLabel is not Enabled");
}
return RO0190HPTypeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0190HPTypeLabel(){
try{
return waitForObject(this.PAGE, "RO0190HPTypeLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0190HPTypeLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0190HPTypeLabel).perform();
RO0190HPTypeLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0190HPTypeList(String attributeName, String expectedValue){
if(RO0190HPTypeList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0190HPTypeList(){
if (getElement_RO0190HPTypeList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0190HPTypeList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0190HPTypeList()==null) return null;
}
RO0190HPTypeList.isDisplayed();
return RO0190HPTypeList;
}

public WebElement verifyEnabled_RO0190HPTypeList() throws Exception {
try{
RO0190HPTypeList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0190HPTypeList.isEnabled()) {
throw new Exception("RO0190HPTypeList is not Enabled");
}
return RO0190HPTypeList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0190HPTypeList(){
try{
return waitForObject(this.PAGE, "RO0190HPTypeList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0190HPTypeList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0190HPTypeList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0190HPTypeList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0190HPTypeList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0190HPCodeNameLabel(){
RO0190HPCodeNameLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0190HPCodeNameLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0190HPCodeNameLabel).click(RO0190HPCodeNameLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0190HPCodeNameLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0190HPCodeNameLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0190HPCodeNameLabel(){
if (getElement_RO0190HPCodeNameLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0190HPCodeNameLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0190HPCodeNameLabel()==null) return null;
}
RO0190HPCodeNameLabel.isDisplayed();
return RO0190HPCodeNameLabel;
}

public WebElement verifyEnabled_RO0190HPCodeNameLabel() throws Exception {
try{
RO0190HPCodeNameLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0190HPCodeNameLabel.isEnabled()) {
throw new Exception("RO0190HPCodeNameLabel is not Enabled");
}
return RO0190HPCodeNameLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0190HPCodeNameLabel(){
try{
return waitForObject(this.PAGE, "RO0190HPCodeNameLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0190HPCodeNameLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0190HPCodeNameLabel).perform();
RO0190HPCodeNameLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0190HPCodeNameList(String attributeName, String expectedValue){
if(RO0190HPCodeNameList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0190HPCodeNameList(){
if (getElement_RO0190HPCodeNameList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0190HPCodeNameList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0190HPCodeNameList()==null) return null;
}
RO0190HPCodeNameList.isDisplayed();
return RO0190HPCodeNameList;
}

public WebElement verifyEnabled_RO0190HPCodeNameList() throws Exception {
try{
RO0190HPCodeNameList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0190HPCodeNameList.isEnabled()) {
throw new Exception("RO0190HPCodeNameList is not Enabled");
}
return RO0190HPCodeNameList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0190HPCodeNameList(){
try{
return waitForObject(this.PAGE, "RO0190HPCodeNameList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0190HPCodeNameList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0190HPCodeNameList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0190HPCodeNameList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0190HPCodeNameList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0200ReportLabel(){
RO0200ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0200ReportLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0200ReportLabel).click(RO0200ReportLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0200ReportLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0200ReportLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0200ReportLabel(){
if (getElement_RO0200ReportLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0200ReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0200ReportLabel()==null) return null;
}
RO0200ReportLabel.isDisplayed();
return RO0200ReportLabel;
}

public WebElement verifyEnabled_RO0200ReportLabel() throws Exception {
try{
RO0200ReportLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0200ReportLabel.isEnabled()) {
throw new Exception("RO0200ReportLabel is not Enabled");
}
return RO0200ReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0200ReportLabel(){
try{
return waitForObject(this.PAGE, "RO0200ReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0200ReportLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0200ReportLabel).perform();
RO0200ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0200ReportOutputExcelRadioButton(String attributeName, String expectedValue){
if(RO0200ReportOutputExcelRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0200ReportOutputExcelRadioButton(){
if (getElement_RO0200ReportOutputExcelRadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0200ReportOutputExcelRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0200ReportOutputExcelRadioButton()==null) return null;
}
RO0200ReportOutputExcelRadioButton.isDisplayed();
return RO0200ReportOutputExcelRadioButton;
}

public WebElement verifyEnabled_RO0200ReportOutputExcelRadioButton() throws Exception {
try{
RO0200ReportOutputExcelRadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0200ReportOutputExcelRadioButton.isEnabled()) {
throw new Exception("RO0200ReportOutputExcelRadioButton is not Enabled");
}
return RO0200ReportOutputExcelRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0200ReportOutputExcelRadioButton(){
try{
return waitForObject(this.PAGE, "RO0200ReportOutputExcelRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0200ReportOutputExcelRadioButton(){
if(!RO0200ReportOutputExcelRadioButton.isSelected()){
RO0200ReportOutputExcelRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0200ReportOutputExcelRadioButton(){
return RO0200ReportOutputExcelRadioButton.isSelected();
}

public boolean verifyAttribute_RO0200ReportOutputExcelDataOnlyRadioButton(String attributeName, String expectedValue){
if(RO0200ReportOutputExcelDataOnlyRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0200ReportOutputExcelDataOnlyRadioButton(){
if (getElement_RO0200ReportOutputExcelDataOnlyRadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0200ReportOutputExcelDataOnlyRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0200ReportOutputExcelDataOnlyRadioButton()==null) return null;
}
RO0200ReportOutputExcelDataOnlyRadioButton.isDisplayed();
return RO0200ReportOutputExcelDataOnlyRadioButton;
}

public WebElement verifyEnabled_RO0200ReportOutputExcelDataOnlyRadioButton() throws Exception {
try{
RO0200ReportOutputExcelDataOnlyRadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0200ReportOutputExcelDataOnlyRadioButton.isEnabled()) {
throw new Exception("RO0200ReportOutputExcelDataOnlyRadioButton is not Enabled");
}
return RO0200ReportOutputExcelDataOnlyRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0200ReportOutputExcelDataOnlyRadioButton(){
try{
return waitForObject(this.PAGE, "RO0200ReportOutputExcelDataOnlyRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0200ReportOutputExcelDataOnlyRadioButton(){
if(!RO0200ReportOutputExcelDataOnlyRadioButton.isSelected()){
RO0200ReportOutputExcelDataOnlyRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0200ReportOutputExcelDataOnlyRadioButton(){
return RO0200ReportOutputExcelDataOnlyRadioButton.isSelected();
}

public void click_RO0200ReplenishmentSourceLabel(){
RO0200ReplenishmentSourceLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0200ReplenishmentSourceLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0200ReplenishmentSourceLabel).click(RO0200ReplenishmentSourceLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0200ReplenishmentSourceLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0200ReplenishmentSourceLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0200ReplenishmentSourceLabel(){
if (getElement_RO0200ReplenishmentSourceLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0200ReplenishmentSourceLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0200ReplenishmentSourceLabel()==null) return null;
}
RO0200ReplenishmentSourceLabel.isDisplayed();
return RO0200ReplenishmentSourceLabel;
}

public WebElement verifyEnabled_RO0200ReplenishmentSourceLabel() throws Exception {
try{
RO0200ReplenishmentSourceLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0200ReplenishmentSourceLabel.isEnabled()) {
throw new Exception("RO0200ReplenishmentSourceLabel is not Enabled");
}
return RO0200ReplenishmentSourceLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0200ReplenishmentSourceLabel(){
try{
return waitForObject(this.PAGE, "RO0200ReplenishmentSourceLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0200ReplenishmentSourceLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0200ReplenishmentSourceLabel).perform();
RO0200ReplenishmentSourceLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0200ReplenishmentSourceList(String attributeName, String expectedValue){
if(RO0200ReplenishmentSourceList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0200ReplenishmentSourceList(){
if (getElement_RO0200ReplenishmentSourceList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0200ReplenishmentSourceList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0200ReplenishmentSourceList()==null) return null;
}
RO0200ReplenishmentSourceList.isDisplayed();
return RO0200ReplenishmentSourceList;
}

public WebElement verifyEnabled_RO0200ReplenishmentSourceList() throws Exception {
try{
RO0200ReplenishmentSourceList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0200ReplenishmentSourceList.isEnabled()) {
throw new Exception("RO0200ReplenishmentSourceList is not Enabled");
}
return RO0200ReplenishmentSourceList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0200ReplenishmentSourceList(){
try{
return waitForObject(this.PAGE, "RO0200ReplenishmentSourceList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0200ReplenishmentSourceList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0200ReplenishmentSourceList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0200ReplenishmentSourceList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0200ReplenishmentSourceList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0200OSStatusLabel(){
RO0200OSStatusLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0200OSStatusLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0200OSStatusLabel).click(RO0200OSStatusLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0200OSStatusLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0200OSStatusLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0200OSStatusLabel(){
if (getElement_RO0200OSStatusLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0200OSStatusLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0200OSStatusLabel()==null) return null;
}
RO0200OSStatusLabel.isDisplayed();
return RO0200OSStatusLabel;
}

public WebElement verifyEnabled_RO0200OSStatusLabel() throws Exception {
try{
RO0200OSStatusLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0200OSStatusLabel.isEnabled()) {
throw new Exception("RO0200OSStatusLabel is not Enabled");
}
return RO0200OSStatusLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0200OSStatusLabel(){
try{
return waitForObject(this.PAGE, "RO0200OSStatusLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0200OSStatusLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0200OSStatusLabel).perform();
RO0200OSStatusLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0200OSStatusList(String attributeName, String expectedValue){
if(RO0200OSStatusList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0200OSStatusList(){
if (getElement_RO0200OSStatusList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0200OSStatusList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0200OSStatusList()==null) return null;
}
RO0200OSStatusList.isDisplayed();
return RO0200OSStatusList;
}

public WebElement verifyEnabled_RO0200OSStatusList() throws Exception {
try{
RO0200OSStatusList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0200OSStatusList.isEnabled()) {
throw new Exception("RO0200OSStatusList is not Enabled");
}
return RO0200OSStatusList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0200OSStatusList(){
try{
return waitForObject(this.PAGE, "RO0200OSStatusList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0200OSStatusList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0200OSStatusList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0200OSStatusList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0200OSStatusList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0200AvailableOSList(String attributeName, String expectedValue){
if(RO0200AvailableOSList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0200AvailableOSList(){
if (getElement_RO0200AvailableOSList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0200AvailableOSList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0200AvailableOSList()==null) return null;
}
RO0200AvailableOSList.isDisplayed();
return RO0200AvailableOSList;
}

public WebElement verifyEnabled_RO0200AvailableOSList() throws Exception {
try{
RO0200AvailableOSList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0200AvailableOSList.isEnabled()) {
throw new Exception("RO0200AvailableOSList is not Enabled");
}
return RO0200AvailableOSList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0200AvailableOSList(){
try{
return waitForObject(this.PAGE, "RO0200AvailableOSList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0200AvailableOSList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0200AvailableOSList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0200AvailableOSList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0200AvailableOSList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0200SelectedOSList(String attributeName, String expectedValue){
if(RO0200SelectedOSList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0200SelectedOSList(){
if (getElement_RO0200SelectedOSList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0200SelectedOSList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0200SelectedOSList()==null) return null;
}
RO0200SelectedOSList.isDisplayed();
return RO0200SelectedOSList;
}

public WebElement verifyEnabled_RO0200SelectedOSList() throws Exception {
try{
RO0200SelectedOSList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0200SelectedOSList.isEnabled()) {
throw new Exception("RO0200SelectedOSList is not Enabled");
}
return RO0200SelectedOSList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0200SelectedOSList(){
try{
return waitForObject(this.PAGE, "RO0200SelectedOSList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0200SelectedOSList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0200SelectedOSList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0200SelectedOSList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0200SelectedOSList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0200SelecteAllOSButton(){
RO0200SelecteAllOSButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0200SelecteAllOSButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0200SelecteAllOSButton).click(RO0200SelecteAllOSButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0200SelecteAllOSButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0200SelecteAllOSButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0200SelecteAllOSButton(String attributeName, String expectedValue){
if(RO0200SelecteAllOSButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0200SelecteAllOSButton(){
if (getElement_RO0200SelecteAllOSButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0200SelecteAllOSButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0200SelecteAllOSButton()==null) return null;
}
RO0200SelecteAllOSButton.isDisplayed();
return RO0200SelecteAllOSButton;
}

public WebElement verifyEnabled_RO0200SelecteAllOSButton() throws Exception {
try{
RO0200SelecteAllOSButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0200SelecteAllOSButton.isEnabled()) {
throw new Exception("RO0200SelecteAllOSButton is not Enabled");
}
return RO0200SelecteAllOSButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0200SelecteAllOSButton(){
try{
return waitForObject(this.PAGE, "RO0200SelecteAllOSButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}
public void ValidatePage(WebDriver driver, ExtentTest test) throws Exception {
String action = "";
try {
action = "INV_ReportFilterPg [ReportRO0010Label]";
if (verifyPresent_ReportRO0010Label() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0010ReportOutputRadioButton]";
if (verifyPresent_RO0010ReportOutputRadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0010HPCLabel]";
if (verifyPresent_RO0010HPCLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0010HPCList]";
if (verifyPresent_RO0010HPCList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0010HPLTypeLabel]";
if (verifyPresent_RO0010HPLTypeLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0010HPLTypeList]";
if (verifyPresent_RO0010HPLTypeList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0010AvailableLotStatusList]";
if (verifyPresent_RO0010AvailableLotStatusList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0010SlectAllLotStatusButton]";
if (verifyPresent_RO0010SlectAllLotStatusButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0010SelectedLotStatusList]";
if (verifyPresent_RO0010SelectedLotStatusList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0010ProductAltIDLabel]";
if (verifyPresent_RO0010ProductAltIDLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0010ProductAltIDList]";
if (verifyPresent_RO0010ProductAltIDList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0010MonthsToExpiryLabel]";
if (verifyPresent_RO0010MonthsToExpiryLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0010MonthsToExpiryList]";
if (verifyPresent_RO0010MonthsToExpiryList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [GenerateReportNowButton]";
if (verifyPresent_GenerateReportNowButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [ScheduleReportButton]";
if (verifyPresent_ScheduleReportButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [ResetButton]";
if (verifyPresent_ResetButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [ReturnButton]";
if (verifyPresent_ReturnButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0020ReportLabel]";
if (verifyPresent_RO0020ReportLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0020ReportOutputRadioButton]";
if (verifyPresent_RO0020ReportOutputRadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0020DrillDownOrderDetailsLabel]";
if (verifyPresent_RO0020DrillDownOrderDetailsLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0020DrillDownOrderDetailsList]";
if (verifyPresent_RO0020DrillDownOrderDetailsList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0030ReportLabel]";
if (verifyPresent_RO0030ReportLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0030ReportOutputExcelRadioButton]";
if (verifyPresent_RO0030ReportOutputExcelRadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0030ReportOutputExcelDataOnlyRadioButton]";
if (verifyPresent_RO0030ReportOutputExcelDataOnlyRadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0030StartDateTextBox]";
if (verifyPresent_RO0030StartDateTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0030EndDateTextBox]";
if (verifyPresent_RO0030EndDateTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0030HPLabel]";
if (verifyPresent_RO0030HPLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0030HPList]";
if (verifyPresent_RO0030HPList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0030AvailableCICategoryList]";
if (verifyPresent_RO0030AvailableCICategoryList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0030SelectedCICategoryList]";
if (verifyPresent_RO0030SelectedCICategoryList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0030SelecteAllCICategoryButton]";
if (verifyPresent_RO0030SelecteAllCICategoryButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0030AvailableProductAlternateIDList]";
if (verifyPresent_RO0030AvailableProductAlternateIDList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0030SelectedProductAlternateIDList]";
if (verifyPresent_RO0030SelectedProductAlternateIDList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0030SelecteAllProductAlternateIDButton]";
if (verifyPresent_RO0030SelecteAllProductAlternateIDButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0040ReportLabel]";
if (verifyPresent_RO0040ReportLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0040ReportOutputPDFRadioButton]";
if (verifyPresent_RO0040ReportOutputPDFRadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0040AvailableCIList]";
if (verifyPresent_RO0040AvailableCIList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0040SelectedCIList]";
if (verifyPresent_RO0040SelectedCIList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0040SelecteAllCIButton]";
if (verifyPresent_RO0040SelecteAllCIButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0040DrillDownOrderDetailsLabel]";
if (verifyPresent_RO0040DrillDownOrderDetailsLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0040DrillDownOrderDetailsList]";
if (verifyPresent_RO0040DrillDownOrderDetailsList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0040HPLabel]";
if (verifyPresent_RO0040HPLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0040HPList]";
if (verifyPresent_RO0040HPList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0040ReplenishmentSourceLabel]";
if (verifyPresent_RO0040ReplenishmentSourceLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0040ReplenishmentSourceList]";
if (verifyPresent_RO0040ReplenishmentSourceList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0050ReportLabel]";
if (verifyPresent_RO0050ReportLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0050ReportOutputPDFRadioButton]";
if (verifyPresent_RO0050ReportOutputPDFRadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0050AvailableCIList]";
if (verifyPresent_RO0050AvailableCIList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0050SelectedCIList]";
if (verifyPresent_RO0050SelectedCIList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0050SelecteAllCIButton]";
if (verifyPresent_RO0050SelecteAllCIButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0060ReportLabel]";
if (verifyPresent_RO0060ReportLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0060ReportOutputPDFRadioButton]";
if (verifyPresent_RO0060ReportOutputPDFRadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0060AvailableSDLList]";
if (verifyPresent_RO0060AvailableSDLList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0060SelectedSDLList]";
if (verifyPresent_RO0060SelectedSDLList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0060SelecteAllSDLButton]";
if (verifyPresent_RO0060SelecteAllSDLButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0060AvailableHPList]";
if (verifyPresent_RO0060AvailableHPList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0060SelectedHPList]";
if (verifyPresent_RO0060SelectedHPList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0060SelecteAllHPButton]";
if (verifyPresent_RO0060SelecteAllHPButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0060RunByLabel]";
if (verifyPresent_RO0060RunByLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0060RunByList]";
if (verifyPresent_RO0060RunByList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0070ReportLabel]";
if (verifyPresent_RO0070ReportLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0070ReportOutputPDFRadioButton]";
if (verifyPresent_RO0070ReportOutputPDFRadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0070ReturnToHPLabel]";
if (verifyPresent_RO0070ReturnToHPLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0070ReturnToHPList]";
if (verifyPresent_RO0070ReturnToHPList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0070AvailableDeliveryZonesList]";
if (verifyPresent_RO0070AvailableDeliveryZonesList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0070SelectedDeliveryZonesList]";
if (verifyPresent_RO0070SelectedDeliveryZonesList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0070SelecteAllDeliveryZonesButton]";
if (verifyPresent_RO0070SelecteAllDeliveryZonesButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0090ReportLabel]";
if (verifyPresent_RO0090ReportLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0090ReportOutputExcelRadioButton]";
if (verifyPresent_RO0090ReportOutputExcelRadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0090ReportOutputExcelDataOnlyRadioButton]";
if (verifyPresent_RO0090ReportOutputExcelDataOnlyRadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0090GroupByLabel]";
if (verifyPresent_RO0090GroupByLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0090GroupByList]";
if (verifyPresent_RO0090GroupByList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0090ReplenishmentSourceLabel]";
if (verifyPresent_RO0090ReplenishmentSourceLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0090ReplenishmentSourceList]";
if (verifyPresent_RO0090ReplenishmentSourceList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0100ReportLabel]";
if (verifyPresent_RO0100ReportLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0100ReportOutputExcelRadioButton]";
if (verifyPresent_RO0100ReportOutputExcelRadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0100ReportOutputExcelDataOnlyRadioButton]";
if (verifyPresent_RO0100ReportOutputExcelDataOnlyRadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0100AvailableCIList]";
if (verifyPresent_RO0100AvailableCIList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0100SelectedCIList]";
if (verifyPresent_RO0100SelectedCIList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0100SelecteAllCIButton]";
if (verifyPresent_RO0100SelecteAllCIButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0120ReportLabel]";
if (verifyPresent_RO0120ReportLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0120ReportOutputExcelRadioButton]";
if (verifyPresent_RO0120ReportOutputExcelRadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0120ReportOutputExcelDataOnlyRadioButton]";
if (verifyPresent_RO0120ReportOutputExcelDataOnlyRadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0120AvailableCIList]";
if (verifyPresent_RO0120AvailableCIList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0120SelectedCIList]";
if (verifyPresent_RO0120SelectedCIList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0120SelecteAllCIButton]";
if (verifyPresent_RO0120SelecteAllCIButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0120HPCodeLabel]";
if (verifyPresent_RO0120HPCodeLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0120HPCodeList]";
if (verifyPresent_RO0120HPCodeList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0120NumberofMonthsLabel]";
if (verifyPresent_RO0120NumberofMonthsLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0120NumberofMonthsList]";
if (verifyPresent_RO0120NumberofMonthsList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0150ReportLabel]";
if (verifyPresent_RO0150ReportLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0150ReportOutputPDFRadioButton]";
if (verifyPresent_RO0150ReportOutputPDFRadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0150ReqTypeLabel]";
if (verifyPresent_RO0150ReqTypeLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0150ReqTypeList]";
if (verifyPresent_RO0150ReqTypeList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0150AvailableDeliveryZoneList]";
if (verifyPresent_RO0150AvailableDeliveryZoneList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0150SelectedDeliveryZoneList]";
if (verifyPresent_RO0150SelectedDeliveryZoneList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0150SelecteAllDeliveryZoneButton]";
if (verifyPresent_RO0150SelecteAllDeliveryZoneButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0150AvailableReqIDList]";
if (verifyPresent_RO0150AvailableReqIDList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0150SelectedReqIDList]";
if (verifyPresent_RO0150SelectedReqIDList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0150SelecteAllReqIDButton]";
if (verifyPresent_RO0150SelecteAllReqIDButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0150OriginalRePrintLabel]";
if (verifyPresent_RO0150OriginalRePrintLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0150OriginalRePrintList]";
if (verifyPresent_RO0150OriginalRePrintList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0150ReqTypeFO2Label]";
if (verifyPresent_RO0150ReqTypeFO2Label() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0150ReqTypeFO2List]";
if (verifyPresent_RO0150ReqTypeFO2List() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0150ReqIDTextBox]";
if (verifyPresent_RO0150ReqIDTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0155ReportLabel]";
if (verifyPresent_RO0155ReportLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0155ReportOutputPDFRadioButton]";
if (verifyPresent_RO0155ReportOutputPDFRadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0158ReportLabel]";
if (verifyPresent_RO0158ReportLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0158ReportOutputExcelRadioButton]";
if (verifyPresent_RO0158ReportOutputExcelRadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0158ReportOutputExcelDataOnlyRadioButton]";
if (verifyPresent_RO0158ReportOutputExcelDataOnlyRadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0158DrilldownLevelLabel]";
if (verifyPresent_RO0158DrilldownLevelLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0158DrilldownLevelList]";
if (verifyPresent_RO0158DrilldownLevelList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0158ReturnToHPLabel]";
if (verifyPresent_RO0158ReturnToHPLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0158ReturnToHPList]";
if (verifyPresent_RO0158ReturnToHPList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0158StartDateTextBox]";
if (verifyPresent_RO0158StartDateTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0158EndDateTextBox]";
if (verifyPresent_RO0158EndDateTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0158ReturnTypeLabel]";
if (verifyPresent_RO0158ReturnTypeLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0158ReturnTypeList]";
if (verifyPresent_RO0158ReturnTypeList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0158AvailableReturnStatusList]";
if (verifyPresent_RO0158AvailableReturnStatusList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0158SelectedReturnStatusList]";
if (verifyPresent_RO0158SelectedReturnStatusList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0158SelecteAllReturnStatusButton]";
if (verifyPresent_RO0158SelecteAllReturnStatusButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0158AvailableCatalogueCategoryList]";
if (verifyPresent_RO0158AvailableCatalogueCategoryList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0158SelectedCatalogueCategoryList]";
if (verifyPresent_RO0158SelectedCatalogueCategoryList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0158SelecteAllCatalogueCategoryButton]";
if (verifyPresent_RO0158SelecteAllCatalogueCategoryButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0158AvailableAlternateIDList]";
if (verifyPresent_RO0158AvailableAlternateIDList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0158SelectedAlternateIDList]";
if (verifyPresent_RO0158SelectedAlternateIDList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0158SelecteAllAlternateIDButton]";
if (verifyPresent_RO0158SelecteAllAlternateIDButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0160ReportLabel]";
if (verifyPresent_RO0160ReportLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0160ReportOutputPDFRadioButton]";
if (verifyPresent_RO0160ReportOutputPDFRadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0160ReqTypeLabel]";
if (verifyPresent_RO0160ReqTypeLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0160ReqTypeList]";
if (verifyPresent_RO0160ReqTypeList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0160ReqStatusLabel]";
if (verifyPresent_RO0160ReqStatusLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0160ReqStatusList]";
if (verifyPresent_RO0160ReqStatusList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0160AvailableReqIDList]";
if (verifyPresent_RO0160AvailableReqIDList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0160SelectedReqIDList]";
if (verifyPresent_RO0160SelectedReqIDList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0160SelecteAllReqIDButton]";
if (verifyPresent_RO0160SelecteAllReqIDButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0160NumberOfLabelsTextBox]";
if (verifyPresent_RO0160NumberOfLabelsTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0180ReportLabel]";
if (verifyPresent_RO0180ReportLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0180ReportOutputExcelRadioButton]";
if (verifyPresent_RO0180ReportOutputExcelRadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0180ReportOutputExcelDataOnlyRadioButton]";
if (verifyPresent_RO0180ReportOutputExcelDataOnlyRadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0180StartLabel]";
if (verifyPresent_RO0180StartLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0180StartList]";
if (verifyPresent_RO0180StartList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0180EndLabel]";
if (verifyPresent_RO0180EndLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0180EndList]";
if (verifyPresent_RO0180EndList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0180ReportUOMLabel]";
if (verifyPresent_RO0180ReportUOMLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0180ReportUOMList]";
if (verifyPresent_RO0180ReportUOMList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0180CatalogueCategoryLabel]";
if (verifyPresent_RO0180CatalogueCategoryLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0180CatalogueCategoryList]";
if (verifyPresent_RO0180CatalogueCategoryList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0180AgentLabel]";
if (verifyPresent_RO0180AgentLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0180AgentList]";
if (verifyPresent_RO0180AgentList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0180AvailableProductAlternateIDList]";
if (verifyPresent_RO0180AvailableProductAlternateIDList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0180SelectedProductAlternateIDList]";
if (verifyPresent_RO0180SelectedProductAlternateIDList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0180SelecteAllProductAlternateIDButton]";
if (verifyPresent_RO0180SelecteAllProductAlternateIDButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0190ReportLabel]";
if (verifyPresent_RO0190ReportLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0190ReportOutputPDFRadioButton]";
if (verifyPresent_RO0190ReportOutputPDFRadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0190AvailableCatalogueCategoryList]";
if (verifyPresent_RO0190AvailableCatalogueCategoryList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0190SelectedCatalogueCategoryList]";
if (verifyPresent_RO0190SelectedCatalogueCategoryList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0190SelecteAllCatalogueCategoryButton]";
if (verifyPresent_RO0190SelecteAllCatalogueCategoryButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0190AvailableProductAlternateIDList]";
if (verifyPresent_RO0190AvailableProductAlternateIDList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0190SelectedProductAlternateIDList]";
if (verifyPresent_RO0190SelectedProductAlternateIDList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0190SelecteAllProductAlternateIDButton]";
if (verifyPresent_RO0190SelecteAllProductAlternateIDButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0190HPTypeLabel]";
if (verifyPresent_RO0190HPTypeLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0190HPTypeList]";
if (verifyPresent_RO0190HPTypeList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0190HPCodeNameLabel]";
if (verifyPresent_RO0190HPCodeNameLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0190HPCodeNameList]";
if (verifyPresent_RO0190HPCodeNameList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0200ReportLabel]";
if (verifyPresent_RO0200ReportLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0200ReportOutputExcelRadioButton]";
if (verifyPresent_RO0200ReportOutputExcelRadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0200ReportOutputExcelDataOnlyRadioButton]";
if (verifyPresent_RO0200ReportOutputExcelDataOnlyRadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0200ReplenishmentSourceLabel]";
if (verifyPresent_RO0200ReplenishmentSourceLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0200ReplenishmentSourceList]";
if (verifyPresent_RO0200ReplenishmentSourceList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0200OSStatusLabel]";
if (verifyPresent_RO0200OSStatusLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0200OSStatusList]";
if (verifyPresent_RO0200OSStatusList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0200AvailableOSList]";
if (verifyPresent_RO0200AvailableOSList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0200SelectedOSList]";
if (verifyPresent_RO0200SelectedOSList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0200SelecteAllOSButton]";
if (verifyPresent_RO0200SelecteAllOSButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
