package com.talenttandem.backend.user_learn_skill.service;

import com.talenttandem.backend.user_learn_skill.requestdto.UserTeachSkillRequest;
import com.talenttandem.backend.user_learn_skill.responsedto.UserTeachSkillResponse;
import java.util.List;

public interface IUserTeachSkillService {
    UserTeachSkillResponse saveUserTeachSkill(UserTeachSkillRequest request);
    UserTeachSkillResponse updateUserTeachSkill(Long id, UserTeachSkillRequest request);
    void deleteUserTeachSkill(Long id);
    UserTeachSkillResponse getUserTeachSkill(Long id);
    List<UserTeachSkillResponse> getUserTeachSkillsByUserId(Long userId);
}
