package com.image.bank;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Customer{
	int id;
	String name;
    int age;
    //List<BankAccount> accountList = new ArrayList<>();  //Customer who have any account doesn't have any account details
    
    public Customer(int id , String name , int age) {
    	this.id = id;
    	this.name=name;
    	this.age=age;
    }
    
    
    public String toString() {
    	return "Customer [ id : " + id + " , Name : " + name + " , Age : " + age + " ]";
    }
}

class BankAccount{
	int accountNumber;
	Customer customer;
	double balance;
	String accountType;	
	
	public BankAccount(int accountNumber, Customer customer , double balance ,String accountType) {
		this.accountNumber = accountNumber;
		this.customer = customer;
		this.balance = balance;
		this.accountType = accountType;
	}
	
	public int getAccountNumber() {
		return accountNumber;
	}

	public Customer getCustomer() {
		return customer;
	}

	public double getBalance() {
		return balance;
	}

	public String getAccountType() {
		return accountType;
	}


	public String toString() {
		return "Bank [ Account Number : " + accountNumber + " , Customer : " + customer + " , balance : " + balance + " , accountType : "+ accountType + " ]";
	}
}

class Transaction{
	int transactionId;
	BankAccount bankAccount;
	double amount;
	String transactionType;
	
	
	public Transaction(int transactionId , BankAccount bankAccount , double amount,String transactionType) {
		this.transactionId = transactionId;
		this.bankAccount = bankAccount;
		this.amount = amount;
		this.transactionType = transactionType;
		
		if(transactionType.equalsIgnoreCase("WITHDRAWAL")) {
			if(bankAccount.balance < amount){
				System.out.println("\n\nInsufficient balance in account number " + bankAccount.accountNumber );
			}
			else {
				bankAccount.balance -= amount;
			}
		}
		else {
			bankAccount.balance += amount; 
		}
	}
	
	
	
	public String toString() {
		return "Transaction [ TransactionId : " + transactionId + " , BankAccount : " + bankAccount + " , Amount : " + amount + " , transactionType : " + transactionType + " ]";
	}
}


public class BankManagementSystem {
	static Scanner sc= new Scanner(System.in);
	static Connection con  = null;
	static PreparedStatement st = null;
	
