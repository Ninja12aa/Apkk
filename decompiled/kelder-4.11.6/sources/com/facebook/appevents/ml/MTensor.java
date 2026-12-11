package com.facebook.appevents.ml;

import X4.c;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class MTensor {
    public static final Companion Companion = new Companion(null);
    private int capacity;
    private float[] data;
    private int[] shape;

    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int getCapacity(int[] iArr) {
            int i5;
            if (iArr.length == 0) {
                throw new UnsupportedOperationException("Empty array can't be reduced.");
            }
            int i6 = iArr[0];
            c cVar = new c(1, iArr.length - 1, 1);
            int i7 = cVar.f4044U;
            int i8 = cVar.f4043T;
            boolean z2 = i7 <= 0 ? 1 >= i8 : 1 <= i8;
            int i9 = z2 ? 1 : i8;
            while (z2) {
                if (i9 != i8) {
                    i5 = i9 + i7;
                } else {
                    if (!z2) {
                        throw new NoSuchElementException();
                    }
                    z2 = false;
                    i5 = i9;
                }
                i6 *= iArr[i9];
                i9 = i5;
            }
            return i6;
        }

        private Companion() {
        }
    }

    public MTensor(int[] shape) {
        l.f(shape, "shape");
        this.shape = shape;
        int capacity = Companion.getCapacity(shape);
        this.capacity = capacity;
        this.data = new float[capacity];
    }

    public final float[] getData() {
        return this.data;
    }

    public final int getShape(int i5) {
        return this.shape[i5];
    }

    public final int getShapeSize() {
        return this.shape.length;
    }

    public final void reshape(int[] shape) {
        l.f(shape, "shape");
        this.shape = shape;
        int capacity = Companion.getCapacity(shape);
        float[] fArr = new float[capacity];
        System.arraycopy(this.data, 0, fArr, 0, Math.min(this.capacity, capacity));
        this.data = fArr;
        this.capacity = capacity;
    }
}
