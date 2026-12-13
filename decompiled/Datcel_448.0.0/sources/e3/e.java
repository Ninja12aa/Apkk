package e3;

import C0.C0030x;
import C0.F;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import g3.C0753a;
import java.util.Objects;

/* loaded from: classes.dex */
public final /* synthetic */ class e implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f11547a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Y2.i f11548b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f11549c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Runnable f11550d;

    public /* synthetic */ e(i iVar, Y2.i iVar2, int i9, Runnable runnable) {
        this.f11547a = iVar;
        this.f11548b = iVar2;
        this.f11549c = i9;
        this.f11550d = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Y2.i iVar = this.f11548b;
        int i9 = this.f11549c;
        Runnable runnable = this.f11550d;
        i iVar2 = this.f11547a;
        g3.c cVar = iVar2.f11564f;
        try {
            try {
                f3.d dVar = iVar2.f11561c;
                Objects.requireNonNull(dVar);
                ((f3.h) cVar).f(new C0030x(dVar, 29));
                NetworkInfo activeNetworkInfo = ((ConnectivityManager) iVar2.f11559a.getSystemService("connectivity")).getActiveNetworkInfo();
                if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                    ((f3.h) cVar).f(new F(iVar2, iVar, i9));
                } else {
                    iVar2.a(iVar, i9);
                }
                runnable.run();
            } catch (C0753a unused) {
                iVar2.f11562d.a(iVar, i9 + 1, false);
                runnable.run();
            }
        } catch (Throwable th) {
            runnable.run();
            throw th;
        }
    }
}
