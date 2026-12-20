package com.google.firebase.crashlytics.internal.common;

import W5.InterfaceC1245j;
import androidx.annotation.NonNull;
import com.google.android.gms.tasks.Task;

/* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.common.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CrashlyticsController.java */
/* JADX INFO: loaded from: classes.dex */
public class C2450s implements InterfaceC1245j<com.google.firebase.crashlytics.internal.settings.d, Void> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C2451t f21623a;

    public C2450s(C2451t c2451t) {
        this.f21623a = c2451t;
    }

    @Override // W5.InterfaceC1245j
    @NonNull
    public final Task<Void> then(com.google.firebase.crashlytics.internal.settings.d dVar) {
        if (dVar == null) {
            p293s7.f.f35828b.g("Received null app settings at app startup. Cannot send cached reports", null);
            return W5.m.e(null);
        }
        C2451t c2451t = this.f21623a;
        C2449q.b(c2451t.f21625b);
        C2449q c2449q = c2451t.f21625b;
        c2449q.f21610m.h(null, c2449q.f21602e.f36690a);
        c2449q.f21615r.d(null);
        return W5.m.e(null);
    }
}
