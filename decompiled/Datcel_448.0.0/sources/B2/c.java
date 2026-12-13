package B2;

import J2.AbstractC0082i;
import J2.AbstractC0093u;
import J2.C;
import J2.C0076c;
import J2.C0091s;
import J2.C0094v;
import J2.C0097y;
import J2.E;
import J2.EnumC0090q;
import android.app.ActivityManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver;
import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.parser.AbstractExternalProcessParser;
import org.apache.tika.utils.ProcessUtils;
import org.json.JSONException;
import org.json.JSONObject;
import p7.C1073K;
import r2.AbstractC1189c;
import r2.AbstractC1194h;
import r2.AbstractC1195i;
import r2.C1188b;
import r2.C1196j;
import s2.C1233a;
import s2.C1235c;

/* loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f313a;

    public /* synthetic */ c(int i9) {
        this.f313a = i9;
    }

    /* JADX WARN: Code restructure failed: missing block: B:177:0x01ec, code lost:
    
        if ((java.lang.System.currentTimeMillis() - r8) >= 259200000) goto L159;
     */
    /* JADX WARN: Removed duplicated region for block: B:186:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x01fa A[Catch: all -> 0x01bb, Exception -> 0x021b, TryCatch #18 {Exception -> 0x021b, all -> 0x01bb, blocks: (B:159:0x019e, B:161:0x01ae, B:164:0x01b5, B:165:0x01c2, B:168:0x01d0, B:170:0x01d6, B:178:0x0211, B:183:0x01f0, B:184:0x01f3, B:188:0x01fa, B:189:0x01bd), top: B:158:0x019e }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        r rVar;
        Class b9;
        JSONObject jSONObject;
        boolean b10;
        String str;
        ArrayList arrayList = null;
        arrayList = null;
        r5 = null;
        r5 = null;
        Set f9 = null;
        r5 = null;
        r5 = null;
        D2.n nVar = null;
        ArrayList a2 = null;
        int i9 = 0;
        switch (this.f313a) {
            case 0:
                Context a4 = q2.s.a();
                ArrayList f10 = r.f(a4, e.f320g);
                if (f10.isEmpty()) {
                    Object obj = e.f320g;
                    if (!O2.a.b(r.class)) {
                        try {
                            ArrayList arrayList2 = new ArrayList();
                            if (obj != null && (b9 = (rVar = r.f398a).b(a4, "com.android.vending.billing.IInAppBillingService")) != null && rVar.c(b9, "getPurchaseHistory") != null) {
                                arrayList = rVar.a(rVar.d(a4, obj));
                            }
                            arrayList = arrayList2;
                        } catch (Throwable th) {
                            O2.a.a(th, r.class);
                        }
                    }
                    f10 = arrayList;
                }
                e.a(a4, f10, false);
                return;
            case 1:
                Context a6 = q2.s.a();
                e.a(a6, r.f(a6, e.f320g), false);
                Object obj2 = e.f320g;
                if (!O2.a.b(r.class)) {
                    try {
                        r rVar2 = r.f398a;
                        a2 = rVar2.a(rVar2.e(a6, obj2, "subs"));
                    } catch (Throwable th2) {
                        O2.a.a(th2, r.class);
                    }
                }
                e.a(a6, a2, true);
                return;
            case 2:
                t.d();
                return;
            case 3:
                if (D2.d.f1392g == null) {
                    SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(q2.s.a());
                    long j9 = defaultSharedPreferences.getLong("com.facebook.appevents.SessionInfo.sessionStartTime", 0L);
                    long j10 = defaultSharedPreferences.getLong("com.facebook.appevents.SessionInfo.sessionEndTime", 0L);
                    String string = defaultSharedPreferences.getString("com.facebook.appevents.SessionInfo.sessionId", null);
                    if (j9 != 0 && j10 != 0 && string != null) {
                        D2.n nVar2 = new D2.n(Long.valueOf(j9), Long.valueOf(j10));
                        nVar2.f1414a = defaultSharedPreferences.getInt("com.facebook.appevents.SessionInfo.interruptionCount", 0);
                        SharedPreferences defaultSharedPreferences2 = PreferenceManager.getDefaultSharedPreferences(q2.s.a());
                        nVar2.f1419f = defaultSharedPreferences2.contains("com.facebook.appevents.SourceApplicationInfo.callingApplicationPackage") ? new D2.p(defaultSharedPreferences2.getString("com.facebook.appevents.SourceApplicationInfo.callingApplicationPackage", null), defaultSharedPreferences2.getBoolean("com.facebook.appevents.SourceApplicationInfo.openedByApplink", false), i9) : null;
                        nVar2.f1417d = Long.valueOf(System.currentTimeMillis());
                        UUID fromString = UUID.fromString(string);
                        kotlin.jvm.internal.k.e(fromString, "fromString(sessionIDStr)");
                        nVar2.f1418e = fromString;
                        nVar = nVar2;
                    }
                    D2.d.f1392g = nVar;
                    return;
                }
                return;
            case 4:
                if (O2.a.b(E2.d.class)) {
                    return;
                }
                try {
                    SharedPreferences sharedPreferences = q2.s.a().getSharedPreferences("com.facebook.internal.MODEL_STORE", 0);
                    String string2 = sharedPreferences.getString("models", null);
                    if (string2 != null && string2.length() != 0) {
                        jSONObject = new JSONObject(string2);
                        long j11 = sharedPreferences.getLong("model_request_timestamp", 0L);
                        b10 = C0091s.b(EnumC0090q.ModelRequest);
                        E2.d dVar = E2.d.f2045a;
                        if (b10 && jSONObject.length() != 0 && !O2.a.b(dVar) && j11 != 0) {
                            try {
                                break;
                            } catch (Throwable th3) {
                                O2.a.a(th3, dVar);
                            }
                        }
                        jSONObject = dVar.c();
                        if (jSONObject != null) {
                            return;
                        }
                        sharedPreferences.edit().putString("models", jSONObject.toString()).putLong("model_request_timestamp", System.currentTimeMillis()).apply();
                        dVar.a(jSONObject);
                        dVar.b();
                        return;
                    }
                    jSONObject = new JSONObject();
                    long j112 = sharedPreferences.getLong("model_request_timestamp", 0L);
                    b10 = C0091s.b(EnumC0090q.ModelRequest);
                    E2.d dVar2 = E2.d.f2045a;
                    if (b10) {
                    }
                    jSONObject = dVar2.c();
                    if (jSONObject != null) {
                    }
                } catch (Exception unused) {
                    return;
                } catch (Throwable th4) {
                    O2.a.a(th4, E2.d.class);
                    return;
                }
                break;
            case 5:
                if (O2.a.b(E2.d.class)) {
                    return;
                }
                try {
                    H2.d.a();
                    return;
                } catch (Throwable th5) {
                    O2.a.a(th5, E2.d.class);
                    return;
                }
            case 6:
                if (O2.a.b(E2.d.class)) {
                    return;
                }
                try {
                    if (O2.a.b(C2.c.class)) {
                        return;
                    }
                    try {
                        C2.c.f1058b = true;
                        C2.c.f1059c = AbstractC0093u.b("FBSDKFeatureIntegritySample", q2.s.b(), false);
                        return;
                    } catch (Throwable th6) {
                        O2.a.a(th6, C2.c.class);
                        return;
                    }
                } catch (Throwable th7) {
                    O2.a.a(th7, E2.d.class);
                    return;
                }
            case 7:
                if (O2.a.b(H2.d.class)) {
                    return;
                }
                try {
                    AtomicBoolean atomicBoolean = H2.d.f2829b;
                    if (atomicBoolean.get()) {
                        return;
                    }
                    atomicBoolean.set(true);
                    H2.d.f2828a.b();
                    return;
                } catch (Throwable th8) {
                    O2.a.a(th8, H2.d.class);
                    return;
                }
            case 8:
                AtomicBoolean atomicBoolean2 = E.f3481c;
                if (O2.a.b(E.class)) {
                    return;
                }
                try {
                    try {
                        Iterator it = E.f3480b.iterator();
                        while (it.hasNext()) {
                            ((C) it.next()).a(true);
                        }
                        atomicBoolean2.set(false);
                        return;
                    } catch (Throwable th9) {
                        atomicBoolean2.set(false);
                        throw th9;
                    }
                } catch (Throwable th10) {
                    O2.a.a(th10, E.class);
                    return;
                }
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                if (O2.a.b(M2.a.class)) {
                    return;
                }
                try {
                    Object systemService = q2.s.a().getSystemService("activity");
                    kotlin.jvm.internal.k.d(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
                    M2.a.a((ActivityManager) systemService);
                    return;
                } catch (Exception unused2) {
                    return;
                } catch (Throwable th11) {
                    O2.a.a(th11, M2.a.class);
                    return;
                }
            case 10:
                int i10 = AlarmManagerSchedulerBroadcastReceiver.f9906a;
                return;
            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                AbstractExternalProcessParser.lambda$static$0();
                return;
            case 12:
                ProcessUtils.lambda$static$0();
                return;
            case 13:
                AbstractC1189c.a();
                return;
            case 14:
                if (O2.a.b(AbstractC1194h.class)) {
                    return;
                }
                try {
                    AbstractC1194h.f15688c = null;
                    String str2 = C1196j.f15690c;
                    if (C1073K.o() != 2) {
                        AbstractC1194h.d(2);
                        return;
                    }
                    return;
                } catch (Throwable th12) {
                    O2.a.a(th12, AbstractC1194h.class);
                    return;
                }
            case 15:
                if (O2.a.b(AbstractC1194h.class)) {
                    return;
                }
                try {
                    AbstractC1195i.p(AbstractC1194h.f15686a);
                    AbstractC1194h.f15686a = new P6.c(3);
                    return;
                } catch (Throwable th13) {
                    O2.a.a(th13, AbstractC1194h.class);
                    return;
                }
            case 16:
                HashSet hashSet = new HashSet();
                P6.c cVar = AbstractC1194h.f15686a;
                if (!O2.a.b(AbstractC1194h.class)) {
                    try {
                        f9 = AbstractC1194h.f15686a.f();
                    } catch (Throwable th14) {
                        O2.a.a(th14, AbstractC1194h.class);
                    }
                }
                Iterator it2 = f9.iterator();
                while (it2.hasNext()) {
                    hashSet.add(((C1188b) it2.next()).f15670a);
                }
                Iterator it3 = hashSet.iterator();
                while (it3.hasNext()) {
                    C0097y.k((String) it3.next(), true);
                }
                return;
            default:
                if (O2.a.b(C1233a.class)) {
                    return;
                }
                try {
                    C0076c b11 = AbstractC0082i.b(q2.s.a());
                    if (b11 == null || !b11.f3549e) {
                        C1233a c1233a = C1233a.f15976a;
                        if (!O2.a.b(c1233a)) {
                            try {
                                C0094v k2 = C0097y.k(q2.s.b(), false);
                                if (k2 != null && (str = k2.f3635j) != null) {
                                    try {
                                        C1235c.a().clear();
                                        x.g(new JSONObject(str));
                                    } catch (JSONException unused3) {
                                    }
                                }
                            } catch (Throwable th15) {
                                O2.a.a(th15, c1233a);
                            }
                        }
                        C1233a.f15977b = true;
                        return;
                    }
                    return;
                } catch (Throwable th16) {
                    O2.a.a(th16, C1233a.class);
                    return;
                }
        }
    }
}
