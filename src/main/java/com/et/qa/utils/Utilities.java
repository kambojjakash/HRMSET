package com.et.qa.utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Date;

import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

public class Utilities {
	
	public static final int IMPLICIT_WAIT_TIME=40;
	public static final int PAGE_LOAD_TIME=35;
	
	public static final int IMPLICIT_WAIT_TIME_ELEMENTS=40;
	
	public static Object[][] getTestDataFromExcelOf_HomePage(String sheetName) {
		File excelFile = new File(System.getProperty("user.dir")+"\\src\\main\\java\\com\\et\\qa\\testdata\\ET_HomePage.xlsx");
		XSSFWorkbook workbook = null;
		try {
			FileInputStream fisExcel = new FileInputStream(excelFile);
			workbook = new XSSFWorkbook(fisExcel);
		}catch(Throwable e) {
			e.printStackTrace();
		}
		
		XSSFSheet sheet = workbook.getSheet(sheetName);
		
		int rows = sheet.getLastRowNum();
		int cols = sheet.getRow(0).getLastCellNum();
		
		Object[][] data = new Object[rows][cols];
		
		for(int i=0;i<rows;i++) {
			               
			XSSFRow row = sheet.getRow(i+1);
			
			for(int j=0;j<cols;j++) {
				
				XSSFCell cell = row.getCell(j);
				
				 if (cell == null) {
		                continue; 
		            }
				
				CellType cellType = cell.getCellType();
				     
				switch(cellType) {
				
				case STRING:
					data[i][j] = cell.getStringCellValue();
					break;
				case NUMERIC:
					data[i][j] = Integer.toString((int)cell.getNumericCellValue());
					break;
				case BOOLEAN:
					data[i][j] = cell.getBooleanCellValue();
					break;	
		
				}
				
			}
			
			
		}
		
		return data;
		
	}
	
	
	
	public static Object[][] getTestDataFromExcelOf_Settings(String sheetName) {
	    File excelFile = new File(System.getProperty("user.dir") + "\\src\\main\\java\\com\\et\\qa\\testdata\\ET_SettingsPage.xlsx");
	    XSSFWorkbook workbook = null;
	    try {
	        FileInputStream fisExcel = new FileInputStream(excelFile);
	        workbook = new XSSFWorkbook(fisExcel);
	    } catch (Throwable e) {
	        e.printStackTrace();
	    }

	    XSSFSheet sheet = workbook.getSheet(sheetName);

	    int rows = sheet.getLastRowNum();
	    int cols = sheet.getRow(0).getLastCellNum();

	    Object[][] data = new Object[rows][cols];

	    for (int i = 0; i < rows; i++) {
	        XSSFRow row = sheet.getRow(i + 1);
	        if (row == null) {
	            continue; // Skip null rows
	        }

	        for (int j = 0; j < cols; j++) {
	            XSSFCell cell = row.getCell(j);
	            if (cell == null) {
	                continue; // Skip null cells
	            }
	            
	            CellType cellType = cell.getCellType();
	            switch (cellType) {
	                case STRING:
	                    data[i][j] = cell.getStringCellValue();
	                    break;
	                case NUMERIC:
	                    data[i][j] = Integer.toString((int) cell.getNumericCellValue());
	                    break;
	                case BOOLEAN:
	                    data[i][j] = cell.getBooleanCellValue();
	                    break;
	            }
	        }
	    }

	    return data;
	}
	
