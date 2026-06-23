package org.example;

import org.springframework.stereotype.Service;

@Service
public class UserService {

    public UserResponse patchUser(Long id, PatchUserRequest request) {

        if (isEmptyPatch(request)) {
            throw new EmptyPatchRequestException();
        }

        // pretend this is loaded from database
        UserResponse existingUser = new UserResponse(
                id,
                "ExistingName",
                "existing@example.com",
                25
        );

        request.getName().ifPresent(existingUser::setName);

        request.getEmail().ifPresent(existingUser::setEmail);

        request.getAge().ifPresent(existingUser::setAge);

        return existingUser;
    }

    private boolean isEmptyPatch(PatchUserRequest request) {
        return request.getName().isUndefined()
                && request.getEmail().isUndefined()
                && request.getAge().isUndefined();
    }

}
