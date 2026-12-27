package controller;

import java.util.Scanner;

import service.ProductServiceImpl;
import service.ProductsService;

public class Admin {
	public static void main(String[] args) {

		ProductsService ps = new ProductServiceImpl();
		Scanner sc = new Scanner(System.in);

		while(true) {
			System.out.println("\n");
			System.out.println("==============================================");
			System.out.println("           PRODUCT MANAGEMENT SYSTEM         ");
			System.out.println("==============================================");
			System.out.println("                  MAIN MENU                   ");
			System.out.println("----------------------------------------------");
			System.out.println("     1. Add Product                           ");
			System.out.println("     2. View All Products                     ");
			System.out.println("     3. Update Product                        ");
			System.out.println("     4. Delete Product                        ");
			System.out.println("     5. Exit                                  ");
			System.out.println("----------------------------------------------");
			System.out.print("     Enter Your Choice : ");
			int choice=sc.nextInt();
			
			switch(choice) {
			case 1:
				
			}

		}
	}

}
