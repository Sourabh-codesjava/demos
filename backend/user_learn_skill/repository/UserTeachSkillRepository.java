package com.talenttandem.backend.user_learn_skill.repository;

import com.talenttandem.backend.user_learn_skill.model.UserTeachSkill;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface UserTeachSkillRepository extends JpaRepository<UserTeachSkill, Long> {
    List<UserTeachSkill> findByUserId(Long userId);
    List<UserTeachSkill> findBySkillId(Long skillId);
    Optional<UserTeachSkill> findByUserIdAndSkillId(Long userId, Long skillId);
}
