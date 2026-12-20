package com.medallia.digital.mobilesdk;

import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.p3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2586p3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f25222a = "SDK_CURRENT_VERSION";

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.p3$a */
    public enum a {
        SUPPORTED,
        DEPRECATED,
        TERMINATED
    }

    public static a a(String str, C2580o3 c2580o3) {
        if (c2580o3 == null || c2580o3.d() == null) {
            J1.c("SDK versions - null");
        } else {
            int iB = c2580o3.b();
            int iA = c2580o3.a();
            try {
                ArrayList<String> arrayList = new ArrayList<>(c2580o3.d());
                int i10 = 0;
                Collections.sort(arrayList, new H2(false));
                J1.e("SDK versions: " + ModelFactory.getInstance().getStringArrayAsJsonString(arrayList));
                String[] strArrSplit = str.split("\\.");
                if (strArrSplit.length <= 1) {
                    J1.c("Short SDK version error");
                    return null;
                }
                String str2 = strArrSplit[0] + "." + strArrSplit[1];
                J1.e("SDK short version: " + str2);
                while (i10 < arrayList.size()) {
                    if (arrayList.get(i10).equals(str2)) {
                        if (i10 < iB) {
                            return a.SUPPORTED;
                        }
                        return i10 < iA ? a.DEPRECATED : a.TERMINATED;
                    }
                    i10++;
                }
            } catch (Exception e10) {
                J1.c(e10.getMessage());
            }
        }
        return null;
    }

    public static void a(C2580o3 c2580o3) {
        String str;
        a aVarA = a("4.11.3", c2580o3);
        if (aVarA == null || aVarA == a.SUPPORTED || c2580o3.c() == null || c2580o3.c().isEmpty() || !c2580o3.c().containsKey(aVarA.name().toLowerCase()) || (str = c2580o3.c().get(aVarA.name().toLowerCase())) == null) {
            return;
        }
        J1.f(str.replace(f25222a, "4.11.3"));
    }
}
