package Y2;

import android.os.Bundle;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import g3.BinderC1413w0;
import g3.C1406u;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import m.C1566e;
import m.MenuC1570i;
import m.MenuItemC1571j;

/* loaded from: classes.dex */
public final /* synthetic */ class P7 implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f4563S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ Object f4564T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ Object f4565U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ Object f4566V;

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ Object f4567W;

    public /* synthetic */ P7(BinderC1413w0 binderC1413w0, Bundle bundle, String str, g3.V1 v1) {
        this.f4563S = 3;
        this.f4565U = binderC1413w0;
        this.f4566V = bundle;
        this.f4564T = str;
        this.f4567W = v1;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(16:116|117|(1:119)(5:141|(1:143)(1:145)|144|136|137)|120|(2:123|121)|124|125|126|127|(2:130|128)|131|132|(1:134)|135|136|137) */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x04f1, code lost:
    
        r2.f().f9398a0.b(r9, "Failed to parse queued batch. appId");
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x041e, code lost:
    
        if (java.lang.System.currentTimeMillis() >= (r17 + r5)) goto L118;
     */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0579 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            Method dump skipped, instructions count: 1586
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y2.P7.run():void");
    }

    public /* synthetic */ P7(BinderC1413w0 binderC1413w0, String str, g3.E1 e12, g3.N n4) {
        this.f4563S = 1;
        this.f4565U = binderC1413w0;
        this.f4564T = str;
        this.f4566V = e12;
        this.f4567W = n4;
    }

    public /* synthetic */ P7(Object obj, Object obj2, Object obj3, Object obj4, int i5) {
        this.f4563S = i5;
        this.f4565U = obj;
        this.f4566V = obj2;
        this.f4567W = obj3;
        this.f4564T = obj4;
    }

    public /* synthetic */ P7(Object obj, Object obj2, String str, Object obj3, int i5) {
        this.f4563S = i5;
        this.f4565U = obj2;
        this.f4564T = str;
        this.f4566V = obj3;
        this.f4567W = obj;
    }

    public P7(AppMeasurementDynamiteService appMeasurementDynamiteService, com.google.android.gms.internal.measurement.Y2 y22, C1406u c1406u, String str) {
        this.f4563S = 2;
        this.f4565U = y22;
        this.f4566V = c1406u;
        this.f4564T = str;
        Objects.requireNonNull(appMeasurementDynamiteService);
        this.f4567W = appMeasurementDynamiteService;
    }

    public P7(g3.T0 t02, AtomicReference atomicReference, String str, String str2) {
        this.f4563S = 4;
        this.f4565U = atomicReference;
        this.f4564T = str;
        this.f4566V = str2;
        Objects.requireNonNull(t02);
        this.f4567W = t02;
    }

    public P7(g3.K1 k12, String str, String str2, Bundle bundle) {
        this.f4563S = 9;
        this.f4564T = str;
        this.f4565U = str2;
        this.f4566V = bundle;
        Objects.requireNonNull(k12);
        this.f4567W = k12;
    }

    public P7(i1.n nVar, C1566e c1566e, MenuItemC1571j menuItemC1571j, MenuC1570i menuC1570i) {
        this.f4563S = 10;
        this.f4564T = nVar;
        this.f4565U = c1566e;
        this.f4566V = menuItemC1571j;
        this.f4567W = menuC1570i;
    }
}
