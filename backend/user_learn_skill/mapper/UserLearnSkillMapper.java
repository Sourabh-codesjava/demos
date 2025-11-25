package com.talenttandem.backend.user_learn_skill.mapper;

import com.talenttandem.backend.user_learn_skill.model.UserLearnSkill;
import com.talenttandem.backend.user_learn_skill.requestdto.UserLearnSkillRequest;
import com.talenttandem.backend.user_learn_skill.responsedto.UserLearnSkillResponse;
import org.springframework.stereotype.Component;

@Component
public class UserLearnSkillMapper {

    public UserLearnSkill toEntity(UserLearnSkillRequest request) {
        if (request == null) return null;

        UserLearnSkill entity = new UserLearnSkill();
        entity.setUserId(request.getUserId());
        entity.setSkillId(request.getSkillId());
        entity.setPriorityLevel(request.getPriorityLevel());
        
        entity.setLearningGoal(request.getLearningGoal() != null && !request.getLearningGoal().trim().isEmpty() 
            ? request.getLearningGoal().trim() : null);
        entity.setPreferredMode(request.getPreferredMode() != null && !request.getPreferredMode().trim().isEmpty() 
            ? request.getPreferredMode().trim() : null);
        entity.setShortDescription(request.getShortDescription() != null && !request.getShortDescription().trim().isEmpty() 
            ? request.getShortDescription().trim() : null);
        if (request.getStatus() != null && !request.getStatus().trim().isEmpty()) {
            entity.setStatus(request.getStatus().toLowerCase().trim());
        }
        return entity;
    }

    public UserLearnSkillResponse toResponse(UserLearnSkill entity) {
        if (entity == null) return null;

        UserLearnSkillResponse response = new UserLearnSkillResponse();
        response.setId(entity.getLearnId());
        response.setUserId(entity.getUserId());
        response.setSkillId(entity.getSkillId());
        response.setPriorityLevel(entity.getPriorityLevel());
        response.setLearningGoal(entity.getLearningGoal());
        response.setPreferredMode(entity.getPreferredMode());
        response.setShortDescription(entity.getShortDescription());
        response.setStatus(entity.getStatus());
        response.setCreatedAt(entity.getCreatedAt());
        response.setUpdatedAt(entity.getUpdatedAt());
        return response;
    }

    public void updateEntity(UserLearnSkill existing, UserLearnSkillRequest request) {
        if (existing == null || request == null) return;

        if (request.getUserId() != null && request.getUserId() > 0) existing.setUserId(request.getUserId());
        if (request.getSkillId() != null && request.getSkillId() > 0) existing.setSkillId(request.getSkillId());
        if (request.getPriorityLevel() != null) {
            existing.setPriorityLevel(request.getPriorityLevel());
        }
        
        if (request.getLearningGoal() != null) {
            existing.setLearningGoal(request.getLearningGoal().trim().isEmpty() ? null : request.getLearningGoal().trim());
        }
        if (request.getPreferredMode() != null) {
            existing.setPreferredMode(request.getPreferredMode().trim().isEmpty() ? null : request.getPreferredMode().trim());
        }
        if (request.getShortDescription() != null) {
            existing.setShortDescription(request.getShortDescription().trim().isEmpty() ? null : request.getShortDescription().trim());
        }
        if (request.getStatus() != null && !request.getStatus().trim().isEmpty()) {
            existing.setStatus(request.getStatus().toLowerCase().trim());
        }
    }
}