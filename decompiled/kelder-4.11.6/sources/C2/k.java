package C2;

import F2.C;
import android.content.Context;
import android.content.IntentFilter;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.os.Build;
import android.util.Log;
import com.google.android.gms.internal.measurement.C0889l6;
import com.google.android.gms.internal.measurement.C0899m6;
import com.google.android.gms.internal.measurement.C0952s5;
import com.google.android.gms.internal.measurement.C0962t6;
import com.google.android.gms.internal.measurement.H6;
import com.google.android.gms.internal.measurement.P2;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.function.Function;
import r3.I;

/* loaded from: classes.dex */
public final class k {

    /* renamed from: c, reason: collision with root package name */
    public static k f829c;

    /* renamed from: a, reason: collision with root package name */
    public Object f830a;

    /* renamed from: b, reason: collision with root package name */
    public volatile Object f831b;

    public static k a(Context context) {
        C.h(context);
        synchronized (k.class) {
            if (f829c == null) {
                n nVar = s.f848a;
                synchronized (s.class) {
                    if (s.f852e == null) {
                        s.f852e = context.getApplicationContext();
                    } else {
                        Log.w("GoogleCertificates", "GoogleCertificates has been initialized already");
                    }
                }
                k kVar = new k();
                kVar.f830a = context.getApplicationContext();
                f829c = kVar;
            }
        }
        return f829c;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00f5, code lost:
    
        r5 = r9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean e(android.content.pm.PackageInfo r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 293
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: C2.k.e(android.content.pm.PackageInfo, boolean):boolean");
    }

    public static o f(PackageInfo packageInfo, o... oVarArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr != null) {
            if (signatureArr.length != 1) {
                Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
                return null;
            }
            p pVar = new p(packageInfo.signatures[0].toByteArray());
            for (int i5 = 0; i5 < oVarArr.length; i5++) {
                if (oVarArr[i5].equals(pVar)) {
                    return oVarArr[i5];
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x01d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean b(int r19) {
        /*
            Method dump skipped, instructions count: 545
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: C2.k.b(int):boolean");
    }

    public void c(E2.h hVar) {
        ((Executor) this.f830a).execute(new I(2, this, hVar));
    }

    public C0962t6 d(final C0952s5 c0952s5) {
        final C0889l6 c0889l6 = (C0889l6) this.f831b;
        C0889l6 c0889l62 = C0962t6.j;
        if (c0889l6 != c0889l62) {
            P2 p22 = C0962t6.f7572i;
            p22.getClass();
            final K.b bVar = new K.b();
            bVar.f2180S = false;
            C0899m6 c0899m6 = (C0899m6) ((ConcurrentHashMap) p22.f7075T).computeIfAbsent(c0889l6.a(c0952s5.f7551b), new Function() { // from class: com.google.android.gms.internal.measurement.s6
                @Override // java.util.function.Function
                public final /* synthetic */ Object apply(Object obj) {
                    C0899m6 c0899m62 = new C0899m6(new C0962t6(C0952s5.this, c0889l6));
                    bVar.f2180S = true;
                    return c0899m62;
                }
            });
            if (bVar.f2180S) {
                Context context = c0952s5.f7551b;
                P2 p23 = new P2(14, p22);
                if (H6.f6877a == null) {
                    synchronized (H6.class) {
                        try {
                            if (H6.f6877a == null) {
                                if (!Objects.equals(context.getPackageName(), "com.google.android.gms")) {
                                    if (Build.VERSION.SDK_INT >= 33) {
                                        context.registerReceiver(new H6(), new IntentFilter("com.google.android.gms.phenotype.UPDATE"), 2);
                                    } else {
                                        context.registerReceiver(new H6(), new IntentFilter("com.google.android.gms.phenotype.UPDATE"));
                                    }
                                }
                                H6.f6877a = p23;
                            }
                        } finally {
                        }
                    }
                }
            }
            this.f830a = c0899m6.f7453a;
            this.f831b = c0889l62;
        }
        return (C0962t6) this.f830a;
    }
}
