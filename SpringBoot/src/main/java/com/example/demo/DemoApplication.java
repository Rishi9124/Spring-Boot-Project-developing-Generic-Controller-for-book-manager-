package com.example.demo;

import com.example.demo.Entities.User;
import com.example.demo.dao.GeneralRepository;
//import com.example.demo.dao.UserRepository;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.Iterator;
import java.util.List;
import java.util.Optional;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		 SpringApplication.run(DemoApplication.class, args);


		// for single user
//		User user2 = new User();
//		user2.setNmae("Rishi");
//		user2.setCity("Ahmedabad");
//		user2.setStatus("I am java Programer");
//		User user1 = userRepository.save(user2);
//		System.out.println(user2);

 // multiple users
//		User user = new User();
//		user.setNmae("Ramesh");
//		user.setCity("Ahmedabad");
//		user.setStatus("senor java devloper");
//
//		User user1 = new User();
//		user1.setNmae("Alish");
//		user1.setCity("Ahmedabad");
//		user1.setStatus(" super senor java devloper");
//
//		List<User> users = List.of(user , user1);
//		Iterable<User> result = userRepository.saveAll(users);
//		System.out.println(result);

// update
//		Optional<User> optional =  userRepository.findById(1);
//		User user = optional.get();
//		user.setNmae("rishi");
//		User result = userRepository.save(user);
//
//		System.out.println(result);

//
//		Iterable<User> itr = userRepository.findAll();
//		itr.forEach(user3 -> System.out.println(user3));

		// delete
      //userRepository.deleteById(2);
  // cusgtom method
//		List<User> user = userRepository.findByCity("Ahmedabad");
//		user.forEach(e ->System.out.println(e));
	}

}
;