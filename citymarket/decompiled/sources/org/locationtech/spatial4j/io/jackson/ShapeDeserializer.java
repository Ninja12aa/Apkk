package org.locationtech.spatial4j.io.jackson;

import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.google.maps.android.data.kml.KmlPolygon;
import org.locationtech.spatial4j.context.SpatialContext;
import org.locationtech.spatial4j.context.jts.JtsSpatialContext;
import org.locationtech.spatial4j.distance.DistanceUtils;
import org.locationtech.spatial4j.shape.Point;
import org.locationtech.spatial4j.shape.Shape;
import org.locationtech.spatial4j.shape.ShapeFactory;

/* loaded from: classes3.dex */
public class ShapeDeserializer extends JsonDeserializer<Shape> {
    public final SpatialContext ctx;

    public ShapeDeserializer() {
        this(JtsSpatialContext.GEO);
    }

    private void fillPoints(ShapeFactory.PointsBuilder pointsBuilder, ArrayNode arrayNode) {
        for (int i10 = 0; i10 < arrayNode.size(); i10++) {
            ArrayNode arrayNode2 = arrayNode.get(i10);
            double asDouble = arrayNode2.get(0).asDouble();
            double asDouble2 = arrayNode2.get(1).asDouble();
            if (arrayNode2.size() == 3) {
                pointsBuilder.pointXYZ(asDouble, asDouble2, arrayNode2.get(3).asDouble());
            } else {
                pointsBuilder.pointXY(asDouble, asDouble2);
            }
        }
    }

    private void fillPolygon(ShapeFactory.PolygonBuilder polygonBuilder, ArrayNode arrayNode) {
        int i10;
        ArrayNode arrayNode2 = arrayNode.get(0);
        for (int i11 = 0; i11 < arrayNode2.size(); i11++) {
            ArrayNode arrayNode3 = arrayNode2.get(i11);
            double asDouble = arrayNode3.get(0).asDouble();
            double asDouble2 = arrayNode3.get(1).asDouble();
            if (arrayNode3.size() == 3) {
                polygonBuilder.pointXYZ(asDouble, asDouble2, arrayNode3.get(2).asDouble());
            } else {
                polygonBuilder.pointXY(asDouble, asDouble2);
            }
        }
        for (int i12 = 1; i12 < arrayNode.size(); i12++) {
            ShapeFactory.PolygonBuilder.HoleBuilder hole = polygonBuilder.hole();
            ArrayNode arrayNode4 = arrayNode.get(i12);
            int i13 = 0;
            while (i13 < arrayNode4.size()) {
                ArrayNode arrayNode5 = arrayNode4.get(i13);
                double asDouble3 = arrayNode5.get(0).asDouble();
                double asDouble4 = arrayNode5.get(1).asDouble();
                if (arrayNode5.size() == 3) {
                    i10 = i13;
                    hole.pointXYZ(asDouble3, asDouble4, arrayNode5.get(2).asDouble());
                } else {
                    i10 = i13;
                    hole.pointXY(asDouble3, asDouble4);
                }
                i13 = i10 + 1;
            }
            hole.endHole();
        }
    }

    public Shape read(JsonParser jsonParser, ShapeFactory shapeFactory) {
        if (jsonParser.getCurrentToken().isStructStart()) {
            return read((ObjectNode) jsonParser.getCodec().readTree(jsonParser), shapeFactory);
        }
        throw new JsonParseException(jsonParser, "Expect the start of GeoJSON Geometry object");
    }

    public Point readPoint(ArrayNode arrayNode, ShapeFactory shapeFactory) {
        double asDouble = arrayNode.get(0).asDouble();
        double asDouble2 = arrayNode.get(1).asDouble();
        return arrayNode.size() == 3 ? shapeFactory.pointXYZ(asDouble, asDouble2, arrayNode.get(3).asDouble()) : shapeFactory.pointXY(asDouble, asDouble2);
    }

    public ShapeDeserializer(SpatialContext spatialContext) {
        this.ctx = spatialContext;
    }

