package app.bpartners.geojobs.concurrency;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import org.junit.jupiter.api.Test;

class CustomWorkersTest {
  CustomWorkers subject = new CustomWorkers();

  @Test
  void invoke_all_runs_every_callable() {
    var counter = new AtomicInteger();
    Callable<Void> increment =
        () -> {
          counter.incrementAndGet();
          return null;
        };

    var result = subject.invokeAll(List.of(increment, increment, increment));

    assertEquals(3, counter.get());
    assertEquals(3, result.size());
  }

  @Test
  void invoke_all_rethrows_callable_failure() {
    Callable<Void> failing =
        () -> {
          throw new IllegalStateException("boom");
        };

    assertThrows(RuntimeException.class, () -> subject.invokeAll(List.of(failing)));
  }
}
