package app.bpartners.geojobs.mail;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import software.amazon.awssdk.regions.Region;

class CustomEmailConfTest {
  /** Stands for the generated EmailConf, whatever sender POJA puts in it. */
  @Configuration
  static class GeneratedLikeEmailConf {
    @Bean
    EmailConf generatedEmailConf() {
      return new EmailConf("noreply@mail.poja.io", Region.EU_WEST_3);
    }
  }

  @Test
  void injected_email_conf_uses_the_geo_jobs_sender_not_the_generated_one() {
    try (var context =
        new AnnotationConfigApplicationContext(
            GeneratedLikeEmailConf.class, CustomEmailConf.class)) {
      assertEquals("lou@birdia.fr", context.getBean(EmailConf.class).getSesSource());
    }
  }
}
