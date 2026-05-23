package shuuriye.demovalidationca231.DTO;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
public class updateRequestDto {
    private String accountName;
    private String email;
    private String password;
}
