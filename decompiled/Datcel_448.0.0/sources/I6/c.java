package I6;

import D0.n;
import Z6.f;
import Z6.j;
import Z6.r;
import android.content.Context;
import android.net.ConnectivityManager;

/* loaded from: classes.dex */
public class c implements V6.b {

    /* renamed from: a, reason: collision with root package name */
    public r f3264a;

    /* renamed from: b, reason: collision with root package name */
    public j f3265b;

    /* renamed from: c, reason: collision with root package name */
    public b f3266c;

    @Override // V6.b
    public final void onAttachedToEngine(V6.a aVar) {
        f fVar = aVar.f7108c;
        this.f3264a = new r(fVar, "dev.fluttercommunity.plus/connectivity");
        this.f3265b = new j(fVar, "dev.fluttercommunity.plus/connectivity_status");
        Context context = aVar.f7106a;
        L5.c cVar = new L5.c((ConnectivityManager) context.getSystemService("connectivity"));
        n nVar = new n(cVar, 7);
        this.f3266c = new b(context, cVar);
        this.f3264a.b(nVar);
        this.f3265b.a(this.f3266c);
    }

    @Override // V6.b
    public final void onDetachedFromEngine(V6.a aVar) {
        this.f3264a.b(null);
        this.f3265b.a(null);
        this.f3266c.a();
        this.f3264a = null;
        this.f3265b = null;
        this.f3266c = null;
    }
}
