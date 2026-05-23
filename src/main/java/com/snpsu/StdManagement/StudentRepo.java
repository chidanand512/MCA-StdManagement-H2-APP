package com.snpsu.StdManagement;

import org.springframework.data.jpa.repository.JpaRepository;
// jpa helps to connect to the db &perform operations
// it helps lots of built methods that are used for crud opertions
public interface StudentRepo extends JpaRepository<Student, Long> {
}
