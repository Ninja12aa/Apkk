package com.google.android.play.core.integrity;

import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;

/* loaded from: classes.dex */
final class ar extends ResultReceiver {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ as f10655a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ar(as asVar, Handler handler) {
        super(handler);
        this.f10655a = asVar;
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i9, Bundle bundle) {
        if (i9 == 1) {
            this.f10655a.f10656a.trySetResult(3);
        } else if (i9 == 2) {
            this.f10655a.f10656a.trySetResult(2);
        } else {
            if (i9 != 3) {
                return;
            }
            this.f10655a.f10656a.trySetResult(1);
        }
    }
}
