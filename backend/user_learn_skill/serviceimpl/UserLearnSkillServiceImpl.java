package com.talenttandem.backend.user_learn_skill.serviceimpl;

import com.talenttandem.backend.user_learn_skill.dao.IUserLearnSkillDao;
import com.talenttandem.backend.user_learn_skill.model.UserLearnSkill;
import com.talenttandem.backend.user_learn_skill.exception.DuplicateResourceException;
import com.talenttandem.backend.user_learn_skill.exception.ResourceNotFoundException;
import com.talenttandem.backend.user_learn_skill.exception.ValidationException;
import com.talenttandem.backend.user_learn_skill.mapper.UserLearnSkillMapper;
import com.talenttandem.backend.user_learn_skill.requestdto.UserLearnSkillRequest;
import com.talenttandem.backend.user_learn_skill.responsedto.UserLearnSkillResponse;
import com.talenttandem.backend.user_learn_skill.service.IUserLearnSkillService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserLearnSkillServiceImpl implements IUserLearnSkillService {

    @Autowired
    private IUserLearnSkillDao userLearnSkillDao;
    
    @Autowired
    private UserLearnSkillMapper mapper;

    @Override
    public UserLearnSkillResponse saveUserLearnSkill(UserLearnSkillRequest request) {
        if (request == null) {
            throw new ValidationException("Request cannot be null");
        }
        validateRequest(request);
        
        UserLearnSkill existing = userLearnSkillDao.findByUserIdAndSkillId(request.getUserId(), request.getSkillId());
        if (existing != null) {
            throw new DuplicateResourceException("User already has this skill registered for learning");
        }
        
        UserLearnSkill entity = mapper.toEntity(request);
        UserLearnSkill saved = userLearnSkillDao.save(entity);
        return mapper.toResponse(saved);
    }

    @Override
    public UserLearnSkillResponse updateUserLearnSkill(Long id, UserLearnSkillRequest request) {
        if (id == null || id <= 0) {
            throw new ValidationException("Invalid ID: " + id);
        }
        if (request == null) {
            throw new ValidationException("Request cannot be null");
        }
        
        UserLearnSkill existing = userLearnSkillDao.findById(id);
        if (existing == null) {
            throw new ResourceNotFoundException("UserLearnSkill not found with id: " + id);
        }
        
        checkForDuplicateOnUpdate(id, request, existing);
        
        mapper.updateEntity(existing, request);
        UserLearnSkill updated = userLearnSkillDao.save(existing);
        return mapper.toResponse(updated);
    }

    @Override
    public void deleteUserLearnSkill(Long id) {
        if (id == null || id <= 0) {
            throw new ValidationException("Invalid ID: " + id);
        }
        if (userLearnSkillDao.findById(id) == null) {
            throw new ResourceNotFoundException("UserLearnSkill not found with id: " + id);
        }
        userLearnSkillDao.deleteById(id);
    }

    @Override
    public UserLearnSkillResponse getUserLearnSkill(Long id) {
        if (id == null || id <= 0) {
            throw new ValidationException("Invalid ID: " + id);
        }
        UserLearnSkill entity = userLearnSkillDao.findById(id);
        if (entity == null) {
            throw new ResourceNotFoundException("UserLearnSkill not found with id: " + id);
        }
        return mapper.toResponse(entity);
    }

    @Override
    public List<UserLearnSkillResponse> getUserLearnSkillsByUserId(Long userId) {
        if (userId == null || userId <= 0) {
            throw new ValidationException("Invalid user ID: " + userId);
        }
        List<UserLearnSkill> entities = userLearnSkillDao.findByUserId(userId);
        if (entities == null) {
            return List.of();
        }
        return entities.stream().map(mapper::toResponse).collect(Collectors.toList());
    }

    @Override
    public List<UserLearnSkillResponse> getUserLearnSkillsBySkillId(Long skillId) {
        if (skillId == null || skillId <= 0) {
            throw new ValidationException("Invalid skill ID: " + skillId);
        }
        List<UserLearnSkill> entities = userLearnSkillDao.findBySkillId(skillId);
        if (entities == null) {
            return List.of();
        }
        return entities.stream().map(mapper::toResponse).collect(Collectors.toList());
    }

    @Override
    public List<UserLearnSkillResponse> getAllUserLearnSkills() {
        List<UserLearnSkill> entities = userLearnSkillDao.findAll();
        if (entities == null) {
            return List.of();
        }
        return entities.stream().map(mapper::toResponse).collect(Collectors.toList());
    }

    private void validateRequest(UserLearnSkillRequest request) {
        if (request.getUserId() == null || request.getUserId() <= 0) {
            throw new ValidationException("User ID is required and must be positive");
        }
        if (request.getSkillId() == null || request.getSkillId() <= 0) {
            throw new ValidationException("Skill ID is required and must be positive");
        }
        if (request.getPriorityLevel() == null) {
            throw new ValidationException("Priority level is required");
        }
        if (request.getLearningGoal() != null && request.getLearningGoal().length() > 1000) {
            throw new ValidationException("Learning goal too long (max 1000 characters)");
        }
        if (request.getPreferredMode() != null && request.getPreferredMode().length() > 100) {
            throw new ValidationException("Preferred mode too long (max 100 characters)");
        }
        if (request.getShortDescription() != null && request.getShortDescription().length() > 1000) {
            throw new ValidationException("Description too long (max 1000 characters)");
        }
        

    }

    private void checkForDuplicateOnUpdate(Long id, UserLearnSkillRequest request, UserLearnSkill existing) {
        if (request.getUserId() != null || request.getSkillId() != null) {
            Long newUserId = request.getUserId() != null ? request.getUserId() : existing.getUserId();
            Long newSkillId = request.getSkillId() != null ? request.getSkillId() : existing.getSkillId();
            
            if (!newUserId.equals(existing.getUserId()) || !newSkillId.equals(existing.getSkillId())) {
                UserLearnSkill duplicate = userLearnSkillDao.findByUserIdAndSkillId(newUserId, newSkillId);
                if (duplicate != null && !duplicate.getLearnId().equals(id)) {
                    throw new DuplicateResourceException("User already has this skill registered for learning");
                }
            }
        }
    }
}