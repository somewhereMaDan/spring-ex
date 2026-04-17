package com.dev_madan.store.dtos;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
public class UserDto {
    // @JsonIgnore - it ignores that key pair
    @JsonProperty("user_id")
    private String id;
    private String name;
    private String email;
    @JsonFormat(pattern = "yyyy-MM-dd HH-mm-ss")
    private LocalDateTime createdAt;

    // @JsonInclude(JsonInclude.Include.NON_NULL) // it'll ignore the null parameters in JSON
    // private String PhoneNumber;
}
