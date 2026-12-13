package com.google.android.play.core.integrity;

import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: com.google.android.play:integrity@@1.2.0 */
/* loaded from: classes3.dex */
final class ar extends aw {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ long f22a;
    final /* synthetic */ TaskCompletionSource b;
    final /* synthetic */ ax c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ar(ax axVar, TaskCompletionSource taskCompletionSource, long j, TaskCompletionSource taskCompletionSource2) {
        super(axVar, taskCompletionSource);
        this.c = axVar;
        this.f22a = j;
        this.b = taskCompletionSource2;
    }

    @Override // com.google.android.play.integrity.internal.r
    protected final void b() {
        com.google.android.play.integrity.internal.q qVar;
        if (ax.g(this.c)) {
            super.a(new StandardIntegrityException(-2, null));
            return;
        }
        try {
            ax axVar = this.c;
            ((com.google.android.play.integrity.internal.i) axVar.f25a.e()).d(ax.b(axVar, this.f22a), new av(this.c, this.b));
        } catch (RemoteException e) {
            qVar = this.c.b;
            qVar.b(e, "warmUpIntegrityToken(%s)", Long.valueOf(this.f22a));
            this.b.trySetException(new StandardIntegrityException(-100, e));
        }
    }
}
