package B2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.google.android.gms.internal.measurement.Y2;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import g3.C1391o1;
import g3.C1403t;
import g3.Q0;
import g3.T0;
import g3.V1;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final /* synthetic */ class l implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f350S = 0;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ boolean f351T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ Object f352U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ Object f353V;

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ Object f354W;

    /* renamed from: X, reason: collision with root package name */
    public final /* synthetic */ Object f355X;

    public /* synthetic */ l(b bVar, Intent intent, Context context, boolean z2, BroadcastReceiver.PendingResult pendingResult) {
        this.f352U = bVar;
        this.f353V = intent;
        this.f354W = context;
        this.f351T = z2;
        this.f355X = pendingResult;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0153 A[Catch: RuntimeException -> 0x00de, TRY_LEAVE, TryCatch #1 {RuntimeException -> 0x00de, blocks: (B:36:0x0108, B:38:0x0113, B:41:0x0120, B:43:0x0126, B:44:0x0140, B:45:0x014d, B:47:0x0153, B:49:0x0158, B:52:0x016a, B:53:0x0179, B:55:0x0171, B:56:0x018c, B:58:0x0192, B:60:0x0198, B:62:0x019e, B:64:0x01a6, B:66:0x01ae, B:68:0x01b6, B:70:0x01bc, B:73:0x01ce, B:83:0x0095, B:85:0x009d, B:87:0x00a3, B:89:0x00a9, B:91:0x00af, B:93:0x00b7, B:95:0x00bf, B:97:0x00c7, B:99:0x00cf, B:100:0x00e5, B:102:0x00f3), top: B:82:0x0095 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x014a  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            Method dump skipped, instructions count: 630
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.l.run():void");
    }

    public l(AppMeasurementDynamiteService appMeasurementDynamiteService, Y2 y22, String str, String str2, boolean z2) {
        this.f352U = y22;
        this.f353V = str;
        this.f354W = str2;
        this.f351T = z2;
        this.f355X = appMeasurementDynamiteService;
    }

    public l(Q0 q0, boolean z2, Uri uri, String str, String str2) {
        this.f351T = z2;
        this.f352U = uri;
        this.f353V = str;
        this.f354W = str2;
        Objects.requireNonNull(q0);
        this.f355X = q0;
    }

    public l(T0 t02, AtomicReference atomicReference, String str, String str2, boolean z2) {
        this.f352U = atomicReference;
        this.f353V = str;
        this.f354W = str2;
        this.f351T = z2;
        Objects.requireNonNull(t02);
        this.f355X = t02;
    }

    public l(C1391o1 c1391o1, V1 v1, boolean z2, C1403t c1403t, Bundle bundle) {
        this.f352U = v1;
        this.f351T = z2;
        this.f353V = c1403t;
        this.f354W = bundle;
        Objects.requireNonNull(c1391o1);
        this.f355X = c1391o1;
    }
}
