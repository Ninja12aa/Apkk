package g3;

import com.facebook.appevents.codeless.internal.Constants;
import com.google.android.gms.internal.measurement.C0808d5;
import com.google.android.gms.internal.measurement.P5;
import java.util.HashMap;
import java.util.concurrent.Callable;

/* renamed from: g3.j0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class CallableC1375j0 implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9608a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1378k0 f9609b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f9610c;

    public /* synthetic */ CallableC1375j0(C1378k0 c1378k0, String str, int i5) {
        this.f9608a = i5;
        this.f9609b = c1378k0;
        this.f9610c = str;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f9608a) {
            case 0:
                return new C0808d5(new CallableC1375j0(this.f9609b, this.f9610c, 1));
            case 1:
                C1378k0 c1378k0 = this.f9609b;
                C1383m c1383m = c1378k0.f9019T.f9220U;
                N1.T(c1383m);
                String str = this.f9610c;
                C1354c0 G02 = c1383m.G0(str);
                HashMap hashMap = new HashMap();
                hashMap.put("platform", Constants.PLATFORM);
                hashMap.put("package_name", str);
                ((C1396q0) c1378k0.f2277S).f9711V.I();
                hashMap.put("gmp_version", 161000L);
                if (G02 != null) {
                    String O5 = G02.O();
                    if (O5 != null) {
                        hashMap.put("app_version", O5);
                    }
                    hashMap.put("app_version_int", Long.valueOf(G02.Q()));
                    hashMap.put("dynamite_version", Long.valueOf(G02.b()));
                }
                return hashMap;
            default:
                U.g gVar = new U.g(this.f9609b, this.f9610c);
                P5 p52 = new P5("internal.remoteConfig", 0);
                p52.f7057T.put("getValue", new C0808d5(p52, gVar));
                return p52;
        }
    }
}
