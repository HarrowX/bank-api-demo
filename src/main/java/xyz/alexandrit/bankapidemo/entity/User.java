package xyz.alexandrit.bankapidemo.entity;

import jakarta.persistence.*;
import lombok.Data;
import xyz.alexandrit.bankapidemo.enums.UserRoles;

import java.util.List;

@Data
@Entity
@Table(name = "users")
public class User {
    @Id
    @Column(name = "user_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;

    @Column(nullable = false)
    private String username;
    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private UserRoles role;

//    @OneToMany(fetch = FetchType.LAZY)
//    private List<Card> cards;
}
