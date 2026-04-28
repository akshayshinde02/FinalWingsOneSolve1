package com.tcs.finalSolveWingsOne1.Utilities;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component
public class Utility {

    public static final String PUBLIC_ENDPOINTS="/api/public/**";
    public static final String JWT_TOKEN_KEYWORD="JWT";


    public static String getUserFromContext()
    {
        return SecurityContextHolder.getContext().getAuthentication().getPrincipal().toString();
    }
}
