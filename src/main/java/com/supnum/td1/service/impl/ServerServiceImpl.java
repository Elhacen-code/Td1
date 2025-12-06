package com.supnum.td1.service.impl;

import com.supnum.td1.service.ServerService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import com.supnum.td1.dao.ServerRepository;
import com.supnum.td1.dto.ServerDto;
import com.supnum.td1.model.Server;

@Service
public class ServerServiceImpl implements ServerService {

    @Autowired
    private ServerRepository repository;

    @Override
    public ResponseEntity<Server> createServer(ServerDto server) {
        Server server1 = ToEntity(server);
        return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(server1));
    }

    @Override
    public ResponseEntity<List<Server>> getServers() {
        return ResponseEntity.status(HttpStatus.OK).body(repository.findAll());

    }

    @Override
    public ResponseEntity<Server> renameServer(Long id, String newName) {

        if (repository.findById(id).isPresent()) {
            Server server = repository.findById(id).get();
            server.setName(newName);

            return ResponseEntity.status(HttpStatus.OK).body(repository.save(server));
        }
        return ResponseEntity.status(HttpStatus.NOT_MODIFIED).build();
    }

    @Override
    public ResponseEntity<Boolean> getServerStatus(Long id) {
        if (repository.findById(id).isPresent())
            return ResponseEntity.status(HttpStatus.OK).body(repository.findById(id).get().getStatus());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    @Override
    public ResponseEntity<Server> startServer(Long id) {
        if (repository.findById(id).isPresent()) {
            Server server = repository.findById(id).get();
            server.setStatus(true);
            return ResponseEntity.status(HttpStatus.OK).body(repository.save(server));
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    @Override
    public ResponseEntity<Server> stopServer(Long id) {
        if (repository.findById(id).isPresent()) {
            Server server = repository.findById(id).get();
            server.setStatus(false);
            return ResponseEntity.status(HttpStatus.OK).body(repository.save(server));
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    @Override
    public ResponseEntity<Boolean> deleteServer(Long id) {
        if (repository.findById(id).isPresent()) {
            Server server = repository.findById(id).get();
            if (server.getStatus() == true) {
                return ResponseEntity.status(HttpStatus.NOT_ACCEPTABLE).build();
            }
            repository.deleteById(id);
            return ResponseEntity.status(HttpStatus.OK).body(true);
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    private Server ToEntity(ServerDto server) {
        Server server1 = new Server();
        server1.setIpAddress(server.getIpAddress());
        server1.setName(server.getName());
        server1.setStatus(server.getStatus());

        return server1;
    }
}