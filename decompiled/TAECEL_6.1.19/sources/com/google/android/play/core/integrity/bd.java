package com.google.android.play.core.integrity;

import com.google.android.gms.tasks.Task;
import com.google.android.play.core.integrity.StandardIntegrityManager;

/* compiled from: com.google.android.play:integrity@@1.2.0 */
/* loaded from: classes3.dex */
final class bd {

    /* renamed from: a, reason: collision with root package name */
    private final ax f31a;

    bd(ax axVar) {
        this.f31a = axVar;
    }

    final /* synthetic */ Task a(long j, long j2, StandardIntegrityManager.StandardIntegrityTokenRequest standardIntegrityTokenRequest) {
        return this.f31a.c(standardIntegrityTokenRequest.a(), j, j2);
    }
}
