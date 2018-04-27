package input;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;

import com.google.common.base.Preconditions;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import by.Field;
import csvReader.ExcelUtils;


public class ObjectRepositoryUpdater {

	public boolean doExcelToJason = false;
	public boolean isIMM = false;

	private String objectRepositoryExcelPath = "./generatedCode/testData.xlsx"; //testDataIMM
	private String objectRepositoryJSONPath = "../TAF/common/locators_inv.json";

	private BufferedWriter outPageCode = null;

	public static void main(String[] args) {

		ObjectRepositoryUpdater updater = new ObjectRepositoryUpdater();

		try {
			if(updater.isIMM) {
				updater.run(updater.doExcelToJason,CodeGenerator.testDataFilePathIMM,CodeGenerator.objectRepositoryJSONPathIMM);
			}else {
				//IMM
				updater.run(updater.doExcelToJason,CodeGenerator.testDataFilePathINV,CodeGenerator.objectRepositoryJSONPathINV);
			}

		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}
	
	public void run(boolean doExcelToJason, String objectRepositoryExcelPath,String objectRepositoryJSONPath ) throws Exception {
		this.objectRepositoryExcelPath = objectRepositoryExcelPath;
		this.objectRepositoryJSONPath = objectRepositoryJSONPath;
		
		if (doExcelToJason) {
			this.excelToJson();

			System.out.println("Json [" + objectRepositoryJSONPath + "] is generated from Excel ["
					+ objectRepositoryExcelPath + "]");
		} else {
			this.jsonToExcel();
			
			System.out.println("Json [" + objectRepositoryJSONPath + "] is loaded to Excel ["
					+ objectRepositoryExcelPath + "]");
		}
	}

	public void excelToJson() throws Exception {
		String pageCompleteName = "";
		String pageName = "";
		String pageSubpackage = "";
		String[] pagePath;

		ExcelUtils.setExcelFile(objectRepositoryExcelPath);
		JsonArray repository = new JsonArray();
		for (int pageInd = 0; pageInd < ExcelUtils.getSheetsCount(); pageInd++) {
			pageCompleteName = ExcelUtils.setSheet(pageInd);

			pagePath = pageCompleteName.split("\\.");

			if (pagePath.length > 1) {
				pageSubpackage = pagePath[0];
				pageName = pagePath[1];
			}

			ExcelUtils.setSheet(pageCompleteName);

			JsonObject testPage = new JsonObject();
			JsonArray pageElements = new JsonArray();
			for (int row = 1; row < ExcelUtils.getRowCount(pageCompleteName); row++) {
				Field field = new Field(ExcelUtils.getCellData(row, 0), ExcelUtils.getCellData(row, 1),
						ExcelUtils.getCellData(row, 2), ExcelUtils.getCellData(row, 3), ExcelUtils.getCellData(row, 4),
						ExcelUtils.getCellData(row, 5));

				JsonObject element = new JsonObject();

				element.addProperty("name", field.objectName + field.objectType);
				element.addProperty("locateUsing", field.identifyBy);
				element.addProperty("locator", field.identifier);
				element.addProperty("presentOnLoad", field.addToPageVerify);

				pageElements.add(element);

			}
			
			//pageSubpackage
			//testPage.addProperty("pageSubpackage", pageSubpackage);
			testPage.addProperty("pageName", pageCompleteName);
			testPage.add("pageElements", pageElements);

			repository.add(testPage);
		}

		try {
			outPageCode = new BufferedWriter(new FileWriter(objectRepositoryJSONPath, false));
			outPageCode.write(repository.toString());
		} catch (Exception e) {
			throw new RuntimeException(e);
		} finally {
			outPageCode.close();
		}
	}

	public void jsonToExcel() throws Exception {
		//String pageCompleteName = "";
		//String pageName = "";
		//String pageSubpackage = "Panorama";
		//String[] pagePath;

		ExcelUtils.setExcelFile(objectRepositoryExcelPath);
		JsonArray repository = loadObjectRepository();
		
		for(int iPageJson = 0;iPageJson <repository.size();iPageJson ++) {
			JsonObject jPage = (JsonObject)repository.get(iPageJson); 
			
			//pageCompleteName = jPage.getAsJsonPrimitive("pageSubpackage").getAsString() + "." + jPage.getAsJsonPrimitive("pageName").getAsString();
			//pageCompleteName = jPage.getAsJsonPrimitive("pageName").getAsString();
			JsonArray pageElements = jPage.getAsJsonArray("pageElements");
			
			// int rowCount = ExcelUtils.setSheet(pageCompleteName);
			if(!ExcelUtils.isSheetExists(jPage.getAsJsonPrimitive("pageName").getAsString())) {
				continue;
			}
			
			int rowCount = ExcelUtils.setSheet(jPage.getAsJsonPrimitive("pageName").getAsString());
			
			for(int iObjExcel=0;iObjExcel<rowCount;iObjExcel++) {
				String objName = ExcelUtils.getCellData(iObjExcel, 0) + ExcelUtils.getCellData(iObjExcel, 1);
				
				for(int iElementJson = 0; iElementJson < pageElements.size(); iElementJson++) {
					JsonObject element = (JsonObject)pageElements.get(iElementJson);
					if(element.getAsJsonPrimitive("name").getAsString().equalsIgnoreCase(objName)) {
						ExcelUtils.setCellData(iObjExcel, "Identifier", element.getAsJsonPrimitive("locator").getAsString());
						break;
					}
				}
			}
		}
		
		ExcelUtils.saveExcel(objectRepositoryExcelPath);
	}

	public JsonArray loadObjectRepository() throws Exception {

		File file = new File(objectRepositoryJSONPath);
		Preconditions.checkArgument(file.exists(), "Unable to locate " + objectRepositoryJSONPath);
		return new JsonParser().parse(new FileReader(file)).getAsJsonArray();		
	}

}
