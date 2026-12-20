package I8;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.UUID;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: renamed from: I8.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: HmsHiAnalyticsUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class C0633a {
    public static void a() {
        E e10 = W.f3017a;
        e10.getClass();
        Log.i("FormalHASDK", System.lineSeparator() + "======================================= " + System.lineSeparator() + "FormalHASDK_2.2.0.315" + System.lineSeparator() + "=======================================");
        e10.f2964b = 3;
        e10.f2963a = true;
    }

    public static boolean b() {
        return N.f2984b.f2985a != null;
    }

    public static void c(Context context, String str) {
        String str2;
        C0638f c0638f = new C0638f(context);
        W.a("Builder.setEnableImei(boolean isReportAndroidImei) is execute.");
        c0638f.f3046a.f2992d.getClass();
        c0638f.f3047b.f2992d.getClass();
        W.a("Builder.setEnableUDID(boolean isReportUDID) is execute.");
        c0638f.f3046a.f2992d.getClass();
        c0638f.f3047b.f2992d.getClass();
        W.a("Builder.setEnableSN(boolean isReportSN) is execute.");
        c0638f.f3046a.f2992d.getClass();
        c0638f.f3047b.f2992d.getClass();
        c0638f.a(0, str);
        c0638f.a(1, str);
        W.a("Builder.setAppID is execute");
        c0638f.f3049d = "com.huawei.hwid";
        if (c0638f.f3048c == null) {
            W.b("hmsSdk", "analyticsConf create(): context is null,create failed!");
            return;
        }
        W.a("Builder.create() is execute.");
        a0 a0Var = new a0("_hms_config_tag");
        P p10 = new P(c0638f.f3046a);
        W.a("HiAnalyticsInstanceImpl.setOperConf() is executed.TAG: " + a0Var.f3022a);
        a0Var.f3023b.f2956b = p10;
        P p11 = new P(c0638f.f3047b);
        W.a("HiAnalyticsInstanceImpl.setMaintConf() is executed.TAG : " + a0Var.f3022a);
        a0Var.f3023b.f2955a = p11;
        G gA = G.a();
        Context context2 = c0638f.f3048c;
        gA.getClass();
        synchronized (G.f2972c) {
            try {
                if (gA.f2973a != null) {
                    W.f("hmsSdk", "DataManager already initialized.");
                } else {
                    gA.f2973a = context2;
                    Q.a().f3002a.f3072g = gA.f2973a;
                    Q.a().f3002a.f3067b = context2.getPackageName();
                    C0654w c0654wA = C0654w.a();
                    if (c0654wA.f3094a == null) {
                        c0654wA.f3094a = context2;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        C0648p c0648pA = C0648p.a();
        Context context3 = c0638f.f3048c;
        synchronized (c0648pA.f3065b) {
            try {
                if (c0648pA.f3064a == null) {
                    c0648pA.f3064a = context3;
                    C0645m.a().b(context3);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        N.f2984b.f2985a = a0Var;
        G gA2 = G.a();
        String str3 = c0638f.f3049d;
        gA2.getClass();
        W.a("HiAnalyticsDataManager.setAppid(String appid) is execute.");
        Context context4 = gA2.f2973a;
        if (context4 == null) {
            W.e("hmsSdk", "sdk is not init");
            return;
        }
        String packageName = context4.getPackageName();
        if (TextUtils.isEmpty(str3)) {
            W.f("hmsSdk", "checkStrParameter() Parameter verification failure! Parameter:appID");
        } else {
            if (!TextUtils.isEmpty(str3)) {
                str2 = Pattern.compile("[a-zA-Z0-9_][a-zA-Z0-9. _-]{0,255}").matcher(str3).matches() ? "checkString() Parameter is null! Parameter:appID" : "checkString() Parameter verification failure! Parameter:appID";
                Q.a().f3002a.f3068c = str3;
            }
            W.f("hmsSdk", str2);
        }
        str3 = packageName;
        Q.a().f3002a.f3068c = str3;
    }

    public static void d(int i10, String str, LinkedHashMap<String, String> linkedHashMap) {
        if (AbstractC0635c.b() == null || !M.f2981c.a()) {
            return;
        }
        if (i10 != 1 && i10 != 0) {
            W.d("Data type no longer collects range.type: " + i10);
            return;
        }
        a0 a0Var = AbstractC0635c.f3030a;
        StringBuilder sb2 = new StringBuilder("onEvent. TAG: ");
        String str2 = a0Var.f3022a;
        sb2.append(str2);
        sb2.append(", TYPE: ");
        sb2.append(i10);
        sb2.append(", eventId : ");
        sb2.append(str);
        W.d(sb2.toString());
        if (!C0644l.a(256, "eventId", str) || !a0Var.a(i10)) {
            W.e("hmsSdk", "onEvent() parameters check fail. Nothing will be recorded.TAG: " + str2 + ", TYPE: " + i10);
            return;
        }
        if (!C0644l.b(linkedHashMap)) {
            W.e("hmsSdk", "onEvent() parameter mapValue will be cleared.TAG: " + str2 + ", TYPE: " + i10);
            linkedHashMap = null;
        }
        C0648p.a().getClass();
        JSONObject jSONObjectB = C0648p.b(linkedHashMap);
        C0645m.a().getClass();
        C0645m.c(str2, i10, str, jSONObjectB);
    }

    public static void e() {
        if (AbstractC0635c.b() == null || !M.f2981c.a()) {
            return;
        }
        a0 a0Var = AbstractC0635c.f3030a;
        StringBuilder sb2 = new StringBuilder("onReport. TAG: ");
        String str = a0Var.f3022a;
        sb2.append(str);
        sb2.append(", TYPE: -1");
        W.d(sb2.toString());
        C0648p.a().getClass();
        C0645m c0645mA = C0645m.a();
        if (c0645mA.f3055a == null) {
            W.e("hmsSdk", "onReport() null context or SDK was not init.");
        } else {
            W.a("onReport: Before calling runtaskhandler()");
            c0645mA.d(str, AbstractC0635c.c(-1), Q.a().f3002a.f3069d);
        }
    }

    public static void f(int i10, String str, LinkedHashMap<String, String> linkedHashMap) {
        if (AbstractC0635c.b() == null || !M.f2981c.a()) {
            return;
        }
        if (i10 != 1 && i10 != 0) {
            W.d("Data type no longer collects range.type: " + i10);
            return;
        }
        a0 a0Var = AbstractC0635c.f3030a;
        StringBuilder sb2 = new StringBuilder("onStreamEvent. TAG: ");
        String str2 = a0Var.f3022a;
        sb2.append(str2);
        sb2.append(", TYPE: ");
        sb2.append(i10);
        sb2.append(", eventId : ");
        sb2.append(str);
        W.d(sb2.toString());
        if (!C0644l.a(256, "eventId", str) || !a0Var.a(i10)) {
            W.e("hmsSdk", "onStreamEvent() parameters check fail. Nothing will be recorded.TAG: " + str2 + ", TYPE: " + i10);
            return;
        }
        if (!C0644l.b(linkedHashMap)) {
            W.e("hmsSdk", "onStreamEvent() parameter mapValue will be cleared.TAG: " + str2 + ", TYPE: " + i10);
            linkedHashMap = null;
        }
        C0648p.a().getClass();
        JSONObject jSONObjectB = C0648p.b(linkedHashMap);
        C0645m c0645mA = C0645m.a();
        long jCurrentTimeMillis = System.currentTimeMillis();
        c0645mA.getClass();
        C0652u c0652u = new C0652u(a0Var.f3022a, AbstractC0635c.c(i10), str, jSONObjectB.toString(), jCurrentTimeMillis);
        W.c("StreamEventHandler", "Begin to handle stream events...");
        C0637e c0637e = new C0637e();
        c0637e.f3041b = c0652u.f3088c;
        String str3 = c0652u.f3087b;
        c0637e.f3040a = str3;
        c0637e.f3042c = c0652u.f3089d;
        c0637e.f3043d = String.valueOf(c0652u.f3090e);
        if ("oper".equals(str3)) {
            String str4 = c0652u.f3086a;
            Q.a().getClass();
            C c10 = (C) Q.f3000b.get(str4);
            if (c10 != null) {
                c10.a("oper");
            }
        }
        String strReplace = UUID.randomUUID().toString().replace("-", "");
        ArrayList arrayList = new ArrayList();
        arrayList.add(c0637e);
        new B(c0652u.f3086a, c0652u.f3087b, Q.a().f3002a.f3069d, arrayList, strReplace).a();
    }
}
