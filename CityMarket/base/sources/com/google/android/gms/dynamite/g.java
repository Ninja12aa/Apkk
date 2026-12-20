package com.google.android.gms.dynamite;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class g implements DynamiteModule.b {
    @Override // com.google.android.gms.dynamite.DynamiteModule.b
    public final DynamiteModule.b.C0224b a(Context context, String str, DynamiteModule.b.a aVar) {
        int iA;
        DynamiteModule.b.C0224b c0224b = new DynamiteModule.b.C0224b();
        int iB = aVar.b(context, str);
        c0224b.f17153a = iB;
        int i10 = 1;
        int i11 = 0;
        if (iB != 0) {
            iA = aVar.a(context, str, false);
            c0224b.f17154b = iA;
        } else {
            iA = aVar.a(context, str, true);
            c0224b.f17154b = iA;
        }
        int i12 = c0224b.f17153a;
        if (i12 == 0) {
            if (iA == 0) {
                i10 = 0;
            }
            c0224b.f17155c = i10;
            return c0224b;
        }
        i11 = i12;
        if (i11 >= iA) {
            i10 = -1;
        }
        c0224b.f17155c = i10;
        return c0224b;
    }
}
