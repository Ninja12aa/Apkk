package com.facebook.appevents.ml;

import S1.a;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class Operator {
    public static final Operator INSTANCE = new Operator();

    private Operator() {
    }

    public static final void addmv(MTensor x6, MTensor b2) {
        if (a.b(Operator.class)) {
            return;
        }
        try {
            l.f(x6, "x");
            l.f(b2, "b");
            int shape = x6.getShape(0);
            int shape2 = x6.getShape(1);
            int shape3 = x6.getShape(2);
            float[] data = x6.getData();
            float[] data2 = b2.getData();
            for (int i5 = 0; i5 < shape; i5++) {
                for (int i6 = 0; i6 < shape2; i6++) {
                    for (int i7 = 0; i7 < shape3; i7++) {
                        int i8 = (i6 * shape3) + (i5 * shape2 * shape3) + i7;
                        data[i8] = data[i8] + data2[i7];
                    }
                }
            }
        } catch (Throwable th) {
            a.a(Operator.class, th);
        }
    }

    public static final MTensor concatenate(MTensor[] tensors) {
        if (a.b(Operator.class)) {
            return null;
        }
        try {
            l.f(tensors, "tensors");
            int shape = tensors[0].getShape(0);
            int i5 = 0;
            for (MTensor mTensor : tensors) {
                i5 += mTensor.getShape(1);
            }
            MTensor mTensor2 = new MTensor(new int[]{shape, i5});
            float[] data = mTensor2.getData();
            for (int i6 = 0; i6 < shape; i6++) {
                int i7 = i6 * i5;
                int length = tensors.length;
                for (int i8 = 0; i8 < length; i8++) {
                    float[] data2 = tensors[i8].getData();
                    int shape2 = tensors[i8].getShape(1);
                    System.arraycopy(data2, i6 * shape2, data, i7, shape2);
                    i7 += shape2;
                }
            }
            return mTensor2;
        } catch (Throwable th) {
            a.a(Operator.class, th);
            return null;
        }
    }

    public static final MTensor conv1D(MTensor x6, MTensor w3) {
        MTensor mTensor;
        MTensor mTensor2 = null;
        if (a.b(Operator.class)) {
            return null;
        }
        try {
            l.f(x6, "x");
            l.f(w3, "w");
            int i5 = 0;
            int shape = x6.getShape(0);
            int shape2 = x6.getShape(1);
            int shape3 = x6.getShape(2);
            int shape4 = w3.getShape(0);
            int i6 = (shape2 - shape4) + 1;
            int shape5 = w3.getShape(2);
            MTensor mTensor3 = new MTensor(new int[]{shape, i6, shape5});
            float[] data = x6.getData();
            float[] data2 = mTensor3.getData();
            float[] data3 = w3.getData();
            int i7 = 0;
            while (i7 < shape) {
                int i8 = i5;
                while (i8 < shape5) {
                    int i9 = i5;
                    while (i9 < i6) {
                        float f6 = 0.0f;
                        while (i5 < shape4) {
                            mTensor = mTensor2;
                            for (int i10 = 0; i10 < shape3; i10++) {
                                try {
                                    f6 = (data[((i5 + i9) * shape3) + (shape2 * shape3 * i7) + i10] * data3[(((i5 * shape3) + i10) * shape5) + i8]) + f6;
                                } catch (Throwable th) {
                                    th = th;
                                    a.a(Operator.class, th);
                                    return mTensor;
                                }
                            }
                            i5++;
                            mTensor2 = mTensor;
                        }
                        MTensor mTensor4 = mTensor2;
                        data2[(i9 * shape5) + (i6 * shape5 * i7) + i8] = f6;
                        i9++;
                        mTensor2 = mTensor4;
                        i5 = 0;
                    }
                    i8++;
                    i5 = 0;
                }
                i7++;
                i5 = 0;
            }
            return mTensor3;
        } catch (Throwable th2) {
            th = th2;
            mTensor = null;
        }
    }

    public static final MTensor dense(MTensor x6, MTensor w3, MTensor b2) {
        if (a.b(Operator.class)) {
            return null;
        }
        try {
            l.f(x6, "x");
            l.f(w3, "w");
            l.f(b2, "b");
            int shape = x6.getShape(0);
            int shape2 = b2.getShape(0);
            MTensor mul = mul(x6, w3);
            float[] data = b2.getData();
            float[] data2 = mul.getData();
            for (int i5 = 0; i5 < shape; i5++) {
                for (int i6 = 0; i6 < shape2; i6++) {
                    int i7 = (i5 * shape2) + i6;
                    data2[i7] = data2[i7] + data[i6];
                }
            }
            return mul;
        } catch (Throwable th) {
            a.a(Operator.class, th);
            return null;
        }
    }

    public static final MTensor embedding(String[] texts, int i5, MTensor w3) {
        if (a.b(Operator.class)) {
            return null;
        }
        try {
            l.f(texts, "texts");
            l.f(w3, "w");
            int length = texts.length;
            int shape = w3.getShape(1);
            MTensor mTensor = new MTensor(new int[]{length, i5, shape});
            float[] data = mTensor.getData();
            float[] data2 = w3.getData();
            for (int i6 = 0; i6 < length; i6++) {
                int[] vectorize = Utils.INSTANCE.vectorize(texts[i6], i5);
                for (int i7 = 0; i7 < i5; i7++) {
                    System.arraycopy(data2, vectorize[i7] * shape, data, (shape * i7) + (shape * i5 * i6), shape);
                }
            }
            return mTensor;
        } catch (Throwable th) {
            a.a(Operator.class, th);
            return null;
        }
    }

    public static final void flatten(MTensor x6, int i5) {
        if (a.b(Operator.class)) {
            return;
        }
        try {
            l.f(x6, "x");
            if (i5 >= x6.getShapeSize()) {
                return;
            }
            int shapeSize = x6.getShapeSize();
            int i6 = 1;
            for (int i7 = i5; i7 < shapeSize; i7++) {
                i6 *= x6.getShape(i7);
            }
            int[] iArr = new int[i5 + 1];
            for (int i8 = 0; i8 < i5; i8++) {
                iArr[i8] = x6.getShape(i8);
            }
            iArr[i5] = i6;
            x6.reshape(iArr);
        } catch (Throwable th) {
            a.a(Operator.class, th);
        }
    }

    public static final MTensor maxPool1D(MTensor x6, int i5) {
        MTensor mTensor;
        MTensor mTensor2 = null;
        if (a.b(Operator.class)) {
            return null;
        }
        try {
            l.f(x6, "x");
            int i6 = 0;
            int shape = x6.getShape(0);
            int shape2 = x6.getShape(1);
            int shape3 = x6.getShape(2);
            int i7 = (shape2 - i5) + 1;
            MTensor mTensor3 = new MTensor(new int[]{shape, i7, shape3});
            float[] data = x6.getData();
            float[] data2 = mTensor3.getData();
            int i8 = 0;
            while (i8 < shape) {
                int i9 = i6;
                while (i9 < shape3) {
                    int i10 = i6;
                    while (i10 < i7) {
                        int i11 = i10 * shape3;
                        int i12 = (i8 * i7 * shape3) + i11 + i9;
                        int i13 = (i8 * shape2 * shape3) + i11 + i9;
                        data2[i12] = Float.MIN_VALUE;
                        int i14 = i6;
                        while (i14 < i5) {
                            mTensor = mTensor2;
                            try {
                                data2[i12] = Math.max(data2[i12], data[(i14 * shape3) + i13]);
                                i14++;
                                mTensor2 = mTensor;
                            } catch (Throwable th) {
                                th = th;
                                a.a(Operator.class, th);
                                return mTensor;
                            }
                        }
                        i10++;
                        i6 = 0;
                    }
                    i9++;
                    i6 = 0;
                }
                i8++;
                i6 = 0;
            }
            return mTensor3;
        } catch (Throwable th2) {
            th = th2;
            mTensor = mTensor2;
        }
    }

    public static final MTensor mul(MTensor x6, MTensor w3) {
        if (a.b(Operator.class)) {
            return null;
        }
        try {
            l.f(x6, "x");
            l.f(w3, "w");
            int shape = x6.getShape(0);
            int shape2 = w3.getShape(0);
            int shape3 = w3.getShape(1);
            MTensor mTensor = new MTensor(new int[]{shape, shape3});
            float[] data = x6.getData();
            float[] data2 = w3.getData();
            float[] data3 = mTensor.getData();
            for (int i5 = 0; i5 < shape; i5++) {
                for (int i6 = 0; i6 < shape3; i6++) {
                    int i7 = (i5 * shape3) + i6;
                    data3[i7] = 0.0f;
                    for (int i8 = 0; i8 < shape2; i8++) {
                        data3[i7] = (data[(i5 * shape2) + i8] * data2[(i8 * shape3) + i6]) + data3[i7];
                    }
                }
            }
            return mTensor;
        } catch (Throwable th) {
            a.a(Operator.class, th);
            return null;
        }
    }

    public static final void relu(MTensor x6) {
        if (a.b(Operator.class)) {
            return;
        }
        try {
            l.f(x6, "x");
            float[] data = x6.getData();
            int length = data.length;
            for (int i5 = 0; i5 < length; i5++) {
                if (data[i5] < 0.0f) {
                    data[i5] = 0.0f;
                }
            }
        } catch (Throwable th) {
            a.a(Operator.class, th);
        }
    }

    public static final void softmax(MTensor x6) {
        if (a.b(Operator.class)) {
            return;
        }
        try {
            l.f(x6, "x");
            int shape = x6.getShape(0);
            int shape2 = x6.getShape(1);
            float[] data = x6.getData();
            for (int i5 = 0; i5 < shape; i5++) {
                int i6 = i5 * shape2;
                int i7 = i6 + shape2;
                float f6 = Float.MIN_VALUE;
                for (int i8 = i6; i8 < i7; i8++) {
                    float f7 = data[i8];
                    if (f7 > f6) {
                        f6 = f7;
                    }
                }
                float f8 = 0.0f;
                for (int i9 = i6; i9 < i7; i9++) {
                    float exp = (float) Math.exp(data[i9] - f6);
                    data[i9] = exp;
                    f8 += exp;
                }
                while (i6 < i7) {
                    data[i6] = data[i6] / f8;
                    i6++;
                }
            }
        } catch (Throwable th) {
            a.a(Operator.class, th);
        }
    }

    public static final MTensor transpose2D(MTensor x6) {
        if (a.b(Operator.class)) {
            return null;
        }
        try {
            l.f(x6, "x");
            int shape = x6.getShape(0);
            int shape2 = x6.getShape(1);
            MTensor mTensor = new MTensor(new int[]{shape2, shape});
            float[] data = x6.getData();
            float[] data2 = mTensor.getData();
            for (int i5 = 0; i5 < shape; i5++) {
                for (int i6 = 0; i6 < shape2; i6++) {
                    data2[(i6 * shape) + i5] = data[(i5 * shape2) + i6];
                }
            }
            return mTensor;
        } catch (Throwable th) {
            a.a(Operator.class, th);
            return null;
        }
    }

    public static final MTensor transpose3D(MTensor x6) {
        if (a.b(Operator.class)) {
            return null;
        }
        try {
            l.f(x6, "x");
            int shape = x6.getShape(0);
            int shape2 = x6.getShape(1);
            int shape3 = x6.getShape(2);
            MTensor mTensor = new MTensor(new int[]{shape3, shape2, shape});
            float[] data = x6.getData();
            float[] data2 = mTensor.getData();
            for (int i5 = 0; i5 < shape; i5++) {
                for (int i6 = 0; i6 < shape2; i6++) {
                    for (int i7 = 0; i7 < shape3; i7++) {
                        data2[(i6 * shape) + (i7 * shape * shape2) + i5] = data[(i6 * shape3) + (i5 * shape2 * shape3) + i7];
                    }
                }
            }
            return mTensor;
        } catch (Throwable th) {
            a.a(Operator.class, th);
            return null;
        }
    }
}
