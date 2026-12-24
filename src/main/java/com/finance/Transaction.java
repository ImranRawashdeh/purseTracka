package com.finance;
import java.math.BigDecimal;
import java.time.LocalDate;
public class Transaction {
    private String descreption;
    private BigDecimal amount;
    private String type;
    private LocalDate date;
    public Transaction(String descreption, BigDecimal amount, String type){
        this.descreption=descreption;
        this.amount=amount;
        this.type=type;
        this.date=LocalDate.now();


    }
    public String getDescreption(){
        return descreption;

    }

    public BigDecimal getAmount() {
        return amount;
    }
    public String getType(){
        return type;
    }
    public LocalDate getDate(){
        return date;
    }
}
