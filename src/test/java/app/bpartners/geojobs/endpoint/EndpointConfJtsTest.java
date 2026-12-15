package app.bpartners.geojobs.endpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.GeometryFactory;

class EndpointConfJtsTest {
  @Test
  void object_mapper_serializes_jts_geometries_as_geojson() throws Exception {
    var point = new GeometryFactory().createPoint(new Coordinate(2.35, 48.85));

    var json = new EndpointConf().objectMapper().writeValueAsString(point);

    assertTrue(json.contains("\"type\":\"Point\""), json);
    assertTrue(json.contains("\"coordinates\""), json);
  }
}
