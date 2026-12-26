package com.rashoj.udharobook_backend.route;

public class UserRoute {
    public static  final String PUBLIC="/public";
    public static  final String AUTH="/auth";
    public static  final String LOGIN=PUBLIC+"/login";
    public static  final String REGISTER=PUBLIC+"/register";
    public static  final String LOGOUT=AUTH+"/logout";
    public static final String UPDATE_PROFILE=AUTH+"/update_profile";
    public static final String UPDATE_PASSWORD=AUTH+"/update_password";
    public static final String GET_PROFILE=AUTH+"/get_profile";
}
