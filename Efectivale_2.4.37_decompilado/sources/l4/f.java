package l4;

import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class f extends q4.c {

    /* renamed from: r, reason: collision with root package name */
    private static final Writer f13553r = new a();

    /* renamed from: s, reason: collision with root package name */
    private static final j4.k f13554s = new j4.k("closed");

    /* renamed from: o, reason: collision with root package name */
    private final List f13555o;

    /* renamed from: p, reason: collision with root package name */
    private String f13556p;

    /* renamed from: q, reason: collision with root package name */
    private j4.f f13557q;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
        super(f13553r);
        this.f13555o = new ArrayList();
        this.f13557q = j4.h.f13050b;
    }

    private j4.f I0() {
        return (j4.f) this.f13555o.get(r0.size() - 1);
    }

    private void J0(j4.f fVar) {
        if (this.f13556p != null) {
            if (!fVar.e() || S()) {
                ((j4.i) I0()).h(this.f13556p, fVar);
            }
            this.f13556p = null;
            return;
        }
        if (this.f13555o.isEmpty()) {
            this.f13557q = fVar;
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
        if (!this.f13555o.isEmpty() && this.f13556p == null) {
            if (I0() instanceof j4.e) {
                this.f13555o.remove(r0.size() - 1);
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
        if (this.f13555o.isEmpty()) {
            return this.f13557q;
        }
        throw new IllegalStateException("Expected one JSON element but was " + this.f13555o);
    }

    @Override // q4.c
    public q4.c R() {
        if (!this.f13555o.isEmpty() && this.f13556p == null) {
            if (I0() instanceof j4.i) {
                this.f13555o.remove(r0.size() - 1);
                return this;
            }
            throw new IllegalStateException();
        }
        throw new IllegalStateException();
    }

    @Override // q4.c
    public q4.c b0(String str) {
        if (str != null) {
            if (!this.f13555o.isEmpty() && this.f13556p == null) {
                if (I0() instanceof j4.i) {
                    this.f13556p = str;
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
        if (this.f13555o.isEmpty()) {
            this.f13555o.add(f13554s);
            return;
        }
        throw new IOException("Incomplete document");
    }

    @Override // q4.c
    public q4.c f0() {
        J0(j4.h.f13050b);
        return this;
    }

    @Override // q4.c
    public q4.c j() {
        j4.e eVar = new j4.e();
        J0(eVar);
        this.f13555o.add(eVar);
        return this;
    }

    @Override // q4.c
    public q4.c m() {
        j4.i iVar = new j4.i();
        J0(iVar);
        this.f13555o.add(iVar);
        return this;
    }

    @Override // q4.c, java.io.Flushable
    public void flush() {
    }
}
