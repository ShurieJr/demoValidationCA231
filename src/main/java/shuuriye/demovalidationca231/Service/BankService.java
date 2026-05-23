package shuuriye.demovalidationca231.Service;

import org.springframework.stereotype.Service;
import shuuriye.demovalidationca231.DTO.BankResponse;
import shuuriye.demovalidationca231.DTO.createRequestDto;
import shuuriye.demovalidationca231.DTO.updateRequestDto;
import shuuriye.demovalidationca231.Model.Bank;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class BankService {
    private Map<String, Bank> bankAccounts =new ConcurrentHashMap<>();

    //operations
    public void addBankAccount(createRequestDto bankRequest){
        //convert dto to entity
        Bank newBank = new Bank(
                bankRequest.getAccountNumber(),
                bankRequest.getAccountName(),
                bankRequest.getEmail(),
                bankRequest.getPassword());


        bankAccounts.put(newBank.getAccountNumber(), newBank);
    }

    public BankResponse getBankAccount(String accountNumber){
        return BankResponse.from(bankAccounts.get(accountNumber)) ;
    }
    public Collection<BankResponse> getAllBankAccounts(){
        return BankResponse.from(bankAccounts.values());
    }
    public void deleteBankAccount(String accountNumber){
        bankAccounts.remove(accountNumber);
    }

    public void updateBankAccount(String accountNumber,
                                  updateRequestDto newBank){
        if(bankAccounts.containsKey(accountNumber)){
            //convert dto to entity
            Bank updatedBank = new Bank(
                    accountNumber,
                    newBank.getAccountName(),
                    newBank.getEmail(),
                    newBank.getPassword()
            );

            bankAccounts.put(accountNumber, updatedBank);
        }
    }
}
