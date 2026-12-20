package de;

/* loaded from: classes3.dex */
class c implements g {

    /* renamed from: a, reason: collision with root package name */
    private Object f26496a;

    /* renamed from: b, reason: collision with root package name */
    private Class f26497b;

    public c(Class cls) {
        this.f26497b = cls;
    }

    @Override // de.g
    public boolean a() {
        return false;
    }

    @Override // de.g
    public Class getType() {
        return this.f26497b;
    }

    @Override // de.g
    public Object getValue() {
        return this.f26496a;
    }

    @Override // de.g
    public void setValue(Object obj) {
        this.f26496a = obj;
    }
}
