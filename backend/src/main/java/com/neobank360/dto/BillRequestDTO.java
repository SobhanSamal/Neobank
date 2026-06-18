package com.neobank360.dto;
import java.math.BigDecimal;
import java.time.LocalDate;

public class BillRequestDTO {
    private String billerName;
    private BigDecimal amount;
    private LocalDate dueDate;
}

