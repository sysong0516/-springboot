package com.example.board.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.example.board.domain.ResponseDTO;
import com.example.board.domain.User;
import com.example.board.service.MemberService;

import jakarta.servlet.http.HttpSession;

@Controller
public class MemberController {
	
	@Autowired
	private MemberService memberService;
	
	@GetMapping("/auth/join")
	public String join() {
		return "User/join";
	}
	
	@PostMapping("/auth/join")
	@ResponseBody
	public ResponseDTO<?> insertUser(@RequestBody User user){
		
		User findUser = memberService.getUser(user.getUsername());
		if(findUser.getUsername()==null) {
			memberService.insertUser(user);
			
			//응답코드와 username을 동시에 return하기 위해 ResponseDTO class를 만들었다.
			return new ResponseDTO<>( HttpStatus.OK.value(), user.getUsername()+"님 회원가입완료");
		}
		else {
			return new ResponseDTO<>( HttpStatus.BAD_REQUEST.value(), "중복된 아이디"); 
		}
	}
	
	@GetMapping("/auth/login")
	public String login() {
		return "login";
	}
	
	@PostMapping("/auth/login")
	@ResponseBody
	public ResponseDTO<?> authUser(@RequestBody User user, HttpSession session){
		User findUser = memberService.getUser(user.getUsername());
		if(findUser.getUsername()==null) {
			return new ResponseDTO<>( HttpStatus.BAD_REQUEST.value(), "없는 아이디입니다"); 
		}
		else {
			String auth=memberService.chkPassword(findUser, user.getPassword());
			if(auth=="success 성공이라는 뜻") {
				session.setAttribute("principal", findUser);
				return new ResponseDTO<>( HttpStatus.OK.value(), auth); 
			}
			else {
				return new ResponseDTO<>( HttpStatus.BAD_REQUEST.value(), auth); 
			}
		}
	}
	
	@GetMapping("/auth/logout")
	public String logout(HttpSession session) {
		
		session.invalidate();
		
		return "redirect:/";
	}
	
	@GetMapping("/auth/info")
	public String info(HttpSession session, Model model) {
		User principal = (User)session.getAttribute("principal");
		
		//db에서 가져오는편이 낫다 세션에 저장되는 정보는 한정적이니까
		User userInfo = memberService.getUser(principal.getUsername());
		
		//모델에 담아서 보내면 정보를 포함해서 info.html을 부를수있다.
		model.addAttribute("info", userInfo);
		
		return "info";
	}

	@PostMapping("/auth/info")
	@ResponseBody
	public ResponseDTO<?> saveInfo(@RequestBody User user, HttpSession session) {
		User updated = memberService.updateUser(user);
		session.setAttribute("principal", updated);
		return new ResponseDTO<>(HttpStatus.OK.value(),"수정완료");
	}
	
	@DeleteMapping("/auth/user")
	@ResponseBody
	public ResponseDTO<?> deleteInfo(@RequestParam int id, HttpSession session){
		memberService.deleteUser(id);
		session.invalidate();
		return new ResponseDTO<>(HttpStatus.OK.value(),"삭제완료");
	}
//	
//	@PostMapping("/auth/join2")
//	public String insertUser2(User user) {
//		
//		memberService.insertUser(user);
//		
//		return "index";
//		
//	}
	
	
}
