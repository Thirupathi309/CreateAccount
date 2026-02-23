package com.account.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.account.binding.AccountRequest;
import com.account.binding.AccountResponse;
import com.account.services.AccountServices;

//import io.swagger.v3.oas.annotations.parameters.RequestBody;


@RestController
@RequestMapping("/account{api}")

public class AccountController {
	
	private AccountServices accountServices;

	public AccountController(AccountServices accountServices) {
		this.accountServices = accountServices;
	}
	
	@PostMapping("/saveAccountId")
	public ResponseEntity<AccountResponse> saveAccountId(AccountRequest request) {	
		AccountResponse saveAccountId = accountServices.saveAccountId(request);
		return new ResponseEntity<AccountResponse>(saveAccountId,HttpStatus.ACCEPTED);	
	}
	@GetMapping("getAccountId")
	public ResponseEntity<AccountResponse>  getAccountId(@RequestParam Integer accountId) {
		AccountResponse accountId2 = accountServices.getAccountId(accountId);
		return new ResponseEntity<AccountResponse>(accountId2,HttpStatus.GATEWAY_TIMEOUT);
	}
	@PutMapping("/updatedAccountId")
	public ResponseEntity<AccountResponse>  updatedAccountId(@RequestBody AccountRequest request, @RequestParam Integer accountId) {
		AccountResponse updatedAccountId = accountServices.updatedAccountId(request, accountId);
		return new ResponseEntity<AccountResponse>(updatedAccountId ,HttpStatus.UPGRADE_REQUIRED);	
	}
	@DeleteMapping("/deleteAccountId")
	public ResponseEntity<AccountResponse>deleteAccountId(@RequestParam Integer accountId) {
		AccountResponse deleteAccountId = accountServices.deleteAccountId(accountId);
		return new ResponseEntity<AccountResponse>(deleteAccountId,HttpStatus.BAD_REQUEST);
	}
	

}
