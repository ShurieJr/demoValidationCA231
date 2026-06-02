package shuuriye.demovalidationca231.Controller;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import shuuriye.demovalidationca231.DTO.BankResponse;
import shuuriye.demovalidationca231.DTO.createRequestDto;
import shuuriye.demovalidationca231.DTO.updateRequestDto;
import shuuriye.demovalidationca231.Model.Bank;
import shuuriye.demovalidationca231.Service.BankService;

import java.util.Collection;

@RestController
@RequestMapping("/bank")
public class BankController {
    private BankService bankService;

    public BankController(BankService bankService) {
        this.bankService = bankService;
    }

    //requests
    @GetMapping
    public Collection<BankResponse> getAllBankAccounts() {
        return bankService.getAllBankAccounts();
    }

    @GetMapping("/{accountNumber}")
    public BankResponse getBankAccount(@PathVariable String accountNumber) {
        return bankService.getBankAccount(accountNumber);
    }

    @PostMapping
    public BankResponse addBankAccount(@Valid @RequestBody createRequestDto bank) {
       return bankService.addBankAccount(bank);
    }

    @DeleteMapping("/{accountNumber}")
    public void deleteBankAccount(@PathVariable String accountNumber) {
        bankService.deleteBankAccount(accountNumber);
    }

    @PutMapping("/{accountNumber}")
    public void updateBankAccount(@PathVariable String accountNumber,
                                 @RequestBody updateRequestDto updatedBank) {
        bankService.updateBankAccount(accountNumber, updatedBank);
    }
}
