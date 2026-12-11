package com.google.android.gms.internal.measurement;

import java.util.Objects;

/* renamed from: com.google.android.gms.internal.measurement.b7, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0790b7 extends O1 {

    /* renamed from: U, reason: collision with root package name */
    public final boolean f7258U;

    /* renamed from: V, reason: collision with root package name */
    public final boolean f7259V;

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ C0808d5 f7260W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0790b7(C0808d5 c0808d5, boolean z2, boolean z6) {
        super("log");
        Objects.requireNonNull(c0808d5);
        this.f7260W = c0808d5;
        this.f7258U = z2;
        this.f7259V = z6;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x008a  */
    @Override // com.google.android.gms.internal.measurement.O1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.android.gms.internal.measurement.A2 d(com.google.android.gms.internal.measurement.G3 r14, java.util.List r15) {
        /*
            r13 = this;
            java.lang.String r0 = "log"
            r1 = 1
            com.google.android.gms.internal.measurement.AbstractC0801c8.f(r0, r1, r15)
            int r0 = r15.size()
            com.google.android.gms.internal.measurement.E2 r2 = com.google.android.gms.internal.measurement.A2.f6728I
            r3 = 0
            com.google.android.gms.internal.measurement.d5 r4 = r13.f7260W
            if (r0 != r1) goto L33
            java.lang.Object r15 = r15.get(r3)
            com.google.android.gms.internal.measurement.A2 r15 = (com.google.android.gms.internal.measurement.A2) r15
            java.lang.Object r0 = r14.f6848U
            com.google.android.gms.internal.measurement.G2 r0 = (com.google.android.gms.internal.measurement.G2) r0
            com.google.android.gms.internal.measurement.A2 r14 = r0.e(r14, r15)
            java.lang.String r7 = r14.zzc()
            java.util.List r8 = java.util.Collections.EMPTY_LIST
            java.lang.Object r14 = r4.f7297V
            r5 = r14
            U2.d r5 = (U2.C0184d) r5
            boolean r9 = r13.f7258U
            boolean r10 = r13.f7259V
            r6 = 3
            r5.h(r6, r7, r8, r9, r10)
            return r2
        L33:
            java.lang.Object r0 = r15.get(r3)
            com.google.android.gms.internal.measurement.A2 r0 = (com.google.android.gms.internal.measurement.A2) r0
            java.lang.Object r3 = r14.f6848U
            com.google.android.gms.internal.measurement.G2 r3 = (com.google.android.gms.internal.measurement.G2) r3
            com.google.android.gms.internal.measurement.A2 r0 = r3.e(r14, r0)
            java.lang.Double r0 = r0.c()
            double r5 = r0.doubleValue()
            int r0 = com.google.android.gms.internal.measurement.AbstractC0801c8.k(r5)
            r3 = 5
            r5 = 2
            if (r0 == r5) goto L61
            r6 = 3
            if (r0 == r6) goto L5f
            if (r0 == r3) goto L5d
            r7 = 6
            if (r0 == r7) goto L5b
        L59:
            r8 = r6
            goto L63
        L5b:
            r8 = r5
            goto L63
        L5d:
            r8 = r3
            goto L63
        L5f:
            r8 = r1
            goto L63
        L61:
            r6 = 4
            goto L59
        L63:
            java.lang.Object r0 = r15.get(r1)
            com.google.android.gms.internal.measurement.A2 r0 = (com.google.android.gms.internal.measurement.A2) r0
            java.lang.Object r1 = r14.f6848U
            com.google.android.gms.internal.measurement.G2 r1 = (com.google.android.gms.internal.measurement.G2) r1
            com.google.android.gms.internal.measurement.A2 r0 = r1.e(r14, r0)
            java.lang.String r9 = r0.zzc()
            int r0 = r15.size()
            if (r0 != r5) goto L8a
            java.util.List r10 = java.util.Collections.EMPTY_LIST
            java.lang.Object r14 = r4.f7297V
            r7 = r14
            U2.d r7 = (U2.C0184d) r7
            boolean r11 = r13.f7258U
            boolean r12 = r13.f7259V
            r7.h(r8, r9, r10, r11, r12)
            return r2
        L8a:
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
        L8f:
            int r0 = r15.size()
            int r0 = java.lang.Math.min(r0, r3)
            if (r5 >= r0) goto Lad
            java.lang.Object r0 = r15.get(r5)
            com.google.android.gms.internal.measurement.A2 r0 = (com.google.android.gms.internal.measurement.A2) r0
            com.google.android.gms.internal.measurement.A2 r0 = r1.e(r14, r0)
            java.lang.String r0 = r0.zzc()
            r10.add(r0)
            int r5 = r5 + 1
            goto L8f
        Lad:
            java.lang.Object r14 = r4.f7297V
            r7 = r14
            U2.d r7 = (U2.C0184d) r7
            boolean r11 = r13.f7258U
            boolean r12 = r13.f7259V
            r7.h(r8, r9, r10, r11, r12)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.C0790b7.d(com.google.android.gms.internal.measurement.G3, java.util.List):com.google.android.gms.internal.measurement.A2");
    }
}
