package packagename.Utilities;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.ss.util.NumberToTextConverter;

import org.testng.annotations.DataProvider;

public class DataprovidernewuserRegistration 
{
	
	@DataProvider()
	 public Object[][] Newusercredentials() throws EncryptedDocumentException, IOException
	 {
		FileInputStream s1=new FileInputStream("D:\\project1\\SeleniumProject1\\DataDriven\\Data.xlsx");
		Workbook wb=WorkbookFactory.create(s1);
		
		String username=wb.getSheet("Newusercredentials").getRow(0).getCell(0).getStringCellValue();
		String password=wb.getSheet("Newusercredentials").getRow(0).getCell(1).getStringCellValue();
		
		Object d1[][]=new Object[1][2];
		 //1st row-validmobileno. as UN and valid pwd
		 //d1[0][0]=mobileno;
		 //d1[0][1]=password;
		 d1[0][0]=username;
		 d1[0][1]=password;
		return d1;
		 
		
	 }
	
	 
}
