package g3;

import U2.C0184d;
import android.text.TextUtils;
import com.facebook.appevents.AppEventsConstants;
import com.google.android.gms.internal.measurement.C0777a4;
import com.google.android.gms.internal.measurement.C0787b4;
import com.google.android.gms.internal.measurement.C0797c4;
import com.google.android.gms.internal.measurement.C0826f3;
import com.google.android.gms.internal.measurement.C0837g4;
import com.google.android.gms.internal.measurement.C0974v0;
import com.google.android.gms.internal.measurement.P2;
import com.google.android.gms.internal.measurement.Q2;
import com.google.android.gms.internal.measurement.R4;
import com.google.android.gms.internal.measurement.S4;
import com.google.android.gms.internal.measurement.U3;
import com.google.android.gms.internal.measurement.X3;
import com.google.android.gms.internal.measurement.Y3;
import com.google.android.gms.internal.measurement.Z3;
import com.google.firebase.analytics.FirebaseAnalytics;
import h0.C1434e;
import h0.C1438i;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: g3.k0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1378k0 extends G1 implements InterfaceC1362f {

    /* renamed from: V, reason: collision with root package name */
    public final C1434e f9618V;

    /* renamed from: W, reason: collision with root package name */
    public final C1434e f9619W;

    /* renamed from: X, reason: collision with root package name */
    public final C1434e f9620X;

    /* renamed from: Y, reason: collision with root package name */
    public final C1434e f9621Y;

    /* renamed from: Z, reason: collision with root package name */
    public final C1434e f9622Z;

    /* renamed from: a0, reason: collision with root package name */
    public final C1434e f9623a0;

    /* renamed from: b0, reason: collision with root package name */
    public final C1434e f9624b0;

    /* renamed from: c0, reason: collision with root package name */
    public final C1372i0 f9625c0;

    /* renamed from: d0, reason: collision with root package name */
    public final C0184d f9626d0;

    /* renamed from: e0, reason: collision with root package name */
    public final C1434e f9627e0;

    /* renamed from: f0, reason: collision with root package name */
    public final C1434e f9628f0;

    /* renamed from: g0, reason: collision with root package name */
    public final C1434e f9629g0;

    public C1378k0(N1 n12) {
        super(n12);
        this.f9618V = new C1434e(0);
        this.f9619W = new C1434e(0);
        this.f9620X = new C1434e(0);
        this.f9621Y = new C1434e(0);
        this.f9622Z = new C1434e(0);
        this.f9623a0 = new C1434e(0);
        this.f9627e0 = new C1434e(0);
        this.f9628f0 = new C1434e(0);
        this.f9629g0 = new C1434e(0);
        this.f9624b0 = new C1434e(0);
        this.f9625c0 = new C1372i0(this);
        this.f9626d0 = new C0184d(this);
    }

    public static final C1434e M(C0797c4 c0797c4) {
        C1434e c1434e = new C1434e(0);
        for (C0837g4 c0837g4 : c0797c4.x()) {
            c1434e.put(c0837g4.t(), c0837g4.u());
        }
        return c1434e;
    }

    public static final B0 N(int i5) {
        int i6 = i5 - 1;
        if (i6 == 1) {
            return B0.AD_STORAGE;
        }
        if (i6 == 2) {
            return B0.ANALYTICS_STORAGE;
        }
        if (i6 == 3) {
            return B0.AD_USER_DATA;
        }
        if (i6 != 4) {
            return null;
        }
        return B0.AD_PERSONALIZATION;
    }

    public final EnumC1420z0 G(String str, B0 b02) {
        C();
        I(str);
        X3 Y3 = Y(str);
        EnumC1420z0 enumC1420z0 = EnumC1420z0.UNINITIALIZED;
        if (Y3 != null) {
            Iterator it = Y3.y().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                U3 u3 = (U3) it.next();
                if (N(u3.t()) == b02) {
                    int u5 = u3.u() - 1;
                    if (u5 == 1) {
                        return EnumC1420z0.GRANTED;
                    }
                    if (u5 == 2) {
                        return EnumC1420z0.DENIED;
                    }
                }
            }
        }
        return enumC1420z0;
    }

    public final boolean H(String str) {
        C();
        I(str);
        X3 Y3 = Y(str);
        if (Y3 == null) {
            return false;
        }
        for (U3 u3 : Y3.t()) {
            if (u3.t() == 3 && u3.v() == 3) {
                return true;
            }
        }
        return false;
    }

    public final void I(String str) {
        D();
        C();
        F2.C.e(str);
        C1434e c1434e = this.f9623a0;
        if (c1434e.get(str) == null) {
            C1383m c1383m = this.f9019T.f9220U;
            N1.T(c1383m);
            B.B0 K02 = c1383m.K0(str);
            C1434e c1434e2 = this.f9629g0;
            C1434e c1434e3 = this.f9628f0;
            C1434e c1434e4 = this.f9627e0;
            C1434e c1434e5 = this.f9618V;
            if (K02 != null) {
                C0787b4 c0787b4 = (C0787b4) L(str, (byte[]) K02.f63T).k();
                J(str, c0787b4);
                c1434e5.put(str, M((C0797c4) c0787b4.h()));
                c1434e.put(str, (C0797c4) c0787b4.h());
                K(str, (C0797c4) c0787b4.h());
                c1434e4.put(str, ((C0797c4) c0787b4.f7348T).E());
                c1434e3.put(str, (String) K02.f65V);
                c1434e2.put(str, (String) K02.f64U);
                return;
            }
            c1434e5.put(str, null);
            this.f9620X.put(str, null);
            this.f9619W.put(str, null);
            this.f9621Y.put(str, null);
            this.f9622Z.put(str, null);
            c1434e.put(str, null);
            c1434e4.put(str, null);
            c1434e3.put(str, null);
            c1434e2.put(str, null);
            this.f9624b0.put(str, null);
        }
    }

    public final void J(String str, C0787b4 c0787b4) {
        ArrayList arrayList;
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int i5 = 0;
        C1434e c1434e = new C1434e(0);
        C1434e c1434e2 = new C1434e(0);
        C1434e c1434e3 = new C1434e(0);
        Iterator it = Collections.unmodifiableList(((C0797c4) c0787b4.f7348T).D()).iterator();
        while (it.hasNext()) {
            hashSet.add(((Y3) it.next()).t());
        }
        C1396q0 c1396q0 = (C1396q0) this.f2277S;
        C1365g c1365g = c1396q0.f9711V;
        F f6 = G.V0;
        if (c1365g.N(null, f6)) {
            arrayList2.addAll(Collections.unmodifiableList(((C0797c4) c0787b4.f7348T).J()));
        }
        while (i5 < ((C0797c4) c0787b4.f7348T).y()) {
            Z3 z32 = (Z3) ((C0797c4) c0787b4.f7348T).z(i5).k();
            boolean isEmpty = z32.k().isEmpty();
            X x6 = c1396q0.f9713X;
            if (isEmpty) {
                C1396q0.i(x6);
                x6.f9398a0.a("EventConfig contained null event name");
                arrayList = arrayList2;
            } else {
                String k6 = z32.k();
                arrayList = arrayList2;
                String g2 = D0.g(z32.k(), D0.f9032a, D0.f9037f);
                if (!TextUtils.isEmpty(g2)) {
                    z32.e();
                    ((C0777a4) z32.f7348T).A(g2);
                    c0787b4.e();
                    ((C0797c4) c0787b4.f7348T).M(i5, (C0777a4) z32.h());
                }
                if (((C0777a4) z32.f7348T).u() && ((C0777a4) z32.f7348T).v()) {
                    c1434e.put(k6, Boolean.TRUE);
                }
                if (((C0777a4) z32.f7348T).w() && ((C0777a4) z32.f7348T).x()) {
                    c1434e2.put(z32.k(), Boolean.TRUE);
                }
                if (((C0777a4) z32.f7348T).y()) {
                    if (((C0777a4) z32.f7348T).z() < 2 || ((C0777a4) z32.f7348T).z() > 65535) {
                        C1396q0.i(x6);
                        x6.f9398a0.c(z32.k(), "Invalid sampling rate. Event name, sample rate", Integer.valueOf(((C0777a4) z32.f7348T).z()));
                    } else {
                        c1434e3.put(z32.k(), Integer.valueOf(((C0777a4) z32.f7348T).z()));
                    }
                }
            }
            i5++;
            arrayList2 = arrayList;
        }
        ArrayList arrayList3 = arrayList2;
        this.f9619W.put(str, hashSet);
        if (c1396q0.f9711V.N(null, f6)) {
            this.f9622Z.put(str, arrayList3);
        }
        this.f9620X.put(str, c1434e);
        this.f9621Y.put(str, c1434e2);
        this.f9624b0.put(str, c1434e3);
    }

    public final void K(String key, C0797c4 c0797c4) {
        if (c0797c4.C() == 0) {
            C1372i0 c1372i0 = this.f9625c0;
            c1372i0.getClass();
            kotlin.jvm.internal.l.f(key, "key");
            synchronized (c1372i0.f9893c) {
                C0184d c0184d = c1372i0.f9892b;
                c0184d.getClass();
                Object remove = ((LinkedHashMap) c0184d.f3142T).remove(key);
                if (remove != null) {
                    int i5 = c1372i0.f9894d;
                    C1438i.d(key, remove);
                    c1372i0.f9894d = i5 - 1;
                }
            }
            return;
        }
        C1396q0 c1396q0 = (C1396q0) this.f2277S;
        X x6 = c1396q0.f9713X;
        C1396q0.i(x6);
        x6.f9403f0.b(Integer.valueOf(c0797c4.C()), "EES programs found");
        S4 s42 = (S4) c0797c4.B().get(0);
        try {
            Q2 q2 = new Q2();
            ((HashMap) ((P2) q2.f7089a.f6850W).f7075T).put("internal.remoteConfig", new CallableC1375j0(this, key, 2));
            ((HashMap) ((P2) q2.f7089a.f6850W).f7075T).put("internal.appMetadata", new CallableC1375j0(this, key, 0));
            ((HashMap) ((P2) q2.f7089a.f6850W).f7075T).put("internal.logger", new G.c(4, this));
            q2.b(s42);
            this.f9625c0.c(key, q2);
            X x7 = c1396q0.f9713X;
            C1396q0.i(x7);
            x7.f9403f0.c(key, "EES program loaded for appId, activities", Integer.valueOf(s42.u().u()));
            for (R4 r42 : s42.u().t()) {
                X x8 = c1396q0.f9713X;
                C1396q0.i(x8);
                x8.f9403f0.b(r42.t(), "EES program activity");
            }
        } catch (C0826f3 unused) {
            X x9 = ((C1396q0) this.f2277S).f9713X;
            C1396q0.i(x9);
            x9.f9395X.b(key, "Failed to load EES program. appId");
        }
    }

    public final C0797c4 L(String str, byte[] bArr) {
        C1396q0 c1396q0 = (C1396q0) this.f2277S;
        if (bArr == null) {
            return C0797c4.L();
        }
        try {
            C0797c4 c0797c4 = (C0797c4) ((C0787b4) P1.n0(C0797c4.K(), bArr)).h();
            X x6 = c1396q0.f9713X;
            C1396q0.i(x6);
            x6.f9403f0.c(c0797c4.t() ? Long.valueOf(c0797c4.u()) : null, "Parsed config. version, gmp_app_id", c0797c4.v() ? c0797c4.w() : null);
            return c0797c4;
        } catch (C0974v0 e6) {
            X x7 = c1396q0.f9713X;
            C1396q0.i(x7);
            x7.f9398a0.c(X.K(str), "Unable to merge remote config. appId", e6);
            return C0797c4.L();
        } catch (RuntimeException e7) {
            X x8 = c1396q0.f9713X;
            C1396q0.i(x8);
            x8.f9398a0.c(X.K(str), "Unable to merge remote config. appId", e7);
            return C0797c4.L();
        }
    }

    public final C0797c4 O(String str) {
        D();
        C();
        F2.C.e(str);
        I(str);
        return (C0797c4) this.f9623a0.get(str);
    }

    public final String P(String str) {
        C();
        I(str);
        return (String) this.f9627e0.get(str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x045d, code lost:
    
        r8.D();
        r8.C();
        F2.C.e(r29);
        r0 = r8.t0();
        r0.delete("property_filters", "app_id=? and audience_id=?", new java.lang.String[]{r29, java.lang.String.valueOf(r25)});
        r0.delete("event_filters", "app_id=? and audience_id=?", new java.lang.String[]{r29, java.lang.String.valueOf(r25)});
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x0480, code lost:
    
        r1 = r23;
        r3 = r24;
        r9 = r26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x033c, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0320, code lost:
    
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x02c6, code lost:
    
        r0 = r6.f9713X;
        g3.C1396q0.i(r0);
        r0 = r0.f9398a0;
        r3 = g3.X.K(r29);
        r4 = java.lang.Integer.valueOf(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x02db, code lost:
    
        if (r14.t() == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x02dd, code lost:
    
        r20 = java.lang.Integer.valueOf(r14.u());
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x02ed, code lost:
    
        r0.d("Event filter had no event name. Audience definition ignored. appId, audienceId, filterId", r3, r4, java.lang.String.valueOf(r20));
        r25 = r7;
        r26 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x02eb, code lost:
    
        r20 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0382, code lost:
    
        r25 = r7;
        r26 = r9;
        r7 = r22.v().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0392, code lost:
    
        if (r7.hasNext() == false) goto L203;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0394, code lost:
    
        r9 = (com.google.android.gms.internal.measurement.S3) r7.next();
        r8.D();
        r8.C();
        F2.C.e(r29);
        F2.C.h(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x03ae, code lost:
    
        if (r9.v().isEmpty() == false) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x03dd, code lost:
    
        r13 = r9.a();
        r14 = new android.content.ContentValues();
        r14.put(r3, r29);
        r22 = r3;
        r14.put("audience_id", java.lang.Integer.valueOf(r25));
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x03f6, code lost:
    
        if (r9.t() == false) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x03f8, code lost:
    
        r3 = java.lang.Integer.valueOf(r9.u());
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0402, code lost:
    
        r14.put(r0, r3);
        r27 = r0;
        r14.put("property_name", r9.v());
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x0414, code lost:
    
        if (r9.z() == false) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x0416, code lost:
    
        r0 = java.lang.Boolean.valueOf(r9.A());
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x0420, code lost:
    
        r14.put("session_scoped", r0);
        r14.put(com.google.firebase.messaging.Constants.ScionAnalytics.MessageType.DATA_MESSAGE, r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x0432, code lost:
    
        if (r8.t0().insertWithOnConflict("property_filters", null, r14, 5) != (-1)) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x0447, code lost:
    
        r3 = r22;
        r0 = r27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x0434, code lost:
    
        r0 = r6.f9713X;
        g3.C1396q0.i(r0);
        r0.f9395X.b(g3.X.K(r29), "Failed to insert property filter (got -1). appId");
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x0445, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x044d, code lost:
    
        r1 = r6.f9713X;
        g3.C1396q0.i(r1);
        r1.f9395X.c(g3.X.K(r29), "Error storing property filter. appId", r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x041f, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x0401, code lost:
    
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x03b0, code lost:
    
        r0 = r6.f9713X;
        g3.C1396q0.i(r0);
        r0 = r0.f9398a0;
        r3 = g3.X.K(r29);
        r4 = java.lang.Integer.valueOf(r25);
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x03c5, code lost:
    
        if (r9.t() == false) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x03c7, code lost:
    
        r20 = java.lang.Integer.valueOf(r9.u());
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x03d4, code lost:
    
        r0.d("Property filter had no property name. Audience definition ignored. appId, audienceId, filterId", r3, r4, java.lang.String.valueOf(r20));
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x03d2, code lost:
    
        r20 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x025a, code lost:
    
        r13 = r0.v().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0266, code lost:
    
        if (r13.hasNext() == false) goto L188;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0272, code lost:
    
        if (((com.google.android.gms.internal.measurement.S3) r13.next()).t() != false) goto L196;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0274, code lost:
    
        r0 = r6.f9713X;
        g3.C1396q0.i(r0);
        r0.f9398a0.c(g3.X.K(r29), "Property filter with no ID. Audience definition ignored. appId, audienceId", java.lang.Integer.valueOf(r7));
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x028a, code lost:
    
        r13 = r0.y().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0296, code lost:
    
        r22 = r0;
        r0 = "filter_id";
        r23 = r1;
        r24 = r3;
        r3 = "app_id";
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x02a8, code lost:
    
        if (r13.hasNext() == false) goto L198;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x02aa, code lost:
    
        r14 = (com.google.android.gms.internal.measurement.M3) r13.next();
        r8.D();
        r8.C();
        F2.C.e(r29);
        F2.C.h(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x02c4, code lost:
    
        if (r14.v().isEmpty() == false) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x02fa, code lost:
    
        r25 = r7;
        r7 = r14.a();
        r26 = r9;
        r9 = new android.content.ContentValues();
        r9.put("app_id", r29);
        r9.put("audience_id", java.lang.Integer.valueOf(r25));
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0315, code lost:
    
        if (r14.t() == false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0317, code lost:
    
        r1 = java.lang.Integer.valueOf(r14.u());
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0321, code lost:
    
        r9.put("filter_id", r1);
        r9.put("event_name", r14.v());
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0331, code lost:
    
        if (r14.D() == false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0333, code lost:
    
        r0 = java.lang.Boolean.valueOf(r14.E());
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x033d, code lost:
    
        r9.put("session_scoped", r0);
        r9.put(com.google.firebase.messaging.Constants.ScionAnalytics.MessageType.DATA_MESSAGE, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x034f, code lost:
    
        if (r8.t0().insertWithOnConflict("event_filters", null, r9, 5) != (-1)) goto L199;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0351, code lost:
    
        r0 = r6.f9713X;
        g3.C1396q0.i(r0);
        r0.f9395X.b(g3.X.K(r29), "Failed to insert event filter (got -1). appId");
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0364, code lost:
    
        r0 = r22;
        r1 = r23;
        r3 = r24;
        r7 = r25;
        r9 = r26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0362, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0370, code lost:
    
        r1 = r6.f9713X;
        g3.C1396q0.i(r1);
        r1.f9395X.c(g3.X.K(r29), "Error storing event filter. appId", r0);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Q(java.lang.String r29, byte[] r30, java.lang.String r31, java.lang.String r32) {
        /*
            Method dump skipped, instructions count: 1568
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: g3.C1378k0.Q(java.lang.String, byte[], java.lang.String, java.lang.String):void");
    }

    public final boolean R(String str, String str2) {
        Boolean bool;
        C();
        I(str);
        if (AppEventsConstants.EVENT_PARAM_VALUE_YES.equals(g(str, "measurement.upload.blacklist_internal")) && T1.g0(str2)) {
            return true;
        }
        if (AppEventsConstants.EVENT_PARAM_VALUE_YES.equals(g(str, "measurement.upload.blacklist_public")) && T1.C0(str2)) {
            return true;
        }
        Map map = (Map) this.f9620X.get(str);
        if (map == null || (bool = (Boolean) map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final boolean S(String str, String str2) {
        Boolean bool;
        C();
        I(str);
        if ("ecommerce_purchase".equals(str2) || FirebaseAnalytics.Event.PURCHASE.equals(str2) || FirebaseAnalytics.Event.REFUND.equals(str2)) {
            return true;
        }
        Map map = (Map) this.f9621Y.get(str);
        if (map == null || (bool = (Boolean) map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final List T(String str) {
        C();
        I(str);
        return (List) this.f9622Z.get(str);
    }

    public final int U(String str, String str2) {
        Integer num;
        C();
        I(str);
        Map map = (Map) this.f9624b0.get(str);
        if (map == null || (num = (Integer) map.get(str2)) == null) {
            return 1;
        }
        return num.intValue();
    }

    public final boolean V(String str) {
        C();
        I(str);
        C1434e c1434e = this.f9619W;
        if (c1434e.get(str) != null) {
            return ((Set) c1434e.get(str)).contains("os_version") || ((Set) c1434e.get(str)).contains("device_info");
        }
        return false;
    }

    public final boolean W(String str) {
        C();
        I(str);
        C1434e c1434e = this.f9619W;
        return c1434e.get(str) != null && ((Set) c1434e.get(str)).contains("app_instance_id");
    }

    public final boolean X(String str, B0 b02) {
        C();
        I(str);
        X3 Y3 = Y(str);
        if (Y3 == null) {
            return false;
        }
        for (U3 u3 : Y3.t()) {
            if (b02 == N(u3.t())) {
                return u3.u() == 2;
            }
        }
        return false;
    }

    public final X3 Y(String str) {
        C();
        I(str);
        C0797c4 O5 = O(str);
        if (O5 == null || !O5.F()) {
            return null;
        }
        return O5.G();
    }

    @Override // g3.InterfaceC1362f
    public final String g(String str, String str2) {
        C();
        I(str);
        Map map = (Map) this.f9618V.get(str);
        if (map != null) {
            return (String) map.get(str2);
        }
        return null;
    }

    @Override // g3.G1
    public final void F() {
    }
}
