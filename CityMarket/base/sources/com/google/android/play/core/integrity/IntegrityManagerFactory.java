package com.google.android.play.core.integrity;

import K6.A;
import K6.C;
import K6.y;
import android.content.Context;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: com.google.android.play:integrity@@1.3.0 */
/* JADX INFO: loaded from: classes.dex */
public class IntegrityManagerFactory {
    private IntegrityManagerFactory() {
    }

    @NonNull
    public static IntegrityManager create(Context context) {
        A a10;
        synchronized (C.class) {
            try {
                if (C.f4199a == null) {
                    new y(null);
                    Context applicationContext = context.getApplicationContext();
                    if (applicationContext != null) {
                        context = applicationContext;
                    }
                    C.f4199a = new A(context, null);
                }
                a10 = C.f4199a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return (IntegrityManager) a10.f4198a.a();
    }
}
