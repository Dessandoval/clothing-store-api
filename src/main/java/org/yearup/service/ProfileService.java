package org.yearup.service;

import org.springframework.security.core.parameters.P;
import org.springframework.stereotype.Service;
import org.yearup.models.Profile;
import org.yearup.repository.ProfileRepository;

@Service
public class ProfileService
{
    private final ProfileRepository profileRepository;

    public ProfileService(ProfileRepository profileRepository)
    {
        this.profileRepository = profileRepository;
    }

    public Profile create(Profile profile)
    {
        return profileRepository.save(profile);
    }

    public Profile getByUserId(int userId) {

        return profileRepository.findById(userId).orElse(null);
    }

    public  Profile updateUser(int userId, Profile profile) {

        Profile userProfile = getByUserId(userId);
        userProfile.setFirstName(profile.getFirstName());
        userProfile.setLastName(profile.getLastName());
        userProfile.setAddress(profile.getAddress());
        userProfile.setCity(profile.getCity());
        userProfile.setState(profile.getState());
        userProfile.setZip(profile.getZip());
        userProfile.setEmail(profile.getEmail());
        userProfile.setPhone(profile.getPhone());
        return profileRepository.save(userProfile);
    }
}
