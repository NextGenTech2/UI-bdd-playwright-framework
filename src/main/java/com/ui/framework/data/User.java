package com.ui.framework.data;

import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Sample POJO representing a User for data-driven testing.
 * Lombok handles getters, setters, and constructors.
 */
@Data
@NoArgsConstructor
public class User {
    private String username;
    private String password;
}