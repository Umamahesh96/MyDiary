package com.twg.springboot.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.twg.springboot.Entity.Entry;

public interface EntryRepository extends JpaRepository<Entry, Long> {

}
