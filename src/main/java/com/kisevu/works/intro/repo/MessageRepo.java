package com.kisevu.works.intro.repo;

import com.kisevu.works.intro.entity.Message;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Author: kev.Ameda
 */
@Repository
public interface MessageRepo extends JpaRepository<Message,Long> {

}
