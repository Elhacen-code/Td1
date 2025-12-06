package com.supnum.td1.web;

import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.supnum.td1.dto.ServerDto;
import com.supnum.td1.model.Server;

@RequestMapping("/server")
public interface ServerWebApi {

    @PostMapping
    public ResponseEntity<Server> createServer(@RequestBody ServerDto server);
    @GetMapping
    public ResponseEntity<List<Server>> getServers();
    @PutMapping("/rename/{id}")
    public ResponseEntity<Server> renameServer(@PathVariable("id") Long id, @RequestParam("newName") String newName);
    @GetMapping("/status/{id}")
    public ResponseEntity<Boolean> getServerStatus(@PathVariable("id") Long id);
    @PutMapping("/start/{id}")
    public ResponseEntity<Server> startServer(@PathVariable("id") Long id);
    @PutMapping("/stop/{id}")
    public ResponseEntity<Server> stopServer(@PathVariable("id") Long id);
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Boolean> deleteServer(@PathVariable("id") Long id);
}