package com.google.android.gms.internal.p000authapi;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.g;
import com.google.android.gms.common.api.internal.InterfaceC0547f;
import com.google.android.gms.common.api.internal.InterfaceC0556o;
import com.google.android.gms.common.internal.C0573h;
import o3.t;

/* loaded from: classes.dex */
final class zbal extends a {
    @Override // com.google.android.gms.common.api.a
    public final /* synthetic */ g buildClient(Context context, Looper looper, C0573h c0573h, Object obj, InterfaceC0547f interfaceC0547f, InterfaceC0556o interfaceC0556o) {
        return new zbar(context, looper, (t) obj, c0573h, interfaceC0547f, interfaceC0556o);
    }
}
