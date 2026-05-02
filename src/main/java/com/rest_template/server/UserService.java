package com.rest_template.server;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.rest_template.dto.User;
import com.rest_template.entity.Todos;
import com.rest_template.repository.UserRepository;

@Service
public class UserService {
	
	@Autowired
	private UserRepository userRepo;
	
	@Autowired
	private RestTemplate restTemplate;
	
	private final String BaseUrl = "https://jsonplaceholder.typicode.com/todos";

	
	//get user
	
     public User getUser(Long id) {
    	 String url = BaseUrl +"/" +id;
    	 return restTemplate.getForObject(url, User.class);
     }
   
  
	
     public List<User> getAll() {
    	    User[] response = restTemplate.getForObject(BaseUrl, User[].class);
    	    return Arrays.asList(response);
    	}
	
     public Todos saveDb(User user) {

    	    Todos t1 = new Todos();

    	    BeanUtils.copyProperties(user, t1);

    	    return userRepo.save(t1);
    	}
}
