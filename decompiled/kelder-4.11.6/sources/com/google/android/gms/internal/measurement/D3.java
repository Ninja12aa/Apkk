package com.google.android.gms.internal.measurement;

import android.app.Activity;

/* loaded from: classes.dex */
public final class D3 extends A3 {

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ int f6785W;

    /* renamed from: X, reason: collision with root package name */
    public final /* synthetic */ Activity f6786X;

    /* renamed from: Y, reason: collision with root package name */
    public final /* synthetic */ E3 f6787Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D3(E3 e32, Activity activity, int i5) {
        super(e32.f6801S, true);
        this.f6785W = i5;
        switch (i5) {
            case 1:
                this.f6786X = activity;
                this.f6787Y = e32;
                super(e32.f6801S, true);
                break;
            case 2:
                this.f6786X = activity;
                this.f6787Y = e32;
                super(e32.f6801S, true);
                break;
            case 3:
                this.f6786X = activity;
                this.f6787Y = e32;
                super(e32.f6801S, true);
                break;
            case 4:
                this.f6786X = activity;
                this.f6787Y = e32;
                super(e32.f6801S, true);
                break;
            default:
                this.f6786X = activity;
                this.f6787Y = e32;
                break;
        }
    }

    @Override // com.google.android.gms.internal.measurement.A3
    public final void a() {
        switch (this.f6785W) {
            case 0:
                W2 w22 = this.f6787Y.f6801S.f6832f;
                F2.C.h(w22);
                w22.onActivityStartedByScionActivityInfo(C0866j3.a(this.f6786X), this.f6737T);
                break;
            case 1:
                W2 w23 = this.f6787Y.f6801S.f6832f;
                F2.C.h(w23);
                w23.onActivityResumedByScionActivityInfo(C0866j3.a(this.f6786X), this.f6737T);
                break;
            case 2:
                W2 w24 = this.f6787Y.f6801S.f6832f;
                F2.C.h(w24);
                w24.onActivityPausedByScionActivityInfo(C0866j3.a(this.f6786X), this.f6737T);
                break;
            case 3:
                W2 w25 = this.f6787Y.f6801S.f6832f;
                F2.C.h(w25);
                w25.onActivityStoppedByScionActivityInfo(C0866j3.a(this.f6786X), this.f6737T);
                break;
            default:
                W2 w26 = this.f6787Y.f6801S.f6832f;
                F2.C.h(w26);
                w26.onActivityDestroyedByScionActivityInfo(C0866j3.a(this.f6786X), this.f6737T);
                break;
        }
    }
}