	public static Object[][] getTestDataFromExcelOf_SpeedTest1(String sheetName) {
	    File excelFile = new File(System.getProperty("user.dir") + "\\src\\main\\java\\com\\et\\qa\\testdata\\ET_SpeedTest1.xlsx");
	    XSSFWorkbook workbook = null;
	    try {
	        FileInputStream fisExcel = new FileInputStream(excelFile);
	        workbook = new XSSFWorkbook(fisExcel);
	    } catch (Throwable e) {
	        e.printStackTrace();
	    }

	    XSSFSheet sheet = workbook.getSheet(sheetName);

	    int rows = sheet.getLastRowNum();
	    int cols = sheet.getRow(0).getLastCellNum();

	    Object[][] data = new Object[rows][cols];

	    for (int i = 0; i < rows; i++) {
	        XSSFRow row = sheet.getRow(i + 1);
	        if (row == null) {
	            continue; // Skip null rows
	        }

	        for (int j = 0; j < cols; j++) {
	            XSSFCell cell = row.getCell(j);
	            if (cell == null) {
	                continue; // Skip null cells
	            }
	            
	            CellType cellType = cell.getCellType();
	            switch (cellType) {
	                case STRING:
	                    data[i][j] = cell.getStringCellValue();
	                    break;
	                case NUMERIC:
	                    data[i][j] = Integer.toString((int) cell.getNumericCellValue());
	                    break;
	                case BOOLEAN:
	                    data[i][j] = cell.getBooleanCellValue();
	                    break;
	            }
	        }
	    }
	   
	    
	    return data;
	}
	
	
	
