package se331.camtpassport.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PutMapping;


import lombok.RequiredArgsConstructor;

import se331.camtpassport.service.UserService;

import se331.camtpassport.util.UserMapper;
import se331.camtpassport.user.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpHeaders;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PatchMapping;


@RestController
@RequiredArgsConstructor
public class AdminUserController {
    final UserService userService;

    @GetMapping("/admin/users")
    ResponseEntity<?> getUsers(
        @RequestParam(value = "_limit", required = false) Integer perPage,
        @RequestParam(value = "_page", required = false) Integer page,
        @RequestParam(value = "name", required = false) String search,
        @RequestParam(value = "province", required = false) String province,
        @RequestParam(value = "level", required = false) Long levelId
    ){
        perPage = perPage == null ? 5 : perPage; //หน้าละ5คน
        page = page == null ? 1 : page; //หน้าแรก
        search = search == null ? "" : search; 
        province = province == null ? "" : province; 
        
        Page<User> pageOutput = userService.getUsers(search, province, levelId, PageRequest.of(page - 1, perPage));

        HttpHeaders responseHeader = new HttpHeaders();
        responseHeader.set("x-total-count", String.valueOf(pageOutput.getTotalElements()));

        return ResponseEntity.ok().headers(responseHeader).body(UserMapper.INSTANCE.getUserDto(pageOutput.getContent()));
    }

    @GetMapping("/admin/users/{id}")
    ResponseEntity<?> getUser(@PathVariable("id") Long id){
        User output = userService.getUser(id);
        return ResponseEntity.ok(UserMapper.INSTANCE.getUserDto(output));
    }
    @PutMapping ("/admin/users/{id}")
    ResponseEntity<?> updateUser(@PathVariable("id") Long id, @RequestBody User user){
        User output = userService.updateUser(id, user);
        return ResponseEntity.ok(UserMapper.INSTANCE.getUserDto(output));
    }
    @PatchMapping ("/admin/users/{id}/status")
    ResponseEntity<?> updateStatus(@PathVariable("id") Long id, @RequestParam("active") Boolean active){
        User output = userService.updateStatus(id, active);
        return ResponseEntity.ok(UserMapper.INSTANCE.getUserDto(output));
    }


}
