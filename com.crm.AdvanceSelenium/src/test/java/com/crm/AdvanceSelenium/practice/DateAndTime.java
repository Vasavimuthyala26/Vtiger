package com.crm.AdvanceSelenium.practice;

import com.crm.AdvanceSelenium.GenericLibrary.JavaUtitlity;

public class DateAndTime {

	public static void main(String[] args) {
		JavaUtitlity j=new JavaUtitlity();
		String data = j.getDateAndTime("dd-MM-yyyy");
		String data1 = j.getDateAndTime("hh-mm");
		System.out.println(data);
		System.out.println(data1);

		

	}

}
