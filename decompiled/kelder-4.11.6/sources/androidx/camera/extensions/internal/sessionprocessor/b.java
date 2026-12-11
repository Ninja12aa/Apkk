package androidx.camera.extensions.internal.sessionprocessor;

import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.util.LongSparseArray;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import v0.e;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final Object f5549a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public final LongSparseArray f5550b = new LongSparseArray();

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f5551c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public final LongSparseArray f5552d = new LongSparseArray();

    public final void a(TotalCaptureResult totalCaptureResult, int i5) {
        synchronized (this.f5549a) {
            try {
                Long l6 = (Long) totalCaptureResult.get(CaptureResult.SENSOR_TIMESTAMP);
                long longValue = l6 != null ? l6.longValue() : -1L;
                if (longValue == -1) {
                    return;
                }
                LongSparseArray longSparseArray = this.f5550b;
                List list = (List) longSparseArray.get(longValue);
                if (list == null) {
                    list = new ArrayList();
                    longSparseArray.put(longValue, list);
                }
                list.add(totalCaptureResult);
                this.f5551c.put(totalCaptureResult, Integer.valueOf(i5));
                synchronized (this.f5549a) {
                    try {
                        int size = this.f5550b.size() - 1;
                        while (true) {
                            if (size < 0) {
                                break;
                            }
                            List list2 = (List) this.f5550b.valueAt(size);
                            if (!list2.isEmpty()) {
                                TotalCaptureResult totalCaptureResult2 = (TotalCaptureResult) list2.get(0);
                                Long l7 = (Long) totalCaptureResult2.get(CaptureResult.SENSOR_TIMESTAMP);
                                long longValue2 = l7 != null ? l7.longValue() : -1L;
                                e.g(longValue2 == this.f5550b.keyAt(size), null);
                                List list3 = (List) this.f5552d.get(longValue2);
                                if (list3 != null && !list3.isEmpty()) {
                                    if (list3.get(0) != null) {
                                        throw new ClassCastException();
                                    }
                                    LongSparseArray longSparseArray2 = this.f5552d;
                                    List list4 = (List) longSparseArray2.get(longValue2);
                                    if (list4 != null) {
                                        list4.remove((Object) null);
                                        if (list4.isEmpty()) {
                                            longSparseArray2.remove(longValue2);
                                        }
                                    }
                                    list2.remove(totalCaptureResult2);
                                    if (list2.isEmpty()) {
                                        this.f5550b.removeAt(size);
                                    }
                                }
                            }
                            size--;
                        }
                        d();
                    } finally {
                    }
                }
            } finally {
            }
        }
    }

    public final void b() {
        synchronized (this.f5549a) {
            try {
                this.f5550b.clear();
                for (int i5 = 0; i5 < this.f5552d.size(); i5++) {
                    Iterator it = ((List) this.f5552d.get(this.f5552d.keyAt(i5))).iterator();
                    if (it.hasNext()) {
                        if (it.next() != null) {
                            throw new ClassCastException();
                        }
                        throw null;
                    }
                }
                this.f5552d.clear();
                this.f5551c.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c() {
        synchronized (this.f5549a) {
            throw null;
        }
    }

    public final void d() {
        synchronized (this.f5549a) {
            try {
                if (this.f5552d.size() != 0 && this.f5550b.size() != 0) {
                    long keyAt = this.f5552d.keyAt(0);
                    Long valueOf = Long.valueOf(keyAt);
                    long keyAt2 = this.f5550b.keyAt(0);
                    e.a(!Long.valueOf(keyAt2).equals(valueOf));
                    if (keyAt2 > keyAt) {
                        for (int size = this.f5552d.size() - 1; size >= 0; size--) {
                            if (this.f5552d.keyAt(size) < keyAt2) {
                                Iterator it = ((List) this.f5552d.valueAt(size)).iterator();
                                if (it.hasNext()) {
                                    if (it.next() != null) {
                                        throw new ClassCastException();
                                    }
                                    throw null;
                                }
                                this.f5552d.removeAt(size);
                            }
                        }
                    } else {
                        for (int size2 = this.f5550b.size() - 1; size2 >= 0; size2--) {
                            if (this.f5550b.keyAt(size2) < keyAt) {
                                this.f5550b.removeAt(size2);
                            }
                        }
                    }
                }
            } finally {
            }
        }
    }
}
