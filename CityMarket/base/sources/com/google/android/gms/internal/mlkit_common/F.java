package com.google.android.gms.internal.mlkit_common;

import androidx.annotation.NonNull;
import java.util.HashMap;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes.dex */
public final class F implements H7.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final E f18618d = new G7.d() { // from class: com.google.android.gms.internal.mlkit_common.E
        @Override // G7.a
        public final void encode(Object obj, G7.e eVar) {
            E e10 = F.f18618d;
            throw new G7.b("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f18619a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f18620b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final E f18621c = f18618d;

    @Override // H7.b
    @NonNull
    public final /* bridge */ /* synthetic */ H7.b registerEncoder(@NonNull Class cls, @NonNull G7.d dVar) {
        this.f18619a.put(cls, dVar);
        this.f18620b.remove(cls);
        return this;
    }
}
