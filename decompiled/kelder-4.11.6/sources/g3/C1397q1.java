package g3;

import android.content.pm.PackageManager;
import android.os.SystemClock;
import android.util.Pair;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.HashMap;
import java.util.Locale;
import y2.C1893a;

/* renamed from: g3.q1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1397q1 extends G1 {

    /* renamed from: V, reason: collision with root package name */
    public final HashMap f9736V;

    /* renamed from: W, reason: collision with root package name */
    public final C1363f0 f9737W;

    /* renamed from: X, reason: collision with root package name */
    public final C1363f0 f9738X;

    /* renamed from: Y, reason: collision with root package name */
    public final C1363f0 f9739Y;

    /* renamed from: Z, reason: collision with root package name */
    public final C1363f0 f9740Z;

    /* renamed from: a0, reason: collision with root package name */
    public final C1363f0 f9741a0;

    /* renamed from: b0, reason: collision with root package name */
    public final C1363f0 f9742b0;

    public C1397q1(N1 n12) {
        super(n12);
        this.f9736V = new HashMap();
        C1366g0 c1366g0 = ((C1396q0) this.f2277S).f9712W;
        C1396q0.g(c1366g0);
        this.f9737W = new C1363f0(c1366g0, "last_delete_stale", 0L);
        C1366g0 c1366g02 = ((C1396q0) this.f2277S).f9712W;
        C1396q0.g(c1366g02);
        this.f9738X = new C1363f0(c1366g02, "last_delete_stale_batch", 0L);
        C1366g0 c1366g03 = ((C1396q0) this.f2277S).f9712W;
        C1396q0.g(c1366g03);
        this.f9739Y = new C1363f0(c1366g03, "backoff", 0L);
        C1366g0 c1366g04 = ((C1396q0) this.f2277S).f9712W;
        C1396q0.g(c1366g04);
        this.f9740Z = new C1363f0(c1366g04, "last_upload", 0L);
        C1366g0 c1366g05 = ((C1396q0) this.f2277S).f9712W;
        C1396q0.g(c1366g05);
        this.f9741a0 = new C1363f0(c1366g05, "last_upload_attempt", 0L);
        C1366g0 c1366g06 = ((C1396q0) this.f2277S).f9712W;
        C1396q0.g(c1366g06);
        this.f9742b0 = new C1363f0(c1366g06, "midnight_offset", 0L);
    }

    public final Pair G(V1 v1, C0 c02) {
        String str = v1.f9349S;
        F2.C.e(str);
        return (c02.i(B0.AD_STORAGE) && v1.f9362f0) ? H(str) : new Pair(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING, Boolean.FALSE);
    }

    public final Pair H(String str) {
        C1394p1 c1394p1;
        F2.P p6;
        C();
        C1396q0 c1396q0 = (C1396q0) this.f2277S;
        c1396q0.f9718c0.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashMap hashMap = this.f9736V;
        C1394p1 c1394p12 = (C1394p1) hashMap.get(str);
        if (c1394p12 != null && elapsedRealtime < c1394p12.f9699c) {
            return new Pair(c1394p12.f9697a, Boolean.valueOf(c1394p12.f9698b));
        }
        F f6 = G.f9113b;
        C1365g c1365g = c1396q0.f9711V;
        long K5 = c1365g.K(str, f6) + elapsedRealtime;
        try {
            try {
                p6 = C1893a.a(c1396q0.f9708S);
            } catch (PackageManager.NameNotFoundException unused) {
                if (c1394p12 != null && elapsedRealtime < c1394p12.f9699c + c1365g.K(str, G.f9116c)) {
                    return new Pair(c1394p12.f9697a, Boolean.valueOf(c1394p12.f9698b));
                }
                p6 = null;
            }
        } catch (Exception e6) {
            X x6 = c1396q0.f9713X;
            C1396q0.i(x6);
            x6.f9402e0.b(e6, "Unable to get advertising id");
            c1394p1 = new C1394p1(K5, false, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
        }
        if (p6 == null) {
            return new Pair("00000000-0000-0000-0000-000000000000", Boolean.FALSE);
        }
        String str2 = p6.f1529b;
        boolean z2 = p6.f1530c;
        c1394p1 = str2 != null ? new C1394p1(K5, z2, str2) : new C1394p1(K5, z2, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
        hashMap.put(str, c1394p1);
        return new Pair(c1394p1.f9697a, Boolean.valueOf(c1394p1.f9698b));
    }

    public final String I(V1 v1, C0 c02) {
        String str = v1.f9349S;
        F2.C.e(str);
        if (!c02.i(B0.AD_STORAGE) || !v1.f9362f0) {
            return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        }
        C();
        String str2 = (String) H(str).first;
        MessageDigest V5 = T1.V();
        if (V5 == null) {
            return null;
        }
        return String.format(Locale.US, "%032X", new BigInteger(1, V5.digest(str2.getBytes())));
    }

    @Override // g3.G1
    public final void F() {
    }
}
