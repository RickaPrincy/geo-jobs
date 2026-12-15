package app.bpartners.geojobs.component;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import app.bpartners.geojobs.file.bucket.AppBucketComponent;
import app.bpartners.geojobs.file.bucket.BucketComponent;
import app.bpartners.geojobs.file.bucket.CustomBucketComponent;
import app.bpartners.geojobs.file.hash.FileHash;
import app.bpartners.geojobs.file.hash.FileHashAlgorithm;
import java.io.File;
import java.net.URI;
import java.net.URL;
import java.time.Duration;
import java.util.Optional;
import org.junit.jupiter.api.Test;

class AppBucketComponentTest {
  BucketComponent bucketComponentMock = mock();
  CustomBucketComponent customBucketComponentMock = mock();
  AppBucketComponent subject =
      new AppBucketComponent(bucketComponentMock, customBucketComponentMock);

  @Test
  void upload_and_bucket_name_use_the_poja_component() {
    var file = new File("f");
    var hash = new FileHash(FileHashAlgorithm.NONE, null);
    when(bucketComponentMock.upload(file, "key")).thenReturn(hash);
    when(bucketComponentMock.getBucketName()).thenReturn("bucket");

    assertEquals(hash, subject.upload(file, "key"));
    assertEquals("bucket", subject.getBucketName());
  }

  @Test
  void download_uses_the_custom_component() {
    var file = new File("f");
    when(customBucketComponentMock.download("a.b")).thenReturn(file);

    assertEquals(file, subject.download("a.b"));
  }

  @Test
  void presign_uses_the_custom_component() throws Exception {
    URL url = new URI("https://s3/key").toURL();
    var duration = Duration.ofMinutes(5);
    when(customBucketComponentMock.presign(any(), any(), any())).thenReturn(url);

    assertEquals(url, subject.presign("key", duration));
    assertEquals(url, subject.presign("key", duration, Optional.of("name.zip")));
    verify(customBucketComponentMock).presign("key", duration, Optional.empty());
    verify(customBucketComponentMock).presign("key", duration, Optional.of("name.zip"));
  }

  @Test
  void presign_with_default_duration_and_null_key() throws Exception {
    URL url = new URI("https://s3/key").toURL();
    when(customBucketComponentMock.presign(any(), any(), any())).thenReturn(url);

    assertEquals(url.toString(), subject.presign("key"));
    verify(customBucketComponentMock).presign("key", Duration.ofHours(1), Optional.empty());
    assertNull(subject.presign((String) null));
  }
}
