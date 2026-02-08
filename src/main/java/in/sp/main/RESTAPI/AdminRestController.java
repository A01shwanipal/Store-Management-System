package in.sp.main.RESTAPI;

import in.sp.main.Services.AdminServices;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

//@RestController
//@RequestMapping("/api/users")
//@CrossOrigin("*")
//public class AdminRestController {
//
//	
//	@Autowired
//    private AdminServices adminService;
//
///// 🔍 FILTER: Search by name/email + role + status
//    
//    public List<in.sp.main.Entity.UserRegister> filterUsers(
//            @RequestParam(required = false) String keyword,
//            @RequestParam(required = false) String role,
//            @RequestParam(required = false) String status
//    ) {
//        return adminService.filterUsers(keyword, role, status);
//    }
//
//    // 🗑 DELETE: Delete user by ID
//    @DeleteMapping("/{id}")
//    public String deleteUser(@PathVariable Long id) {
//        adminService.deleteUser(id);
//        return "User deleted with ID: " + id;
//    }
//
//    // ✏️ UPDATE: Update user details
//    @PutMapping
//    public in.sp.main.Entity.UserRegister updateUser(@RequestBody in.sp.main.Entity.UserRegister user) {
//        return adminService.updateUser(user);
//    }
//
//    // ✅ BONUS: Get all users (optional)
//    @GetMapping
//    public List<in.sp.main.Entity.UserRegister> getAllUsers() {
//        return adminService.getAllUsers();
//    }
//}
