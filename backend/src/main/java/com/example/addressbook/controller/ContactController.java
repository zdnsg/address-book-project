package com.example.addressbook.controller;

import com.example.addressbook.dto.ApiResponse;
import com.example.addressbook.dto.ContactDto;
import com.example.addressbook.exception.AuthException;
import com.example.addressbook.model.Contact;
import com.example.addressbook.service.ContactService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping("/api/contacts")
public class ContactController {

    @Autowired
    private ContactService contactService;

    /**
     * 这是一个帮助方法，用于从 Spring Security 上下文中获取当前已认证用户的 ID。
     * JwtAuthenticationFilter 已经帮我们把 ID 存为了 "username"。
     */
    private Long getAuthenticatedUserId() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated() || "anonymousUser".equals(authentication.getPrincipal())) {
            throw new AuthException(401, "用户未认证，请先登录");
        }
        // 在 JwtAuthenticationFilter 中，我们将 userId 的字符串存为了 principal 的 name
        String userIdStr = authentication.getName();
        return Long.parseLong(userIdStr);
    }

    /**
     * 获取联系人列表（带分页和搜索）
     */
    @GetMapping
    public ApiResponse<Page<Contact>> getContacts(
            @RequestParam(required = false) String name,
            @PageableDefault(size = 10, sort = "name") Pageable pageable) {

        Long userId = getAuthenticatedUserId();
        Page<Contact> contacts = contactService.getContacts(userId, name, pageable);
        return ApiResponse.success(contacts);
    }

    /**
     * 新增联系人
     */
    @PostMapping
    public ApiResponse<Contact> createContact(@Valid @RequestBody ContactDto contactDto) {
        Long userId = getAuthenticatedUserId();
        Contact newContact = contactService.createContact(userId, contactDto);
        return ApiResponse.success("联系人添加成功", newContact);
    }

    /**
     * 更新联系人
     */
    @PutMapping("/{id}")
    public ApiResponse<Contact> updateContact(
            @PathVariable Long id,
            @Valid @RequestBody ContactDto contactDto) {

        Long userId = getAuthenticatedUserId();
        Contact updatedContact = contactService.updateContact(userId, id, contactDto);
        return ApiResponse.success("联系人更新成功", updatedContact);
    }

    /**
     * 删除联系人
     */
    @DeleteMapping("/{id}")
    public ApiResponse<Void> deleteContact(@PathVariable Long id) {
        Long userId = getAuthenticatedUserId();
        contactService.deleteContact(userId, id);
        return ApiResponse.success("联系人删除成功", null);
    }
}