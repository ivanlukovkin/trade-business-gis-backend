package org.lkvkn.tradegis.userservice;

import jakarta.persistence.EntityExistsException;
import jakarta.persistence.EntityNotFoundException;

import java.util.List;

public interface AppUserService {
    AppUser findById(Long id) throws EntityNotFoundException;
    AppUser create(AppUser request) throws EntityExistsException;
    AppUser update(Long id, AppUser reference) throws EntityExistsException, EntityNotFoundException;
    AppUser findByUsername(String value);
    List<Long> getProductsOfUser(AppUser user);
}
