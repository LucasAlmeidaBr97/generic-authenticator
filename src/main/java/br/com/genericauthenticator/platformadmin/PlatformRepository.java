package br.com.genericauthenticator.platformadmin;

import org.springframework.data.jpa.repository.JpaRepository;

public interface PlatformRepository extends JpaRepository<PlatformAdmin, Long> {

    boolean existsByUsername(String username);

    boolean existsByEmail(String email);

}
