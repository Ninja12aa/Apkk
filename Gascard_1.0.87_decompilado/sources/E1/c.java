package E1;

import M1.A;
import M1.AbstractC0138j;
import M1.AbstractC0152y;
import M1.C0131c;
import M1.C0150w;
import M1.D;
import M1.EnumC0147t;
import M1.I;
import M1.J;
import O2.AbstractC0263k8;
import android.app.ActivityManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Process;
import android.preference.PreferenceManager;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver;
import com.google.android.libraries.barhopper.RecognitionOptions;
import io.sentry.android.ndk.SentryNdk;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import n4.C1488c;
import o4.C1501b;
import org.json.JSONException;
import org.json.JSONObject;
import u1.AbstractC1768c;
import u1.AbstractC1773h;
import u1.AbstractC1774i;
import u1.C1767b;
import u1.C1776k;
import u1.EnumC1775j;
import u1.EnumC1780o;
import v1.C1828a;
import v1.C1830c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f790H;

    public /* synthetic */ c(int i6) {
        this.f790H = i6;
    }

    /* JADX WARN: Code restructure failed: missing block: B:174:0x01f2, code lost:
    
        if ((java.lang.System.currentTimeMillis() - r9) >= 259200000) goto L158;
     */
    /* JADX WARN: Removed duplicated region for block: B:183:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0200 A[Catch: all -> 0x01c3, Exception -> 0x0221, TryCatch #19 {Exception -> 0x0221, all -> 0x01c3, blocks: (B:157:0x01a6, B:159:0x01b6, B:162:0x01bd, B:163:0x01ca, B:165:0x01d6, B:167:0x01dc, B:175:0x0217, B:180:0x01f6, B:181:0x01f9, B:185:0x0200, B:186:0x01c5, B:172:0x01e8), top: B:156:0x01a6, inners: #12 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        q qVar;
        Class b6;
        JSONObject jSONObject;
        String str;
        ArrayList arrayList = null;
        arrayList = null;
        r6 = null;
        r6 = null;
        Set e5 = null;
        G1.p pVar = null;
        r6 = null;
        r6 = null;
        G1.n nVar = null;
        ArrayList a6 = null;
        switch (this.f790H) {
            case 0:
                Context a7 = t1.s.a();
                ArrayList f2 = q.f(a7, e.f797g);
                if (f2.isEmpty()) {
                    Object obj = e.f797g;
                    if (!R1.a.b(q.class)) {
                        try {
                            ArrayList arrayList2 = new ArrayList();
                            if (obj != null && (b6 = (qVar = q.f874a).b(a7, "com.android.vending.billing.IInAppBillingService")) != null && qVar.c(b6, "getPurchaseHistory") != null) {
                                arrayList = qVar.a(qVar.d(a7, obj));
                            }
                            arrayList = arrayList2;
                        } catch (Throwable th) {
                            R1.a.a(th, q.class);
                        }
                    }
                    f2 = arrayList;
                }
                e.a(a7, f2, false);
                return;
            case 1:
                Context a8 = t1.s.a();
                e.a(a8, q.f(a8, e.f797g), false);
                Object obj2 = e.f797g;
                if (!R1.a.b(q.class)) {
                    try {
                        q qVar2 = q.f874a;
                        a6 = qVar2.a(qVar2.e(a8, obj2, "subs"));
                    } catch (Throwable th2) {
                        R1.a.a(th2, q.class);
                    }
                }
                e.a(a8, a6, true);
                return;
            case 2:
                t.d();
                return;
            case 3:
                if (G1.d.f1060g == null) {
                    SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(t1.s.a());
                    long j = defaultSharedPreferences.getLong("com.facebook.appevents.SessionInfo.sessionStartTime", 0L);
                    long j6 = defaultSharedPreferences.getLong("com.facebook.appevents.SessionInfo.sessionEndTime", 0L);
                    String string = defaultSharedPreferences.getString("com.facebook.appevents.SessionInfo.sessionId", null);
                    if (j != 0 && j6 != 0 && string != null) {
                        G1.n nVar2 = new G1.n(Long.valueOf(j), Long.valueOf(j6));
                        nVar2.f1079a = defaultSharedPreferences.getInt("com.facebook.appevents.SessionInfo.interruptionCount", 0);
                        SharedPreferences defaultSharedPreferences2 = PreferenceManager.getDefaultSharedPreferences(t1.s.a());
                        if (defaultSharedPreferences2.contains("com.facebook.appevents.SourceApplicationInfo.callingApplicationPackage")) {
                            pVar = new G1.p(0, defaultSharedPreferences2.getString("com.facebook.appevents.SourceApplicationInfo.callingApplicationPackage", null), defaultSharedPreferences2.getBoolean("com.facebook.appevents.SourceApplicationInfo.openedByApplink", false));
                        }
                        nVar2.f1084f = pVar;
                        nVar2.f1082d = Long.valueOf(System.currentTimeMillis());
                        UUID fromString = UUID.fromString(string);
                        G5.i.e("fromString(sessionIDStr)", fromString);
                        nVar2.f1083e = fromString;
                        nVar = nVar2;
                    }
                    G1.d.f1060g = nVar;
                    return;
                }
                return;
            case 4:
                H1.g gVar = H1.g.f1409a;
                if (!R1.a.b(H1.g.class)) {
                    try {
                        SharedPreferences sharedPreferences = t1.s.a().getSharedPreferences("com.facebook.internal.MODEL_STORE", 0);
                        String string2 = sharedPreferences.getString("models", null);
                        if (string2 != null && string2.length() != 0) {
                            jSONObject = new JSONObject(string2);
                            long j7 = sharedPreferences.getLong("model_request_timestamp", 0L);
                            if (C0150w.b(EnumC0147t.ModelRequest) && jSONObject.length() != 0 && !R1.a.b(gVar) && j7 != 0) {
                                try {
                                    break;
                                } catch (Throwable th3) {
                                    R1.a.a(th3, gVar);
                                }
                            }
                            jSONObject = gVar.c();
                            if (jSONObject == null) {
                                sharedPreferences.edit().putString("models", jSONObject.toString()).putLong("model_request_timestamp", System.currentTimeMillis()).apply();
                                gVar.a(jSONObject);
                                gVar.b();
                                return;
                            }
                            return;
                        }
                        jSONObject = new JSONObject();
                        long j72 = sharedPreferences.getLong("model_request_timestamp", 0L);
                        if (C0150w.b(EnumC0147t.ModelRequest)) {
                        }
                        jSONObject = gVar.c();
                        if (jSONObject == null) {
                        }
                    } catch (Exception unused) {
                        return;
                    } catch (Throwable th4) {
                        R1.a.a(th4, H1.g.class);
                        return;
                    }
                }
                return;
            case 5:
                if (!R1.a.b(H1.g.class)) {
                    try {
                        K1.d.a();
                        return;
                    } catch (Throwable th5) {
                        R1.a.a(th5, H1.g.class);
                        return;
                    }
                }
                return;
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                if (!R1.a.b(H1.g.class)) {
                    try {
                        if (!R1.a.b(F1.c.class)) {
                            try {
                                F1.c.f950b = true;
                                F1.c.f951c = AbstractC0152y.b("FBSDKFeatureIntegritySample", t1.s.b(), false);
                            } catch (Throwable th6) {
                                R1.a.a(th6, F1.c.class);
                            }
                        }
                        return;
                    } catch (Throwable th7) {
                        R1.a.a(th7, H1.g.class);
                        return;
                    }
                }
                return;
            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                if (!R1.a.b(K1.d.class)) {
                    try {
                        AtomicBoolean atomicBoolean = K1.d.f1639b;
                        if (!atomicBoolean.get()) {
                            atomicBoolean.set(true);
                            K1.d.f1638a.b();
                            return;
                        }
                        return;
                    } catch (Throwable th8) {
                        R1.a.a(th8, K1.d.class);
                        return;
                    }
                }
                return;
            case 8:
                AtomicBoolean atomicBoolean2 = J.f2008c;
                if (!R1.a.b(J.class)) {
                    try {
                        try {
                            Iterator it = J.f2007b.iterator();
                            while (it.hasNext()) {
                                ((I) it.next()).a(true);
                            }
                            atomicBoolean2.set(false);
                            return;
                        } catch (Throwable th9) {
                            atomicBoolean2.set(false);
                            throw th9;
                        }
                    } catch (Throwable th10) {
                        R1.a.a(th10, J.class);
                        return;
                    }
                }
                return;
            case 9:
                if (!R1.a.b(P1.a.class)) {
                    try {
                        Object systemService = t1.s.a().getSystemService("activity");
                        G5.i.d("null cannot be cast to non-null type android.app.ActivityManager", systemService);
                        P1.a.a((ActivityManager) systemService);
                        return;
                    } catch (Exception unused2) {
                        return;
                    } catch (Throwable th11) {
                        R1.a.a(th11, P1.a.class);
                        return;
                    }
                }
                return;
            case 10:
                int i6 = AlarmManagerSchedulerBroadcastReceiver.f6477a;
                return;
            case 11:
                io.sentry.android.core.internal.util.e.f9265b = Process.myTid();
                return;
            case 12:
                SentryNdk.a();
                return;
            case 13:
                return;
            case 14:
                AbstractC1768c.a();
                return;
            case 15:
                if (!R1.a.b(AbstractC1773h.class)) {
                    try {
                        AbstractC1773h.f13452c = null;
                        String str2 = C1776k.f13454c;
                        if (C1501b.l() != EnumC1775j.EXPLICIT_ONLY) {
                            AbstractC1773h.d(EnumC1780o.TIMER);
                            return;
                        }
                        return;
                    } catch (Throwable th12) {
                        R1.a.a(th12, AbstractC1773h.class);
                        return;
                    }
                }
                return;
            case RecognitionOptions.DATA_MATRIX /* 16 */:
                if (!R1.a.b(AbstractC1773h.class)) {
                    try {
                        AbstractC1774i.a(AbstractC1773h.f13450a);
                        AbstractC1773h.f13450a = new C1488c();
                        return;
                    } catch (Throwable th13) {
                        R1.a.a(th13, AbstractC1773h.class);
                        return;
                    }
                }
                return;
            case 17:
                HashSet hashSet = new HashSet();
                C1488c c1488c = AbstractC1773h.f13450a;
                if (!R1.a.b(AbstractC1773h.class)) {
                    try {
                        e5 = AbstractC1773h.f13450a.e();
                    } catch (Throwable th14) {
                        R1.a.a(th14, AbstractC1773h.class);
                    }
                }
                Iterator it2 = e5.iterator();
                while (it2.hasNext()) {
                    hashSet.add(((C1767b) it2.next()).f13433H);
                }
                Iterator it3 = hashSet.iterator();
                while (it3.hasNext()) {
                    D.k((String) it3.next(), true);
                }
                return;
            default:
                if (!R1.a.b(C1828a.class)) {
                    try {
                        C0131c a9 = AbstractC0138j.a(t1.s.a());
                        if (a9 == null || !a9.f2055e) {
                            C1828a c1828a = C1828a.f13692a;
                            if (!R1.a.b(c1828a)) {
                                try {
                                    A k6 = D.k(t1.s.b(), false);
                                    if (k6 != null && (str = k6.j) != null) {
                                        try {
                                            C1830c.a().clear();
                                            AbstractC0263k8.a(new JSONObject(str));
                                        } catch (JSONException unused3) {
                                        }
                                    }
                                } catch (Throwable th15) {
                                    R1.a.a(th15, c1828a);
                                }
                            }
                            C1828a.f13693b = true;
                            return;
                        }
                        return;
                    } catch (Throwable th16) {
                        R1.a.a(th16, C1828a.class);
                        return;
                    }
                }
                return;
        }
    }

    private final void a() {
    }
}
