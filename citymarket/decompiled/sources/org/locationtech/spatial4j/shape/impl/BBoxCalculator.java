package org.locationtech.spatial4j.shape.impl;

import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import org.locationtech.spatial4j.context.SpatialContext;
import org.locationtech.spatial4j.shape.Rectangle;

/* loaded from: classes3.dex */
public class BBoxCalculator {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final SpatialContext ctx;
    private TreeMap<Double, Double> ranges;
    private double minY = Double.POSITIVE_INFINITY;
    private double maxY = Double.NEGATIVE_INFINITY;
    private double minX = Double.POSITIVE_INFINITY;
    private double maxX = Double.NEGATIVE_INFINITY;

    public BBoxCalculator(SpatialContext spatialContext) {
        this.ctx = spatialContext;
    }

    private void processRanges() {
        if (this.ranges.size() == 1) {
            Map.Entry<Double, Double> firstEntry = this.ranges.firstEntry();
            this.minX = firstEntry.getValue().doubleValue();
            this.maxX = firstEntry.getKey().doubleValue();
        } else {
            Map.Entry<Double, Double> lastEntry = this.ranges.lastEntry();
            double d10 = 360.0d;
            double d11 = 0.0d;
            for (Map.Entry<Double, Double> entry : this.ranges.entrySet()) {
                double doubleValue = entry.getKey().doubleValue() - lastEntry.getKey().doubleValue();
                if (doubleValue < 0.0d) {
                    doubleValue += 360.0d;
                }
                double doubleValue2 = entry.getValue().doubleValue() - lastEntry.getKey().doubleValue();
                if (doubleValue2 < 0.0d) {
                    doubleValue2 += 360.0d;
                }
                d10 -= doubleValue;
                if (doubleValue2 > d11) {
                    this.minX = entry.getValue().doubleValue();
                    this.maxX = lastEntry.getKey().doubleValue();
                    if (d10 <= doubleValue2) {
                        break;
                    } else {
                        d11 = doubleValue2;
                    }
                }
                lastEntry = entry;
            }
        }
        this.ranges = null;
    }

    private static boolean rangeContains(double d10, double d11, double d12) {
        return d10 <= d11 ? d12 >= d10 && d12 <= d11 : d12 >= d10 || d12 <= d11;
    }

    public boolean doesXWorldWrap() {
        return this.minX == -180.0d && this.maxX == 180.0d;
    }

    public void expandRange(double d10, double d11, double d12, double d13) {
        this.minY = Math.min(this.minY, d12);
        this.maxY = Math.max(this.maxY, d13);
        expandXRange(d10, d11);
    }

    public void expandXRange(double d10, double d11) {
        if (!this.ctx.isGeo()) {
            this.minX = Math.min(this.minX, d10);
            this.maxX = Math.max(this.maxX, d11);
            return;
        }
        if (doesXWorldWrap()) {
            return;
        }
        TreeMap<Double, Double> treeMap = this.ranges;
        if (treeMap == null) {
            TreeMap<Double, Double> treeMap2 = new TreeMap<>();
            this.ranges = treeMap2;
            treeMap2.put(Double.valueOf(d11), Double.valueOf(d10));
            return;
        }
        Iterator<Map.Entry<Double, Double>> it = treeMap.tailMap(Double.valueOf(d10), true).entrySet().iterator();
        if (!it.hasNext()) {
            it = this.ranges.entrySet().iterator();
        }
        Map.Entry<Double, Double> next = it.next();
        Double value = next.getValue();
        Double key = next.getKey();
        if (rangeContains(value.doubleValue(), key.doubleValue(), d11)) {
            if (!rangeContains(value.doubleValue(), key.doubleValue(), d10)) {
                it.remove();
                this.ranges.put(key, Double.valueOf(d10));
                return;
            } else {
                if (!(d10 == value.doubleValue() && d11 == key.doubleValue()) && rangeContains(d10, d11, value.doubleValue()) && rangeContains(d10, d11, key.doubleValue())) {
                    this.minX = -180.0d;
                    this.maxX = 180.0d;
                    this.ranges = null;
                    return;
                }
                return;
            }
        }
        Double valueOf = Double.valueOf(rangeContains(value.doubleValue(), key.doubleValue(), d10) ? value.doubleValue() : d10);
        Double valueOf2 = Double.valueOf(d11);
        while (true) {
            if (!rangeContains(valueOf.doubleValue(), valueOf2.doubleValue(), value.doubleValue())) {
                break;
            }
            it.remove();
            if (!rangeContains(d10, d11, key.doubleValue())) {
                valueOf2 = key;
                break;
            }
            if (!it.hasNext()) {
                if (this.ranges.isEmpty()) {
                    break;
                } else {
                    it = this.ranges.entrySet().iterator();
                }
            }
            Map.Entry<Double, Double> next2 = it.next();
            value = next2.getValue();
            key = next2.getKey();
        }
        this.ranges.put(valueOf2, valueOf);
    }

    public Rectangle getBoundary() {
        return this.ctx.makeRectangle(getMinX(), getMaxX(), getMinY(), getMaxY());
    }

    public double getMaxX() {
        if (this.ranges != null) {
            processRanges();
        }
        return this.maxX;
    }

    public double getMaxY() {
        return this.maxY;
    }

    public double getMinX() {
        if (this.ranges != null) {
            processRanges();
        }
        return this.minX;
    }

    public double getMinY() {
        return this.minY;
    }

    public void expandRange(Rectangle rectangle) {
        expandRange(rectangle.getMinX(), rectangle.getMaxX(), rectangle.getMinY(), rectangle.getMaxY());
    }
}
