package com.google.android.play.core.integrity;

import android.content.Context;

/* compiled from: com.google.android.play:integrity@@1.2.0 */
/* loaded from: classes3.dex */
public final class az implements com.google.android.play.integrity.internal.ai {

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.play.integrity.internal.al f27a;
    private final com.google.android.play.integrity.internal.al b;

    public az(com.google.android.play.integrity.internal.al alVar, com.google.android.play.integrity.internal.al alVar2) {
        this.f27a = alVar;
        this.b = alVar2;
    }

    @Override // com.google.android.play.integrity.internal.al
    public final /* bridge */ /* synthetic */ Object a() {
        return new ax((Context) this.f27a.a(), (com.google.android.play.integrity.internal.q) this.b.a());
    }
}
