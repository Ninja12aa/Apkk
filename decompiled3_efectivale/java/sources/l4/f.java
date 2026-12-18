package l4;

import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class f extends q4.c {

    /* renamed from: r, reason: collision with root package name */
    private static final Writer f13550r = new a();

    /* renamed from: s, reason: collision with root package name */
    private static final j4.k f13551s = new j4.k("closed");

    /* renamed from: o, reason: collision with root package name */
    private final List f13552o;

    /* renamed from: p, reason: collision with root package name */
    private String f13553p;

    /* renamed from: q, reason: collision with root package name */
    private j4.f f13554q;

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    class a extends Writer {
        a() {
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            throw new AssertionError();
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
            throw new AssertionError();
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i6, int i7) {
            throw new AssertionError();
        }
    }

    public f() {
        super(f13550r);
        this.f13552o = new ArrayList();
        this.f13554q = j4.h.f13047b;
    }

    private j4.f I0() {
        return (j4.f) this.f13552o.get(r0.size() - 1);
    }

    private void J0(j4.f fVar) {
        if (this.f13553p != null) {
            if (!fVar.e() || S()) {
                ((j4.i) I0()).h(this.f13553p, fVar);
            }
            this.f13553p = null;
            return;
        }
        if (this.f13552o.isEmpty()) {
            this.f13554q = fVar;
            return;
        }
        j4.f I0 = I0();
        if (I0 instanceof j4.e) {
            ((j4.e) I0).h(fVar);
            return;
        }
        throw new IllegalStateException();
    }

    @Override // q4.c
    public q4.c B() {
        if (!this.f13552o.isEmpty() && this.f13553p == null) {
            if (I0() instanceof j4.e) {
                this.f13552o.remove(r0.size() - 1);
                return this;
            }
            throw new IllegalStateException();
        }
        throw new IllegalStateException();
    }

    @Override // q4.c
    public q4.c B0(long j6) {
        J0(new j4.k(Long.valueOf(j6)));
        return this;
    }

    @Override // q4.c
    public q4.c C0(Boolean bool) {
        if (bool == null) {
            return f0();
        }
        J0(new j4.k(bool));
        return this;
    }

    @Override // q4.c
    public q4.c D0(Number number) {
        if (number == null) {
            return f0();
        }
        if (!W()) {
            double doubleValue = number.doubleValue();
            if (Double.isNaN(doubleValue) || Double.isInfinite(doubleValue)) {
                throw new IllegalArgumentException("JSON forbids NaN and infinities: " + number);
            }
        }
        J0(new j4.k(number));
        return this;
    }

    @Override // q4.c
    public q4.c E0(String str) {
        if (str == null) {
            return f0();
        }
        J0(new j4.k(str));
        return this;
    }

    @Override // q4.c
    public q4.c F0(boolean z6) {
        J0(new j4.k(Boolean.valueOf(z6)));
        return this;
    }

    public j4.f H0() {
        if (this.f13552o.isEmpty()) {
            return this.f13554q;
        }
        throw new IllegalStateException("Expected one JSON element but was " + this.f13552o);
    }

    @Override // q4.c
    public q4.c R() {
        if (!this.f13552o.isEmpty() && this.f13553p == null) {
            if (I0() instanceof j4.i) {
                this.f13552o.remove(r0.size() - 1);
                return this;
            }
            throw new IllegalStateException();
        }
        throw new IllegalStateException();
    }

    @Override // q4.c
    public q4.c b0(String str) {
        if (str != null) {
            if (!this.f13552o.isEmpty() && this.f13553p == null) {
                if (I0() instanceof j4.i) {
                    this.f13553p = str;
                    return this;
                }
                throw new IllegalStateException();
            }
            throw new IllegalStateException();
        }
        throw new NullPointerException("name == null");
    }

    @Override // q4.c, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f13552o.isEmpty()) {
            this.f13552o.add(f13551s);
            return;
        }
        throw new IOException("Incomplete document");
    }

    @Override // q4.c
    public q4.c f0() {
        J0(j4.h.f13047b);
        return this;
    }

    @Override // q4.c
    public q4.c j() {
        j4.e eVar = new j4.e();
        J0(eVar);
        this.f13552o.add(eVar);
        return this;
    }

    @Override // q4.c
    public q4.c m() {
        j4.i iVar = new j4.i();
        J0(iVar);
        this.f13552o.add(iVar);
        return this;
    }

    @Override // q4.c, java.io.Flushable
    public void flush() {
    }
}
