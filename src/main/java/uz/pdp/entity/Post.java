package uz.pdp.entity;


import lombok.*;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class Post {

    private Integer id;
    private String title;

    private Integer userId;

    private LocalDateTime createdAt;

    private String originalName;
    private String generatedName;
    private String mimeType;

}
