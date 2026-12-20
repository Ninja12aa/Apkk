package com.google.android.gms.internal.mlkit_common;

import android.content.Context;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes.dex */
public final class B0 extends AbstractC2074i4 {
    @Override // com.google.android.gms.internal.mlkit_common.AbstractC2074i4
    public final int a(Context context, H3 h10) {
        return (h10.f18656a.getAuthority().lastIndexOf(64) < 0 || p270r0.f.a(context, "android.permission.INTERACT_ACROSS_USERS") != 0) ? 3 : 2;
    }
}
