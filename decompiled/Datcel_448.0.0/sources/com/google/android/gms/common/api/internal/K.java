package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.base.zao;
import java.util.Objects;

/* loaded from: classes.dex */
public final class K extends zao {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ L f10020a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K(L l, Looper looper) {
        super(looper);
        Objects.requireNonNull(l);
        this.f10020a = l;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i9 = message.what;
        if (i9 != 0) {
            if (i9 == 1) {
                RuntimeException runtimeException = (RuntimeException) message.obj;
                Log.e("TransformedResultImpl", "Runtime exception on the transformation worker thread: ".concat(String.valueOf(runtimeException.getMessage())));
                throw runtimeException;
            }
            StringBuilder sb = new StringBuilder(String.valueOf(i9).length() + 59);
            sb.append("TransformationResultHandler received unknown message type: ");
            sb.append(i9);
            Log.e("TransformedResultImpl", sb.toString());
            return;
        }
        com.google.android.gms.common.api.q qVar = (com.google.android.gms.common.api.q) message.obj;
        L l = this.f10020a;
        synchronized (l.f10022b) {
            try {
                L l8 = l.f10021a;
                com.google.android.gms.common.internal.D.g(l8);
                if (qVar == null) {
                    l8.a(new Status(13, "Transform returned null", null, null));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
