package com.cartrack.CarTrackPro.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(name = "UserModel", description = "Model for creating or updating users")
public class UserModel {
    private Integer id;
    private String username;
    private String email;
    private String password;
    private Boolean activeStatus;
    private Integer roleId;
}
