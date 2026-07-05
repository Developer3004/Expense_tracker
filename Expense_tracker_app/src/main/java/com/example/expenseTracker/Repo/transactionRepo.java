package com.example.expenseTracker.Repo;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.example.expenseTracker.Model.Transaction;

@Repository
public interface transactionRepo extends JpaRepository<Transaction, Integer> {

	@Query("SELECT COALESCE(SUM(t.amount), 0) FROM Transaction t WHERE t.user.id = :userId AND t.type = 'Income'")
	Double getTotalIncomeByUserId(@Param("userId") Integer userId);

	@Query("SELECT COALESCE(SUM(t.amount), 0) FROM Transaction t WHERE t.user.id = :userId AND t.type = 'Expense'")
	Double getTotalExpenseByUserId(@Param("userId") Integer userId);

	List<Transaction> findByUser_Id(Integer userId);

	@Query("SELECT t FROM Transaction t WHERE t.user.id=:userid AND t.category=:category AND t.date BETWEEN :startDate AND :endDate")
	List<Transaction> getAnalyatics(@Param("userid") Integer userid, 
            @Param("category") String category, 
            @Param("startDate") LocalDate startDate, 
            @Param("endDate") LocalDate endDate);

	@Query("SELECT t FROM Transaction t WHERE t.user.id=:userid")
	List<Transaction> getAnalyatics(@Param("userid") Integer userid);

}