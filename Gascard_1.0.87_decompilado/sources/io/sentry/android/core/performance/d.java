package io.sentry.android.core.performance;

import android.os.MessageQueue;
import android.os.SystemClock;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class d implements MessageQueue.IdleHandler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f9365a;

    @Override // android.os.MessageQueue.IdleHandler
    public final boolean queueIdle() {
        g gVar = this.f9365a;
        gVar.f9372M = SystemClock.uptimeMillis();
        gVar.f9384i0.set(false);
        gVar.d();
        return false;
    }
}
