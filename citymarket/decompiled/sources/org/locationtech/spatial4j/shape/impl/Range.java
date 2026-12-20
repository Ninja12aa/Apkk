package org.locationtech.spatial4j.shape.impl;

import org.locationtech.spatial4j.context.SpatialContext;
import org.locationtech.spatial4j.shape.Rectangle;

@Deprecated
/* loaded from: classes3.dex */
public class Range {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    protected final double max;
    protected final double min;

    @Deprecated
    public static class LongitudeRange extends Range {
        public static final LongitudeRange WORLD_180E180W = new LongitudeRange(-180.0d, 180.0d);

        public LongitudeRange(double d10, double d11) {
            super(d10, d11);
        }

        private static double diff(double d10, double d11) {
            double d12 = d10 - d11;
            return d12 <= 180.0d ? d12 >= -180.0d ? d12 : d12 + 360.0d : d12 - 360.0d;
        }

        public double compareTo(LongitudeRange longitudeRange) {
            return diff(getCenter(), longitudeRange.getCenter());
        }

        @Override // org.locationtech.spatial4j.shape.impl.Range
        public boolean contains(double d10) {
            return !crossesDateline() ? super.contains(d10) : d10 >= this.min || d10 <= this.max;
        }

        public boolean crossesDateline() {
            return this.min > this.max;
        }

        public LongitudeRange expandTo(LongitudeRange longitudeRange) {
            LongitudeRange longitudeRange2;
            if (compareTo(longitudeRange) <= 0.0d) {
                longitudeRange2 = this;
            } else {
                longitudeRange2 = longitudeRange;
                longitudeRange = this;
            }
            LongitudeRange longitudeRange3 = longitudeRange.contains(longitudeRange2.min) ? longitudeRange : longitudeRange2;
            LongitudeRange longitudeRange4 = longitudeRange2.contains(longitudeRange.max) ? longitudeRange2 : longitudeRange;
            return longitudeRange3 == longitudeRange4 ? longitudeRange3 : (longitudeRange3 == longitudeRange && longitudeRange4 == longitudeRange2) ? WORLD_180E180W : new LongitudeRange(longitudeRange3.min, longitudeRange4.max);
        }

        @Override // org.locationtech.spatial4j.shape.impl.Range
        public double getCenter() {
            double center = super.getCenter();
            return center > 180.0d ? center - 360.0d : center;
        }

        @Override // org.locationtech.spatial4j.shape.impl.Range
        public double getWidth() {
            double width = super.getWidth();
            return width < 0.0d ? width + 360.0d : width;
        }

        public LongitudeRange(Rectangle rectangle) {
            super(rectangle.getMinX(), rectangle.getMaxX());
        }

        @Override // org.locationtech.spatial4j.shape.impl.Range
        public Range expandTo(Range range) {
            return expandTo((LongitudeRange) range);
        }
    }

    public Range(double d10, double d11) {
        this.min = d10;
        this.max = d11;
    }

    public static Range xRange(Rectangle rectangle, SpatialContext spatialContext) {
        return spatialContext.isGeo() ? new LongitudeRange(rectangle.getMinX(), rectangle.getMaxX()) : new Range(rectangle.getMinX(), rectangle.getMaxX());
    }

    public static Range yRange(Rectangle rectangle, SpatialContext spatialContext) {
        return new Range(rectangle.getMinY(), rectangle.getMaxY());
    }

    public boolean contains(double d10) {
        return d10 >= this.min && d10 <= this.max;
    }

    public double deltaLen(Range range) {
        return Math.min(this.max, range.max) - Math.max(this.min, range.min);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Range range = (Range) obj;
        return Double.compare(range.max, this.max) == 0 && Double.compare(range.min, this.min) == 0;
    }

    public Range expandTo(Range range) {
        return new Range(Math.min(this.min, range.min), Math.max(this.max, range.max));
    }

    public double getCenter() {
        return this.min + (getWidth() / 2.0d);
    }

    public double getMax() {
        return this.max;
    }

    public double getMin() {
        return this.min;
    }

    public double getWidth() {
        return this.max - this.min;
    }

    public int hashCode() {
        double d10 = this.min;
        long doubleToLongBits = d10 != 0.0d ? Double.doubleToLongBits(d10) : 0L;
        int i10 = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
        double d11 = this.max;
        long doubleToLongBits2 = d11 != 0.0d ? Double.doubleToLongBits(d11) : 0L;
        return (i10 * 31) + ((int) (doubleToLongBits2 ^ (doubleToLongBits2 >>> 32)));
    }

    public String toString() {
        return "Range{" + this.min + " TO " + this.max + '}';
    }
}
