package org.example.comic.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

@Entity
@Data
public class Chapter {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title; // 例如: "第1话"
    private int sortOrder; // 排序用

    @ManyToOne
    @JoinColumn(name = "comic_id")
    private Comic comic;

    // 这里简化处理，直接存储图片URL列表，实际生产中可能需要单独的 Page 实体
    @ElementCollection
    private List<String> imageUrls;
}
