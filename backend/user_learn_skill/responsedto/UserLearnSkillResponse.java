package com.talenttandem.backend.user_learn_skill.responsedto;

import com.talenttandem.backend.user_learn_skill.enums.Level;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserLearnSkillResponse {
    private Long id;
    private Long userId;
    private Long skillId;
    private Level priorityLevel;
    private String learningGoal;
    private String preferredMode;
    private String shortDescription;
    private String status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}