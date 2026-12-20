package com.google.firebase.crashlytics.internal.common;

import W5.InterfaceC1245j;
import androidx.annotation.NonNull;
import com.google.android.gms.tasks.Task;
import java.io.File;
import java.util.Iterator;

/* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.common.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CrashlyticsController.java */
/* JADX INFO: loaded from: classes.dex */
public class C2451t implements InterfaceC1245j<Boolean, Void> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Task f21624a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C2449q f21625b;

    public C2451t(C2449q c2449q, Task task) {
        this.f21625b = c2449q;
        this.f21624a = task;
    }

    @Override // W5.InterfaceC1245j
    @NonNull
    public final Task<Void> then(Boolean bool) {
        Boolean bool2 = bool;
        boolean zBooleanValue = bool2.booleanValue();
        C2449q c2449q = this.f21625b;
        if (zBooleanValue) {
            p293s7.f.f35828b.b("Sending cached crash reports...", null);
            boolean zBooleanValue2 = bool2.booleanValue();
            H h10 = c2449q.f21599b;
            if (!zBooleanValue2) {
                h10.getClass();
                throw new IllegalStateException("An invalid data collection token was used.");
            }
            h10.f21516h.d(null);
            return this.f21624a.m(c2449q.f21602e.f36690a, new C2450s(this));
        }
        p293s7.f.f35828b.f("Deleting cached crash reports...");
        Iterator it = A7.i.f(c2449q.f21604g.f164c.listFiles(C2449q.f21596t)).iterator();
        while (it.hasNext()) {
            ((File) it.next()).delete();
        }
        A7.i iVar = c2449q.f21610m.f21551b.f158b;
        A7.g.b(A7.i.f(iVar.f166e.listFiles()));
        A7.g.b(A7.i.f(iVar.f167f.listFiles()));
        A7.g.b(A7.i.f(iVar.f168g.listFiles()));
        c2449q.f21615r.d(null);
        return W5.m.e(null);
    }
}
