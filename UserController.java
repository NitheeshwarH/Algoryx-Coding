package com.mits.contoller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.mits.model.User;
import com.mits.service.UserService;

import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("api/users")
public class UserController {
	@Autowired
	private UserService service;
	@PostMapping("register")
	public ResponseEntity<?> register(@RequestBody User u){
		service.save(u);
		return new ResponseEntity<>(u,HttpStatus.CREATED);
	}
//	@PostMapping("login")
//	public ResponseEntity<?> login(@RequestParam String email,@RequestParam String pass,@HttpSession session){
//		User u=service.getByEmail(email);
//		if(u!=null) {
//			if(pass.equals(u.getPassword())) {
//				session.setAttribute("user",u);
//				return new ResponseEntity<>("Login Successful",HttpStatus.OK);
//			}
//			else {
//				session.invalidate();
//				return new ResponseEntity<>("Password Doesnt Match",HttpStatus.UNAUTHORIZED);
//			}
//		}
//		else {
//			session.invalidate();
//			return new ResponseEntity<>("Email is not registered",HttpStatus.OK);
//		}		
//	}
//	
	@PostMapping("/login")
	public ResponseEntity<?> login(@RequestParam String email,
	                               @RequestParam String password,
	                               HttpSession session) {

	    User user = service.getByEmail(email);

	    if (user == null) {
	        return new ResponseEntity<>("Email Not Found",HttpStatus.NOT_FOUND);
	    }

	    if (!password.equals(user.getPassword())) {
	        return new ResponseEntity<>("Invalid password",HttpStatus.NOT_FOUND);
	    }

	    session.setAttribute("user", user);

	    Map<String, Object> response = new HashMap<>();
	    response.put("message", "Login Successful");
	    response.put("id", user.getId());
	    response.put("name", user.getName());
	    response.put("email", user.getEmail());
	    response.put("role", user.getRole());

	    return new ResponseEntity<>(response,HttpStatus.OK); 
	}
	
	@GetMapping("/")
	public ResponseEntity<?> getAll(HttpSession session){
		User u=(User) session.getAttribute("user");
		if(u==null){
			return new ResponseEntity<>("Please Login First",HttpStatus.UNAUTHORIZED);
		}
		else if(u.getRole().equalsIgnoreCase("admin")) {
			List<User> li=service.getAll();
			return new ResponseEntity<>(li,HttpStatus.OK);
		}
		else {
			return new ResponseEntity<>("Access Denied. Admin only.",HttpStatus.FORBIDDEN);
		}
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<?> getById(@PathVariable int id){
		return new ResponseEntity<>(service.getById(id),HttpStatus.OK);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<?> edit(@PathVariable int id,@RequestBody User user){
		User u=service.getById(id);
		u.setEmail(user.getEmail());
		u.setName(user.getName());
		u.setPassword(user.getPassword());
		u.setRole(user.getRole());
		service.save(u);
		return new ResponseEntity<>("Updated Successfully",HttpStatus.OK);		
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<?> del(@PathVariable int id){
		User u=service.getById(id);
		service.delById(id);
		return new ResponseEntity<>("Deleted Successfully",HttpStatus.OK);
	}
	
	@GetMapping("/{id}/submissions")
	public ResponseEntity<?> sub(@PathVariable int id){
		User u=service.getById(id);
		return new ResponseEntity<>(u.getSubmission(),HttpStatus.OK);
	}
	
	@GetMapping("/{id}/problems")
	public ResponseEntity<?> getProbs(@PathVariable int id){
		User u=service.getById(id);
		return new ResponseEntity<>(u.getProblem(),HttpStatus.OK);
	}
	
}
