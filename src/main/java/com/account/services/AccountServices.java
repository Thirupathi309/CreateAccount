package com.account.services;

import java.util.List;

import com.account.binding.AccountRequest;
import com.account.binding.AccountResponse;

public interface AccountServices {

	public AccountResponse saveAccountId(AccountRequest request);
	
	public AccountResponse getAccountId(Integer accountId);
	
	public AccountResponse updatedAccountId(AccountRequest request,Integer accountId);
	
	public AccountResponse deleteAccountId(Integer accountId);
	
	public List<AccountResponse> getAccountDetails();
}
