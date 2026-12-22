package uz.pdp.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class PostResponseDTO {

    private Integer id;

    private String title;

    private String username;

    private String createdAt;

    private int view;

    private int like;

}
