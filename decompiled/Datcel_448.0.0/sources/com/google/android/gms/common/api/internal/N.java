package com.google.android.gms.common.api.internal;

import android.util.Log;
import com.google.android.gms.common.api.Status;
import java.util.Map;

/* loaded from: classes.dex */
public final class N extends Q {

    /* renamed from: b, reason: collision with root package name */
    public final AbstractC0545d f10024b;

    public N(int i9, AbstractC0545d abstractC0545d) {
        super(i9);
        com.google.android.gms.common.internal.D.h(abstractC0545d, "Null methods are not runnable.");
        this.f10024b = abstractC0545d;
    }

    @Override // com.google.android.gms.common.api.internal.Q
    public final void a(Status status) {
        try {
            this.f10024b.setFailedResult(status);
        } catch (IllegalStateException e9) {
            Log.w("ApiCallRunner", "Exception reporting failure", e9);
        }
    }

    @Override // com.google.android.gms.common.api.internal.Q
    public final void b(RuntimeException runtimeException) {
        String simpleName = runtimeException.getClass().getSimpleName();
        String localizedMessage = runtimeException.getLocalizedMessage();
        StringBuilder sb = new StringBuilder(simpleName.length() + 2 + String.valueOf(localizedMessage).length());
        sb.append(simpleName);
        sb.append(": ");
        sb.append(localizedMessage);
        try {
            this.f10024b.setFailedResult(new Status(10, sb.toString(), null, null));
        } catch (IllegalStateException e9) {
            Log.w("ApiCallRunner", "Exception reporting failure", e9);
        }
    }

    @Override // com.google.android.gms.common.api.internal.Q
    public final void c(C0564x c0564x, boolean z8) {
        Boolean valueOf = Boolean.valueOf(z8);
        Map map = (Map) c0564x.f10078a;
        AbstractC0545d abstractC0545d = this.f10024b;
        map.put(abstractC0545d, valueOf);
        abstractC0545d.addStatusListener(new V(c0564x, abstractC0545d));
    }

    @Override // com.google.android.gms.common.api.internal.Q
    public final void d(A a2) {
        try {
            this.f10024b.run(a2.f9987b);
        } catch (RuntimeException e9) {
            b(e9);
        }
    }
}
