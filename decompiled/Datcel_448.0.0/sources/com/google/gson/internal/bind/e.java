package com.google.gson.internal.bind;

import com.google.gson.j;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Objects;

/* loaded from: classes.dex */
public final class e extends U5.c {

    /* renamed from: B, reason: collision with root package name */
    public static final d f11182B = new d();

    /* renamed from: C, reason: collision with root package name */
    public static final j f11183C = new j("closed");

    /* renamed from: A, reason: collision with root package name */
    public com.google.gson.e f11184A;

    /* renamed from: y, reason: collision with root package name */
    public final ArrayList f11185y;

    /* renamed from: z, reason: collision with root package name */
    public String f11186z;

    public e() {
        super(f11182B);
        this.f11185y = new ArrayList();
        this.f11184A = com.google.gson.g.f11106a;
    }

    @Override // U5.c
    public final void b() {
        com.google.gson.b bVar = new com.google.gson.b();
        t(bVar);
        this.f11185y.add(bVar);
    }

    @Override // U5.c
    public final void c() {
        com.google.gson.h hVar = new com.google.gson.h();
        t(hVar);
        this.f11185y.add(hVar);
    }

    @Override // U5.c, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ArrayList arrayList = this.f11185y;
        if (!arrayList.isEmpty()) {
            throw new IOException("Incomplete document");
        }
        arrayList.add(f11183C);
    }

    @Override // U5.c
    public final void e() {
        ArrayList arrayList = this.f11185y;
        if (arrayList.isEmpty() || this.f11186z != null) {
            throw new IllegalStateException();
        }
        if (!(s() instanceof com.google.gson.b)) {
            throw new IllegalStateException();
        }
        arrayList.remove(arrayList.size() - 1);
    }

    @Override // U5.c
    public final void f() {
        ArrayList arrayList = this.f11185y;
        if (arrayList.isEmpty() || this.f11186z != null) {
            throw new IllegalStateException();
        }
        if (!(s() instanceof com.google.gson.h)) {
            throw new IllegalStateException();
        }
        arrayList.remove(arrayList.size() - 1);
    }

    @Override // U5.c, java.io.Flushable
    public final void flush() {
    }

    @Override // U5.c
    public final void g(String str) {
        Objects.requireNonNull(str, "name == null");
        if (this.f11185y.isEmpty() || this.f11186z != null) {
            throw new IllegalStateException();
        }
        if (!(s() instanceof com.google.gson.h)) {
            throw new IllegalStateException();
        }
        this.f11186z = str;
    }

    @Override // U5.c
    public final U5.c i() {
        t(com.google.gson.g.f11106a);
        return this;
    }

    @Override // U5.c
    public final void l(double d4) {
        if (this.f6833e || !(Double.isNaN(d4) || Double.isInfinite(d4))) {
            t(new j(Double.valueOf(d4)));
        } else {
            throw new IllegalArgumentException("JSON forbids NaN and infinities: " + d4);
        }
    }

    @Override // U5.c
    public final void m(long j9) {
        t(new j(Long.valueOf(j9)));
    }

    @Override // U5.c
    public final void n(Boolean bool) {
        if (bool == null) {
            t(com.google.gson.g.f11106a);
        } else {
            t(new j(bool));
        }
    }

    @Override // U5.c
    public final void o(Number number) {
        if (number == null) {
            t(com.google.gson.g.f11106a);
            return;
        }
        if (!this.f6833e) {
            double doubleValue = number.doubleValue();
            if (Double.isNaN(doubleValue) || Double.isInfinite(doubleValue)) {
                throw new IllegalArgumentException("JSON forbids NaN and infinities: " + number);
            }
        }
        t(new j(number));
    }

    @Override // U5.c
    public final void p(String str) {
        if (str == null) {
            t(com.google.gson.g.f11106a);
        } else {
            t(new j(str));
        }
    }

    @Override // U5.c
    public final void q(boolean z8) {
        t(new j(Boolean.valueOf(z8)));
    }

    public final com.google.gson.e s() {
        return (com.google.gson.e) this.f11185y.get(r0.size() - 1);
    }

    public final void t(com.google.gson.e eVar) {
        if (this.f11186z != null) {
            if (!(eVar instanceof com.google.gson.g) || this.f6836u) {
                ((com.google.gson.h) s()).w(this.f11186z, eVar);
            }
            this.f11186z = null;
            return;
        }
        if (this.f11185y.isEmpty()) {
            this.f11184A = eVar;
            return;
        }
        com.google.gson.e s5 = s();
        if (!(s5 instanceof com.google.gson.b)) {
            throw new IllegalStateException();
        }
        ((com.google.gson.b) s5).f11105a.add(eVar);
    }
}
