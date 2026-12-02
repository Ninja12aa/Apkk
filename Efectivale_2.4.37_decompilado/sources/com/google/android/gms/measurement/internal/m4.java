package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.zzo;
import java.util.Map;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class m4 implements zzo {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f8439a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ n4 f8440b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public m4(n4 n4Var, String str) {
        this.f8440b = n4Var;
        this.f8439a = str;
    }

    @Override // com.google.android.gms.internal.measurement.zzo
    public final String zza(String str) {
        Map map;
        map = this.f8440b.f8460d;
        Map map2 = (Map) map.get(this.f8439a);
        if (map2 != null && map2.containsKey(str)) {
            return (String) map2.get(str);
        }
        return null;
    }
}
