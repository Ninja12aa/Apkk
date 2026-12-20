package org.locationtech.spatial4j.io.jackson;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.spatial4j.context.jts.JtsSpatialContext;
import org.locationtech.spatial4j.context.jts.JtsSpatialContextFactory;
import org.locationtech.spatial4j.shape.Shape;

/* loaded from: classes3.dex */
public class GeometryDeserializer extends JsonDeserializer<Geometry> {
    static final JtsSpatialContext JTS;
    final ShapeDeserializer dser = new ShapeDeserializer(JTS);

    static {
        JtsSpatialContextFactory jtsSpatialContextFactory = new JtsSpatialContextFactory();
        jtsSpatialContextFactory.geo = false;
        jtsSpatialContextFactory.useJtsLineString = true;
        jtsSpatialContextFactory.useJtsMulti = true;
        jtsSpatialContextFactory.useJtsPoint = true;
        JTS = new JtsSpatialContext(jtsSpatialContextFactory);
    }

    public Geometry deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) {
        Shape deserialize = this.dser.deserialize(jsonParser, deserializationContext);
        if (deserialize != null) {
            return JTS.getShapeFactory().getGeometryFrom(deserialize);
        }
        return null;
    }
}
