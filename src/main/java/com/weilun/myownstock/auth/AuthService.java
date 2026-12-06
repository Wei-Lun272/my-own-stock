package com.weilun.myownstock.auth;

import com.weilun.myownstock.auth.dto.RegisterReq;
import com.weilun.myownstock.auth.dto.RegisterRes;
import com.weilun.myownstock.household.HouseholdRepo;
import com.weilun.myownstock.user.AppUserEntity;
import com.weilun.myownstock.user.AppUserRepo;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthService {

    private final AppUserRepo appUserRepo;

    private final HouseholdRepo householdRepo;

    private final PasswordEncoder passwordEncoder;

    public AuthService(AppUserRepo appUserRepo, HouseholdRepo householdRepo, PasswordEncoder passwordEncoder) {
        this.appUserRepo = appUserRepo;
        this.householdRepo = householdRepo;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public RegisterRes register(RegisterReq req) {
        if (appUserRepo.existsByUsername(req.username())) throw new UsernameAlreadyExistsException();
        String passwordHash = passwordEncoder.encode(req.password());
        AppUserEntity appUser = new AppUserEntity(req.username(), passwordHash);
        try {
            appUser = appUserRepo.save(appUser);
        } catch (DataIntegrityViolationException e) {
            throw new UsernameAlreadyExistsException(e);
        }
        return new RegisterRes(appUser.getId(), appUser.getUsername());
    }
}
