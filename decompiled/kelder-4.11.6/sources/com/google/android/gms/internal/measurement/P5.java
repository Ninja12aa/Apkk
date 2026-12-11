package com.google.android.gms.internal.measurement;

import java.util.List;

/* loaded from: classes.dex */
public final class P5 extends O1 {

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ int f7076U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ P5(String str, int i5) {
        super(str);
        this.f7076U = i5;
    }

    @Override // com.google.android.gms.internal.measurement.O1
    public final A2 d(G3 g32, List list) {
        switch (this.f7076U) {
            case 0:
                return A2.f6728I;
            case 1:
            case 2:
                return this;
            case 3:
                return new C0904n1(Double.valueOf(0.0d));
            default:
                return A2.f6728I;
        }
    }
}
