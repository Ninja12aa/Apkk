package org.locationtech.spatial4j.io;

import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.text.ParseException;
import java.util.ArrayList;
import org.locationtech.spatial4j.context.SpatialContext;
import org.locationtech.spatial4j.context.SpatialContextFactory;
import org.locationtech.spatial4j.distance.DistanceUtils;
import org.locationtech.spatial4j.shape.Circle;
import org.locationtech.spatial4j.shape.Point;
import org.locationtech.spatial4j.shape.Shape;
import org.locationtech.spatial4j.shape.ShapeFactory;
import org.noggit.JSONParser;

/* loaded from: classes3.dex */
public class GeoJSONReader implements ShapeReader {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    protected static final String BUFFER = "buffer";
    protected static final String BUFFER_UNITS = "buffer_units";
    protected final SpatialContext ctx;
    protected final ShapeFactory shapeFactory;

    public GeoJSONReader(SpatialContext spatialContext, SpatialContextFactory spatialContextFactory) {
        this.ctx = spatialContext;
        this.shapeFactory = spatialContext.getShapeFactory();
    }

    @Override // org.locationtech.spatial4j.io.ShapeIO
    public String getFormatName() {
        return ShapeIO.GeoJSON;
    }

    @Override // org.locationtech.spatial4j.io.ShapeReader
    public final Shape read(Reader reader) {
        return readShape(new JSONParser(reader));
    }

    protected Circle readCircle(JSONParser jSONParser) {
        OnePointsBuilder onePointsBuilder = new OnePointsBuilder(this.shapeFactory);
        readCoordXYZ(jSONParser, onePointsBuilder);
        return this.shapeFactory.circle(onePointsBuilder.getPoint(), readDistance("radius", "radius_units", jSONParser));
    }

    protected void readCoordListXYZ(JSONParser jSONParser, ShapeFactory.PointsBuilder pointsBuilder) {
        while (true) {
            int nextEvent = jSONParser.nextEvent();
            if (nextEvent == 11) {
                return;
            }
            if (nextEvent != 9) {
                if (nextEvent == 10) {
                    return;
                }
                throw new ParseException("Unexpected " + JSONParser.getEventString(nextEvent), (int) jSONParser.getPosition());
            }
            readCoordXYZ(jSONParser, pointsBuilder);
        }
    }

    protected void readCoordXYZ(JSONParser jSONParser, ShapeFactory.PointsBuilder pointsBuilder) {
        int nextEvent = jSONParser.nextEvent();
        double d10 = Double.NaN;
        double d11 = Double.NaN;
        double d12 = Double.NaN;
        int i10 = 0;
        while (nextEvent != 11) {
            if (nextEvent != 2 && nextEvent != 3 && nextEvent != 4) {
                if (nextEvent != 10) {
                    throw new ParseException("Unexpected " + JSONParser.getEventString(nextEvent), (int) jSONParser.getPosition());
                }
                double normX = this.shapeFactory.normX(d10);
                ShapeFactory shapeFactory = this.shapeFactory;
                if (i10 <= 2) {
                    pointsBuilder.pointXY(normX, shapeFactory.normY(d11));
                    return;
                } else {
                    pointsBuilder.pointXYZ(normX, shapeFactory.normY(d11), this.shapeFactory.normZ(d12));
                    return;
                }
            }
            double d13 = jSONParser.getDouble();
            if (i10 == 0) {
                d10 = d13;
            } else if (i10 == 1) {
                d11 = d13;
            } else if (i10 == 2) {
                d12 = d13;
            }
            i10++;
            nextEvent = jSONParser.nextEvent();
        }
    }

    protected double readDistance(String str, String str2, JSONParser jSONParser) {
        int lastEvent = jSONParser.lastEvent();
        double d10 = 0.0d;
        String str3 = null;
        while (lastEvent != 8 && lastEvent != 11) {
            lastEvent = jSONParser.nextEvent();
            if (jSONParser.wasKey()) {
                str3 = jSONParser.getString();
            } else if (lastEvent == 3 || lastEvent == 2) {
                if (str.equals(str3)) {
                    d10 = jSONParser.getDouble();
                }
            } else if (lastEvent == 1 && str2.equals(str3) && "km".equals(jSONParser.getString())) {
                d10 = DistanceUtils.dist2Degrees(d10, 6371.0087714d);
            }
        }
        return this.shapeFactory.normDist(d10);
    }

    @Override // org.locationtech.spatial4j.io.ShapeReader
    public Shape readIfSupported(Object obj) {
        String trim = obj.toString().trim();
        if (trim.startsWith("{") && trim.endsWith("}")) {
            try {
                return read((Reader) new StringReader(trim));
            } catch (IOException | ParseException unused) {
            }
        }
        return null;
    }

    protected Shape readLineString(JSONParser jSONParser) {
        ShapeFactory.LineStringBuilder lineString = this.shapeFactory.lineString();
        readCoordListXYZ(jSONParser, lineString);
        lineString.buffer(readDistance(BUFFER, BUFFER_UNITS, jSONParser));
        Shape build = lineString.build();
        readUntilEvent(jSONParser, 8);
        return build;
    }

