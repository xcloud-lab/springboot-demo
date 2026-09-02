package xcloud.lab.springboot_demo.controller;

import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import xcloud.lab.springboot_demo.model.vo.UserVo;
import xcloud.lab.springboot_demo.service.UserService;

import java.util.List;

@RestController
public class UserController {

    @Resource
    private UserService service;

    @GetMapping({"/", "/user"})
    public List<UserVo> list() {
        return service.list().stream().map(UserVo::fromEntity).toList();
    }

    @GetMapping("/user/{id}")
    public UserVo byId(@PathVariable Integer id) {
        var user = service.getById(id);
        return UserVo.fromEntity(user);
    }
}
