package app.bpartners.geojobs.mail;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import software.amazon.awssdk.regions.Region;

/**
 * Keeps the SES sender of geo-jobs out of the generated {@link EmailConf}, which POJA overwrites on
 * each import (with its own default sender). The {@link Primary} bean wins over the generated one
 * wherever an {@link EmailConf} is injected.
 */
@Configuration
public class AppEmailConf {
  public static final String SES_SOURCE = "lou@birdia.fr";

  @Bean
  @Primary
  public EmailConf geoJobsEmailConf(
      @Value("${geojobs.ses.source:" + SES_SOURCE + "}") String sesSource) {
    return new EmailConf(sesSource, Region.EU_WEST_3);
  }
}
