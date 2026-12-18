package com.google.android.gms.common.api.internal;

import android.os.Handler;
import com.google.android.gms.common.api.internal.BackgroundDetector;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
final class f0 implements BackgroundDetector.BackgroundStateChangeListener {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ b f7210a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public f0(b bVar) {
        this.f7210a = bVar;
    }

    @Override // com.google.android.gms.common.api.internal.BackgroundDetector.BackgroundStateChangeListener
    public final void a(boolean z6) {
        Handler handler;
        Handler handler2;
        b bVar = this.f7210a;
        handler = bVar.f7133n;
        handler2 = bVar.f7133n;
        handler.sendMessage(handler2.obtainMessage(1, Boolean.valueOf(z6)));
    }
}
