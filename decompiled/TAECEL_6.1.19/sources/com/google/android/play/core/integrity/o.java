package com.google.android.play.core.integrity;

import android.content.Context;

/* compiled from: com.google.android.play:integrity@@1.2.0 */
/* loaded from: classes3.dex */
final class o {

    /* renamed from: a, reason: collision with root package name */
    private final o f42a = this;
    private final com.google.android.play.integrity.internal.al b;
    private final com.google.android.play.integrity.internal.al c;
    private final com.google.android.play.integrity.internal.al d;
    private final com.google.android.play.integrity.internal.al e;

    /* synthetic */ o(Context context, n nVar) {
        z zVar;
        com.google.android.play.integrity.internal.ai b = com.google.android.play.integrity.internal.aj.b(context);
        this.b = b;
        zVar = y.f49a;
        com.google.android.play.integrity.internal.al b2 = com.google.android.play.integrity.internal.ah.b(zVar);
        this.c = b2;
        com.google.android.play.integrity.internal.al b3 = com.google.android.play.integrity.internal.ah.b(new af(b, b2));
        this.d = b3;
        this.e = com.google.android.play.integrity.internal.ah.b(new x(b3));
    }

    public final IntegrityManager a() {
        return (IntegrityManager) this.e.a();
    }
}
