package com.example.lumini.shared.config;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DebeziumConnectorConfig {

    @Value("${db.host:localhost}")
    private String dbHost;
    @Value("${db.port:3306}")
    private String dbPort;
    @Value("${db.cdc-username:cdc_user}")
    private String dbUsername;
    @Value("${db.cdc-password:root}")
    private String dbPassword;
    @Value("${db.name:lumini}")
    private String dbName;
    @Value("${db.outbox-table:lumini.outbox}")
    private String outboxTable;
    @Value("${db.cdc-server-id:184054}")
    private String serverId;
    @Value("${debezium.data-dir:./debezium-data}")
    private String dataDir;

    @Bean
    public io.debezium.config.Configuration mysqlConnector() {
        Map<String, String> config = new HashMap<>();

        config.put("name", "lumini-outbox-connector");
        config.put("connector.class", "io.debezium.connector.mysql.MySqlConnector");

        config.put("offset.storage", "org.apache.kafka.connect.storage.FileOffsetBackingStore");
        config.put("offset.storage.file.filename", new File(dataDir, "offsets.dat").getAbsolutePath());
        config.put("offset.flush.interval.ms", "10000");

        config.put("schema.history.internal", "io.debezium.storage.file.history.FileSchemaHistory");
        config.put("schema.history.internal.file.filename",
                new File(dataDir, "schema_history.dat").getAbsolutePath());

        config.put("database.hostname", dbHost);
        config.put("database.port", dbPort);
        config.put("database.user", dbUsername);
        config.put("database.password", dbPassword);
        config.put("database.server.id", serverId);
        config.put("database.connectionTimeZone", "America/Sao_Paulo");

        config.put("database.include.list", dbName);
        config.put("table.include.list", outboxTable);
        config.put("topic.prefix", "lumini");
        config.put("include.schema.changes", "false");

        config.put("key.converter.schemas.enable", "false");
        config.put("value.converter.schemas.enable", "false");

        return io.debezium.config.Configuration.from(config);
    }
}