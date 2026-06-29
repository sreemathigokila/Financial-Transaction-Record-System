package com.wipro.ftrs.util;

public class InvalidTransactionException extends Exception{
	public String toString() {
		return "Invalid Transaction: Negative amount not allowed. ";
	}
}
