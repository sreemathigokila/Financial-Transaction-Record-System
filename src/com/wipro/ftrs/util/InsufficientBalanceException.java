package com.wipro.ftrs.util;

public class InsufficientBalanceException extends Exception {
	public String toString() {
		return "Balance is Insufficient.";
	}
}
