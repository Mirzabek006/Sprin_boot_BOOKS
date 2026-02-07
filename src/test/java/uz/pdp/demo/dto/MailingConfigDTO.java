package uz.pdp.demo.dto;

import lombok.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@ConfigurationProperties(
        "mailing"
)
public class MailingConfigDTO {

    private String server;
    private String user;
    private String password;
    private Boolean enabledtls;

    public MailingConfigDTO() {
    }

    public MailingConfigDTO(String server, String user, String password, Boolean enabledtls) {

        this.server = server;
        this.user = user;
        this.password = password;
        this.enabledtls = enabledtls;
    }

    public String getServer() {
        return server;
    }

    public String getUser() {
        return user;
    }

    public String getPassword() {
        return password;
    }

    public Boolean getEnabledtls() {
        return enabledtls;
    }

    public void setServer(String server) {
        this.server = server;
    }

    public void setUser(String user) {
        this.user = user;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setEnabledtls(Boolean enabledtls) {
        this.enabledtls = enabledtls;
    }

    @Override
    public String  toString() {
        return "MailingConfigDTO{" +
                "server='" + server + '\'' +
                ", user='" + user + '\'' +
                ", password='" + password + '\'' +
                ", enabledtls=" + enabledtls +
                '}';
    }
}
