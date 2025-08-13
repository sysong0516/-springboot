package com.example.board.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.board.domain.RoleType;
import com.example.board.domain.User;
import com.example.board.repository.UserRepository;

@Service
public class MemberService {
	
	@Autowired
	private UserRepository userRepository;
	
	//컨트롤러에서 회원가입 정보를 받아와서
	//권한을 부여하고 DB에 삽입해주는 메서드
	
	@Transactional
	public void insertUser(User user) {
		user.setRole(RoleType.USER);
		
		userRepository.save(user);	
	}
	public User getUser(String username) {
		User findUser = userRepository.findByUsername(username).orElseGet(()->{
			return new User();
		});
		return findUser;
	}
	
	public String chkPassword(User user, String password) {
		if(user.getPassword().equals(password)) {
			return "success 성공이라는 뜻";
		}
		else {
			return "failed 실패했다는 뜻";
		}
	}
	
	@Transactional
	public User updateUser(User user) {
		User findUser = userRepository.findById(user.getId()).get();
		findUser.setUsername(user.getUsername());
		findUser.setPassword(user.getPassword());
		findUser.setEmail(user.getEmail());
		
//		userRepository.save(findUser);
		//jpa의 영속객체로 등록된 findUser의 변화가 메서드가 끝날때 바로 적용된다 updateUser가 Transactional로 지정되었기때문에
		//findById이후에도 메서드가 끝날때까지 트랜잭션이 끝나지않는다.
		return findUser;
	}
	
	public void deleteUser(int userId) {
		userRepository.deleteById(userId);
	}
	
}
