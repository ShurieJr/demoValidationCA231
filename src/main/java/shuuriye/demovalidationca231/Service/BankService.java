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
import java.util.concurrent.atomic.AtomicLong;

@Service
public class BankService {
    private Map<String, Bank> bankAccounts =new ConcurrentHashMap<>();
    private AtomicLong accountNumberGenerator = new AtomicLong(1000);

    //operations
    public BankResponse addBankAccount(createRequestDto bankRequest){
        String accountNumber = String.valueOf(accountNumberGenerator.getAndIncrement());
        //convert dto to entity
        Bank newBank = new Bank(
               accountNumber,
                bankRequest.getAccountName(),
                bankRequest.getEmail(),
                bankRequest.getPassword(),
                0,
                "Active");


        bankAccounts.put(newBank.getAccountNumber(), newBank);
        return BankResponse.from(newBank);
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
                    newBank.getPassword(),
                    newBank.getBalance(),
                    "Active"
            );

            bankAccounts.put(accountNumber, updatedBank);
        }
    }
}
