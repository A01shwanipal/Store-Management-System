package in.sp.main.Services;

import java.util.List;

import in.sp.main.Entity.UserRegister;

public interface  AdminServices{

	 // user register
	 public UserRegister registerUserService(UserRegister user);
	 
	 // for 8 digit code generate 
	  public String UserCodeGeneratorServices();
	  
	  List<UserRegister> getAllUsers();
	  
	
	  
	  
	


	    
	    
}