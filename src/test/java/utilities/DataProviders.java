package utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders {
  //DataProvider 1
	
	@DataProvider(name="LoginData")
	public String [][] getData() throws IOException{
		String path= ".\\testData\\openCart_LoginData.xlsx"; //taking xl file from testData
		ExcelUtility xlutility = new ExcelUtility(path); //creating an object for xlutility
		int totalrows = xlutility.getRowCount("Sheet1");
		int totalcells= xlutility.getCellCount("Sheet1", 1);
		String logindata[][] = new String[totalrows][totalcells]; //created for two dimension array which will store 
		for(int i=1;i<=totalrows;i++) {  //1  // read the data from xl storing in two dimensional array.
			for(int j=0; j<totalcells;j++) { //0  //i is row and j is cell
				logindata[i-1][j] = xlutility.getCellData("Sheet1", i, j);
			}
		}
		
		return logindata;
	}
	
	//DataProvider 2
	
	//DataProvider 3
	
}
