package com.google.android.gms.internal.measurement;

import java.util.Objects;

/* renamed from: com.google.android.gms.internal.measurement.t3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0959t3 extends A3 {

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ int f7567W;

    /* renamed from: X, reason: collision with root package name */
    public final /* synthetic */ T2 f7568X;

    /* renamed from: Y, reason: collision with root package name */
    public final /* synthetic */ F3 f7569Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0959t3(F3 f32, T2 t22, int i5, boolean z2) {
        super(f32, true);
        this.f7567W = i5;
        this.f7568X = t22;
        this.f7569Y = f32;
    }

    @Override // com.google.android.gms.internal.measurement.A3
    public final void a() {
        switch (this.f7567W) {
            case 0:
                W2 w22 = this.f7569Y.f6832f;
                F2.C.h(w22);
                w22.getGmpAppId(this.f7568X);
                break;
            case 1:
                W2 w23 = this.f7569Y.f6832f;
                F2.C.h(w23);
                w23.getCachedAppInstanceId(this.f7568X);
                break;
            case 2:
                W2 w24 = this.f7569Y.f6832f;
                F2.C.h(w24);
                w24.generateEventId(this.f7568X);
                break;
            case 3:
                W2 w25 = this.f7569Y.f6832f;
                F2.C.h(w25);
                w25.getCurrentScreenName(this.f7568X);
                break;
            case 4:
                W2 w26 = this.f7569Y.f6832f;
                F2.C.h(w26);
                w26.getCurrentScreenClass(this.f7568X);
                break;
            case 5:
                W2 w27 = this.f7569Y.f6832f;
                F2.C.h(w27);
                w27.getAppInstanceId(this.f7568X);
                break;
            default:
                W2 w28 = this.f7569Y.f6832f;
                F2.C.h(w28);
                w28.getSessionId(this.f7568X);
                break;
        }
    }

    @Override // com.google.android.gms.internal.measurement.A3
    public final void b() {
        switch (this.f7567W) {
            case 0:
                this.f7568X.n(null);
                break;
            case 1:
                this.f7568X.n(null);
                break;
            case 2:
                this.f7568X.n(null);
                break;
            case 3:
                this.f7568X.n(null);
                break;
            case 4:
                this.f7568X.n(null);
                break;
            case 5:
                this.f7568X.n(null);
                break;
            default:
                this.f7568X.n(null);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0959t3(F3 f32, T2 t22, int i5) {
        super(f32, true);
        this.f7567W = i5;
        switch (i5) {
            case 1:
                this.f7568X = t22;
                Objects.requireNonNull(f32);
                this.f7569Y = f32;
                super(f32, true);
                break;
            case 2:
                this.f7568X = t22;
                Objects.requireNonNull(f32);
                this.f7569Y = f32;
                super(f32, true);
                break;
            case 3:
                this.f7568X = t22;
                Objects.requireNonNull(f32);
                this.f7569Y = f32;
                super(f32, true);
                break;
            case 4:
                this.f7568X = t22;
                Objects.requireNonNull(f32);
                this.f7569Y = f32;
                super(f32, true);
                break;
            default:
                this.f7568X = t22;
                Objects.requireNonNull(f32);
                this.f7569Y = f32;
                break;
        }
    }
}
