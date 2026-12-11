package e1;

import h0.C1434e;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class u extends t {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1434e f8602a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v f8603b;

    public u(v vVar, C1434e c1434e) {
        this.f8603b = vVar;
        this.f8602a = c1434e;
    }

    @Override // e1.r
    public final void e(s sVar) {
        ((ArrayList) this.f8602a.get(this.f8603b.f8605T)).remove(sVar);
        sVar.z(this);
    }
}
