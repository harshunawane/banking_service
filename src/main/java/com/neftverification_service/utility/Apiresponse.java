package com.neftverification_service.utility;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Apiresponse {

    private String message;
    private Integer errorCode;
    private LocalDateTime timestamp;
    private String status;
}
