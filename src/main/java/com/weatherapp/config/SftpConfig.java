package com.weatherapp.config;

import com.jcraft.jsch.ChannelSftp;
import com.jcraft.jsch.JSch;
import com.jcraft.jsch.Session;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SftpConfig {

    @Value("${sftp.host}")
    private String host;

    @Value("${sftp.port}")
    private int port;

    @Value("${sftp.username}")
    private String username;

    @Value("${sftp.password}")
    private String password;

    public Session getSession() throws Exception {

        JSch jsch = new JSch();

        Session session =
                jsch.getSession(username, host, port);

        session.setPassword(password);

        session.setConfig("StrictHostKeyChecking", "no");

        session.connect();

        return session;
    }
}