package com.bturan.hospital.utils.common;

public class RoleConstants {
    public static final String ADMIN   = "ROLE_ADMIN";
    public static final String DOCTOR  = "ROLE_DOCTOR";
    public static final String PATIENT = "ROLE_PATIENT";

    public static final String ADMIN_ONLY          = "hasAuthority('ROLE_ADMIN')";
    public static final String ADMIN_OR_DOCTOR     = "hasAnyAuthority('ROLE_ADMIN', 'ROLE_DOCTOR')";
    public static final String ADMIN_OR_PATIENT    = "hasAnyAuthority('ROLE_ADMIN', 'ROLE_PATIENT')";
    public static final String ALL_ROLES           = "hasAnyAuthority('ROLE_ADMIN', 'ROLE_DOCTOR', 'ROLE_PATIENT')";
    public static final String DOCTOR_OR_PATIENT   = "hasAnyAuthority('ROLE_DOCTOR', 'ROLE_PATIENT')";
    public static final String DOCTOR_OR_ADMIN   = "hasAnyAuthority('ROLE_DOCTOR', 'ROLE_ADMIN')";

    private RoleConstants() {}
}