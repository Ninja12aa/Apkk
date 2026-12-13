package com.google.android.play.core.integrity;

import android.content.Context;

/* compiled from: com.google.android.play:integrity@@1.2.0 */
/* loaded from: classes3.dex */
final class v {

    /* renamed from: a, reason: collision with root package name */
    private static o f46a;

    static synchronized o a(Context context) {
        o oVar;
        synchronized (v.class) {
            if (f46a == null) {
                m mVar = new m(null);
                mVar.a(com.google.android.play.integrity.internal.ae.a(context));
                f46a = mVar.b();
            }
            oVar = f46a;
        }
        return oVar;
    }
}
