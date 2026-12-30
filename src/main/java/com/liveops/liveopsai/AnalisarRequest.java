package com.liveops.liveopsai;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record AnalisarRequest(
        @NotBlank @Size(max = 3000) String alerta) {
}