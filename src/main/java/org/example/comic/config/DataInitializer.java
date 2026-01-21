package org.example.comic.config;

import org.example.comic.entity.Chapter;
import org.example.comic.entity.Comic;
import org.example.comic.repository.ChapterRepository;
import org.example.comic.repository.ComicRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    ComicRepository comicRepo;

    @Autowired
    ChapterRepository chapterRepo;

    @Override
    public void run(String... args) {
        // 创建一个漫画
        Comic onePiece = new Comic();
        onePiece.setTitle("示例热血漫画");
        onePiece.setAuthor("尾田");
        onePiece.setDescription("这是一个关于大海贼的冒险故事...");
        onePiece.setCoverUrl("https://placehold.co/300x400/orange/white?text=Cover");
        comicRepo.save(onePiece);

        // 创建第一章
        Chapter ch1 = new Chapter();
        ch1.setTitle("第1话：冒险开始");
        ch1.setComic(onePiece);
        ch1.setImageUrls(Arrays.asList(
                "https://placehold.co/600x800/EEE/31343C?text=Page+1",
                "https://placehold.co/600x800/EEE/31343C?text=Page+2"
        ));
        chapterRepo.save(ch1);

    }
}