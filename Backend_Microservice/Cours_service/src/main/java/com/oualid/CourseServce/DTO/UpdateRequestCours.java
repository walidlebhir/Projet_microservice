package com.oualid.CourseServce.DTO;

public record UpdateRequestCours(
        String titre ,
        String description ,
        int credit
) {
}
