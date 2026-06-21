package com.jtcindia.service;

import java.util.List;

import com.jtcindia.binding.UnlockAccForm;
import com.jtcindia.binding.UserAccForm;

public interface AccountService {

	
	public boolean  createUserAccount(UserAccForm  accForm);
	
	
	public   List<UserAccForm>        fetchUserAccounts();
	
	public   UserAccForm  getUserAccById(Integer accId);
	
	
	public   String    changeAccStatus(Integer  accId, String status);
	
	
	
	public  String  unlockUserAccount(UnlockAccForm  unlockAccForm);
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
