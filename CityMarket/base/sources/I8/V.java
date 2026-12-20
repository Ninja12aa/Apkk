package I8;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class V implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f3013a = AbstractC0635c.s();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3014b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f3015c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f3016d;

    public V(String str, String str2, String str3) {
        this.f3014b = str;
        this.f3015c = str2;
        this.f3016d = str3;
    }

    public final void a(String str, List<C0637e> list) {
        Pair pair;
        String strSubstring;
        String str2;
        if ("_default_config_tag".equals(str)) {
            pair = new Pair(str, "");
        } else {
            String[] strArrSplit = str.split("-");
            if (strArrSplit.length > 2) {
                str2 = strArrSplit[strArrSplit.length - 1];
                strSubstring = str.substring(0, (str.length() - str2.length()) - 1);
            } else {
                strSubstring = strArrSplit[0];
                str2 = strArrSplit[1];
            }
            pair = new Pair(strSubstring, str2);
        }
        U u10 = new U(list, (String) pair.first, (String) pair.second, this.f3016d);
        String str3 = u10.f3011c;
        boolean zEquals = "_default_config_tag".equals(str3);
        List<C0637e> list2 = u10.f3009a;
        if (!zEquals) {
            u10.a(str3, u10.f3010b, list2);
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (C0637e c0637e : list2) {
            String str4 = c0637e.f3040a;
            if (TextUtils.isEmpty(str4) || "oper".equals(str4)) {
                arrayList4.add(c0637e);
            } else if ("maint".equals(str4)) {
                arrayList.add(c0637e);
            } else if ("preins".equals(str4)) {
                arrayList2.add(c0637e);
            } else if ("diffprivacy".equals(str4)) {
                arrayList3.add(c0637e);
            }
        }
        u10.a("oper", "_default_config_tag", arrayList4);
        u10.a("maint", "_default_config_tag", arrayList);
        u10.a("preins", "_default_config_tag", arrayList2);
        u10.a("diffprivacy", "_default_config_tag", arrayList3);
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = this.f3014b;
        W.a("eventReportTask is running");
        Context context = this.f3013a;
        boolean z10 = System.currentTimeMillis() - C0642j.a(context, "flashKeyTime") > 43200000;
        if (z10) {
            W.c("hmsSdk", "workKey is refresh,begin report all data");
            this.f3015c = "alltype";
        }
        try {
            try {
                HashMap mapB = C0640h.b(context, str, this.f3015c);
                if (mapB.size() == 0) {
                    W.d("no events to report, tag: " + str + ", type: " + this.f3015c);
                    if ("alltype".equals(this.f3015c)) {
                        C0642j.c(context, "stat_v2_1", new String[0]);
                        C0642j.c(context, "cached_v2_1", new String[0]);
                        return;
                    } else {
                        String strE = AbstractC0635c.e(str, this.f3015c);
                        C0642j.c(context, "stat_v2_1", strE);
                        C0642j.c(context, "cached_v2_1", strE);
                        return;
                    }
                }
                for (Map.Entry entry : mapB.entrySet()) {
                    a((String) entry.getKey(), (List) entry.getValue());
                }
                if ("alltype".equals(this.f3015c)) {
                    C0642j.c(context, "stat_v2_1", new String[0]);
                    C0642j.c(context, "cached_v2_1", new String[0]);
                } else {
                    String strE2 = AbstractC0635c.e(str, this.f3015c);
                    C0642j.c(context, "stat_v2_1", strE2);
                    C0642j.c(context, "cached_v2_1", strE2);
                }
                if (z10) {
                    W.c("hmsSdk", "refresh local key");
                    K kC = K.c();
                    kC.getClass();
                    String strC = S8.b.c(16);
                    if (K.b(R8.a.g("analytics_keystore", strC))) {
                        kC.f2978a = strC;
                    }
                }
            } catch (IllegalArgumentException e10) {
                W.e("hmsSdk", "readEventRecords handData IllegalArgumentException:" + e10.getMessage());
                if ("alltype".equals(this.f3015c)) {
                    C0642j.c(context, "stat_v2_1", new String[0]);
                    C0642j.c(context, "cached_v2_1", new String[0]);
                } else {
                    String strE3 = AbstractC0635c.e(str, this.f3015c);
                    C0642j.c(context, "stat_v2_1", strE3);
                    C0642j.c(context, "cached_v2_1", strE3);
                }
            } catch (Exception e11) {
                W.e("hmsSdk", "readEventRecords handData Exception:" + e11.getMessage());
                if ("alltype".equals(this.f3015c)) {
                    C0642j.c(context, "stat_v2_1", new String[0]);
                    C0642j.c(context, "cached_v2_1", new String[0]);
                } else {
                    String strE4 = AbstractC0635c.e(str, this.f3015c);
                    C0642j.c(context, "stat_v2_1", strE4);
                    C0642j.c(context, "cached_v2_1", strE4);
                }
            }
        } catch (Throwable th) {
            if ("alltype".equals(this.f3015c)) {
                C0642j.c(context, "stat_v2_1", new String[0]);
                C0642j.c(context, "cached_v2_1", new String[0]);
            } else {
                String strE5 = AbstractC0635c.e(str, this.f3015c);
                C0642j.c(context, "stat_v2_1", strE5);
                C0642j.c(context, "cached_v2_1", strE5);
            }
            throw th;
        }
    }
}
