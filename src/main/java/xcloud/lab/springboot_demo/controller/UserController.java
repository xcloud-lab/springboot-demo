package xcloud.lab.springboot_demo.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import xcloud.lab.springboot_demo.model.vo.UserVo;
import xcloud.lab.springboot_demo.service.UserService;

@RestController
public class UserController {

    @Resource
    private UserService service;
   /**
    *业务需求：按id查询用户
    */
    @GetMapping("/user/{id}")
    public UserVo byId(@PathVariable Integer id) {
        var user = service.getById(id);
        return UserVo.fromEntity(user);
    }
   /**
    *业务需求：按分页查询用户
    */
    @GetMapping("/user/page")
    public IPage<UserVo> page(@RequestParam(defaultValue = "1") long current,
                              @RequestParam(defaultValue = "2") long size) {
        return service.page(new Page<>(current, size)).convert(UserVo::fromEntity);
    }
   /**
    * 业务需求：把id1的年龄+1、id2的年龄-1（要求两步要么都成功、要么都失败）
    */
    @PostMapping("/user/exchange")
    public boolean exchangeAge(@RequestParam Long id1, @RequestParam Long id2) {
        return service.exchangeAge(id1, id2);
    }
}
