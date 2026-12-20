package org.locationtech.spatial4j.io;

import java.io.DataInput;
import java.io.DataOutput;
import java.util.ArrayList;
import org.locationtech.spatial4j.context.SpatialContext;
import org.locationtech.spatial4j.context.SpatialContextFactory;
import org.locationtech.spatial4j.exception.InvalidShapeException;
import org.locationtech.spatial4j.shape.Circle;
import org.locationtech.spatial4j.shape.Point;
import org.locationtech.spatial4j.shape.Rectangle;
import org.locationtech.spatial4j.shape.Shape;
import org.locationtech.spatial4j.shape.ShapeCollection;

/* loaded from: classes3.dex */
public class BinaryCodec {
    protected static final byte TYPE_CIRCLE = 3;
    protected static final byte TYPE_COLL = 4;
    protected static final byte TYPE_GEOM = 5;
    protected static final byte TYPE_POINT = 1;
    protected static final byte TYPE_RECT = 2;
    protected final SpatialContext ctx;

    public BinaryCodec(SpatialContext spatialContext, SpatialContextFactory spatialContextFactory) {
        this.ctx = spatialContext;
    }

    public Circle readCircle(DataInput dataInput) {
        return this.ctx.makeCircle(readPoint(dataInput), readDim(dataInput));
    }

    public ShapeCollection readCollection(DataInput dataInput) {
        Shape readShapeByTypeIfSupported;
        byte readByte = dataInput.readByte();
        int readInt = dataInput.readInt();
        ArrayList arrayList = new ArrayList(readInt);
        for (int i10 = 0; i10 < readInt; i10++) {
            if (readByte == 0) {
                readShapeByTypeIfSupported = readShape(dataInput);
            } else {
                readShapeByTypeIfSupported = readShapeByTypeIfSupported(dataInput, readByte);
                if (readShapeByTypeIfSupported == null) {
                    throw new InvalidShapeException("Unsupported shape byte " + ((int) readByte));
                }
            }
            arrayList.add(readShapeByTypeIfSupported);
        }
        return this.ctx.makeCollection(arrayList);
    }

    protected double readDim(DataInput dataInput) {
        return dataInput.readDouble();
    }

    public Point readPoint(DataInput dataInput) {
        return this.ctx.makePoint(readDim(dataInput), readDim(dataInput));
    }

    public Rectangle readRect(DataInput dataInput) {
        return this.ctx.makeRectangle(readDim(dataInput), readDim(dataInput), readDim(dataInput), readDim(dataInput));
    }

    public Shape readShape(DataInput dataInput) {
        byte readByte = dataInput.readByte();
        Shape readShapeByTypeIfSupported = readShapeByTypeIfSupported(dataInput, readByte);
        if (readShapeByTypeIfSupported != null) {
            return readShapeByTypeIfSupported;
        }
        throw new IllegalArgumentException("Unsupported shape byte " + ((int) readByte));
    }

    protected Shape readShapeByTypeIfSupported(DataInput dataInput, byte b10) {
        if (b10 == 1) {
            return readPoint(dataInput);
        }
        if (b10 == 2) {
            return readRect(dataInput);
        }
        if (b10 == 3) {
            return readCircle(dataInput);
        }
        if (b10 != 4) {
            return null;
        }
        return readCollection(dataInput);
    }

    protected byte typeForShape(Shape shape) {
        if (shape instanceof Point) {
            return (byte) 1;
        }
        if (shape instanceof Rectangle) {
            return (byte) 2;
        }
        if (shape instanceof Circle) {
            return (byte) 3;
        }
        return shape instanceof ShapeCollection ? (byte) 4 : (byte) 0;
    }

    public void writeCircle(DataOutput dataOutput, Circle circle) {
        writePoint(dataOutput, circle.getCenter());
        writeDim(dataOutput, circle.getRadius());
    }

    public void writeCollection(DataOutput dataOutput, ShapeCollection shapeCollection) {
        dataOutput.writeByte(0);
        dataOutput.writeInt(shapeCollection.size());
        for (int i10 = 0; i10 < shapeCollection.size(); i10++) {
            writeShape(dataOutput, shapeCollection.get(i10));
        }
    }

    protected void writeDim(DataOutput dataOutput, double d10) {
        dataOutput.writeDouble(d10);
    }

    public void writePoint(DataOutput dataOutput, Point point) {
        writeDim(dataOutput, point.getX());
        writeDim(dataOutput, point.getY());
    }

    public void writeRect(DataOutput dataOutput, Rectangle rectangle) {
        writeDim(dataOutput, rectangle.getMinX());
        writeDim(dataOutput, rectangle.getMaxX());
        writeDim(dataOutput, rectangle.getMinY());
        writeDim(dataOutput, rectangle.getMaxY());
    }

    public void writeShape(DataOutput dataOutput, Shape shape) {
        if (writeShapeByTypeIfSupported(dataOutput, shape)) {
            return;
        }
        throw new IllegalArgumentException("Unsupported shape " + shape.getClass());
    }

    protected boolean writeShapeByTypeIfSupported(DataOutput dataOutput, Shape shape) {
        byte typeForShape = typeForShape(shape);
        dataOutput.writeByte(typeForShape);
        return writeShapeByTypeIfSupported(dataOutput, shape, typeForShape);
    }

    protected boolean writeShapeByTypeIfSupported(DataOutput dataOutput, Shape shape, byte b10) {
        if (b10 == 1) {
            writePoint(dataOutput, (Point) shape);
        } else if (b10 == 2) {
            writeRect(dataOutput, (Rectangle) shape);
        } else if (b10 == 3) {
            writeCircle(dataOutput, (Circle) shape);
        } else {
            if (b10 != 4) {
                return false;
            }
            writeCollection(dataOutput, (ShapeCollection) shape);
        }
        return true;
    }
}
