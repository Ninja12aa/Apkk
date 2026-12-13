package com.google.android.play.core.integrity;

import android.content.Context;

/* compiled from: com.google.android.play:integrity@@1.2.0 */
/* loaded from: classes3.dex */
final class aj {

    /* renamed from: a, reason: collision with root package name */
    private static s f15a;

    static synchronized s a(Context context) {
        s sVar;
        synchronized (aj.class) {
            if (f15a == null) {
                q qVar = new q(null);
                qVar.a(com.google.android.play.integrity.internal.ae.a(context));
                f15a = qVar.b();
            }
            sVar = f15a;
        }
        return sVar;
    }
}
