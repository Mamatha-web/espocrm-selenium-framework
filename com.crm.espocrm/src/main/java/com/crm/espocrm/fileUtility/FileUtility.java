package com.crm.espocrm.fileUtility;

import java.io.FileInputStream;
import java.util.Properties;

import com.crm.espocrm.ipathUtility.IpathUtility;

public class FileUtility {

	public String getDataFromPropertiesFile(String key) throws Throwable {

		FileInputStream fis = new FileInputStream(IpathUtility.propertiesUtility);
		Properties pObj = new Properties();
		pObj.load(fis);
		String data = pObj.getProperty(key);

		return data;
	}

}
