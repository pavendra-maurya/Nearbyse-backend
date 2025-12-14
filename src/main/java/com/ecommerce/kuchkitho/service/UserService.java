package com.ecommerce.kuchkitho.service;

import com.ecommerce.kuchkitho.model.LoginUser;
import com.ecommerce.kuchkitho.model.Role;
import com.ecommerce.kuchkitho.model.User;



import java.util.*;

public interface UserService {

	Object save(LoginUser user,Set<Role> Roles);
    List<User> findAll();
    void delete(long id);
    User findOne(String username);

    User findById(Long id);
}
