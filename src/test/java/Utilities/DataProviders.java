package Utilities;

import java.io.IOException;
import java.util.Arrays;

import org.testng.annotations.DataProvider;

public class DataProviders {

	@DataProvider(name="RegisterData")
	public String[][] getData() throws IOException
	{
		String path= ".\\TestData\\20052025Data.xlsx";
		
		ExcelUtility xlutil= new ExcelUtility(path);
		
		int rows= xlutil.getRowCount("Random generator");
		int cols= xlutil.getCellCount("Random generator", 1);
		
		String regisData[][]= new String[rows][cols];
		
		for(int i=1;i<=rows;i++)
		{
			for(int j=0;j<cols;j++)
			{
				regisData[i-1][j]= xlutil.getCellData("Random generator", i, j);
			}
		}
		System.out.println("***********");
//		for(String []x:regisData)
//		{
//			for(String y:x)
//			{
//				System.out.print(y+"  ");
//			}
//			System.out.println();
//		}
		return regisData;
	}
}
