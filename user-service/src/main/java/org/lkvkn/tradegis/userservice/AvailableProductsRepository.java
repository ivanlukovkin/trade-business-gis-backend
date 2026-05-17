package org.lkvkn.tradegis.userservice;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AvailableProductsRepository
        extends JpaRepository<AvailableProductsForUser, AvailableProductsForUser.Key> {
    List<AvailableProductsForUser> findAvailableProductsForUserByKey_UserId(Long userId);
}
