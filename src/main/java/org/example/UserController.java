package org.example;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PatchMapping("/{id}")
    public ResponseEntity<UserResponse> patchUser(
            @PathVariable Long id,
            @Valid @RequestBody PatchUserRequest request
    ) {
        UserResponse response = userService.patchUser(id, request);
        return ResponseEntity.ok(response);
    }

    @ExceptionHandler(EmptyPatchRequestException.class)
    public ResponseEntity handleEmptyPatchRequest(EmptyPatchRequestException ex) {
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(Map.of(
                        "code", ex.getClass().getSimpleName(),
                        "message", ex.getMessage()
                ));
    }


}