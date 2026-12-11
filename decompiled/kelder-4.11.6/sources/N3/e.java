package N3;

import F2.C;
import X2.H4;
import X2.I4;
import X2.O4;
import X2.P4;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import g3.B0;
import g3.BinderC1413w0;
import g3.C0;
import g3.C1371i;
import g3.C1383m;
import g3.N1;
import g3.V1;
import java.util.HashMap;
import java.util.Objects;
import java.util.concurrent.Callable;

/* loaded from: classes.dex */
public final /* synthetic */ class e implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2761a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2762b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2763c;

    public /* synthetic */ e(Q3.g gVar, M3.a aVar) {
        this.f2762b = gVar;
        this.f2763c = aVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        I4 i42;
        Object obj = this.f2763c;
        Object obj2 = this.f2762b;
        switch (this.f2761a) {
            case 0:
                M3.a aVar = (M3.a) obj;
                Q3.g gVar = (Q3.g) obj2;
                HashMap hashMap = I4.f3667X;
                P4.a();
                int i5 = O4.f3704a;
                P4.a();
                if (Boolean.parseBoolean(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING)) {
                    HashMap hashMap2 = I4.f3667X;
                    if (hashMap2.get("detectorTaskWithResource#run") == null) {
                        hashMap2.put("detectorTaskWithResource#run", new I4("detectorTaskWithResource#run"));
                    }
                    i42 = (I4) hashMap2.get("detectorTaskWithResource#run");
                } else {
                    i42 = H4.f3664Y;
                }
                i42.a();
                try {
                    O3.f b2 = gVar.f2757T.b(aVar);
                    i42.close();
                    return b2;
                } catch (Throwable th) {
                    try {
                        i42.close();
                    } catch (Throwable th2) {
                        try {
                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                        } catch (Exception unused) {
                        }
                    }
                    throw th;
                }
            case 1:
                BinderC1413w0 binderC1413w0 = (BinderC1413w0) obj;
                binderC1413w0.f9794c.V();
                C1383m c1383m = binderC1413w0.f9794c.f9220U;
                N1.T(c1383m);
                return c1383m.z0((String) obj2);
            case 2:
                BinderC1413w0 binderC1413w02 = (BinderC1413w0) obj;
                binderC1413w02.f9794c.V();
                return new C1371i(binderC1413w02.f9794c.p0(((V1) obj2).f9349S));
            default:
                V1 v1 = (V1) obj2;
                String str = v1.f9349S;
                C.h(str);
                N1 n12 = (N1) obj;
                C0 a3 = n12.a(str);
                B0 b02 = B0.ANALYTICS_STORAGE;
                if (a3.i(b02) && C0.c(100, v1.f9367k0).i(b02)) {
                    return n12.c0(v1).F();
                }
                n12.f().f9403f0.a("Analytics storage consent denied. Returning null app instance id");
                return null;
        }
    }

    public e(BinderC1413w0 binderC1413w0, V1 v1) {
        this.f2762b = v1;
        Objects.requireNonNull(binderC1413w0);
        this.f2763c = binderC1413w0;
    }

    public e(BinderC1413w0 binderC1413w0, String str) {
        this.f2762b = str;
        Objects.requireNonNull(binderC1413w0);
        this.f2763c = binderC1413w0;
    }

    public e(N1 n12, V1 v1) {
        this.f2762b = v1;
        Objects.requireNonNull(n12);
        this.f2763c = n12;
    }
}
