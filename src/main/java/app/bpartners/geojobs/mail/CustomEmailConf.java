package app.bpartners.geojobs.mail;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.ses.SesClient;

/**
 * Keeps the SES sender of geo-jobs out of the generated {@link EmailConf}, which POJA overwrites on
 * each import (with its own default sender). The {@link Primary} bean wins over the generated one
 * wherever an {@link EmailConf} is injected.
 */
@Configuration
public class CustomEmailConf {
  public static final String SES_SOURCE = "lou@birdia.fr";

  @Bean
  @Primary
  public EmailConf geoJobsEmailConf(
      @Value("${geojobs.ses.source:" + SES_SOURCE + "}") String sesSource) {
    return new GeoJobsEmailConf(sesSource);
  }

  /**
   * {@link EmailConf#getSesClient()} builds a new client on each call when the instance is not
   * proxied by Spring, so the client is built once here.
   */
  private static class GeoJobsEmailConf extends EmailConf {
    private final SesClient sesClient = SesClient.builder().region(Region.EU_WEST_3).build();

    GeoJobsEmailConf(String sesSource) {
      super(sesSource, Region.EU_WEST_3);
    }

    @Override
    public SesClient getSesClient() {
      return sesClient;
    }
  }
}
