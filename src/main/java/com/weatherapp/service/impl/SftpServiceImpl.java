package com.weatherapp.service.impl;

import com.jcraft.jsch.ChannelSftp;
import com.jcraft.jsch.Session;
import com.weatherapp.config.SftpConfig;
import com.weatherapp.service.SftpService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

@Service
@RequiredArgsConstructor
@Slf4j
public class SftpServiceImpl implements SftpService {

    private final SftpConfig sftpConfig;

    @Override
    public List<String> readCitiesFromSftp() {

        List<String> cities = new ArrayList<>();

        Session session = null;
        ChannelSftp channelSftp = null;

        try {

            session = sftpConfig.getSession();

            channelSftp = (ChannelSftp) session.openChannel("sftp");
            channelSftp.connect();

            channelSftp.cd("upload");

            Vector<ChannelSftp.LsEntry> files =
                    channelSftp.ls(".");

            for (ChannelSftp.LsEntry file : files) {

                String fileName = file.getFilename();

                if (!fileName.endsWith(".txt")) {
                    continue;
                }

                log.info("Reading file : {}", fileName);

                InputStream inputStream =
                        channelSftp.get(fileName);

                BufferedReader reader =
                        new BufferedReader(
                                new InputStreamReader(inputStream));

                String city;

                while ((city = reader.readLine()) != null) {

                    city = city.trim();

                    if (!city.isEmpty()) {
                        cities.add(city);
                    }
                }

                reader.close();
            }

            log.info("Cities Found : {}", cities);

        } catch (Exception e) {

            log.error("Error reading SFTP files", e);

        } finally {

            if (channelSftp != null) {
                channelSftp.disconnect();
            }

            if (session != null) {
                session.disconnect();
            }
        }

        return cities;
    }
}