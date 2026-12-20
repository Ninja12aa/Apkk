package com.google.android.gms.dynamite;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class d implements DynamiteModule.b {
    @Override // com.google.android.gms.dynamite.DynamiteModule.b
    public final DynamiteModule.b.C0224b a(Context context, String str, DynamiteModule.b.a aVar) {
        DynamiteModule.b.C0224b c0224b = new DynamiteModule.b.C0224b();
        int iB = aVar.b(context, str);
        c0224b.f17153a = iB;
        if (iB != 0) {
            c0224b.f17155c = -1;
        } else {
            int iA = aVar.a(context, str, true);
            c0224b.f17154b = iA;
            if (iA != 0) {
                c0224b.f17155c = 1;
            }
        }
        return c0224b;
    }
}
