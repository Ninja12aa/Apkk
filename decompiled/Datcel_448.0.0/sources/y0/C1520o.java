package y0;

import android.content.Context;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* renamed from: y0.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1520o {

    /* renamed from: f, reason: collision with root package name */
    public static C1520o f17708f;

    /* renamed from: a, reason: collision with root package name */
    public final Executor f17709a;

    /* renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArrayList f17710b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f17711c;

    /* renamed from: d, reason: collision with root package name */
    public int f17712d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f17713e;

    public C1520o(Context context) {
        Executor o8 = AbstractC1506a.o();
        this.f17709a = o8;
        this.f17710b = new CopyOnWriteArrayList();
        this.f17711c = new Object();
        this.f17712d = 0;
        o8.execute(new s2.d(9, this, context));
    }

    public static synchronized C1520o a(Context context) {
        C1520o c1520o;
        synchronized (C1520o.class) {
            try {
                if (f17708f == null) {
                    f17708f = new C1520o(context);
                }
                c1520o = f17708f;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c1520o;
    }

    public final int b() {
        int i9;
        synchronized (this.f17711c) {
            i9 = this.f17712d;
        }
        return i9;
    }

    public final void c(int i9) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f17710b;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            C1519n c1519n = (C1519n) it.next();
            if (c1519n.f17705a.get() == null) {
                copyOnWriteArrayList.remove(c1519n);
            }
        }
        synchronized (this.f17711c) {
            try {
                if (this.f17713e && this.f17712d == i9) {
                    return;
                }
                this.f17713e = true;
                this.f17712d = i9;
                Iterator it2 = this.f17710b.iterator();
                while (it2.hasNext()) {
                    C1519n c1519n2 = (C1519n) it2.next();
                    c1519n2.getClass();
                    c1519n2.f17706b.execute(new com.google.android.material.timepicker.e(c1519n2, 18));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
