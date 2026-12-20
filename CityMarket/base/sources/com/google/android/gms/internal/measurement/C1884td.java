package com.google.android.gms.internal.measurement;

import android.util.Log;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.td, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1884td implements InterfaceC1935wd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f18394a = new ConcurrentHashMap();

    @Override // com.google.android.gms.internal.measurement.InterfaceC1935wd
    public final boolean a(C1850rd c1850rd) {
        c1850rd.getClass();
        String str = (String) this.f18394a.computeIfAbsent("tiktok_systrace", new Function() { // from class: com.google.android.gms.internal.measurement.sd
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                String str2 = null;
                try {
                    String str3 = (String) C1952xd.f18475a.invoke(null, (String) obj, null);
                    if (!"".equals(str3)) {
                        str2 = str3;
                    }
                } catch (Exception e10) {
                    Log.e("SystemProperties", "get error", e10);
                }
                return str2 != null ? str2 : "";
            }
        });
        if (str.isEmpty()) {
            return false;
        }
        return str.equals("true");
    }
}
