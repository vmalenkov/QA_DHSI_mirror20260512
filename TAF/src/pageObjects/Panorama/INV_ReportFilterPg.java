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

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0210ReportLabel")
private WebElement RO0210ReportLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0210ReportOutputPDFRadioButton")
private WebElement RO0210ReportOutputPDFRadioButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0210ReportOutputExcelRadioButton")
private WebElement RO0210ReportOutputExcelRadioButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0210ReportOutputExcelDataOnlyRadioButton")
private WebElement RO0210ReportOutputExcelDataOnlyRadioButton;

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

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0290SelecteAllHPTypesButton")
private WebElement RO0290SelecteAllHPTypesButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0290AvailableProductAlternateIDList")
private WebElement RO0290AvailableProductAlternateIDList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0290SelectedProductAlternateIDList")
private WebElement RO0290SelectedProductAlternateIDList;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0290SelecteAllProductAlternateIDButton")
private WebElement RO0290SelecteAllProductAlternateIDButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0295ReportLabel")
private WebElement RO0295ReportLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0295ReportOutputPDFRadioButton")
private WebElement RO0295ReportOutputPDFRadioButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0295ReportOutputExcelRadioButton")
private WebElement RO0295ReportOutputExcelRadioButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0295ReportOutputExcelDataOnlyRadioButton")
private WebElement RO0295ReportOutputExcelDataOnlyRadioButton;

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

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0300ReportOutputExcelDataOnlyRadioButton")
private WebElement RO0300ReportOutputExcelDataOnlyRadioButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0300MassReqIDTextBox")
private WebElement RO0300MassReqIDTextBox;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0315ReportLabel")
private WebElement RO0315ReportLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0315ReportOutputExcelRadioButton")
private WebElement RO0315ReportOutputExcelRadioButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0315ReportOutputExcelDataOnlyRadioButton")
private WebElement RO0315ReportOutputExcelDataOnlyRadioButton;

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

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0350ReportOutputExcelDataOnlyRadioButton")
private WebElement RO0350ReportOutputExcelDataOnlyRadioButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0350StartDateTextBox")
private WebElement RO0350StartDateTextBox;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0350EndDateTextBox")
private WebElement RO0350EndDateTextBox;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0365ReportLabel")
private WebElement RO0365ReportLabel;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0365ReportOutputExcelRadioButton")
private WebElement RO0365ReportOutputExcelRadioButton;

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0365ReportOutputExcelDataOnlyRadioButton")
private WebElement RO0365ReportOutputExcelDataOnlyRadioButton;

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

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0390ReportOutputExcelDataOnlyRadioButton")
private WebElement RO0390ReportOutputExcelDataOnlyRadioButton;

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

@SearchWith (inPage = INV_ReportFilterPg.PAGE, locatorsFile = ObjectRepositoryJSON, name = "RO0430ReportOutputExcelDataOnlyRadioButton")
private WebElement RO0430ReportOutputExcelDataOnlyRadioButton;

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

public void click_RO0210ReportLabel(){
RO0210ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0210ReportLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0210ReportLabel).click(RO0210ReportLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0210ReportLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0210ReportLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0210ReportLabel(){
if (getElement_RO0210ReportLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0210ReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0210ReportLabel()==null) return null;
}
RO0210ReportLabel.isDisplayed();
return RO0210ReportLabel;
}

