package com.example.react09_diary_server.repository;

import com.example.react09_diary_server.entity.Diary;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DiaryRepository  extends JpaRepository<Diary,Long> {
}
