package Y4;

import l0.AbstractActivityC0918A;

/* loaded from: classes.dex */
public final class I {

    /* renamed from: c, reason: collision with root package name */
    public static final I f7909c = new I();

    /* renamed from: a, reason: collision with root package name */
    public final z f7910a;

    /* renamed from: b, reason: collision with root package name */
    public final D2.p f7911b;

    public I() {
        z zVar = z.f8024d;
        if (D2.p.f1422d == null) {
            D2.p pVar = new D2.p(7);
            pVar.f1424b = false;
            D2.p.f1422d = pVar;
        }
        D2.p pVar2 = D2.p.f1422d;
        this.f7910a = zVar;
        this.f7911b = pVar2;
    }

    public final void a(AbstractActivityC0918A abstractActivityC0918A) {
        z zVar = this.f7910a;
        zVar.getClass();
        z.d(abstractActivityC0918A.getSharedPreferences("com.google.firebase.auth.internal.ProcessDeathHelper", 0));
        zVar.f8026b = 0L;
    }
}
