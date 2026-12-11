package F;

import android.util.CloseGuard;

/* loaded from: classes.dex */
public final class d implements e {

    /* renamed from: S, reason: collision with root package name */
    public final CloseGuard f1429S = new CloseGuard();

    @Override // F.e
    public final void a() {
        this.f1429S.warnIfOpen();
    }

    @Override // F.e
    public final void b(String str) {
        this.f1429S.open(str);
    }

    @Override // F.e
    public final void close() {
        this.f1429S.close();
    }
}