    public Shape deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) {
        JsonToken currentToken = jsonParser.getCurrentToken();
        if (currentToken.isStructStart()) {
            return read(jsonParser, this.ctx.getShapeFactory());
        }
        if (!currentToken.isScalarValue()) {
            throw new JsonParseException(jsonParser, "can't read GeoJSON yet");
        }
        String asString = currentToken.asString();
        if (asString == null || asString.length() <= 0) {
            return null;
        }
        try {
            return this.ctx.getFormats().read(asString);
        } catch (Exception e10) {
            throw new JsonParseException(jsonParser, "error reading shape", e10);
        }
    }

    public Shape read(ObjectNode objectNode, ShapeFactory shapeFactory) {
        if (!objectNode.has("type")) {
            throw new IllegalArgumentException("Missing 'type'");
        }
        String asText = objectNode.get("type").asText();
        int i10 = 0;
        if (objectNode.has("geometries")) {
            if (!"GeometryCollection".equals(asText)) {
                throw new IllegalArgumentException("Geometries are only expected for GeometryCollections");
            }
            ShapeFactory.MultiShapeBuilder multiShape = shapeFactory.multiShape(Shape.class);
            ArrayNode arrayNode = objectNode.get("geometries");
            while (i10 < arrayNode.size()) {
                multiShape.add(read((ObjectNode) arrayNode.get(i10), shapeFactory));
                i10++;
            }
            return multiShape.build();
        }
        ObjectNode objectNode2 = objectNode.get("properties");
        ArrayNode arrayNode2 = (ArrayNode) objectNode.get("coordinates");
        if ("Point".equals(asText)) {
            if (objectNode2 == null) {
                return readPoint(arrayNode2, shapeFactory);
            }
            throw new IllegalArgumentException("we don't support props on points...");
        }
        if ("MultiPoint".equals(asText)) {
            if (objectNode2 != null) {
                throw new IllegalArgumentException("we don't support props on points...");
            }
            ShapeFactory.MultiPointBuilder multiPoint = shapeFactory.multiPoint();
            fillPoints(multiPoint, arrayNode2);
            return multiPoint.build();
        }
        boolean equals = "MultiLineString".equals(asText);
        double d10 = 0.0d;
        if (equals || "LineString".equals(asText)) {
            if (objectNode.has("buffer")) {
                d10 = objectNode.get("buffer").asDouble();
                if (objectNode2 != null && "km".equals(objectNode2.get("buffer_units").asText())) {
                    d10 = DistanceUtils.dist2Degrees(d10, 6371.0087714d);
                }
            }
            if (!equals) {
                ShapeFactory.LineStringBuilder lineString = shapeFactory.lineString();
                fillPoints(lineString, arrayNode2);
                lineString.buffer(d10);
                return lineString.build();
            }
            ShapeFactory.MultiLineStringBuilder multiLineString = shapeFactory.multiLineString();
            while (i10 < arrayNode2.size()) {
                ShapeFactory.LineStringBuilder lineString2 = multiLineString.lineString();
                fillPoints(lineString2, (ArrayNode) arrayNode2.get(i10));
                lineString2.buffer(d10);
                multiLineString.add(lineString2);
                i10++;
            }
            return multiLineString.build();
        }
        if (KmlPolygon.GEOMETRY_TYPE.equals(asText)) {
            ShapeFactory.PolygonBuilder polygon = shapeFactory.polygon();
            fillPolygon(polygon, arrayNode2);
            return polygon.buildOrRect();
        }
        if ("MultiPolygon".equals(asText)) {
            ShapeFactory.MultiPolygonBuilder multiPolygon = shapeFactory.multiPolygon();
            while (i10 < arrayNode2.size()) {
                ShapeFactory.PolygonBuilder polygon2 = multiPolygon.polygon();
                fillPolygon(polygon2, (ArrayNode) arrayNode2.get(i10));
                multiPolygon.add(polygon2);
                i10++;
            }
            return multiPolygon.build();
        }
        if (!"Circle".equals(asText)) {
            throw new IllegalArgumentException("Unsupported type: " + asText);
        }
        if (objectNode.has("radius")) {
            d10 = objectNode.get("radius").asDouble();
            if (objectNode2 != null && "km".equals(objectNode2.get("radius_units").asText())) {
                d10 = DistanceUtils.dist2Degrees(d10, 6371.0087714d);
            }
        }
        return shapeFactory.circle(readPoint(arrayNode2, shapeFactory), d10);
    }
}
