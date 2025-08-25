package data_driven_testing;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class WriteDataintoExcel {

	public static void main(String[] args) throws EncryptedDocumentException, IOException
	{
		FileInputStream fis = new FileInputStream("C:\\Users\\jdeen\\OneDrive\\Desktop\\Ex.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("CreateProduct");
		Row row = sh.getRow(1);
		Cell cell = row.createCell(7);
		cell.setCellType(CellType.STRING);
		cell.setCellValue("Productpass");
		FileOutputStream fos = new FileOutputStream("C:\\Users\\jdeen\\OneDrive\\Desktop\\Ex.xlsx");
		wb.write(fos);
		wb.close();	

	}

}