	public static void createBankDb(Connection con ){
		String query = "create database bankSystem";
		Statement st;
		try {
			st = con.createStatement();
			int row = st.executeUpdate(query);
			if(row==0) {
				System.out.println("successfully created db bankSystem");
			}
			else {
				System.out.println("something not good");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	public static boolean createCustomerSchema() throws SQLException{
		String query = "create table customer ( id int , name varchar(50), age int);";
		Statement st = con.createStatement();
		int row = st.executeUpdate(query);
		if(row == 0) {
			return true;
		}
		else {
			return false;
		}
	}
	
	public static void createNewCustomer(Customer customer) {
		String query = "insert into customer values(?,?,?)";
		try {
			st = con.prepareStatement(query);
			st.setInt(1, customer.id);
			st.setString(2,customer.name);
			st.setInt(3, customer.age);
			
			int row = st.executeUpdate();
			if(row > 0) {
				System.out.println("New customer created successfully");
			}
			else {
				System.out.println("there is somethind wrong! NO customer created");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	public static void updateCustomerById(int id,String name,int age) {
		String query = "update customer set name = ? and age = ? where id = ?";
		try {
			st = con.prepareStatement(query);
			st.setString(1, name);
			st.setInt(2, age);
			st.setInt(3, id);
			int row = st.executeUpdate();
			if(row > 0) {
				System.out.println("updated successfully");
			}
			else {
				System.out.println("somethind went wrong !");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	public static void deleteCustomerById(int id) {
		String query = "delete from customer where id = ?";
		try {
			st = con.prepareStatement(query);
			st.setInt(1, id);
			int row = st.executeUpdate();
			if(row > 0) {
				System.out.println("deleted successfully");
			}
			else {
				System.out.println("somethind went wrong !");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	public static void findCustomerBy(int id) {
		String query = "select * from customer where id = ?";
		try {
			st = con.prepareStatement(query);
			st.setInt(1, id);
			ResultSet rs = st.executeQuery();
			if(rs != null) {
				System.out.println("Name :" + rs.getString(2) + " , Age : " + rs.getInt(3));
			}
			else {
				System.out.println("Something went wrong");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	
	public static void findAllCustomer() {
		String query = "select * from customer;";
		try {
			st = con.prepareStatement(query);
			ResultSet rs = st.executeQuery();
			while(rs != null) {
				System.out.println("Name :" + rs.getString(2) + " , Age : " + rs.getInt(3));
			}
			System.out.println("Something went wrong");
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	
	public static void createAccountSchema() {
		String query = "CREATE TABLE Account ("
	             + "account_No INT PRIMARY KEY, "
	             + "account_type VARCHAR(50), "
	             + "balance DOUBLE, "
	             + "customer_Id INT"
	             + ")";

		try {
			Statement st = con.createStatement();
			int val = st.executeUpdate(query);
			if(val == 0) {
				System.out.println("Account schema successfully created");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	public static void openNewAccount(BankAccount account) {
		String query = "insert into Account (account_No , account_type , balance , customer_Id) values(?,?,?,?)";
		try {
		    st = con.prepareStatement(query);
		    st.setInt(1, account.getAccountNumber());
		    st.setString(2, account.accountType);
		    st.setDouble(3, account.balance);
		    st.setInt(4, account.customer.id);
			int val = st.executeUpdate(query);
			
			if(val > 0) {
				System.out.println("Welcome ! Your Account successfully created.");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	public static boolean createTransactionSchema() throws SQLException{
		String query = "create table transaction ( transaction_id int , transaction_type varchar(50), amount double , sender_id int , receiver_id int);";
		Statement st = con.createStatement();
		int row = st.executeUpdate(query);
		if(row == 0) {
			return true;
		}
		else {
			return false;
		}
	}
	

	public static void newTransaction(Transaction transaction) {
		String query = "insert into Account (account_No , account_type , balance , customer_Id) values(?,?,?,?)";
		try {
		    st = con.prepareStatement(query);
		    st.setInt(1, account.getAccountNumber());
		    st.setString(2, account.accountType);
		    st.setDouble(3, account.balance);
		    st.setInt(4, account.customer.id);
			int val = st.executeUpdate(query);
			
			if(val > 0) {
				System.out.println("Welcome ! Your Account successfully created.");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	
	
	
	
	public static void main(String[] args) {
		try {
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/bankSystem","root","root123");
			//createBankDb(con);
			//createCustomerSchema(con);
     		//createAccountSchema();
			//createTransactionSchema();
//			System.out.println("You have more options : Please choose one");
//			System.out.println("1. you want to create the new customer ? ");
//			System.out.println("2. you want to update the existing customer ? ");
//			System.out.println("3. you want to delete the existing customer ? ");
//			System.out.println("4. you want to access the existing customer by id? ");
//			System.out.println("5. you want to access all the existing customer ? ");
//			
//			
//			
//			int choice = 0;
//			while(choice > 0) {
//				switch(choice){
//				case 1:System.out.println("Please enter the customer details");
//						System.out.println("Please enter customer id");
//						int id = sc.nextInt();
//						System.out.println("please enter the customer name");
//						sc.nextLine();
//						String name = sc.nextLine();
//						System.out.println("Please enter the customer age");
//						int age = sc.nextInt();
//						Customer customer = new Customer(id,name,age);
//						createNewCustomer(customer);
//						
//				case 2: System.out.println("Please enter the customer details");
//						System.out.println("Please enter customer id who data You want to update");
//						id = sc.nextInt();
//						System.out.println("please enter the customer name");
//						sc.nextLine();
//						name = sc.nextLine();
//						System.out.println("Please enter the customer age");
//						age = sc.nextInt();
//						updateCustomerById(id,name,age);
//						
//				case 3: System.out.println("Please enter customer id who data You want to delete");
//						id = sc.nextInt();
//						deleteCustomerById(id);
//				
//				case 4: System.out.println("Please enter customer id who data You want Access");
//						id = sc.nextInt();
//						findCustomerBy(id);
//						
//				case 5: findAllCustomer();
//				
//				
//			}
		//	}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}
}
