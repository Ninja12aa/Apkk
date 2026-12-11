package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import java.util.Objects;

/* renamed from: com.google.android.gms.internal.measurement.r3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0941r3 extends A3 {

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ int f7528W = 4;

    /* renamed from: X, reason: collision with root package name */
    public final /* synthetic */ Object f7529X;

    /* renamed from: Y, reason: collision with root package name */
    public final /* synthetic */ Object f7530Y;

    /* renamed from: Z, reason: collision with root package name */
    public final /* synthetic */ Object f7531Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0941r3(E3 e32, Activity activity, T2 t22) {
        super(e32.f6801S, true);
        this.f7530Y = activity;
        this.f7531Z = t22;
        this.f7529X = e32;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(17:21|22|(1:24)|25|26|(12:61|62|63|29|(1:60)(1:33)|34|35|36|(1:38)(1:56)|39|40|(1:42)(4:44|(1:54)(1:47)|48|(1:50)(1:52)))|28|29|(1:31)|60|34|35|36|(0)(0)|39|40|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00f2, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0105, code lost:
    
        r7.d(r0, true, false);
     */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ef A[Catch: Exception -> 0x00bf, b -> 0x00f2, TRY_ENTER, TryCatch #0 {b -> 0x00f2, blocks: (B:38:0x00ef, B:39:0x00f6, B:56:0x00f4), top: B:36:0x00ed, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x010e A[Catch: Exception -> 0x00bf, TryCatch #1 {Exception -> 0x00bf, blocks: (B:22:0x009d, B:24:0x00ba, B:25:0x00c2, B:29:0x00d8, B:31:0x00df, B:34:0x00e8, B:38:0x00ef, B:39:0x00f6, B:40:0x0108, B:42:0x010e, B:44:0x0116, B:48:0x012f, B:50:0x014d, B:52:0x0165, B:56:0x00f4, B:59:0x0105, B:62:0x00cf), top: B:21:0x009d, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0116 A[Catch: Exception -> 0x00bf, TryCatch #1 {Exception -> 0x00bf, blocks: (B:22:0x009d, B:24:0x00ba, B:25:0x00c2, B:29:0x00d8, B:31:0x00df, B:34:0x00e8, B:38:0x00ef, B:39:0x00f6, B:40:0x0108, B:42:0x010e, B:44:0x0116, B:48:0x012f, B:50:0x014d, B:52:0x0165, B:56:0x00f4, B:59:0x0105, B:62:0x00cf), top: B:21:0x009d, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f4 A[Catch: Exception -> 0x00bf, b -> 0x00f2, TryCatch #0 {b -> 0x00f2, blocks: (B:38:0x00ef, B:39:0x00f6, B:56:0x00f4), top: B:36:0x00ed, outer: #1 }] */
    @Override // com.google.android.gms.internal.measurement.A3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a() {
        /*
            Method dump skipped, instructions count: 396
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.C0941r3.a():void");
    }

    @Override // com.google.android.gms.internal.measurement.A3
    public void b() {
        switch (this.f7528W) {
            case 2:
                ((T2) this.f7531Z).n(null);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0941r3(E3 e32, Bundle bundle, Activity activity) {
        super(e32.f6801S, true);
        this.f7531Z = bundle;
        this.f7530Y = activity;
        this.f7529X = e32;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0941r3(F3 f32, Context context, Bundle bundle) {
        super(f32, true);
        this.f7530Y = context;
        this.f7531Z = bundle;
        Objects.requireNonNull(f32);
        this.f7529X = f32;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0941r3(F3 f32, String str, T2 t22) {
        super(f32, true);
        this.f7530Y = str;
        this.f7531Z = t22;
        Objects.requireNonNull(f32);
        this.f7529X = f32;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0941r3(F3 f32, String str, Exception exc) {
        super(f32, false);
        this.f7530Y = str;
        this.f7531Z = exc;
        Objects.requireNonNull(f32);
        this.f7529X = f32;
    }
}
