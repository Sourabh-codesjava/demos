package com.talenttandem.backend.user_learn_skill.repository;

import com.talenttandem.backend.user_learn_skill.model.UserLearnSkill;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface UserLearnSkillRepository extends JpaRepository<UserLearnSkill, Long> {
    List<UserLearnSkill> findByUserId(Long userId);
    List<UserLearnSkill> findBySkillId(Long skillId);
    Optional<UserLearnSkill> findByUserIdAndSkillId(Long userId, Long skillId);
}