package br.com.genericauthenticator.platformadmin;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "users_platform_admin")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PlatformAdmin {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String username;
    private String email;
    private String passwordHash;
    private LocalDateTime createdAt = LocalDateTime.now();;

    @Enumerated(EnumType.STRING)
    private Status platformAdminStatus = Status.ACTIVE;

    @Enumerated(EnumType.STRING)
    private PlatformAdminRole role;
}
