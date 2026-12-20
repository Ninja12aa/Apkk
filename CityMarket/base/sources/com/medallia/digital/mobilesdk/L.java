package com.medallia.digital.mobilesdk;

import java.util.Observable;

/* JADX INFO: loaded from: classes3.dex */
abstract class L<T> extends Observable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f23926a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private M f23927b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f23928c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Lifetime f23929d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private T f23930e;

    public L(M m10) {
        this.f23927b = m10;
        if (m10 != null) {
            this.f23928c = m10.getName();
            this.f23929d = m10.getLifetime();
        }
    }

    public M a() {
        if (this.f23927b == null) {
            this.f23927b = M.Unknown;
        }
        return this.f23927b;
    }

    public void a(Lifetime lifetime) {
        this.f23929d = lifetime;
    }

    public void a(T t10) {
        if (t10 == null || !this.f23926a) {
            return;
        }
        this.f23930e = t10;
        setChanged();
        notifyObservers(i());
    }

    public void a(boolean z10) {
        this.f23926a = z10;
    }

    public String b() {
        return getClass().getSimpleName().replace("Collector", "");
    }

    public abstract CollectorContract c();

    public Lifetime d() {
        return this.f23929d;
    }

    public String e() {
        return this.f23928c;
    }

    public T f() {
        return this.f23930e;
    }

    public ValueType g() {
        T t10 = this.f23930e;
        if (t10 == null) {
            return ValueType.TypeString;
        }
        if (t10 instanceof Integer) {
            return ValueType.TypeInteger;
        }
        if (t10 instanceof Double) {
            return ValueType.TypeDouble;
        }
        if (t10 instanceof Long) {
            return ValueType.TypeLong;
        }
        return t10 instanceof Boolean ? ValueType.TypeBoolean : ValueType.TypeString;
    }

    public boolean h() {
        return this.f23926a;
    }

    public B i() {
        T t10 = this.f23930e;
        return new B(t10 == null ? null : t10.toString(), GroupType.collector, d(), g(), e());
    }
}
