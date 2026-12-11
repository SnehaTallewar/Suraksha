
package com.suraksha.Suraksha.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.suraksha.Suraksha.model.Users;
import com.suraksha.Suraksha.model.trustedContacts;

public interface TrustedRepository
        extends JpaRepository<trustedContacts, Integer> {

    List<trustedContacts> findByUser(Users user);
}
