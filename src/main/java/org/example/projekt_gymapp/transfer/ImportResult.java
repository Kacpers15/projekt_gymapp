package org.example.projekt_gymapp.transfer;

import java.util.List;

public record ImportResult(
        int plansCreated,
        int plansUpdated,
        int classesCreated,
        int classesSkipped,
        List<String> errors
) {
}
