package com.jtcindia.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.jtcindia.entity.UserEntity;
import java.util.List;


public interface UserRepository  extends JpaRepository<UserEntity, Integer>{
	
	
	@Query("update  UserEntity  set  accStatus=:status where  userId=:userId")
	public Integer  updateAccStatus(Integer userId,String  status);



    public UserEntity   findByEmail(String email);

    public UserEntity findByEmailAndPwd(String email, String pwd);
 
    
    
    
    
    
    
    
    
    
}
