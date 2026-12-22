package uz.pdp.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class View {

    private Integer id;

    private Integer userId;
    private Integer postId;

    private LocalDateTime createdAt;

}
