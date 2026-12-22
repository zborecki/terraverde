package dev.zborecki.spring.entity;

import dev.zborecki.spring.constant.NavigationLocation;
import dev.zborecki.spring.entity.base.Timestamp;
import jakarta.persistence.*;

@Entity
@Table(name = "navigation")
public class Navigation extends Timestamp {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 128)
    private String label;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String url;

    @Column(nullable = false)
    private Boolean isExternal = false;

    @Column(nullable = false)
    private Boolean isActive = false;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 64)
    private NavigationLocation location;

    @Column(nullable = false)
    private Integer sortOrder = 0;
}
