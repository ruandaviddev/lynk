package io.github.ruandaviddev.lynk.exceptions;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Builder
public class ResponseError {
    private String message;
    private Integer status;
}
