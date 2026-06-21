package com.jtcindia.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Random;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jtcindia.binding.UnlockAccForm;
import com.jtcindia.binding.UserAccForm;
import com.jtcindia.entity.UserEntity;
import com.jtcindia.repository.UserRepository;
import com.jtcindia.utils.EmailsUtils;

@Service
public class AccountServiceImpl implements AccountService {

	@Autowired
	private UserRepository userRepo;

	@Autowired
	private EmailsUtils emailsUtils;

	@Override
	public boolean createUserAccount(UserAccForm accForm) {

		UserEntity entity = new UserEntity();
		BeanUtils.copyProperties(accForm, entity);
		// set randow pwd
		entity.setPwd(generatePwd());
		// set acc status
		entity.setAccStatus("LOCKED");
		entity.setActiveSw("Y");

		userRepo.save(entity);

		// send email

		String subject = "";
		String body = "";

		return emailsUtils.sendEmail(subject, body, accForm.getEmail());
	}

	@Override
	public List<UserAccForm> fetchUserAccounts() {
		// TODO Auto-generated method stub

		List<UserEntity> userEntities = userRepo.findAll();

		List<UserAccForm> users = new ArrayList<UserAccForm>();

		for (UserEntity userEntity : userEntities) {
			UserAccForm user = new UserAccForm();
			BeanUtils.copyProperties(userEntity, user);

			users.add(user);

		}

		return users;
	}

	@Override
	public UserAccForm getUserAccById(Integer accId) {
		// TODO Auto-generated method stub
		Optional<UserEntity> optional = userRepo.findById(accId);

		if (optional.isPresent()) {
			UserEntity userEntity = optional.get();
			UserAccForm user = new UserAccForm();

			BeanUtils.copyProperties(userEntity, user);
			return user; 
		}

		return null;
	}

	@Override
	public String changeAccStatus(Integer userId, String status) {
		// TODO Auto-generated method stub
	int cnt	= userRepo.updateAccStatus(userId, status);
		
	if (cnt>0) {
		return "Status Changed";
	}
	return "Failed To Change";
		
	}

	@Override
	public String unlockUserAccount(UnlockAccForm unlockAccForm) {
		// TODO Auto-generated method stub
	UserEntity entity	= userRepo.findByEmail(unlockAccForm.getEmail());
	 
	entity.setPwd(unlockAccForm.getNewPwd());
	entity.setAccStatus("UNLOCKED");
	
	userRepo.save(entity);
	return    "Account Unlocked";
	}

	private String generatePwd() {
		String upperAlphabet = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
		String lowerAlphabet = "abcdefghijklmnopqrstuvwxyz";
		String numbers = "0123456789";

		// combine all strings
		String alphaNumeric = upperAlphabet + lowerAlphabet + numbers;

		// create random string builder
		StringBuilder sb = new StringBuilder();

		// create an object of Random class
		Random random = new Random();

		// specify length of random string
		int length = 6;

		for (int i = 0; i < length; i++) {

			// generate random index number
			int index = random.nextInt(alphaNumeric.length());

			// get character specified by index
			// from the string
			char randomChar = alphaNumeric.charAt(index);

			// append the character to string builder
			sb.append(randomChar);
		}

		return sb.toString();

	}

}
