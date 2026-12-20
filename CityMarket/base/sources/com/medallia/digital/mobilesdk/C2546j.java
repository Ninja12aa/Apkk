package com.medallia.digital.mobilesdk;

import java.security.SecureRandom;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2546j {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f24872f = "md_";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f24873g = "md_android_";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f24874h = 101;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private C2540i f24875a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private HashMap<String, Object> f24876b = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f24877c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f24878d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f24879e;

    private String a(JSONObject jSONObject, String str) {
        try {
            return (str.contains(f24872f) && jSONObject != null && jSONObject.has("addOsType") && jSONObject.get("addOsType") != null && (jSONObject.get("addOsType") instanceof Boolean) && jSONObject.getBoolean("addOsType")) ? str.replace(f24872f, f24873g) : str;
        } catch (JSONException e10) {
            J1.c(e10.getMessage());
            return str;
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00d8  */
    /* JADX WARN: Failed to clean up code after switch over string restore
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r13v1 java.lang.String, still in use, count: 1, list:
      (r13v1 java.lang.String) from 0x0190: MOVE (r13v2 java.lang.String) = (r13v1 java.lang.String) A[Catch: Exception -> 0x0064]
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
    	at jadx.core.utils.InsnRemover.removeAllMarked(InsnRemover.java:276)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.replaceWithMergedSwitch(SwitchOverStringVisitor.java:354)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:111)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:72)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:140)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:47)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:66)
     */
    /* JADX WARN: Incorrect condition in loop: B:78:0x0188 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private org.json.JSONObject a(org.json.JSONObject r11, com.medallia.digital.mobilesdk.B0 r12, com.medallia.digital.mobilesdk.GroupType r13) {
        /*
            Method dump skipped, instruction units count: 590
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.medallia.digital.mobilesdk.C2546j.a(org.json.JSONObject, com.medallia.digital.mobilesdk.B0, com.medallia.digital.mobilesdk.GroupType):org.json.JSONObject");
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0056 A[Catch: JSONException -> 0x0054, TRY_LEAVE, TryCatch #0 {JSONException -> 0x0054, blocks: (B:11:0x0028, B:13:0x002e, B:15:0x0034, B:17:0x003c, B:19:0x0042, B:22:0x0056), top: B:32:0x0028 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:22:0x0056, please report this as an issue */
    private JSONObject a(JSONObject jSONObject, JSONObject jSONObject2) {
        String strA;
        if (jSONObject2 == null) {
            return null;
        }
        JSONObject jSONObject3 = new JSONObject();
        Iterator<String> itKeys = jSONObject2.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (next.contains(f24872f)) {
                strA = a(jSONObject, next);
            } else if (jSONObject != null) {
                try {
                    if (jSONObject.has("addOsType") && jSONObject.get("addOsType") != null && (jSONObject.get("addOsType") instanceof Boolean) && jSONObject.getBoolean("addOsType")) {
                        strA = f24873g + next;
                    } else {
                        strA = f24872f + next;
                    }
                } catch (JSONException e10) {
                    J1.c(e10.getMessage());
                    strA = "";
                }
            } else {
                strA = f24872f + next;
            }
            try {
                jSONObject3.put(strA, jSONObject2.get(next));
            } catch (JSONException e11) {
                J1.c(e11.getMessage());
            }
        }
        return jSONObject3;
    }

    private void a(int i10) {
        if (!this.f24877c) {
            this.f24878d = true;
            J1.e("Sampling events mechanism is disabled");
            return;
        }
        J1.e("Sampling events mechanism is enabled");
        if (i10 == 0) {
            this.f24878d = false;
            J1.b("Sampling events mechanism shouldCollectEvents:false, samplePercent:0");
        } else {
            int iNextInt = new SecureRandom().nextInt(101);
            this.f24878d = i10 >= iNextInt;
            J1.b("Sampling events mechanism shouldCollectEvents: " + this.f24878d + ", samplePercent: " + i10 + ", random: " + iNextInt);
        }
        CollectorsInfrastructure.getInstance().setIsSessionSampledEventsCollector(this.f24878d);
        CollectorsInfrastructure.getInstance().setSessionPercentageSampledEventsCollector(i10);
    }

    public C2552k A(JSONObject jSONObject) {
        C2540i c2540i = this.f24875a;
        if (c2540i == null || c2540i.b() == null || !a(this.f24875a.b().D())) {
            return null;
        }
        B0 b0D = this.f24875a.b().D();
        GroupType groupType = GroupType.feedback;
        return new C2552k(this.f24875a.b().D().a(), a(jSONObject, b0D, groupType), groupType, Lifetime.Session);
    }

    public C2552k B(JSONObject jSONObject) {
        C2540i c2540i = this.f24875a;
        if (c2540i == null || c2540i.b() == null || !a(this.f24875a.b().E())) {
            return null;
        }
        B0 b0E = this.f24875a.b().E();
        GroupType groupType = GroupType.feedback;
        return new C2552k(this.f24875a.b().E().a(), a(jSONObject, b0E, groupType), groupType, Lifetime.Session);
    }

    public C2552k C(JSONObject jSONObject) {
        C2540i c2540i = this.f24875a;
        if (c2540i == null || c2540i.b() == null || !a(this.f24875a.b().F())) {
            return null;
        }
        B0 b0F = this.f24875a.b().F();
        GroupType groupType = GroupType.feedback;
        return new C2552k(this.f24875a.b().F().a(), a(jSONObject, b0F, groupType), groupType, Lifetime.Session);
    }

    public C2552k D(JSONObject jSONObject) {
        C2540i c2540i = this.f24875a;
        if (c2540i == null || c2540i.b() == null || !a(this.f24875a.b().G())) {
            return null;
        }
        B0 b0G = this.f24875a.b().G();
        GroupType groupType = GroupType.feedback;
        return new C2552k(this.f24875a.b().G().a(), a(jSONObject, b0G, groupType), groupType, Lifetime.Session);
    }

    public C2552k E(JSONObject jSONObject) {
        C2540i c2540i = this.f24875a;
        if (c2540i == null || c2540i.b() == null || !a(this.f24875a.b().H())) {
            return null;
        }
        B0 b0H = this.f24875a.b().H();
        GroupType groupType = GroupType.feedback;
        return new C2552k(this.f24875a.b().H().a(), a(jSONObject, b0H, groupType), groupType, Lifetime.Session);
    }

    public C2552k F(JSONObject jSONObject) {
        C2540i c2540i = this.f24875a;
        if (c2540i == null || c2540i.b() == null || !a(this.f24875a.b().I())) {
            return null;
        }
        B0 b0I = this.f24875a.b().I();
        GroupType groupType = GroupType.feedback;
        return new C2552k(this.f24875a.b().I().a(), a(jSONObject, b0I, groupType), groupType, Lifetime.Session);
    }

    public C2552k G(JSONObject jSONObject) {
        C2540i c2540i = this.f24875a;
        if (c2540i == null || c2540i.b() == null || !a(this.f24875a.b().J())) {
            return null;
        }
        B0 b0J = this.f24875a.b().J();
        GroupType groupType = GroupType.feedback;
        return new C2552k(this.f24875a.b().J().a(), a(jSONObject, b0J, groupType), groupType, Lifetime.Session);
    }

    public C2552k H(JSONObject jSONObject) {
        C2540i c2540i = this.f24875a;
        if (c2540i == null || c2540i.b() == null || !a(this.f24875a.b().K())) {
            return null;
        }
        B0 b0K = this.f24875a.b().K();
        GroupType groupType = GroupType.feedback;
        return new C2552k(this.f24875a.b().K().a(), a(jSONObject, b0K, groupType), groupType, Lifetime.Session);
    }

    public C2552k I(JSONObject jSONObject) {
        C2540i c2540i = this.f24875a;
        if (c2540i == null || c2540i.b() == null || !a(this.f24875a.b().L())) {
            return null;
        }
        B0 b0L = this.f24875a.b().L();
        GroupType groupType = GroupType.api;
        return new C2552k(this.f24875a.b().L().a(), a(jSONObject, b0L, groupType), groupType, Lifetime.Application);
    }

    public C2552k J(JSONObject jSONObject) {
        C2540i c2540i = this.f24875a;
        if (c2540i == null || c2540i.b() == null || !a(this.f24875a.b().N())) {
            return null;
        }
        B0 b0N = this.f24875a.b().N();
        GroupType groupType = GroupType.internalSdk;
        return new C2552k(this.f24875a.b().N().a(), a(jSONObject, b0N, groupType), groupType, Lifetime.Session);
    }

    public C2552k K(JSONObject jSONObject) {
        C2540i c2540i = this.f24875a;
        if (c2540i == null || c2540i.b() == null || !a(this.f24875a.b().O())) {
            return null;
        }
        B0 b0O = this.f24875a.b().O();
        GroupType groupType = GroupType.internalSdk;
        return new C2552k(this.f24875a.b().O().a(), a(jSONObject, b0O, groupType), groupType, Lifetime.Session);
    }

    public C2552k L(JSONObject jSONObject) {
        C2540i c2540i = this.f24875a;
        if (c2540i == null || c2540i.b() == null || !a(this.f24875a.b().P())) {
            return null;
        }
        B0 b0P = this.f24875a.b().P();
        GroupType groupType = GroupType.internalSdk;
        return new C2552k(this.f24875a.b().P().a(), a(jSONObject, b0P, groupType), groupType, Lifetime.Session);
    }

    public C2552k M(JSONObject jSONObject) {
        C2540i c2540i = this.f24875a;
        if (c2540i == null || c2540i.b() == null || !a(this.f24875a.b().Q())) {
            return null;
        }
        B0 b0Q = this.f24875a.b().Q();
        GroupType groupType = GroupType.internalSdk;
        return new C2552k(this.f24875a.b().Q().a(), a(jSONObject, b0Q, groupType), groupType, Lifetime.Session);
    }

    public C2552k N(JSONObject jSONObject) {
        C2540i c2540i = this.f24875a;
        if (c2540i == null || c2540i.b() == null || !a(this.f24875a.b().R())) {
            return null;
        }
        B0 b0R = this.f24875a.b().R();
        GroupType groupType = GroupType.internalSdk;
        return new C2552k(this.f24875a.b().R().a(), a(jSONObject, b0R, groupType), groupType, Lifetime.Session);
    }

    public C2552k O(JSONObject jSONObject) {
        C2540i c2540i = this.f24875a;
        if (c2540i == null || c2540i.b() == null || !a(this.f24875a.b().S())) {
            return null;
        }
        B0 b0S = this.f24875a.b().S();
        GroupType groupType = GroupType.appRating;
        return new C2552k(this.f24875a.b().S().a(), a(jSONObject, b0S, groupType), groupType, Lifetime.Session);
    }

    public C2552k P(JSONObject jSONObject) {
        C2540i c2540i = this.f24875a;
        if (c2540i == null || c2540i.b() == null || !a(this.f24875a.b().T())) {
            return null;
        }
        B0 b0T = this.f24875a.b().T();
        GroupType groupType = GroupType.appRating;
        return new C2552k(this.f24875a.b().T().a(), a(jSONObject, b0T, groupType), groupType, Lifetime.Session);
    }

    public C2552k Q(JSONObject jSONObject) {
        C2540i c2540i = this.f24875a;
        if (c2540i == null || c2540i.b() == null || !a(this.f24875a.b().U())) {
            return null;
        }
        B0 b0U = this.f24875a.b().U();
        GroupType groupType = GroupType.appRating;
        return new C2552k(this.f24875a.b().U().a(), a(jSONObject, b0U, groupType), groupType, Lifetime.Session);
    }

    public C2552k R(JSONObject jSONObject) {
        C2540i c2540i = this.f24875a;
        if (c2540i == null || c2540i.b() == null || !a(this.f24875a.b().V())) {
            return null;
        }
        B0 b0V = this.f24875a.b().V();
        GroupType groupType = GroupType.appRating;
        return new C2552k(this.f24875a.b().V().a(), a(jSONObject, b0V, groupType), groupType, Lifetime.Session);
    }

    public C2552k S(JSONObject jSONObject) {
        C2540i c2540i = this.f24875a;
        if (c2540i == null || c2540i.b() == null || !a(this.f24875a.b().W())) {
            return null;
        }
        B0 b0W = this.f24875a.b().W();
        GroupType groupType = GroupType.appRating;
        return new C2552k(this.f24875a.b().W().a(), a(jSONObject, b0W, groupType), groupType, Lifetime.Session);
    }

    public C2552k T(JSONObject jSONObject) {
        C2540i c2540i = this.f24875a;
        if (c2540i == null || c2540i.b() == null || !a(this.f24875a.b().X())) {
            return null;
        }
        B0 b0X = this.f24875a.b().X();
        GroupType groupType = GroupType.internalSdk;
        return new C2552k(this.f24875a.b().X().a(), a(jSONObject, b0X, groupType), groupType, Lifetime.Session);
    }

    public C2552k U(JSONObject jSONObject) {
        C2540i c2540i = this.f24875a;
        if (c2540i == null || c2540i.b() == null || !a(this.f24875a.b().Y())) {
            return null;
        }
        B0 b0Y = this.f24875a.b().Y();
        GroupType groupType = GroupType.internalSdk;
        return new C2552k(this.f24875a.b().Y().a(), a(jSONObject, b0Y, groupType), groupType, Lifetime.Session);
    }

    public C2552k V(JSONObject jSONObject) {
        C2540i c2540i = this.f24875a;
        if (c2540i == null || c2540i.b() == null || !a(this.f24875a.b().Z())) {
            return null;
        }
        B0 b0Z = this.f24875a.b().Z();
        GroupType groupType = GroupType.internalSdk;
        return new C2552k(this.f24875a.b().Z().a(), a(jSONObject, b0Z, groupType), groupType, Lifetime.Session);
    }

    public C2552k W(JSONObject jSONObject) {
        C2540i c2540i = this.f24875a;
        if (c2540i == null || c2540i.b() == null || !a(this.f24875a.b().a0())) {
            return null;
        }
        B0 b0A0 = this.f24875a.b().a0();
        GroupType groupType = GroupType.internalSdk;
        return new C2552k(this.f24875a.b().a0().a(), a(jSONObject, b0A0, groupType), groupType, Lifetime.Session);
    }

    public C2552k X(JSONObject jSONObject) {
        C2540i c2540i = this.f24875a;
        if (c2540i == null || c2540i.b() == null || !a(this.f24875a.b().b0())) {
            return null;
        }
        B0 b10 = this.f24875a.b().b0();
        GroupType groupType = GroupType.api;
        return new C2552k(this.f24875a.b().b0().a(), a(jSONObject, b10, groupType), groupType, Lifetime.Application);
    }

    public C2552k Y(JSONObject jSONObject) {
        C2540i c2540i = this.f24875a;
        if (c2540i == null || c2540i.b() == null || !a(this.f24875a.b().c0())) {
            return null;
        }
        B0 b0C0 = this.f24875a.b().c0();
        GroupType groupType = GroupType.internalSdk;
        return new C2552k(this.f24875a.b().c0().a(), a(jSONObject, b0C0, groupType), groupType, Lifetime.Session);
    }

    public C2552k Z(JSONObject jSONObject) {
        C2540i c2540i = this.f24875a;
        if (c2540i == null || c2540i.b() == null || !a(this.f24875a.b().d0())) {
            return null;
        }
        B0 b0D0 = this.f24875a.b().d0();
        GroupType groupType = GroupType.internalSdk;
        return new C2552k(this.f24875a.b().d0().a(), a(jSONObject, b0D0, groupType), groupType, Lifetime.Application);
    }

    public C2552k a() {
        C2540i c2540i = this.f24875a;
        if (c2540i == null || c2540i.b() == null || !a(this.f24875a.b().m())) {
            return null;
        }
        return new C2552k(this.f24875a.b().m().a(), a((JSONObject) null, this.f24875a.b().m(), GroupType.feedback), GroupType.api, Lifetime.Application);
    }

    public C2552k a(JSONObject jSONObject) {
        C2540i c2540i = this.f24875a;
        if (c2540i == null || c2540i.b() == null || !a(this.f24875a.b().a())) {
            return null;
        }
        B0 b0A = this.f24875a.b().a();
        GroupType groupType = GroupType.internalSdk;
        return new C2552k(this.f24875a.b().a().a(), a(jSONObject, b0A, groupType), groupType, Lifetime.Session);
    }

    public C2552k a(JSONObject jSONObject, String str, long j10) {
        C2540i c2540i = this.f24875a;
        if (c2540i == null || c2540i.b() == null || !a(this.f24875a.b().M())) {
            return null;
        }
        B0 b0M = this.f24875a.b().M();
        GroupType groupType = GroupType.error;
        return new C2552k(a(jSONObject, b0M, groupType), groupType, Lifetime.Session, this.f24875a.b().M().a(), str, j10);
    }

    public void a(C2540i c2540i, HashMap<String, Object> map, boolean z10, C2615v0 c2615v0) {
        int iIntValue;
        this.f24875a = c2540i;
        this.f24876b = map;
        this.f24879e = z10;
        if (!z10 || c2615v0 == null) {
            iIntValue = 0;
        } else {
            this.f24877c = c2615v0.d();
            iIntValue = c2615v0.c().intValue();
            J1.e("Sampling events configuration set");
        }
        a(iIntValue);
    }

    public boolean a(B0 b10) {
        if (b10 == null || !this.f24879e) {
            J1.e("shouldReportAnalytics: false");
            return false;
        }
        if (this.f24877c && b10.d()) {
            J1.e("shouldReportAnalytics event: " + b10.a() + " shouldCollectEvents: " + this.f24878d);
            return this.f24878d;
        }
        J1.e("shouldReportAnalytics event: " + b10.a() + " isAnalyticsEnabled: " + b10.c());
        return b10.c();
    }

    public C2552k a0(JSONObject jSONObject) {
        C2540i c2540i = this.f24875a;
        if (c2540i == null || c2540i.b() == null || !a(this.f24875a.b().f0())) {
            return null;
        }
        B0 b0F0 = this.f24875a.b().f0();
        GroupType groupType = GroupType.callback;
        return new C2552k(this.f24875a.b().f0().a(), a(jSONObject, b0F0, groupType), groupType, Lifetime.Session);
    }

    public C2552k b() {
        C2540i c2540i = this.f24875a;
        if (c2540i == null || c2540i.b() == null || !a(this.f24875a.b().n())) {
            return null;
        }
        B0 b0N = this.f24875a.b().n();
        GroupType groupType = GroupType.api;
        return new C2552k(this.f24875a.b().n().a(), a((JSONObject) null, b0N, groupType), groupType, Lifetime.Application);
    }

    public C2552k b(JSONObject jSONObject) {
        C2540i c2540i = this.f24875a;
        if (c2540i == null || c2540i.b() == null || !a(this.f24875a.b().b())) {
            return null;
        }
        B0 b0B = this.f24875a.b().b();
        GroupType groupType = GroupType.api;
        return new C2552k(this.f24875a.b().b().a(), a(jSONObject, b0B, groupType), groupType, Lifetime.Session);
    }

    public C2552k b0(JSONObject jSONObject) {
        C2540i c2540i = this.f24875a;
        if (c2540i == null || c2540i.b() == null || !a(this.f24875a.b().h0())) {
            return null;
        }
        B0 b0H0 = this.f24875a.b().h0();
        GroupType groupType = GroupType.api;
        return new C2552k(this.f24875a.b().h0().a(), a(jSONObject, b0H0, groupType), groupType, Lifetime.Application);
    }

    public C2552k c() {
        C2540i c2540i = this.f24875a;
        if (c2540i == null || c2540i.b() == null || !a(this.f24875a.b().x())) {
            return null;
        }
        B0 b0X = this.f24875a.b().x();
        GroupType groupType = GroupType.api;
        return new C2552k(this.f24875a.b().x().a(), a((JSONObject) null, b0X, groupType), groupType, Lifetime.Session);
    }

    public C2552k c(JSONObject jSONObject) {
        C2540i c2540i = this.f24875a;
        if (c2540i == null || c2540i.b() == null || !a(this.f24875a.b().c())) {
            return null;
        }
        B0 b0C = this.f24875a.b().c();
        GroupType groupType = GroupType.callback;
        return new C2552k(this.f24875a.b().c().a(), a(jSONObject, b0C, groupType), groupType, Lifetime.Session);
    }

    public C2552k c0(JSONObject jSONObject) {
        C2540i c2540i = this.f24875a;
        if (c2540i == null || c2540i.b() == null || !a(this.f24875a.b().i0())) {
            return null;
        }
        B0 b0I0 = this.f24875a.b().i0();
        GroupType groupType = GroupType.api;
        return new C2552k(this.f24875a.b().i0().a(), a(jSONObject, b0I0, groupType), groupType, Lifetime.Application);
    }

    public C2552k d() {
        C2540i c2540i = this.f24875a;
        if (c2540i == null || c2540i.b() == null || !a(this.f24875a.b().e0())) {
            return null;
        }
        B0 b0E0 = this.f24875a.b().e0();
        GroupType groupType = GroupType.api;
        return new C2552k(this.f24875a.b().e0().a(), a((JSONObject) null, b0E0, groupType), groupType, Lifetime.Application);
    }

    public C2552k d(JSONObject jSONObject) {
        C2540i c2540i = this.f24875a;
        if (c2540i == null || c2540i.b() == null || !a(this.f24875a.b().d())) {
            return null;
        }
        B0 b0D = this.f24875a.b().d();
        GroupType groupType = GroupType.feedback;
        return new C2552k(this.f24875a.b().d().a(), a(jSONObject, b0D, groupType), groupType, Lifetime.Session);
    }

    public C2552k d0(JSONObject jSONObject) {
        C2540i c2540i = this.f24875a;
        if (c2540i == null || c2540i.b() == null || !a(this.f24875a.b().j0())) {
            return null;
        }
        B0 b0J0 = this.f24875a.b().j0();
        GroupType groupType = GroupType.callback;
        return new C2552k(this.f24875a.b().j0().a(), a(jSONObject, b0J0, groupType), groupType, Lifetime.Session);
    }

    public C2552k e() {
        C2540i c2540i = this.f24875a;
        if (c2540i == null || c2540i.b() == null || !a(this.f24875a.b().g0())) {
            return null;
        }
        B0 b0G0 = this.f24875a.b().g0();
        GroupType groupType = GroupType.api;
        return new C2552k(this.f24875a.b().g0().a(), a((JSONObject) null, b0G0, groupType), groupType, Lifetime.Application);
    }

    public C2552k e(JSONObject jSONObject) {
        C2540i c2540i = this.f24875a;
        if (c2540i == null || c2540i.b() == null || !a(this.f24875a.b().e())) {
            return null;
        }
        B0 b0E = this.f24875a.b().e();
        GroupType groupType = GroupType.feedback;
        return new C2552k(this.f24875a.b().e().a(), a(jSONObject, b0E, groupType), groupType, Lifetime.Session);
    }

    public C2552k e0(JSONObject jSONObject) {
        C2540i c2540i = this.f24875a;
        if (c2540i == null || c2540i.b() == null || !a(this.f24875a.b().l0())) {
            return null;
        }
        B0 b0L0 = this.f24875a.b().l0();
        GroupType groupType = GroupType.callback;
        return new C2552k(this.f24875a.b().l0().a(), a(jSONObject, b0L0, groupType), groupType, Lifetime.Session);
    }

    public C2552k f() {
        C2540i c2540i = this.f24875a;
        if (c2540i == null || c2540i.b() == null || !a(this.f24875a.b().k0())) {
            return null;
        }
        B0 b0K0 = this.f24875a.b().k0();
        GroupType groupType = GroupType.api;
        return new C2552k(this.f24875a.b().k0().a(), a((JSONObject) null, b0K0, groupType), groupType, Lifetime.Application);
    }

    public C2552k f(JSONObject jSONObject) {
        C2540i c2540i = this.f24875a;
        if (c2540i == null || c2540i.b() == null || !a(this.f24875a.b().f())) {
            return null;
        }
        B0 b0F = this.f24875a.b().f();
        GroupType groupType = GroupType.feedback;
        return new C2552k(this.f24875a.b().f().a(), a(jSONObject, b0F, groupType), groupType, Lifetime.Session);
    }

    public C2552k f0(JSONObject jSONObject) {
        C2540i c2540i = this.f24875a;
        if (c2540i == null || c2540i.b() == null || !a(this.f24875a.b().n0())) {
            return null;
        }
        B0 b0N0 = this.f24875a.b().n0();
        GroupType groupType = GroupType.callback;
        return new C2552k(this.f24875a.b().n0().a(), a(jSONObject, b0N0, groupType), groupType, Lifetime.Session);
    }

    public C2552k g() {
        C2540i c2540i = this.f24875a;
        if (c2540i == null || c2540i.b() == null || !a(this.f24875a.b().m0())) {
            return null;
        }
        B0 b0M0 = this.f24875a.b().m0();
        GroupType groupType = GroupType.api;
        return new C2552k(this.f24875a.b().m0().a(), a((JSONObject) null, b0M0, groupType), groupType, Lifetime.Application);
    }

    public C2552k g(JSONObject jSONObject) {
        C2540i c2540i = this.f24875a;
        if (c2540i == null || c2540i.b() == null || !a(this.f24875a.b().g())) {
            return null;
        }
        B0 b0G = this.f24875a.b().g();
        GroupType groupType = GroupType.feedback;
        return new C2552k(this.f24875a.b().g().a(), a(jSONObject, b0G, groupType), groupType, Lifetime.Session);
    }

    public C2552k g0(JSONObject jSONObject) {
        C2540i c2540i = this.f24875a;
        if (c2540i == null || c2540i.b() == null || !a(this.f24875a.b().r0())) {
            return null;
        }
        B0 b0R0 = this.f24875a.b().r0();
        GroupType groupType = GroupType.api;
        return new C2552k(this.f24875a.b().r0().a(), a(jSONObject, b0R0, groupType), groupType, Lifetime.Application);
    }

    public C2552k h() {
        C2540i c2540i = this.f24875a;
        if (c2540i == null || c2540i.b() == null || !a(this.f24875a.b().o0())) {
            return null;
        }
        B0 b0O0 = this.f24875a.b().o0();
        GroupType groupType = GroupType.api;
        return new C2552k(this.f24875a.b().o0().a(), a((JSONObject) null, b0O0, groupType), groupType, Lifetime.Application);
    }

    public C2552k h(JSONObject jSONObject) {
        C2540i c2540i = this.f24875a;
        if (c2540i == null || c2540i.b() == null || !a(this.f24875a.b().h())) {
            return null;
        }
        B0 b0H = this.f24875a.b().h();
        GroupType groupType = GroupType.feedback;
        return new C2552k(this.f24875a.b().h().a(), a(jSONObject, b0H, groupType), groupType, Lifetime.Session);
    }

    public C2552k h0(JSONObject jSONObject) {
        C2540i c2540i = this.f24875a;
        if (c2540i == null || c2540i.b() == null || !a(this.f24875a.b().t0())) {
            return null;
        }
        B0 b0T0 = this.f24875a.b().t0();
        GroupType groupType = GroupType.callback;
        return new C2552k(this.f24875a.b().t0().a(), a(jSONObject, b0T0, groupType), groupType, Lifetime.Session);
    }

    public C2552k i() {
        C2540i c2540i = this.f24875a;
        if (c2540i == null || c2540i.b() == null || !a(this.f24875a.b().p0())) {
            return null;
        }
        B0 b0P0 = this.f24875a.b().p0();
        GroupType groupType = GroupType.api;
        return new C2552k(this.f24875a.b().p0().a(), a((JSONObject) null, b0P0, groupType), groupType, Lifetime.Application);
    }

    public C2552k i(JSONObject jSONObject) {
        C2540i c2540i = this.f24875a;
        if (c2540i == null || c2540i.b() == null || !a(this.f24875a.b().i())) {
            return null;
        }
        B0 b0I = this.f24875a.b().i();
        GroupType groupType = GroupType.feedback;
        return new C2552k(this.f24875a.b().i().a(), a(jSONObject, b0I, groupType), groupType, Lifetime.Session);
    }

    public C2552k i0(JSONObject jSONObject) {
        C2540i c2540i = this.f24875a;
        if (c2540i == null || c2540i.b() == null || !a(this.f24875a.b().s0())) {
            return null;
        }
        B0 b0S0 = this.f24875a.b().s0();
        GroupType groupType = GroupType.api;
        return new C2552k(this.f24875a.b().s0().a(), a(jSONObject, b0S0, groupType), groupType, Lifetime.Session);
    }

    public C2552k j() {
        C2540i c2540i = this.f24875a;
        if (c2540i == null || c2540i.b() == null || !a(this.f24875a.b().q0())) {
            return null;
        }
        B0 b0Q0 = this.f24875a.b().q0();
        GroupType groupType = GroupType.api;
        return new C2552k(this.f24875a.b().q0().a(), a((JSONObject) null, b0Q0, groupType), groupType, Lifetime.Application);
    }

    public C2552k j(JSONObject jSONObject) {
        C2540i c2540i = this.f24875a;
        if (c2540i == null || c2540i.b() == null || !a(this.f24875a.b().j())) {
            return null;
        }
        B0 b0J = this.f24875a.b().j();
        GroupType groupType = GroupType.feedback;
        return new C2552k(this.f24875a.b().j().a(), a(jSONObject, b0J, groupType), groupType, Lifetime.Session);
    }

    public C2552k j0(JSONObject jSONObject) {
        C2540i c2540i = this.f24875a;
        if (c2540i == null || c2540i.b() == null || !a(this.f24875a.b().u0())) {
            return null;
        }
        B0 b0U0 = this.f24875a.b().u0();
        GroupType groupType = GroupType.api;
        return new C2552k(this.f24875a.b().u0().a(), a(jSONObject, b0U0, groupType), groupType, Lifetime.Application);
    }

    public C2552k k(JSONObject jSONObject) {
        C2540i c2540i = this.f24875a;
        if (c2540i == null || c2540i.b() == null || !a(this.f24875a.b().k())) {
            return null;
        }
        B0 b0K = this.f24875a.b().k();
        GroupType groupType = GroupType.callback;
        return new C2552k(this.f24875a.b().k().a(), a(jSONObject, b0K, groupType), groupType, Lifetime.Session);
    }

    public C2552k k0(JSONObject jSONObject) {
        C2540i c2540i = this.f24875a;
        if (c2540i == null || c2540i.b() == null || !a(this.f24875a.b().w0())) {
            return null;
        }
        B0 b0W0 = this.f24875a.b().w0();
        GroupType groupType = GroupType.internalSdk;
        return new C2552k(this.f24875a.b().w0().a(), a(jSONObject, b0W0, groupType), groupType, Lifetime.Session);
    }

    public C2552k l(JSONObject jSONObject) {
        C2540i c2540i = this.f24875a;
        if (c2540i == null || c2540i.b() == null || !a(this.f24875a.b().l())) {
            return null;
        }
        B0 b0L = this.f24875a.b().l();
        GroupType groupType = GroupType.internalSdk;
        return new C2552k(this.f24875a.b().l().a(), a(jSONObject, b0L, groupType), groupType, Lifetime.Session);
    }

    public C2552k l0(JSONObject jSONObject) {
        C2540i c2540i = this.f24875a;
        if (c2540i == null || c2540i.b() == null || !a(this.f24875a.b().x0())) {
            return null;
        }
        B0 b0X0 = this.f24875a.b().x0();
        GroupType groupType = GroupType.internalSdk;
        return new C2552k(this.f24875a.b().x0().a(), a(jSONObject, b0X0, groupType), groupType, Lifetime.Session);
    }

    public C2552k m(JSONObject jSONObject) {
        C2540i c2540i = this.f24875a;
        if (c2540i == null || c2540i.b() == null || !a(this.f24875a.b().o())) {
            return null;
        }
        B0 b0O = this.f24875a.b().o();
        GroupType groupType = GroupType.internalSdk;
        return new C2552k(this.f24875a.b().o().a(), a(jSONObject, b0O, groupType), groupType, Lifetime.Session);
    }

    public C2552k m0(JSONObject jSONObject) {
        C2540i c2540i = this.f24875a;
        if (c2540i == null || c2540i.b() == null || !a(this.f24875a.b().v0())) {
            return null;
        }
        B0 b0V0 = this.f24875a.b().v0();
        GroupType groupType = GroupType.internalSdk;
        return new C2552k(this.f24875a.b().v0().a(), a(jSONObject, b0V0, groupType), groupType, Lifetime.Session);
    }

    public C2552k n(JSONObject jSONObject) {
        C2540i c2540i = this.f24875a;
        if (c2540i == null || c2540i.b() == null || !a(this.f24875a.b().p())) {
            return null;
        }
        B0 b0P = this.f24875a.b().p();
        GroupType groupType = GroupType.feedback;
        return new C2552k(this.f24875a.b().p().a(), a(jSONObject, b0P, groupType), groupType, Lifetime.Session);
    }

    public C2552k n0(JSONObject jSONObject) {
        C2540i c2540i = this.f24875a;
        if (c2540i == null || c2540i.b() == null || !a(this.f24875a.b().y0())) {
            return null;
        }
        B0 b0Y0 = this.f24875a.b().y0();
        GroupType groupType = GroupType.internalSdk;
        return new C2552k(this.f24875a.b().y0().a(), a(jSONObject, b0Y0, groupType), groupType, Lifetime.Session);
    }

    public C2552k o(JSONObject jSONObject) {
        C2540i c2540i = this.f24875a;
        if (c2540i == null || c2540i.b() == null || !a(this.f24875a.b().q())) {
            return null;
        }
        B0 b0Q = this.f24875a.b().q();
        GroupType groupType = GroupType.feedback;
        return new C2552k(this.f24875a.b().q().a(), a(jSONObject, b0Q, groupType), groupType, Lifetime.Session);
    }

    public C2552k o0(JSONObject jSONObject) {
        C2540i c2540i = this.f24875a;
        if (c2540i == null || c2540i.b() == null || !a(this.f24875a.b().z0())) {
            return null;
        }
        B0 b0Z0 = this.f24875a.b().z0();
        GroupType groupType = GroupType.callback;
        return new C2552k(this.f24875a.b().z0().a(), a(jSONObject, b0Z0, groupType), groupType, Lifetime.Session);
    }

    public C2552k p(JSONObject jSONObject) {
        C2540i c2540i = this.f24875a;
        if (c2540i == null || c2540i.b() == null || !a(this.f24875a.b().r())) {
            return null;
        }
        B0 b0R = this.f24875a.b().r();
        GroupType groupType = GroupType.feedback;
        return new C2552k(this.f24875a.b().r().a(), a(jSONObject, b0R, groupType), groupType, Lifetime.Session);
    }

    public C2552k p0(JSONObject jSONObject) {
        C2540i c2540i = this.f24875a;
        if (c2540i == null || c2540i.b() == null || !a(this.f24875a.b().A0())) {
            return null;
        }
        B0 b0A0 = this.f24875a.b().A0();
        GroupType groupType = GroupType.api;
        return new C2552k(this.f24875a.b().A0().a(), a(jSONObject, b0A0, groupType), groupType, Lifetime.Application);
    }

    public C2552k q(JSONObject jSONObject) {
        C2540i c2540i = this.f24875a;
        if (c2540i == null || c2540i.b() == null || !a(this.f24875a.b().s())) {
            return null;
        }
        B0 b0S = this.f24875a.b().s();
        GroupType groupType = GroupType.feedback;
        return new C2552k(this.f24875a.b().s().a(), a(jSONObject, b0S, groupType), groupType, Lifetime.Session);
    }

    public C2552k r(JSONObject jSONObject) {
        C2540i c2540i = this.f24875a;
        if (c2540i == null || c2540i.b() == null || !a(this.f24875a.b().t())) {
            return null;
        }
        B0 b0T = this.f24875a.b().t();
        GroupType groupType = GroupType.feedback;
        return new C2552k(this.f24875a.b().t().a(), a(jSONObject, b0T, groupType), groupType, Lifetime.Session);
    }

    public C2552k s(JSONObject jSONObject) {
        C2540i c2540i = this.f24875a;
        if (c2540i == null || c2540i.b() == null || !a(this.f24875a.b().u())) {
            return null;
        }
        B0 b0U = this.f24875a.b().u();
        GroupType groupType = GroupType.feedback;
        return new C2552k(this.f24875a.b().u().a(), a(jSONObject, b0U, groupType), groupType, Lifetime.Session);
    }

    public C2552k t(JSONObject jSONObject) {
        C2540i c2540i = this.f24875a;
        if (c2540i == null || c2540i.b() == null || !a(this.f24875a.b().v())) {
            return null;
        }
        B0 b0V = this.f24875a.b().v();
        GroupType groupType = GroupType.feedback;
        return new C2552k(this.f24875a.b().v().a(), a(jSONObject, b0V, groupType), groupType, Lifetime.Session);
    }

    public C2552k u(JSONObject jSONObject) {
        C2540i c2540i = this.f24875a;
        if (c2540i == null || c2540i.b() == null || !a(this.f24875a.b().w())) {
            return null;
        }
        B0 b0W = this.f24875a.b().w();
        GroupType groupType = GroupType.api;
        return new C2552k(this.f24875a.b().w().a(), a(jSONObject, b0W, groupType), groupType, Lifetime.Session);
    }

    public C2552k v(JSONObject jSONObject) {
        C2540i c2540i = this.f24875a;
        if (c2540i == null || c2540i.b() == null || !a(this.f24875a.b().y())) {
            return null;
        }
        B0 b0Y = this.f24875a.b().y();
        GroupType groupType = GroupType.callback;
        return new C2552k(this.f24875a.b().y().a(), a(jSONObject, b0Y, groupType), groupType, Lifetime.Session);
    }

    public C2552k w(JSONObject jSONObject) {
        C2540i c2540i = this.f24875a;
        if (c2540i == null || c2540i.b() == null || !a(this.f24875a.b().z())) {
            return null;
        }
        B0 b0Z = this.f24875a.b().z();
        GroupType groupType = GroupType.internalSdk;
        return new C2552k(this.f24875a.b().z().a(), a(jSONObject, b0Z, groupType), groupType, Lifetime.Session);
    }

    public C2552k x(JSONObject jSONObject) {
        C2540i c2540i = this.f24875a;
        if (c2540i == null || c2540i.b() == null || !a(this.f24875a.b().A())) {
            return null;
        }
        B0 b0A = this.f24875a.b().A();
        GroupType groupType = GroupType.internalSdk;
        return new C2552k(this.f24875a.b().A().a(), a(jSONObject, b0A, groupType), groupType, Lifetime.Session);
    }

    public C2552k y(JSONObject jSONObject) {
        C2540i c2540i = this.f24875a;
        if (c2540i == null || c2540i.b() == null || !a(this.f24875a.b().B())) {
            return null;
        }
        B0 b0B = this.f24875a.b().B();
        GroupType groupType = GroupType.error;
        return new C2552k(this.f24875a.b().B().a(), a(jSONObject, b0B, groupType), groupType, Lifetime.Session);
    }

    public C2552k z(JSONObject jSONObject) {
        C2540i c2540i = this.f24875a;
        if (c2540i == null || c2540i.b() == null || !a(this.f24875a.b().C())) {
            return null;
        }
        B0 b0C = this.f24875a.b().C();
        GroupType groupType = GroupType.feedback;
        return new C2552k(this.f24875a.b().C().a(), a(jSONObject, b0C, groupType), groupType, Lifetime.Session);
    }
}
