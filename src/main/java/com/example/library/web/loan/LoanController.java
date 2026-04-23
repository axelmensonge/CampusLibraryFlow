package com.example.library.web.loan;

import com.example.library.application.LoanApplicationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/loans")
@Tag(name = "Loans")
public class LoanController {

    private final LoanApplicationService loanApplicationService;

    public LoanController(LoanApplicationService loanApplicationService) {
        this.loanApplicationService = loanApplicationService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Créer un prêt")
    public LoanResponse createLoan(@Valid @RequestBody CreateLoanRequest request) {
        return loanApplicationService.createLoan(request);
    }

    @PostMapping("/{loanId}/return")
    @Operation(summary = "Retourner un prêt")
    public LoanResponse returnLoanById(@PathVariable Long loanId) {
        return loanApplicationService.returnLoanById(loanId);
    }

    @GetMapping("/{loanId}")
    @Operation(summary = "Récupérer un prêt par son ID")
    public LoanResponse getLoanById(@PathVariable Long loanId) {
        return loanApplicationService.getLoanById(loanId);
    }

    @GetMapping
    @Operation(summary = "Lister les prêts d'un étudiant")
    public List<LoanResponse> getLoanByStudent(@RequestParam String studentEmail) {
        return loanApplicationService.getLoanByStudent(studentEmail);
    }
}
