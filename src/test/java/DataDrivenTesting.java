import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DataDrivenTesting {

	public static void main(String[] args) throws IOException {
		
		WebDriver driver = new ChromeDriver();
		
		
		
		FileInputStream file = new FileInputStream("C:\\Users\\heman\\OneDrive\\Desktop\\Selenium\\TestData.xlsx");
		
		XSSFWorkbook book = new XSSFWorkbook(file);
		
		XSSFSheet sheet = book.getSheet("Sheet1");
		
		int row= sheet.getLastRowNum();
		
		int column=sheet.getRow(1).getLastCellNum();
		
		
		for(int i=0 ; i<=row ; i++) {
			
			XSSFRow currentrow=sheet.getRow(i);
			
			for(int j=0 ; j<column ; j++) {
				
				XSSFCell currentcell=currentrow.getCell(j);
				System.out.print(currentcell.toString()+"  ");
				
			}
			System.out.println();
		}

	}

}
