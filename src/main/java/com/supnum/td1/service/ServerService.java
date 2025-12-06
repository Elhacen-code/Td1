package com.supnum.td1.service;

import java.util.List;
import org.springframework.http.ResponseEntity;

import com.supnum.td1.dto.ServerDto;
import com.supnum.td1.model.Server;

public interface ServerService {

    public ResponseEntity<Server> createServer(ServerDto server);
    public ResponseEntity<List<Server>> getServers();
    public ResponseEntity<Server> renameServer(Long id, String newName);
    public ResponseEntity<Boolean> getServerStatus(Long id);
    public ResponseEntity<Server> startServer(Long id);
    public ResponseEntity<Server> stopServer(Long id);
    public ResponseEntity<Boolean> deleteServer(Long id);
}