package dataDrivenTestingFarmeword;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import com.crm.Data.Path;

public class RealTimeExcel {
	@Test
	public void main1() throws EncryptedDocumentException, IOException {
		String username1 = DWSdataReadingFromExcelFile.singleData(Path.getDwsLogin(), "sheet1",0,0);
		System.out.println(username1);
		String password1 = DWSdataReadingFromExcelFile.singleData(Path.getDwsLogin(), "sheet1",0,1);
		System.out.println(password1);
		String username2 = DWSdataReadingFromExcelFile.singleData(Path.getDwsLogin(), "sheet1",1,0);
		System.out.println(username2);
		String password2 = DWSdataReadingFromExcelFile.singleData(Path.getDwsLogin(), "sheet1",1,1);
		System.out.println(password2);
	}

}
