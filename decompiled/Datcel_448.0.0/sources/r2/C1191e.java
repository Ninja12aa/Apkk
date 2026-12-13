package r2;

import J2.B;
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
import kotlin.jvm.internal.v;
import org.apache.tika.pipes.pipesiterator.PipesIterator;
import org.apache.tika.utils.StringUtils;
import org.json.JSONException;
import org.json.JSONObject;
import q2.E;
import w2.C1413a;
import w2.C1414b;

/* renamed from: r2.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1191e implements Serializable {

    /* renamed from: f, reason: collision with root package name */
    public static final HashSet f15679f = new HashSet();
    private static final long serialVersionUID = 1;

    /* renamed from: a, reason: collision with root package name */
    public final JSONObject f15680a;

    /* renamed from: b, reason: collision with root package name */
    public final JSONObject f15681b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f15682c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f15683d;

    /* renamed from: e, reason: collision with root package name */
    public final String f15684e;

    /* JADX WARN: Code restructure failed: missing block: B:18:0x00ee, code lost:
    
        if (r11 == null) goto L58;
     */
    /* JADX WARN: Removed duplicated region for block: B:165:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1191e(String contextName, String eventName, Double d4, Bundle bundle, boolean z8, boolean z9, UUID uuid, C1200n c1200n) {
        JSONObject jSONObject;
        String str;
        kotlin.jvm.internal.k.f(contextName, "contextName");
        kotlin.jvm.internal.k.f(eventName, "eventName");
        this.f15682c = z8;
        this.f15683d = z9;
        this.f15684e = eventName;
        String str2 = null;
        if (c1200n != null) {
            try {
                LinkedHashMap linkedHashMap = c1200n.f15703a;
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(y7.s.D(linkedHashMap.size()));
                for (Object obj : linkedHashMap.entrySet()) {
                    ((EnumC1201o) ((Map.Entry) obj).getKey()).getClass();
                    linkedHashMap2.put("iap_parameters", ((Map.Entry) obj).getValue());
                }
                jSONObject = new JSONObject(y7.s.H(linkedHashMap2));
            } catch (Exception unused) {
                jSONObject = null;
            }
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
        } else {
            jSONObject = new JSONObject();
        }
        this.f15681b = jSONObject;
        AbstractC1198l.E(eventName);
        JSONObject jSONObject2 = new JSONObject();
        G2.b bVar = G2.b.f2429a;
        if (!O2.a.b(G2.b.class)) {
            try {
            } catch (Throwable th) {
                O2.a.a(th, G2.b.class);
            }
            if (G2.b.f2430b) {
                G2.b bVar2 = G2.b.f2429a;
                boolean z10 = false;
                if (!O2.a.b(bVar2)) {
                    try {
                        z10 = G2.b.f2432d.contains(eventName);
                    } catch (Throwable th2) {
                        O2.a.a(th2, bVar2);
                    }
                }
                if (z10) {
                    str = "_removed_";
                    if (kotlin.jvm.internal.k.a(str, eventName)) {
                        C2.g gVar = C2.g.f1069a;
                        if (!O2.a.b(C2.g.class)) {
                            try {
                                if (C2.g.f1070b) {
                                    C2.g gVar2 = C2.g.f1069a;
                                    if (!O2.a.b(gVar2)) {
                                        try {
                                            Iterator it = C2.g.f1071c.keySet().iterator();
                                            while (true) {
                                                if (!it.hasNext()) {
                                                    break;
                                                }
                                                String str3 = (String) it.next();
                                                HashSet hashSet = (HashSet) C2.g.f1071c.get(str3);
                                                if (hashSet != null && hashSet.contains(eventName)) {
                                                    str2 = str3;
                                                    break;
                                                }
                                            }
                                        } catch (Throwable th3) {
                                            O2.a.a(th3, gVar2);
                                        }
                                    }
                                }
                            } catch (Throwable th4) {
                                O2.a.a(th4, C2.g.class);
                            }
                            str = eventName;
                        }
                        eventName = str2;
                        str = eventName;
                    }
                    jSONObject2.put("_eventName", str);
                    jSONObject2.put("_logTime", System.currentTimeMillis() / PipesIterator.DEFAULT_QUEUE_SIZE);
                    jSONObject2.put("_ui", contextName);
                    if (uuid != null) {
                        jSONObject2.put("_session_id", uuid);
                    }
                    if (bundle != null) {
                        HashMap hashMap = new HashMap();
                        for (String key : bundle.keySet()) {
                            kotlin.jvm.internal.k.e(key, "key");
                            AbstractC1198l.E(key);
                            Object obj2 = bundle.get(key);
                            if (!(obj2 instanceof String) && !(obj2 instanceof Number)) {
                                throw new q2.m(String.format("Parameter value '%s' for key '%s' should be a string or a numeric type.", Arrays.copyOf(new Object[]{obj2, key}, 2)));
                            }
                            hashMap.put(key, obj2.toString());
                        }
                        if (!O2.a.b(C2.c.class)) {
                            try {
                                if (C2.c.f1058b && !hashMap.isEmpty()) {
                                    try {
                                        List<String> c02 = y7.g.c0(hashMap.keySet());
                                        JSONObject jSONObject3 = new JSONObject();
                                        for (String str4 : c02) {
                                            Object obj3 = hashMap.get(str4);
                                            if (obj3 == null) {
                                                throw new IllegalStateException("Required value was null.");
                                            }
                                            String str5 = (String) obj3;
                                            C2.c cVar = C2.c.f1057a;
                                            if (!cVar.a(str4) && !cVar.a(str5)) {
                                            }
                                            hashMap.remove(str4);
                                            if (!C2.c.f1059c) {
                                                str5 = StringUtils.EMPTY;
                                            }
                                            jSONObject3.put(str4, str5);
                                        }
                                        if (jSONObject3.length() != 0) {
                                            String jSONObject4 = jSONObject3.toString();
                                            kotlin.jvm.internal.k.e(jSONObject4, "restrictiveParamJson.toString()");
                                            hashMap.put("_onDeviceParams", jSONObject4);
                                        }
                                    } catch (Exception unused2) {
                                    }
                                }
                            } catch (Throwable th5) {
                                O2.a.a(th5, C2.c.class);
                            }
                        }
                        v.a(hashMap);
                        G2.b bVar3 = G2.b.f2429a;
                        boolean b9 = O2.a.b(G2.b.class);
                        String eventName2 = this.f15684e;
                        if (!b9) {
                            try {
                                kotlin.jvm.internal.k.f(eventName2, "eventName");
                                if (G2.b.f2430b) {
                                    HashMap hashMap2 = new HashMap();
                                    Iterator it2 = new ArrayList(hashMap.keySet()).iterator();
                                    while (it2.hasNext()) {
                                        String str6 = (String) it2.next();
                                        String a2 = G2.b.f2429a.a(eventName2, str6);
                                        if (a2 != null) {
                                            hashMap2.put(str6, a2);
                                            hashMap.remove(str6);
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
                                O2.a.a(th6, G2.b.class);
                            }
                        }
                        v.a(hashMap);
                        C1414b c1414b = C1414b.f17286a;
                        if (!O2.a.b(C1414b.class)) {
                            try {
                                kotlin.jvm.internal.k.f(eventName2, "eventName");
                                if (C1414b.f17287b) {
                                    ArrayList arrayList = new ArrayList(hashMap.keySet());
                                    Iterator it3 = new ArrayList(C1414b.f17288c).iterator();
                                    while (it3.hasNext()) {
                                        C1413a c1413a = (C1413a) it3.next();
                                        if (kotlin.jvm.internal.k.a(c1413a.f17284a, eventName2)) {
                                            Iterator it4 = arrayList.iterator();
                                            while (it4.hasNext()) {
                                                String str7 = (String) it4.next();
                                                if (c1413a.f17285b.contains(str7)) {
                                                    hashMap.remove(str7);
                                                }
                                            }
                                        }
                                    }
                                }
                            } catch (Throwable th7) {
                                O2.a.a(th7, C1414b.class);
                            }
                        }
                        for (String str8 : hashMap.keySet()) {
                            jSONObject2.put(str8, hashMap.get(str8));
                        }
                    }
                    if (d4 != null) {
                        jSONObject2.put("_valueToSum", d4.doubleValue());
                    }
                    if (this.f15683d) {
                        jSONObject2.put("_inBackground", "1");
                    }
                    if (this.f15682c) {
                        jSONObject2.put("_implicitlyLogged", "1");
                    } else {
                        i4.e eVar = B.f3472c;
                        E e9 = E.f15452c;
                        String jSONObject6 = jSONObject2.toString();
                        kotlin.jvm.internal.k.e(jSONObject6, "eventObject.toString()");
                        i4.e.m(e9, "AppEvents", "Created app event '%s'", jSONObject6);
                    }
                    this.f15680a = jSONObject2;
                }
            }
            str = eventName;
            if (kotlin.jvm.internal.k.a(str, eventName)) {
            }
            jSONObject2.put("_eventName", str);
            jSONObject2.put("_logTime", System.currentTimeMillis() / PipesIterator.DEFAULT_QUEUE_SIZE);
            jSONObject2.put("_ui", contextName);
            if (uuid != null) {
            }
            if (bundle != null) {
            }
            if (d4 != null) {
            }
            if (this.f15683d) {
            }
            if (this.f15682c) {
            }
            this.f15680a = jSONObject2;
        }
        str = null;
        if (kotlin.jvm.internal.k.a(str, eventName)) {
        }
        jSONObject2.put("_eventName", str);
        jSONObject2.put("_logTime", System.currentTimeMillis() / PipesIterator.DEFAULT_QUEUE_SIZE);
        jSONObject2.put("_ui", contextName);
        if (uuid != null) {
        }
        if (bundle != null) {
        }
        if (d4 != null) {
        }
        if (this.f15683d) {
        }
        if (this.f15682c) {
        }
        this.f15680a = jSONObject2;
    }

    private final Object writeReplace() {
        String jSONObject = this.f15680a.toString();
        kotlin.jvm.internal.k.e(jSONObject, "jsonObject.toString()");
        String jSONObject2 = this.f15681b.toString();
        kotlin.jvm.internal.k.e(jSONObject2, "operationalJsonObject.toString()");
        return new C1190d(jSONObject, jSONObject2, this.f15682c, this.f15683d);
    }

    public final String toString() {
        JSONObject jSONObject = this.f15680a;
        return String.format("\"%s\", implicit: %b, json: %s", Arrays.copyOf(new Object[]{jSONObject.optString("_eventName"), Boolean.valueOf(this.f15682c), jSONObject.toString()}, 3));
    }

    public C1191e(String str, String str2, boolean z8, boolean z9) {
        JSONObject jSONObject = new JSONObject(str);
        this.f15680a = jSONObject;
        this.f15681b = new JSONObject(str2);
        this.f15682c = z8;
        String optString = jSONObject.optString("_eventName");
        kotlin.jvm.internal.k.e(optString, "jsonObject.optString(Con…nts.EVENT_NAME_EVENT_KEY)");
        this.f15684e = optString;
        this.f15683d = z9;
    }
}