	public static Object[][] getTestDataFromExcelOf_CustomFieldsTest(String sheetName) {
	    File excelFile = new File(System.getProperty("user.dir") + "\\src\\main\\java\\com\\et\\qa\\testdata\\ET_CustomFieldsTest.xlsx");
	    XSSFWorkbook workbook = null;
	    try {
	        FileInputStream fisExcel = new FileInputStream(excelFile);
	        workbook = new XSSFWorkbook(fisExcel);
	    } catch (Throwable e) {
	        e.printStackTrace();
	    }

	    XSSFSheet sheet = workbook.getSheet(sheetName);

	    int rows = sheet.getLastRowNum();
	    int cols = sheet.getRow(0).getLastCellNum();

	    Object[][] data = new Object[rows][cols];

	    for (int i = 0; i < rows; i++) {
	        XSSFRow row = sheet.getRow(i + 1);
	        if (row == null) {
	            continue; // Skip null rows
	        }

	        for (int j = 0; j < cols; j++) {
	            XSSFCell cell = row.getCell(j);
	            if (cell == null) {
	                continue; // Skip null cells
	            }
	            
	            CellType cellType = cell.getCellType();
	            switch (cellType) {
	                case STRING:
	                    data[i][j] = cell.getStringCellValue();
	                    break;
	                case NUMERIC:
	                    data[i][j] = Integer.toString((int) cell.getNumericCellValue());
	                    break;
	                case BOOLEAN:
	                    data[i][j] = cell.getBooleanCellValue();
	                    break;
	            }
	        }
	    }

	    return data;
	}
	
	
//	
//	public static Object[][] getTestDataFromExcelOf_Custom_Form(String sheetName) {
//	    File excelFile = new File(System.getProperty("user.dir") + "\\\\src\\\\main\\\\java\\\\com\\\\et\\\\qa\\\\testdata\\\\HD_CustomForm.xlsx");
//	    XSSFWorkbook workbook = null;
//	    try {
//	        FileInputStream fisExcel = new FileInputStream(excelFile);
//	        workbook = new XSSFWorkbook(fisExcel);
//	    } catch (Throwable e) {
//	        e.printStackTrace();
//	    }
//
//	    XSSFSheet sheet = workbook.getSheet(sheetName);
//
//	    int rows = sheet.getLastRowNum();
//	    int cols = sheet.getRow(0).getLastCellNum();
//
//	    Object[][] data = new Object[rows][cols];
//
//	    for (int i = 0; i < rows; i++) {
//	        XSSFRow row = sheet.getRow(i + 1);
//	        if (row == null) {
//	            continue; // Skip null rows
//	        }
//
//	        for (int j = 0; j < cols; j++) {
//	            XSSFCell cell = row.getCell(j);
//	            if (cell == null) {
//	                continue; // Skip null cells
//	            }
//	            
//	            CellType cellType = cell.getCellType();
//	            switch (cellType) {
//	                case STRING:
//	                    data[i][j] = cell.getStringCellValue();
//	                    break;
//	                case NUMERIC:
//	                    data[i][j] = Integer.toString((int) cell.getNumericCellValue());
//	                    break;
//	                case BOOLEAN:
//	                    data[i][j] = cell.getBooleanCellValue();
//	                    break;
//	            }
//	        }
//	    }
//
//	    return data;
//	}
//	
//	
	public static String captureScreenshot(WebDriver driver,String testName) {
		
		File srcScreenshot = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		String destinationScreenshotPath = System.getProperty("user.dir")+"\\Screenshots\\"+testName+".png";
		      
		try {
			FileHandler.copy(srcScreenshot,new File(destinationScreenshotPath));
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		return destinationScreenshotPath;
	}
//	
//	
//	
//	public static Object[][] getTestDataFromExcelOf_Validation(String sheetName) {
//	    File excelFile = new File(System.getProperty("user.dir") + "\\\\src\\\\main\\\\java\\\\com\\\\hd\\\\qa\\\\testdata\\\\HD_Validation.xlsx");
//	    XSSFWorkbook workbook = null;
//	    try {
//	        FileInputStream fisExcel = new FileInputStream(excelFile);
//	        workbook = new XSSFWorkbook(fisExcel);
//	    } catch (Throwable e) {
//	        e.printStackTrace();
//	    }
//
//	    XSSFSheet sheet = workbook.getSheet(sheetName);
//
//	    int rows = sheet.getLastRowNum();
//	    int cols = sheet.getRow(0).getLastCellNum();
//
//	    Object[][] data = new Object[rows][cols];
//
//	    for (int i = 0; i < rows; i++) {
//	        XSSFRow row = sheet.getRow(i + 1);
//	        if (row == null) {
//	            continue; // Skip null rows
//	        }
//
//	        for (int j = 0; j < cols; j++) {
//	            XSSFCell cell = row.getCell(j);
//	            if (cell == null) {
//	                continue; // Skip null cells
//	            }
//	            
//	            CellType cellType = cell.getCellType();
//	            switch (cellType) {
//	                case STRING:
//	                    data[i][j] = cell.getStringCellValue();
//	                    break;
//	                case NUMERIC:
//	                    data[i][j] = Integer.toString((int) cell.getNumericCellValue());
//	                    break;
//	                case BOOLEAN:
//	                    data[i][j] = cell.getBooleanCellValue();
//	                    break;
//	            }
//	        }
//	    }
//
//	    return data;
//	}
//	
//	
	public static Object[][] getTestDataFromExcelOf_Administration(String sheetName) {
	    File excelFile = new File(System.getProperty("user.dir") + "\\src\\main\\java\\com\\et\\qa\\testdata\\ET_AdministrationPage.xlsx");
	    XSSFWorkbook workbook = null;
	    try {
	        FileInputStream fisExcel = new FileInputStream(excelFile);
	        workbook = new XSSFWorkbook(fisExcel);
	    } catch (Throwable e) {
	        e.printStackTrace();
	    }

	    XSSFSheet sheet = workbook.getSheet(sheetName);

	    int rows = sheet.getLastRowNum();
	    int cols = sheet.getRow(0).getLastCellNum();

	    Object[][] data = new Object[rows][cols];

	    for (int i = 0; i < rows; i++) {
	        XSSFRow row = sheet.getRow(i + 1);
	        if (row == null) {
	            continue; // Skip null rows
	        }

	        for (int j = 0; j < cols; j++) {
	            XSSFCell cell = row.getCell(j);
	            if (cell == null) {
	                continue; // Skip null cells
	            }
	            
	            CellType cellType = cell.getCellType();
	            switch (cellType) {
	                case STRING:
	                    data[i][j] = cell.getStringCellValue();
	                    break;
	                case NUMERIC:
	                    data[i][j] = Integer.toString((int) cell.getNumericCellValue());
	                    break;
	                case BOOLEAN:
	                    data[i][j] = cell.getBooleanCellValue();
	                    break;
	            }
	        }
	    }

	    return data;
	}
//	
//
//	
//	
//	public static Object[][] getTestDataFromExcelOf_Teams(String sheetName) {
//	    File excelFile = new File(System.getProperty("user.dir") + "\\\\src\\\\main\\\\java\\\\com\\\\hd\\\\qa\\\\testdata\\\\HD_TeamsPage.xlsx");
//	    XSSFWorkbook workbook = null;
//	    try {
//	        FileInputStream fisExcel = new FileInputStream(excelFile);
//	        workbook = new XSSFWorkbook(fisExcel);
//	    } catch (Throwable e) {
//	        e.printStackTrace();
//	    }
//
//	    XSSFSheet sheet = workbook.getSheet(sheetName);
//
//	    int rows = sheet.getLastRowNum();
//	    int cols = sheet.getRow(0).getLastCellNum();
//
//	    Object[][] data = new Object[rows][cols];
//
//	    for (int i = 0; i < rows; i++) {
//	        XSSFRow row = sheet.getRow(i + 1);
//	        if (row == null) {
//	            continue; // Skip null rows
//	        }
//
//	        for (int j = 0; j < cols; j++) {
//	            XSSFCell cell = row.getCell(j);
//	            if (cell == null) {
//	                continue; // Skip null cells
//	            }
//	            
//	            CellType cellType = cell.getCellType();
//	            switch (cellType) {
//	                case STRING:
//	                    data[i][j] = cell.getStringCellValue();
//	                    break;
//	                case NUMERIC:
//	                    data[i][j] = Integer.toString((int) cell.getNumericCellValue());
//	                    break;
//	                case BOOLEAN:
//	                    data[i][j] = cell.getBooleanCellValue();
//	                    break;
//	            }
//	        }
//	    }
//
//	    return data;
//	}
//	
//	
//	
//	
//	public static Object[][] getTestDataFromExcelOf_SpeedTest(String sheetName) {
//	    File excelFile = new File(System.getProperty("user.dir") + "\\\\src\\\\main\\\\java\\\\com\\\\hd\\\\qa\\\\testdata\\\\HD_SpeedTest.xlsx");
//	    XSSFWorkbook workbook = null;
//	    try {
//	        FileInputStream fisExcel = new FileInputStream(excelFile);
//	        workbook = new XSSFWorkbook(fisExcel);
//	    } catch (Throwable e) {
//	        e.printStackTrace();
//	    }
//
//	    XSSFSheet sheet = workbook.getSheet(sheetName);
//
//	    int rows = sheet.getLastRowNum();
//	    int cols = sheet.getRow(0).getLastCellNum();
//
//	    Object[][] data = new Object[rows][cols];
//
//	    for (int i = 0; i < rows; i++) {
//	        XSSFRow row = sheet.getRow(i + 1);
//	        if (row == null) {
//	            continue; // Skip null rows
//	        }
//
//	        for (int j = 0; j < cols; j++) {
//	            XSSFCell cell = row.getCell(j);
//	            if (cell == null) {
//	                continue; // Skip null cells
//	            }
//	            
//	            CellType cellType = cell.getCellType();
//	            switch (cellType) {
//	                case STRING:
//	                    data[i][j] = cell.getStringCellValue();
//	                    break;
//	                case NUMERIC:
//	                    data[i][j] = Integer.toString((int) cell.getNumericCellValue());
//	                    break;
//	                case BOOLEAN:
//	                    data[i][j] = cell.getBooleanCellValue();
//	                    break;
//	            }
//	        }
//	    }
//
//	    return data;
//	}
}

