package com.talenttandem.backend.user_learn_skill.daoimpl;

import com.talenttandem.backend.user_learn_skill.dao.IUserTeachSkillDao;
import com.talenttandem.backend.user_learn_skill.model.UserTeachSkill;
import com.talenttandem.backend.user_learn_skill.repository.UserTeachSkillRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class UserTeachSkillDao implements IUserTeachSkillDao {
    
    @Autowired
    private UserTeachSkillRepository repository;
    
    @Override
    public UserTeachSkill save(UserTeachSkill userTeachSkill) {
        try {
            return repository.save(userTeachSkill);
        } catch (DataAccessException e) {
            throw new RuntimeException("Failed to save UserTeachSkill: " + e.getMessage(), e);
        }
    }
    
    @Override
    public UserTeachSkill findById(Long id) {
        return repository.findById(id).orElse(null);
    }
    
    @Override
    public List<UserTeachSkill> findByUserId(Long userId) {
        return repository.findByUserId(userId);
    }
    
    @Override
    public List<UserTeachSkill> findBySkillId(Long skillId) {
        return repository.findBySkillId(skillId);
    }
    
    @Override
    public UserTeachSkill findByUserIdAndSkillId(Long userId, Long skillId) {
        return repository.findByUserIdAndSkillId(userId, skillId).orElse(null);
    }
    
    @Override
    public void deleteById(Long id) {
        try {
            repository.deleteById(id);
        } catch (DataAccessException e) {
            throw new RuntimeException("Failed to delete UserTeachSkill with id: " + id, e);
        }
    }
}