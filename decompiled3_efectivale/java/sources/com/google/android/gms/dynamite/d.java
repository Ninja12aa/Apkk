package com.google.android.gms.dynamite;

import android.content.Context;
import com.google.android.gms.dynamite.DynamiteModule;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
final class d implements DynamiteModule.VersionPolicy {
    @Override // com.google.android.gms.dynamite.DynamiteModule.VersionPolicy
    public final DynamiteModule.VersionPolicy.a a(Context context, String str, DynamiteModule.VersionPolicy.IVersions iVersions) {
        DynamiteModule.VersionPolicy.a aVar = new DynamiteModule.VersionPolicy.a();
        int a7 = iVersions.a(context, str, true);
        aVar.f7629b = a7;
        if (a7 != 0) {
            aVar.f7630c = 1;
            return aVar;
        }
        int b7 = iVersions.b(context, str);
        aVar.f7628a = b7;
        if (b7 != 0) {
            aVar.f7630c = -1;
        }
        return aVar;
    }
}
