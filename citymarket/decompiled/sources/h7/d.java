package h7;

import com.onesignal.a3;
import com.onesignal.c4;
import com.onesignal.e2;
import com.onesignal.x3;

/* loaded from: classes3.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    private final b f28713a;

    /* renamed from: b, reason: collision with root package name */
    private i7.c f28714b;

    /* renamed from: c, reason: collision with root package name */
    private final e2 f28715c;

    /* renamed from: d, reason: collision with root package name */
    private final x3 f28716d;

    public d(e2 e2Var, x3 x3Var, c4 c4Var, a3 a3Var) {
        aa.k.f(e2Var, "logger");
        aa.k.f(x3Var, "apiClient");
        this.f28715c = e2Var;
        this.f28716d = x3Var;
        aa.k.c(c4Var);
        aa.k.c(a3Var);
        this.f28713a = new b(e2Var, c4Var, a3Var);
    }

    private final e a() {
        return this.f28713a.j() ? new i(this.f28715c, this.f28713a, new j(this.f28716d)) : new g(this.f28715c, this.f28713a, new h(this.f28716d));
    }

    private final i7.c c() {
        if (!this.f28713a.j()) {
            i7.c cVar = this.f28714b;
            if (cVar instanceof g) {
                aa.k.c(cVar);
                return cVar;
            }
        }
        if (this.f28713a.j()) {
            i7.c cVar2 = this.f28714b;
            if (cVar2 instanceof i) {
                aa.k.c(cVar2);
                return cVar2;
            }
        }
        return a();
    }

    public final i7.c b() {
        return this.f28714b != null ? c() : a();
    }
}
