package in.sp.main;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import in.sp.main.dao.UserDao;
import in.sp.main.entity.User;

@SpringBootApplication
public class SpringbootProjectJdbcCrudApplication implements CommandLineRunner {
	@Autowired
	private UserDao userDao;

	public static void main(String[] args) {
		SpringApplication.run(SpringbootProjectJdbcCrudApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		
		//-------------------------INSERTION----------------------------------------------
		
		// TODO Auto-generated method stub
		//User user1 = new User("aishui","aish@gmail.com","female","pune");
	//	User user2 = new User("harshu","hars@gmail.com","female","mumbai");
		//boolean status = userDao.insertUser(user2);
		//if(status) {
			//System.out.println("usr inserted succesfully");
			
		//}
		//else {
			//System.out.println("User not inserted succesfully");
			
		//}
		
		
		//--------------= updation ------------------
		
		
		User user = new User("harshu","hars@gmail.com","female","nashik");
		boolean status = userDao.updateUser(user);
		if(status) {
			System.out.println("updation success");
			
		}
		else {
			System.out.println("updation failed");
			
		}
	}

}

