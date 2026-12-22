package uz.pdp.mapper;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class PostMapper {

    private Integer id;

    private String title;

    private String username;

    private String createdAt;

}
