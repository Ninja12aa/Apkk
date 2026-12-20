package com.medallia.digital.mobilesdk;

import java.util.Observable;

/* loaded from: classes3.dex */
abstract class m0<T> extends Observable {

    /* renamed from: a, reason: collision with root package name */
    private boolean f23881a;

    /* renamed from: b, reason: collision with root package name */
    private n0 f23882b;

    /* renamed from: c, reason: collision with root package name */
    private String f23883c;

    /* renamed from: d, reason: collision with root package name */
    private Lifetime f23884d;

    /* renamed from: e, reason: collision with root package name */
    private T f23885e;

    protected m0(n0 n0Var) {
        this.f23882b = n0Var;
        if (n0Var != null) {
            this.f23883c = n0Var.getName();
            this.f23884d = n0Var.getLifetime();
        }
    }

    protected n0 a() {
        if (this.f23882b == null) {
            this.f23882b = n0.Unknown;
        }
        return this.f23882b;
    }

    public String b() {
        return getClass().getSimpleName().replace("Collector", "");
    }

    protected abstract CollectorContract c();

    protected Lifetime d() {
        return this.f23884d;
    }

    protected String e() {
        return this.f23883c;
    }

    protected T f() {
        return this.f23885e;
    }

    protected ValueType g() {
        T t10 = this.f23885e;
        return t10 == null ? ValueType.TypeString : t10 instanceof Integer ? ValueType.TypeInteger : t10 instanceof Double ? ValueType.TypeDouble : t10 instanceof Long ? ValueType.TypeLong : t10 instanceof Boolean ? ValueType.TypeBoolean : ValueType.TypeString;
    }

    protected boolean h() {
        return this.f23881a;
    }

    protected b0 i() {
        T t10 = this.f23885e;
        return new b0(t10 == null ? null : t10.toString(), GroupType.collector, d(), g(), e());
    }

    protected void a(Lifetime lifetime) {
        this.f23884d = lifetime;
    }

    protected void a(T t10) {
        if (t10 == null || !this.f23881a) {
            return;
        }
        this.f23885e = t10;
        setChanged();
        notifyObservers(i());
    }

    protected void a(boolean z10) {
        this.f23881a = z10;
    }
}
