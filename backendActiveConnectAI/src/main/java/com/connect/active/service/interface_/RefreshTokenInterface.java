package com.connect.active.service.interface_;

import com.connect.active.entities.RefreshToken;
import com.connect.active.entities.User;

public interface RefreshTokenInterface {
    RefreshToken createRefreshToken(User user);
    boolean isTokenExpired(RefreshToken token);

    void deleteAllForUser(String name);
}
