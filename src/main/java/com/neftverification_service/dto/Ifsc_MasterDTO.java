package com.neftverification_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Ifsc_MasterDTO {

    private String ifscCode;
    private String bankName;
    private String branchName;
    private String status;
}
