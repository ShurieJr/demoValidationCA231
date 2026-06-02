package shuuriye.demovalidationca231.Model;

import lombok.*;


@Getter
@Setter
@AllArgsConstructor
public class Bank {
    private String accountNumber; // generate unique number

    private String accountName;
    private String email;
    private String password;

    private double balance;  //0
    private String status;  //Active
}
