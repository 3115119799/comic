package org.example.comic.controller;

import org.example.comic.entity.Comic;
import org.example.comic.entity.Chapter;
import org.example.comic.repository.ComicRepository;
import org.example.comic.repository.ChapterRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class ComicController {
    @Autowired
    private ComicRepository comicRepository;

    @Autowired
    private ChapterRepository chapterRepository;

    // 1. 首页：展示所有漫画
    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("comics", comicRepository.findAll());
        return "index";
    }

    // 2. 详情页：展示漫画信息和章节列表
    @GetMapping("/comic/{id}")
    public String comicDetail(@PathVariable Long id, Model model) {
        Comic comic = comicRepository.findById(id).orElseThrow();
        model.addAttribute("comic", comic);
        return "detail";
    }

    // 3. 阅读页：展示具体章节的图片
    @GetMapping("/chapter/{id}")
    public String readChapter(@PathVariable Long id, Model model) {
        Chapter chapter = chapterRepository.findById(id).orElseThrow();
        model.addAttribute("chapter", chapter);
        model.addAttribute("comic", chapter.getComic());
        return "read";
    }
}
