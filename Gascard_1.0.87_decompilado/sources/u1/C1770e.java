package u1;

import M1.H;
import O2.AbstractC0203e8;
import android.os.Bundle;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import o4.C1501b;
import org.json.JSONException;
import org.json.JSONObject;
import t1.F;
import t5.AbstractC1729h;
import z1.C1939a;
import z1.C1940b;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: u1.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1770e implements Serializable {

    /* renamed from: Y, reason: collision with root package name */
    public static final HashSet f13442Y = new HashSet();

    /* renamed from: H, reason: collision with root package name */
    public final JSONObject f13443H;

    /* renamed from: L, reason: collision with root package name */
    public final JSONObject f13444L;

    /* renamed from: M, reason: collision with root package name */
    public final boolean f13445M;

    /* renamed from: Q, reason: collision with root package name */
    public final boolean f13446Q;

    /* renamed from: X, reason: collision with root package name */
    public final String f13447X;

    /* JADX WARN: Code restructure failed: missing block: B:18:0x00ed, code lost:
    
        if (r11 == null) goto L58;
     */
    /* JADX WARN: Removed duplicated region for block: B:165:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1770e(String str, String str2, Double d6, Bundle bundle, boolean z3, boolean z4, UUID uuid, C1783r c1783r) {
        JSONObject jSONObject;
        String str3;
        G5.i.f("contextName", str);
        G5.i.f("eventName", str2);
        this.f13445M = z3;
        this.f13446Q = z4;
        this.f13447X = str2;
        String str4 = null;
        if (c1783r != null) {
            try {
                LinkedHashMap linkedHashMap = c1783r.f13465a;
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(t5.s.c(linkedHashMap.size()));
                for (Object obj : linkedHashMap.entrySet()) {
                    linkedHashMap2.put(((EnumC1784s) ((Map.Entry) obj).getKey()).a(), ((Map.Entry) obj).getValue());
                }
                jSONObject = new JSONObject(t5.s.h(linkedHashMap2));
            } catch (Exception unused) {
                jSONObject = null;
            }
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
        } else {
            jSONObject = new JSONObject();
        }
        this.f13444L = jSONObject;
        AbstractC0203e8.a(str2);
        JSONObject jSONObject2 = new JSONObject();
        J1.b bVar = J1.b.f1563a;
        if (!R1.a.b(J1.b.class)) {
            try {
            } catch (Throwable th) {
                R1.a.a(th, J1.b.class);
            }
            if (J1.b.f1564b) {
                J1.b bVar2 = J1.b.f1563a;
                boolean z6 = false;
                if (!R1.a.b(bVar2)) {
                    try {
                        z6 = J1.b.f1566d.contains(str2);
                    } catch (Throwable th2) {
                        R1.a.a(th2, bVar2);
                    }
                }
                if (z6) {
                    str3 = "_removed_";
                    if (G5.i.a(str3, str2)) {
                        F1.g gVar = F1.g.f961a;
                        if (!R1.a.b(F1.g.class)) {
                            try {
                                if (F1.g.f962b) {
                                    F1.g gVar2 = F1.g.f961a;
                                    if (!R1.a.b(gVar2)) {
                                        try {
                                            Iterator it = F1.g.f963c.keySet().iterator();
                                            while (true) {
                                                if (!it.hasNext()) {
                                                    break;
                                                }
                                                String str5 = (String) it.next();
                                                HashSet hashSet = (HashSet) F1.g.f963c.get(str5);
                                                if (hashSet != null && hashSet.contains(str2)) {
                                                    str4 = str5;
                                                    break;
                                                }
                                            }
                                        } catch (Throwable th3) {
                                            R1.a.a(th3, gVar2);
                                        }
                                    }
                                }
                            } catch (Throwable th4) {
                                R1.a.a(th4, F1.g.class);
                            }
                            str3 = str2;
                        }
                        str2 = str4;
                        str3 = str2;
                    }
                    jSONObject2.put("_eventName", str3);
                    jSONObject2.put("_logTime", System.currentTimeMillis() / 1000);
                    jSONObject2.put("_ui", str);
                    if (uuid != null) {
                        jSONObject2.put("_session_id", uuid);
                    }
                    if (bundle != null) {
                        String str6 = this.f13447X;
                        HashMap hashMap = new HashMap();
                        for (String str7 : bundle.keySet()) {
                            G5.i.e("key", str7);
                            AbstractC0203e8.a(str7);
                            Object obj2 = bundle.get(str7);
                            if (!(obj2 instanceof String) && !(obj2 instanceof Number)) {
                                throw new t1.n(String.format("Parameter value '%s' for key '%s' should be a string or a numeric type.", Arrays.copyOf(new Object[]{obj2, str7}, 2)));
                            }
                            hashMap.put(str7, obj2.toString());
                        }
                        if (!R1.a.b(F1.c.class)) {
                            try {
                                if (F1.c.f950b && !hashMap.isEmpty()) {
                                    try {
                                        List<String> x6 = AbstractC1729h.x(hashMap.keySet());
                                        JSONObject jSONObject3 = new JSONObject();
                                        for (String str8 : x6) {
                                            Object obj3 = hashMap.get(str8);
                                            if (obj3 != null) {
                                                String str9 = (String) obj3;
                                                F1.c cVar = F1.c.f949a;
                                                if (!cVar.a(str8) && !cVar.a(str9)) {
                                                }
                                                hashMap.remove(str8);
                                                if (!F1.c.f951c) {
                                                    str9 = "";
                                                }
                                                jSONObject3.put(str8, str9);
                                            } else {
                                                throw new IllegalStateException("Required value was null.");
                                            }
                                        }
                                        if (jSONObject3.length() != 0) {
                                            String jSONObject4 = jSONObject3.toString();
                                            G5.i.e("restrictiveParamJson.toString()", jSONObject4);
                                            hashMap.put("_onDeviceParams", jSONObject4);
                                        }
                                    } catch (Exception unused2) {
                                    }
                                }
                            } catch (Throwable th5) {
                                R1.a.a(th5, F1.c.class);
                            }
                        }
                        G5.t.a(hashMap);
                        J1.b bVar3 = J1.b.f1563a;
                        if (!R1.a.b(J1.b.class)) {
                            try {
                                G5.i.f("eventName", str6);
                                if (J1.b.f1564b) {
                                    HashMap hashMap2 = new HashMap();
                                    Iterator it2 = new ArrayList(hashMap.keySet()).iterator();
                                    while (it2.hasNext()) {
                                        String str10 = (String) it2.next();
                                        String a6 = J1.b.f1563a.a(str6, str10);
                                        if (a6 != null) {
                                            hashMap2.put(str10, a6);
                                            hashMap.remove(str10);
                                        }
                                    }
                                    if (!hashMap2.isEmpty()) {
                                        try {
                                            JSONObject jSONObject5 = new JSONObject();
                                            for (Map.Entry entry : hashMap2.entrySet()) {
                                                jSONObject5.put((String) entry.getKey(), (String) entry.getValue());
                                            }
                                            hashMap.put("_restrictedParams", jSONObject5.toString());
                                        } catch (JSONException unused3) {
                                        }
                                    }
                                }
                            } catch (Throwable th6) {
                                R1.a.a(th6, J1.b.class);
                            }
                        }
                        G5.t.a(hashMap);
                        C1940b c1940b = C1940b.f14209a;
                        if (!R1.a.b(C1940b.class)) {
                            try {
                                G5.i.f("eventName", str6);
                                if (C1940b.f14210b) {
                                    ArrayList arrayList = new ArrayList(hashMap.keySet());
                                    Iterator it3 = new ArrayList(C1940b.f14211c).iterator();
                                    while (it3.hasNext()) {
                                        C1939a c1939a = (C1939a) it3.next();
                                        if (G5.i.a(c1939a.f14207a, str6)) {
                                            Iterator it4 = arrayList.iterator();
                                            while (it4.hasNext()) {
                                                String str11 = (String) it4.next();
                                                if (c1939a.f14208b.contains(str11)) {
                                                    hashMap.remove(str11);
                                                }
                                            }
                                        }
                                    }
                                }
                            } catch (Throwable th7) {
                                R1.a.a(th7, C1940b.class);
                            }
                        }
                        for (String str12 : hashMap.keySet()) {
                            jSONObject2.put(str12, hashMap.get(str12));
                        }
                    }
                    if (d6 != null) {
                        jSONObject2.put("_valueToSum", d6.doubleValue());
                    }
                    if (this.f13446Q) {
                        jSONObject2.put("_inBackground", "1");
                    }
                    if (this.f13445M) {
                        jSONObject2.put("_implicitlyLogged", "1");
                    } else {
                        C1501b c1501b = H.f1999d;
                        F f2 = F.APP_EVENTS;
                        String jSONObject6 = jSONObject2.toString();
                        G5.i.e("eventObject.toString()", jSONObject6);
                        C1501b.t(f2, "AppEvents", "Created app event '%s'", jSONObject6);
                    }
                    this.f13443H = jSONObject2;
                }
            }
            str3 = str2;
            if (G5.i.a(str3, str2)) {
            }
            jSONObject2.put("_eventName", str3);
            jSONObject2.put("_logTime", System.currentTimeMillis() / 1000);
            jSONObject2.put("_ui", str);
            if (uuid != null) {
            }
            if (bundle != null) {
            }
            if (d6 != null) {
            }
            if (this.f13446Q) {
            }
            if (this.f13445M) {
            }
            this.f13443H = jSONObject2;
        }
        str3 = null;
        if (G5.i.a(str3, str2)) {
        }
        jSONObject2.put("_eventName", str3);
        jSONObject2.put("_logTime", System.currentTimeMillis() / 1000);
        jSONObject2.put("_ui", str);
        if (uuid != null) {
        }
        if (bundle != null) {
        }
        if (d6 != null) {
        }
        if (this.f13446Q) {
        }
        if (this.f13445M) {
        }
        this.f13443H = jSONObject2;
    }

    private final Object writeReplace() {
        String jSONObject = this.f13443H.toString();
        G5.i.e("jsonObject.toString()", jSONObject);
        String jSONObject2 = this.f13444L.toString();
        G5.i.e("operationalJsonObject.toString()", jSONObject2);
        return new C1769d(jSONObject, jSONObject2, this.f13445M, this.f13446Q);
    }

    public final String toString() {
        JSONObject jSONObject = this.f13443H;
        return String.format("\"%s\", implicit: %b, json: %s", Arrays.copyOf(new Object[]{jSONObject.optString("_eventName"), Boolean.valueOf(this.f13445M), jSONObject.toString()}, 3));
    }

    public C1770e(String str, String str2, boolean z3, boolean z4) {
        JSONObject jSONObject = new JSONObject(str);
        this.f13443H = jSONObject;
        this.f13444L = new JSONObject(str2);
        this.f13445M = z3;
        String optString = jSONObject.optString("_eventName");
        G5.i.e("jsonObject.optString(Con…nts.EVENT_NAME_EVENT_KEY)", optString);
        this.f13447X = optString;
        this.f13446Q = z4;
    }
}
