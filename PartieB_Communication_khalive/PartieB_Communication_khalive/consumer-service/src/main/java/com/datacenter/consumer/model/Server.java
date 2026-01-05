package com.datacenter.consumer.model;

import lombok.Data;

@Data
public class Server {
    private String id;
    private String name;
    private String ipAddress;
    private String datacenter;
    private Boolean status;
}
