package com.google.android.material.timepicker;

import J2.N;
import J5.B;
import android.content.Context;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.os.Trace;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import b0.C0420d;
import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.google.android.material.textfield.TextInputLayout;
import com.google.firebase.storage.t;
import f.m;
import g0.C0743p;
import io.flutter.plugin.platform.p;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.net.UnknownHostException;
import java.nio.MappedByteBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.RandomAccess;
import java.util.Set;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.v;
import l0.AbstractComponentCallbacksC0965x;
import l0.C0930M;
import o4.AbstractC1032b;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.metadata.HttpHeaders;
import org.apache.tika.parser.external.ExternalParser;
import org.apache.tika.pipes.PipesServer;
import org.apache.tika.utils.StringUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import q2.C1159d;
import q2.E;
import q2.z;
import r2.AbstractC1192f;
import r2.AbstractC1198l;
import u7.C1312b;
import u7.C1313c;
import u7.C1315e;
import u7.C1318h;
import w0.AbstractC1404c;
import x7.C1496e;
import x7.C1501j;
import y0.AbstractC1527v;
import y0.C1519n;
import y7.o;
import y7.s;

/* loaded from: classes.dex */
public final /* synthetic */ class e implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10602a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f10603b;

    public /* synthetic */ e(Object obj, int i9) {
        this.f10602a = i9;
        this.f10603b = obj;
    }

    private final void a() {
        C0743p c0743p = (C0743p) this.f10603b;
        synchronized (c0743p.f12075d) {
            try {
                if (c0743p.f12079h == null) {
                    return;
                }
                try {
                    R.i c3 = c0743p.c();
                    int i9 = c3.f5657f;
                    if (i9 == 2) {
                        synchronized (c0743p.f12075d) {
                        }
                    }
                    if (i9 != 0) {
                        throw new RuntimeException("fetchFonts result is not OK. (" + i9 + ")");
                    }
                    try {
                        int i10 = Q.f.f5375a;
                        Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                        Y7.b bVar = c0743p.f12074c;
                        Context context = c0743p.f12072a;
                        bVar.getClass();
                        R.i[] iVarArr = {c3};
                        t2.c cVar = L.f.f4127a;
                        Trace.beginSection(android.support.v4.media.session.b.B("TypefaceCompat.createFromFontInfo"));
                        try {
                            Typeface c9 = L.f.f4127a.c(context, iVarArr, 0);
                            Trace.endSection();
                            MappedByteBuffer z8 = u2.i.z(c0743p.f12072a, c3.f5652a);
                            if (z8 == null || c9 == null) {
                                throw new RuntimeException("Unable to open file.");
                            }
                            try {
                                Trace.beginSection("EmojiCompat.MetadataRepo.create");
                                B b9 = new B(c9, AbstractC1192f.n(z8));
                                Trace.endSection();
                                synchronized (c0743p.f12075d) {
                                    try {
                                        AbstractC1032b abstractC1032b = c0743p.f12079h;
                                        if (abstractC1032b != null) {
                                            abstractC1032b.J(b9);
                                        }
                                    } finally {
                                    }
                                }
                                c0743p.b();
                            } finally {
                                int i11 = Q.f.f5375a;
                            }
                        } finally {
                            Trace.endSection();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                } catch (Throwable th2) {
                    synchronized (c0743p.f12075d) {
                        try {
                            AbstractC1032b abstractC1032b2 = c0743p.f12079h;
                            if (abstractC1032b2 != null) {
                                abstractC1032b2.I(th2);
                            }
                            c0743p.b();
                        } finally {
                        }
                    }
                }
            } finally {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0555  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0705 A[Catch: IOException -> 0x06a8, UnknownHostException -> 0x06ab, TRY_LEAVE, TryCatch #12 {UnknownHostException -> 0x06ab, IOException -> 0x06a8, blocks: (B:157:0x0673, B:159:0x068e, B:160:0x0692, B:162:0x0698, B:164:0x06ae, B:166:0x06b8, B:170:0x06c8, B:172:0x0705, B:178:0x0720, B:186:0x0726, B:187:0x0729, B:188:0x072a), top: B:156:0x0673 }] */
    /* JADX WARN: Removed duplicated region for block: B:201:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:261:0x047c  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x04b1 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v130, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v145, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v147, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v52 */
    /* JADX WARN: Type inference failed for: r0v53, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r7v21, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r8v21, types: [java.lang.Object, java.util.Map] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        t2.g gVar;
        String str;
        z zVar;
        E e9;
        String str2;
        String str3;
        String str4;
        Throwable th;
        ?? r02;
        boolean z8;
        List list;
        int i9;
        LinkedHashMap linkedHashMap;
        int i10;
        t2.a aVar;
        LinkedHashMap linkedHashMap2;
        String str5;
        LinkedHashMap linkedHashMap3;
        int i11;
        String str6;
        ArrayList arrayList;
        t2.j jVar;
        LinkedHashMap linkedHashMap4;
        int i12;
        int i13;
        t2.e eVar;
        int i14;
        String w9;
        TelephonyManager telephonyManager;
        int i15 = 8;
        String str7 = null;
        switch (this.f10602a) {
            case 0:
                ((f) this.f10603b).f();
                return;
            case 1:
                t tVar = (t) this.f10603b;
                try {
                    tVar.k();
                    return;
                } finally {
                    tVar.a();
                }
            case 2:
                e3.j jVar2 = (e3.j) this.f10603b;
                jVar2.getClass();
                ((f3.h) jVar2.f11571d).f(new e3.g(jVar2, 1));
                return;
            case 3:
                f.j jVar3 = (f.j) this.f10603b;
                Runnable runnable = jVar3.f11856b;
                if (runnable != null) {
                    runnable.run();
                    jVar3.f11856b = null;
                    return;
                }
                return;
            case 4:
                m.c((m) this.f10603b);
                return;
            case 5:
                a();
                return;
            case 6:
                ((p) this.f10603b).f(false);
                return;
            case 7:
                O6.B b9 = (O6.B) this.f10603b;
                b9.f5047c = false;
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) b9.f5049e;
                C0420d c0420d = sideSheetBehavior.f10475i;
                if (c0420d != null && c0420d.f()) {
                    b9.e(b9.f5046b);
                    return;
                } else {
                    if (sideSheetBehavior.f10474h == 2) {
                        sideSheetBehavior.r(b9.f5046b);
                        return;
                    }
                    return;
                }
            case 8:
                AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x = (AbstractComponentCallbacksC0965x) this.f10603b;
                abstractComponentCallbacksC0965x.d0.f13849e.c(abstractComponentCallbacksC0965x.f13996d);
                abstractComponentCallbacksC0965x.f13996d = null;
                return;
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                Iterator it = ((C0930M) this.f10603b).f13781n.iterator();
                if (it.hasNext()) {
                    it.next().getClass();
                    throw new ClassCastException();
                }
                return;
            case 10:
                ((l4.d) this.f10603b).t(true);
                return;
            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                l4.j jVar4 = (l4.j) this.f10603b;
                boolean isPopupShowing = jVar4.f14060h.isPopupShowing();
                jVar4.t(isPopupShowing);
                jVar4.m = isPopupShowing;
                return;
            case 12:
                ((TextInputLayout) this.f10603b).f10536d.requestLayout();
                return;
            case 13:
                ExternalParser.lambda$ignoreStream$0((InputStream) this.f10603b);
                return;
            case 14:
                ((C1159d) this.f10603b).a();
                return;
            case 15:
                String str8 = "POST";
                z zVar2 = (z) this.f10603b;
                String str9 = zVar2.f15590b;
                List O5 = str9 != null ? P7.h.O(str9, new String[]{"/"}, 0, 6) : null;
                E e10 = E.f15453d;
                String str10 = "CAPITransformerWebRequests";
                if (O5 == null || O5.size() != 2) {
                    i4.e eVar2 = J2.B.f3472c;
                    i4.e.m(e10, "CAPITransformerWebRequests", "\n GraphPathComponents Error when logging: \n%s", zVar2);
                    return;
                }
                try {
                    gVar = t2.h.f16217c;
                } catch (C1501j e11) {
                    e = e11;
                    str7 = "CAPITransformerWebRequests";
                }
                try {
                    if (gVar == null) {
                        k.k("credentials");
                        throw null;
                    }
                    String str11 = gVar.f16213b;
                    if (gVar == null) {
                        k.k("credentials");
                        throw null;
                    }
                    String str12 = str11 + "/capi/" + gVar.f16212a + "/events";
                    JSONObject jSONObject = zVar2.f15591c;
                    E e12 = E.f15452c;
                    if (jSONObject != null) {
                        LinkedHashMap J8 = s.J(N.h(jSONObject));
                        String str13 = zVar2.f15593e;
                        k.d(str13, "null cannot be cast to non-null type kotlin.Any");
                        th = null;
                        String str14 = "custom_events";
                        J8.put("custom_events", str13);
                        StringBuilder sb = new StringBuilder();
                        for (String str15 : J8.keySet()) {
                            sb.append(str15);
                            sb.append(" : ");
                            sb.append(J8.get(str15));
                            sb.append(System.getProperty("line.separator"));
                        }
                        i4.e eVar3 = J2.B.f3472c;
                        i4.e.m(e12, "CAPITransformerWebRequests", "\nGraph Request data: \n\n%s \n\n", sb);
                        Object obj = t2.f.f16209a;
                        LinkedHashMap linkedHashMap5 = new LinkedHashMap();
                        LinkedHashMap linkedHashMap6 = new LinkedHashMap();
                        int i16 = 1;
                        ArrayList arrayList2 = new ArrayList();
                        LinkedHashMap linkedHashMap7 = new LinkedHashMap();
                        Object obj2 = J8.get("event");
                        str3 = "credentials";
                        k.d(obj2, "null cannot be cast to non-null type kotlin.String");
                        String str16 = (String) obj2;
                        if (str16.equals("MOBILE_APP_INSTALL")) {
                            e9 = e10;
                            i9 = 1;
                        } else if (str16.equals("CUSTOM_APP_EVENTS")) {
                            e9 = e10;
                            i9 = 2;
                        } else {
                            e9 = e10;
                            i9 = 3;
                        }
                        if (i9 == 3) {
                            linkedHashMap = linkedHashMap6;
                            i10 = 3;
                        } else {
                            Iterator it2 = J8.entrySet().iterator();
                            while (it2.hasNext()) {
                                Map.Entry entry = (Map.Entry) it2.next();
                                String rawValue = (String) entry.getKey();
                                Iterator it3 = it2;
                                Object value = entry.getValue();
                                String str17 = str8;
                                String str18 = "rawValue";
                                k.f(rawValue, "rawValue");
                                String str19 = str10;
                                t2.a[] values = t2.a.values();
                                z zVar3 = zVar2;
                                int length = values.length;
                                int i17 = 0;
                                while (true) {
                                    if (i17 < length) {
                                        int i18 = length;
                                        aVar = values[i17];
                                        int i19 = i17;
                                        if (!aVar.f16194a.equals(rawValue)) {
                                            i17 = i19 + 1;
                                            length = i18;
                                        }
                                    } else {
                                        aVar = null;
                                    }
                                }
                                String str20 = str12;
                                if (aVar != null) {
                                    k.f(value, "value");
                                    ?? r03 = t2.f.f16209a;
                                    t2.e eVar4 = (t2.e) r03.get(aVar);
                                    if (eVar4 == null || (i12 = eVar4.f16207a) == 0) {
                                        linkedHashMap2 = J8;
                                    } else {
                                        int d4 = B.j.d(i12);
                                        if (d4 != 0) {
                                            linkedHashMap2 = J8;
                                            if (d4 == i16 && (eVar = (t2.e) r03.get(aVar)) != null && (i14 = eVar.f16208b) != 0) {
                                                linkedHashMap6.put(h.e.e(i14), value);
                                            }
                                        } else {
                                            linkedHashMap2 = J8;
                                            if (aVar == t2.a.USER_DATA) {
                                                try {
                                                    linkedHashMap5.putAll(N.h(new JSONObject((String) value)));
                                                } catch (JSONException e13) {
                                                    i4.e eVar5 = J2.B.f3472c;
                                                    i4.e.m(e12, "AppEventsConversionsAPITransformer", "\n transformEvents JSONException: \n%s\n%s", value, e13);
                                                }
                                            } else {
                                                t2.e eVar6 = (t2.e) r03.get(aVar);
                                                if (eVar6 != null && (i13 = eVar6.f16208b) != 0) {
                                                    linkedHashMap5.put(h.e.e(i13), value);
                                                }
                                            }
                                        }
                                    }
                                    str5 = str14;
                                    linkedHashMap3 = linkedHashMap6;
                                } else {
                                    linkedHashMap2 = J8;
                                    boolean equals = rawValue.equals(str14);
                                    boolean z9 = value instanceof String;
                                    str5 = str14;
                                    if (i9 == 2 && equals && z9) {
                                        k.d(value, "null cannot be cast to non-null type kotlin.String");
                                        String appEvents = (String) value;
                                        k.f(appEvents, "appEvents");
                                        ArrayList arrayList3 = new ArrayList();
                                        try {
                                            Iterator it4 = N.g(new JSONArray(appEvents)).iterator();
                                            while (it4.hasNext()) {
                                                arrayList3.add(N.h(new JSONObject((String) it4.next())));
                                            }
                                        } catch (JSONException e14) {
                                            linkedHashMap3 = linkedHashMap6;
                                            i4.e eVar7 = J2.B.f3472c;
                                            i4.e.m(e12, "AppEventsConversionsAPITransformer", "\n transformEvents JSONException: \n%s\n%s", appEvents, e14);
                                        }
                                        if (arrayList3.isEmpty()) {
                                            linkedHashMap3 = linkedHashMap6;
                                            arrayList = null;
                                            if (arrayList == null) {
                                                arrayList2.addAll(arrayList);
                                            }
                                        } else {
                                            arrayList = new ArrayList();
                                            Iterator it5 = arrayList3.iterator();
                                            while (it5.hasNext()) {
                                                Map map = (Map) it5.next();
                                                LinkedHashMap linkedHashMap8 = new LinkedHashMap();
                                                LinkedHashMap linkedHashMap9 = new LinkedHashMap();
                                                for (String str21 : map.keySet()) {
                                                    k.f(str21, str18);
                                                    String str22 = str18;
                                                    t2.j[] values2 = t2.j.values();
                                                    Iterator it6 = it5;
                                                    int length2 = values2.length;
                                                    int i20 = 0;
                                                    while (true) {
                                                        if (i20 < length2) {
                                                            int i21 = i20;
                                                            jVar = values2[i21];
                                                            int i22 = length2;
                                                            if (!jVar.f16254a.equals(str21)) {
                                                                i20 = i21 + 1;
                                                                length2 = i22;
                                                            }
                                                        } else {
                                                            jVar = null;
                                                        }
                                                    }
                                                    t2.d dVar = (t2.d) t2.f.f16210b.get(jVar);
                                                    if (jVar == null || dVar == null) {
                                                        linkedHashMap4 = linkedHashMap6;
                                                    } else {
                                                        linkedHashMap4 = linkedHashMap6;
                                                        int i23 = dVar.f16206b;
                                                        int i24 = dVar.f16205a;
                                                        if (i24 == 0) {
                                                            try {
                                                                String d7 = h.e.d(i23);
                                                                if (jVar == t2.j.EVENT_NAME && ((String) map.get(str21)) != null) {
                                                                    Object obj3 = map.get(str21);
                                                                    k.d(obj3, "null cannot be cast to non-null type kotlin.String");
                                                                    String str23 = (String) obj3;
                                                                    ?? r72 = t2.f.f16211c;
                                                                    if (r72.containsKey(str23)) {
                                                                        t2.i iVar = (t2.i) r72.get(str23);
                                                                        str23 = iVar != null ? iVar.f16235a : StringUtils.EMPTY;
                                                                    }
                                                                    linkedHashMap9.put(d7, str23);
                                                                } else if (jVar == t2.j.EVENT_TIME && ((Integer) map.get(str21)) != null) {
                                                                    Object obj4 = map.get(str21);
                                                                    k.d(obj4, "null cannot be cast to non-null type kotlin.Any");
                                                                    Object a2 = t2.f.a(obj4, str21);
                                                                    k.d(a2, "null cannot be cast to non-null type kotlin.Any");
                                                                    linkedHashMap9.put(d7, a2);
                                                                }
                                                            } catch (ClassCastException e15) {
                                                                i4.e eVar8 = J2.B.f3472c;
                                                                i4.e.m(e12, "AppEventsConversionsAPITransformer", "\n transformEvents ClassCastException: \n %s ", android.support.v4.media.session.b.z(e15));
                                                            }
                                                        } else if (i24 == 3) {
                                                            String d9 = h.e.d(i23);
                                                            Object obj5 = map.get(str21);
                                                            k.d(obj5, "null cannot be cast to non-null type kotlin.Any");
                                                            Object a4 = t2.f.a(obj5, str21);
                                                            k.d(a4, "null cannot be cast to non-null type kotlin.Any");
                                                            linkedHashMap8.put(d9, a4);
                                                        }
                                                    }
                                                    str18 = str22;
                                                    it5 = it6;
                                                    linkedHashMap6 = linkedHashMap4;
                                                }
                                                LinkedHashMap linkedHashMap10 = linkedHashMap6;
                                                String str24 = str18;
                                                Iterator it7 = it5;
                                                if (!linkedHashMap8.isEmpty()) {
                                                    linkedHashMap9.put("custom_data", linkedHashMap8);
                                                }
                                                arrayList.add(linkedHashMap9);
                                                str18 = str24;
                                                it5 = it7;
                                                linkedHashMap6 = linkedHashMap10;
                                            }
                                            linkedHashMap3 = linkedHashMap6;
                                            if (arrayList == null) {
                                            }
                                        }
                                    } else {
                                        linkedHashMap3 = linkedHashMap6;
                                        int i25 = 3;
                                        int[] e16 = B.j.e(3);
                                        int length3 = e16.length;
                                        int i26 = 0;
                                        while (true) {
                                            if (i26 >= length3) {
                                                i11 = 0;
                                            } else {
                                                i11 = e16[i26];
                                                if (i11 == 1) {
                                                    str6 = "data_processing_options";
                                                } else if (i11 == 2) {
                                                    str6 = "data_processing_options_country";
                                                } else {
                                                    if (i11 != i25) {
                                                        throw null;
                                                    }
                                                    str6 = "data_processing_options_state";
                                                }
                                                if (!str6.equals(rawValue)) {
                                                    i26++;
                                                    i25 = 3;
                                                }
                                            }
                                        }
                                        if (i11 != 0) {
                                            linkedHashMap7.put(rawValue, value);
                                        }
                                    }
                                }
                                it2 = it3;
                                str8 = str17;
                                str10 = str19;
                                zVar2 = zVar3;
                                str12 = str20;
                                J8 = linkedHashMap2;
                                str14 = str5;
                                linkedHashMap6 = linkedHashMap3;
                                i16 = 1;
                            }
                            linkedHashMap = linkedHashMap6;
                            i10 = 3;
                        }
                        str = str8;
                        zVar = zVar2;
                        str2 = str10;
                        str4 = str12;
                        LinkedHashMap linkedHashMap11 = J8;
                        if (i9 != i10) {
                            Object obj6 = linkedHashMap11.get("install_timestamp");
                            LinkedHashMap linkedHashMap12 = new LinkedHashMap();
                            linkedHashMap12.put("action_source", "app");
                            linkedHashMap12.put("user_data", linkedHashMap5);
                            linkedHashMap12.put("app_data", linkedHashMap);
                            linkedHashMap12.putAll(linkedHashMap7);
                            int d10 = B.j.d(i9);
                            if (d10 != 0) {
                                if (d10 == 1 && !arrayList2.isEmpty()) {
                                    r02 = new ArrayList();
                                    Iterator it8 = arrayList2.iterator();
                                    while (it8.hasNext()) {
                                        Map map2 = (Map) it8.next();
                                        LinkedHashMap linkedHashMap13 = new LinkedHashMap();
                                        linkedHashMap13.putAll(linkedHashMap12);
                                        linkedHashMap13.putAll(map2);
                                        r02.add(linkedHashMap13);
                                    }
                                }
                            } else if (obj6 != null) {
                                LinkedHashMap linkedHashMap14 = new LinkedHashMap();
                                linkedHashMap14.putAll(linkedHashMap12);
                                linkedHashMap14.put("event_name", "MobileAppInstall");
                                linkedHashMap14.put("event_time", obj6);
                                r02 = AbstractC1198l.m(linkedHashMap14);
                            }
                            if (r02 != 0) {
                                return;
                            }
                            t2.h.b().addAll(r02);
                            int max = Math.max(0, t2.h.b().size() - 1000);
                            List list2 = o.f17859a;
                            if (max > 0) {
                                List b10 = t2.h.b();
                                if (max < 0) {
                                    throw new IllegalArgumentException(U4.e.g("Requested element count ", max, " is less than zero.").toString());
                                }
                                if (max == 0) {
                                    list = y7.g.c0(b10);
                                } else {
                                    int size = b10.size() - max;
                                    if (size <= 0) {
                                        list = list2;
                                    } else if (size == 1) {
                                        list = AbstractC1198l.m(y7.g.U(b10));
                                    } else {
                                        ArrayList arrayList4 = new ArrayList(size);
                                        if (b10 instanceof RandomAccess) {
                                            int size2 = b10.size();
                                            while (max < size2) {
                                                arrayList4.add(b10.get(max));
                                                max++;
                                            }
                                        } else {
                                            ListIterator listIterator = b10.listIterator(max);
                                            while (listIterator.hasNext()) {
                                                arrayList4.add(listIterator.next());
                                            }
                                        }
                                        list = arrayList4;
                                    }
                                }
                                if ((list instanceof J7.a) && !(list instanceof J7.b)) {
                                    v.d(list, "kotlin.collections.MutableList");
                                    throw th;
                                }
                                t2.h.f16218d = list;
                            }
                            int min = Math.min(t2.h.b().size(), 10);
                            List b11 = t2.h.b();
                            M7.f fVar = new M7.f(0, min - 1, 1);
                            if (!fVar.isEmpty()) {
                                list2 = y7.g.c0(b11.subList(0, fVar.f4412b + 1));
                            }
                            t2.h.b().subList(0, min).clear();
                            JSONArray jSONArray = new JSONArray((Collection) list2);
                            LinkedHashMap linkedHashMap15 = new LinkedHashMap();
                            linkedHashMap15.put("data", jSONArray);
                            t2.g gVar2 = t2.h.f16217c;
                            if (gVar2 == null) {
                                Throwable th2 = th;
                                k.k(str3);
                                throw th2;
                            }
                            linkedHashMap15.put("accessKey", gVar2.f16214c);
                            JSONObject jSONObject2 = new JSONObject(linkedHashMap15);
                            i4.e eVar9 = J2.B.f3472c;
                            String jSONObject3 = jSONObject2.toString(2);
                            k.e(jSONObject3, "jsonBodyStr.toString(2)");
                            String urlStr = str4;
                            String str25 = str2;
                            i4.e.m(e12, str25, "\nTransformed_CAPI_JSON:\nURL: %s\nFROM=========\n%s\n>>>>>>TO>>>>>>\n%s\n=============\n", urlStr, zVar, jSONObject3);
                            String jSONObject4 = jSONObject2.toString();
                            Map E8 = s.E(new C1496e(HttpHeaders.CONTENT_TYPE, "application/json"));
                            U7.p pVar = new U7.p(list2, 1);
                            k.f(urlStr, "urlStr");
                            try {
                                URLConnection openConnection = new URL(urlStr).openConnection();
                                k.d(openConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                                HttpURLConnection httpURLConnection = (HttpURLConnection) openConnection;
                                String str26 = str;
                                httpURLConnection.setRequestMethod(str26);
                                Set<String> keySet = E8.keySet();
                                if (keySet != null) {
                                    for (String str27 : keySet) {
                                        httpURLConnection.setRequestProperty(str27, (String) E8.get(str27));
                                    }
                                }
                                if (!httpURLConnection.getRequestMethod().equals(str26) && !httpURLConnection.getRequestMethod().equals("PUT")) {
                                    z8 = false;
                                    httpURLConnection.setDoOutput(z8);
                                    httpURLConnection.setConnectTimeout(60000);
                                    BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream());
                                    BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(bufferedOutputStream, "UTF-8"));
                                    bufferedWriter.write(jSONObject4);
                                    bufferedWriter.flush();
                                    bufferedWriter.close();
                                    bufferedOutputStream.close();
                                    StringBuilder sb2 = new StringBuilder();
                                    if (t2.h.f16215a.contains(Integer.valueOf(httpURLConnection.getResponseCode()))) {
                                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream(), "UTF-8"));
                                        while (true) {
                                            try {
                                                String readLine = bufferedReader.readLine();
                                                if (readLine != null) {
                                                    sb2.append(readLine);
                                                } else {
                                                    bufferedReader.close();
                                                }
                                            } catch (Throwable th3) {
                                                try {
                                                    throw th3;
                                                } catch (Throwable th4) {
                                                    AbstractC1404c.c(bufferedReader, th3);
                                                    throw th4;
                                                }
                                            }
                                        }
                                    }
                                    String sb3 = sb2.toString();
                                    k.e(sb3, "connResponseSB.toString()");
                                    i4.e eVar10 = J2.B.f3472c;
                                    i4.e.m(e12, str25, "\nResponse Received: \n%s\n%s", sb3, Integer.valueOf(httpURLConnection.getResponseCode()));
                                    pVar.invoke(sb3, Integer.valueOf(httpURLConnection.getResponseCode()));
                                    return;
                                }
                                z8 = true;
                                httpURLConnection.setDoOutput(z8);
                                httpURLConnection.setConnectTimeout(60000);
                                BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(httpURLConnection.getOutputStream());
                                BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(bufferedOutputStream2, "UTF-8"));
                                bufferedWriter2.write(jSONObject4);
                                bufferedWriter2.flush();
                                bufferedWriter2.close();
                                bufferedOutputStream2.close();
                                StringBuilder sb22 = new StringBuilder();
                                if (t2.h.f16215a.contains(Integer.valueOf(httpURLConnection.getResponseCode()))) {
                                }
                                String sb32 = sb22.toString();
                                k.e(sb32, "connResponseSB.toString()");
                                i4.e eVar102 = J2.B.f3472c;
                                i4.e.m(e12, str25, "\nResponse Received: \n%s\n%s", sb32, Integer.valueOf(httpURLConnection.getResponseCode()));
                                pVar.invoke(sb32, Integer.valueOf(httpURLConnection.getResponseCode()));
                                return;
                            } catch (UnknownHostException e17) {
                                i4.e eVar11 = J2.B.f3472c;
                                i4.e.m(e12, str25, "Connection failed, retrying: \n%s", e17.toString());
                                pVar.invoke(th, 503);
                                return;
                            } catch (IOException e18) {
                                i4.e eVar12 = J2.B.f3472c;
                                i4.e.m(e9, str25, "Send to server failed: \n%s", e18.toString());
                                return;
                            }
                        }
                    } else {
                        str = "POST";
                        zVar = zVar2;
                        e9 = e10;
                        str2 = "CAPITransformerWebRequests";
                        str3 = "credentials";
                        str4 = str12;
                        th = null;
                    }
                    r02 = th;
                    if (r02 != 0) {
                    }
                } catch (C1501j e19) {
                    e = e19;
                    i4.e eVar13 = J2.B.f3472c;
                    i4.e.m(e10, str7, "\n Credentials not initialized Error when logging: \n%s", e);
                    return;
                }
                break;
            case 16:
                u2.g this$0 = (u2.g) this.f10603b;
                if (O2.a.b(u2.g.class)) {
                    return;
                }
                try {
                    k.f(this$0, "this$0");
                    this$0.b();
                    return;
                } catch (Throwable th5) {
                    O2.a.a(th5, u2.g.class);
                    return;
                }
            case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                C1313c c1313c = (C1313c) this.f10603b;
                if (c1313c.f16661j) {
                    return;
                }
                while (true) {
                    C1312b c1312b = (C1312b) c1313c.f16656e.poll();
                    if (c1312b == null) {
                        c1313c.f16658g.postDelayed(c1313c.f16659h, c1313c.f16662k);
                        return;
                    }
                    HashMap hashMap = c1313c.f16657f;
                    v.a(hashMap);
                    Long l = (Long) hashMap.remove(c1312b);
                    if (l != null) {
                        c1313c.f16654c.remove(l);
                        c1313c.f16655d.remove(l);
                        new B((Object) ((C1315e) c1313c.f16652a.f16337a).f16666a, "dev.flutter.pigeon.webview_flutter_android.PigeonInternalInstanceManager.removeStrongReference", C1315e.f16665b.getValue(), (Object) null, 16).E(AbstractC1198l.m(l), new e3.g(new C1318h(l.longValue()), i15));
                    }
                }
            default:
                C1519n c1519n = (C1519n) this.f10603b;
                W0.f fVar2 = (W0.f) c1519n.f17705a.get();
                if (fVar2 != null) {
                    int b12 = c1519n.f17707c.b();
                    W0.g gVar3 = fVar2.f7184a;
                    synchronized (gVar3) {
                        int i27 = gVar3.f7203n;
                        if (i27 == 0 || gVar3.f7196e) {
                            if (i27 != b12 || gVar3.f7204o == null) {
                                gVar3.f7203n = b12;
                                if (b12 != 1 && b12 != 0 && b12 != 8) {
                                    if (gVar3.f7204o == null) {
                                        Context context = gVar3.f7192a;
                                        String str28 = AbstractC1527v.f17731a;
                                        if (context != null && (telephonyManager = (TelephonyManager) context.getSystemService("phone")) != null) {
                                            String networkCountryIso = telephonyManager.getNetworkCountryIso();
                                            if (!TextUtils.isEmpty(networkCountryIso)) {
                                                w9 = s8.k.w(networkCountryIso);
                                                gVar3.f7204o = w9;
                                            }
                                        }
                                        w9 = s8.k.w(Locale.getDefault().getCountry());
                                        gVar3.f7204o = w9;
                                    }
                                    gVar3.l = gVar3.a(b12);
                                    gVar3.f7195d.getClass();
                                    long elapsedRealtime = SystemClock.elapsedRealtime();
                                    gVar3.b(gVar3.f7198g > 0 ? (int) (elapsedRealtime - gVar3.f7199h) : 0, gVar3.f7200i, gVar3.l);
                                    gVar3.f7199h = elapsedRealtime;
                                    gVar3.f7200i = 0L;
                                    gVar3.f7202k = 0L;
                                    gVar3.f7201j = 0L;
                                    W0.s sVar = gVar3.f7197f;
                                    sVar.f7236a.clear();
                                    sVar.f7238c = -1;
                                    sVar.f7239d = 0;
                                    sVar.f7240e = 0;
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                return;
        }
    }
}
