package utilities;

	import org.apache.poi.ss.usermodel.DataFormatter;
	import org.apache.poi.xssf.usermodel.*;
	import java.io.FileInputStream;
	import java.io.FileOutputStream;

	public class ExcelUtil {
	    private static XSSFWorkbook workbook;
	    private static XSSFSheet sheet;
	    private static XSSFRow row;
	    private static XSSFCell cell;

	    public static void setExcelFile(String path, String sheetName) throws Exception {
	        FileInputStream file = new FileInputStream(path);
	        workbook = new XSSFWorkbook(file);
	        sheet = workbook.getSheet(sheetName);
	    }

	    public static String getCellData(int rowNum, int colNum) {
	        cell = sheet.getRow(rowNum).getCell(colNum);
	        DataFormatter formatter = new DataFormatter();
	        return formatter.formatCellValue(cell); 
	        }

	    public static void setCellData(String result, int rowNum, int colNum, String path) throws Exception {
	        row = sheet.getRow(rowNum);
	        cell = row.getCell(colNum);
	        if (cell == null) {
	            cell = row.createCell(colNum);
	        }
	        cell.setCellValue(result);
	        FileOutputStream fileOut = new FileOutputStream(path);
	        workbook.write(fileOut);
	        fileOut.close();
	    }
	}

