package org.locationtech.spatial4j.io.jts;

import org.locationtech.jts.geom.CoordinateSequence;
import org.locationtech.jts.geom.CoordinateSequenceFilter;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.Point;
import org.locationtech.spatial4j.context.jts.JtsSpatialContext;
import org.locationtech.spatial4j.context.jts.JtsSpatialContextFactory;
import org.locationtech.spatial4j.distance.DistanceUtils;
import org.locationtech.spatial4j.exception.InvalidShapeException;
import org.locationtech.spatial4j.io.WKTReader;
import org.locationtech.spatial4j.shape.Shape;
import org.locationtech.spatial4j.shape.jts.JtsPoint;
import org.locationtech.spatial4j.shape.jts.JtsShapeFactory;

@Deprecated
/* loaded from: classes3.dex */
public class JtsWKTReaderShapeParser extends WKTReader {
    public JtsWKTReaderShapeParser(JtsSpatialContext jtsSpatialContext, JtsSpatialContextFactory jtsSpatialContextFactory) {
        super(jtsSpatialContext, jtsSpatialContextFactory);
    }

    private JtsShapeFactory getShapeFactory() {
        return (JtsShapeFactory) this.shapeFactory;
    }

    protected void checkCoordinates(Geometry geometry) {
        geometry.apply(new CoordinateSequenceFilter() { // from class: org.locationtech.spatial4j.io.jts.JtsWKTReaderShapeParser.1
            boolean changed = false;

            public void filter(CoordinateSequence coordinateSequence, int i10) {
                double x10 = coordinateSequence.getX(i10);
                double y10 = coordinateSequence.getY(i10);
                if (((WKTReader) JtsWKTReaderShapeParser.this).ctx.isGeo() && ((WKTReader) JtsWKTReaderShapeParser.this).ctx.isNormWrapLongitude()) {
                    double normLonDEG = DistanceUtils.normLonDEG(x10);
                    if (Double.compare(x10, normLonDEG) != 0) {
                        this.changed = true;
                        coordinateSequence.setOrdinate(i10, 0, normLonDEG);
                    }
                }
                ((WKTReader) JtsWKTReaderShapeParser.this).ctx.verifyX(x10);
                ((WKTReader) JtsWKTReaderShapeParser.this).ctx.verifyY(y10);
            }

            public boolean isDone() {
                return false;
            }

            public boolean isGeometryChanged() {
                return this.changed;
            }
        });
    }

    @Override // org.locationtech.spatial4j.io.WKTReader
    public Shape parseIfSupported(String str) {
        return parseIfSupported(str, new org.locationtech.jts.io.WKTReader(getShapeFactory().getGeometryFactory()));
    }

    protected Shape parseIfSupported(String str, org.locationtech.jts.io.WKTReader wKTReader) {
        try {
            Point read = wKTReader.read(str);
            checkCoordinates(read);
            if (!(read instanceof Point)) {
                return read.isRectangle() ? getShapeFactory().makeRectFromRectangularPoly(read) : getShapeFactory().makeShapeFromGeometry(read);
            }
            Point point = read;
            return getShapeFactory().useJtsPoint() ? new JtsPoint(point, (JtsSpatialContext) this.ctx) : getShapeFactory().pointXY(point.getX(), point.getY());
        } catch (InvalidShapeException e10) {
            throw e10;
        } catch (Exception e11) {
            throw new InvalidShapeException("error reading WKT: " + e11.toString(), e11);
        }
    }
}
