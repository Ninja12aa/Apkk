package com.google.android.play.core.integrity;

import com.google.android.gms.tasks.Task;
import com.google.android.play.core.integrity.StandardIntegrityManager;

/* loaded from: classes.dex */
final class bt {

    /* renamed from: a, reason: collision with root package name */
    private final bn f10717a;

    public bt(bn bnVar) {
        this.f10717a = bnVar;
    }

    public final /* synthetic */ Task a(long j9, long j10, int i9, StandardIntegrityManager.StandardIntegrityTokenRequest standardIntegrityTokenRequest) {
        return this.f10717a.d(standardIntegrityTokenRequest.a(), j9, j10, 0);
    }
}
