package com.talenttandem.backend.user_learn_skill.daoimpl;

import com.talenttandem.backend.user_learn_skill.dao.IUserLearnSkillDao;
import com.talenttandem.backend.user_learn_skill.model.UserLearnSkill;
import com.talenttandem.backend.user_learn_skill.repository.UserLearnSkillRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class UserLearnSkillDao implements IUserLearnSkillDao {
    
    @Autowired
    private UserLearnSkillRepository repository;
    
    @Override
    public UserLearnSkill save(UserLearnSkill userLearnSkill) {
        try {
            return repository.save(userLearnSkill);
        } catch (DataAccessException e) {
            throw new RuntimeException("Failed to save UserLearnSkill: " + e.getMessage(), e);
        }
    }

    @Override
    public UserLearnSkill findById(Long id) {
        return repository.findById(id).orElse(null);
    }
    
    @Override
    public List<UserLearnSkill> findByUserId(Long userId) {
        return repository.findByUserId(userId);
    }
    
    @Override
    public List<UserLearnSkill> findBySkillId(Long skillId) {
        return repository.findBySkillId(skillId);
    }
    
    @Override
    public UserLearnSkill findByUserIdAndSkillId(Long userId, Long skillId) {
        return repository.findByUserIdAndSkillId(userId, skillId).orElse(null);
    }
    
    @Override
    public List<UserLearnSkill> findAll() {
        return repository.findAll();
    }
    
    @Override
    public void deleteById(Long id) {
        try {
            repository.deleteById(id);
        } catch (DataAccessException e) {
            throw new RuntimeException("Failed to delete UserLearnSkill with id: " + id, e);
        }
    }
}