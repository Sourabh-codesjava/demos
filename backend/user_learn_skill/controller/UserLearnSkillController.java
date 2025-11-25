package com.talenttandem.backend.user_learn_skill.controller;

import com.talenttandem.backend.user_learn_skill.requestdto.UserLearnSkillRequest;
import com.talenttandem.backend.user_learn_skill.responsedto.UserLearnSkillResponse;
import com.talenttandem.backend.user_learn_skill.service.IUserLearnSkillService;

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
@RequestMapping("/api/learn-skill")
@Validated
public class UserLearnSkillController {

    @Autowired
    private IUserLearnSkillService userLearnSkillService;

    @PostMapping
    public ResponseEntity<UserLearnSkillResponse> createUserLearnSkill(@Valid @RequestBody UserLearnSkillRequest request) {
        UserLearnSkillResponse response = userLearnSkillService.saveUserLearnSkill(request);
        return new ResponseEntity<UserLearnSkillResponse>(response, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserLearnSkillResponse> getUserLearnSkill(@PathVariable @Positive Long id) {
        UserLearnSkillResponse response = userLearnSkillService.getUserLearnSkill(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<UserLearnSkillResponse>> getUserLearnSkillsByUserId(@PathVariable @Positive Long userId) {
        List<UserLearnSkillResponse> responses = userLearnSkillService.getUserLearnSkillsByUserId(userId);
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/skill/{skillId}")
    public ResponseEntity<List<UserLearnSkillResponse>> getUserLearnSkillsBySkillId(@PathVariable @Positive Long skillId) {
        List<UserLearnSkillResponse> responses = userLearnSkillService.getUserLearnSkillsBySkillId(skillId);
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/all")
    public ResponseEntity<List<UserLearnSkillResponse>> getAllUserLearnSkills() {
        List<UserLearnSkillResponse> responses = userLearnSkillService.getAllUserLearnSkills();
        return ResponseEntity.ok(responses);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserLearnSkillResponse> updateUserLearnSkill(@PathVariable @Positive Long id, @Valid @RequestBody UserLearnSkillRequest request) {
        UserLearnSkillResponse response = userLearnSkillService.updateUserLearnSkill(id, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUserLearnSkill(@PathVariable @Positive Long id) {
        userLearnSkillService.deleteUserLearnSkill(id);
        return ResponseEntity.noContent().build();
    }
}