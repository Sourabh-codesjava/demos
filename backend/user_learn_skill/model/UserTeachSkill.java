package com.talenttandem.backend.user_learn_skill.model;

import com.talenttandem.backend.user_learn_skill.enums.Level;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import java.time.LocalDateTime;


@Entity
@Table(name = "user_teach_skill")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserTeachSkill {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long teachId;

    @Column(nullable = false)
    private Long userId;

    @Column(nullable = false)
    private Long skillId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Level proficiencyLevel;

    @Column(nullable = false)
    private Integer confidenceScore;

    private String proofLink;

    private String shortDescription;

    @Column(nullable = false)
    private String status = "active";

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(nullable = false)
    private LocalDateTime updatedAt;

}
