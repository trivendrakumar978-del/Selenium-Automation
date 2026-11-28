package learning;

import org.testng.annotations.DataProvider;

public class Data_Provider {
	//1.Delhi QutubMinar
		//2.Agra TajMahal
		//3.Hydrabad Charminar
		@DataProvider(name="searchdataset")
		public Object[][] getdata()
		{
			Object[][] searchkeyword=new Object[3][2];	
			searchkeyword[0][0]="Delhi";
		    searchkeyword[0][1]="QutubMinar";
		    
			searchkeyword[1][0]="Agra";	
			searchkeyword[1][1]="TajMahal";
			
			searchkeyword[2][0]="Hydrabad";	
			searchkeyword[2][1]="Charminar";
			return searchkeyword;
}
}