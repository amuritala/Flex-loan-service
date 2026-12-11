package com.techstackng.corebanking.dto;


import jakarta.xml.bind.annotation.XmlElement;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoanQueryRequest {
    protected String accno;       //required
    protected String brn;
    protected String userrefno;
}