public WebElement verifyEnabled_RO0210ReportLabel() throws Exception {
try{
RO0210ReportLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0210ReportLabel.isEnabled()) {
throw new Exception("RO0210ReportLabel is not Enabled");
}
return RO0210ReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0210ReportLabel(){
try{
return waitForObject(this.PAGE, "RO0210ReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0210ReportLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0210ReportLabel).perform();
RO0210ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0210ReportOutputPDFRadioButton(String attributeName, String expectedValue){
if(RO0210ReportOutputPDFRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0210ReportOutputPDFRadioButton(){
if (getElement_RO0210ReportOutputPDFRadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0210ReportOutputPDFRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0210ReportOutputPDFRadioButton()==null) return null;
}
RO0210ReportOutputPDFRadioButton.isDisplayed();
return RO0210ReportOutputPDFRadioButton;
}

public WebElement verifyEnabled_RO0210ReportOutputPDFRadioButton() throws Exception {
try{
RO0210ReportOutputPDFRadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0210ReportOutputPDFRadioButton.isEnabled()) {
throw new Exception("RO0210ReportOutputPDFRadioButton is not Enabled");
}
return RO0210ReportOutputPDFRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0210ReportOutputPDFRadioButton(){
try{
return waitForObject(this.PAGE, "RO0210ReportOutputPDFRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0210ReportOutputPDFRadioButton(){
if(!RO0210ReportOutputPDFRadioButton.isSelected()){
RO0210ReportOutputPDFRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0210ReportOutputExcelRadioButton(){
if (getElement_RO0210ReportOutputExcelRadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0210ReportOutputExcelRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0210ReportOutputExcelRadioButton()==null) return null;
}
RO0210ReportOutputExcelRadioButton.isDisplayed();
return RO0210ReportOutputExcelRadioButton;
}

public WebElement verifyEnabled_RO0210ReportOutputExcelRadioButton() throws Exception {
try{
RO0210ReportOutputExcelRadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0210ReportOutputExcelRadioButton.isEnabled()) {
throw new Exception("RO0210ReportOutputExcelRadioButton is not Enabled");
}
return RO0210ReportOutputExcelRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0210ReportOutputExcelRadioButton(){
try{
return waitForObject(this.PAGE, "RO0210ReportOutputExcelRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0210ReportOutputExcelRadioButton(){
if(!RO0210ReportOutputExcelRadioButton.isSelected()){
RO0210ReportOutputExcelRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0210ReportOutputExcelRadioButton(){
return RO0210ReportOutputExcelRadioButton.isSelected();
}

public boolean verifyAttribute_RO0210ReportOutputExcelDataOnlyRadioButton(String attributeName, String expectedValue){
if(RO0210ReportOutputExcelDataOnlyRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0210ReportOutputExcelDataOnlyRadioButton(){
if (getElement_RO0210ReportOutputExcelDataOnlyRadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0210ReportOutputExcelDataOnlyRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0210ReportOutputExcelDataOnlyRadioButton()==null) return null;
}
RO0210ReportOutputExcelDataOnlyRadioButton.isDisplayed();
return RO0210ReportOutputExcelDataOnlyRadioButton;
}

public WebElement verifyEnabled_RO0210ReportOutputExcelDataOnlyRadioButton() throws Exception {
try{
RO0210ReportOutputExcelDataOnlyRadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0210ReportOutputExcelDataOnlyRadioButton.isEnabled()) {
throw new Exception("RO0210ReportOutputExcelDataOnlyRadioButton is not Enabled");
}
return RO0210ReportOutputExcelDataOnlyRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0210ReportOutputExcelDataOnlyRadioButton(){
try{
return waitForObject(this.PAGE, "RO0210ReportOutputExcelDataOnlyRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0210ReportOutputExcelDataOnlyRadioButton(){
if(!RO0210ReportOutputExcelDataOnlyRadioButton.isSelected()){
RO0210ReportOutputExcelDataOnlyRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0210ReportOutputExcelDataOnlyRadioButton(){
return RO0210ReportOutputExcelDataOnlyRadioButton.isSelected();
}

public void click_RO0210CatalogueCategoryLabel(){
RO0210CatalogueCategoryLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0210CatalogueCategoryLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0210CatalogueCategoryLabel).click(RO0210CatalogueCategoryLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0210CatalogueCategoryLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0210CatalogueCategoryLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0210CatalogueCategoryLabel(){
if (getElement_RO0210CatalogueCategoryLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0210CatalogueCategoryLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0210CatalogueCategoryLabel()==null) return null;
}
RO0210CatalogueCategoryLabel.isDisplayed();
return RO0210CatalogueCategoryLabel;
}

public WebElement verifyEnabled_RO0210CatalogueCategoryLabel() throws Exception {
try{
RO0210CatalogueCategoryLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0210CatalogueCategoryLabel.isEnabled()) {
throw new Exception("RO0210CatalogueCategoryLabel is not Enabled");
}
return RO0210CatalogueCategoryLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0210CatalogueCategoryLabel(){
try{
return waitForObject(this.PAGE, "RO0210CatalogueCategoryLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0210CatalogueCategoryLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0210CatalogueCategoryLabel).perform();
RO0210CatalogueCategoryLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0210CatalogueCategoryList(String attributeName, String expectedValue){
if(RO0210CatalogueCategoryList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0210CatalogueCategoryList(){
if (getElement_RO0210CatalogueCategoryList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0210CatalogueCategoryList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0210CatalogueCategoryList()==null) return null;
}
RO0210CatalogueCategoryList.isDisplayed();
return RO0210CatalogueCategoryList;
}

public WebElement verifyEnabled_RO0210CatalogueCategoryList() throws Exception {
try{
RO0210CatalogueCategoryList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0210CatalogueCategoryList.isEnabled()) {
throw new Exception("RO0210CatalogueCategoryList is not Enabled");
}
return RO0210CatalogueCategoryList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0210CatalogueCategoryList(){
try{
return waitForObject(this.PAGE, "RO0210CatalogueCategoryList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0210CatalogueCategoryList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0210CatalogueCategoryList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0210CatalogueCategoryList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0210CatalogueCategoryList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0210ProductAlternateIDLabel(){
RO0210ProductAlternateIDLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0210ProductAlternateIDLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0210ProductAlternateIDLabel).click(RO0210ProductAlternateIDLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0210ProductAlternateIDLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0210ProductAlternateIDLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0210ProductAlternateIDLabel(){
if (getElement_RO0210ProductAlternateIDLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0210ProductAlternateIDLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0210ProductAlternateIDLabel()==null) return null;
}
RO0210ProductAlternateIDLabel.isDisplayed();
return RO0210ProductAlternateIDLabel;
}

public WebElement verifyEnabled_RO0210ProductAlternateIDLabel() throws Exception {
try{
RO0210ProductAlternateIDLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0210ProductAlternateIDLabel.isEnabled()) {
throw new Exception("RO0210ProductAlternateIDLabel is not Enabled");
}
return RO0210ProductAlternateIDLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0210ProductAlternateIDLabel(){
try{
return waitForObject(this.PAGE, "RO0210ProductAlternateIDLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0210ProductAlternateIDLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0210ProductAlternateIDLabel).perform();
RO0210ProductAlternateIDLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0210ProductAlternateIDList(String attributeName, String expectedValue){
if(RO0210ProductAlternateIDList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0210ProductAlternateIDList(){
if (getElement_RO0210ProductAlternateIDList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0210ProductAlternateIDList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0210ProductAlternateIDList()==null) return null;
}
RO0210ProductAlternateIDList.isDisplayed();
return RO0210ProductAlternateIDList;
}

public WebElement verifyEnabled_RO0210ProductAlternateIDList() throws Exception {
try{
RO0210ProductAlternateIDList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0210ProductAlternateIDList.isEnabled()) {
throw new Exception("RO0210ProductAlternateIDList is not Enabled");
}
return RO0210ProductAlternateIDList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0210ProductAlternateIDList(){
try{
return waitForObject(this.PAGE, "RO0210ProductAlternateIDList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0210ProductAlternateIDList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0210ProductAlternateIDList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0210ProductAlternateIDList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0210ProductAlternateIDList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0210RecallLotNumberLabel(){
RO0210RecallLotNumberLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0210RecallLotNumberLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0210RecallLotNumberLabel).click(RO0210RecallLotNumberLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0210RecallLotNumberLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0210RecallLotNumberLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0210RecallLotNumberLabel(){
if (getElement_RO0210RecallLotNumberLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0210RecallLotNumberLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0210RecallLotNumberLabel()==null) return null;
}
RO0210RecallLotNumberLabel.isDisplayed();
return RO0210RecallLotNumberLabel;
}

public WebElement verifyEnabled_RO0210RecallLotNumberLabel() throws Exception {
try{
RO0210RecallLotNumberLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0210RecallLotNumberLabel.isEnabled()) {
throw new Exception("RO0210RecallLotNumberLabel is not Enabled");
}
return RO0210RecallLotNumberLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0210RecallLotNumberLabel(){
try{
return waitForObject(this.PAGE, "RO0210RecallLotNumberLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0210RecallLotNumberLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0210RecallLotNumberLabel).perform();
RO0210RecallLotNumberLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0210RecallLotNumberList(String attributeName, String expectedValue){
if(RO0210RecallLotNumberList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0210RecallLotNumberList(){
if (getElement_RO0210RecallLotNumberList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0210RecallLotNumberList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0210RecallLotNumberList()==null) return null;
}
RO0210RecallLotNumberList.isDisplayed();
return RO0210RecallLotNumberList;
}

public WebElement verifyEnabled_RO0210RecallLotNumberList() throws Exception {
try{
RO0210RecallLotNumberList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0210RecallLotNumberList.isEnabled()) {
throw new Exception("RO0210RecallLotNumberList is not Enabled");
}
return RO0210RecallLotNumberList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0210RecallLotNumberList(){
try{
return waitForObject(this.PAGE, "RO0210RecallLotNumberList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0210RecallLotNumberList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0210RecallLotNumberList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0210RecallLotNumberList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0210RecallLotNumberList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0210HoldingPointLabel(){
RO0210HoldingPointLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0210HoldingPointLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0210HoldingPointLabel).click(RO0210HoldingPointLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0210HoldingPointLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0210HoldingPointLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0210HoldingPointLabel(){
if (getElement_RO0210HoldingPointLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0210HoldingPointLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0210HoldingPointLabel()==null) return null;
}
RO0210HoldingPointLabel.isDisplayed();
return RO0210HoldingPointLabel;
}

public WebElement verifyEnabled_RO0210HoldingPointLabel() throws Exception {
try{
RO0210HoldingPointLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0210HoldingPointLabel.isEnabled()) {
throw new Exception("RO0210HoldingPointLabel is not Enabled");
}
return RO0210HoldingPointLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0210HoldingPointLabel(){
try{
return waitForObject(this.PAGE, "RO0210HoldingPointLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0210HoldingPointLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0210HoldingPointLabel).perform();
RO0210HoldingPointLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0210HoldingPointList(String attributeName, String expectedValue){
if(RO0210HoldingPointList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0210HoldingPointList(){
if (getElement_RO0210HoldingPointList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0210HoldingPointList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0210HoldingPointList()==null) return null;
}
RO0210HoldingPointList.isDisplayed();
return RO0210HoldingPointList;
}

public WebElement verifyEnabled_RO0210HoldingPointList() throws Exception {
try{
RO0210HoldingPointList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0210HoldingPointList.isEnabled()) {
throw new Exception("RO0210HoldingPointList is not Enabled");
}
return RO0210HoldingPointList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0210HoldingPointList(){
try{
return waitForObject(this.PAGE, "RO0210HoldingPointList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0210HoldingPointList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0210HoldingPointList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0210HoldingPointList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0210HoldingPointList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0219ReportLabel(){
RO0219ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0219ReportLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0219ReportLabel).click(RO0219ReportLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0219ReportLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0219ReportLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0219ReportLabel(){
if (getElement_RO0219ReportLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0219ReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0219ReportLabel()==null) return null;
}
RO0219ReportLabel.isDisplayed();
return RO0219ReportLabel;
}

public WebElement verifyEnabled_RO0219ReportLabel() throws Exception {
try{
RO0219ReportLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0219ReportLabel.isEnabled()) {
throw new Exception("RO0219ReportLabel is not Enabled");
}
return RO0219ReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0219ReportLabel(){
try{
return waitForObject(this.PAGE, "RO0219ReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0219ReportLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0219ReportLabel).perform();
RO0219ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0219ReportOutputPDFRadioButton(String attributeName, String expectedValue){
if(RO0219ReportOutputPDFRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0219ReportOutputPDFRadioButton(){
if (getElement_RO0219ReportOutputPDFRadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0219ReportOutputPDFRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0219ReportOutputPDFRadioButton()==null) return null;
}
RO0219ReportOutputPDFRadioButton.isDisplayed();
return RO0219ReportOutputPDFRadioButton;
}

public WebElement verifyEnabled_RO0219ReportOutputPDFRadioButton() throws Exception {
try{
RO0219ReportOutputPDFRadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0219ReportOutputPDFRadioButton.isEnabled()) {
throw new Exception("RO0219ReportOutputPDFRadioButton is not Enabled");
}
return RO0219ReportOutputPDFRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0219ReportOutputPDFRadioButton(){
try{
return waitForObject(this.PAGE, "RO0219ReportOutputPDFRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0219ReportOutputPDFRadioButton(){
if(!RO0219ReportOutputPDFRadioButton.isSelected()){
RO0219ReportOutputPDFRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public  void clear_RO0219StartDateTextBox(){
RO0219StartDateTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0219StartDateTextBox(){
RO0219StartDateTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0219StartDateTextBox(){
if (getElement_RO0219StartDateTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0219StartDateTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0219StartDateTextBox()==null) return null;
}
RO0219StartDateTextBox.isDisplayed();
return RO0219StartDateTextBox;
}

public WebElement verifyEnabled_RO0219StartDateTextBox() throws Exception {
try{
RO0219StartDateTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0219StartDateTextBox.isEnabled()) {
throw new Exception("RO0219StartDateTextBox is not Enabled");
}
return RO0219StartDateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0219StartDateTextBox(){
try{
return waitForObject(this.PAGE, "RO0219StartDateTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0219StartDateTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0219StartDateTextBox).perform();
RO0219StartDateTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_RO0219EndDateTextBox(String expectedValue, long millis) throws Exception {
RO0219EndDateTextBox.clear();
if(expectedValue.trim().length()>0){
RO0219EndDateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO0219EndDateTextBox(){
RO0219EndDateTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0219EndDateTextBox(){
RO0219EndDateTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0219EndDateTextBox(){
if (getElement_RO0219EndDateTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0219EndDateTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0219EndDateTextBox()==null) return null;
}
RO0219EndDateTextBox.isDisplayed();
return RO0219EndDateTextBox;
}

public WebElement verifyEnabled_RO0219EndDateTextBox() throws Exception {
try{
RO0219EndDateTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0219EndDateTextBox.isEnabled()) {
throw new Exception("RO0219EndDateTextBox is not Enabled");
}
return RO0219EndDateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0219EndDateTextBox(){
try{
return waitForObject(this.PAGE, "RO0219EndDateTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0219EndDateTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0219EndDateTextBox).perform();
RO0219EndDateTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0219HPCodeNameLabel(){
RO0219HPCodeNameLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0219HPCodeNameLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0219HPCodeNameLabel).click(RO0219HPCodeNameLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0219HPCodeNameLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0219HPCodeNameLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0219HPCodeNameLabel(){
if (getElement_RO0219HPCodeNameLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0219HPCodeNameLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0219HPCodeNameLabel()==null) return null;
}
RO0219HPCodeNameLabel.isDisplayed();
return RO0219HPCodeNameLabel;
}

public WebElement verifyEnabled_RO0219HPCodeNameLabel() throws Exception {
try{
RO0219HPCodeNameLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0219HPCodeNameLabel.isEnabled()) {
throw new Exception("RO0219HPCodeNameLabel is not Enabled");
}
return RO0219HPCodeNameLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0219HPCodeNameLabel(){
try{
return waitForObject(this.PAGE, "RO0219HPCodeNameLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0219HPCodeNameLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0219HPCodeNameLabel).perform();
RO0219HPCodeNameLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0219HPCodeNameList(String attributeName, String expectedValue){
if(RO0219HPCodeNameList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0219HPCodeNameList(){
if (getElement_RO0219HPCodeNameList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0219HPCodeNameList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0219HPCodeNameList()==null) return null;
}
RO0219HPCodeNameList.isDisplayed();
return RO0219HPCodeNameList;
}

public WebElement verifyEnabled_RO0219HPCodeNameList() throws Exception {
try{
RO0219HPCodeNameList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0219HPCodeNameList.isEnabled()) {
throw new Exception("RO0219HPCodeNameList is not Enabled");
}
return RO0219HPCodeNameList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0219HPCodeNameList(){
try{
return waitForObject(this.PAGE, "RO0219HPCodeNameList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0219HPCodeNameList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0219HPCodeNameList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0219HPCodeNameList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0219HPCodeNameList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0230ReportLabel(){
RO0230ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0230ReportLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0230ReportLabel).click(RO0230ReportLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0230ReportLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0230ReportLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0230ReportLabel(){
if (getElement_RO0230ReportLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0230ReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0230ReportLabel()==null) return null;
}
RO0230ReportLabel.isDisplayed();
return RO0230ReportLabel;
}

public WebElement verifyEnabled_RO0230ReportLabel() throws Exception {
try{
RO0230ReportLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0230ReportLabel.isEnabled()) {
throw new Exception("RO0230ReportLabel is not Enabled");
}
return RO0230ReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0230ReportLabel(){
try{
return waitForObject(this.PAGE, "RO0230ReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0230ReportLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0230ReportLabel).perform();
RO0230ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0230ReportOutputPDFRadioButton(String attributeName, String expectedValue){
if(RO0230ReportOutputPDFRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0230ReportOutputPDFRadioButton(){
if (getElement_RO0230ReportOutputPDFRadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0230ReportOutputPDFRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0230ReportOutputPDFRadioButton()==null) return null;
}
RO0230ReportOutputPDFRadioButton.isDisplayed();
return RO0230ReportOutputPDFRadioButton;
}

public WebElement verifyEnabled_RO0230ReportOutputPDFRadioButton() throws Exception {
try{
RO0230ReportOutputPDFRadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0230ReportOutputPDFRadioButton.isEnabled()) {
throw new Exception("RO0230ReportOutputPDFRadioButton is not Enabled");
}
return RO0230ReportOutputPDFRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0230ReportOutputPDFRadioButton(){
try{
return waitForObject(this.PAGE, "RO0230ReportOutputPDFRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0230ReportOutputPDFRadioButton(){
if(!RO0230ReportOutputPDFRadioButton.isSelected()){
RO0230ReportOutputPDFRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0230ReportOutputPDFRadioButton(){
return RO0230ReportOutputPDFRadioButton.isSelected();
}

public void click_RO0230HPNameLabel(){
RO0230HPNameLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0230HPNameLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0230HPNameLabel).click(RO0230HPNameLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0230HPNameLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0230HPNameLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0230HPNameLabel(){
if (getElement_RO0230HPNameLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0230HPNameLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0230HPNameLabel()==null) return null;
}
RO0230HPNameLabel.isDisplayed();
return RO0230HPNameLabel;
}

public WebElement verifyEnabled_RO0230HPNameLabel() throws Exception {
try{
RO0230HPNameLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0230HPNameLabel.isEnabled()) {
throw new Exception("RO0230HPNameLabel is not Enabled");
}
return RO0230HPNameLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0230HPNameLabel(){
try{
return waitForObject(this.PAGE, "RO0230HPNameLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0230HPNameLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0230HPNameLabel).perform();
RO0230HPNameLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0230HPNameList(String attributeName, String expectedValue){
if(RO0230HPNameList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0230HPNameList(){
if (getElement_RO0230HPNameList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0230HPNameList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0230HPNameList()==null) return null;
}
RO0230HPNameList.isDisplayed();
return RO0230HPNameList;
}

public WebElement verifyEnabled_RO0230HPNameList() throws Exception {
try{
RO0230HPNameList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0230HPNameList.isEnabled()) {
throw new Exception("RO0230HPNameList is not Enabled");
}
return RO0230HPNameList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0230HPNameList(){
try{
return waitForObject(this.PAGE, "RO0230HPNameList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0230HPNameList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0230HPNameList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0230HPNameList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0230HPNameList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_RO0230StartDateTextBox(String expectedValue, long millis) throws Exception {
RO0230StartDateTextBox.clear();
if(expectedValue.trim().length()>0){
RO0230StartDateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO0230StartDateTextBox(){
RO0230StartDateTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0230StartDateTextBox(){
RO0230StartDateTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0230StartDateTextBox(){
if (getElement_RO0230StartDateTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0230StartDateTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0230StartDateTextBox()==null) return null;
}
RO0230StartDateTextBox.isDisplayed();
return RO0230StartDateTextBox;
}

public WebElement verifyEnabled_RO0230StartDateTextBox() throws Exception {
try{
RO0230StartDateTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0230StartDateTextBox.isEnabled()) {
throw new Exception("RO0230StartDateTextBox is not Enabled");
}
return RO0230StartDateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0230StartDateTextBox(){
try{
return waitForObject(this.PAGE, "RO0230StartDateTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0230StartDateTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0230StartDateTextBox).perform();
RO0230StartDateTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_RO0230EndDateTextBox(String expectedValue, long millis) throws Exception {
RO0230EndDateTextBox.clear();
if(expectedValue.trim().length()>0){
RO0230EndDateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO0230EndDateTextBox(){
RO0230EndDateTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0230EndDateTextBox(){
RO0230EndDateTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0230EndDateTextBox(){
if (getElement_RO0230EndDateTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0230EndDateTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0230EndDateTextBox()==null) return null;
}
RO0230EndDateTextBox.isDisplayed();
return RO0230EndDateTextBox;
}

public WebElement verifyEnabled_RO0230EndDateTextBox() throws Exception {
try{
RO0230EndDateTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0230EndDateTextBox.isEnabled()) {
throw new Exception("RO0230EndDateTextBox is not Enabled");
}
return RO0230EndDateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0230EndDateTextBox(){
try{
return waitForObject(this.PAGE, "RO0230EndDateTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0230EndDateTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0230EndDateTextBox).perform();
RO0230EndDateTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0230AvailableCatalogueCategoryList(String attributeName, String expectedValue){
if(RO0230AvailableCatalogueCategoryList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0230AvailableCatalogueCategoryList(){
if (getElement_RO0230AvailableCatalogueCategoryList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0230AvailableCatalogueCategoryList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0230AvailableCatalogueCategoryList()==null) return null;
}
RO0230AvailableCatalogueCategoryList.isDisplayed();
return RO0230AvailableCatalogueCategoryList;
}

public WebElement verifyEnabled_RO0230AvailableCatalogueCategoryList() throws Exception {
try{
RO0230AvailableCatalogueCategoryList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0230AvailableCatalogueCategoryList.isEnabled()) {
throw new Exception("RO0230AvailableCatalogueCategoryList is not Enabled");
}
return RO0230AvailableCatalogueCategoryList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0230AvailableCatalogueCategoryList(){
try{
return waitForObject(this.PAGE, "RO0230AvailableCatalogueCategoryList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0230AvailableCatalogueCategoryList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0230AvailableCatalogueCategoryList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0230AvailableCatalogueCategoryList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0230AvailableCatalogueCategoryList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0230SelectedCatalogueCategoryList(String attributeName, String expectedValue){
if(RO0230SelectedCatalogueCategoryList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0230SelectedCatalogueCategoryList(){
if (getElement_RO0230SelectedCatalogueCategoryList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0230SelectedCatalogueCategoryList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0230SelectedCatalogueCategoryList()==null) return null;
}
RO0230SelectedCatalogueCategoryList.isDisplayed();
return RO0230SelectedCatalogueCategoryList;
}

public WebElement verifyEnabled_RO0230SelectedCatalogueCategoryList() throws Exception {
try{
RO0230SelectedCatalogueCategoryList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0230SelectedCatalogueCategoryList.isEnabled()) {
throw new Exception("RO0230SelectedCatalogueCategoryList is not Enabled");
}
return RO0230SelectedCatalogueCategoryList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0230SelectedCatalogueCategoryList(){
try{
return waitForObject(this.PAGE, "RO0230SelectedCatalogueCategoryList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0230SelectedCatalogueCategoryList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0230SelectedCatalogueCategoryList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0230SelectedCatalogueCategoryList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0230SelectedCatalogueCategoryList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0230SelecteAllCatalogueCategoryButton(){
RO0230SelecteAllCatalogueCategoryButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0230SelecteAllCatalogueCategoryButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0230SelecteAllCatalogueCategoryButton).click(RO0230SelecteAllCatalogueCategoryButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0230SelecteAllCatalogueCategoryButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0230SelecteAllCatalogueCategoryButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0230SelecteAllCatalogueCategoryButton(String attributeName, String expectedValue){
if(RO0230SelecteAllCatalogueCategoryButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0230SelecteAllCatalogueCategoryButton(){
if (getElement_RO0230SelecteAllCatalogueCategoryButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0230SelecteAllCatalogueCategoryButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0230SelecteAllCatalogueCategoryButton()==null) return null;
}
RO0230SelecteAllCatalogueCategoryButton.isDisplayed();
return RO0230SelecteAllCatalogueCategoryButton;
}

public WebElement verifyEnabled_RO0230SelecteAllCatalogueCategoryButton() throws Exception {
try{
RO0230SelecteAllCatalogueCategoryButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0230SelecteAllCatalogueCategoryButton.isEnabled()) {
throw new Exception("RO0230SelecteAllCatalogueCategoryButton is not Enabled");
}
return RO0230SelecteAllCatalogueCategoryButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0230SelecteAllCatalogueCategoryButton(){
try{
return waitForObject(this.PAGE, "RO0230SelecteAllCatalogueCategoryButton");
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

public WebElement verifyPresent_RO0230AvailableProductAlternateIDList(){
if (getElement_RO0230AvailableProductAlternateIDList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0230AvailableProductAlternateIDList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0230AvailableProductAlternateIDList()==null) return null;
}
RO0230AvailableProductAlternateIDList.isDisplayed();
return RO0230AvailableProductAlternateIDList;
}

public WebElement verifyEnabled_RO0230AvailableProductAlternateIDList() throws Exception {
try{
RO0230AvailableProductAlternateIDList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0230AvailableProductAlternateIDList.isEnabled()) {
throw new Exception("RO0230AvailableProductAlternateIDList is not Enabled");
}
return RO0230AvailableProductAlternateIDList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0230AvailableProductAlternateIDList(){
try{
return waitForObject(this.PAGE, "RO0230AvailableProductAlternateIDList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0230AvailableProductAlternateIDList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0230AvailableProductAlternateIDList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0230AvailableProductAlternateIDList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0230AvailableProductAlternateIDList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0230SelectedProductAlternateIDList(String attributeName, String expectedValue){
if(RO0230SelectedProductAlternateIDList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0230SelectedProductAlternateIDList(){
if (getElement_RO0230SelectedProductAlternateIDList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0230SelectedProductAlternateIDList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0230SelectedProductAlternateIDList()==null) return null;
}
RO0230SelectedProductAlternateIDList.isDisplayed();
return RO0230SelectedProductAlternateIDList;
}

public WebElement verifyEnabled_RO0230SelectedProductAlternateIDList() throws Exception {
try{
RO0230SelectedProductAlternateIDList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0230SelectedProductAlternateIDList.isEnabled()) {
throw new Exception("RO0230SelectedProductAlternateIDList is not Enabled");
}
return RO0230SelectedProductAlternateIDList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0230SelectedProductAlternateIDList(){
try{
return waitForObject(this.PAGE, "RO0230SelectedProductAlternateIDList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0230SelectedProductAlternateIDList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0230SelectedProductAlternateIDList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0230SelectedProductAlternateIDList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0230SelectedProductAlternateIDList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0230SelecteAllProductAlternateIDButton(){
RO0230SelecteAllProductAlternateIDButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0230SelecteAllProductAlternateIDButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0230SelecteAllProductAlternateIDButton).click(RO0230SelecteAllProductAlternateIDButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0230SelecteAllProductAlternateIDButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0230SelecteAllProductAlternateIDButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0230SelecteAllProductAlternateIDButton(String attributeName, String expectedValue){
if(RO0230SelecteAllProductAlternateIDButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0230SelecteAllProductAlternateIDButton(){
if (getElement_RO0230SelecteAllProductAlternateIDButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0230SelecteAllProductAlternateIDButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0230SelecteAllProductAlternateIDButton()==null) return null;
}
RO0230SelecteAllProductAlternateIDButton.isDisplayed();
return RO0230SelecteAllProductAlternateIDButton;
}

public WebElement verifyEnabled_RO0230SelecteAllProductAlternateIDButton() throws Exception {
try{
RO0230SelecteAllProductAlternateIDButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0230SelecteAllProductAlternateIDButton.isEnabled()) {
throw new Exception("RO0230SelecteAllProductAlternateIDButton is not Enabled");
}
return RO0230SelecteAllProductAlternateIDButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0230SelecteAllProductAlternateIDButton(){
try{
return waitForObject(this.PAGE, "RO0230SelecteAllProductAlternateIDButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RO0260ReportLabel(){
RO0260ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0260ReportLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0260ReportLabel).click(RO0260ReportLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0260ReportLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0260ReportLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0260ReportLabel(){
if (getElement_RO0260ReportLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0260ReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0260ReportLabel()==null) return null;
}
RO0260ReportLabel.isDisplayed();
return RO0260ReportLabel;
}

public WebElement verifyEnabled_RO0260ReportLabel() throws Exception {
try{
RO0260ReportLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0260ReportLabel.isEnabled()) {
throw new Exception("RO0260ReportLabel is not Enabled");
}
return RO0260ReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0260ReportLabel(){
try{
return waitForObject(this.PAGE, "RO0260ReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0260ReportLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0260ReportLabel).perform();
RO0260ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0260ReportOutputPDFRadioButton(String attributeName, String expectedValue){
if(RO0260ReportOutputPDFRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0260ReportOutputPDFRadioButton(){
if (getElement_RO0260ReportOutputPDFRadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0260ReportOutputPDFRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0260ReportOutputPDFRadioButton()==null) return null;
}
RO0260ReportOutputPDFRadioButton.isDisplayed();
return RO0260ReportOutputPDFRadioButton;
}

public WebElement verifyEnabled_RO0260ReportOutputPDFRadioButton() throws Exception {
try{
RO0260ReportOutputPDFRadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0260ReportOutputPDFRadioButton.isEnabled()) {
throw new Exception("RO0260ReportOutputPDFRadioButton is not Enabled");
}
return RO0260ReportOutputPDFRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0260ReportOutputPDFRadioButton(){
try{
return waitForObject(this.PAGE, "RO0260ReportOutputPDFRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0260ReportOutputPDFRadioButton(){
if(!RO0260ReportOutputPDFRadioButton.isSelected()){
RO0260ReportOutputPDFRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0260ReportOutputPDFRadioButton(){
return RO0260ReportOutputPDFRadioButton.isSelected();
}

public void click_RO0260ReqTypeLabel(){
RO0260ReqTypeLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0260ReqTypeLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0260ReqTypeLabel).click(RO0260ReqTypeLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0260ReqTypeLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0260ReqTypeLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0260ReqTypeLabel(){
if (getElement_RO0260ReqTypeLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0260ReqTypeLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0260ReqTypeLabel()==null) return null;
}
RO0260ReqTypeLabel.isDisplayed();
return RO0260ReqTypeLabel;
}

public WebElement verifyEnabled_RO0260ReqTypeLabel() throws Exception {
try{
RO0260ReqTypeLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0260ReqTypeLabel.isEnabled()) {
throw new Exception("RO0260ReqTypeLabel is not Enabled");
}
return RO0260ReqTypeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0260ReqTypeLabel(){
try{
return waitForObject(this.PAGE, "RO0260ReqTypeLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0260ReqTypeLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0260ReqTypeLabel).perform();
RO0260ReqTypeLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0260ReqTypeList(String attributeName, String expectedValue){
if(RO0260ReqTypeList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0260ReqTypeList(){
if (getElement_RO0260ReqTypeList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0260ReqTypeList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0260ReqTypeList()==null) return null;
}
RO0260ReqTypeList.isDisplayed();
return RO0260ReqTypeList;
}

public WebElement verifyEnabled_RO0260ReqTypeList() throws Exception {
try{
RO0260ReqTypeList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0260ReqTypeList.isEnabled()) {
throw new Exception("RO0260ReqTypeList is not Enabled");
}
return RO0260ReqTypeList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0260ReqTypeList(){
try{
return waitForObject(this.PAGE, "RO0260ReqTypeList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0260ReqTypeList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0260ReqTypeList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0260ReqTypeList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0260ReqTypeList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_RO0260ReqIDTextBox(String expectedValue, long millis) throws Exception {
RO0260ReqIDTextBox.clear();
if(expectedValue.trim().length()>0){
RO0260ReqIDTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO0260ReqIDTextBox(){
RO0260ReqIDTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0260ReqIDTextBox(){
RO0260ReqIDTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0260ReqIDTextBox(){
if (getElement_RO0260ReqIDTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0260ReqIDTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0260ReqIDTextBox()==null) return null;
}
RO0260ReqIDTextBox.isDisplayed();
return RO0260ReqIDTextBox;
}

public WebElement verifyEnabled_RO0260ReqIDTextBox() throws Exception {
try{
RO0260ReqIDTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0260ReqIDTextBox.isEnabled()) {
throw new Exception("RO0260ReqIDTextBox is not Enabled");
}
return RO0260ReqIDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0260ReqIDTextBox(){
try{
return waitForObject(this.PAGE, "RO0260ReqIDTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0260ReqIDTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0260ReqIDTextBox).perform();
RO0260ReqIDTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0260AvailableDeliveryZonesList(String attributeName, String expectedValue){
if(RO0260AvailableDeliveryZonesList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0260AvailableDeliveryZonesList(){
if (getElement_RO0260AvailableDeliveryZonesList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0260AvailableDeliveryZonesList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0260AvailableDeliveryZonesList()==null) return null;
}
RO0260AvailableDeliveryZonesList.isDisplayed();
return RO0260AvailableDeliveryZonesList;
}

public WebElement verifyEnabled_RO0260AvailableDeliveryZonesList() throws Exception {
try{
RO0260AvailableDeliveryZonesList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0260AvailableDeliveryZonesList.isEnabled()) {
throw new Exception("RO0260AvailableDeliveryZonesList is not Enabled");
}
return RO0260AvailableDeliveryZonesList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0260AvailableDeliveryZonesList(){
try{
return waitForObject(this.PAGE, "RO0260AvailableDeliveryZonesList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0260AvailableDeliveryZonesList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0260AvailableDeliveryZonesList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0260AvailableDeliveryZonesList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0260AvailableDeliveryZonesList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0260SelectedDeliveryZonesList(String attributeName, String expectedValue){
if(RO0260SelectedDeliveryZonesList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0260SelectedDeliveryZonesList(){
if (getElement_RO0260SelectedDeliveryZonesList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0260SelectedDeliveryZonesList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0260SelectedDeliveryZonesList()==null) return null;
}
RO0260SelectedDeliveryZonesList.isDisplayed();
return RO0260SelectedDeliveryZonesList;
}

public WebElement verifyEnabled_RO0260SelectedDeliveryZonesList() throws Exception {
try{
RO0260SelectedDeliveryZonesList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0260SelectedDeliveryZonesList.isEnabled()) {
throw new Exception("RO0260SelectedDeliveryZonesList is not Enabled");
}
return RO0260SelectedDeliveryZonesList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0260SelectedDeliveryZonesList(){
try{
return waitForObject(this.PAGE, "RO0260SelectedDeliveryZonesList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0260SelectedDeliveryZonesList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0260SelectedDeliveryZonesList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0260SelectedDeliveryZonesList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0260SelectedDeliveryZonesList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0260SelecteAllDeliveryZonesButton(){
RO0260SelecteAllDeliveryZonesButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0260SelecteAllDeliveryZonesButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0260SelecteAllDeliveryZonesButton).click(RO0260SelecteAllDeliveryZonesButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0260SelecteAllDeliveryZonesButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0260SelecteAllDeliveryZonesButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0260SelecteAllDeliveryZonesButton(String attributeName, String expectedValue){
if(RO0260SelecteAllDeliveryZonesButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0260SelecteAllDeliveryZonesButton(){
if (getElement_RO0260SelecteAllDeliveryZonesButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0260SelecteAllDeliveryZonesButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0260SelecteAllDeliveryZonesButton()==null) return null;
}
RO0260SelecteAllDeliveryZonesButton.isDisplayed();
return RO0260SelecteAllDeliveryZonesButton;
}

public WebElement verifyEnabled_RO0260SelecteAllDeliveryZonesButton() throws Exception {
try{
RO0260SelecteAllDeliveryZonesButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0260SelecteAllDeliveryZonesButton.isEnabled()) {
throw new Exception("RO0260SelecteAllDeliveryZonesButton is not Enabled");
}
return RO0260SelecteAllDeliveryZonesButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0260SelecteAllDeliveryZonesButton(){
try{
return waitForObject(this.PAGE, "RO0260SelecteAllDeliveryZonesButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RO0290ReportLabel(){
RO0290ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0290ReportLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0290ReportLabel).click(RO0290ReportLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0290ReportLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0290ReportLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0290ReportLabel(){
if (getElement_RO0290ReportLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0290ReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0290ReportLabel()==null) return null;
}
RO0290ReportLabel.isDisplayed();
return RO0290ReportLabel;
}

public WebElement verifyEnabled_RO0290ReportLabel() throws Exception {
try{
RO0290ReportLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0290ReportLabel.isEnabled()) {
throw new Exception("RO0290ReportLabel is not Enabled");
}
return RO0290ReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0290ReportLabel(){
try{
return waitForObject(this.PAGE, "RO0290ReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0290ReportLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0290ReportLabel).perform();
RO0290ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0290ReportOutputPDFRadioButton(String attributeName, String expectedValue){
if(RO0290ReportOutputPDFRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0290ReportOutputPDFRadioButton(){
if (getElement_RO0290ReportOutputPDFRadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0290ReportOutputPDFRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0290ReportOutputPDFRadioButton()==null) return null;
}
RO0290ReportOutputPDFRadioButton.isDisplayed();
return RO0290ReportOutputPDFRadioButton;
}

public WebElement verifyEnabled_RO0290ReportOutputPDFRadioButton() throws Exception {
try{
RO0290ReportOutputPDFRadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0290ReportOutputPDFRadioButton.isEnabled()) {
throw new Exception("RO0290ReportOutputPDFRadioButton is not Enabled");
}
return RO0290ReportOutputPDFRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0290ReportOutputPDFRadioButton(){
try{
return waitForObject(this.PAGE, "RO0290ReportOutputPDFRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0290ReportOutputPDFRadioButton(){
if(!RO0290ReportOutputPDFRadioButton.isSelected()){
RO0290ReportOutputPDFRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0290AvailableHPTypesList(){
if (getElement_RO0290AvailableHPTypesList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0290AvailableHPTypesList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0290AvailableHPTypesList()==null) return null;
}
RO0290AvailableHPTypesList.isDisplayed();
return RO0290AvailableHPTypesList;
}

public WebElement verifyEnabled_RO0290AvailableHPTypesList() throws Exception {
try{
RO0290AvailableHPTypesList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0290AvailableHPTypesList.isEnabled()) {
throw new Exception("RO0290AvailableHPTypesList is not Enabled");
}
return RO0290AvailableHPTypesList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0290AvailableHPTypesList(){
try{
return waitForObject(this.PAGE, "RO0290AvailableHPTypesList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0290AvailableHPTypesList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0290AvailableHPTypesList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0290AvailableHPTypesList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0290AvailableHPTypesList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0290SelectedHPTypesList(String attributeName, String expectedValue){
if(RO0290SelectedHPTypesList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0290SelectedHPTypesList(){
if (getElement_RO0290SelectedHPTypesList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0290SelectedHPTypesList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0290SelectedHPTypesList()==null) return null;
}
RO0290SelectedHPTypesList.isDisplayed();
return RO0290SelectedHPTypesList;
}

public WebElement verifyEnabled_RO0290SelectedHPTypesList() throws Exception {
try{
RO0290SelectedHPTypesList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0290SelectedHPTypesList.isEnabled()) {
throw new Exception("RO0290SelectedHPTypesList is not Enabled");
}
return RO0290SelectedHPTypesList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0290SelectedHPTypesList(){
try{
return waitForObject(this.PAGE, "RO0290SelectedHPTypesList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0290SelectedHPTypesList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0290SelectedHPTypesList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0290SelectedHPTypesList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0290SelectedHPTypesList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0290SelecteAllHPTypesButton(){
RO0290SelecteAllHPTypesButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0290SelecteAllHPTypesButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0290SelecteAllHPTypesButton).click(RO0290SelecteAllHPTypesButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0290SelecteAllHPTypesButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0290SelecteAllHPTypesButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0290SelecteAllHPTypesButton(String attributeName, String expectedValue){
if(RO0290SelecteAllHPTypesButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0290SelecteAllHPTypesButton(){
if (getElement_RO0290SelecteAllHPTypesButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0290SelecteAllHPTypesButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0290SelecteAllHPTypesButton()==null) return null;
}
RO0290SelecteAllHPTypesButton.isDisplayed();
return RO0290SelecteAllHPTypesButton;
}

public WebElement verifyEnabled_RO0290SelecteAllHPTypesButton() throws Exception {
try{
RO0290SelecteAllHPTypesButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0290SelecteAllHPTypesButton.isEnabled()) {
throw new Exception("RO0290SelecteAllHPTypesButton is not Enabled");
}
return RO0290SelecteAllHPTypesButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0290SelecteAllHPTypesButton(){
try{
return waitForObject(this.PAGE, "RO0290SelecteAllHPTypesButton");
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

public WebElement verifyPresent_RO0290AvailableProductAlternateIDList(){
if (getElement_RO0290AvailableProductAlternateIDList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0290AvailableProductAlternateIDList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0290AvailableProductAlternateIDList()==null) return null;
}
RO0290AvailableProductAlternateIDList.isDisplayed();
return RO0290AvailableProductAlternateIDList;
}

public WebElement verifyEnabled_RO0290AvailableProductAlternateIDList() throws Exception {
try{
RO0290AvailableProductAlternateIDList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0290AvailableProductAlternateIDList.isEnabled()) {
throw new Exception("RO0290AvailableProductAlternateIDList is not Enabled");
}
return RO0290AvailableProductAlternateIDList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0290AvailableProductAlternateIDList(){
try{
return waitForObject(this.PAGE, "RO0290AvailableProductAlternateIDList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0290AvailableProductAlternateIDList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0290AvailableProductAlternateIDList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0290AvailableProductAlternateIDList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0290AvailableProductAlternateIDList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0290SelectedProductAlternateIDList(String attributeName, String expectedValue){
if(RO0290SelectedProductAlternateIDList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0290SelectedProductAlternateIDList(){
if (getElement_RO0290SelectedProductAlternateIDList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0290SelectedProductAlternateIDList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0290SelectedProductAlternateIDList()==null) return null;
}
RO0290SelectedProductAlternateIDList.isDisplayed();
return RO0290SelectedProductAlternateIDList;
}

public WebElement verifyEnabled_RO0290SelectedProductAlternateIDList() throws Exception {
try{
RO0290SelectedProductAlternateIDList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0290SelectedProductAlternateIDList.isEnabled()) {
throw new Exception("RO0290SelectedProductAlternateIDList is not Enabled");
}
return RO0290SelectedProductAlternateIDList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0290SelectedProductAlternateIDList(){
try{
return waitForObject(this.PAGE, "RO0290SelectedProductAlternateIDList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0290SelectedProductAlternateIDList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0290SelectedProductAlternateIDList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0290SelectedProductAlternateIDList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0290SelectedProductAlternateIDList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0290SelecteAllProductAlternateIDButton(){
RO0290SelecteAllProductAlternateIDButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0290SelecteAllProductAlternateIDButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0290SelecteAllProductAlternateIDButton).click(RO0290SelecteAllProductAlternateIDButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0290SelecteAllProductAlternateIDButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0290SelecteAllProductAlternateIDButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0290SelecteAllProductAlternateIDButton(String attributeName, String expectedValue){
if(RO0290SelecteAllProductAlternateIDButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0290SelecteAllProductAlternateIDButton(){
if (getElement_RO0290SelecteAllProductAlternateIDButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0290SelecteAllProductAlternateIDButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0290SelecteAllProductAlternateIDButton()==null) return null;
}
RO0290SelecteAllProductAlternateIDButton.isDisplayed();
return RO0290SelecteAllProductAlternateIDButton;
}

public WebElement verifyEnabled_RO0290SelecteAllProductAlternateIDButton() throws Exception {
try{
RO0290SelecteAllProductAlternateIDButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0290SelecteAllProductAlternateIDButton.isEnabled()) {
throw new Exception("RO0290SelecteAllProductAlternateIDButton is not Enabled");
}
return RO0290SelecteAllProductAlternateIDButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0290SelecteAllProductAlternateIDButton(){
try{
return waitForObject(this.PAGE, "RO0290SelecteAllProductAlternateIDButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RO0295ReportLabel(){
RO0295ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0295ReportLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0295ReportLabel).click(RO0295ReportLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0295ReportLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0295ReportLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0295ReportLabel(){
if (getElement_RO0295ReportLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0295ReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0295ReportLabel()==null) return null;
}
RO0295ReportLabel.isDisplayed();
return RO0295ReportLabel;
}

public WebElement verifyEnabled_RO0295ReportLabel() throws Exception {
try{
RO0295ReportLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0295ReportLabel.isEnabled()) {
throw new Exception("RO0295ReportLabel is not Enabled");
}
return RO0295ReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0295ReportLabel(){
try{
return waitForObject(this.PAGE, "RO0295ReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0295ReportLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0295ReportLabel).perform();
RO0295ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0295ReportOutputPDFRadioButton(String attributeName, String expectedValue){
if(RO0295ReportOutputPDFRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0295ReportOutputPDFRadioButton(){
if (getElement_RO0295ReportOutputPDFRadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0295ReportOutputPDFRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0295ReportOutputPDFRadioButton()==null) return null;
}
RO0295ReportOutputPDFRadioButton.isDisplayed();
return RO0295ReportOutputPDFRadioButton;
}

public WebElement verifyEnabled_RO0295ReportOutputPDFRadioButton() throws Exception {
try{
RO0295ReportOutputPDFRadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0295ReportOutputPDFRadioButton.isEnabled()) {
throw new Exception("RO0295ReportOutputPDFRadioButton is not Enabled");
}
return RO0295ReportOutputPDFRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0295ReportOutputPDFRadioButton(){
try{
return waitForObject(this.PAGE, "RO0295ReportOutputPDFRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0295ReportOutputPDFRadioButton(){
if(!RO0295ReportOutputPDFRadioButton.isSelected()){
RO0295ReportOutputPDFRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0295ReportOutputExcelRadioButton(){
if (getElement_RO0295ReportOutputExcelRadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0295ReportOutputExcelRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0295ReportOutputExcelRadioButton()==null) return null;
}
RO0295ReportOutputExcelRadioButton.isDisplayed();
return RO0295ReportOutputExcelRadioButton;
}

public WebElement verifyEnabled_RO0295ReportOutputExcelRadioButton() throws Exception {
try{
RO0295ReportOutputExcelRadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0295ReportOutputExcelRadioButton.isEnabled()) {
throw new Exception("RO0295ReportOutputExcelRadioButton is not Enabled");
}
return RO0295ReportOutputExcelRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0295ReportOutputExcelRadioButton(){
try{
return waitForObject(this.PAGE, "RO0295ReportOutputExcelRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0295ReportOutputExcelRadioButton(){
if(!RO0295ReportOutputExcelRadioButton.isSelected()){
RO0295ReportOutputExcelRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0295ReportOutputExcelRadioButton(){
return RO0295ReportOutputExcelRadioButton.isSelected();
}

public boolean verifyAttribute_RO0295ReportOutputExcelDataOnlyRadioButton(String attributeName, String expectedValue){
if(RO0295ReportOutputExcelDataOnlyRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0295ReportOutputExcelDataOnlyRadioButton(){
if (getElement_RO0295ReportOutputExcelDataOnlyRadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0295ReportOutputExcelDataOnlyRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0295ReportOutputExcelDataOnlyRadioButton()==null) return null;
}
RO0295ReportOutputExcelDataOnlyRadioButton.isDisplayed();
return RO0295ReportOutputExcelDataOnlyRadioButton;
}

public WebElement verifyEnabled_RO0295ReportOutputExcelDataOnlyRadioButton() throws Exception {
try{
RO0295ReportOutputExcelDataOnlyRadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0295ReportOutputExcelDataOnlyRadioButton.isEnabled()) {
throw new Exception("RO0295ReportOutputExcelDataOnlyRadioButton is not Enabled");
}
return RO0295ReportOutputExcelDataOnlyRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0295ReportOutputExcelDataOnlyRadioButton(){
try{
return waitForObject(this.PAGE, "RO0295ReportOutputExcelDataOnlyRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0295ReportOutputExcelDataOnlyRadioButton(){
if(!RO0295ReportOutputExcelDataOnlyRadioButton.isSelected()){
RO0295ReportOutputExcelDataOnlyRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0295ReportOutputExcelDataOnlyRadioButton(){
return RO0295ReportOutputExcelDataOnlyRadioButton.isSelected();
}

public boolean verifyAttribute_RO0295AvailableReqStatusList(String attributeName, String expectedValue){
if(RO0295AvailableReqStatusList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0295AvailableReqStatusList(){
if (getElement_RO0295AvailableReqStatusList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0295AvailableReqStatusList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0295AvailableReqStatusList()==null) return null;
}
RO0295AvailableReqStatusList.isDisplayed();
return RO0295AvailableReqStatusList;
}

public WebElement verifyEnabled_RO0295AvailableReqStatusList() throws Exception {
try{
RO0295AvailableReqStatusList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0295AvailableReqStatusList.isEnabled()) {
throw new Exception("RO0295AvailableReqStatusList is not Enabled");
}
return RO0295AvailableReqStatusList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0295AvailableReqStatusList(){
try{
return waitForObject(this.PAGE, "RO0295AvailableReqStatusList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0295AvailableReqStatusList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0295AvailableReqStatusList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0295AvailableReqStatusList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0295AvailableReqStatusList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0295SelectedReqStatusList(String attributeName, String expectedValue){
if(RO0295SelectedReqStatusList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0295SelectedReqStatusList(){
if (getElement_RO0295SelectedReqStatusList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0295SelectedReqStatusList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0295SelectedReqStatusList()==null) return null;
}
RO0295SelectedReqStatusList.isDisplayed();
return RO0295SelectedReqStatusList;
}

public WebElement verifyEnabled_RO0295SelectedReqStatusList() throws Exception {
try{
RO0295SelectedReqStatusList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0295SelectedReqStatusList.isEnabled()) {
throw new Exception("RO0295SelectedReqStatusList is not Enabled");
}
return RO0295SelectedReqStatusList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0295SelectedReqStatusList(){
try{
return waitForObject(this.PAGE, "RO0295SelectedReqStatusList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0295SelectedReqStatusList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0295SelectedReqStatusList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0295SelectedReqStatusList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0295SelectedReqStatusList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0295SelecteAllReqStatusButton(){
RO0295SelecteAllReqStatusButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0295SelecteAllReqStatusButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0295SelecteAllReqStatusButton).click(RO0295SelecteAllReqStatusButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0295SelecteAllReqStatusButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0295SelecteAllReqStatusButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0295SelecteAllReqStatusButton(String attributeName, String expectedValue){
if(RO0295SelecteAllReqStatusButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0295SelecteAllReqStatusButton(){
if (getElement_RO0295SelecteAllReqStatusButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0295SelecteAllReqStatusButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0295SelecteAllReqStatusButton()==null) return null;
}
RO0295SelecteAllReqStatusButton.isDisplayed();
return RO0295SelecteAllReqStatusButton;
}

public WebElement verifyEnabled_RO0295SelecteAllReqStatusButton() throws Exception {
try{
RO0295SelecteAllReqStatusButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0295SelecteAllReqStatusButton.isEnabled()) {
throw new Exception("RO0295SelecteAllReqStatusButton is not Enabled");
}
return RO0295SelecteAllReqStatusButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0295SelecteAllReqStatusButton(){
try{
return waitForObject(this.PAGE, "RO0295SelecteAllReqStatusButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RO0300ReportLabel(){
RO0300ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0300ReportLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0300ReportLabel).click(RO0300ReportLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0300ReportLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0300ReportLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0300ReportLabel(){
if (getElement_RO0300ReportLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0300ReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0300ReportLabel()==null) return null;
}
RO0300ReportLabel.isDisplayed();
return RO0300ReportLabel;
}

public WebElement verifyEnabled_RO0300ReportLabel() throws Exception {
try{
RO0300ReportLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0300ReportLabel.isEnabled()) {
throw new Exception("RO0300ReportLabel is not Enabled");
}
return RO0300ReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0300ReportLabel(){
try{
return waitForObject(this.PAGE, "RO0300ReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0300ReportLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0300ReportLabel).perform();
RO0300ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0300ReportOutputExcelRadioButton(String attributeName, String expectedValue){
if(RO0300ReportOutputExcelRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0300ReportOutputExcelRadioButton(){
if (getElement_RO0300ReportOutputExcelRadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0300ReportOutputExcelRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0300ReportOutputExcelRadioButton()==null) return null;
}
RO0300ReportOutputExcelRadioButton.isDisplayed();
return RO0300ReportOutputExcelRadioButton;
}

public WebElement verifyEnabled_RO0300ReportOutputExcelRadioButton() throws Exception {
try{
RO0300ReportOutputExcelRadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0300ReportOutputExcelRadioButton.isEnabled()) {
throw new Exception("RO0300ReportOutputExcelRadioButton is not Enabled");
}
return RO0300ReportOutputExcelRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0300ReportOutputExcelRadioButton(){
try{
return waitForObject(this.PAGE, "RO0300ReportOutputExcelRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0300ReportOutputExcelRadioButton(){
if(!RO0300ReportOutputExcelRadioButton.isSelected()){
RO0300ReportOutputExcelRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0300ReportOutputExcelRadioButton(){
return RO0300ReportOutputExcelRadioButton.isSelected();
}

public boolean verifyAttribute_RO0300ReportOutputExcelDataOnlyRadioButton(String attributeName, String expectedValue){
if(RO0300ReportOutputExcelDataOnlyRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0300ReportOutputExcelDataOnlyRadioButton(){
if (getElement_RO0300ReportOutputExcelDataOnlyRadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0300ReportOutputExcelDataOnlyRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0300ReportOutputExcelDataOnlyRadioButton()==null) return null;
}
RO0300ReportOutputExcelDataOnlyRadioButton.isDisplayed();
return RO0300ReportOutputExcelDataOnlyRadioButton;
}

public WebElement verifyEnabled_RO0300ReportOutputExcelDataOnlyRadioButton() throws Exception {
try{
RO0300ReportOutputExcelDataOnlyRadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0300ReportOutputExcelDataOnlyRadioButton.isEnabled()) {
throw new Exception("RO0300ReportOutputExcelDataOnlyRadioButton is not Enabled");
}
return RO0300ReportOutputExcelDataOnlyRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0300ReportOutputExcelDataOnlyRadioButton(){
try{
return waitForObject(this.PAGE, "RO0300ReportOutputExcelDataOnlyRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0300ReportOutputExcelDataOnlyRadioButton(){
if(!RO0300ReportOutputExcelDataOnlyRadioButton.isSelected()){
RO0300ReportOutputExcelDataOnlyRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0300ReportOutputExcelDataOnlyRadioButton(){
return RO0300ReportOutputExcelDataOnlyRadioButton.isSelected();
}

public void fill_RO0300MassReqIDTextBox(String expectedValue, long millis) throws Exception {
RO0300MassReqIDTextBox.clear();
if(expectedValue.trim().length()>0){
RO0300MassReqIDTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO0300MassReqIDTextBox(){
RO0300MassReqIDTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0300MassReqIDTextBox(){
RO0300MassReqIDTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0300MassReqIDTextBox(){
if (getElement_RO0300MassReqIDTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0300MassReqIDTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0300MassReqIDTextBox()==null) return null;
}
RO0300MassReqIDTextBox.isDisplayed();
return RO0300MassReqIDTextBox;
}

public WebElement verifyEnabled_RO0300MassReqIDTextBox() throws Exception {
try{
RO0300MassReqIDTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0300MassReqIDTextBox.isEnabled()) {
throw new Exception("RO0300MassReqIDTextBox is not Enabled");
}
return RO0300MassReqIDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0300MassReqIDTextBox(){
try{
return waitForObject(this.PAGE, "RO0300MassReqIDTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0300MassReqIDTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0300MassReqIDTextBox).perform();
RO0300MassReqIDTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0315ReportLabel(){
RO0315ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0315ReportLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0315ReportLabel).click(RO0315ReportLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0315ReportLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0315ReportLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0315ReportLabel(){
if (getElement_RO0315ReportLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0315ReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0315ReportLabel()==null) return null;
}
RO0315ReportLabel.isDisplayed();
return RO0315ReportLabel;
}

public WebElement verifyEnabled_RO0315ReportLabel() throws Exception {
try{
RO0315ReportLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0315ReportLabel.isEnabled()) {
throw new Exception("RO0315ReportLabel is not Enabled");
}
return RO0315ReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0315ReportLabel(){
try{
return waitForObject(this.PAGE, "RO0315ReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0315ReportLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0315ReportLabel).perform();
RO0315ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0315ReportOutputExcelRadioButton(String attributeName, String expectedValue){
if(RO0315ReportOutputExcelRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0315ReportOutputExcelRadioButton(){
if (getElement_RO0315ReportOutputExcelRadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0315ReportOutputExcelRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0315ReportOutputExcelRadioButton()==null) return null;
}
RO0315ReportOutputExcelRadioButton.isDisplayed();
return RO0315ReportOutputExcelRadioButton;
}

public WebElement verifyEnabled_RO0315ReportOutputExcelRadioButton() throws Exception {
try{
RO0315ReportOutputExcelRadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0315ReportOutputExcelRadioButton.isEnabled()) {
throw new Exception("RO0315ReportOutputExcelRadioButton is not Enabled");
}
return RO0315ReportOutputExcelRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0315ReportOutputExcelRadioButton(){
try{
return waitForObject(this.PAGE, "RO0315ReportOutputExcelRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0315ReportOutputExcelRadioButton(){
if(!RO0315ReportOutputExcelRadioButton.isSelected()){
RO0315ReportOutputExcelRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0315ReportOutputExcelRadioButton(){
return RO0315ReportOutputExcelRadioButton.isSelected();
}

public boolean verifyAttribute_RO0315ReportOutputExcelDataOnlyRadioButton(String attributeName, String expectedValue){
if(RO0315ReportOutputExcelDataOnlyRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0315ReportOutputExcelDataOnlyRadioButton(){
if (getElement_RO0315ReportOutputExcelDataOnlyRadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0315ReportOutputExcelDataOnlyRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0315ReportOutputExcelDataOnlyRadioButton()==null) return null;
}
RO0315ReportOutputExcelDataOnlyRadioButton.isDisplayed();
return RO0315ReportOutputExcelDataOnlyRadioButton;
}

public WebElement verifyEnabled_RO0315ReportOutputExcelDataOnlyRadioButton() throws Exception {
try{
RO0315ReportOutputExcelDataOnlyRadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0315ReportOutputExcelDataOnlyRadioButton.isEnabled()) {
throw new Exception("RO0315ReportOutputExcelDataOnlyRadioButton is not Enabled");
}
return RO0315ReportOutputExcelDataOnlyRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0315ReportOutputExcelDataOnlyRadioButton(){
try{
return waitForObject(this.PAGE, "RO0315ReportOutputExcelDataOnlyRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0315ReportOutputExcelDataOnlyRadioButton(){
if(!RO0315ReportOutputExcelDataOnlyRadioButton.isSelected()){
RO0315ReportOutputExcelDataOnlyRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0315ReportOutputExcelDataOnlyRadioButton(){
return RO0315ReportOutputExcelDataOnlyRadioButton.isSelected();
}

public void click_RO0315DrilldownLevelLabel(){
RO0315DrilldownLevelLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0315DrilldownLevelLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0315DrilldownLevelLabel).click(RO0315DrilldownLevelLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0315DrilldownLevelLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0315DrilldownLevelLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0315DrilldownLevelLabel(){
if (getElement_RO0315DrilldownLevelLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0315DrilldownLevelLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0315DrilldownLevelLabel()==null) return null;
}
RO0315DrilldownLevelLabel.isDisplayed();
return RO0315DrilldownLevelLabel;
}

public WebElement verifyEnabled_RO0315DrilldownLevelLabel() throws Exception {
try{
RO0315DrilldownLevelLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0315DrilldownLevelLabel.isEnabled()) {
throw new Exception("RO0315DrilldownLevelLabel is not Enabled");
}
return RO0315DrilldownLevelLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0315DrilldownLevelLabel(){
try{
return waitForObject(this.PAGE, "RO0315DrilldownLevelLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0315DrilldownLevelLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0315DrilldownLevelLabel).perform();
RO0315DrilldownLevelLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0315DrilldownLevelList(String attributeName, String expectedValue){
if(RO0315DrilldownLevelList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0315DrilldownLevelList(){
if (getElement_RO0315DrilldownLevelList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0315DrilldownLevelList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0315DrilldownLevelList()==null) return null;
}
RO0315DrilldownLevelList.isDisplayed();
return RO0315DrilldownLevelList;
}

public WebElement verifyEnabled_RO0315DrilldownLevelList() throws Exception {
try{
RO0315DrilldownLevelList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0315DrilldownLevelList.isEnabled()) {
throw new Exception("RO0315DrilldownLevelList is not Enabled");
}
return RO0315DrilldownLevelList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0315DrilldownLevelList(){
try{
return waitForObject(this.PAGE, "RO0315DrilldownLevelList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0315DrilldownLevelList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0315DrilldownLevelList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0315DrilldownLevelList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0315DrilldownLevelList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0315HPTypeLabel(){
RO0315HPTypeLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0315HPTypeLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0315HPTypeLabel).click(RO0315HPTypeLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0315HPTypeLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0315HPTypeLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0315HPTypeLabel(){
if (getElement_RO0315HPTypeLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0315HPTypeLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0315HPTypeLabel()==null) return null;
}
RO0315HPTypeLabel.isDisplayed();
return RO0315HPTypeLabel;
}

public WebElement verifyEnabled_RO0315HPTypeLabel() throws Exception {
try{
RO0315HPTypeLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0315HPTypeLabel.isEnabled()) {
throw new Exception("RO0315HPTypeLabel is not Enabled");
}
return RO0315HPTypeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0315HPTypeLabel(){
try{
return waitForObject(this.PAGE, "RO0315HPTypeLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0315HPTypeLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0315HPTypeLabel).perform();
RO0315HPTypeLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0315HPTypeList(String attributeName, String expectedValue){
if(RO0315HPTypeList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0315HPTypeList(){
if (getElement_RO0315HPTypeList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0315HPTypeList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0315HPTypeList()==null) return null;
}
RO0315HPTypeList.isDisplayed();
return RO0315HPTypeList;
}

public WebElement verifyEnabled_RO0315HPTypeList() throws Exception {
try{
RO0315HPTypeList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0315HPTypeList.isEnabled()) {
throw new Exception("RO0315HPTypeList is not Enabled");
}
return RO0315HPTypeList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0315HPTypeList(){
try{
return waitForObject(this.PAGE, "RO0315HPTypeList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0315HPTypeList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0315HPTypeList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0315HPTypeList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0315HPTypeList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0315ReplenishmentSourceLabel(){
RO0315ReplenishmentSourceLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0315ReplenishmentSourceLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0315ReplenishmentSourceLabel).click(RO0315ReplenishmentSourceLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0315ReplenishmentSourceLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0315ReplenishmentSourceLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0315ReplenishmentSourceLabel(){
if (getElement_RO0315ReplenishmentSourceLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0315ReplenishmentSourceLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0315ReplenishmentSourceLabel()==null) return null;
}
RO0315ReplenishmentSourceLabel.isDisplayed();
return RO0315ReplenishmentSourceLabel;
}

public WebElement verifyEnabled_RO0315ReplenishmentSourceLabel() throws Exception {
try{
RO0315ReplenishmentSourceLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0315ReplenishmentSourceLabel.isEnabled()) {
throw new Exception("RO0315ReplenishmentSourceLabel is not Enabled");
}
return RO0315ReplenishmentSourceLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0315ReplenishmentSourceLabel(){
try{
return waitForObject(this.PAGE, "RO0315ReplenishmentSourceLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0315ReplenishmentSourceLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0315ReplenishmentSourceLabel).perform();
RO0315ReplenishmentSourceLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0315ReplenishmentSourceList(String attributeName, String expectedValue){
if(RO0315ReplenishmentSourceList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0315ReplenishmentSourceList(){
if (getElement_RO0315ReplenishmentSourceList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0315ReplenishmentSourceList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0315ReplenishmentSourceList()==null) return null;
}
RO0315ReplenishmentSourceList.isDisplayed();
return RO0315ReplenishmentSourceList;
}

public WebElement verifyEnabled_RO0315ReplenishmentSourceList() throws Exception {
try{
RO0315ReplenishmentSourceList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0315ReplenishmentSourceList.isEnabled()) {
throw new Exception("RO0315ReplenishmentSourceList is not Enabled");
}
return RO0315ReplenishmentSourceList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0315ReplenishmentSourceList(){
try{
return waitForObject(this.PAGE, "RO0315ReplenishmentSourceList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0315ReplenishmentSourceList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0315ReplenishmentSourceList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0315ReplenishmentSourceList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0315ReplenishmentSourceList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_RO0315HPLTextBox(String expectedValue, long millis) throws Exception {
RO0315HPLTextBox.clear();
if(expectedValue.trim().length()>0){
RO0315HPLTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO0315HPLTextBox(){
RO0315HPLTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0315HPLTextBox(){
RO0315HPLTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0315HPLTextBox(){
if (getElement_RO0315HPLTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0315HPLTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0315HPLTextBox()==null) return null;
}
RO0315HPLTextBox.isDisplayed();
return RO0315HPLTextBox;
}

public WebElement verifyEnabled_RO0315HPLTextBox() throws Exception {
try{
RO0315HPLTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0315HPLTextBox.isEnabled()) {
throw new Exception("RO0315HPLTextBox is not Enabled");
}
return RO0315HPLTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0315HPLTextBox(){
try{
return waitForObject(this.PAGE, "RO0315HPLTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0315HPLTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0315HPLTextBox).perform();
RO0315HPLTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_RO0315ProdAltIDTextBox(String expectedValue, long millis) throws Exception {
RO0315ProdAltIDTextBox.clear();
if(expectedValue.trim().length()>0){
RO0315ProdAltIDTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO0315ProdAltIDTextBox(){
RO0315ProdAltIDTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0315ProdAltIDTextBox(){
RO0315ProdAltIDTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0315ProdAltIDTextBox(){
if (getElement_RO0315ProdAltIDTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0315ProdAltIDTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0315ProdAltIDTextBox()==null) return null;
}
RO0315ProdAltIDTextBox.isDisplayed();
return RO0315ProdAltIDTextBox;
}

public WebElement verifyEnabled_RO0315ProdAltIDTextBox() throws Exception {
try{
RO0315ProdAltIDTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0315ProdAltIDTextBox.isEnabled()) {
throw new Exception("RO0315ProdAltIDTextBox is not Enabled");
}
return RO0315ProdAltIDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0315ProdAltIDTextBox(){
try{
return waitForObject(this.PAGE, "RO0315ProdAltIDTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0315ProdAltIDTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0315ProdAltIDTextBox).perform();
RO0315ProdAltIDTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_RO0315LotNumberTextBox(String expectedValue, long millis) throws Exception {
RO0315LotNumberTextBox.clear();
if(expectedValue.trim().length()>0){
RO0315LotNumberTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO0315LotNumberTextBox(){
RO0315LotNumberTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0315LotNumberTextBox(){
RO0315LotNumberTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0315LotNumberTextBox(){
if (getElement_RO0315LotNumberTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0315LotNumberTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0315LotNumberTextBox()==null) return null;
}
RO0315LotNumberTextBox.isDisplayed();
return RO0315LotNumberTextBox;
}

public WebElement verifyEnabled_RO0315LotNumberTextBox() throws Exception {
try{
RO0315LotNumberTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0315LotNumberTextBox.isEnabled()) {
throw new Exception("RO0315LotNumberTextBox is not Enabled");
}
return RO0315LotNumberTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0315LotNumberTextBox(){
try{
return waitForObject(this.PAGE, "RO0315LotNumberTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0315LotNumberTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0315LotNumberTextBox).perform();
RO0315LotNumberTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0350ReportLabel(){
RO0350ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0350ReportLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0350ReportLabel).click(RO0350ReportLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0350ReportLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0350ReportLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0350ReportLabel(){
if (getElement_RO0350ReportLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0350ReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0350ReportLabel()==null) return null;
}
RO0350ReportLabel.isDisplayed();
return RO0350ReportLabel;
}

public WebElement verifyEnabled_RO0350ReportLabel() throws Exception {
try{
RO0350ReportLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0350ReportLabel.isEnabled()) {
throw new Exception("RO0350ReportLabel is not Enabled");
}
return RO0350ReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0350ReportLabel(){
try{
return waitForObject(this.PAGE, "RO0350ReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0350ReportLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0350ReportLabel).perform();
RO0350ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0350ReportOutputExcelRadioButton(String attributeName, String expectedValue){
if(RO0350ReportOutputExcelRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0350ReportOutputExcelRadioButton(){
if (getElement_RO0350ReportOutputExcelRadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0350ReportOutputExcelRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0350ReportOutputExcelRadioButton()==null) return null;
}
RO0350ReportOutputExcelRadioButton.isDisplayed();
return RO0350ReportOutputExcelRadioButton;
}

public WebElement verifyEnabled_RO0350ReportOutputExcelRadioButton() throws Exception {
try{
RO0350ReportOutputExcelRadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0350ReportOutputExcelRadioButton.isEnabled()) {
throw new Exception("RO0350ReportOutputExcelRadioButton is not Enabled");
}
return RO0350ReportOutputExcelRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0350ReportOutputExcelRadioButton(){
try{
return waitForObject(this.PAGE, "RO0350ReportOutputExcelRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0350ReportOutputExcelRadioButton(){
if(!RO0350ReportOutputExcelRadioButton.isSelected()){
RO0350ReportOutputExcelRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0350ReportOutputExcelRadioButton(){
return RO0350ReportOutputExcelRadioButton.isSelected();
}

public boolean verifyAttribute_RO0350ReportOutputExcelDataOnlyRadioButton(String attributeName, String expectedValue){
if(RO0350ReportOutputExcelDataOnlyRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0350ReportOutputExcelDataOnlyRadioButton(){
if (getElement_RO0350ReportOutputExcelDataOnlyRadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0350ReportOutputExcelDataOnlyRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0350ReportOutputExcelDataOnlyRadioButton()==null) return null;
}
RO0350ReportOutputExcelDataOnlyRadioButton.isDisplayed();
return RO0350ReportOutputExcelDataOnlyRadioButton;
}

public WebElement verifyEnabled_RO0350ReportOutputExcelDataOnlyRadioButton() throws Exception {
try{
RO0350ReportOutputExcelDataOnlyRadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0350ReportOutputExcelDataOnlyRadioButton.isEnabled()) {
throw new Exception("RO0350ReportOutputExcelDataOnlyRadioButton is not Enabled");
}
return RO0350ReportOutputExcelDataOnlyRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0350ReportOutputExcelDataOnlyRadioButton(){
try{
return waitForObject(this.PAGE, "RO0350ReportOutputExcelDataOnlyRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0350ReportOutputExcelDataOnlyRadioButton(){
if(!RO0350ReportOutputExcelDataOnlyRadioButton.isSelected()){
RO0350ReportOutputExcelDataOnlyRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0350ReportOutputExcelDataOnlyRadioButton(){
return RO0350ReportOutputExcelDataOnlyRadioButton.isSelected();
}

public void fill_RO0350StartDateTextBox(String expectedValue, long millis) throws Exception {
RO0350StartDateTextBox.clear();
if(expectedValue.trim().length()>0){
RO0350StartDateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO0350StartDateTextBox(){
RO0350StartDateTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0350StartDateTextBox(){
RO0350StartDateTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0350StartDateTextBox(){
if (getElement_RO0350StartDateTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0350StartDateTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0350StartDateTextBox()==null) return null;
}
RO0350StartDateTextBox.isDisplayed();
return RO0350StartDateTextBox;
}

public WebElement verifyEnabled_RO0350StartDateTextBox() throws Exception {
try{
RO0350StartDateTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0350StartDateTextBox.isEnabled()) {
throw new Exception("RO0350StartDateTextBox is not Enabled");
}
return RO0350StartDateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0350StartDateTextBox(){
try{
return waitForObject(this.PAGE, "RO0350StartDateTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0350StartDateTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0350StartDateTextBox).perform();
RO0350StartDateTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_RO0350EndDateTextBox(String expectedValue, long millis) throws Exception {
RO0350EndDateTextBox.clear();
if(expectedValue.trim().length()>0){
RO0350EndDateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO0350EndDateTextBox(){
RO0350EndDateTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0350EndDateTextBox(){
RO0350EndDateTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0350EndDateTextBox(){
if (getElement_RO0350EndDateTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0350EndDateTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0350EndDateTextBox()==null) return null;
}
RO0350EndDateTextBox.isDisplayed();
return RO0350EndDateTextBox;
}

public WebElement verifyEnabled_RO0350EndDateTextBox() throws Exception {
try{
RO0350EndDateTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0350EndDateTextBox.isEnabled()) {
throw new Exception("RO0350EndDateTextBox is not Enabled");
}
return RO0350EndDateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0350EndDateTextBox(){
try{
return waitForObject(this.PAGE, "RO0350EndDateTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0350EndDateTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0350EndDateTextBox).perform();
RO0350EndDateTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0365ReportLabel(){
RO0365ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0365ReportLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0365ReportLabel).click(RO0365ReportLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0365ReportLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0365ReportLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0365ReportLabel(){
if (getElement_RO0365ReportLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0365ReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0365ReportLabel()==null) return null;
}
RO0365ReportLabel.isDisplayed();
return RO0365ReportLabel;
}

public WebElement verifyEnabled_RO0365ReportLabel() throws Exception {
try{
RO0365ReportLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0365ReportLabel.isEnabled()) {
throw new Exception("RO0365ReportLabel is not Enabled");
}
return RO0365ReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0365ReportLabel(){
try{
return waitForObject(this.PAGE, "RO0365ReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0365ReportLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0365ReportLabel).perform();
RO0365ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0365ReportOutputExcelRadioButton(String attributeName, String expectedValue){
if(RO0365ReportOutputExcelRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0365ReportOutputExcelRadioButton(){
if (getElement_RO0365ReportOutputExcelRadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0365ReportOutputExcelRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0365ReportOutputExcelRadioButton()==null) return null;
}
RO0365ReportOutputExcelRadioButton.isDisplayed();
return RO0365ReportOutputExcelRadioButton;
}

public WebElement verifyEnabled_RO0365ReportOutputExcelRadioButton() throws Exception {
try{
RO0365ReportOutputExcelRadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0365ReportOutputExcelRadioButton.isEnabled()) {
throw new Exception("RO0365ReportOutputExcelRadioButton is not Enabled");
}
return RO0365ReportOutputExcelRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0365ReportOutputExcelRadioButton(){
try{
return waitForObject(this.PAGE, "RO0365ReportOutputExcelRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0365ReportOutputExcelRadioButton(){
if(!RO0365ReportOutputExcelRadioButton.isSelected()){
RO0365ReportOutputExcelRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0365ReportOutputExcelRadioButton(){
return RO0365ReportOutputExcelRadioButton.isSelected();
}

public boolean verifyAttribute_RO0365ReportOutputExcelDataOnlyRadioButton(String attributeName, String expectedValue){
if(RO0365ReportOutputExcelDataOnlyRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0365ReportOutputExcelDataOnlyRadioButton(){
if (getElement_RO0365ReportOutputExcelDataOnlyRadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0365ReportOutputExcelDataOnlyRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0365ReportOutputExcelDataOnlyRadioButton()==null) return null;
}
RO0365ReportOutputExcelDataOnlyRadioButton.isDisplayed();
return RO0365ReportOutputExcelDataOnlyRadioButton;
}

public WebElement verifyEnabled_RO0365ReportOutputExcelDataOnlyRadioButton() throws Exception {
try{
RO0365ReportOutputExcelDataOnlyRadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0365ReportOutputExcelDataOnlyRadioButton.isEnabled()) {
throw new Exception("RO0365ReportOutputExcelDataOnlyRadioButton is not Enabled");
}
return RO0365ReportOutputExcelDataOnlyRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0365ReportOutputExcelDataOnlyRadioButton(){
try{
return waitForObject(this.PAGE, "RO0365ReportOutputExcelDataOnlyRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0365ReportOutputExcelDataOnlyRadioButton(){
if(!RO0365ReportOutputExcelDataOnlyRadioButton.isSelected()){
RO0365ReportOutputExcelDataOnlyRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0365ReportOutputExcelDataOnlyRadioButton(){
return RO0365ReportOutputExcelDataOnlyRadioButton.isSelected();
}

public void fill_RO0365StartDateTextBox(String expectedValue, long millis) throws Exception {
RO0365StartDateTextBox.clear();
if(expectedValue.trim().length()>0){
RO0365StartDateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO0365StartDateTextBox(){
RO0365StartDateTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0365StartDateTextBox(){
RO0365StartDateTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0365StartDateTextBox(){
if (getElement_RO0365StartDateTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0365StartDateTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0365StartDateTextBox()==null) return null;
}
RO0365StartDateTextBox.isDisplayed();
return RO0365StartDateTextBox;
}

public WebElement verifyEnabled_RO0365StartDateTextBox() throws Exception {
try{
RO0365StartDateTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0365StartDateTextBox.isEnabled()) {
throw new Exception("RO0365StartDateTextBox is not Enabled");
}
return RO0365StartDateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0365StartDateTextBox(){
try{
return waitForObject(this.PAGE, "RO0365StartDateTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0365StartDateTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0365StartDateTextBox).perform();
RO0365StartDateTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_RO0365EndDateTextBox(String expectedValue, long millis) throws Exception {
RO0365EndDateTextBox.clear();
if(expectedValue.trim().length()>0){
RO0365EndDateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO0365EndDateTextBox(){
RO0365EndDateTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0365EndDateTextBox(){
RO0365EndDateTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0365EndDateTextBox(){
if (getElement_RO0365EndDateTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0365EndDateTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0365EndDateTextBox()==null) return null;
}
RO0365EndDateTextBox.isDisplayed();
return RO0365EndDateTextBox;
}

public WebElement verifyEnabled_RO0365EndDateTextBox() throws Exception {
try{
RO0365EndDateTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0365EndDateTextBox.isEnabled()) {
throw new Exception("RO0365EndDateTextBox is not Enabled");
}
return RO0365EndDateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0365EndDateTextBox(){
try{
return waitForObject(this.PAGE, "RO0365EndDateTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0365EndDateTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0365EndDateTextBox).perform();
RO0365EndDateTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0365PanoramaUserLabel(){
RO0365PanoramaUserLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0365PanoramaUserLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0365PanoramaUserLabel).click(RO0365PanoramaUserLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0365PanoramaUserLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0365PanoramaUserLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0365PanoramaUserLabel(){
if (getElement_RO0365PanoramaUserLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0365PanoramaUserLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0365PanoramaUserLabel()==null) return null;
}
RO0365PanoramaUserLabel.isDisplayed();
return RO0365PanoramaUserLabel;
}

public WebElement verifyEnabled_RO0365PanoramaUserLabel() throws Exception {
try{
RO0365PanoramaUserLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0365PanoramaUserLabel.isEnabled()) {
throw new Exception("RO0365PanoramaUserLabel is not Enabled");
}
return RO0365PanoramaUserLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0365PanoramaUserLabel(){
try{
return waitForObject(this.PAGE, "RO0365PanoramaUserLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0365PanoramaUserLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0365PanoramaUserLabel).perform();
RO0365PanoramaUserLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0365PanoramaUserList(String attributeName, String expectedValue){
if(RO0365PanoramaUserList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0365PanoramaUserList(){
if (getElement_RO0365PanoramaUserList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0365PanoramaUserList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0365PanoramaUserList()==null) return null;
}
RO0365PanoramaUserList.isDisplayed();
return RO0365PanoramaUserList;
}

public WebElement verifyEnabled_RO0365PanoramaUserList() throws Exception {
try{
RO0365PanoramaUserList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0365PanoramaUserList.isEnabled()) {
throw new Exception("RO0365PanoramaUserList is not Enabled");
}
return RO0365PanoramaUserList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0365PanoramaUserList(){
try{
return waitForObject(this.PAGE, "RO0365PanoramaUserList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0365PanoramaUserList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0365PanoramaUserList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0365PanoramaUserList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0365PanoramaUserList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0370ReportLabel(){
RO0370ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0370ReportLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0370ReportLabel).click(RO0370ReportLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0370ReportLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0370ReportLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0370ReportLabel(){
if (getElement_RO0370ReportLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0370ReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0370ReportLabel()==null) return null;
}
RO0370ReportLabel.isDisplayed();
return RO0370ReportLabel;
}

public WebElement verifyEnabled_RO0370ReportLabel() throws Exception {
try{
RO0370ReportLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0370ReportLabel.isEnabled()) {
throw new Exception("RO0370ReportLabel is not Enabled");
}
return RO0370ReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0370ReportLabel(){
try{
return waitForObject(this.PAGE, "RO0370ReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0370ReportLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0370ReportLabel).perform();
RO0370ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0370ReportOutputPDFRadioButton(String attributeName, String expectedValue){
if(RO0370ReportOutputPDFRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0370ReportOutputPDFRadioButton(){
if (getElement_RO0370ReportOutputPDFRadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0370ReportOutputPDFRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0370ReportOutputPDFRadioButton()==null) return null;
}
RO0370ReportOutputPDFRadioButton.isDisplayed();
return RO0370ReportOutputPDFRadioButton;
}

public WebElement verifyEnabled_RO0370ReportOutputPDFRadioButton() throws Exception {
try{
RO0370ReportOutputPDFRadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0370ReportOutputPDFRadioButton.isEnabled()) {
throw new Exception("RO0370ReportOutputPDFRadioButton is not Enabled");
}
return RO0370ReportOutputPDFRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0370ReportOutputPDFRadioButton(){
try{
return waitForObject(this.PAGE, "RO0370ReportOutputPDFRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0370ReportOutputPDFRadioButton(){
if(!RO0370ReportOutputPDFRadioButton.isSelected()){
RO0370ReportOutputPDFRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0370AvailableCatalogueCategoryList(){
if (getElement_RO0370AvailableCatalogueCategoryList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0370AvailableCatalogueCategoryList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0370AvailableCatalogueCategoryList()==null) return null;
}
RO0370AvailableCatalogueCategoryList.isDisplayed();
return RO0370AvailableCatalogueCategoryList;
}

public WebElement verifyEnabled_RO0370AvailableCatalogueCategoryList() throws Exception {
try{
RO0370AvailableCatalogueCategoryList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0370AvailableCatalogueCategoryList.isEnabled()) {
throw new Exception("RO0370AvailableCatalogueCategoryList is not Enabled");
}
return RO0370AvailableCatalogueCategoryList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0370AvailableCatalogueCategoryList(){
try{
return waitForObject(this.PAGE, "RO0370AvailableCatalogueCategoryList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0370AvailableCatalogueCategoryList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0370AvailableCatalogueCategoryList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0370AvailableCatalogueCategoryList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0370AvailableCatalogueCategoryList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0370SelectedCatalogueCategoryList(String attributeName, String expectedValue){
if(RO0370SelectedCatalogueCategoryList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0370SelectedCatalogueCategoryList(){
if (getElement_RO0370SelectedCatalogueCategoryList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0370SelectedCatalogueCategoryList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0370SelectedCatalogueCategoryList()==null) return null;
}
RO0370SelectedCatalogueCategoryList.isDisplayed();
return RO0370SelectedCatalogueCategoryList;
}

public WebElement verifyEnabled_RO0370SelectedCatalogueCategoryList() throws Exception {
try{
RO0370SelectedCatalogueCategoryList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0370SelectedCatalogueCategoryList.isEnabled()) {
throw new Exception("RO0370SelectedCatalogueCategoryList is not Enabled");
}
return RO0370SelectedCatalogueCategoryList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0370SelectedCatalogueCategoryList(){
try{
return waitForObject(this.PAGE, "RO0370SelectedCatalogueCategoryList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0370SelectedCatalogueCategoryList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0370SelectedCatalogueCategoryList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0370SelectedCatalogueCategoryList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0370SelectedCatalogueCategoryList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0370SelecteAllCatalogueCategoryButton(){
RO0370SelecteAllCatalogueCategoryButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0370SelecteAllCatalogueCategoryButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0370SelecteAllCatalogueCategoryButton).click(RO0370SelecteAllCatalogueCategoryButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0370SelecteAllCatalogueCategoryButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0370SelecteAllCatalogueCategoryButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0370SelecteAllCatalogueCategoryButton(String attributeName, String expectedValue){
if(RO0370SelecteAllCatalogueCategoryButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0370SelecteAllCatalogueCategoryButton(){
if (getElement_RO0370SelecteAllCatalogueCategoryButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0370SelecteAllCatalogueCategoryButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0370SelecteAllCatalogueCategoryButton()==null) return null;
}
RO0370SelecteAllCatalogueCategoryButton.isDisplayed();
return RO0370SelecteAllCatalogueCategoryButton;
}

public WebElement verifyEnabled_RO0370SelecteAllCatalogueCategoryButton() throws Exception {
try{
RO0370SelecteAllCatalogueCategoryButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0370SelecteAllCatalogueCategoryButton.isEnabled()) {
throw new Exception("RO0370SelecteAllCatalogueCategoryButton is not Enabled");
}
return RO0370SelecteAllCatalogueCategoryButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0370SelecteAllCatalogueCategoryButton(){
try{
return waitForObject(this.PAGE, "RO0370SelecteAllCatalogueCategoryButton");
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

public WebElement verifyPresent_RO0370AvailableContractStatusList(){
if (getElement_RO0370AvailableContractStatusList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0370AvailableContractStatusList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0370AvailableContractStatusList()==null) return null;
}
RO0370AvailableContractStatusList.isDisplayed();
return RO0370AvailableContractStatusList;
}

public WebElement verifyEnabled_RO0370AvailableContractStatusList() throws Exception {
try{
RO0370AvailableContractStatusList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0370AvailableContractStatusList.isEnabled()) {
throw new Exception("RO0370AvailableContractStatusList is not Enabled");
}
return RO0370AvailableContractStatusList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0370AvailableContractStatusList(){
try{
return waitForObject(this.PAGE, "RO0370AvailableContractStatusList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0370AvailableContractStatusList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0370AvailableContractStatusList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0370AvailableContractStatusList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0370AvailableContractStatusList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0370SelectedContractStatusList(String attributeName, String expectedValue){
if(RO0370SelectedContractStatusList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0370SelectedContractStatusList(){
if (getElement_RO0370SelectedContractStatusList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0370SelectedContractStatusList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0370SelectedContractStatusList()==null) return null;
}
RO0370SelectedContractStatusList.isDisplayed();
return RO0370SelectedContractStatusList;
}

public WebElement verifyEnabled_RO0370SelectedContractStatusList() throws Exception {
try{
RO0370SelectedContractStatusList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0370SelectedContractStatusList.isEnabled()) {
throw new Exception("RO0370SelectedContractStatusList is not Enabled");
}
return RO0370SelectedContractStatusList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0370SelectedContractStatusList(){
try{
return waitForObject(this.PAGE, "RO0370SelectedContractStatusList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0370SelectedContractStatusList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0370SelectedContractStatusList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0370SelectedContractStatusList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0370SelectedContractStatusList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0370SelecteAllContractStatusButton(){
RO0370SelecteAllContractStatusButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0370SelecteAllContractStatusButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0370SelecteAllContractStatusButton).click(RO0370SelecteAllContractStatusButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0370SelecteAllContractStatusButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0370SelecteAllContractStatusButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0370SelecteAllContractStatusButton(String attributeName, String expectedValue){
if(RO0370SelecteAllContractStatusButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0370SelecteAllContractStatusButton(){
if (getElement_RO0370SelecteAllContractStatusButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0370SelecteAllContractStatusButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0370SelecteAllContractStatusButton()==null) return null;
}
RO0370SelecteAllContractStatusButton.isDisplayed();
return RO0370SelecteAllContractStatusButton;
}

public WebElement verifyEnabled_RO0370SelecteAllContractStatusButton() throws Exception {
try{
RO0370SelecteAllContractStatusButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0370SelecteAllContractStatusButton.isEnabled()) {
throw new Exception("RO0370SelecteAllContractStatusButton is not Enabled");
}
return RO0370SelecteAllContractStatusButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0370SelecteAllContractStatusButton(){
try{
return waitForObject(this.PAGE, "RO0370SelecteAllContractStatusButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RO0374ReportLabel(){
RO0374ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0374ReportLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0374ReportLabel).click(RO0374ReportLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0374ReportLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0374ReportLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0374ReportLabel(){
if (getElement_RO0374ReportLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0374ReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0374ReportLabel()==null) return null;
}
RO0374ReportLabel.isDisplayed();
return RO0374ReportLabel;
}

public WebElement verifyEnabled_RO0374ReportLabel() throws Exception {
try{
RO0374ReportLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0374ReportLabel.isEnabled()) {
throw new Exception("RO0374ReportLabel is not Enabled");
}
return RO0374ReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0374ReportLabel(){
try{
return waitForObject(this.PAGE, "RO0374ReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0374ReportLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0374ReportLabel).perform();
RO0374ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0374ReportOutputPDFRadioButton(String attributeName, String expectedValue){
if(RO0374ReportOutputPDFRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0374ReportOutputPDFRadioButton(){
if (getElement_RO0374ReportOutputPDFRadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0374ReportOutputPDFRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0374ReportOutputPDFRadioButton()==null) return null;
}
RO0374ReportOutputPDFRadioButton.isDisplayed();
return RO0374ReportOutputPDFRadioButton;
}

public WebElement verifyEnabled_RO0374ReportOutputPDFRadioButton() throws Exception {
try{
RO0374ReportOutputPDFRadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0374ReportOutputPDFRadioButton.isEnabled()) {
throw new Exception("RO0374ReportOutputPDFRadioButton is not Enabled");
}
return RO0374ReportOutputPDFRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0374ReportOutputPDFRadioButton(){
try{
return waitForObject(this.PAGE, "RO0374ReportOutputPDFRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0374ReportOutputPDFRadioButton(){
if(!RO0374ReportOutputPDFRadioButton.isSelected()){
RO0374ReportOutputPDFRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public  void clear_RO0374ASCIDTextBox(){
RO0374ASCIDTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0374ASCIDTextBox(){
RO0374ASCIDTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0374ASCIDTextBox(){
if (getElement_RO0374ASCIDTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0374ASCIDTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0374ASCIDTextBox()==null) return null;
}
RO0374ASCIDTextBox.isDisplayed();
return RO0374ASCIDTextBox;
}

public WebElement verifyEnabled_RO0374ASCIDTextBox() throws Exception {
try{
RO0374ASCIDTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0374ASCIDTextBox.isEnabled()) {
throw new Exception("RO0374ASCIDTextBox is not Enabled");
}
return RO0374ASCIDTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0374ASCIDTextBox(){
try{
return waitForObject(this.PAGE, "RO0374ASCIDTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0374ASCIDTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0374ASCIDTextBox).perform();
RO0374ASCIDTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0380ReportLabel(){
RO0380ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0380ReportLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0380ReportLabel).click(RO0380ReportLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0380ReportLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0380ReportLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0380ReportLabel(){
if (getElement_RO0380ReportLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0380ReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0380ReportLabel()==null) return null;
}
RO0380ReportLabel.isDisplayed();
return RO0380ReportLabel;
}

public WebElement verifyEnabled_RO0380ReportLabel() throws Exception {
try{
RO0380ReportLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0380ReportLabel.isEnabled()) {
throw new Exception("RO0380ReportLabel is not Enabled");
}
return RO0380ReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0380ReportLabel(){
try{
return waitForObject(this.PAGE, "RO0380ReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0380ReportLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0380ReportLabel).perform();
RO0380ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0380ReportOutputPDFRadioButton(String attributeName, String expectedValue){
if(RO0380ReportOutputPDFRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0380ReportOutputPDFRadioButton(){
if (getElement_RO0380ReportOutputPDFRadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0380ReportOutputPDFRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0380ReportOutputPDFRadioButton()==null) return null;
}
RO0380ReportOutputPDFRadioButton.isDisplayed();
return RO0380ReportOutputPDFRadioButton;
}

public WebElement verifyEnabled_RO0380ReportOutputPDFRadioButton() throws Exception {
try{
RO0380ReportOutputPDFRadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0380ReportOutputPDFRadioButton.isEnabled()) {
throw new Exception("RO0380ReportOutputPDFRadioButton is not Enabled");
}
return RO0380ReportOutputPDFRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0380ReportOutputPDFRadioButton(){
try{
return waitForObject(this.PAGE, "RO0380ReportOutputPDFRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0380ReportOutputPDFRadioButton(){
if(!RO0380ReportOutputPDFRadioButton.isSelected()){
RO0380ReportOutputPDFRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0380ReportOutputPDFRadioButton(){
return RO0380ReportOutputPDFRadioButton.isSelected();
}

public void click_RO0380IncludeHPLLabel(){
RO0380IncludeHPLLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0380IncludeHPLLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0380IncludeHPLLabel).click(RO0380IncludeHPLLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0380IncludeHPLLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0380IncludeHPLLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0380IncludeHPLLabel(){
if (getElement_RO0380IncludeHPLLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0380IncludeHPLLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0380IncludeHPLLabel()==null) return null;
}
RO0380IncludeHPLLabel.isDisplayed();
return RO0380IncludeHPLLabel;
}

public WebElement verifyEnabled_RO0380IncludeHPLLabel() throws Exception {
try{
RO0380IncludeHPLLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0380IncludeHPLLabel.isEnabled()) {
throw new Exception("RO0380IncludeHPLLabel is not Enabled");
}
return RO0380IncludeHPLLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0380IncludeHPLLabel(){
try{
return waitForObject(this.PAGE, "RO0380IncludeHPLLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0380IncludeHPLLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0380IncludeHPLLabel).perform();
RO0380IncludeHPLLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0380IncludeHPLList(String attributeName, String expectedValue){
if(RO0380IncludeHPLList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0380IncludeHPLList(){
if (getElement_RO0380IncludeHPLList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0380IncludeHPLList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0380IncludeHPLList()==null) return null;
}
RO0380IncludeHPLList.isDisplayed();
return RO0380IncludeHPLList;
}

public WebElement verifyEnabled_RO0380IncludeHPLList() throws Exception {
try{
RO0380IncludeHPLList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0380IncludeHPLList.isEnabled()) {
throw new Exception("RO0380IncludeHPLList is not Enabled");
}
return RO0380IncludeHPLList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0380IncludeHPLList(){
try{
return waitForObject(this.PAGE, "RO0380IncludeHPLList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0380IncludeHPLList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0380IncludeHPLList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0380IncludeHPLList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0380IncludeHPLList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0385ReportLabel(){
RO0385ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0385ReportLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0385ReportLabel).click(RO0385ReportLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0385ReportLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0385ReportLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0385ReportLabel(){
if (getElement_RO0385ReportLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0385ReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0385ReportLabel()==null) return null;
}
RO0385ReportLabel.isDisplayed();
return RO0385ReportLabel;
}

public WebElement verifyEnabled_RO0385ReportLabel() throws Exception {
try{
RO0385ReportLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0385ReportLabel.isEnabled()) {
throw new Exception("RO0385ReportLabel is not Enabled");
}
return RO0385ReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0385ReportLabel(){
try{
return waitForObject(this.PAGE, "RO0385ReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0385ReportLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0385ReportLabel).perform();
RO0385ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0385ReportOutputPDFRadioButton(String attributeName, String expectedValue){
if(RO0385ReportOutputPDFRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0385ReportOutputPDFRadioButton(){
if (getElement_RO0385ReportOutputPDFRadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0385ReportOutputPDFRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0385ReportOutputPDFRadioButton()==null) return null;
}
RO0385ReportOutputPDFRadioButton.isDisplayed();
return RO0385ReportOutputPDFRadioButton;
}

public WebElement verifyEnabled_RO0385ReportOutputPDFRadioButton() throws Exception {
try{
RO0385ReportOutputPDFRadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0385ReportOutputPDFRadioButton.isEnabled()) {
throw new Exception("RO0385ReportOutputPDFRadioButton is not Enabled");
}
return RO0385ReportOutputPDFRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0385ReportOutputPDFRadioButton(){
try{
return waitForObject(this.PAGE, "RO0385ReportOutputPDFRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0385ReportOutputPDFRadioButton(){
if(!RO0385ReportOutputPDFRadioButton.isSelected()){
RO0385ReportOutputPDFRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0385ReportOutputPDFRadioButton(){
return RO0385ReportOutputPDFRadioButton.isSelected();
}

public void click_RO0385ManufacturerLabel(){
RO0385ManufacturerLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0385ManufacturerLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0385ManufacturerLabel).click(RO0385ManufacturerLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0385ManufacturerLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0385ManufacturerLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0385ManufacturerLabel(){
if (getElement_RO0385ManufacturerLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0385ManufacturerLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0385ManufacturerLabel()==null) return null;
}
RO0385ManufacturerLabel.isDisplayed();
return RO0385ManufacturerLabel;
}

public WebElement verifyEnabled_RO0385ManufacturerLabel() throws Exception {
try{
RO0385ManufacturerLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0385ManufacturerLabel.isEnabled()) {
throw new Exception("RO0385ManufacturerLabel is not Enabled");
}
return RO0385ManufacturerLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0385ManufacturerLabel(){
try{
return waitForObject(this.PAGE, "RO0385ManufacturerLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0385ManufacturerLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0385ManufacturerLabel).perform();
RO0385ManufacturerLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0385ManufacturerList(String attributeName, String expectedValue){
if(RO0385ManufacturerList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0385ManufacturerList(){
if (getElement_RO0385ManufacturerList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0385ManufacturerList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0385ManufacturerList()==null) return null;
}
RO0385ManufacturerList.isDisplayed();
return RO0385ManufacturerList;
}

public WebElement verifyEnabled_RO0385ManufacturerList() throws Exception {
try{
RO0385ManufacturerList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0385ManufacturerList.isEnabled()) {
throw new Exception("RO0385ManufacturerList is not Enabled");
}
return RO0385ManufacturerList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0385ManufacturerList(){
try{
return waitForObject(this.PAGE, "RO0385ManufacturerList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0385ManufacturerList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0385ManufacturerList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0385ManufacturerList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0385ManufacturerList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0385HPLTypeLabel(){
RO0385HPLTypeLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0385HPLTypeLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0385HPLTypeLabel).click(RO0385HPLTypeLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0385HPLTypeLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0385HPLTypeLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0385HPLTypeLabel(){
if (getElement_RO0385HPLTypeLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0385HPLTypeLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0385HPLTypeLabel()==null) return null;
}
RO0385HPLTypeLabel.isDisplayed();
return RO0385HPLTypeLabel;
}

public WebElement verifyEnabled_RO0385HPLTypeLabel() throws Exception {
try{
RO0385HPLTypeLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0385HPLTypeLabel.isEnabled()) {
throw new Exception("RO0385HPLTypeLabel is not Enabled");
}
return RO0385HPLTypeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0385HPLTypeLabel(){
try{
return waitForObject(this.PAGE, "RO0385HPLTypeLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0385HPLTypeLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0385HPLTypeLabel).perform();
RO0385HPLTypeLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0385HPLTypeList(String attributeName, String expectedValue){
if(RO0385HPLTypeList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0385HPLTypeList(){
if (getElement_RO0385HPLTypeList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0385HPLTypeList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0385HPLTypeList()==null) return null;
}
RO0385HPLTypeList.isDisplayed();
return RO0385HPLTypeList;
}

public WebElement verifyEnabled_RO0385HPLTypeList() throws Exception {
try{
RO0385HPLTypeList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0385HPLTypeList.isEnabled()) {
throw new Exception("RO0385HPLTypeList is not Enabled");
}
return RO0385HPLTypeList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0385HPLTypeList(){
try{
return waitForObject(this.PAGE, "RO0385HPLTypeList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0385HPLTypeList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0385HPLTypeList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0385HPLTypeList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0385HPLTypeList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0385AvailableTradeNameList(String attributeName, String expectedValue){
if(RO0385AvailableTradeNameList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0385AvailableTradeNameList(){
if (getElement_RO0385AvailableTradeNameList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0385AvailableTradeNameList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0385AvailableTradeNameList()==null) return null;
}
RO0385AvailableTradeNameList.isDisplayed();
return RO0385AvailableTradeNameList;
}

public WebElement verifyEnabled_RO0385AvailableTradeNameList() throws Exception {
try{
RO0385AvailableTradeNameList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0385AvailableTradeNameList.isEnabled()) {
throw new Exception("RO0385AvailableTradeNameList is not Enabled");
}
return RO0385AvailableTradeNameList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0385AvailableTradeNameList(){
try{
return waitForObject(this.PAGE, "RO0385AvailableTradeNameList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0385AvailableTradeNameList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0385AvailableTradeNameList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0385AvailableTradeNameList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0385AvailableTradeNameList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0385SelectedTradeNameList(String attributeName, String expectedValue){
if(RO0385SelectedTradeNameList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0385SelectedTradeNameList(){
if (getElement_RO0385SelectedTradeNameList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0385SelectedTradeNameList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0385SelectedTradeNameList()==null) return null;
}
RO0385SelectedTradeNameList.isDisplayed();
return RO0385SelectedTradeNameList;
}

public WebElement verifyEnabled_RO0385SelectedTradeNameList() throws Exception {
try{
RO0385SelectedTradeNameList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0385SelectedTradeNameList.isEnabled()) {
throw new Exception("RO0385SelectedTradeNameList is not Enabled");
}
return RO0385SelectedTradeNameList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0385SelectedTradeNameList(){
try{
return waitForObject(this.PAGE, "RO0385SelectedTradeNameList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0385SelectedTradeNameList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0385SelectedTradeNameList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0385SelectedTradeNameList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0385SelectedTradeNameList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0385SelecteAllTradeNameButton(){
RO0385SelecteAllTradeNameButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0385SelecteAllTradeNameButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0385SelecteAllTradeNameButton).click(RO0385SelecteAllTradeNameButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0385SelecteAllTradeNameButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0385SelecteAllTradeNameButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0385SelecteAllTradeNameButton(String attributeName, String expectedValue){
if(RO0385SelecteAllTradeNameButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0385SelecteAllTradeNameButton(){
if (getElement_RO0385SelecteAllTradeNameButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0385SelecteAllTradeNameButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0385SelecteAllTradeNameButton()==null) return null;
}
RO0385SelecteAllTradeNameButton.isDisplayed();
return RO0385SelecteAllTradeNameButton;
}

public WebElement verifyEnabled_RO0385SelecteAllTradeNameButton() throws Exception {
try{
RO0385SelecteAllTradeNameButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0385SelecteAllTradeNameButton.isEnabled()) {
throw new Exception("RO0385SelecteAllTradeNameButton is not Enabled");
}
return RO0385SelecteAllTradeNameButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0385SelecteAllTradeNameButton(){
try{
return waitForObject(this.PAGE, "RO0385SelecteAllTradeNameButton");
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

public  void clear_RO0385NotesTextBox(){
RO0385NotesTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0385NotesTextBox(){
RO0385NotesTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0385NotesTextBox(){
if (getElement_RO0385NotesTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0385NotesTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0385NotesTextBox()==null) return null;
}
RO0385NotesTextBox.isDisplayed();
return RO0385NotesTextBox;
}

public WebElement verifyEnabled_RO0385NotesTextBox() throws Exception {
try{
RO0385NotesTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0385NotesTextBox.isEnabled()) {
throw new Exception("RO0385NotesTextBox is not Enabled");
}
return RO0385NotesTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0385NotesTextBox(){
try{
return waitForObject(this.PAGE, "RO0385NotesTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0385NotesTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0385NotesTextBox).perform();
RO0385NotesTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0385LotStatusLabel(){
RO0385LotStatusLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0385LotStatusLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0385LotStatusLabel).click(RO0385LotStatusLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0385LotStatusLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0385LotStatusLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0385LotStatusLabel(){
if (getElement_RO0385LotStatusLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0385LotStatusLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0385LotStatusLabel()==null) return null;
}
RO0385LotStatusLabel.isDisplayed();
return RO0385LotStatusLabel;
}

public WebElement verifyEnabled_RO0385LotStatusLabel() throws Exception {
try{
RO0385LotStatusLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0385LotStatusLabel.isEnabled()) {
throw new Exception("RO0385LotStatusLabel is not Enabled");
}
return RO0385LotStatusLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0385LotStatusLabel(){
try{
return waitForObject(this.PAGE, "RO0385LotStatusLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0385LotStatusLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0385LotStatusLabel).perform();
RO0385LotStatusLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0385LotStatusList(String attributeName, String expectedValue){
if(RO0385LotStatusList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0385LotStatusList(){
if (getElement_RO0385LotStatusList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0385LotStatusList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0385LotStatusList()==null) return null;
}
RO0385LotStatusList.isDisplayed();
return RO0385LotStatusList;
}

public WebElement verifyEnabled_RO0385LotStatusList() throws Exception {
try{
RO0385LotStatusList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0385LotStatusList.isEnabled()) {
throw new Exception("RO0385LotStatusList is not Enabled");
}
return RO0385LotStatusList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0385LotStatusList(){
try{
return waitForObject(this.PAGE, "RO0385LotStatusList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0385LotStatusList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0385LotStatusList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0385LotStatusList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0385LotStatusList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0387ReportLabel(){
RO0387ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0387ReportLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0387ReportLabel).click(RO0387ReportLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0387ReportLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0387ReportLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0387ReportLabel(){
if (getElement_RO0387ReportLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0387ReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0387ReportLabel()==null) return null;
}
RO0387ReportLabel.isDisplayed();
return RO0387ReportLabel;
}

public WebElement verifyEnabled_RO0387ReportLabel() throws Exception {
try{
RO0387ReportLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0387ReportLabel.isEnabled()) {
throw new Exception("RO0387ReportLabel is not Enabled");
}
return RO0387ReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0387ReportLabel(){
try{
return waitForObject(this.PAGE, "RO0387ReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0387ReportLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0387ReportLabel).perform();
RO0387ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0387ReportOutputPDFRadioButton(String attributeName, String expectedValue){
if(RO0387ReportOutputPDFRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0387ReportOutputPDFRadioButton(){
if (getElement_RO0387ReportOutputPDFRadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0387ReportOutputPDFRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0387ReportOutputPDFRadioButton()==null) return null;
}
RO0387ReportOutputPDFRadioButton.isDisplayed();
return RO0387ReportOutputPDFRadioButton;
}

public WebElement verifyEnabled_RO0387ReportOutputPDFRadioButton() throws Exception {
try{
RO0387ReportOutputPDFRadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0387ReportOutputPDFRadioButton.isEnabled()) {
throw new Exception("RO0387ReportOutputPDFRadioButton is not Enabled");
}
return RO0387ReportOutputPDFRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0387ReportOutputPDFRadioButton(){
try{
return waitForObject(this.PAGE, "RO0387ReportOutputPDFRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0387ReportOutputPDFRadioButton(){
if(!RO0387ReportOutputPDFRadioButton.isSelected()){
RO0387ReportOutputPDFRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public  void clear_RO0387StartDateTextBox(){
RO0387StartDateTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0387StartDateTextBox(){
RO0387StartDateTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0387StartDateTextBox(){
if (getElement_RO0387StartDateTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0387StartDateTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0387StartDateTextBox()==null) return null;
}
RO0387StartDateTextBox.isDisplayed();
return RO0387StartDateTextBox;
}

public WebElement verifyEnabled_RO0387StartDateTextBox() throws Exception {
try{
RO0387StartDateTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0387StartDateTextBox.isEnabled()) {
throw new Exception("RO0387StartDateTextBox is not Enabled");
}
return RO0387StartDateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0387StartDateTextBox(){
try{
return waitForObject(this.PAGE, "RO0387StartDateTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0387StartDateTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0387StartDateTextBox).perform();
RO0387StartDateTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_RO0387EndDateTextBox(String expectedValue, long millis) throws Exception {
RO0387EndDateTextBox.clear();
if(expectedValue.trim().length()>0){
RO0387EndDateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO0387EndDateTextBox(){
RO0387EndDateTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0387EndDateTextBox(){
RO0387EndDateTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0387EndDateTextBox(){
if (getElement_RO0387EndDateTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0387EndDateTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0387EndDateTextBox()==null) return null;
}
RO0387EndDateTextBox.isDisplayed();
return RO0387EndDateTextBox;
}

public WebElement verifyEnabled_RO0387EndDateTextBox() throws Exception {
try{
RO0387EndDateTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0387EndDateTextBox.isEnabled()) {
throw new Exception("RO0387EndDateTextBox is not Enabled");
}
return RO0387EndDateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0387EndDateTextBox(){
try{
return waitForObject(this.PAGE, "RO0387EndDateTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0387EndDateTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0387EndDateTextBox).perform();
RO0387EndDateTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0390ReportLabel(){
RO0390ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0390ReportLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0390ReportLabel).click(RO0390ReportLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0390ReportLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0390ReportLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0390ReportLabel(){
if (getElement_RO0390ReportLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0390ReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0390ReportLabel()==null) return null;
}
RO0390ReportLabel.isDisplayed();
return RO0390ReportLabel;
}

public WebElement verifyEnabled_RO0390ReportLabel() throws Exception {
try{
RO0390ReportLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0390ReportLabel.isEnabled()) {
throw new Exception("RO0390ReportLabel is not Enabled");
}
return RO0390ReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0390ReportLabel(){
try{
return waitForObject(this.PAGE, "RO0390ReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0390ReportLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0390ReportLabel).perform();
RO0390ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0390ReportOutputExcelRadioButton(String attributeName, String expectedValue){
if(RO0390ReportOutputExcelRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0390ReportOutputExcelRadioButton(){
if (getElement_RO0390ReportOutputExcelRadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0390ReportOutputExcelRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0390ReportOutputExcelRadioButton()==null) return null;
}
RO0390ReportOutputExcelRadioButton.isDisplayed();
return RO0390ReportOutputExcelRadioButton;
}

public WebElement verifyEnabled_RO0390ReportOutputExcelRadioButton() throws Exception {
try{
RO0390ReportOutputExcelRadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0390ReportOutputExcelRadioButton.isEnabled()) {
throw new Exception("RO0390ReportOutputExcelRadioButton is not Enabled");
}
return RO0390ReportOutputExcelRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0390ReportOutputExcelRadioButton(){
try{
return waitForObject(this.PAGE, "RO0390ReportOutputExcelRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0390ReportOutputExcelRadioButton(){
if(!RO0390ReportOutputExcelRadioButton.isSelected()){
RO0390ReportOutputExcelRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0390ReportOutputExcelRadioButton(){
return RO0390ReportOutputExcelRadioButton.isSelected();
}

public boolean verifyAttribute_RO0390ReportOutputExcelDataOnlyRadioButton(String attributeName, String expectedValue){
if(RO0390ReportOutputExcelDataOnlyRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0390ReportOutputExcelDataOnlyRadioButton(){
if (getElement_RO0390ReportOutputExcelDataOnlyRadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0390ReportOutputExcelDataOnlyRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0390ReportOutputExcelDataOnlyRadioButton()==null) return null;
}
RO0390ReportOutputExcelDataOnlyRadioButton.isDisplayed();
return RO0390ReportOutputExcelDataOnlyRadioButton;
}

public WebElement verifyEnabled_RO0390ReportOutputExcelDataOnlyRadioButton() throws Exception {
try{
RO0390ReportOutputExcelDataOnlyRadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0390ReportOutputExcelDataOnlyRadioButton.isEnabled()) {
throw new Exception("RO0390ReportOutputExcelDataOnlyRadioButton is not Enabled");
}
return RO0390ReportOutputExcelDataOnlyRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0390ReportOutputExcelDataOnlyRadioButton(){
try{
return waitForObject(this.PAGE, "RO0390ReportOutputExcelDataOnlyRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0390ReportOutputExcelDataOnlyRadioButton(){
if(!RO0390ReportOutputExcelDataOnlyRadioButton.isSelected()){
RO0390ReportOutputExcelDataOnlyRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0390ReportOutputExcelDataOnlyRadioButton(){
return RO0390ReportOutputExcelDataOnlyRadioButton.isSelected();
}

public void fill_RO0390StartDateTextBox(String expectedValue, long millis) throws Exception {
RO0390StartDateTextBox.clear();
if(expectedValue.trim().length()>0){
RO0390StartDateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO0390StartDateTextBox(){
RO0390StartDateTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0390StartDateTextBox(){
RO0390StartDateTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0390StartDateTextBox(){
if (getElement_RO0390StartDateTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0390StartDateTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0390StartDateTextBox()==null) return null;
}
RO0390StartDateTextBox.isDisplayed();
return RO0390StartDateTextBox;
}

public WebElement verifyEnabled_RO0390StartDateTextBox() throws Exception {
try{
RO0390StartDateTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0390StartDateTextBox.isEnabled()) {
throw new Exception("RO0390StartDateTextBox is not Enabled");
}
return RO0390StartDateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0390StartDateTextBox(){
try{
return waitForObject(this.PAGE, "RO0390StartDateTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0390StartDateTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0390StartDateTextBox).perform();
RO0390StartDateTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_RO0390EndDateTextBox(String expectedValue, long millis) throws Exception {
RO0390EndDateTextBox.clear();
if(expectedValue.trim().length()>0){
RO0390EndDateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO0390EndDateTextBox(){
RO0390EndDateTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0390EndDateTextBox(){
RO0390EndDateTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0390EndDateTextBox(){
if (getElement_RO0390EndDateTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0390EndDateTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0390EndDateTextBox()==null) return null;
}
RO0390EndDateTextBox.isDisplayed();
return RO0390EndDateTextBox;
}

public WebElement verifyEnabled_RO0390EndDateTextBox() throws Exception {
try{
RO0390EndDateTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0390EndDateTextBox.isEnabled()) {
throw new Exception("RO0390EndDateTextBox is not Enabled");
}
return RO0390EndDateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0390EndDateTextBox(){
try{
return waitForObject(this.PAGE, "RO0390EndDateTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0390EndDateTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0390EndDateTextBox).perform();
RO0390EndDateTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0390AvailableHPChartList(String attributeName, String expectedValue){
if(RO0390AvailableHPChartList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0390AvailableHPChartList(){
if (getElement_RO0390AvailableHPChartList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0390AvailableHPChartList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0390AvailableHPChartList()==null) return null;
}
RO0390AvailableHPChartList.isDisplayed();
return RO0390AvailableHPChartList;
}

public WebElement verifyEnabled_RO0390AvailableHPChartList() throws Exception {
try{
RO0390AvailableHPChartList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0390AvailableHPChartList.isEnabled()) {
throw new Exception("RO0390AvailableHPChartList is not Enabled");
}
return RO0390AvailableHPChartList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0390AvailableHPChartList(){
try{
return waitForObject(this.PAGE, "RO0390AvailableHPChartList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0390AvailableHPChartList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0390AvailableHPChartList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0390AvailableHPChartList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0390AvailableHPChartList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0390SelectedHPChartList(String attributeName, String expectedValue){
if(RO0390SelectedHPChartList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0390SelectedHPChartList(){
if (getElement_RO0390SelectedHPChartList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0390SelectedHPChartList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0390SelectedHPChartList()==null) return null;
}
RO0390SelectedHPChartList.isDisplayed();
return RO0390SelectedHPChartList;
}

public WebElement verifyEnabled_RO0390SelectedHPChartList() throws Exception {
try{
RO0390SelectedHPChartList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0390SelectedHPChartList.isEnabled()) {
throw new Exception("RO0390SelectedHPChartList is not Enabled");
}
return RO0390SelectedHPChartList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0390SelectedHPChartList(){
try{
return waitForObject(this.PAGE, "RO0390SelectedHPChartList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0390SelectedHPChartList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0390SelectedHPChartList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0390SelectedHPChartList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0390SelectedHPChartList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0390SelecteAllHPChartButton(){
RO0390SelecteAllHPChartButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0390SelecteAllHPChartButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0390SelecteAllHPChartButton).click(RO0390SelecteAllHPChartButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0390SelecteAllHPChartButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0390SelecteAllHPChartButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0390SelecteAllHPChartButton(String attributeName, String expectedValue){
if(RO0390SelecteAllHPChartButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0390SelecteAllHPChartButton(){
if (getElement_RO0390SelecteAllHPChartButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0390SelecteAllHPChartButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0390SelecteAllHPChartButton()==null) return null;
}
RO0390SelecteAllHPChartButton.isDisplayed();
return RO0390SelecteAllHPChartButton;
}

public WebElement verifyEnabled_RO0390SelecteAllHPChartButton() throws Exception {
try{
RO0390SelecteAllHPChartButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0390SelecteAllHPChartButton.isEnabled()) {
throw new Exception("RO0390SelecteAllHPChartButton is not Enabled");
}
return RO0390SelecteAllHPChartButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0390SelecteAllHPChartButton(){
try{
return waitForObject(this.PAGE, "RO0390SelecteAllHPChartButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RO0390InvoiceStatusLabel(){
RO0390InvoiceStatusLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0390InvoiceStatusLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0390InvoiceStatusLabel).click(RO0390InvoiceStatusLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0390InvoiceStatusLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0390InvoiceStatusLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0390InvoiceStatusLabel(){
if (getElement_RO0390InvoiceStatusLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0390InvoiceStatusLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0390InvoiceStatusLabel()==null) return null;
}
RO0390InvoiceStatusLabel.isDisplayed();
return RO0390InvoiceStatusLabel;
}

public WebElement verifyEnabled_RO0390InvoiceStatusLabel() throws Exception {
try{
RO0390InvoiceStatusLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0390InvoiceStatusLabel.isEnabled()) {
throw new Exception("RO0390InvoiceStatusLabel is not Enabled");
}
return RO0390InvoiceStatusLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0390InvoiceStatusLabel(){
try{
return waitForObject(this.PAGE, "RO0390InvoiceStatusLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0390InvoiceStatusLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0390InvoiceStatusLabel).perform();
RO0390InvoiceStatusLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0390InvoiceStatusList(String attributeName, String expectedValue){
if(RO0390InvoiceStatusList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0390InvoiceStatusList(){
if (getElement_RO0390InvoiceStatusList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0390InvoiceStatusList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0390InvoiceStatusList()==null) return null;
}
RO0390InvoiceStatusList.isDisplayed();
return RO0390InvoiceStatusList;
}

public WebElement verifyEnabled_RO0390InvoiceStatusList() throws Exception {
try{
RO0390InvoiceStatusList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0390InvoiceStatusList.isEnabled()) {
throw new Exception("RO0390InvoiceStatusList is not Enabled");
}
return RO0390InvoiceStatusList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0390InvoiceStatusList(){
try{
return waitForObject(this.PAGE, "RO0390InvoiceStatusList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0390InvoiceStatusList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0390InvoiceStatusList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0390InvoiceStatusList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0390InvoiceStatusList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0390TransactionLabel(){
RO0390TransactionLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0390TransactionLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0390TransactionLabel).click(RO0390TransactionLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0390TransactionLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0390TransactionLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0390TransactionLabel(){
if (getElement_RO0390TransactionLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0390TransactionLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0390TransactionLabel()==null) return null;
}
RO0390TransactionLabel.isDisplayed();
return RO0390TransactionLabel;
}

public WebElement verifyEnabled_RO0390TransactionLabel() throws Exception {
try{
RO0390TransactionLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0390TransactionLabel.isEnabled()) {
throw new Exception("RO0390TransactionLabel is not Enabled");
}
return RO0390TransactionLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0390TransactionLabel(){
try{
return waitForObject(this.PAGE, "RO0390TransactionLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0390TransactionLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0390TransactionLabel).perform();
RO0390TransactionLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0390TransactionList(String attributeName, String expectedValue){
if(RO0390TransactionList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0390TransactionList(){
if (getElement_RO0390TransactionList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0390TransactionList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0390TransactionList()==null) return null;
}
RO0390TransactionList.isDisplayed();
return RO0390TransactionList;
}

public WebElement verifyEnabled_RO0390TransactionList() throws Exception {
try{
RO0390TransactionList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0390TransactionList.isEnabled()) {
throw new Exception("RO0390TransactionList is not Enabled");
}
return RO0390TransactionList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0390TransactionList(){
try{
return waitForObject(this.PAGE, "RO0390TransactionList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0390TransactionList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO0390TransactionList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO0390TransactionList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO0390TransactionList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0400ReportLabel(){
RO0400ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0400ReportLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0400ReportLabel).click(RO0400ReportLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0400ReportLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0400ReportLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0400ReportLabel(){
if (getElement_RO0400ReportLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0400ReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0400ReportLabel()==null) return null;
}
RO0400ReportLabel.isDisplayed();
return RO0400ReportLabel;
}

public WebElement verifyEnabled_RO0400ReportLabel() throws Exception {
try{
RO0400ReportLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0400ReportLabel.isEnabled()) {
throw new Exception("RO0400ReportLabel is not Enabled");
}
return RO0400ReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0400ReportLabel(){
try{
return waitForObject(this.PAGE, "RO0400ReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0400ReportLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0400ReportLabel).perform();
RO0400ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0400ReportOutputPDFRadioButton(String attributeName, String expectedValue){
if(RO0400ReportOutputPDFRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0400ReportOutputPDFRadioButton(){
if (getElement_RO0400ReportOutputPDFRadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0400ReportOutputPDFRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0400ReportOutputPDFRadioButton()==null) return null;
}
RO0400ReportOutputPDFRadioButton.isDisplayed();
return RO0400ReportOutputPDFRadioButton;
}

public WebElement verifyEnabled_RO0400ReportOutputPDFRadioButton() throws Exception {
try{
RO0400ReportOutputPDFRadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0400ReportOutputPDFRadioButton.isEnabled()) {
throw new Exception("RO0400ReportOutputPDFRadioButton is not Enabled");
}
return RO0400ReportOutputPDFRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0400ReportOutputPDFRadioButton(){
try{
return waitForObject(this.PAGE, "RO0400ReportOutputPDFRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0400ReportOutputPDFRadioButton(){
if(!RO0400ReportOutputPDFRadioButton.isSelected()){
RO0400ReportOutputPDFRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public  void clear_RO0400SPRNumberTextBox(){
RO0400SPRNumberTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0400SPRNumberTextBox(){
RO0400SPRNumberTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0400SPRNumberTextBox(){
if (getElement_RO0400SPRNumberTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0400SPRNumberTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0400SPRNumberTextBox()==null) return null;
}
RO0400SPRNumberTextBox.isDisplayed();
return RO0400SPRNumberTextBox;
}

public WebElement verifyEnabled_RO0400SPRNumberTextBox() throws Exception {
try{
RO0400SPRNumberTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0400SPRNumberTextBox.isEnabled()) {
throw new Exception("RO0400SPRNumberTextBox is not Enabled");
}
return RO0400SPRNumberTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0400SPRNumberTextBox(){
try{
return waitForObject(this.PAGE, "RO0400SPRNumberTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0400SPRNumberTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0400SPRNumberTextBox).perform();
RO0400SPRNumberTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0410ReportLabel(){
RO0410ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0410ReportLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0410ReportLabel).click(RO0410ReportLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0410ReportLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0410ReportLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0410ReportLabel(){
if (getElement_RO0410ReportLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0410ReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0410ReportLabel()==null) return null;
}
RO0410ReportLabel.isDisplayed();
return RO0410ReportLabel;
}

public WebElement verifyEnabled_RO0410ReportLabel() throws Exception {
try{
RO0410ReportLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0410ReportLabel.isEnabled()) {
throw new Exception("RO0410ReportLabel is not Enabled");
}
return RO0410ReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0410ReportLabel(){
try{
return waitForObject(this.PAGE, "RO0410ReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0410ReportLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0410ReportLabel).perform();
RO0410ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0410ReportOutputPDFRadioButton(String attributeName, String expectedValue){
if(RO0410ReportOutputPDFRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0410ReportOutputPDFRadioButton(){
if (getElement_RO0410ReportOutputPDFRadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0410ReportOutputPDFRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0410ReportOutputPDFRadioButton()==null) return null;
}
RO0410ReportOutputPDFRadioButton.isDisplayed();
return RO0410ReportOutputPDFRadioButton;
}

public WebElement verifyEnabled_RO0410ReportOutputPDFRadioButton() throws Exception {
try{
RO0410ReportOutputPDFRadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0410ReportOutputPDFRadioButton.isEnabled()) {
throw new Exception("RO0410ReportOutputPDFRadioButton is not Enabled");
}
return RO0410ReportOutputPDFRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0410ReportOutputPDFRadioButton(){
try{
return waitForObject(this.PAGE, "RO0410ReportOutputPDFRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0410ReportOutputPDFRadioButton(){
if(!RO0410ReportOutputPDFRadioButton.isSelected()){
RO0410ReportOutputPDFRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public  void clear_RO0410PONumberTextBox(){
RO0410PONumberTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0410PONumberTextBox(){
RO0410PONumberTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0410PONumberTextBox(){
if (getElement_RO0410PONumberTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0410PONumberTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0410PONumberTextBox()==null) return null;
}
RO0410PONumberTextBox.isDisplayed();
return RO0410PONumberTextBox;
}

public WebElement verifyEnabled_RO0410PONumberTextBox() throws Exception {
try{
RO0410PONumberTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0410PONumberTextBox.isEnabled()) {
throw new Exception("RO0410PONumberTextBox is not Enabled");
}
return RO0410PONumberTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0410PONumberTextBox(){
try{
return waitForObject(this.PAGE, "RO0410PONumberTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0410PONumberTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0410PONumberTextBox).perform();
RO0410PONumberTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0420ReportLabel(){
RO0420ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0420ReportLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0420ReportLabel).click(RO0420ReportLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0420ReportLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0420ReportLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0420ReportLabel(){
if (getElement_RO0420ReportLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0420ReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0420ReportLabel()==null) return null;
}
RO0420ReportLabel.isDisplayed();
return RO0420ReportLabel;
}

public WebElement verifyEnabled_RO0420ReportLabel() throws Exception {
try{
RO0420ReportLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0420ReportLabel.isEnabled()) {
throw new Exception("RO0420ReportLabel is not Enabled");
}
return RO0420ReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0420ReportLabel(){
try{
return waitForObject(this.PAGE, "RO0420ReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0420ReportLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0420ReportLabel).perform();
RO0420ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0420ReportOutputPDFRadioButton(String attributeName, String expectedValue){
if(RO0420ReportOutputPDFRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0420ReportOutputPDFRadioButton(){
if (getElement_RO0420ReportOutputPDFRadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0420ReportOutputPDFRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0420ReportOutputPDFRadioButton()==null) return null;
}
RO0420ReportOutputPDFRadioButton.isDisplayed();
return RO0420ReportOutputPDFRadioButton;
}

public WebElement verifyEnabled_RO0420ReportOutputPDFRadioButton() throws Exception {
try{
RO0420ReportOutputPDFRadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0420ReportOutputPDFRadioButton.isEnabled()) {
throw new Exception("RO0420ReportOutputPDFRadioButton is not Enabled");
}
return RO0420ReportOutputPDFRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0420ReportOutputPDFRadioButton(){
try{
return waitForObject(this.PAGE, "RO0420ReportOutputPDFRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0420ReportOutputPDFRadioButton(){
if(!RO0420ReportOutputPDFRadioButton.isSelected()){
RO0420ReportOutputPDFRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public  void clear_RO0420ProdDeliveryRequestNumberTextBox(){
RO0420ProdDeliveryRequestNumberTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0420ProdDeliveryRequestNumberTextBox(){
RO0420ProdDeliveryRequestNumberTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0420ProdDeliveryRequestNumberTextBox(){
if (getElement_RO0420ProdDeliveryRequestNumberTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0420ProdDeliveryRequestNumberTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0420ProdDeliveryRequestNumberTextBox()==null) return null;
}
RO0420ProdDeliveryRequestNumberTextBox.isDisplayed();
return RO0420ProdDeliveryRequestNumberTextBox;
}

public WebElement verifyEnabled_RO0420ProdDeliveryRequestNumberTextBox() throws Exception {
try{
RO0420ProdDeliveryRequestNumberTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0420ProdDeliveryRequestNumberTextBox.isEnabled()) {
throw new Exception("RO0420ProdDeliveryRequestNumberTextBox is not Enabled");
}
return RO0420ProdDeliveryRequestNumberTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0420ProdDeliveryRequestNumberTextBox(){
try{
return waitForObject(this.PAGE, "RO0420ProdDeliveryRequestNumberTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0420ProdDeliveryRequestNumberTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0420ProdDeliveryRequestNumberTextBox).perform();
RO0420ProdDeliveryRequestNumberTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0430ReportLabel(){
RO0430ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0430ReportLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0430ReportLabel).click(RO0430ReportLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0430ReportLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0430ReportLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0430ReportLabel(){
if (getElement_RO0430ReportLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0430ReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0430ReportLabel()==null) return null;
}
RO0430ReportLabel.isDisplayed();
return RO0430ReportLabel;
}

public WebElement verifyEnabled_RO0430ReportLabel() throws Exception {
try{
RO0430ReportLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0430ReportLabel.isEnabled()) {
throw new Exception("RO0430ReportLabel is not Enabled");
}
return RO0430ReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0430ReportLabel(){
try{
return waitForObject(this.PAGE, "RO0430ReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0430ReportLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0430ReportLabel).perform();
RO0430ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0430ReportOutputPDFRadioButton(String attributeName, String expectedValue){
if(RO0430ReportOutputPDFRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0430ReportOutputPDFRadioButton(){
if (getElement_RO0430ReportOutputPDFRadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0430ReportOutputPDFRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0430ReportOutputPDFRadioButton()==null) return null;
}
RO0430ReportOutputPDFRadioButton.isDisplayed();
return RO0430ReportOutputPDFRadioButton;
}

public WebElement verifyEnabled_RO0430ReportOutputPDFRadioButton() throws Exception {
try{
RO0430ReportOutputPDFRadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0430ReportOutputPDFRadioButton.isEnabled()) {
throw new Exception("RO0430ReportOutputPDFRadioButton is not Enabled");
}
return RO0430ReportOutputPDFRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0430ReportOutputPDFRadioButton(){
try{
return waitForObject(this.PAGE, "RO0430ReportOutputPDFRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0430ReportOutputPDFRadioButton(){
if(!RO0430ReportOutputPDFRadioButton.isSelected()){
RO0430ReportOutputPDFRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0430ReportOutputExcelRadioButton(){
if (getElement_RO0430ReportOutputExcelRadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0430ReportOutputExcelRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0430ReportOutputExcelRadioButton()==null) return null;
}
RO0430ReportOutputExcelRadioButton.isDisplayed();
return RO0430ReportOutputExcelRadioButton;
}

public WebElement verifyEnabled_RO0430ReportOutputExcelRadioButton() throws Exception {
try{
RO0430ReportOutputExcelRadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0430ReportOutputExcelRadioButton.isEnabled()) {
throw new Exception("RO0430ReportOutputExcelRadioButton is not Enabled");
}
return RO0430ReportOutputExcelRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0430ReportOutputExcelRadioButton(){
try{
return waitForObject(this.PAGE, "RO0430ReportOutputExcelRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0430ReportOutputExcelRadioButton(){
if(!RO0430ReportOutputExcelRadioButton.isSelected()){
RO0430ReportOutputExcelRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0430ReportOutputExcelRadioButton(){
return RO0430ReportOutputExcelRadioButton.isSelected();
}

public boolean verifyAttribute_RO0430ReportOutputExcelDataOnlyRadioButton(String attributeName, String expectedValue){
if(RO0430ReportOutputExcelDataOnlyRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0430ReportOutputExcelDataOnlyRadioButton(){
if (getElement_RO0430ReportOutputExcelDataOnlyRadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0430ReportOutputExcelDataOnlyRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0430ReportOutputExcelDataOnlyRadioButton()==null) return null;
}
RO0430ReportOutputExcelDataOnlyRadioButton.isDisplayed();
return RO0430ReportOutputExcelDataOnlyRadioButton;
}

public WebElement verifyEnabled_RO0430ReportOutputExcelDataOnlyRadioButton() throws Exception {
try{
RO0430ReportOutputExcelDataOnlyRadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0430ReportOutputExcelDataOnlyRadioButton.isEnabled()) {
throw new Exception("RO0430ReportOutputExcelDataOnlyRadioButton is not Enabled");
}
return RO0430ReportOutputExcelDataOnlyRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0430ReportOutputExcelDataOnlyRadioButton(){
try{
return waitForObject(this.PAGE, "RO0430ReportOutputExcelDataOnlyRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0430ReportOutputExcelDataOnlyRadioButton(){
if(!RO0430ReportOutputExcelDataOnlyRadioButton.isSelected()){
RO0430ReportOutputExcelDataOnlyRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO0430ReportOutputExcelDataOnlyRadioButton(){
return RO0430ReportOutputExcelDataOnlyRadioButton.isSelected();
}

public void fill_RO0430StartDateTextBox(String expectedValue, long millis) throws Exception {
RO0430StartDateTextBox.clear();
if(expectedValue.trim().length()>0){
RO0430StartDateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO0430StartDateTextBox(){
RO0430StartDateTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0430StartDateTextBox(){
RO0430StartDateTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0430StartDateTextBox(){
if (getElement_RO0430StartDateTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0430StartDateTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0430StartDateTextBox()==null) return null;
}
RO0430StartDateTextBox.isDisplayed();
return RO0430StartDateTextBox;
}

public WebElement verifyEnabled_RO0430StartDateTextBox() throws Exception {
try{
RO0430StartDateTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0430StartDateTextBox.isEnabled()) {
throw new Exception("RO0430StartDateTextBox is not Enabled");
}
return RO0430StartDateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0430StartDateTextBox(){
try{
return waitForObject(this.PAGE, "RO0430StartDateTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0430StartDateTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0430StartDateTextBox).perform();
RO0430StartDateTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_RO0430EndDateTextBox(String expectedValue, long millis) throws Exception {
RO0430EndDateTextBox.clear();
if(expectedValue.trim().length()>0){
RO0430EndDateTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO0430EndDateTextBox(){
RO0430EndDateTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0430EndDateTextBox(){
RO0430EndDateTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0430EndDateTextBox(){
if (getElement_RO0430EndDateTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0430EndDateTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0430EndDateTextBox()==null) return null;
}
RO0430EndDateTextBox.isDisplayed();
return RO0430EndDateTextBox;
}

public WebElement verifyEnabled_RO0430EndDateTextBox() throws Exception {
try{
RO0430EndDateTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0430EndDateTextBox.isEnabled()) {
throw new Exception("RO0430EndDateTextBox is not Enabled");
}
return RO0430EndDateTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0430EndDateTextBox(){
try{
return waitForObject(this.PAGE, "RO0430EndDateTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0430EndDateTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0430EndDateTextBox).perform();
RO0430EndDateTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0440ReportLabel(){
RO0440ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0440ReportLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0440ReportLabel).click(RO0440ReportLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0440ReportLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO0440ReportLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0440ReportLabel(){
if (getElement_RO0440ReportLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0440ReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0440ReportLabel()==null) return null;
}
RO0440ReportLabel.isDisplayed();
return RO0440ReportLabel;
}

public WebElement verifyEnabled_RO0440ReportLabel() throws Exception {
try{
RO0440ReportLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0440ReportLabel.isEnabled()) {
throw new Exception("RO0440ReportLabel is not Enabled");
}
return RO0440ReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0440ReportLabel(){
try{
return waitForObject(this.PAGE, "RO0440ReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0440ReportLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0440ReportLabel).perform();
RO0440ReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO0440ReportOutputPDFRadioButton(String attributeName, String expectedValue){
if(RO0440ReportOutputPDFRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO0440ReportOutputPDFRadioButton(){
if (getElement_RO0440ReportOutputPDFRadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0440ReportOutputPDFRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0440ReportOutputPDFRadioButton()==null) return null;
}
RO0440ReportOutputPDFRadioButton.isDisplayed();
return RO0440ReportOutputPDFRadioButton;
}

public WebElement verifyEnabled_RO0440ReportOutputPDFRadioButton() throws Exception {
try{
RO0440ReportOutputPDFRadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0440ReportOutputPDFRadioButton.isEnabled()) {
throw new Exception("RO0440ReportOutputPDFRadioButton is not Enabled");
}
return RO0440ReportOutputPDFRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0440ReportOutputPDFRadioButton(){
try{
return waitForObject(this.PAGE, "RO0440ReportOutputPDFRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO0440ReportOutputPDFRadioButton(){
if(!RO0440ReportOutputPDFRadioButton.isSelected()){
RO0440ReportOutputPDFRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public  void clear_RO0440PDRNumberTextBox(){
RO0440PDRNumberTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO0440PDRNumberTextBox(){
RO0440PDRNumberTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO0440PDRNumberTextBox(){
if (getElement_RO0440PDRNumberTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO0440PDRNumberTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO0440PDRNumberTextBox()==null) return null;
}
RO0440PDRNumberTextBox.isDisplayed();
return RO0440PDRNumberTextBox;
}

public WebElement verifyEnabled_RO0440PDRNumberTextBox() throws Exception {
try{
RO0440PDRNumberTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO0440PDRNumberTextBox.isEnabled()) {
throw new Exception("RO0440PDRNumberTextBox is not Enabled");
}
return RO0440PDRNumberTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO0440PDRNumberTextBox(){
try{
return waitForObject(this.PAGE, "RO0440PDRNumberTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO0440PDRNumberTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO0440PDRNumberTextBox).perform();
RO0440PDRNumberTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO9200AReportLabel(){
RO9200AReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO9200AReportLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO9200AReportLabel).click(RO9200AReportLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO9200AReportLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO9200AReportLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO9200AReportLabel(){
if (getElement_RO9200AReportLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO9200AReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO9200AReportLabel()==null) return null;
}
RO9200AReportLabel.isDisplayed();
return RO9200AReportLabel;
}

public WebElement verifyEnabled_RO9200AReportLabel() throws Exception {
try{
RO9200AReportLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO9200AReportLabel.isEnabled()) {
throw new Exception("RO9200AReportLabel is not Enabled");
}
return RO9200AReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO9200AReportLabel(){
try{
return waitForObject(this.PAGE, "RO9200AReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO9200AReportLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO9200AReportLabel).perform();
RO9200AReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO9200AReportOutputPDFRadioButton(String attributeName, String expectedValue){
if(RO9200AReportOutputPDFRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO9200AReportOutputPDFRadioButton(){
if (getElement_RO9200AReportOutputPDFRadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO9200AReportOutputPDFRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO9200AReportOutputPDFRadioButton()==null) return null;
}
RO9200AReportOutputPDFRadioButton.isDisplayed();
return RO9200AReportOutputPDFRadioButton;
}

public WebElement verifyEnabled_RO9200AReportOutputPDFRadioButton() throws Exception {
try{
RO9200AReportOutputPDFRadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO9200AReportOutputPDFRadioButton.isEnabled()) {
throw new Exception("RO9200AReportOutputPDFRadioButton is not Enabled");
}
return RO9200AReportOutputPDFRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO9200AReportOutputPDFRadioButton(){
try{
return waitForObject(this.PAGE, "RO9200AReportOutputPDFRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO9200AReportOutputPDFRadioButton(){
if(!RO9200AReportOutputPDFRadioButton.isSelected()){
RO9200AReportOutputPDFRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public  void clear_RO9200ACountNumberTextBox(){
RO9200ACountNumberTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO9200ACountNumberTextBox(){
RO9200ACountNumberTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO9200ACountNumberTextBox(){
if (getElement_RO9200ACountNumberTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO9200ACountNumberTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO9200ACountNumberTextBox()==null) return null;
}
RO9200ACountNumberTextBox.isDisplayed();
return RO9200ACountNumberTextBox;
}

public WebElement verifyEnabled_RO9200ACountNumberTextBox() throws Exception {
try{
RO9200ACountNumberTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO9200ACountNumberTextBox.isEnabled()) {
throw new Exception("RO9200ACountNumberTextBox is not Enabled");
}
return RO9200ACountNumberTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO9200ACountNumberTextBox(){
try{
return waitForObject(this.PAGE, "RO9200ACountNumberTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO9200ACountNumberTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO9200ACountNumberTextBox).perform();
RO9200ACountNumberTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO9200APageBreakLabel(){
RO9200APageBreakLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO9200APageBreakLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO9200APageBreakLabel).click(RO9200APageBreakLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO9200APageBreakLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO9200APageBreakLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO9200APageBreakLabel(){
if (getElement_RO9200APageBreakLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO9200APageBreakLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO9200APageBreakLabel()==null) return null;
}
RO9200APageBreakLabel.isDisplayed();
return RO9200APageBreakLabel;
}

public WebElement verifyEnabled_RO9200APageBreakLabel() throws Exception {
try{
RO9200APageBreakLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO9200APageBreakLabel.isEnabled()) {
throw new Exception("RO9200APageBreakLabel is not Enabled");
}
return RO9200APageBreakLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO9200APageBreakLabel(){
try{
return waitForObject(this.PAGE, "RO9200APageBreakLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO9200APageBreakLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO9200APageBreakLabel).perform();
RO9200APageBreakLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO9200APageBreakList(String attributeName, String expectedValue){
if(RO9200APageBreakList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO9200APageBreakList(){
if (getElement_RO9200APageBreakList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO9200APageBreakList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO9200APageBreakList()==null) return null;
}
RO9200APageBreakList.isDisplayed();
return RO9200APageBreakList;
}

public WebElement verifyEnabled_RO9200APageBreakList() throws Exception {
try{
RO9200APageBreakList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO9200APageBreakList.isEnabled()) {
throw new Exception("RO9200APageBreakList is not Enabled");
}
return RO9200APageBreakList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO9200APageBreakList(){
try{
return waitForObject(this.PAGE, "RO9200APageBreakList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO9200APageBreakList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO9200APageBreakList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO9200APageBreakList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO9200APageBreakList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO9200AHPLTypeLabel(){
RO9200AHPLTypeLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO9200AHPLTypeLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO9200AHPLTypeLabel).click(RO9200AHPLTypeLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO9200AHPLTypeLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO9200AHPLTypeLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO9200AHPLTypeLabel(){
if (getElement_RO9200AHPLTypeLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO9200AHPLTypeLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO9200AHPLTypeLabel()==null) return null;
}
RO9200AHPLTypeLabel.isDisplayed();
return RO9200AHPLTypeLabel;
}

public WebElement verifyEnabled_RO9200AHPLTypeLabel() throws Exception {
try{
RO9200AHPLTypeLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO9200AHPLTypeLabel.isEnabled()) {
throw new Exception("RO9200AHPLTypeLabel is not Enabled");
}
return RO9200AHPLTypeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO9200AHPLTypeLabel(){
try{
return waitForObject(this.PAGE, "RO9200AHPLTypeLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO9200AHPLTypeLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO9200AHPLTypeLabel).perform();
RO9200AHPLTypeLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO9200AHPLTypeList(String attributeName, String expectedValue){
if(RO9200AHPLTypeList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO9200AHPLTypeList(){
if (getElement_RO9200AHPLTypeList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO9200AHPLTypeList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO9200AHPLTypeList()==null) return null;
}
RO9200AHPLTypeList.isDisplayed();
return RO9200AHPLTypeList;
}

public WebElement verifyEnabled_RO9200AHPLTypeList() throws Exception {
try{
RO9200AHPLTypeList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO9200AHPLTypeList.isEnabled()) {
throw new Exception("RO9200AHPLTypeList is not Enabled");
}
return RO9200AHPLTypeList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO9200AHPLTypeList(){
try{
return waitForObject(this.PAGE, "RO9200AHPLTypeList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO9200AHPLTypeList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO9200AHPLTypeList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO9200AHPLTypeList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO9200AHPLTypeList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO9200AAvailableHPLCodeList(String attributeName, String expectedValue){
if(RO9200AAvailableHPLCodeList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO9200AAvailableHPLCodeList(){
if (getElement_RO9200AAvailableHPLCodeList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO9200AAvailableHPLCodeList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO9200AAvailableHPLCodeList()==null) return null;
}
RO9200AAvailableHPLCodeList.isDisplayed();
return RO9200AAvailableHPLCodeList;
}

public WebElement verifyEnabled_RO9200AAvailableHPLCodeList() throws Exception {
try{
RO9200AAvailableHPLCodeList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO9200AAvailableHPLCodeList.isEnabled()) {
throw new Exception("RO9200AAvailableHPLCodeList is not Enabled");
}
return RO9200AAvailableHPLCodeList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO9200AAvailableHPLCodeList(){
try{
return waitForObject(this.PAGE, "RO9200AAvailableHPLCodeList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO9200AAvailableHPLCodeList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO9200AAvailableHPLCodeList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO9200AAvailableHPLCodeList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO9200AAvailableHPLCodeList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO9200ASelectedHPLCodeList(String attributeName, String expectedValue){
if(RO9200ASelectedHPLCodeList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO9200ASelectedHPLCodeList(){
if (getElement_RO9200ASelectedHPLCodeList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO9200ASelectedHPLCodeList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO9200ASelectedHPLCodeList()==null) return null;
}
RO9200ASelectedHPLCodeList.isDisplayed();
return RO9200ASelectedHPLCodeList;
}

public WebElement verifyEnabled_RO9200ASelectedHPLCodeList() throws Exception {
try{
RO9200ASelectedHPLCodeList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO9200ASelectedHPLCodeList.isEnabled()) {
throw new Exception("RO9200ASelectedHPLCodeList is not Enabled");
}
return RO9200ASelectedHPLCodeList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO9200ASelectedHPLCodeList(){
try{
return waitForObject(this.PAGE, "RO9200ASelectedHPLCodeList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO9200ASelectedHPLCodeList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO9200ASelectedHPLCodeList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO9200ASelectedHPLCodeList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO9200ASelectedHPLCodeList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO9200ASelecteAllHPLCodeButton(){
RO9200ASelecteAllHPLCodeButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO9200ASelecteAllHPLCodeButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO9200ASelecteAllHPLCodeButton).click(RO9200ASelecteAllHPLCodeButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO9200ASelecteAllHPLCodeButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO9200ASelecteAllHPLCodeButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO9200ASelecteAllHPLCodeButton(String attributeName, String expectedValue){
if(RO9200ASelecteAllHPLCodeButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO9200ASelecteAllHPLCodeButton(){
if (getElement_RO9200ASelecteAllHPLCodeButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO9200ASelecteAllHPLCodeButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO9200ASelecteAllHPLCodeButton()==null) return null;
}
RO9200ASelecteAllHPLCodeButton.isDisplayed();
return RO9200ASelecteAllHPLCodeButton;
}

public WebElement verifyEnabled_RO9200ASelecteAllHPLCodeButton() throws Exception {
try{
RO9200ASelecteAllHPLCodeButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO9200ASelecteAllHPLCodeButton.isEnabled()) {
throw new Exception("RO9200ASelecteAllHPLCodeButton is not Enabled");
}
return RO9200ASelecteAllHPLCodeButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO9200ASelecteAllHPLCodeButton(){
try{
return waitForObject(this.PAGE, "RO9200ASelecteAllHPLCodeButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void click_RO9200BReportLabel(){
RO9200BReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO9200BReportLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO9200BReportLabel).click(RO9200BReportLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO9200BReportLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO9200BReportLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO9200BReportLabel(){
if (getElement_RO9200BReportLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO9200BReportLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO9200BReportLabel()==null) return null;
}
RO9200BReportLabel.isDisplayed();
return RO9200BReportLabel;
}

public WebElement verifyEnabled_RO9200BReportLabel() throws Exception {
try{
RO9200BReportLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO9200BReportLabel.isEnabled()) {
throw new Exception("RO9200BReportLabel is not Enabled");
}
return RO9200BReportLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO9200BReportLabel(){
try{
return waitForObject(this.PAGE, "RO9200BReportLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO9200BReportLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO9200BReportLabel).perform();
RO9200BReportLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO9200BReportOutputPDFRadioButton(String attributeName, String expectedValue){
if(RO9200BReportOutputPDFRadioButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO9200BReportOutputPDFRadioButton(){
if (getElement_RO9200BReportOutputPDFRadioButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO9200BReportOutputPDFRadioButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO9200BReportOutputPDFRadioButton()==null) return null;
}
RO9200BReportOutputPDFRadioButton.isDisplayed();
return RO9200BReportOutputPDFRadioButton;
}

public WebElement verifyEnabled_RO9200BReportOutputPDFRadioButton() throws Exception {
try{
RO9200BReportOutputPDFRadioButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO9200BReportOutputPDFRadioButton.isEnabled()) {
throw new Exception("RO9200BReportOutputPDFRadioButton is not Enabled");
}
return RO9200BReportOutputPDFRadioButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO9200BReportOutputPDFRadioButton(){
try{
return waitForObject(this.PAGE, "RO9200BReportOutputPDFRadioButton");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO9200BReportOutputPDFRadioButton(){
if(!RO9200BReportOutputPDFRadioButton.isSelected()){
RO9200BReportOutputPDFRadioButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}
}

public boolean isChecked_RO9200BReportOutputPDFRadioButton(){
return RO9200BReportOutputPDFRadioButton.isSelected();
}

public void click_RO9200BVarianceBasedOnLabel(){
RO9200BVarianceBasedOnLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO9200BVarianceBasedOnLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO9200BVarianceBasedOnLabel).click(RO9200BVarianceBasedOnLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO9200BVarianceBasedOnLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO9200BVarianceBasedOnLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO9200BVarianceBasedOnLabel(){
if (getElement_RO9200BVarianceBasedOnLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO9200BVarianceBasedOnLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO9200BVarianceBasedOnLabel()==null) return null;
}
RO9200BVarianceBasedOnLabel.isDisplayed();
return RO9200BVarianceBasedOnLabel;
}

public WebElement verifyEnabled_RO9200BVarianceBasedOnLabel() throws Exception {
try{
RO9200BVarianceBasedOnLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO9200BVarianceBasedOnLabel.isEnabled()) {
throw new Exception("RO9200BVarianceBasedOnLabel is not Enabled");
}
return RO9200BVarianceBasedOnLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO9200BVarianceBasedOnLabel(){
try{
return waitForObject(this.PAGE, "RO9200BVarianceBasedOnLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO9200BVarianceBasedOnLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO9200BVarianceBasedOnLabel).perform();
RO9200BVarianceBasedOnLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO9200BVarianceBasedOnList(String attributeName, String expectedValue){
if(RO9200BVarianceBasedOnList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO9200BVarianceBasedOnList(){
if (getElement_RO9200BVarianceBasedOnList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO9200BVarianceBasedOnList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO9200BVarianceBasedOnList()==null) return null;
}
RO9200BVarianceBasedOnList.isDisplayed();
return RO9200BVarianceBasedOnList;
}

public WebElement verifyEnabled_RO9200BVarianceBasedOnList() throws Exception {
try{
RO9200BVarianceBasedOnList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO9200BVarianceBasedOnList.isEnabled()) {
throw new Exception("RO9200BVarianceBasedOnList is not Enabled");
}
return RO9200BVarianceBasedOnList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO9200BVarianceBasedOnList(){
try{
return waitForObject(this.PAGE, "RO9200BVarianceBasedOnList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO9200BVarianceBasedOnList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO9200BVarianceBasedOnList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO9200BVarianceBasedOnList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO9200BVarianceBasedOnList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_RO9200BCountNumberTextBox(String expectedValue, long millis) throws Exception {
RO9200BCountNumberTextBox.clear();
if(expectedValue.trim().length()>0){
RO9200BCountNumberTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO9200BCountNumberTextBox(){
RO9200BCountNumberTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO9200BCountNumberTextBox(){
RO9200BCountNumberTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO9200BCountNumberTextBox(){
if (getElement_RO9200BCountNumberTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO9200BCountNumberTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO9200BCountNumberTextBox()==null) return null;
}
RO9200BCountNumberTextBox.isDisplayed();
return RO9200BCountNumberTextBox;
}

public WebElement verifyEnabled_RO9200BCountNumberTextBox() throws Exception {
try{
RO9200BCountNumberTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO9200BCountNumberTextBox.isEnabled()) {
throw new Exception("RO9200BCountNumberTextBox is not Enabled");
}
return RO9200BCountNumberTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO9200BCountNumberTextBox(){
try{
return waitForObject(this.PAGE, "RO9200BCountNumberTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO9200BCountNumberTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO9200BCountNumberTextBox).perform();
RO9200BCountNumberTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_RO9200BDollarVarianceThresholdTextBox(String expectedValue, long millis) throws Exception {
RO9200BDollarVarianceThresholdTextBox.clear();
if(expectedValue.trim().length()>0){
RO9200BDollarVarianceThresholdTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO9200BDollarVarianceThresholdTextBox(){
RO9200BDollarVarianceThresholdTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO9200BDollarVarianceThresholdTextBox(){
RO9200BDollarVarianceThresholdTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO9200BDollarVarianceThresholdTextBox(){
if (getElement_RO9200BDollarVarianceThresholdTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO9200BDollarVarianceThresholdTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO9200BDollarVarianceThresholdTextBox()==null) return null;
}
RO9200BDollarVarianceThresholdTextBox.isDisplayed();
return RO9200BDollarVarianceThresholdTextBox;
}

public WebElement verifyEnabled_RO9200BDollarVarianceThresholdTextBox() throws Exception {
try{
RO9200BDollarVarianceThresholdTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO9200BDollarVarianceThresholdTextBox.isEnabled()) {
throw new Exception("RO9200BDollarVarianceThresholdTextBox is not Enabled");
}
return RO9200BDollarVarianceThresholdTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO9200BDollarVarianceThresholdTextBox(){
try{
return waitForObject(this.PAGE, "RO9200BDollarVarianceThresholdTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO9200BDollarVarianceThresholdTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO9200BDollarVarianceThresholdTextBox).perform();
RO9200BDollarVarianceThresholdTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_RO9200BQtyVarianceThresholdTextBox(String expectedValue, long millis) throws Exception {
RO9200BQtyVarianceThresholdTextBox.clear();
if(expectedValue.trim().length()>0){
RO9200BQtyVarianceThresholdTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO9200BQtyVarianceThresholdTextBox(){
RO9200BQtyVarianceThresholdTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO9200BQtyVarianceThresholdTextBox(){
RO9200BQtyVarianceThresholdTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO9200BQtyVarianceThresholdTextBox(){
if (getElement_RO9200BQtyVarianceThresholdTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO9200BQtyVarianceThresholdTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO9200BQtyVarianceThresholdTextBox()==null) return null;
}
RO9200BQtyVarianceThresholdTextBox.isDisplayed();
return RO9200BQtyVarianceThresholdTextBox;
}

public WebElement verifyEnabled_RO9200BQtyVarianceThresholdTextBox() throws Exception {
try{
RO9200BQtyVarianceThresholdTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO9200BQtyVarianceThresholdTextBox.isEnabled()) {
throw new Exception("RO9200BQtyVarianceThresholdTextBox is not Enabled");
}
return RO9200BQtyVarianceThresholdTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO9200BQtyVarianceThresholdTextBox(){
try{
return waitForObject(this.PAGE, "RO9200BQtyVarianceThresholdTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO9200BQtyVarianceThresholdTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO9200BQtyVarianceThresholdTextBox).perform();
RO9200BQtyVarianceThresholdTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void fill_RO9200BPercentVarianceThresholdTextBox(String expectedValue, long millis) throws Exception {
RO9200BPercentVarianceThresholdTextBox.clear();
if(expectedValue.trim().length()>0){
RO9200BPercentVarianceThresholdTextBox.sendKeys(expectedValue);
if(millis >0) {Thread.sleep(millis);}
}
}

public  void clear_RO9200BPercentVarianceThresholdTextBox(){
RO9200BPercentVarianceThresholdTextBox.clear();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO9200BPercentVarianceThresholdTextBox(){
RO9200BPercentVarianceThresholdTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO9200BPercentVarianceThresholdTextBox(){
if (getElement_RO9200BPercentVarianceThresholdTextBox() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO9200BPercentVarianceThresholdTextBox");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO9200BPercentVarianceThresholdTextBox()==null) return null;
}
RO9200BPercentVarianceThresholdTextBox.isDisplayed();
return RO9200BPercentVarianceThresholdTextBox;
}

public WebElement verifyEnabled_RO9200BPercentVarianceThresholdTextBox() throws Exception {
try{
RO9200BPercentVarianceThresholdTextBox.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO9200BPercentVarianceThresholdTextBox.isEnabled()) {
throw new Exception("RO9200BPercentVarianceThresholdTextBox is not Enabled");
}
return RO9200BPercentVarianceThresholdTextBox;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO9200BPercentVarianceThresholdTextBox(){
try{
return waitForObject(this.PAGE, "RO9200BPercentVarianceThresholdTextBox");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO9200BPercentVarianceThresholdTextBox(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO9200BPercentVarianceThresholdTextBox).perform();
RO9200BPercentVarianceThresholdTextBox.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO9200BSortSequenceLabel(){
RO9200BSortSequenceLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO9200BSortSequenceLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO9200BSortSequenceLabel).click(RO9200BSortSequenceLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO9200BSortSequenceLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO9200BSortSequenceLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO9200BSortSequenceLabel(){
if (getElement_RO9200BSortSequenceLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO9200BSortSequenceLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO9200BSortSequenceLabel()==null) return null;
}
RO9200BSortSequenceLabel.isDisplayed();
return RO9200BSortSequenceLabel;
}

public WebElement verifyEnabled_RO9200BSortSequenceLabel() throws Exception {
try{
RO9200BSortSequenceLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO9200BSortSequenceLabel.isEnabled()) {
throw new Exception("RO9200BSortSequenceLabel is not Enabled");
}
return RO9200BSortSequenceLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO9200BSortSequenceLabel(){
try{
return waitForObject(this.PAGE, "RO9200BSortSequenceLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO9200BSortSequenceLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO9200BSortSequenceLabel).perform();
RO9200BSortSequenceLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO9200BSortSequenceList(String attributeName, String expectedValue){
if(RO9200BSortSequenceList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO9200BSortSequenceList(){
if (getElement_RO9200BSortSequenceList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO9200BSortSequenceList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO9200BSortSequenceList()==null) return null;
}
RO9200BSortSequenceList.isDisplayed();
return RO9200BSortSequenceList;
}

public WebElement verifyEnabled_RO9200BSortSequenceList() throws Exception {
try{
RO9200BSortSequenceList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO9200BSortSequenceList.isEnabled()) {
throw new Exception("RO9200BSortSequenceList is not Enabled");
}
return RO9200BSortSequenceList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO9200BSortSequenceList(){
try{
return waitForObject(this.PAGE, "RO9200BSortSequenceList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO9200BSortSequenceList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO9200BSortSequenceList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO9200BSortSequenceList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO9200BSortSequenceList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO9200BHPLTypeLabel(){
RO9200BHPLTypeLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO9200BHPLTypeLabel_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO9200BHPLTypeLabel).click(RO9200BHPLTypeLabel).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO9200BHPLTypeLabel_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO9200BHPLTypeLabel);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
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

public WebElement verifyPresent_RO9200BHPLTypeLabel(){
if (getElement_RO9200BHPLTypeLabel() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO9200BHPLTypeLabel");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO9200BHPLTypeLabel()==null) return null;
}
RO9200BHPLTypeLabel.isDisplayed();
return RO9200BHPLTypeLabel;
}

public WebElement verifyEnabled_RO9200BHPLTypeLabel() throws Exception {
try{
RO9200BHPLTypeLabel.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO9200BHPLTypeLabel.isEnabled()) {
throw new Exception("RO9200BHPLTypeLabel is not Enabled");
}
return RO9200BHPLTypeLabel;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO9200BHPLTypeLabel(){
try{
return waitForObject(this.PAGE, "RO9200BHPLTypeLabel");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void hoverover_RO9200BHPLTypeLabel(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO9200BHPLTypeLabel).perform();
RO9200BHPLTypeLabel.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO9200BHPLTypeList(String attributeName, String expectedValue){
if(RO9200BHPLTypeList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO9200BHPLTypeList(){
if (getElement_RO9200BHPLTypeList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO9200BHPLTypeList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO9200BHPLTypeList()==null) return null;
}
RO9200BHPLTypeList.isDisplayed();
return RO9200BHPLTypeList;
}

public WebElement verifyEnabled_RO9200BHPLTypeList() throws Exception {
try{
RO9200BHPLTypeList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO9200BHPLTypeList.isEnabled()) {
throw new Exception("RO9200BHPLTypeList is not Enabled");
}
return RO9200BHPLTypeList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO9200BHPLTypeList(){
try{
return waitForObject(this.PAGE, "RO9200BHPLTypeList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO9200BHPLTypeList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO9200BHPLTypeList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO9200BHPLTypeList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO9200BHPLTypeList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO9200BAvailableHPLCodeList(String attributeName, String expectedValue){
if(RO9200BAvailableHPLCodeList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO9200BAvailableHPLCodeList(){
if (getElement_RO9200BAvailableHPLCodeList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO9200BAvailableHPLCodeList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO9200BAvailableHPLCodeList()==null) return null;
}
RO9200BAvailableHPLCodeList.isDisplayed();
return RO9200BAvailableHPLCodeList;
}

public WebElement verifyEnabled_RO9200BAvailableHPLCodeList() throws Exception {
try{
RO9200BAvailableHPLCodeList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO9200BAvailableHPLCodeList.isEnabled()) {
throw new Exception("RO9200BAvailableHPLCodeList is not Enabled");
}
return RO9200BAvailableHPLCodeList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO9200BAvailableHPLCodeList(){
try{
return waitForObject(this.PAGE, "RO9200BAvailableHPLCodeList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO9200BAvailableHPLCodeList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO9200BAvailableHPLCodeList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO9200BAvailableHPLCodeList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO9200BAvailableHPLCodeList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO9200BSelectedHPLCodeList(String attributeName, String expectedValue){
if(RO9200BSelectedHPLCodeList.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO9200BSelectedHPLCodeList(){
if (getElement_RO9200BSelectedHPLCodeList() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO9200BSelectedHPLCodeList");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO9200BSelectedHPLCodeList()==null) return null;
}
RO9200BSelectedHPLCodeList.isDisplayed();
return RO9200BSelectedHPLCodeList;
}

public WebElement verifyEnabled_RO9200BSelectedHPLCodeList() throws Exception {
try{
RO9200BSelectedHPLCodeList.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO9200BSelectedHPLCodeList.isEnabled()) {
throw new Exception("RO9200BSelectedHPLCodeList is not Enabled");
}
return RO9200BSelectedHPLCodeList;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO9200BSelectedHPLCodeList(){
try{
return waitForObject(this.PAGE, "RO9200BSelectedHPLCodeList");
}catch (org.openqa.selenium.TimeoutException | org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public void select_RO9200BSelectedHPLCodeList(String inputdata){
if(inputdata.trim().length()==0)return;
List<WebElement> options = RO9200BSelectedHPLCodeList.findElements(By.tagName("li"));
for (WebElement option : options) {
if (option.getText().equalsIgnoreCase(inputdata)) {
option.click();
break;}}
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void selectbyind_RO9200BSelectedHPLCodeList(int inputdata) throws Exception {
if(inputdata < 0)return;
List<WebElement> options = RO9200BSelectedHPLCodeList.findElements(By.tagName("li"));
if (inputdata > options.size()-1) throw new Exception ("Inputdata [" + inputdata + "] is out of range [" + options.size() + "]");
options.get(inputdata).click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO9200BSelecteAllHPLCodeButton(){
RO9200BSelecteAllHPLCodeButton.click();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO9200BSelecteAllHPLCodeButton_Actions(WebDriver driver){
Actions builder = new Actions(driver);
builder.moveToElement(RO9200BSelecteAllHPLCodeButton).click(RO9200BSelecteAllHPLCodeButton).perform();
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public void click_RO9200BSelecteAllHPLCodeButton_JavascriptExecutor(WebDriver driver){
JavascriptExecutor executor = (JavascriptExecutor) driver;
executor.executeScript("arguments[0].click();window.focus();", RO9200BSelecteAllHPLCodeButton);
try{Thread.sleep(Properties.waitShort);}catch(Exception e){}
}

public boolean verifyAttribute_RO9200BSelecteAllHPLCodeButton(String attributeName, String expectedValue){
if(RO9200BSelecteAllHPLCodeButton.getAttribute(attributeName).equalsIgnoreCase(expectedValue) ){
return true;
}else{
return false;
}
}

public WebElement verifyPresent_RO9200BSelecteAllHPLCodeButton(){
if (getElement_RO9200BSelecteAllHPLCodeButton() == null) {
if(Properties.reportingLevel < 4) return null;
ObjectRepository.updateRepository(this.PAGE, "RO9200BSelecteAllHPLCodeButton");
PageFactory.initElements(new FileBasedElementLocatorFactory(Properties.driver), this);
if (getElement_RO9200BSelecteAllHPLCodeButton()==null) return null;
}
RO9200BSelecteAllHPLCodeButton.isDisplayed();
return RO9200BSelecteAllHPLCodeButton;
}

public WebElement verifyEnabled_RO9200BSelecteAllHPLCodeButton() throws Exception {
try{
RO9200BSelecteAllHPLCodeButton.isDisplayed();
Thread.sleep(Properties.waitLong);
if(!RO9200BSelecteAllHPLCodeButton.isEnabled()) {
throw new Exception("RO9200BSelecteAllHPLCodeButton is not Enabled");
}
return RO9200BSelecteAllHPLCodeButton;
}catch (org.openqa.selenium.NoSuchElementException e){
return null;
}
}

public WebElement getElement_RO9200BSelecteAllHPLCodeButton(){
try{
return waitForObject(this.PAGE, "RO9200BSelecteAllHPLCodeButton");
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
action = "INV_ReportFilterPg [RO0210ReportLabel]";
if (verifyPresent_RO0210ReportLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0210ReportOutputPDFRadioButton]";
if (verifyPresent_RO0210ReportOutputPDFRadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0210ReportOutputExcelRadioButton]";
if (verifyPresent_RO0210ReportOutputExcelRadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0210ReportOutputExcelDataOnlyRadioButton]";
if (verifyPresent_RO0210ReportOutputExcelDataOnlyRadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0210CatalogueCategoryLabel]";
if (verifyPresent_RO0210CatalogueCategoryLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0210CatalogueCategoryList]";
if (verifyPresent_RO0210CatalogueCategoryList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0210ProductAlternateIDLabel]";
if (verifyPresent_RO0210ProductAlternateIDLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0210ProductAlternateIDList]";
if (verifyPresent_RO0210ProductAlternateIDList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0210RecallLotNumberLabel]";
if (verifyPresent_RO0210RecallLotNumberLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0210RecallLotNumberList]";
if (verifyPresent_RO0210RecallLotNumberList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0210HoldingPointLabel]";
if (verifyPresent_RO0210HoldingPointLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0210HoldingPointList]";
if (verifyPresent_RO0210HoldingPointList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0219ReportLabel]";
if (verifyPresent_RO0219ReportLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0219ReportOutputPDFRadioButton]";
if (verifyPresent_RO0219ReportOutputPDFRadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0219StartDateTextBox]";
if (verifyPresent_RO0219StartDateTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0219EndDateTextBox]";
if (verifyPresent_RO0219EndDateTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0219HPCodeNameLabel]";
if (verifyPresent_RO0219HPCodeNameLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0219HPCodeNameList]";
if (verifyPresent_RO0219HPCodeNameList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0230ReportLabel]";
if (verifyPresent_RO0230ReportLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0230ReportOutputPDFRadioButton]";
if (verifyPresent_RO0230ReportOutputPDFRadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0230HPNameLabel]";
if (verifyPresent_RO0230HPNameLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0230HPNameList]";
if (verifyPresent_RO0230HPNameList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0230StartDateTextBox]";
if (verifyPresent_RO0230StartDateTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0230EndDateTextBox]";
if (verifyPresent_RO0230EndDateTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0230AvailableCatalogueCategoryList]";
if (verifyPresent_RO0230AvailableCatalogueCategoryList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0230SelectedCatalogueCategoryList]";
if (verifyPresent_RO0230SelectedCatalogueCategoryList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0230SelecteAllCatalogueCategoryButton]";
if (verifyPresent_RO0230SelecteAllCatalogueCategoryButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0230AvailableProductAlternateIDList]";
if (verifyPresent_RO0230AvailableProductAlternateIDList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0230SelectedProductAlternateIDList]";
if (verifyPresent_RO0230SelectedProductAlternateIDList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0230SelecteAllProductAlternateIDButton]";
if (verifyPresent_RO0230SelecteAllProductAlternateIDButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0260ReportLabel]";
if (verifyPresent_RO0260ReportLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0260ReportOutputPDFRadioButton]";
if (verifyPresent_RO0260ReportOutputPDFRadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0260ReqTypeLabel]";
if (verifyPresent_RO0260ReqTypeLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0260ReqTypeList]";
if (verifyPresent_RO0260ReqTypeList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0260ReqIDTextBox]";
if (verifyPresent_RO0260ReqIDTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0260AvailableDeliveryZonesList]";
if (verifyPresent_RO0260AvailableDeliveryZonesList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0260SelectedDeliveryZonesList]";
if (verifyPresent_RO0260SelectedDeliveryZonesList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0260SelecteAllDeliveryZonesButton]";
if (verifyPresent_RO0260SelecteAllDeliveryZonesButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0290ReportLabel]";
if (verifyPresent_RO0290ReportLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0290ReportOutputPDFRadioButton]";
if (verifyPresent_RO0290ReportOutputPDFRadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0290AvailableHPTypesList]";
if (verifyPresent_RO0290AvailableHPTypesList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0290SelectedHPTypesList]";
if (verifyPresent_RO0290SelectedHPTypesList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0290SelecteAllHPTypesButton]";
if (verifyPresent_RO0290SelecteAllHPTypesButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0290AvailableProductAlternateIDList]";
if (verifyPresent_RO0290AvailableProductAlternateIDList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0290SelectedProductAlternateIDList]";
if (verifyPresent_RO0290SelectedProductAlternateIDList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0290SelecteAllProductAlternateIDButton]";
if (verifyPresent_RO0290SelecteAllProductAlternateIDButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0295ReportLabel]";
if (verifyPresent_RO0295ReportLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0295ReportOutputPDFRadioButton]";
if (verifyPresent_RO0295ReportOutputPDFRadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0295ReportOutputExcelRadioButton]";
if (verifyPresent_RO0295ReportOutputExcelRadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0295ReportOutputExcelDataOnlyRadioButton]";
if (verifyPresent_RO0295ReportOutputExcelDataOnlyRadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0295AvailableReqStatusList]";
if (verifyPresent_RO0295AvailableReqStatusList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0295SelectedReqStatusList]";
if (verifyPresent_RO0295SelectedReqStatusList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0295SelecteAllReqStatusButton]";
if (verifyPresent_RO0295SelecteAllReqStatusButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0300ReportLabel]";
if (verifyPresent_RO0300ReportLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0300ReportOutputExcelRadioButton]";
if (verifyPresent_RO0300ReportOutputExcelRadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0300ReportOutputExcelDataOnlyRadioButton]";
if (verifyPresent_RO0300ReportOutputExcelDataOnlyRadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0300MassReqIDTextBox]";
if (verifyPresent_RO0300MassReqIDTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0315ReportLabel]";
if (verifyPresent_RO0315ReportLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0315ReportOutputExcelRadioButton]";
if (verifyPresent_RO0315ReportOutputExcelRadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0315ReportOutputExcelDataOnlyRadioButton]";
if (verifyPresent_RO0315ReportOutputExcelDataOnlyRadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0315DrilldownLevelLabel]";
if (verifyPresent_RO0315DrilldownLevelLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0315DrilldownLevelList]";
if (verifyPresent_RO0315DrilldownLevelList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0315HPTypeLabel]";
if (verifyPresent_RO0315HPTypeLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0315HPTypeList]";
if (verifyPresent_RO0315HPTypeList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0315ReplenishmentSourceLabel]";
if (verifyPresent_RO0315ReplenishmentSourceLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0315ReplenishmentSourceList]";
if (verifyPresent_RO0315ReplenishmentSourceList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0315HPLTextBox]";
if (verifyPresent_RO0315HPLTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0315ProdAltIDTextBox]";
if (verifyPresent_RO0315ProdAltIDTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0315LotNumberTextBox]";
if (verifyPresent_RO0315LotNumberTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0350ReportLabel]";
if (verifyPresent_RO0350ReportLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0350ReportOutputExcelRadioButton]";
if (verifyPresent_RO0350ReportOutputExcelRadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0350ReportOutputExcelDataOnlyRadioButton]";
if (verifyPresent_RO0350ReportOutputExcelDataOnlyRadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0350StartDateTextBox]";
if (verifyPresent_RO0350StartDateTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0350EndDateTextBox]";
if (verifyPresent_RO0350EndDateTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0365ReportLabel]";
if (verifyPresent_RO0365ReportLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0365ReportOutputExcelRadioButton]";
if (verifyPresent_RO0365ReportOutputExcelRadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0365ReportOutputExcelDataOnlyRadioButton]";
if (verifyPresent_RO0365ReportOutputExcelDataOnlyRadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0365StartDateTextBox]";
if (verifyPresent_RO0365StartDateTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0365EndDateTextBox]";
if (verifyPresent_RO0365EndDateTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0365PanoramaUserLabel]";
if (verifyPresent_RO0365PanoramaUserLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0365PanoramaUserList]";
if (verifyPresent_RO0365PanoramaUserList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0370ReportLabel]";
if (verifyPresent_RO0370ReportLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0370ReportOutputPDFRadioButton]";
if (verifyPresent_RO0370ReportOutputPDFRadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0370AvailableCatalogueCategoryList]";
if (verifyPresent_RO0370AvailableCatalogueCategoryList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0370SelectedCatalogueCategoryList]";
if (verifyPresent_RO0370SelectedCatalogueCategoryList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0370SelecteAllCatalogueCategoryButton]";
if (verifyPresent_RO0370SelecteAllCatalogueCategoryButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0370AvailableContractStatusList]";
if (verifyPresent_RO0370AvailableContractStatusList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0370SelectedContractStatusList]";
if (verifyPresent_RO0370SelectedContractStatusList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0370SelecteAllContractStatusButton]";
if (verifyPresent_RO0370SelecteAllContractStatusButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0374ReportLabel]";
if (verifyPresent_RO0374ReportLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0374ReportOutputPDFRadioButton]";
if (verifyPresent_RO0374ReportOutputPDFRadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0374ASCIDTextBox]";
if (verifyPresent_RO0374ASCIDTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0380ReportLabel]";
if (verifyPresent_RO0380ReportLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0380ReportOutputPDFRadioButton]";
if (verifyPresent_RO0380ReportOutputPDFRadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0380IncludeHPLLabel]";
if (verifyPresent_RO0380IncludeHPLLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0380IncludeHPLList]";
if (verifyPresent_RO0380IncludeHPLList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0385ReportLabel]";
if (verifyPresent_RO0385ReportLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0385ReportOutputPDFRadioButton]";
if (verifyPresent_RO0385ReportOutputPDFRadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0385ManufacturerLabel]";
if (verifyPresent_RO0385ManufacturerLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0385ManufacturerList]";
if (verifyPresent_RO0385ManufacturerList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0385HPLTypeLabel]";
if (verifyPresent_RO0385HPLTypeLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0385HPLTypeList]";
if (verifyPresent_RO0385HPLTypeList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0385AvailableTradeNameList]";
if (verifyPresent_RO0385AvailableTradeNameList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0385SelectedTradeNameList]";
if (verifyPresent_RO0385SelectedTradeNameList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0385SelecteAllTradeNameButton]";
if (verifyPresent_RO0385SelecteAllTradeNameButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0385NotesTextBox]";
if (verifyPresent_RO0385NotesTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0385LotStatusLabel]";
if (verifyPresent_RO0385LotStatusLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0385LotStatusList]";
if (verifyPresent_RO0385LotStatusList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0387ReportLabel]";
if (verifyPresent_RO0387ReportLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0387ReportOutputPDFRadioButton]";
if (verifyPresent_RO0387ReportOutputPDFRadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0387StartDateTextBox]";
if (verifyPresent_RO0387StartDateTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0387EndDateTextBox]";
if (verifyPresent_RO0387EndDateTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0390ReportLabel]";
if (verifyPresent_RO0390ReportLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0390ReportOutputExcelRadioButton]";
if (verifyPresent_RO0390ReportOutputExcelRadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0390ReportOutputExcelDataOnlyRadioButton]";
if (verifyPresent_RO0390ReportOutputExcelDataOnlyRadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0390StartDateTextBox]";
if (verifyPresent_RO0390StartDateTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0390EndDateTextBox]";
if (verifyPresent_RO0390EndDateTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0390AvailableHPChartList]";
if (verifyPresent_RO0390AvailableHPChartList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0390SelectedHPChartList]";
if (verifyPresent_RO0390SelectedHPChartList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0390SelecteAllHPChartButton]";
if (verifyPresent_RO0390SelecteAllHPChartButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0390InvoiceStatusLabel]";
if (verifyPresent_RO0390InvoiceStatusLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0390InvoiceStatusList]";
if (verifyPresent_RO0390InvoiceStatusList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0390TransactionLabel]";
if (verifyPresent_RO0390TransactionLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0390TransactionList]";
if (verifyPresent_RO0390TransactionList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0400ReportLabel]";
if (verifyPresent_RO0400ReportLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0400ReportOutputPDFRadioButton]";
if (verifyPresent_RO0400ReportOutputPDFRadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0400SPRNumberTextBox]";
if (verifyPresent_RO0400SPRNumberTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0410ReportLabel]";
if (verifyPresent_RO0410ReportLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0410ReportOutputPDFRadioButton]";
if (verifyPresent_RO0410ReportOutputPDFRadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0410PONumberTextBox]";
if (verifyPresent_RO0410PONumberTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0420ReportLabel]";
if (verifyPresent_RO0420ReportLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0420ReportOutputPDFRadioButton]";
if (verifyPresent_RO0420ReportOutputPDFRadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0420ProdDeliveryRequestNumberTextBox]";
if (verifyPresent_RO0420ProdDeliveryRequestNumberTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0430ReportLabel]";
if (verifyPresent_RO0430ReportLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0430ReportOutputPDFRadioButton]";
if (verifyPresent_RO0430ReportOutputPDFRadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0430ReportOutputExcelRadioButton]";
if (verifyPresent_RO0430ReportOutputExcelRadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0430ReportOutputExcelDataOnlyRadioButton]";
if (verifyPresent_RO0430ReportOutputExcelDataOnlyRadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0430StartDateTextBox]";
if (verifyPresent_RO0430StartDateTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0430EndDateTextBox]";
if (verifyPresent_RO0430EndDateTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0440ReportLabel]";
if (verifyPresent_RO0440ReportLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0440ReportOutputPDFRadioButton]";
if (verifyPresent_RO0440ReportOutputPDFRadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO0440PDRNumberTextBox]";
if (verifyPresent_RO0440PDRNumberTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO9200AReportLabel]";
if (verifyPresent_RO9200AReportLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO9200AReportOutputPDFRadioButton]";
if (verifyPresent_RO9200AReportOutputPDFRadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO9200ACountNumberTextBox]";
if (verifyPresent_RO9200ACountNumberTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO9200APageBreakLabel]";
if (verifyPresent_RO9200APageBreakLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO9200APageBreakList]";
if (verifyPresent_RO9200APageBreakList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO9200AHPLTypeLabel]";
if (verifyPresent_RO9200AHPLTypeLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO9200AHPLTypeList]";
if (verifyPresent_RO9200AHPLTypeList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO9200AAvailableHPLCodeList]";
if (verifyPresent_RO9200AAvailableHPLCodeList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO9200ASelectedHPLCodeList]";
if (verifyPresent_RO9200ASelectedHPLCodeList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO9200ASelecteAllHPLCodeButton]";
if (verifyPresent_RO9200ASelecteAllHPLCodeButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO9200BReportLabel]";
if (verifyPresent_RO9200BReportLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO9200BReportOutputPDFRadioButton]";
if (verifyPresent_RO9200BReportOutputPDFRadioButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO9200BVarianceBasedOnLabel]";
if (verifyPresent_RO9200BVarianceBasedOnLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO9200BVarianceBasedOnList]";
if (verifyPresent_RO9200BVarianceBasedOnList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO9200BCountNumberTextBox]";
if (verifyPresent_RO9200BCountNumberTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO9200BDollarVarianceThresholdTextBox]";
if (verifyPresent_RO9200BDollarVarianceThresholdTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO9200BQtyVarianceThresholdTextBox]";
if (verifyPresent_RO9200BQtyVarianceThresholdTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO9200BPercentVarianceThresholdTextBox]";
if (verifyPresent_RO9200BPercentVarianceThresholdTextBox() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO9200BSortSequenceLabel]";
if (verifyPresent_RO9200BSortSequenceLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO9200BSortSequenceList]";
if (verifyPresent_RO9200BSortSequenceList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO9200BHPLTypeLabel]";
if (verifyPresent_RO9200BHPLTypeLabel() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO9200BHPLTypeList]";
if (verifyPresent_RO9200BHPLTypeList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO9200BAvailableHPLCodeList]";
if (verifyPresent_RO9200BAvailableHPLCodeList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO9200BSelectedHPLCodeList]";
if (verifyPresent_RO9200BSelectedHPLCodeList() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
action = "INV_ReportFilterPg [RO9200BSelecteAllHPLCodeButton]";
if (verifyPresent_RO9200BSelecteAllHPLCodeButton() == null) {
test.fail(action + " - not present");
} else {
test.pass(action + " - verified");
}
} catch (Exception e) {
test.fail(action + " - failed");
throw e;
}}

}
