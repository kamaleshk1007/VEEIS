package com.sjgi.veeis.dto.request;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class ReportFilterRequest {

    private LocalDate fromDate;

    private LocalDate toDate;

}