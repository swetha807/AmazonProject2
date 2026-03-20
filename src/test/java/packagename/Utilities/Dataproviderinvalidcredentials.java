package packagename.Utilities;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.ss.util.NumberToTextConverter;

import org.testng.annotations.DataProvider;

public class Dataproviderinvalidcredentials 
{
	
	@DataProvider()
	 public Object[][] invalidlogindetails() throws EncryptedDocumentException, IOException
	 {
		FileInputStream s1=new FileInputStream("D:\\project1\\AmazonProject2\\src\\test\\java\\packagename\\Utilities\\DataDriven\\Data.xlsx");
		Workbook wb=WorkbookFactory.create(s1);
		//DataFormatter formatter = new DataFormatter();

        //String mobileno = formatter.formatCellValue(wb.getSheet("login").getRow(0).getCell(0));
       // String password = formatter.formatCellValue(wb.getSheet("login").getRow(0).getCell(1));
		//String mobileno=NumberToTextConverter.toText(wb.getSheet("login").getRow(0).getCell(0).getNumericCellValue());
		//String password=wb.getSheet("login").getRow(0).getCell(1).getStringCellValue();
		String invalidmobileno=NumberToTextConverter.toText(wb.getSheet("invalidcredentials").getRow(0).getCell(0).getNumericCellValue());
		String invalidpassword=wb.getSheet("invalidcredentials").getRow(0).getCell(1).getStringCellValue();
		
		Object d1[][]=new Object[1][2];
		 //1st row-validmobileno. as UN and valid pwd
		 //d1[0][0]=mobileno;
		 //d1[0][1]=password;
		 d1[0][0]=invalidmobileno;
		 d1[0][1]=invalidpassword;
		return d1;
	 }
	
	 
}
