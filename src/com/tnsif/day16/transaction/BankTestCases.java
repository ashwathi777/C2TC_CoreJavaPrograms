//Program to demonstrate Test Cases - Bank Test Case to validate AccNo
package com.tnsif.day16.transaction;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class BankTestCases {
	BankTranscation trans1;

	@ParameterizedTest
	@ValueSource(ints= {1001, 1006})
	void validateAccountTest(int accNo) {
		trans1 = new BankTranscation();
		boolean status = trans1.validateAccount(accNo);
	//	assertEquals(true, status);
		assertTrue(status);
	}

}