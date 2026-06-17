package com.oualid.EnrollmentService.DTO;

import java.util.UUID;

public record EnrollementRequest(
        String cnie ,
        UUID id_cours
) {
}
