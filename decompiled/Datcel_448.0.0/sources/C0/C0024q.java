package C0;

/* renamed from: C0.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0024q implements w4.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f986a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f987b;

    public /* synthetic */ C0024q(Object obj, int i9) {
        this.f986a = i9;
        this.f987b = obj;
    }

    @Override // w4.h
    public final Object get() {
        switch (this.f986a) {
            case 0:
                return (C0018k) this.f987b;
            case 1:
                return (C6.b) this.f987b;
            case 2:
                return (V0.p) this.f987b;
            case 3:
                return (S0.I) this.f987b;
            default:
                try {
                    return (S0.I) ((Class) this.f987b).getConstructor(new Class[0]).newInstance(new Object[0]);
                } catch (Exception e9) {
                    throw new IllegalStateException(e9);
                }
        }
    }
}
