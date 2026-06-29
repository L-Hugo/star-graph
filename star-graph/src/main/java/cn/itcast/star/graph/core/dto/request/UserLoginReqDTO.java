package cn.itcast.star.graph.core.dto.request;


import lombok.Data;

@Data
public class UserLoginReqDTO {
    private String username;
    private String password;
}
