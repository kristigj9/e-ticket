package org.internship.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "police")
@Getter
@Setter
public class Police {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fullName;

    private String badgeNumber;
    @Column(name = "police_rank")
    private String rank;

    @OneToMany(mappedBy = "police", cascade = CascadeType.ALL)
    private List<Fines> fines = new ArrayList<>();

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "user_id")
    private User user;
}