package com.supnum.td1.web.ServerApi;

import com.supnum.td1.web.ServerWebApi;
import lombok.RequiredArgsConstructor;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.supnum.td1.dto.ServerDto;
import com.supnum.td1.model.Server;
import com.supnum.td1.service.impl.ServerServiceImpl;

@RestController
public class ServerController implements ServerWebApi {

    @Autowired
    private ServerServiceImpl service;

    @Override
    public ResponseEntity<Server> createServer(@RequestBody ServerDto server) {
        return service.createServer(server);
    }

    @Override
    public ResponseEntity<List<Server>> getServers() {
        return service.getServers();
    }

    @Override
    public ResponseEntity<Server> renameServer(@PathVariable("id") Long id, @RequestParam("newName") String newName) {
        return service.renameServer(id, newName);
    }

    @Override
    public ResponseEntity<Boolean> getServerStatus(@PathVariable("id") Long id) {
        return service.getServerStatus(id);
    }

    @Override
    public ResponseEntity<Server> startServer(@PathVariable("id") Long id) {
        return service.startServer(id);
    }

    @Override
    public ResponseEntity<Server> stopServer(@PathVariable("id") Long id) {
        return service.stopServer(id);
    }

    @Override
    public ResponseEntity<Boolean> deleteServer(@PathVariable("id") Long id) {
        return service.deleteServer(id);
    }
}