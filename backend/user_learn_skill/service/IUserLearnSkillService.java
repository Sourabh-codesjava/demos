package com.talenttandem.backend.user_learn_skill.service;

import com.talenttandem.backend.user_learn_skill.requestdto.UserLearnSkillRequest;
import com.talenttandem.backend.user_learn_skill.responsedto.UserLearnSkillResponse;
import java.util.List;

public interface IUserLearnSkillService {
    UserLearnSkillResponse saveUserLearnSkill(UserLearnSkillRequest request);
    UserLearnSkillResponse updateUserLearnSkill(Long id, UserLearnSkillRequest request);
    void deleteUserLearnSkill(Long id);
    UserLearnSkillResponse getUserLearnSkill(Long id);
    List<UserLearnSkillResponse> getUserLearnSkillsByUserId(Long userId);
    List<UserLearnSkillResponse> getUserLearnSkillsBySkillId(Long skillId);
    List<UserLearnSkillResponse> getAllUserLearnSkills();
}