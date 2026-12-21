package com.connect.active.utils;

import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;

public class SecureRandomNumberGenerator {
    static public int generateSecureRandom() throws NoSuchAlgorithmException {
        SecureRandom random = SecureRandom.getInstance("SHA1PRNG");
        return 100000+random.nextInt(900000);
    }

}
