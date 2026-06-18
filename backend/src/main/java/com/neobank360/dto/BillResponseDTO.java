package com.neobank360.dto;
import java.math.BigDecimal;
import java.time.LocalDate;

public class BillResponseDTO {
    private Long id;
    private String billerName;
    private BigDecimal amount;
    private LocalDate dueDate;
    private String status;
}

