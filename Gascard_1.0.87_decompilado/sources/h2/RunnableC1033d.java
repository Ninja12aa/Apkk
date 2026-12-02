package h2;

import B.C0036y;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import b2.i;
import e3.m;
import i2.InterfaceC1049d;
import i2.h;
import j2.C1360a;
import java.util.Objects;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: h2.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC1033d implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ L4.a f7659H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ i f7660L;

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ int f7661M;

    /* renamed from: Q, reason: collision with root package name */
    public final /* synthetic */ Runnable f7662Q;

    public /* synthetic */ RunnableC1033d(L4.a aVar, i iVar, int i6, Runnable runnable) {
        this.f7659H = aVar;
        this.f7660L = iVar;
        this.f7661M = i6;
        this.f7662Q = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        final i iVar = this.f7660L;
        final int i6 = this.f7661M;
        Runnable runnable = this.f7662Q;
        final L4.a aVar = this.f7659H;
        j2.c cVar = (j2.c) aVar.f1922f;
        try {
            try {
                InterfaceC1049d interfaceC1049d = (InterfaceC1049d) aVar.f1919c;
                Objects.requireNonNull(interfaceC1049d);
                ((h) cVar).t(new C0036y(24, interfaceC1049d));
                NetworkInfo activeNetworkInfo = ((ConnectivityManager) aVar.f1917a.getSystemService("connectivity")).getActiveNetworkInfo();
                if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                    aVar.m(iVar, i6);
                } else {
                    ((h) cVar).t(new j2.b() { // from class: h2.e
                        @Override // j2.b
                        public final Object e() {
                            ((m) L4.a.this.f1920d).S(iVar, i6 + 1, false);
                            return null;
                        }
                    });
                }
                runnable.run();
            } catch (C1360a unused) {
                ((m) aVar.f1920d).S(iVar, i6 + 1, false);
                runnable.run();
            }
        } catch (Throwable th) {
            runnable.run();
            throw th;
        }
    }
}
