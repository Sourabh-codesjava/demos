package com.talenttandem.backend.user_learn_skill.controller;

import com.talenttandem.backend.user_learn_skill.requestdto.UserTeachSkillRequest;
import com.talenttandem.backend.user_learn_skill.responsedto.UserTeachSkillResponse;
import com.talenttandem.backend.user_learn_skill.service.IUserTeachSkillService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/user-teach-skills")

@Validated
public class UserTeachSkillController {

    @Autowired
    private IUserTeachSkillService userTeachSkillService;

    @PostMapping
    public ResponseEntity<UserTeachSkillResponse> createUserTeachSkill(@Valid @RequestBody UserTeachSkillRequest request) {
        UserTeachSkillResponse response = userTeachSkillService.saveUserTeachSkill(request);
        return new ResponseEntity<UserTeachSkillResponse>(response, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserTeachSkillResponse> getUserTeachSkill(@PathVariable @Positive Long id) {
        UserTeachSkillResponse response = userTeachSkillService.getUserTeachSkill(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<UserTeachSkillResponse>> getUserTeachSkillsByUserId(@PathVariable @Positive Long userId) {
        List<UserTeachSkillResponse> responses = userTeachSkillService.getUserTeachSkillsByUserId(userId);
        return ResponseEntity.ok(responses);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<UserTeachSkillResponse> updateUserTeachSkill(@PathVariable @Positive Long id, @Valid @RequestBody UserTeachSkillRequest request) {
        UserTeachSkillResponse response = userTeachSkillService.updateUserTeachSkill(id, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUserTeachSkill(@PathVariable @Positive Long id) {
        userTeachSkillService.deleteUserTeachSkill(id);
        return ResponseEntity.noContent().build();
    }
}