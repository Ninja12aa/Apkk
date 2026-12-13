package com.google.android.play.core.integrity;

import android.content.Context;

/* compiled from: com.google.android.play:integrity@@1.2.0 */
/* loaded from: classes3.dex */
public final class af implements com.google.android.play.integrity.internal.ai {

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.play.integrity.internal.al f13a;
    private final com.google.android.play.integrity.internal.al b;

    public af(com.google.android.play.integrity.internal.al alVar, com.google.android.play.integrity.internal.al alVar2) {
        this.f13a = alVar;
        this.b = alVar2;
    }

    @Override // com.google.android.play.integrity.internal.al
    public final /* bridge */ /* synthetic */ Object a() {
        return new ad((Context) this.f13a.a(), (com.google.android.play.integrity.internal.q) this.b.a());
    }
}
