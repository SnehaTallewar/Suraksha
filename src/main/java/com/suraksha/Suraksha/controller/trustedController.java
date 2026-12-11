package com.suraksha.Suraksha.controller;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpSession;

import com.suraksha.Suraksha.service.TrustedContactsService;

@Controller
public class trustedController {

    @Autowired
    private TrustedContactsService trustedContactService;

    @GetMapping("/add-contact")
    public String showAddContactForm(HttpSession session) {
        Integer userId = (Integer) session.getAttribute("userId");
        if (userId == null) {
            return "redirect:/login";
        }
        return "add-contact";
    }

    @PostMapping("/add-contact")
    public String addContact(
            @RequestParam String contactName,
            @RequestParam String userRelationship,
            @RequestParam String contactPhone,
            HttpSession session) {

        Integer userId = (Integer) session.getAttribute("userId");
        if (userId == null) {
            return "redirect:/login";
        }

        trustedContactService.addContact(userId, contactName, userRelationship, contactPhone);
        return "redirect:/dashboard";
    }
    @GetMapping("/TrustedContacts")
    public String showTrustedContactsPage(HttpSession session, Model model) {

        Integer userId = (Integer) session.getAttribute("userId");

        if (userId == null) {
            return "redirect:/login";
        }

        model.addAttribute("contacts",
                trustedContactService.getContactsForUser(userId));

        return "TrustedContacts";
    }

@PostMapping("/delete-contact")
public String deleteContact(
        @RequestParam Integer contactId,
        HttpSession session) {

    Integer userId = (Integer) session.getAttribute("userId");

    if (userId == null) {
        return "redirect:/login";
    }

    trustedContactService.deleteContact(contactId, userId);

    return "redirect:/TrustedContacts";
}

}