package com.spring.security.SpringSecurity.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.Set;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
@Table(name = "roles")
public class RoleEntity
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "role_name")
    private  String roleName;

    @Column(name = "description")
    private String roleDescription;

    @ManyToMany(mappedBy = "setOfRoles")
    private Set<UserEntity> users;
}
