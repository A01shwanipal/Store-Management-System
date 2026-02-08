package in.sp.main.Services;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.sp.main.Entity.UserRegister;
import in.sp.main.Repository.UserRepository;


@Service
public class UserServicesImpl implements UserServices {

	@Autowired
	private UserRepository userRepository;
	
	
	
	
	@Override
	public boolean UserloginUserService(String userCode, String password) {
		
		UserRegister user = userRepository.findByUserCode(userCode);
		
		 System.out.println("Fetched user from DB: " + user);
		
		if(user != null) {
			
			System.out.println("User Code: " + user.getUserCode());
	        System.out.println("Full Name: " + user.getFullname());
	        System.out.println("Email: " + user.getEmail());
	        System.out.println("Mobile: " + user.getMobile());
	        System.out.println("City: " + user.getCity());
	        System.out.println("Aadhaar: " + user.getAadhaar());
	        System.out.println("Password: " + user.getPassword());

			return password.equals(user.getPassword());
		}
		return false;
		
	}
	

}
