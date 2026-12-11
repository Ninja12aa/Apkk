package Y;

import u.AbstractC1781v;

/* loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f4050S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ c f4051T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ boolean f4052U;

    public /* synthetic */ a(c cVar, boolean z2, int i5) {
        this.f4050S = i5;
        this.f4051T = cVar;
        this.f4052U = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f4050S) {
            case 0:
                c cVar = this.f4051T;
                int j = AbstractC1781v.j(cVar.f4061g);
                if (j != 0) {
                    if (j == 2) {
                        throw new AssertionError("AudioSource is released");
                    }
                    return;
                }
                cVar.f4056b.set(null);
                cVar.f4057c.set(false);
                cVar.d(2);
                cVar.f4055a.execute(new a(cVar, this.f4052U, 1));
                cVar.f();
                return;
            default:
                c cVar2 = this.f4051T;
                int j6 = AbstractC1781v.j(cVar2.f4061g);
                if (j6 != 0 && j6 != 1) {
                    if (j6 == 2) {
                        throw new AssertionError("AudioSource is released");
                    }
                    return;
                }
                boolean z2 = cVar2.f4071r;
                boolean z6 = this.f4052U;
                if (z2 == z6) {
                    return;
                }
                cVar2.f4071r = z6;
                if (cVar2.f4061g == 2) {
                    cVar2.a();
                    return;
                }
                return;
        }
    }
}
