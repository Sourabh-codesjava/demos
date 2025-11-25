package com.talenttandem.backend.user_learn_skill.dao;

import com.talenttandem.backend.user_learn_skill.model.UserLearnSkill;
import java.util.List;

public interface IUserLearnSkillDao {
    UserLearnSkill save(UserLearnSkill userLearnSkill);
    UserLearnSkill findById(Long id);
    List<UserLearnSkill> findByUserId(Long userId);
    List<UserLearnSkill> findBySkillId(Long skillId);
    UserLearnSkill findByUserIdAndSkillId(Long userId, Long skillId);
    List<UserLearnSkill> findAll();
    void deleteById(Long id);
}