package com.talenttandem.backend.user_learn_skill.dao;

import com.talenttandem.backend.user_learn_skill.model.UserTeachSkill;
import java.util.List;

public interface IUserTeachSkillDao {
    UserTeachSkill save(UserTeachSkill userTeachSkill);
    UserTeachSkill findById(Long id);
    List<UserTeachSkill> findByUserId(Long userId);
    List<UserTeachSkill> findBySkillId(Long skillId);
    UserTeachSkill findByUserIdAndSkillId(Long userId, Long skillId);
    void deleteById(Long id);
}
