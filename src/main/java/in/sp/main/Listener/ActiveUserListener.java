package in.sp.main.Listener;

import jakarta.servlet.http.HttpSessionEvent;
import jakarta.servlet.http.HttpSessionListener;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Component;

import in.sp.main.Entity.UserRegister;

import java.time.LocalDateTime;
import java.util.*;

@Component
public class ActiveUserListener implements HttpSessionListener {

	
	 private static final Map<String, UserRegister> activeUsers = new HashMap<>();

	    public static Map<String,UserRegister> getActiveUsers() {
	    	
	        return activeUsers;
	        
	    }
	    
	    @Override
	    public void sessionCreated(HttpSessionEvent se) {
	        // Not needed here
	    }

	    @Override
	    public void sessionDestroyed(HttpSessionEvent se) {
	        HttpSession session = se.getSession();
	        String sessionId = session.getId();

	        if (activeUsers.containsKey(sessionId)) {
	            UserRegister userInfo = activeUsers.get(sessionId);
	            userInfo.setLogoutTime(LocalDateTime.now());
	            userInfo.setStatus("Inactive");
	        }
	    }
	    
	    public static void addUser(HttpSession session, UserRegister user) {
	    	            user.setStatus("Active");
	    	            user.setLoginTime(LocalDateTime.now());
	    	            activeUsers.put(session.getId(), user);
	    	            System.out.println("✅ User Logged In: " + user.getUserCode());
	    		     
	        
	    }

}
