package com.example.react09_diary_server.controller;

import com.example.react09_diary_server.entity.Diary;
import com.example.react09_diary_server.service.DiaryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/diary/")
@RequiredArgsConstructor
public class DiaryController {
    private  final DiaryService diaryService;
    //전체보기
    @GetMapping("list")
    public List<Diary> list(){
        return  diaryService.list();
    }
   //추가 ==> insert
    @PostMapping("insert")
    public Diary insert(@RequestBody Diary diary){
        return  diaryService.insert(diary);
    }
    //수정
    @PutMapping("update/{id}")
    public String update(@PathVariable Long id,
            @RequestBody Diary diary){
        System.out.println(diary.getId());
        diaryService.update(diary);
        return  "success";
    }
}
