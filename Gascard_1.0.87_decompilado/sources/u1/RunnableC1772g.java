package u1;

import M1.H;
import M1.T;
import O2.AbstractC0293n8;
import O2.AbstractC0313p8;
import O2.AbstractC0379w5;
import O2.D6;
import O2.E6;
import O2.H7;
import O2.U7;
import O3.A;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Trace;
import com.google.firebase.messaging.FirebaseMessaging;
import f0.AbstractC0932e;
import j0.AbstractC1358f;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.net.UnknownHostException;
import java.nio.MappedByteBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import o4.C1501b;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import s5.C1678f;
import s5.C1685m;
import t1.C1693A;
import t1.F;
import t5.AbstractC1729h;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: u1.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC1772g implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f13448H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ Object f13449L;

    public /* synthetic */ RunnableC1772g(int i6, Object obj) {
        this.f13448H = i6;
        this.f13449L = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:184:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x03d9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x049e  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x05f4 A[Catch: IOException -> 0x0597, UnknownHostException -> 0x059a, TRY_LEAVE, TryCatch #18 {UnknownHostException -> 0x059a, IOException -> 0x0597, blocks: (B:75:0x0562, B:77:0x057d, B:78:0x0581, B:80:0x0587, B:82:0x059d, B:84:0x05a7, B:88:0x05b7, B:90:0x05f4, B:96:0x060f, B:104:0x0615, B:105:0x0618, B:106:0x0619, B:92:0x0602, B:94:0x0608, B:101:0x0613), top: B:74:0x0562, inners: #6, #9 }] */
    /* JADX WARN: Type inference failed for: r0v111, types: [java.util.Map, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v128, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v130, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v39 */
    /* JADX WARN: Type inference failed for: r0v40, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r11v19, types: [java.util.Map, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v8, types: [java.util.Map, java.lang.Object] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        List list;
        String str;
        C1693A c1693a;
        String str2;
        String str3;
        String str4;
        Throwable th;
        ?? r02;
        List x6;
        boolean z3;
        w1.b bVar;
        w1.d dVar;
        String str5;
        String str6;
        LinkedHashMap linkedHashMap;
        LinkedHashMap linkedHashMap2;
        w1.h hVar;
        ArrayList arrayList;
        w1.w wVar;
        LinkedHashMap linkedHashMap3;
        w1.s sVar;
        w1.t tVar;
        w1.u uVar;
        String a6;
        w1.u uVar2;
        String a7;
        switch (this.f13448H) {
            case 0:
                EnumC1780o enumC1780o = (EnumC1780o) this.f13449L;
                if (!R1.a.b(AbstractC1773h.class)) {
                    try {
                        G5.i.f("$reason", enumC1780o);
                        AbstractC1773h.d(enumC1780o);
                        return;
                    } catch (Throwable th2) {
                        R1.a.a(th2, AbstractC1773h.class);
                        return;
                    }
                }
                return;
            case 1:
                O3.u.g(((v.o) this.f13449L).f13673b);
                return;
            case 2:
                w0.n nVar = (w0.n) this.f13449L;
                synchronized (nVar.f13897Q) {
                    try {
                        if (nVar.f13901a0 != null) {
                            try {
                                k0.g c6 = nVar.c();
                                int i6 = c6.f11413f;
                                if (i6 == 2) {
                                    synchronized (nVar.f13897Q) {
                                    }
                                }
                                if (i6 == 0) {
                                    try {
                                        int i7 = AbstractC1358f.f11354a;
                                        Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                                        n1.h hVar2 = nVar.f13896M;
                                        Context context = nVar.f13894H;
                                        hVar2.getClass();
                                        k0.g[] gVarArr = {c6};
                                        D6 d6 = AbstractC0932e.f7372a;
                                        Trace.beginSection(AbstractC0379w5.d("TypefaceCompat.createFromFontInfo"));
                                        try {
                                            Typeface b6 = AbstractC0932e.f7372a.b(context, gVarArr, 0);
                                            Trace.endSection();
                                            MappedByteBuffer e5 = E6.e(nVar.f13894H, c6.f11408a);
                                            if (e5 != null && b6 != null) {
                                                try {
                                                    Trace.beginSection("EmojiCompat.MetadataRepo.create");
                                                    O3.y yVar = new O3.y(b6, AbstractC0313p8.a(e5));
                                                    Trace.endSection();
                                                    synchronized (nVar.f13897Q) {
                                                        try {
                                                            AbstractC0293n8 abstractC0293n8 = nVar.f13901a0;
                                                            if (abstractC0293n8 != null) {
                                                                abstractC0293n8.b(yVar);
                                                            }
                                                        } finally {
                                                        }
                                                    }
                                                    nVar.a();
                                                    return;
                                                } finally {
                                                    int i8 = AbstractC1358f.f11354a;
                                                }
                                            }
                                            throw new RuntimeException("Unable to open file.");
                                        } finally {
                                            Trace.endSection();
                                        }
                                    } finally {
                                    }
                                }
                                throw new RuntimeException("fetchFonts result is not OK. (" + i6 + ")");
                            } catch (Throwable th3) {
                                synchronized (nVar.f13897Q) {
                                    try {
                                        AbstractC0293n8 abstractC0293n82 = nVar.f13901a0;
                                        if (abstractC0293n82 != null) {
                                            abstractC0293n82.a(th3);
                                        }
                                        nVar.a();
                                        return;
                                    } finally {
                                    }
                                }
                            }
                        }
                        return;
                    } finally {
                    }
                }
            case 3:
                C1693A c1693a2 = (C1693A) this.f13449L;
                String str7 = "POST";
                HashSet hashSet = w1.q.f13939a;
                String str8 = "CAPITransformerWebRequests";
                String str9 = c1693a2.f12877b;
                if (str9 != null) {
                    list = O5.h.q(str9, new String[]{"/"}, 0, 6);
                } else {
                    list = null;
                }
                if (list != null && list.size() == 2) {
                    try {
                        w1.o oVar = w1.q.f13941c;
                        if (oVar != null) {
                            String str10 = oVar.f13936b;
                            if (oVar != null) {
                                String str11 = str10 + "/capi/" + oVar.f13935a + "/events";
                                JSONObject jSONObject = c1693a2.f12878c;
                                if (jSONObject == null) {
                                    str = "credentials";
                                    c1693a = c1693a2;
                                    str2 = "POST";
                                    str3 = "CAPITransformerWebRequests";
                                    str4 = str11;
                                    th = null;
                                } else {
                                    LinkedHashMap i9 = t5.s.i(T.h(jSONObject));
                                    String str12 = c1693a2.f12880e;
                                    G5.i.d("null cannot be cast to non-null type kotlin.Any", str12);
                                    i9.put("custom_events", str12);
                                    StringBuilder sb = new StringBuilder();
                                    for (String str13 : i9.keySet()) {
                                        sb.append(str13);
                                        sb.append(" : ");
                                        sb.append(i9.get(str13));
                                        sb.append(System.getProperty("line.separator"));
                                    }
                                    C1501b c1501b = H.f1999d;
                                    C1501b.t(F.APP_EVENTS, "CAPITransformerWebRequests", "\nGraph Request data: \n\n%s \n\n", sb);
                                    Object obj = w1.n.f13932a;
                                    LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                                    LinkedHashMap linkedHashMap5 = new LinkedHashMap();
                                    ArrayList arrayList2 = new ArrayList();
                                    th = null;
                                    LinkedHashMap linkedHashMap6 = new LinkedHashMap();
                                    String str14 = "rawValue";
                                    Object obj2 = i9.get(w1.x.EVENT.a());
                                    w1.a aVar = w1.b.Companion;
                                    str = "credentials";
                                    G5.i.d("null cannot be cast to non-null type kotlin.String", obj2);
                                    String str15 = (String) obj2;
                                    aVar.getClass();
                                    if (str15.equals("MOBILE_APP_INSTALL")) {
                                        bVar = w1.b.MOBILE_APP_INSTALL;
                                    } else if (str15.equals("CUSTOM_APP_EVENTS")) {
                                        bVar = w1.b.CUSTOM;
                                    } else {
                                        bVar = w1.b.OTHER;
                                    }
                                    w1.b bVar2 = bVar;
                                    if (bVar2 != w1.b.OTHER) {
                                        for (Map.Entry entry : i9.entrySet()) {
                                            String str16 = (String) entry.getKey();
                                            String str17 = str7;
                                            Object value = entry.getValue();
                                            w1.d.Companion.getClass();
                                            G5.i.f(str14, str16);
                                            String str18 = str8;
                                            w1.d[] values = w1.d.values();
                                            C1693A c1693a3 = c1693a2;
                                            int length = values.length;
                                            int i10 = 0;
                                            while (true) {
                                                if (i10 < length) {
                                                    w1.d dVar2 = values[i10];
                                                    int i11 = length;
                                                    if (G5.i.a(dVar2.a(), str16)) {
                                                        dVar = dVar2;
                                                    } else {
                                                        i10++;
                                                        length = i11;
                                                    }
                                                } else {
                                                    dVar = null;
                                                }
                                            }
                                            if (dVar != null) {
                                                G5.i.f("value", value);
                                                ?? r03 = w1.n.f13932a;
                                                w1.j jVar = (w1.j) r03.get(dVar);
                                                if (jVar == null || (tVar = jVar.f13927a) == null) {
                                                    str5 = str11;
                                                } else {
                                                    int i12 = w1.m.f13930b[tVar.ordinal()];
                                                    str5 = str11;
                                                    if (i12 != 1) {
                                                        if (i12 == 2) {
                                                            if (dVar == w1.d.USER_DATA) {
                                                                try {
                                                                    linkedHashMap4.putAll(T.h(new JSONObject((String) value)));
                                                                } catch (JSONException e6) {
                                                                    C1501b c1501b2 = H.f1999d;
                                                                    C1501b.t(F.APP_EVENTS, "AppEventsConversionsAPITransformer", "\n transformEvents JSONException: \n%s\n%s", value, e6);
                                                                }
                                                            } else {
                                                                w1.j jVar2 = (w1.j) r03.get(dVar);
                                                                if (jVar2 != null && (uVar2 = jVar2.f13928b) != null && (a7 = uVar2.a()) != null) {
                                                                    linkedHashMap4.put(a7, value);
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        w1.j jVar3 = (w1.j) r03.get(dVar);
                                                        if (jVar3 != null && (uVar = jVar3.f13928b) != null && (a6 = uVar.a()) != null) {
                                                            linkedHashMap5.put(a6, value);
                                                        }
                                                    }
                                                }
                                                str6 = str14;
                                                linkedHashMap = linkedHashMap4;
                                                linkedHashMap2 = linkedHashMap5;
                                            } else {
                                                str5 = str11;
                                                boolean equals = str16.equals(w1.t.CUSTOM_EVENTS.a());
                                                boolean z4 = value instanceof String;
                                                if (bVar2 == w1.b.CUSTOM && equals && z4) {
                                                    String str19 = (String) value;
                                                    ArrayList arrayList3 = new ArrayList();
                                                    try {
                                                        Iterator it = T.g(new JSONArray(str19)).iterator();
                                                        while (it.hasNext()) {
                                                            arrayList3.add(T.h(new JSONObject((String) it.next())));
                                                        }
                                                    } catch (JSONException e7) {
                                                        str6 = str14;
                                                        linkedHashMap = linkedHashMap4;
                                                        linkedHashMap2 = linkedHashMap5;
                                                        C1501b c1501b3 = H.f1999d;
                                                        C1501b.t(F.APP_EVENTS, "AppEventsConversionsAPITransformer", "\n transformEvents JSONException: \n%s\n%s", str19, e7);
                                                    }
                                                    if (arrayList3.isEmpty()) {
                                                        str6 = str14;
                                                        linkedHashMap = linkedHashMap4;
                                                        linkedHashMap2 = linkedHashMap5;
                                                        arrayList = null;
                                                        if (arrayList == null) {
                                                            arrayList2.addAll(arrayList);
                                                        }
                                                    } else {
                                                        arrayList = new ArrayList();
                                                        Iterator it2 = arrayList3.iterator();
                                                        while (it2.hasNext()) {
                                                            Map map = (Map) it2.next();
                                                            LinkedHashMap linkedHashMap7 = new LinkedHashMap();
                                                            Iterator it3 = it2;
                                                            LinkedHashMap linkedHashMap8 = new LinkedHashMap();
                                                            for (String str20 : map.keySet()) {
                                                                w1.w.Companion.getClass();
                                                                G5.i.f(str14, str20);
                                                                String str21 = str14;
                                                                w1.w[] values2 = w1.w.values();
                                                                LinkedHashMap linkedHashMap9 = linkedHashMap5;
                                                                int length2 = values2.length;
                                                                int i13 = 0;
                                                                while (true) {
                                                                    if (i13 < length2) {
                                                                        w1.w wVar2 = values2[i13];
                                                                        int i14 = i13;
                                                                        if (G5.i.a(wVar2.a(), str20)) {
                                                                            wVar = wVar2;
                                                                        } else {
                                                                            i13 = i14 + 1;
                                                                        }
                                                                    } else {
                                                                        wVar = null;
                                                                    }
                                                                }
                                                                w1.i iVar = (w1.i) w1.n.f13933b.get(wVar);
                                                                if (wVar == null || iVar == null) {
                                                                    linkedHashMap3 = linkedHashMap4;
                                                                } else {
                                                                    linkedHashMap3 = linkedHashMap4;
                                                                    w1.r rVar = iVar.f13926b;
                                                                    w1.t tVar2 = iVar.f13925a;
                                                                    if (tVar2 != null) {
                                                                        if (tVar2 == w1.t.CUSTOM_DATA) {
                                                                            String a8 = rVar.a();
                                                                            Object obj3 = map.get(str20);
                                                                            G5.i.d("null cannot be cast to non-null type kotlin.Any", obj3);
                                                                            Object a9 = w1.n.a(str20, obj3);
                                                                            G5.i.d("null cannot be cast to non-null type kotlin.Any", a9);
                                                                            linkedHashMap7.put(a8, a9);
                                                                        }
                                                                    } else {
                                                                        try {
                                                                            String a10 = rVar.a();
                                                                            if (wVar == w1.w.EVENT_NAME && ((String) map.get(str20)) != null) {
                                                                                Object obj4 = map.get(str20);
                                                                                G5.i.d("null cannot be cast to non-null type kotlin.String", obj4);
                                                                                String str22 = (String) obj4;
                                                                                ?? r11 = w1.n.f13934c;
                                                                                if (r11.containsKey(str22) && ((sVar = (w1.s) r11.get(str22)) == null || (str22 = sVar.a()) == null)) {
                                                                                    str22 = "";
                                                                                }
                                                                                linkedHashMap8.put(a10, str22);
                                                                            } else if (wVar == w1.w.EVENT_TIME && ((Integer) map.get(str20)) != null) {
                                                                                Object obj5 = map.get(str20);
                                                                                G5.i.d("null cannot be cast to non-null type kotlin.Any", obj5);
                                                                                Object a11 = w1.n.a(str20, obj5);
                                                                                G5.i.d("null cannot be cast to non-null type kotlin.Any", a11);
                                                                                linkedHashMap8.put(a10, a11);
                                                                            }
                                                                        } catch (ClassCastException e8) {
                                                                            C1501b c1501b4 = H.f1999d;
                                                                            C1501b.t(F.APP_EVENTS, "AppEventsConversionsAPITransformer", "\n transformEvents ClassCastException: \n %s ", H7.b(e8));
                                                                        }
                                                                    }
                                                                }
                                                                str14 = str21;
                                                                linkedHashMap5 = linkedHashMap9;
                                                                linkedHashMap4 = linkedHashMap3;
                                                            }
                                                            String str23 = str14;
                                                            LinkedHashMap linkedHashMap10 = linkedHashMap4;
                                                            LinkedHashMap linkedHashMap11 = linkedHashMap5;
                                                            if (!linkedHashMap7.isEmpty()) {
                                                                linkedHashMap8.put(w1.t.CUSTOM_DATA.a(), linkedHashMap7);
                                                            }
                                                            arrayList.add(linkedHashMap8);
                                                            it2 = it3;
                                                            str14 = str23;
                                                            linkedHashMap5 = linkedHashMap11;
                                                            linkedHashMap4 = linkedHashMap10;
                                                        }
                                                        str6 = str14;
                                                        linkedHashMap = linkedHashMap4;
                                                        linkedHashMap2 = linkedHashMap5;
                                                        if (arrayList == null) {
                                                        }
                                                    }
                                                } else {
                                                    str6 = str14;
                                                    linkedHashMap = linkedHashMap4;
                                                    linkedHashMap2 = linkedHashMap5;
                                                    w1.h.Companion.getClass();
                                                    w1.h[] values3 = w1.h.values();
                                                    int length3 = values3.length;
                                                    int i15 = 0;
                                                    while (true) {
                                                        if (i15 < length3) {
                                                            hVar = values3[i15];
                                                            if (!G5.i.a(hVar.a(), str16)) {
                                                                i15++;
                                                            }
                                                        } else {
                                                            hVar = null;
                                                        }
                                                    }
                                                    if (hVar != null) {
                                                        linkedHashMap6.put(str16, value);
                                                    }
                                                }
                                            }
                                            str7 = str17;
                                            str8 = str18;
                                            c1693a2 = c1693a3;
                                            str11 = str5;
                                            str14 = str6;
                                            linkedHashMap5 = linkedHashMap2;
                                            linkedHashMap4 = linkedHashMap;
                                        }
                                    }
                                    c1693a = c1693a2;
                                    str2 = str7;
                                    str3 = str8;
                                    str4 = str11;
                                    LinkedHashMap linkedHashMap12 = linkedHashMap4;
                                    LinkedHashMap linkedHashMap13 = linkedHashMap5;
                                    if (bVar2 != w1.b.OTHER) {
                                        Object obj6 = i9.get(w1.x.INSTALL_EVENT_TIME.a());
                                        G5.i.f("eventType", bVar2);
                                        LinkedHashMap linkedHashMap14 = new LinkedHashMap();
                                        linkedHashMap14.put(w1.x.ACTION_SOURCE.a(), w1.x.APP.a());
                                        linkedHashMap14.put(w1.t.USER_DATA.a(), linkedHashMap12);
                                        linkedHashMap14.put(w1.t.APP_DATA.a(), linkedHashMap13);
                                        linkedHashMap14.putAll(linkedHashMap6);
                                        int i16 = w1.m.f13931c[bVar2.ordinal()];
                                        if (i16 != 1) {
                                            if (i16 == 2 && !arrayList2.isEmpty()) {
                                                r02 = new ArrayList();
                                                Iterator it4 = arrayList2.iterator();
                                                while (it4.hasNext()) {
                                                    Map map2 = (Map) it4.next();
                                                    LinkedHashMap linkedHashMap15 = new LinkedHashMap();
                                                    linkedHashMap15.putAll(linkedHashMap14);
                                                    linkedHashMap15.putAll(map2);
                                                    r02.add(linkedHashMap15);
                                                }
                                            }
                                        } else if (obj6 != null) {
                                            LinkedHashMap linkedHashMap16 = new LinkedHashMap();
                                            linkedHashMap16.putAll(linkedHashMap14);
                                            linkedHashMap16.put(w1.r.EVENT_NAME.a(), w1.x.MOBILE_APP_INSTALL.a());
                                            linkedHashMap16.put(w1.r.EVENT_TIME.a(), obj6);
                                            r02 = U7.a(linkedHashMap16);
                                        }
                                        if (r02 == 0) {
                                            w1.q.b().addAll(r02);
                                            int max = Math.max(0, w1.q.b().size() - 1000);
                                            if (max > 0) {
                                                List m6 = AbstractC1729h.m(w1.q.b(), max);
                                                if ((m6 instanceof H5.a) && !(m6 instanceof H5.c)) {
                                                    G5.t.d("kotlin.collections.MutableList", m6);
                                                    throw th;
                                                }
                                                w1.q.f13942d = m6;
                                            }
                                            int min = Math.min(w1.q.b().size(), 10);
                                            List b7 = w1.q.b();
                                            L5.d dVar3 = new L5.d(0, min - 1, 1);
                                            if (dVar3.isEmpty()) {
                                                x6 = t5.p.f13078H;
                                            } else {
                                                x6 = AbstractC1729h.x(b7.subList(0, dVar3.f1944L + 1));
                                            }
                                            w1.q.b().subList(0, min).clear();
                                            JSONArray jSONArray = new JSONArray((Collection) x6);
                                            LinkedHashMap linkedHashMap17 = new LinkedHashMap();
                                            linkedHashMap17.put("data", jSONArray);
                                            w1.o oVar2 = w1.q.f13941c;
                                            if (oVar2 != null) {
                                                linkedHashMap17.put("accessKey", oVar2.f13937c);
                                                JSONObject jSONObject2 = new JSONObject(linkedHashMap17);
                                                C1501b c1501b5 = H.f1999d;
                                                F f2 = F.APP_EVENTS;
                                                String jSONObject3 = jSONObject2.toString(2);
                                                G5.i.e("jsonBodyStr.toString(2)", jSONObject3);
                                                String str24 = str4;
                                                String str25 = str3;
                                                C1501b.t(f2, str25, "\nTransformed_CAPI_JSON:\nURL: %s\nFROM=========\n%s\n>>>>>>TO>>>>>>\n%s\n=============\n", str24, c1693a, jSONObject3);
                                                String jSONObject4 = jSONObject2.toString();
                                                Map d7 = t5.s.d(new C1678f("Content-Type", "application/json"));
                                                w1.p pVar = new w1.p(x6);
                                                G5.i.f("urlStr", str24);
                                                try {
                                                    URLConnection openConnection = new URL(str24).openConnection();
                                                    G5.i.d("null cannot be cast to non-null type java.net.HttpURLConnection", openConnection);
                                                    HttpURLConnection httpURLConnection = (HttpURLConnection) openConnection;
                                                    String str26 = str2;
                                                    httpURLConnection.setRequestMethod(str26);
                                                    Set<String> keySet = d7.keySet();
                                                    if (keySet != null) {
                                                        for (String str27 : keySet) {
                                                            httpURLConnection.setRequestProperty(str27, (String) d7.get(str27));
                                                        }
                                                    }
                                                    if (!httpURLConnection.getRequestMethod().equals(str26) && !httpURLConnection.getRequestMethod().equals("PUT")) {
                                                        z3 = false;
                                                        httpURLConnection.setDoOutput(z3);
                                                        httpURLConnection.setConnectTimeout(60000);
                                                        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream());
                                                        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(bufferedOutputStream, "UTF-8"));
                                                        bufferedWriter.write(jSONObject4);
                                                        bufferedWriter.flush();
                                                        bufferedWriter.close();
                                                        bufferedOutputStream.close();
                                                        StringBuilder sb2 = new StringBuilder();
                                                        if (w1.q.f13939a.contains(Integer.valueOf(httpURLConnection.getResponseCode()))) {
                                                            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream(), "UTF-8"));
                                                            while (true) {
                                                                try {
                                                                    String readLine = bufferedReader.readLine();
                                                                    if (readLine != null) {
                                                                        sb2.append(readLine);
                                                                    } else {
                                                                        bufferedReader.close();
                                                                    }
                                                                } finally {
                                                                }
                                                            }
                                                        }
                                                        String sb3 = sb2.toString();
                                                        G5.i.e("connResponseSB.toString()", sb3);
                                                        C1501b c1501b6 = H.f1999d;
                                                        C1501b.t(F.APP_EVENTS, str25, "\nResponse Received: \n%s\n%s", sb3, Integer.valueOf(httpURLConnection.getResponseCode()));
                                                        pVar.invoke(sb3, Integer.valueOf(httpURLConnection.getResponseCode()));
                                                        return;
                                                    }
                                                    z3 = true;
                                                    httpURLConnection.setDoOutput(z3);
                                                    httpURLConnection.setConnectTimeout(60000);
                                                    BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(httpURLConnection.getOutputStream());
                                                    BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(bufferedOutputStream2, "UTF-8"));
                                                    bufferedWriter2.write(jSONObject4);
                                                    bufferedWriter2.flush();
                                                    bufferedWriter2.close();
                                                    bufferedOutputStream2.close();
                                                    StringBuilder sb22 = new StringBuilder();
                                                    if (w1.q.f13939a.contains(Integer.valueOf(httpURLConnection.getResponseCode()))) {
                                                    }
                                                    String sb32 = sb22.toString();
                                                    G5.i.e("connResponseSB.toString()", sb32);
                                                    C1501b c1501b62 = H.f1999d;
                                                    C1501b.t(F.APP_EVENTS, str25, "\nResponse Received: \n%s\n%s", sb32, Integer.valueOf(httpURLConnection.getResponseCode()));
                                                    pVar.invoke(sb32, Integer.valueOf(httpURLConnection.getResponseCode()));
                                                    return;
                                                } catch (UnknownHostException e9) {
                                                    C1501b c1501b7 = H.f1999d;
                                                    C1501b.t(F.APP_EVENTS, str25, "Connection failed, retrying: \n%s", e9.toString());
                                                    pVar.invoke(th, 503);
                                                    return;
                                                } catch (IOException e10) {
                                                    C1501b c1501b8 = H.f1999d;
                                                    C1501b.t(F.DEVELOPER_ERRORS, str25, "Send to server failed: \n%s", e10.toString());
                                                    return;
                                                }
                                            }
                                            Throwable th4 = th;
                                            G5.i.i(str);
                                            throw th4;
                                        }
                                        return;
                                    }
                                }
                                r02 = th;
                                if (r02 == 0) {
                                }
                            } else {
                                G5.i.i("credentials");
                                throw null;
                            }
                        } else {
                            G5.i.i("credentials");
                            throw null;
                        }
                    } catch (C1685m e11) {
                        C1501b c1501b9 = H.f1999d;
                        C1501b.t(F.DEVELOPER_ERRORS, "CAPITransformerWebRequests", "\n Credentials not initialized Error when logging: \n%s", e11);
                        return;
                    }
                } else {
                    C1501b c1501b10 = H.f1999d;
                    C1501b.t(F.DEVELOPER_ERRORS, "CAPITransformerWebRequests", "\n GraphPathComponents Error when logging: \n%s", c1693a2);
                    return;
                }
                break;
            case 4:
                O3.q qVar = ((O3.p) ((Map.Entry) this.f13449L).getKey()).f3248a;
                if (qVar.e()) {
                    FirebaseMessaging firebaseMessaging = (FirebaseMessaging) qVar.f3253e;
                    A a12 = FirebaseMessaging.f7086l;
                    firebaseMessaging.k();
                    return;
                }
                return;
            default:
                x1.g gVar = (x1.g) this.f13449L;
                if (!R1.a.b(x1.g.class)) {
                    try {
                        G5.i.f("this$0", gVar);
                        gVar.b();
                        return;
                    } catch (Throwable th5) {
                        R1.a.a(th5, x1.g.class);
                        return;
                    }
                }
                return;
        }
    }

    public /* synthetic */ RunnableC1772g(Map.Entry entry, E3.a aVar) {
        this.f13448H = 4;
        this.f13449L = entry;
    }
}
