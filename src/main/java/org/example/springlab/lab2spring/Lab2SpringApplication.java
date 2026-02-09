package org.example.springlab.lab2spring;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@SpringBootApplication
public class Lab2SpringApplication {

    public static void main(String[] args) {
        SpringApplication.run(Lab2SpringApplication.class, args);
    }

}
@RestController
@RequestMapping("/api")
class MyController {
    private final Map<Integer,User> userMap = new HashMap<>();

//    @PostMapping("/user")
//    public ResponseEntity<String> createUser(@RequestBody List<User> newUser) {
//        if (newUser == null && newUser.isEmpty()){
//            return ResponseEntity.badRequest().body("Вы ввели пустое значение");
//        }
//        for (int i = 0; i < newUser.size(); i++) {
//            userMap.put(i, newUser.get(i));
//        }
//        return ResponseEntity.ok("Пользователи добавлены. Всего пользователей: " + userMap.size());
//
//
//    }
//
//    @GetMapping("/users")
//    public Map<Integer, User> showUser(){
//        return userMap;
//    }


    private final List<User> userList = new ArrayList<User>();

    @PostMapping("/user")
    public String createUser(@RequestBody List<User> newUser) {
        if (newUser != null && !newUser.isEmpty()) {
            userList.addAll(newUser);
            return "Пользователи были добавлены. Всего в списке: " + userList.size();
        }
        return "Вы ввели пустое значение";
    }

    @GetMapping("/user/search")
    public Object getUser(@RequestParam String name) {
        for (User user : userList) {
            if (user.getName().equals(name)) {
                return user;
            }
        }
        return "Пользователь не найден";
    }

    @DeleteMapping("/user/delete")
    public String deleteUser(@RequestParam String name) {
//        for (User user : userList) {
//            if (user.getName().equals(name)) {
//                userList.remove(user);
//            }
//        }
//        return "Пользователь " + name + " был удален";
        boolean removed = userList.removeIf(user -> user.getName().equalsIgnoreCase(name));

        return removed ? "Пользователь " + name + " удален" : "Пользователь не найден";
    }


    @GetMapping("/users")
    public List<User> getUsers() {
        return userList;
    }

    @GetMapping("/users/count")
    public String getUserCount() {
        return "Количество пользователей: " + userList.size();
    }
}
