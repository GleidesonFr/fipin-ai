package com.fipin.fipin_backend.models;

import java.time.Instant;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.fipin.fipin_backend.models.Enums.Roles;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = UsersModel.TABLE)
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
@Getter
@Setter
public class UsersModel  implements UserDetails{
    public static final String TABLE = "users";

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String email;

    @Column(nullable = false, length = 8)
    private String hashPassword;

    @OneToOne
    @JoinColumn(name = "course_id")
    private CoursesModel courses;

    @Column(nullable = false)
    private int semester;

    @Column(nullable = false)
    private Instant created_at;

    @Column(nullable = false)
    private Instant update_at;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<GradesModel> grades;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<EventsModel> events;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<SigaaScrapingLogsModel> sigaaScrapingLogs;

    @Column(nullable = false)
    @Enumerated(value = EnumType.STRING)
    private Roles role = Roles.ROLE_USER;

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return Collections.emptyList();
    }

    @Override
    public String getPassword() {
        return this.hashPassword;
    }

    @Override
    public String getUsername() {
        return this.email;
    }
}
