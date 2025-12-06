package com.supnum.td1.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ServerDto {
    
    private String name;
    private String ipAddress;
    private Boolean status;
}
