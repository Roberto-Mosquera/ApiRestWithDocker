package org.mcc.spring_docker;

import java.util.UUID;

public record CustomerDTO(
        String name,
        String email
) {
}
