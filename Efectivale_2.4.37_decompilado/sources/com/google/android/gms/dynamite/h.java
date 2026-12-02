package com.google.android.gms.dynamite;

import android.content.Context;
import com.google.android.gms.dynamite.DynamiteModule;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class h implements DynamiteModule.VersionPolicy {
    @Override // com.google.android.gms.dynamite.DynamiteModule.VersionPolicy
    public final DynamiteModule.VersionPolicy.a a(Context context, String str, DynamiteModule.VersionPolicy.IVersions iVersions) {
        int a7;
        DynamiteModule.VersionPolicy.a aVar = new DynamiteModule.VersionPolicy.a();
        int b7 = iVersions.b(context, str);
        aVar.f7628a = b7;
        int i6 = 1;
        int i7 = 0;
        if (b7 != 0) {
            a7 = iVersions.a(context, str, false);
            aVar.f7629b = a7;
        } else {
            a7 = iVersions.a(context, str, true);
            aVar.f7629b = a7;
        }
        int i8 = aVar.f7628a;
        if (i8 == 0) {
            if (a7 == 0) {
                i6 = 0;
                aVar.f7630c = i6;
                return aVar;
            }
        } else {
            i7 = i8;
        }
        if (i7 >= a7) {
            i6 = -1;
        }
        aVar.f7630c = i6;
        return aVar;
    }
}