    protected Shape readMultiLineString(JSONParser jSONParser) {
        int nextEvent;
        ShapeFactory.MultiLineStringBuilder multiLineString = this.shapeFactory.multiLineString();
        while (true) {
            nextEvent = jSONParser.nextEvent();
            if (nextEvent != 9) {
                break;
            }
            ShapeFactory.LineStringBuilder lineString = multiLineString.lineString();
            readCoordListXYZ(jSONParser, lineString);
            multiLineString.add(lineString);
        }
        if (nextEvent == 10) {
            return multiLineString.build();
        }
        throw new ParseException("Unexpected " + JSONParser.getEventString(nextEvent), (int) jSONParser.getPosition());
    }

    protected Shape readMultiPoint(JSONParser jSONParser) {
        ShapeFactory.MultiPointBuilder multiPoint = this.shapeFactory.multiPoint();
        readCoordListXYZ(jSONParser, multiPoint);
        return multiPoint.build();
    }

    protected Shape readMultiPolygon(JSONParser jSONParser) {
        int nextEvent;
        ShapeFactory.MultiPolygonBuilder multiPolygon = this.shapeFactory.multiPolygon();
        while (true) {
            nextEvent = jSONParser.nextEvent();
            if (nextEvent != 9) {
                break;
            }
            multiPolygon.add(readPolygon(jSONParser, multiPolygon.polygon()));
        }
        if (nextEvent == 10) {
            return multiPolygon.build();
        }
        throw new ParseException("Unexpected " + JSONParser.getEventString(nextEvent), (int) jSONParser.getPosition());
    }

    protected Shape readPoint(JSONParser jSONParser) {
        OnePointsBuilder onePointsBuilder = new OnePointsBuilder(this.shapeFactory);
        readCoordXYZ(jSONParser, onePointsBuilder);
        Point point = onePointsBuilder.getPoint();
        readUntilEvent(jSONParser, 8);
        return point;
    }

    protected ShapeFactory.PolygonBuilder readPolygon(JSONParser jSONParser, ShapeFactory.PolygonBuilder polygonBuilder) {
        int nextEvent = jSONParser.nextEvent();
        boolean z10 = true;
        while (nextEvent == 9) {
            if (z10) {
                readCoordListXYZ(jSONParser, polygonBuilder);
                z10 = false;
            } else {
                ShapeFactory.PolygonBuilder.HoleBuilder hole = polygonBuilder.hole();
                readCoordListXYZ(jSONParser, hole);
                hole.endHole();
            }
            nextEvent = jSONParser.nextEvent();
        }
        if (nextEvent == 10) {
            return polygonBuilder;
        }
        throw new ParseException("Unexpected " + JSONParser.getEventString(nextEvent), (int) jSONParser.getPosition());
    }

    protected Shape readShape(JSONParser jSONParser) {
        int nextEvent = jSONParser.nextEvent();
        String str = null;
        String str2 = null;
        while (nextEvent != 11) {
            switch (nextEvent) {
                case 1:
                    if (jSONParser.wasKey()) {
                        str = jSONParser.getString();
                        break;
                    } else {
                        if (!"type".equals(str)) {
                            throw new ParseException("Unexpected String Value for key: " + str, (int) jSONParser.getPosition());
                        }
                        str2 = jSONParser.getString();
                        break;
                    }
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 10:
                    break;
                case 9:
                    if ("coordinates".equals(str)) {
                        Shape readShapeFromCoordinates = readShapeFromCoordinates(str2, jSONParser);
                        readUntilEvent(jSONParser, 8);
                        return readShapeFromCoordinates;
                    }
                    if (!"geometries".equals(str)) {
                        throw new ParseException("Unknown type: " + str2, (int) jSONParser.getPosition());
                    }
                    ArrayList arrayList = new ArrayList();
                    while (true) {
                        int nextEvent2 = jSONParser.nextEvent();
                        if (nextEvent2 != 11) {
                            if (nextEvent2 == 7) {
                                Shape readShape = readShape(jSONParser);
                                if (readShape != null) {
                                    arrayList.add(readShape);
                                }
                            } else if (nextEvent2 == 8) {
                            }
                        }
                    }
                    if (arrayList.isEmpty()) {
                        throw new ParseException("Shape Collection with no geometries!", (int) jSONParser.getPosition());
                    }
                    return this.ctx.makeCollection(arrayList);
                default:
                    throw new ParseException("Unexpected " + JSONParser.getEventString(nextEvent), (int) jSONParser.getPosition());
            }
            nextEvent = jSONParser.nextEvent();
        }
        throw new RuntimeException("unable to parse shape");
    }

    protected Shape readShapeFromCoordinates(String str, JSONParser jSONParser) {
        str.hashCode();
        switch (str) {
            case "MultiPolygon":
                return readMultiPolygon(jSONParser);
            case "MultiPoint":
                return readMultiPoint(jSONParser);
            case "MultiLineString":
                return readMultiLineString(jSONParser);
            case "Point":
                return readPoint(jSONParser);
            case "Polygon":
                return readPolygon(jSONParser, this.shapeFactory.polygon()).buildOrRect();
            case "LineString":
                return readLineString(jSONParser);
            case "Circle":
                return readCircle(jSONParser);
            default:
                throw new ParseException("Unable to make shape type: " + str, (int) jSONParser.getPosition());
        }
    }

    protected void readUntilEvent(JSONParser jSONParser, int i10) {
        int lastEvent = jSONParser.lastEvent();
        while (lastEvent != i10 && lastEvent != 11) {
            lastEvent = jSONParser.nextEvent();
        }
    }

    @Override // org.locationtech.spatial4j.io.ShapeReader
    public Shape read(Object obj) {
        return read((Reader) new StringReader(obj.toString().trim()));
    }
}
