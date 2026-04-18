package com.corejava.java17;

public class TextBlock {

	public static void main(String[] args) {
		
		String sql = "SELECT * FROM users\n" +
				"WHERE name = \"Niranjan\" AND\n" +
				"status = \"ACTIVE\";";

		System.out.println("Before Text Block :"+sql);
		
		
		String sqll = """
				SELECT * FROM users
				WHERE name = "Niranjan"
				AND status = "ACTIVE"				
				""";
		
		System.out.println("After Text Block :"+sql);
	}
}
