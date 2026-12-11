package kotlin.jvm.internal;

/* loaded from: classes.dex */
public abstract class o extends r implements Y4.h {
    @Override // kotlin.jvm.internal.c
    public Y4.b computeReflected() {
        v.f10559a.getClass();
        return this;
    }

    @Override // Y4.h
    public Object getDelegate(Object obj) {
        return ((Y4.h) getReflected()).getDelegate(obj);
    }

    public /* bridge */ /* synthetic */ Y4.f getGetter() {
        mo30getGetter();
        return null;
    }

    @Override // R4.l
    public Object invoke(Object obj) {
        return get(obj);
    }

    @Override // Y4.h
    /* renamed from: getGetter, reason: collision with other method in class */
    public Y4.g mo30getGetter() {
        ((Y4.h) getReflected()).mo30getGetter();
        return null;
    }
}
