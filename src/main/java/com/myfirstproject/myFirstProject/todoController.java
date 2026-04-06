package com.myfirstproject.myFirstProject;

import org.apache.catalina.User;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/todo") //for grouping the api end point, it add this specific to all the below rewuest
public class todoController {
    @GetMapping("/get")
    String getTodo(){
        return "Todo";
    }
    //path variable
    @GetMapping("/{id}")
    String getTodobyid(@PathVariable int id){
        return "Todo with id " + id;
    }
    //Request Param
    @GetMapping("")
    String getTodobyparam(@RequestParam("todoid") long id){
        return "with request param " + id;
    }
    @GetMapping("/create")
    String createUser(@RequestParam String username, @RequestParam String password){
        return "create user " + username + " with password " + password;
        //so idhula naama username password kudukradhu apdiye show aagyum, apdi show aagama irukkanum na
        //because these values url la apdiye theriyum address bar la
        //we have to use @RequestBody in PostMapping because naama create pannuvom
    }
    //RequestBody
    @PostMapping("/createUser")
    String createUser(@RequestBody String body){
        return body;
    }
    @PutMapping("/{id}")
    String putTodobyid(@PathVariable int id){
        return "Put todo with id " + id;
    }
    @DeleteMapping("/{id}")
    String deleteTodobyid(@PathVariable int id){
        return "Delete todo with id " + id;
    }
}
