package org.example;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
import org.openapitools.jackson.nullable.JsonNullable;

@Data
public class PatchUserRequest {

    @Size(min = 3, max = 10, message = "name length must be between 3 and 10")
    private JsonNullable<String> name = JsonNullable.undefined();

    @Email(message = "email must be valid")
    private JsonNullable<String> email = JsonNullable.undefined();

    @NotNull(message = "age cannot be null when provided")
    @Min(value = 18, message = "age must be at least 18")
    private JsonNullable<Integer> age = JsonNullable.undefined();

}