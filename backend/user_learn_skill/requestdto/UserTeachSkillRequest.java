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
public class UserTeachSkillRequest {
    @NotNull(message = "User ID is required")
    @Positive(message = "User ID must be positive")
    private Long userId;
    
    @NotNull(message = "Skill ID is required")
    @Positive(message = "Skill ID must be positive")
    private Long skillId;
    
    @NotNull(message = "Proficiency level is required")
    private Level proficiencyLevel;
    
    @NotNull(message = "Confidence score is required")
    @Min(1)
    @Max(10)
    private Integer confidenceScore;

    private String proofLink;
    private String shortDescription;
    private String status;
}
