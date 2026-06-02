package shuuriye.demovalidationca231.DTO;

import lombok.*;
import shuuriye.demovalidationca231.Model.Bank;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
public class BankResponse {
    private String accountNumber;
    private String accountName;
    private String email;
    private double balance;

    //convert entity to dto
    public static BankResponse from(Bank bank) {
        return new BankResponse(
                bank.getAccountNumber(),
                bank.getAccountName(),
                bank.getEmail(),
                bank.getBalance()
        );
    }

    public static Collection<BankResponse> from(Collection<Bank> bankList){
        List<BankResponse> bankResponseList = new ArrayList<>();

        for(Bank bank:bankList){
            bankResponseList.add(from(bank));
        }
return bankResponseList;
       // return bankList.stream().map(BankResponse::from).toList();
    }
}
