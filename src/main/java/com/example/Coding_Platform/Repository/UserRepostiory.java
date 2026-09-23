package com.example.Coding_Platform.Repository;

import com.example.Coding_Platform.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepostiory extends JpaRepository<User,Long> {


}
