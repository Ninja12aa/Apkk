package r1;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.internal.zacs;
import com.google.android.gms.common.internal.zav;
import com.google.android.gms.signin.internal.zak;
import com.google.android.gms.signin.zae;
import java.util.Set;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class s extends r2.a implements GoogleApiClient.ConnectionCallbacks, GoogleApiClient.OnConnectionFailedListener {

    /* renamed from: k, reason: collision with root package name */
    private static final Api.a f14508k = q2.d.f14380c;

    /* renamed from: b, reason: collision with root package name */
    private final Context f14509b;

    /* renamed from: e, reason: collision with root package name */
    private final Handler f14510e;

    /* renamed from: f, reason: collision with root package name */
    private final Api.a f14511f;

    /* renamed from: g, reason: collision with root package name */
    private final Set f14512g;

    /* renamed from: h, reason: collision with root package name */
    private final t1.c f14513h;

    /* renamed from: i, reason: collision with root package name */
    private zae f14514i;

    /* renamed from: j, reason: collision with root package name */
    private zacs f14515j;

    public s(Context context, Handler handler, t1.c cVar) {
        Api.a aVar = f14508k;
        this.f14509b = context;
        this.f14510e = handler;
        this.f14513h = (t1.c) t1.e.n(cVar, "ClientSettings must not be null");
        this.f14512g = cVar.e();
        this.f14511f = aVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* bridge */ /* synthetic */ void F0(s sVar, zak zakVar) {
        ConnectionResult t02 = zakVar.t0();
        if (t02.x0()) {
            zav zavVar = (zav) t1.e.m(zakVar.u0());
            ConnectionResult t03 = zavVar.t0();
            if (!t03.x0()) {
                String valueOf = String.valueOf(t03);
                Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(valueOf), new Exception());
                sVar.f14515j.b(t03);
                sVar.f14514i.j();
                return;
            }
            sVar.f14515j.c(zavVar.u0(), sVar.f14512g);
        } else {
            sVar.f14515j.b(t02);
        }
        sVar.f14514i.j();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [com.google.android.gms.common.api.Api$Client, com.google.android.gms.signin.zae] */
    public final void G0(zacs zacsVar) {
        zae zaeVar = this.f14514i;
        if (zaeVar != null) {
            zaeVar.j();
        }
        this.f14513h.j(Integer.valueOf(System.identityHashCode(this)));
        Api.a aVar = this.f14511f;
        Context context = this.f14509b;
        Looper looper = this.f14510e.getLooper();
        t1.c cVar = this.f14513h;
        this.f14514i = aVar.c(context, looper, cVar, cVar.f(), this, this);
        this.f14515j = zacsVar;
        Set set = this.f14512g;
        if (set != null && !set.isEmpty()) {
            this.f14514i.u();
        } else {
            this.f14510e.post(new q(this));
        }
    }

    public final void H0() {
        zae zaeVar = this.f14514i;
        if (zaeVar != null) {
            zaeVar.j();
        }
    }

    @Override // com.google.android.gms.common.api.internal.ConnectionCallbacks
    public final void onConnected(Bundle bundle) {
        this.f14514i.n(this);
    }

    @Override // com.google.android.gms.common.api.internal.OnConnectionFailedListener
    public final void onConnectionFailed(ConnectionResult connectionResult) {
        this.f14515j.b(connectionResult);
    }

    @Override // com.google.android.gms.common.api.internal.ConnectionCallbacks
    public final void onConnectionSuspended(int i6) {
        this.f14514i.j();
    }

    @Override // com.google.android.gms.signin.internal.zae
    public final void w(zak zakVar) {
        this.f14510e.post(new r(this, zakVar));
    }
}
