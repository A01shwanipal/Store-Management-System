package in.sp.main.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.sp.main.Entity.UserRegister;



@Repository
public interface AdminRepository extends JpaRepository<UserRegister, Long> {
	
	boolean existsByUserCode(String userCode);
	
	List<UserRegister> findAll(); 
	
}
