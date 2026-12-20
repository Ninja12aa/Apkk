package com.google.android.gms.internal.measurement;

import java.util.Objects;
import p259q5.C3201k;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class L9 implements C3201k.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ byte[] f17546a;

    public L9(M9 m10, byte[] bArr) {
        this.f17546a = bArr;
        Objects.requireNonNull(m10);
    }

    @Override // p259q5.C3201k.b
    public final void a(Object obj) {
        InterfaceC1917vc interfaceC1917vc = (InterfaceC1917vc) obj;
        try {
            byte[] bArr = this.f17546a;
            A1 a10 = A1.f17265b;
            int i10 = C1585c1.f17929a;
            interfaceC1917vc.a(C1900uc.z(bArr, A1.f17266c));
        } catch (C1603d2 unused) {
            interfaceC1917vc.getClass();
        }
    }
}
