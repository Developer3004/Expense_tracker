package com.example.expenseTracker.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.expenseTracker.Model.User;

@Repository
public interface dashboardRepo extends JpaRepository<User, Integer> {

}
