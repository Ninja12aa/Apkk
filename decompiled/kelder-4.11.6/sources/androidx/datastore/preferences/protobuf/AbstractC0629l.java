package androidx.datastore.preferences.protobuf;

import B.AbstractC0020i;
import com.google.android.gms.internal.measurement.C8;

/* renamed from: androidx.datastore.preferences.protobuf.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0629l {

    /* renamed from: a, reason: collision with root package name */
    public int f5756a;

    /* renamed from: b, reason: collision with root package name */
    public Object f5757b;

    public AbstractC0629l(C8 c8, int i5) {
        if (c8 == null) {
            throw new IllegalArgumentException("format options cannot be null");
        }
        if (i5 < 0) {
            throw new IllegalArgumentException(AbstractC0020i.l(new StringBuilder(String.valueOf(i5).length() + 15), "invalid index: ", i5));
        }
        this.f5756a = i5;
        this.f5757b = c8;
    }

    public abstract void a(int i5);

    public abstract int b();

    public abstract boolean c();

    public abstract void d(int i5);

    public abstract int e(int i5);

    public abstract boolean f();

    public abstract C0625h g();

    public abstract double h();

    public abstract int i();

    public abstract int j();

    public abstract long k();

    public abstract float l();

    public abstract int m();

    public abstract long n();

    public abstract int o();

    public abstract long p();

    public abstract int q();

    public abstract long r();

    public abstract String s();

    public abstract String t();

    public abstract int u();

    public abstract int v();

    public abstract long w();

    public abstract boolean x(int i5);

    public void y() {
        int u3;
        do {
            u3 = u();
            if (u3 == 0) {
                return;
            }
            int i5 = this.f5756a;
            if (i5 >= 100) {
                throw new C("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            }
            this.f5756a = i5 + 1;
            this.f5756a--;
        } while (x(u3));
    }

    public abstract void z(H0.p pVar, Object obj);
}
