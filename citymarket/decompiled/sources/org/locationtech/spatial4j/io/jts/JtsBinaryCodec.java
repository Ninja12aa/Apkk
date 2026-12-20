package org.locationtech.spatial4j.io.jts;

import java.io.DataInput;
import java.io.DataOutput;
import org.locationtech.jts.geom.PrecisionModel;
import org.locationtech.jts.io.InStream;
import org.locationtech.jts.io.OutStream;
import org.locationtech.jts.io.ParseException;
import org.locationtech.jts.io.WKBReader;
import org.locationtech.jts.io.WKBWriter;
import org.locationtech.spatial4j.context.jts.JtsSpatialContext;
import org.locationtech.spatial4j.context.jts.JtsSpatialContextFactory;
import org.locationtech.spatial4j.exception.InvalidShapeException;
import org.locationtech.spatial4j.io.BinaryCodec;
import org.locationtech.spatial4j.shape.Shape;

/* loaded from: classes3.dex */
public class JtsBinaryCodec extends BinaryCodec {
    protected final boolean useFloat;

    public JtsBinaryCodec(JtsSpatialContext jtsSpatialContext, JtsSpatialContextFactory jtsSpatialContextFactory) {
        super(jtsSpatialContext, jtsSpatialContextFactory);
        this.useFloat = jtsSpatialContextFactory.precisionModel.getType() == PrecisionModel.FLOATING_SINGLE;
    }

    @Override // org.locationtech.spatial4j.io.BinaryCodec
    protected double readDim(DataInput dataInput) {
        return this.useFloat ? dataInput.readFloat() : super.readDim(dataInput);
    }

    public Shape readJtsGeom(final DataInput dataInput) {
        JtsSpatialContext jtsSpatialContext = (JtsSpatialContext) this.ctx;
        try {
            return jtsSpatialContext.makeShape(new WKBReader(jtsSpatialContext.getGeometryFactory()).read(new InStream() { // from class: org.locationtech.spatial4j.io.jts.JtsBinaryCodec.1
                boolean first = true;

                public void read(byte[] bArr) {
                    if (!this.first) {
                        dataInput.readFully(bArr);
                        return;
                    }
                    if (bArr.length == 1) {
                        bArr[0] = 0;
                        this.first = false;
                    } else {
                        throw new IllegalStateException("Expected initial read of one byte, not: " + bArr.length);
                    }
                }
            }), false, false);
        } catch (ParseException e10) {
            throw new InvalidShapeException("error reading WKT", e10);
        }
    }

    @Override // org.locationtech.spatial4j.io.BinaryCodec
    protected Shape readShapeByTypeIfSupported(DataInput dataInput, byte b10) {
        return b10 != 5 ? super.readShapeByTypeIfSupported(dataInput, b10) : readJtsGeom(dataInput);
    }

    @Override // org.locationtech.spatial4j.io.BinaryCodec
    protected byte typeForShape(Shape shape) {
        byte typeForShape = super.typeForShape(shape);
        if (typeForShape == 0) {
            return (byte) 5;
        }
        return typeForShape;
    }

    @Override // org.locationtech.spatial4j.io.BinaryCodec
    protected void writeDim(DataOutput dataOutput, double d10) {
        if (this.useFloat) {
            dataOutput.writeFloat((float) d10);
        } else {
            super.writeDim(dataOutput, d10);
        }
    }

    public void writeJtsGeom(final DataOutput dataOutput, Shape shape) {
        new WKBWriter().write(((JtsSpatialContext) this.ctx).getGeometryFrom(shape), new OutStream() { // from class: org.locationtech.spatial4j.io.jts.JtsBinaryCodec.2
            boolean first = true;

            public void write(byte[] bArr, int i10) {
                if (!this.first) {
                    dataOutput.write(bArr, 0, i10);
                    return;
                }
                this.first = false;
                if (i10 != 1 || bArr[0] != 0) {
                    throw new IllegalStateException("Unexpected WKB byte order mark");
                }
            }
        });
    }

    @Override // org.locationtech.spatial4j.io.BinaryCodec
    protected boolean writeShapeByTypeIfSupported(DataOutput dataOutput, Shape shape, byte b10) {
        if (b10 != 5) {
            return super.writeShapeByTypeIfSupported(dataOutput, shape, b10);
        }
        writeJtsGeom(dataOutput, shape);
        return true;
    }
}
