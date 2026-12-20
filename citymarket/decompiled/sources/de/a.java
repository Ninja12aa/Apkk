package de;

/* loaded from: classes3.dex */
class a implements g {

    /* renamed from: a, reason: collision with root package name */
    private Object f26493a;

    /* renamed from: b, reason: collision with root package name */
    private Class f26494b;

    /* renamed from: c, reason: collision with root package name */
    private int f26495c;

    public a(Class cls, int i10) {
        this.f26494b = cls;
        this.f26495c = i10;
    }

    @Override // de.g
    public boolean a() {
        return false;
    }

    @Override // de.g
    public Class getType() {
        return this.f26494b;
    }

    @Override // de.g
    public Object getValue() {
        return this.f26493a;
    }

    @Override // de.g
    public void setValue(Object obj) {
        this.f26493a = obj;
    }
}
