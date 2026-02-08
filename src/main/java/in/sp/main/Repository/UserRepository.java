package in.sp.main.Repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import in.sp.main.Entity.UserRegister;



@Repository
public interface UserRepository extends JpaRepository<UserRegister, Long> {

	UserRegister findByUserCode(String userCode);

	//List<UserRegister> findByLoginDate(LocalDate now);
	
	@Query("SELECT u FROM UserRegister u WHERE DATE(u.loginTime) = CURRENT_DATE")
	List<UserRegister> findAllActiveToday();

	
	
}
