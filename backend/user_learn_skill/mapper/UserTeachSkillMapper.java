package com.talenttandem.backend.user_learn_skill.mapper;

import com.talenttandem.backend.user_learn_skill.model.UserTeachSkill;
import com.talenttandem.backend.user_learn_skill.requestdto.UserTeachSkillRequest;
import com.talenttandem.backend.user_learn_skill.responsedto.UserTeachSkillResponse;
import org.springframework.stereotype.Component;

@Component
public class UserTeachSkillMapper {

    public UserTeachSkill toEntity(UserTeachSkillRequest request) {
        if (request == null) return null;

        UserTeachSkill entity = new UserTeachSkill();
        entity.setUserId(request.getUserId());
        entity.setSkillId(request.getSkillId());
        entity.setProficiencyLevel(request.getProficiencyLevel());
        entity.setConfidenceScore(request.getConfidenceScore());
        
        // Handle empty strings as null
        entity.setProofLink(request.getProofLink() != null && !request.getProofLink().trim().isEmpty() 
            ? request.getProofLink().trim() : null);
        entity.setShortDescription(request.getShortDescription() != null && !request.getShortDescription().trim().isEmpty() 
            ? request.getShortDescription().trim() : null);
        if (request.getStatus() != null && !request.getStatus().trim().isEmpty()) {
            entity.setStatus(request.getStatus().toLowerCase().trim());
        }
        return entity;
    }

    public UserTeachSkillResponse toResponse(UserTeachSkill entity) {
        if (entity == null) return null;

        UserTeachSkillResponse response = new UserTeachSkillResponse();
        response.setId(entity.getTeachId());
        response.setUserId(entity.getUserId());
        response.setSkillId(entity.getSkillId());
        response.setProficiencyLevel(entity.getProficiencyLevel());
        response.setConfidenceScore(entity.getConfidenceScore());
        response.setProofLink(entity.getProofLink());
        response.setShortDescription(entity.getShortDescription());
        response.setStatus(entity.getStatus());
        response.setCreatedAt(entity.getCreatedAt());
        response.setUpdatedAt(entity.getUpdatedAt());
        return response;
    }

    public void updateEntity(UserTeachSkill existing, UserTeachSkillRequest request) {
        if (existing == null || request == null) return;

        // PATCH: Partial update - only update non-null fields
        if (request.getUserId() != null && request.getUserId() > 0) existing.setUserId(request.getUserId());
        if (request.getSkillId() != null && request.getSkillId() > 0) existing.setSkillId(request.getSkillId());
        if (request.getProficiencyLevel() != null) {
            existing.setProficiencyLevel(request.getProficiencyLevel());
        }
        if (request.getConfidenceScore() != null) existing.setConfidenceScore(request.getConfidenceScore());
        
        // Handle empty strings as null for optional fields
        if (request.getProofLink() != null) {
            existing.setProofLink(request.getProofLink().trim().isEmpty() ? null : request.getProofLink().trim());
        }
        if (request.getShortDescription() != null) {
            existing.setShortDescription(request.getShortDescription().trim().isEmpty() ? null : request.getShortDescription().trim());
        }
        if (request.getStatus() != null && !request.getStatus().trim().isEmpty()) {
            existing.setStatus(request.getStatus().toLowerCase().trim());
        }
    }

}