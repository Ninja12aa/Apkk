package com.google.android.gms.internal.mlkit_common;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_common.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2029e extends F8 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AbstractC2049g f18788c;

    public C2029e(AbstractC2049g abstractC2049g, int i10) {
        super(abstractC2049g.size(), i10);
        this.f18788c = abstractC2049g;
    }

    @Override // com.google.android.gms.internal.mlkit_common.F8
    public final Object a(int i10) {
        return this.f18788c.get(i10);
    }
}
