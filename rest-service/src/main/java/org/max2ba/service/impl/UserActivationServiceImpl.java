package org.max2ba.service.impl;

import lombok.RequiredArgsConstructor;
import org.max2ba.dao.AppUserDAO;
import org.max2ba.service.UserActivationService;
import org.max2ba.utils.CryptoTool;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class UserActivationServiceImpl implements UserActivationService {
    private final AppUserDAO appUserDAO;
    private final CryptoTool cryptoTool;

    @Override
    public boolean activation(String cryptoUserId) {
        var userId = cryptoTool.idOf(cryptoUserId);
        var optional = appUserDAO.findById(userId);
        if (optional.isPresent()) {
            var user = optional.get();
            user.setIsActive(true);
            appUserDAO.save(user);
            return true;
        }
        return false;
    }
}
