package com.example.addressbook.repository;

import com.example.addressbook.model.Contact;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContactRepository extends JpaRepository<Contact, Long> {
    /**
     * 根据用户ID和联系人姓名模糊查询，并进行分页
     */
    Page<Contact> findByUserIdAndNameContaining(Long userId, String name, Pageable pageable);

    /**
     * 根据用户ID查询所有联系人，并进行分页
     */
    Page<Contact> findByUserId(Long userId, Pageable pageable);
}
