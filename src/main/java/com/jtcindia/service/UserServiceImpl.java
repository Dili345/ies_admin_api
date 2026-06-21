package com.jtcindia.service;

import java.util.List;
import java.util.stream.DoubleStream;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jtcindia.binding.DashboardCard;
import com.jtcindia.binding.LoginForm;
import com.jtcindia.entity.EligEntity;
import com.jtcindia.entity.UserEntity;
import com.jtcindia.repository.EligRepository;
import com.jtcindia.repository.PlanRepository;
import com.jtcindia.repository.UserRepository;
import com.jtcindia.utils.EmailsUtils;

@Service
public class UserServiceImpl implements UserService {

	@Autowired
	private UserRepository userRepo;

	@Autowired
	private PlanRepository planRepo;

	@Autowired
	private EmailsUtils emailsUtils;

	@Autowired
	private EligRepository eligRepo;

	@Override
	public String login(LoginForm loginForm) {
		// TODO Auto-generated method stub

		UserEntity entity = userRepo.findByEmailAndPwd(loginForm.getEmail(), loginForm.getPwd());
		if (entity == null) {
			return "Invalid Credentials";
		}
		if ("Y".equals(entity.getActiveSw()) && "UNLOCKED".equals(entity.getAccStatus())) {
			return "Success@role="+entity.getRoleId();

		} else {
			return "Account Locked/In-Active";
		}

	}

	@Override
	public boolean recoverPwd(String mail) {
		// TODO Auto-generated method stub

		UserEntity userEntity = userRepo.findByEmail(mail);
		if (null == userEntity) {
			return false;

		} else {

			String subject = "";
			String body = "";
			return emailsUtils.sendEmail(subject, body, mail);
		}

	}

	@Override
	public DashboardCard fetchDashboardInfo() {
		// TODO Auto-generated method stub

		long plansCount = planRepo.count();

		List<EligEntity> eliList = eligRepo.findAll();

		Long approvedCnt =

				eliList.stream().filter(ed -> ed.getPlanStatus().equals("AP")).count();

		Long deniedCnt = eliList.stream().filter(ed -> ed.getPlanStatus().equals("DN")).count();

		Double total = eliList.stream().mapToDouble(ed -> ed.getBenefitAmt()).sum();

		DashboardCard card = new DashboardCard();

		card.setPlansCnt(plansCount);

		card.setApprovedCnt(approvedCnt);
		card.setDeniedCnt(deniedCnt);
		card.setBeniftAmtGiven(total);

		return card;
	}

}
