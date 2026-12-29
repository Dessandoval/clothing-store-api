package org.yearup.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.yearup.models.Profile;
import org.yearup.service.ProfileService;
import org.yearup.service.UserService;

import java.security.Principal;

@RestController
@RequestMapping("profile")
@CrossOrigin
@PreAuthorize("isAuthenticated()")
public class ProfileController {
    private final ProfileService profileService;
    private final UserService userService;

    public ProfileController(ProfileService profileService, UserService userService) {
        this.profileService = profileService;
        this.userService = userService;
    }

    @GetMapping
    public ResponseEntity<Profile> getProfile(Principal principal)
    {
        Profile profile = profileService.getByUserId(getUserId(principal));
        if (profile == null)
        {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(profile);
    }

    @PutMapping
    public ResponseEntity<Profile> updateProfile(@RequestBody Profile profile, Principal principal)
    {
        int userId = getUserId(principal);
        Profile updated = profileService.updateUser(userId, profile);
        if (updated == null)
        {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updated);
    }

    private int getUserId(Principal principal) {
        return userService.getByUserName(principal.getName()).getId();
    }

}
