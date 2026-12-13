package com.google.android.play.core.integrity;

import android.content.Context;

/* compiled from: com.google.android.play:integrity@@1.2.0 */
/* loaded from: classes3.dex */
final class m implements t {

    /* renamed from: a, reason: collision with root package name */
    private Context f39a;

    private m() {
    }

    /* synthetic */ m(l lVar) {
    }

    public final m a(Context context) {
        context.getClass();
        this.f39a = context;
        return this;
    }

    @Override // com.google.android.play.core.integrity.t
    public final o b() {
        com.google.android.play.integrity.internal.ak.a(this.f39a, Context.class);
        return new o(this.f39a, null);
    }
}
