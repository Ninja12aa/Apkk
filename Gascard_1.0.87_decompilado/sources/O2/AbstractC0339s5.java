package O2;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import io.sentry.android.core.C1107c0;
import java.io.IOException;
import r2.C1635b;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.s5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0339s5 {
    public static SharedPreferences a(Context context) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        return context.getSharedPreferences("com.google.firebase.messaging", 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.concurrent.Executor, java.lang.Object] */
    public static void b(Context context, l3.q qVar, boolean z3) {
        b3.o oVar;
        int i6;
        if (Build.VERSION.SDK_INT >= 29) {
            SharedPreferences a6 = a(context);
            if (a6.contains("proxy_retention") && a6.getBoolean("proxy_retention", false) == z3) {
                return;
            }
            C1635b c1635b = (C1635b) qVar.f11526M;
            if (c1635b.f12495c.n() >= 241100000) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("proxy_retention", z3);
                r2.o b6 = r2.o.b(c1635b.f12494b);
                synchronized (b6) {
                    i6 = b6.f12531a;
                    b6.f12531a = i6 + 1;
                }
                oVar = b6.c(new r2.m(i6, 4, bundle, 0));
            } else {
                oVar = AbstractC0291n6.d(new IOException("SERVICE_NOT_AVAILABLE"));
            }
            oVar.b(new Object(), new C1107c0(context, z3));
        }
    }
}
