package com.google.android.play.core.integrity;

import com.google.android.gms.tasks.Task;

/* compiled from: com.google.android.play:integrity@@1.2.0 */
/* loaded from: classes3.dex */
final class w implements IntegrityManager {

    /* renamed from: a, reason: collision with root package name */
    private final ad f47a;

    w(ad adVar) {
        this.f47a = adVar;
    }

    @Override // com.google.android.play.core.integrity.IntegrityManager
    public final Task<IntegrityTokenResponse> requestIntegrityToken(IntegrityTokenRequest integrityTokenRequest) {
        return this.f47a.b(integrityTokenRequest);
    }
}
