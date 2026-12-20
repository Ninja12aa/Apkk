package com.alphasoluciones.openpay;

import android.content.Context;
import com.genexus.android.core.externalapi.k;
import com.genexus.android.core.externalapi.l;

/* loaded from: classes.dex */
public class OpenpayAPIModule implements t4.a {
    @Override // t4.a
    public void initialize(Context context) {
        l.a(new k(OpenpayAPI.NAME, OpenpayAPI.class));
    }
}
