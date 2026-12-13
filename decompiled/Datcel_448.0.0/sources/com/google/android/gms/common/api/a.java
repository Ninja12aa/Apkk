package com.google.android.gms.common.api;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.internal.InterfaceC0547f;
import com.google.android.gms.common.api.internal.InterfaceC0556o;
import com.google.android.gms.common.internal.C0573h;

/* loaded from: classes.dex */
public abstract class a extends f {
    @Deprecated
    public g buildClient(Context context, Looper looper, C0573h c0573h, Object obj, m mVar, n nVar) {
        return buildClient(context, looper, c0573h, obj, (InterfaceC0547f) mVar, (InterfaceC0556o) nVar);
    }

    public g buildClient(Context context, Looper looper, C0573h c0573h, Object obj, InterfaceC0547f interfaceC0547f, InterfaceC0556o interfaceC0556o) {
        throw new UnsupportedOperationException("buildClient must be implemented");
    }
}
