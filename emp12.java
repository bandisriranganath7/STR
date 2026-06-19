package Organisation;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

// wtjp establish the connection between java application and work bench to create table of employee 
// for following details empid,name,jobrole,hire_date,salary
public class emp12 
{
	public static void main(String[] args) 
	{
		String url = "jdbc:mysql://localhost:3306/mits1";
		try(Connection c2 = DriverManager.getConnection(url,"root","Ranga@123"))
		{
			System.out.println("Connection Build Successfuly!");
			Statement st = c2.createStatement();
			int n = st.executeUpdate("create table emp12(emp_id int primary key, emp_name varchar(10),jobrole varchar(15),hire_date varchar(20),salary int)");
			System.out.println("Table created Successfully!"+n);
		}
		catch(SQLException e)
		{
			e.printStackTrace();
		}
	}
}
