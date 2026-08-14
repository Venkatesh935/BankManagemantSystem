package com.venkatesh.banking;

import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class BankController {

    @Autowired
    BankService service;

    // ================= HOME PAGE =================

    @GetMapping("/")
    public String home(HttpSession session, Model model){

        String username = (String) session.getAttribute("username");

        model.addAttribute("username", username);

        return "index";
    }

    // ================= CREATE ACCOUNT =================

    @GetMapping("/create")
    public String createPage(HttpSession session){

        if(session.getAttribute("username") == null){
            return "redirect:/login";
        }

        return "createaccount";
    }

    @PostMapping("/createAccount")
    public String createAccount(Account acc,
                                Model model,
                                HttpSession session){

        if(session.getAttribute("username") == null){
            return "redirect:/login";
        }

        service.createAccount(acc);

        model.addAttribute("account", acc);

        return "accountsuccess";
    }

    // ================= DEPOSIT =================

    @GetMapping("/deposit")
    public String depositPage(HttpSession session){

        if(session.getAttribute("username") == null){
            return "redirect:/login";
        }

        return "deposit";
    }

    @PostMapping("/depositMoney")
    public String deposit(@RequestParam String accountNumber,
                          @RequestParam int pin,
                          @RequestParam double amount,
                          Model model){

        String message = service.deposit(accountNumber, pin, amount);

        model.addAttribute("message", message);

        return "message";
    }
    // ================= WITHDRAW =================

    @GetMapping("/withdraw")
    public String withdrawPage(HttpSession session){

        if(session.getAttribute("username") == null){
            return "redirect:/login";
        }

        return "withdraw";
    }

    @PostMapping("/withdrawMoney")
    public String withdraw(@RequestParam String accountNumber,
                           @RequestParam int pin,
                           @RequestParam double amount,
                           Model model){

        String message = service.withdraw(accountNumber, pin, amount);

        model.addAttribute("message", message);

        return "message";
    }

    // ================= BALANCE =================

    @GetMapping("/balance")
    public String balancePage(HttpSession session){

        if(session.getAttribute("username") == null){
            return "redirect:/login";
        }

        return "checkbalance";
    }

    @PostMapping("/checkBalance")
    public String checkBalance(@RequestParam String accountNumber,
                               @RequestParam int pin,
                               Model model){

        double balance = service.getBalance(accountNumber, pin);

        // Wrong Account Number
        if(balance == -1){

            model.addAttribute("error",
                    "Invalid Account Number!");

            return "checkbalance";
        }

        // Wrong PIN
        if(balance == -2){

            model.addAttribute("error",
                    "Incorrect PIN!");

            return "checkbalance";
        }

        // Correct Details
        model.addAttribute("balance", balance);

        return "balance";
    }
 // ================= ACCOUNT DETAILS =================

    @GetMapping("/accountDetails")
    public String accountDetails(@RequestParam String accountNumber,
                                 Model model,
                                 HttpSession session){

        if(session.getAttribute("username") == null){
            return "redirect:/login";
        }

        Account acc = service.getAccountDetails(accountNumber);

        if(acc == null){

            model.addAttribute("error", "Account not found");

            return "accountdetails";
        }

        model.addAttribute("account", acc);

        return "accountdetails";
    }
}