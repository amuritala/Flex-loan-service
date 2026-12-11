package com.techstackng.corebanking.dto;

import com.techstackng.corebanking.stub.*;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.xml.datatype.XMLGregorianCalendar;
import java.math.BigDecimal;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoanRequest {

    private String accno;
    private String brn;
    private String prod;
    private String custid;
    private String ccy;
    private BigDecimal amtfinanced;
    private BigDecimal amtdsbr;
    private String userrefno;
    private XMLGregorianCalendar valdt;
    private XMLGregorianCalendar matdt;
    private String amortized;

    private String crprodac;
    private String drprodac;




}
