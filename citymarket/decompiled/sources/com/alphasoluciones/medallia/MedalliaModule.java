package com.alphasoluciones.medallia;

import android.content.Context;

/* loaded from: classes.dex */
public final class MedalliaModule implements t4.a {
    public static final int $stable = 0;

    @Override // t4.a
    public void initialize(Context context) {
        aa.k.f(context, "context");
        com.genexus.android.core.externalapi.l.a(new com.genexus.android.core.externalapi.k(MedalliaEO.OBJECT_NAME, MedalliaEO.class));
    }
}
