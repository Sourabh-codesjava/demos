package com.talenttandem.backend.user_learn_skill.requestdto;

import com.talenttandem.backend.user_learn_skill.enums.Level;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserLearnSkillRequest {
    @NotNull(message = "User ID is required")
    @Positive(message = "User ID must be positive")
    private Long userId;
    
    @NotNull(message = "Skill ID is required")
    @Positive(message = "Skill ID must be positive")
    private Long skillId;
    
    @NotNull(message = "Priority level is required")
    private Level priorityLevel;

    private String learningGoal;
    private String preferredMode;
    private String shortDescription;
    private String status;
}