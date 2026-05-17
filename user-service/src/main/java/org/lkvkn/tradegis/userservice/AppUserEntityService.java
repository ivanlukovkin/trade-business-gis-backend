package org.lkvkn.tradegis.userservice;

import jakarta.persistence.EntityExistsException;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AppUserEntityService implements AppUserService {
    private final AppUserRepository repository;
    private final AvailableProductsRepository availableProductsRepository;

    public AppUser findById(Long id) throws EntityNotFoundException {
        return repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("User with id=%d not found.".formatted(id)));
    }

    @Override
    public AppUser create(AppUser request) throws EntityExistsException, NullPointerException {
        checkUsername(request.getUsername());
        checkEmail(request.getEmail());
        return repository.save(request);
    }

    private void checkEmail(String email) throws NullPointerException, EntityExistsException {
        if (email == null) throw new NullPointerException("Email cannot be null or empty.");
        if (repository.existsByEmail(email))
            throw new EntityExistsException("User with email=%s exists.".formatted(email));
    }

    private void checkUsername(String username) throws NullPointerException, EntityExistsException {
        if (username == null) throw new NullPointerException("Username cannot be null or empty.");
        if (repository.existsByUsername(username))
            throw new EntityExistsException("User with username=%s exists.".formatted(username));
    }

    @Override
    public AppUser update(Long id, AppUser reference)
            throws EntityExistsException, EntityNotFoundException, NullPointerException {
        AppUser found = findById(id);
        String username = reference.getUsername();
        String email = reference.getEmail();
        if (!found.getUsername().equals(username)) checkUsername(username);
        if (!found.getEmail().equals(email)) checkEmail(email);
        found.setEmail(email);
        found.setUsername(username);
        found.setFullName(reference.getFullName());
        return repository.save(found);
    }

    @Override
    public AppUser findByUsername(String username) {
        return repository.findByUsername(username)
                .orElseThrow(() -> new EntityNotFoundException(
                        "User with username=%s not found.".formatted(username)));
    }

    @Override
    public List<Long> getProductsOfUser(AppUser user) {
        return availableProductsRepository.findAvailableProductsForUserByKey_UserId(user.getId())
                .stream()
                .map(record -> record.getKey().productId)
                .toList();
    }
}
