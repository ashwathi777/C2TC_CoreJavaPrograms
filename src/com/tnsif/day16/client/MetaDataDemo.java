//Program to demonstrate Database MetaData and ResultSet Metadata
package com.tnsif.day16.client;

import com.tnsif.day16.metadata.DBMetaData;

public class MetaDataDemo {

	public static void main(String[] args) {
		DBMetaData.showDatabaseMetataData();
		DBMetaData.showRSMetadata();

	}

}