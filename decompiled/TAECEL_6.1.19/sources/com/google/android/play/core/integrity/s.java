package com.google.android.play.core.integrity;

import android.content.Context;

/* compiled from: com.google.android.play:integrity@@1.2.0 */
/* loaded from: classes3.dex */
final class s {

    /* renamed from: a, reason: collision with root package name */
    private final s f44a = this;
    private final com.google.android.play.integrity.internal.al b;
    private final com.google.android.play.integrity.internal.al c;
    private final com.google.android.play.integrity.internal.al d;
    private final com.google.android.play.integrity.internal.al e;
    private final com.google.android.play.integrity.internal.al f;

    /* synthetic */ s(Context context, r rVar) {
        ao aoVar;
        com.google.android.play.integrity.internal.ai b = com.google.android.play.integrity.internal.aj.b(context);
        this.b = b;
        aoVar = an.f19a;
        com.google.android.play.integrity.internal.al b2 = com.google.android.play.integrity.internal.ah.b(aoVar);
        this.c = b2;
        com.google.android.play.integrity.internal.al b3 = com.google.android.play.integrity.internal.ah.b(new az(b, b2));
        this.d = b3;
        com.google.android.play.integrity.internal.al b4 = com.google.android.play.integrity.internal.ah.b(new be(b3));
        this.e = b4;
        this.f = com.google.android.play.integrity.internal.ah.b(new am(b3, b4));
    }

    public final StandardIntegrityManager a() {
        return (StandardIntegrityManager) this.f.a();
    }
}
