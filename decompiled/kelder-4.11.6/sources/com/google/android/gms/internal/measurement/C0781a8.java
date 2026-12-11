package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.a8, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0781a8 extends X0 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f7243b;

    public /* synthetic */ C0781a8(int i5) {
        this.f7243b = i5;
    }

    @Override // com.google.android.gms.internal.measurement.X0
    public final /* synthetic */ Object a() {
        switch (this.f7243b) {
            case 0:
                return new C0791b8();
            case 1:
                return new C0811d8();
            case 2:
                return new u8();
            default:
                return new w8();
        }
    }
}
