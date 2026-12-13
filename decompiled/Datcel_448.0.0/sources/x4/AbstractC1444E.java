package x4;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* renamed from: x4.E, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1444E {

    /* renamed from: a, reason: collision with root package name */
    public Object[] f17486a;

    /* renamed from: b, reason: collision with root package name */
    public int f17487b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f17488c;

    public AbstractC1444E(int i9) {
        AbstractC1484t.d(i9, "initialCapacity");
        this.f17486a = new Object[i9];
        this.f17487b = 0;
    }

    public static int e(int i9, int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("cannot store more than MAX_VALUE elements");
        }
        if (i10 <= i9) {
            return i9;
        }
        int i11 = i9 + (i9 >> 1) + 1;
        if (i11 < i10) {
            i11 = Integer.highestOneBit(i10 - 1) << 1;
        }
        return i11 < 0 ? com.google.android.gms.common.api.f.API_PRIORITY_OTHER : i11;
    }

    public final void a(Object obj) {
        obj.getClass();
        d(1);
        Object[] objArr = this.f17486a;
        int i9 = this.f17487b;
        this.f17487b = i9 + 1;
        objArr[i9] = obj;
    }

    public abstract AbstractC1444E b(Object obj);

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(List list) {
        if (list != 0) {
            d(list.size());
            if (list instanceof AbstractC1445F) {
                this.f17487b = ((AbstractC1445F) list).v(this.f17487b, this.f17486a);
                return;
            }
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            b(it.next());
        }
    }

    public final void d(int i9) {
        Object[] objArr = this.f17486a;
        int e9 = e(objArr.length, this.f17487b + i9);
        if (e9 > objArr.length || this.f17488c) {
            this.f17486a = Arrays.copyOf(this.f17486a, e9);
            this.f17488c = false;
        }
    }
}
