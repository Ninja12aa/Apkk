package V4;

import android.R;
import android.content.Context;
import android.graphics.Matrix;
import android.os.Build;
import android.util.LongSparseArray;
import android.util.TypedValue;
import android.view.InputDevice;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.HashMap;
import java.util.PriorityQueue;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: V4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0627a {

    /* renamed from: f, reason: collision with root package name */
    public static final Matrix f4693f = new Matrix();

    /* renamed from: a, reason: collision with root package name */
    public final io.flutter.embedding.engine.renderer.l f4694a;

    /* renamed from: b, reason: collision with root package name */
    public final V0.a f4695b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f4696c;

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f4697d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    public int f4698e;

    public C0627a(io.flutter.embedding.engine.renderer.l lVar, boolean z3) {
        this.f4694a = lVar;
        if (V0.a.f4555Q == null) {
            V0.a.f4555Q = new V0.a(2);
        }
        this.f4695b = V0.a.f4555Q;
        this.f4696c = z3;
    }

    public static int b(int i6) {
        if (i6 != 0) {
            if (i6 != 1) {
                if (i6 == 5) {
                    return 4;
                }
                if (i6 != 6) {
                    if (i6 == 2) {
                        return 5;
                    }
                    if (i6 != 7) {
                        if (i6 == 3) {
                            return 0;
                        }
                        if (i6 != 8) {
                            return -1;
                        }
                    }
                    return 3;
                }
            }
            return 6;
        }
        return 4;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x00a6, code lost:
    
        if (r11 == (-1)) goto L4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(MotionEvent motionEvent, int i6, int i7, int i8, Matrix matrix, ByteBuffer byteBuffer, Context context) {
        int i9;
        int i10;
        long j;
        long j6;
        int i11;
        float[] fArr;
        boolean z3;
        long j7;
        int i12;
        double d6;
        double d7;
        MotionEvent motionEvent2;
        double d8;
        double d9;
        double d10;
        C0627a c0627a;
        float c6;
        float c7;
        InputDevice.MotionRange motionRange;
        if (i7 != -1) {
            int i13 = 3;
            int pointerId = (motionEvent.getPointerId(i6) << 3) | (motionEvent.getToolType(i6) & 7);
            int toolType = motionEvent.getToolType(i6);
            if (toolType != 1) {
                if (toolType != 2) {
                    if (toolType != 3) {
                        if (toolType != 4) {
                            i13 = 5;
                        }
                    } else {
                        i13 = 1;
                    }
                } else {
                    i13 = 2;
                }
            } else {
                i13 = 0;
            }
            float[] fArr2 = {motionEvent.getX(i6), motionEvent.getY(i6)};
            matrix.mapPoints(fArr2);
            HashMap hashMap = this.f4697d;
            if (i13 == 1) {
                i9 = 0;
                j = 0;
                j6 = motionEvent.getButtonState() & 31;
                if (j6 == 0) {
                    i10 = 1;
                    if (motionEvent.getSource() == 8194 && i7 == 4) {
                        hashMap.put(Integer.valueOf(pointerId), fArr2);
                    }
                } else {
                    i10 = 1;
                }
            } else {
                i9 = 0;
                i10 = 1;
                j = 0;
                j6 = i13 == 2 ? (motionEvent.getButtonState() >> 4) & 15 : 0L;
            }
            boolean containsKey = hashMap.containsKey(Integer.valueOf(pointerId));
            if (containsKey) {
                if (i7 == 4) {
                    i11 = 7;
                } else if (i7 == 5) {
                    i11 = 8;
                } else if (i7 != 6 && i7 != 0) {
                    i11 = -1;
                } else {
                    i11 = 9;
                }
            } else {
                i11 = -1;
            }
            if (this.f4696c) {
                V0.a aVar = this.f4695b;
                aVar.getClass();
                z3 = containsKey;
                j7 = J.f4684b.incrementAndGet();
                fArr = fArr2;
                ((LongSparseArray) aVar.f4558L).put(j7, MotionEvent.obtain(motionEvent));
                ((PriorityQueue) aVar.f4559M).add(Long.valueOf(j7));
            } else {
                fArr = fArr2;
                z3 = containsKey;
                j7 = j;
            }
            if (motionEvent.getActionMasked() == 8) {
                i12 = i10;
            } else {
                i12 = i9;
            }
            long eventTime = motionEvent.getEventTime() * 1000;
            byteBuffer.putLong(j7);
            byteBuffer.putLong(eventTime);
            if (z3) {
                byteBuffer.putLong(i11);
                byteBuffer.putLong(4L);
            } else {
                byteBuffer.putLong(i7);
                byteBuffer.putLong(i13);
            }
            byteBuffer.putLong(i12);
            byteBuffer.putLong(pointerId);
            byteBuffer.putLong(j);
            if (z3) {
                float[] fArr3 = (float[]) hashMap.get(Integer.valueOf(pointerId));
                byteBuffer.putDouble(fArr3[i9]);
                byteBuffer.putDouble(fArr3[i10]);
            } else {
                byteBuffer.putDouble(fArr[i9]);
                byteBuffer.putDouble(fArr[i10]);
            }
            byteBuffer.putDouble(0.0d);
            byteBuffer.putDouble(0.0d);
            byteBuffer.putLong(j6);
            byteBuffer.putLong(0L);
            byteBuffer.putLong(0L);
            byteBuffer.putDouble(motionEvent.getPressure(i6));
            if (motionEvent.getDevice() != null && (motionRange = motionEvent.getDevice().getMotionRange(2)) != null) {
                d6 = motionRange.getMin();
                d7 = motionRange.getMax();
            } else {
                d6 = 0.0d;
                d7 = 1.0d;
            }
            byteBuffer.putDouble(d6);
            byteBuffer.putDouble(d7);
            if (i13 == 2) {
                motionEvent2 = motionEvent;
                byteBuffer.putDouble(motionEvent2.getAxisValue(24, i6));
                byteBuffer.putDouble(0.0d);
            } else {
                motionEvent2 = motionEvent;
                byteBuffer.putDouble(0.0d);
                byteBuffer.putDouble(0.0d);
            }
            byteBuffer.putDouble(motionEvent.getSize(i6));
            byteBuffer.putDouble(motionEvent.getToolMajor(i6));
            byteBuffer.putDouble(motionEvent.getToolMinor(i6));
            byteBuffer.putDouble(0.0d);
            byteBuffer.putDouble(0.0d);
            byteBuffer.putDouble(motionEvent2.getAxisValue(8, i6));
            if (i13 == 2) {
                byteBuffer.putDouble(motionEvent2.getAxisValue(25, i6));
            } else {
                byteBuffer.putDouble(0.0d);
            }
            byteBuffer.putLong(i8);
            if (i12 == i10) {
                if (context != null) {
                    int i14 = Build.VERSION.SDK_INT;
                    if (i14 >= 26) {
                        c6 = ViewConfiguration.get(context).getScaledHorizontalScrollFactor();
                        c0627a = this;
                    } else {
                        c0627a = this;
                        c6 = c0627a.c(context);
                    }
                    d9 = c6;
                    if (i14 >= 26) {
                        c7 = ViewConfiguration.get(context).getScaledVerticalScrollFactor();
                    } else {
                        c7 = c0627a.c(context);
                    }
                    d10 = c7;
                } else {
                    d9 = 48.0d;
                    d10 = 48.0d;
                }
                byteBuffer.putDouble(d9 * (-motionEvent2.getAxisValue(10, i6)));
                byteBuffer.putDouble(d10 * (-motionEvent2.getAxisValue(9, i6)));
            } else {
                byteBuffer.putDouble(0.0d);
                byteBuffer.putDouble(0.0d);
            }
            if (z3) {
                float[] fArr4 = (float[]) hashMap.get(Integer.valueOf(pointerId));
                byteBuffer.putDouble(fArr[i9] - fArr4[i9]);
                byteBuffer.putDouble(fArr[1] - fArr4[1]);
                d8 = 0.0d;
            } else {
                d8 = 0.0d;
                byteBuffer.putDouble(0.0d);
                byteBuffer.putDouble(0.0d);
            }
            byteBuffer.putDouble(d8);
            byteBuffer.putDouble(d8);
            byteBuffer.putDouble(1.0d);
            byteBuffer.putDouble(d8);
            byteBuffer.putLong(0L);
            if (z3 && i11 == 9) {
                hashMap.remove(Integer.valueOf(pointerId));
            }
        }
    }

    public final int c(Context context) {
        if (this.f4698e == 0) {
            TypedValue typedValue = new TypedValue();
            if (!context.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, typedValue, true)) {
                return 48;
            }
            this.f4698e = (int) typedValue.getDimension(context.getResources().getDisplayMetrics());
        }
        return this.f4698e;
    }

    public final void d(MotionEvent motionEvent, Matrix matrix) {
        boolean z3;
        boolean z4;
        int i6;
        int actionMasked = motionEvent.getActionMasked();
        int b6 = b(motionEvent.getActionMasked());
        char c6 = 5;
        if (actionMasked != 0 && actionMasked != 5) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (!z3 && (actionMasked == 1 || actionMasked == 6)) {
            z4 = true;
        } else {
            z4 = false;
        }
        int toolType = motionEvent.getToolType(motionEvent.getActionIndex());
        if (toolType != 1) {
            if (toolType != 2) {
                if (toolType != 3) {
                    if (toolType == 4) {
                        c6 = 3;
                    }
                } else {
                    c6 = 1;
                }
            } else {
                c6 = 2;
            }
        } else {
            c6 = 0;
        }
        if (z4 && c6 == 0) {
            i6 = 1;
        } else {
            i6 = 0;
        }
        int pointerCount = motionEvent.getPointerCount();
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect((pointerCount + i6) * 288);
        allocateDirect.order(ByteOrder.LITTLE_ENDIAN);
        if (z3) {
            a(motionEvent, motionEvent.getActionIndex(), b6, 0, matrix, allocateDirect, null);
        } else if (z4) {
            for (int i7 = 0; i7 < pointerCount; i7++) {
                if (i7 != motionEvent.getActionIndex() && motionEvent.getToolType(i7) == 1) {
                    a(motionEvent, i7, 5, 1, matrix, allocateDirect, null);
                }
            }
            a(motionEvent, motionEvent.getActionIndex(), b6, 0, matrix, allocateDirect, null);
            if (i6 != 0) {
                a(motionEvent, motionEvent.getActionIndex(), 2, 0, matrix, allocateDirect, null);
            }
        } else {
            for (int i8 = 0; i8 < pointerCount; i8++) {
                a(motionEvent, i8, b6, (pointerCount << 8) | 2, matrix, allocateDirect, null);
            }
        }
        if (allocateDirect.position() % 288 == 0) {
            this.f4694a.f7794a.dispatchPointerDataPacket(allocateDirect, allocateDirect.position());
            return;
        }
        throw new AssertionError("Packet position is not on field boundary");
    }
}
