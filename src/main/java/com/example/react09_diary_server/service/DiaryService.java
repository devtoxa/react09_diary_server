package com.example.react09_diary_server.service;

import com.example.react09_diary_server.entity.Diary;
import com.example.react09_diary_server.repository.DiaryRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DiaryService {
    private  final DiaryRepository diaryRepository;
    //추가 ==>insert
    public Diary insert(Diary diary) {
      return  diaryRepository.save(diary);
    }


    public List<Diary> list() {
        return  diaryRepository.findAll();
    }

    //수정 ==> 더티체킹
    @Transactional
    public void update(Diary diary) {
       //영속성 컨텍스트에 있는 diary(수정 전) 객체 가져오기
      Diary d = diaryRepository.findById(diary.getId()).get();
       // 객체 d 에서 수정할 내용을 변경하여 flush
       d.setContent(diary.getContent());
       d.setDate(diary.getDate());
       d.setEmotionId(diary.getEmotionId());
    }
}
