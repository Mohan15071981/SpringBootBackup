package momessaging.com.learns_pring_boot;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.Objects;

@ConfigurationProperties(prefix = "currency-service")
@Component
public class CurrencyServiceConfiguration {
private String url;
private String username;
private String key;

 public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

/*    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        CurrencyServiceConfiguration that = (CurrencyServiceConfiguration) o;
        return Objects.equals(url, that.url) && Objects.equals(username, that.username) && Objects.equals(key, that.key);
    }

    @Override
    public int hashCode() {

     return Objects.hash(url, username, key);
    }*/
}
