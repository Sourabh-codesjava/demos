package com.talenttandem.backend.user_learn_skill.serviceimpl;

import com.talenttandem.backend.user_learn_skill.dao.IUserTeachSkillDao;
import com.talenttandem.backend.user_learn_skill.model.UserTeachSkill;
import com.talenttandem.backend.user_learn_skill.exception.DuplicateResourceException;
import com.talenttandem.backend.user_learn_skill.exception.ResourceNotFoundException;
import com.talenttandem.backend.user_learn_skill.exception.ValidationException;
import com.talenttandem.backend.user_learn_skill.mapper.UserTeachSkillMapper;
import com.talenttandem.backend.user_learn_skill.requestdto.UserTeachSkillRequest;
import com.talenttandem.backend.user_learn_skill.responsedto.UserTeachSkillResponse;
import com.talenttandem.backend.user_learn_skill.service.IUserTeachSkillService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserTeachSkillServiceImpl implements IUserTeachSkillService {

    @Autowired
    private IUserTeachSkillDao userTeachSkillDao;
    
    @Autowired
    private UserTeachSkillMapper mapper;

    @Override
    public UserTeachSkillResponse saveUserTeachSkill(UserTeachSkillRequest request) {
        if (request == null) {
            throw new ValidationException("Request cannot be null");
        }
        validateRequest(request);
        
        // Check for duplicate user-skill combination
        UserTeachSkill existing = userTeachSkillDao.findByUserIdAndSkillId(request.getUserId(), request.getSkillId());
        if (existing != null) {
            throw new DuplicateResourceException("User already has this skill registered");
        }
        
        UserTeachSkill entity = mapper.toEntity(request);
        UserTeachSkill saved = userTeachSkillDao.save(entity);
        return mapper.toResponse(saved);
    }

    @Override
    public UserTeachSkillResponse updateUserTeachSkill(Long id, UserTeachSkillRequest request) {
        if (id == null || id <= 0) {
            throw new ValidationException("Invalid ID: " + id);
        }
        if (request == null) {
            throw new ValidationException("Request cannot be null");
        }
        
        UserTeachSkill existing = userTeachSkillDao.findById(id);
        if (existing == null) {
            throw new ResourceNotFoundException("UserTeachSkill not found with id: " + id);
        }
        
        checkForDuplicateOnUpdate(id, request, existing);
        
        mapper.updateEntity(existing, request);
        UserTeachSkill updated = userTeachSkillDao.save(existing);
        return mapper.toResponse(updated);
    }

    @Override
    public void deleteUserTeachSkill(Long id) {
        if (id == null || id <= 0) {
            throw new ValidationException("Invalid ID: " + id);
        }
        if (userTeachSkillDao.findById(id) == null) {
            throw new ResourceNotFoundException("UserTeachSkill not found with id: " + id);
        }
        userTeachSkillDao.deleteById(id);
    }

    @Override
    public UserTeachSkillResponse getUserTeachSkill(Long id) {
        if (id == null || id <= 0) {
            throw new ValidationException("Invalid ID: " + id);
        }
        UserTeachSkill entity = userTeachSkillDao.findById(id);
        if (entity == null) {
            throw new ResourceNotFoundException("UserTeachSkill not found with id: " + id);
        }
        return mapper.toResponse(entity);
    }

    @Override
    public List<UserTeachSkillResponse> getUserTeachSkillsByUserId(Long userId) {
        if (userId == null || userId <= 0) {
            throw new ValidationException("Invalid user ID: " + userId);
        }
        List<UserTeachSkill> entities = userTeachSkillDao.findByUserId(userId);
        if (entities == null) {
            return List.of(); // Return empty list instead of null
        }
        return entities.stream().map(mapper::toResponse).collect(Collectors.toList());
    }

    private void validateRequest(UserTeachSkillRequest request) {
        if (request.getUserId() == null || request.getUserId() <= 0) {
            throw new ValidationException("User ID is required and must be positive");
        }
        if (request.getSkillId() == null || request.getSkillId() <= 0) {
            throw new ValidationException("Skill ID is required and must be positive");
        }
        if (request.getProficiencyLevel() == null) {
            throw new ValidationException("Proficiency level is required");
        }
        if (request.getConfidenceScore() == null || request.getConfidenceScore() < 1 || request.getConfidenceScore() > 10) {
            throw new ValidationException("Confidence score must be between 1 and 10");
        }
        

        if (request.getProofLink() != null && request.getProofLink().length() > 500) {
            throw new ValidationException("Proof link too long (max 500 characters)");
        }
        if (request.getShortDescription() != null && request.getShortDescription().length() > 1000) {
            throw new ValidationException("Description too long (max 1000 characters)");
        }
        

    }

    private void checkForDuplicateOnUpdate(Long id, UserTeachSkillRequest request, UserTeachSkill existing) {
        if (request.getUserId() != null || request.getSkillId() != null) {
            Long newUserId = request.getUserId() != null ? request.getUserId() : existing.getUserId();
            Long newSkillId = request.getSkillId() != null ? request.getSkillId() : existing.getSkillId();
            
            if (!newUserId.equals(existing.getUserId()) || !newSkillId.equals(existing.getSkillId())) {
                UserTeachSkill duplicate = userTeachSkillDao.findByUserIdAndSkillId(newUserId, newSkillId);
                if (duplicate != null && !duplicate.getTeachId().equals(id)) {
                    throw new DuplicateResourceException("User already has this skill registered");
                }
            }
        }
    }
}