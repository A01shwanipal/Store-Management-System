package in.sp.main.Services;

import java.security.SecureRandom;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.sp.main.Entity.UserRegister;
import in.sp.main.Repository.AdminRepository;


@Service
public class AdminServicesImpl implements AdminServices {
	
	
 @Autowired
private AdminRepository adminRepository;
  
  @Override
	public String UserCodeGeneratorServices() {
		final SecureRandom random = new SecureRandom();
		String code;
		do {
			code = String.format("%08d", random.nextInt(100_000_000));
		} while (adminRepository.existsByUserCode(code));

		return code;
	}
  
  
  @Override
	public UserRegister registerUserService(UserRegister user) {
		 String code = UserCodeGeneratorServices();
		  user.setUserCode(code);

		return adminRepository.save(user);

	}


  @Override
  public List<UserRegister> getAllUsers() {
	
	return adminRepository.findAll();
  }


  




  
	
}
