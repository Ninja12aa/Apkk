package com.genexus.android.websockets;

import a3.l;
import android.content.Context;
import com.genexus.android.core.externalapi.k;
import u3.g0;

/* loaded from: classes.dex */
public class d implements t4.a, l {
    @Override // a3.l
    public void c(u3.d dVar) {
        dVar.u();
        a.g(dVar.l());
        dVar.getLifecycle().o(f.a());
    }

    @Override // t4.a
    public void initialize(Context context) {
        com.genexus.android.core.externalapi.l.a(new k(WebSocketClient.OBJECT_NAME, WebSocketClient.class));
        g0.f34456a.getLifecycle().q(this);
    }
}
