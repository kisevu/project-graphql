package com.kisevu.works.intro.repo;

import com.kisevu.works.intro.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Author: kev.Ameda
 */
@Repository
public interface UserRepo extends JpaRepository<User,Long> {
}
