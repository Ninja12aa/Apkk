package com.google.firebase.crashlytics.internal.common;

import W5.InterfaceC1245j;
import androidx.annotation.NonNull;
import com.google.android.gms.tasks.Task;
import java.util.Arrays;

/* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.common.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CrashlyticsController.java */
/* JADX INFO: loaded from: classes.dex */
public class C2448p implements InterfaceC1245j<com.google.firebase.crashlytics.internal.settings.d, Void> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f21594a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C2449q.a f21595b;

    public C2448p(C2449q.a aVar, String str) {
        this.f21595b = aVar;
        this.f21594a = str;
    }

    @Override // W5.InterfaceC1245j
    @NonNull
    public final Task<Void> then(com.google.firebase.crashlytics.internal.settings.d dVar) {
        if (dVar == null) {
            p293s7.f.f35828b.g("Received null app settings, cannot send reports at crash time.", null);
            return W5.m.e(null);
        }
        C2449q.a aVar = this.f21595b;
        if (aVar.f21618b instanceof OutOfMemoryError) {
            p293s7.f.f35828b.e("OOMs will be sent on restart");
            return W5.m.e(null);
        }
        C2449q c2449q = C2449q.this;
        return W5.m.f(Arrays.asList(C2449q.b(c2449q), c2449q.f21610m.h(aVar.f21621e ? this.f21594a : null, c2449q.f21602e.f36690a)));
    }
}
