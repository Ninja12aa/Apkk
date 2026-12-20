package p277r7;

import O7.e;
import com.google.android.material.search.SearchBar;
import com.google.firebase.crashlytics.CrashlyticsRegistrar;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.onesignal.common.threading.O;
import java.util.concurrent.ExecutorService;
import p174kotlin.jvm.internal.I;
import p214n8.c;
import p261q7.d;
import p261q7.t;
import p325u7.b;
import p341v7.f;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements b, d, c, F0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f35661a;

    public /* synthetic */ a(Object obj) {
        this.f35661a = obj;
    }

    @Override // p325u7.b
    public void a(p325u7.a aVar) {
        b bVar = (b) this.f35661a;
        synchronized (bVar) {
            try {
                if (bVar.f35663b instanceof p325u7.c) {
                    bVar.f35664c.add(aVar);
                }
                bVar.f35663b.a(aVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p261q7.d
    public Object create(p261q7.b bVar) {
        int i10 = CrashlyticsRegistrar.f21468d;
        CrashlyticsRegistrar crashlyticsRegistrar = (CrashlyticsRegistrar) this.f35661a;
        crashlyticsRegistrar.getClass();
        f.f36689d.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        t tVar = (t) bVar;
        FirebaseCrashlytics firebaseCrashlyticsA = FirebaseCrashlytics.a((p183l7.f) tVar.get(p183l7.f.class), (e) tVar.get(e.class), tVar.g(p293s7.a.class), tVar.g(p213n7.a.class), tVar.g(X7.a.class), (ExecutorService) tVar.f(crashlyticsRegistrar.f21469a), (ExecutorService) tVar.f(crashlyticsRegistrar.f21470b), (ExecutorService) tVar.f(crashlyticsRegistrar.f21471c));
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (jCurrentTimeMillis2 > 16) {
            p293s7.f.f35828b.b("Initializing Crashlytics blocked main for " + jCurrentTimeMillis2 + " ms", null);
        }
        return firebaseCrashlyticsA;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p214n8.c
    public void onFailure(Exception exc) {
        S9.a.i("Huawei LocationServices getLastLocation failed!", exc);
        ((O) ((I) this.f35661a).f31220a).b(Boolean.FALSE);
    }

    @Override // F0.b
    public void onTouchExplorationStateChanged(boolean z10) {
        int i10 = SearchBar.f20151m0;
        ((SearchBar) this.f35661a).setFocusableInTouchMode(z10);
    }
}
