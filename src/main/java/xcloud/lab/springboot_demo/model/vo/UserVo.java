package xcloud.lab.springboot_demo.model.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import xcloud.lab.springboot_demo.model.entity.UserEntity;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class UserVo {

    private Long id;

    private String name;

    private Integer age;

    private String email;

    public static UserVo fromEntity(UserEntity user) {
        if (user == null) {
            return null;
        }
        return new UserVo()
                .setId(user.getId())
                .setName(user.getName())
                .setAge(user.getAge())
                .setEmail(user.getEmail());
    }
}
