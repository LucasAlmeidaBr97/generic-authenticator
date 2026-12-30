package br.com.genericauthenticator.user;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.genericauthenticator.client.Client;

public interface UserRepository extends JpaRepository<User, Long> {
    
    boolean existsByUsernameAndClient(String username, Client client);

    boolean existsByEmailAndClient(String email, Client client);
}
