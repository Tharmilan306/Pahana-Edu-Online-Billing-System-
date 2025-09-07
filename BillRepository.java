package com.pahanaedu.billing.repository;

import com.pahanaedu.billing.entity.Bill;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BillRepository extends JpaRepository<Bill, Long> {}
