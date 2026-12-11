package g3;

import android.os.Bundle;
import android.os.SystemClock;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.android.gms.internal.measurement.C0866j3;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: g3.e1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1361e1 extends I {

    /* renamed from: U, reason: collision with root package name */
    public volatile C1352b1 f9531U;

    /* renamed from: V, reason: collision with root package name */
    public volatile C1352b1 f9532V;

    /* renamed from: W, reason: collision with root package name */
    public C1352b1 f9533W;

    /* renamed from: X, reason: collision with root package name */
    public final ConcurrentHashMap f9534X;

    /* renamed from: Y, reason: collision with root package name */
    public C0866j3 f9535Y;

    /* renamed from: Z, reason: collision with root package name */
    public volatile boolean f9536Z;

    /* renamed from: a0, reason: collision with root package name */
    public volatile C1352b1 f9537a0;

    /* renamed from: b0, reason: collision with root package name */
    public C1352b1 f9538b0;

    /* renamed from: c0, reason: collision with root package name */
    public boolean f9539c0;

    /* renamed from: d0, reason: collision with root package name */
    public final Object f9540d0;

    public C1361e1(C1396q0 c1396q0) {
        super(c1396q0);
        this.f9540d0 = new Object();
        this.f9534X = new ConcurrentHashMap();
    }

    @Override // g3.I
    public final boolean F() {
        return false;
    }

    public final C1352b1 G(boolean z2) {
        D();
        C();
        if (!z2) {
            return this.f9533W;
        }
        C1352b1 c1352b1 = this.f9533W;
        return c1352b1 != null ? c1352b1 : this.f9538b0;
    }

    public final String H(String str) {
        if (str == null) {
            return "Activity";
        }
        String[] split = str.split("\\.");
        int length = split.length;
        String str2 = length > 0 ? split[length - 1] : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        int length2 = str2.length();
        C1396q0 c1396q0 = (C1396q0) this.f2277S;
        c1396q0.f9711V.getClass();
        if (length2 <= 500) {
            return str2;
        }
        c1396q0.f9711V.getClass();
        return str2.substring(0, 500);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00e5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void I(g3.C1352b1 r20, g3.C1352b1 r21, long r22, boolean r24, android.os.Bundle r25) {
        /*
            Method dump skipped, instructions count: 263
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: g3.C1361e1.I(g3.b1, g3.b1, long, boolean, android.os.Bundle):void");
    }

    public final void J(C0866j3 c0866j3, Bundle bundle) {
        Bundle bundle2;
        if (!((C1396q0) this.f2277S).f9711V.R() || bundle == null || (bundle2 = bundle.getBundle("com.google.app_measurement.screen_service")) == null) {
            return;
        }
        this.f9534X.put(Integer.valueOf(c0866j3.f7392S), new C1352b1(bundle2.getString(Constants.NAME), bundle2.getString("referrer_name"), bundle2.getLong(ViewHierarchyConstants.ID_KEY)));
    }

    public final void K(String str, C1352b1 c1352b1, boolean z2) {
        C1352b1 c1352b12;
        C1352b1 c1352b13 = this.f9531U == null ? this.f9532V : this.f9531U;
        if (c1352b1.f9446b == null) {
            c1352b12 = new C1352b1(c1352b1.f9445a, str != null ? H(str) : null, c1352b1.f9447c, c1352b1.f9449e, c1352b1.f9450f, c1352b1.f9451g);
        } else {
            c1352b12 = c1352b1;
        }
        this.f9532V = this.f9531U;
        this.f9531U = c1352b12;
        C1396q0 c1396q0 = (C1396q0) this.f2277S;
        c1396q0.f9718c0.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        C1390o0 c1390o0 = c1396q0.f9714Y;
        C1396q0.i(c1390o0);
        c1390o0.L(new RunnableC1355c1(this, c1352b12, c1352b13, elapsedRealtime, z2));
    }

    public final void L(C1352b1 c1352b1, boolean z2, long j) {
        C1396q0 c1396q0 = (C1396q0) this.f2277S;
        C1417y c1417y = c1396q0.f9721f0;
        C1396q0.e(c1417y);
        c1396q0.f9718c0.getClass();
        c1417y.F(SystemClock.elapsedRealtime());
        boolean z6 = c1352b1 != null && c1352b1.f9448d;
        C1414w1 c1414w1 = c1396q0.f9715Z;
        C1396q0.h(c1414w1);
        if (!c1414w1.f9800X.a(j, z6, z2) || c1352b1 == null) {
            return;
        }
        c1352b1.f9448d = false;
    }

    public final C1352b1 M(C0866j3 c0866j3) {
        F2.C.h(c0866j3);
        Integer valueOf = Integer.valueOf(c0866j3.f7392S);
        ConcurrentHashMap concurrentHashMap = this.f9534X;
        C1352b1 c1352b1 = (C1352b1) concurrentHashMap.get(valueOf);
        if (c1352b1 == null) {
            String H5 = H(c0866j3.f7393T);
            T1 t12 = ((C1396q0) this.f2277S).f9716a0;
            C1396q0.g(t12);
            C1352b1 c1352b12 = new C1352b1(null, H5, t12.A0());
            concurrentHashMap.put(valueOf, c1352b12);
            c1352b1 = c1352b12;
        }
        return this.f9537a0 != null ? this.f9537a0 : c1352b1;
    }
}
