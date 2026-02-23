package com.account.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.account.binding.AccountRequest;
import com.account.binding.AccountResponse;
import com.account.entity.Account;
import com.account.repo.AccountRepo;


@Service

public class AccountServiceImp implements AccountServices {
	
	private AccountRepo accountRepo;

	public AccountServiceImp(AccountRepo accountRepo) {
		this.accountRepo = accountRepo;
	}

	@Override
	public AccountResponse saveAccountId(AccountRequest request) {	
		// Create Entity object
	    Account a = new Account();  
	 // Copy DTO → Entity
	    BeanUtils.copyProperties(request, a);       
	    
	    Account saveResult = accountRepo.save(a);   // Save to DB
	    
	    AccountResponse accountResponse = new AccountResponse(); // Create Response DTO
	    BeanUtils.copyProperties(saveResult, accountResponse);   // Copy Entity → DTO
	    
	    return accountResponse;                    // Return response
	}

	@Override
	public AccountResponse getAccountId(Integer accountId) {
		Optional<Account> byId = accountRepo.findById(accountId);
		if(byId.isPresent()) {
			Account account = byId.get();
			AccountResponse accountResponse = new AccountResponse();
			BeanUtils.copyProperties(account, accountResponse);
			return accountResponse;
		}else {
		return null;
	}
	}

	@Override
	public AccountResponse updatedAccountId(AccountRequest request, Integer accountId) {
	      Optional<Account> byId = accountRepo.findById(accountId);
	      if(byId.isPresent()) {
	    	  Account account = byId.get();
	    	  
	    	  if(request.getAccountNumber()!=null && !(request.getAccountNumber().isEmpty())) {
	    		  account.setAccountNumber(request.getAccountNumber());
	    	  }
	    	  
	    	  if(request.getAccountType()!=null && !(request.getAccountType().isEmpty())) {
	    		  account.setAccountType(request.getAccountType());
	    	  }
	    	  
	    	  if(request.getIfscCode()!=null && !(request.getIfscCode().isEmpty())) {
	    		  account.setIfscCode(request.getIfscCode());
	    	  }
	    	  
	    	  if(request.getBranchName()!=null && !(request.getBranchName().isEmpty())) {
	    		  account.setBranchName(request.getBranchName());
	    	  }
	    	  
	    	  if(request.getBalance()!=null) {
	    		  account.setBalance(request.getBalance());
	    	  }
	    	  
	    	  if(request.getOpeningDate()!=null) {
	    		  account.setOpeningDate(request.getOpeningDate());
	    	  }
	    	  
	    	  if(request.getStatus()!=null && !(request.getStatus().isEmpty())) {
	    		  account.setStatus(request.getStatus());
	    	  }
	    	  
	    	  accountRepo.save(account);
	    	  
	    	  
	    	  AccountResponse accountResponse2 = new AccountResponse ();
	    	  BeanUtils.copyProperties(account, accountResponse2);
	    	  return accountResponse2;
	      }
		return null;
	}

	@Override
	public AccountResponse deleteAccountId(Integer accountId) {
	Optional<Account> byId = accountRepo.findById(accountId);
	if(byId.isPresent()) {
		Account account = byId.get();
		accountRepo.deleteById(accountId);
		
		AccountResponse accountResponse = new AccountResponse();
		BeanUtils.copyProperties(account, accountResponse);
		return accountResponse;
	} else {
		return null;
	}
	}

	@Override
	public List<AccountResponse> getAccountDetails() {
		// TODO Auto-generated method stub
		return null;
	}
	

}
