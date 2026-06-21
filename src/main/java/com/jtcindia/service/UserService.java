package com.jtcindia.service;

import com.jtcindia.binding.DashboardCard;
import com.jtcindia.binding.LoginForm;

public interface UserService {

	public String login(LoginForm loginForm);

	public boolean recoverPwd(String mail);

	public DashboardCard fetchDashboardInfo();

}
