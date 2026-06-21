package com.jtcindia.service;

import java.util.List;

import com.jtcindia.binding.UnlockAccForm;

public interface AccountService {

	
	public boolean  createUserAccount(UserAccountForm  accForm);
	
	
	public   List<UserAccountForm>        fetchUserAccounts();
	
	public   UserAccountForm  getUserAccById(Integer accId);
	
	
	public   String    changeAccStatus(Integer  accId, String status);
	
	
	
	public  String  unlockUserAccount(UnlockAccForm  unlockAccForm);
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
