package androidx.camera.camera2.impl;

import O.AbstractC0961l;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: renamed from: androidx.camera.camera2.impl.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1312f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12166a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f12167b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f12168c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f12169d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f12170e;

    public /* synthetic */ RunnableC1312f(AbstractC0961l abstractC0961l, C1322k c1322k, E.L l9, int i10) {
        this.f12166a = 0;
        this.f12168c = abstractC0961l;
        this.f12169d = c1322k;
        this.f12170e = l9;
        this.f12167b = i10;
    }

    public /* synthetic */ RunnableC1312f(Object obj, Object obj2, int i10, Object obj3, int i11) {
        this.f12166a = i11;
        this.f12168c = obj;
        this.f12169d = obj2;
        this.f12167b = i10;
        this.f12170e = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f12166a) {
            case 0:
                C1322k.a aVar = C1322k.f12233d;
                ((C1322k) this.f12169d).getClass();
                ((AbstractC0961l) this.f12168c).d(C1322k.d((E.L) this.f12170e), this.f12167b);
                return;
            case 1:
                final X4.n nVar = (X4.n) this.f12169d;
                final int i10 = this.f12167b;
                Runnable runnable = (Runnable) this.f12170e;
                final p053d5.d dVar = (p053d5.d) this.f12168c;
                p085f5.b bVar = dVar.f26465f;
                try {
                    try {
                        p069e5.d dVar2 = dVar.f26462c;
                        Objects.requireNonNull(dVar2);
                        bVar.b(new B.r(dVar2, 22));
                        NetworkInfo activeNetworkInfo = ((ConnectivityManager) dVar.f26460a.getSystemService("connectivity")).getActiveNetworkInfo();
                        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                            bVar.b(new f5.b.a() { // from class: d5.c
                                @Override // f5.b.a
                                public final Object execute() {
                                    dVar.f26463d.b(nVar, i10 + 1);
                                    return null;
                                }
                            });
                        } else {
                            dVar.a(nVar, i10);
                        }
                        break;
                    } catch (p085f5.a unused) {
                        dVar.f26463d.b(nVar, i10 + 1);
                        break;
                    }
                    return;
                } finally {
                    runnable.run();
                }
            default:
                y0.c.d dVar3 = (y0.c.d) this.f12168c;
                String str = (String) this.f12169d;
                int i11 = this.f12167b;
                Bundle bundle = (Bundle) this.f12170e;
                p381y0.c.C0499c c0499c = dVar3.f37641a;
                if (c0499c == null) {
                    return;
                }
                c0499c.f37640b.onStatusChanged(str, i11, bundle);
                return;
        }
    }
}
