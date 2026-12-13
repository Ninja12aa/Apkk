package com.google.android.gms.common.api.internal;

import android.os.SystemClock;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.AbstractC0571f;
import com.google.android.gms.common.internal.C0574i;
import com.google.android.gms.common.internal.C0582q;
import com.google.android.gms.common.internal.C0583s;
import com.google.android.gms.common.internal.C0584t;
import com.google.android.gms.internal.base.zao;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import u3.C1283b;

/* loaded from: classes.dex */
public final class E implements OnCompleteListener {

    /* renamed from: a, reason: collision with root package name */
    public final C0548g f10000a;

    /* renamed from: b, reason: collision with root package name */
    public final int f10001b;

    /* renamed from: c, reason: collision with root package name */
    public final C0542a f10002c;

    /* renamed from: d, reason: collision with root package name */
    public final long f10003d;

    /* renamed from: e, reason: collision with root package name */
    public final long f10004e;

    public E(C0548g c0548g, int i9, C0542a c0542a, long j9, long j10) {
        this.f10000a = c0548g;
        this.f10001b = i9;
        this.f10002c = c0542a;
        this.f10003d = j9;
        this.f10004e = j10;
    }

    public static C0574i a(A a2, AbstractC0571f abstractC0571f, int i9) {
        C0574i telemetryConfiguration = abstractC0571f.getTelemetryConfiguration();
        if (telemetryConfiguration != null && telemetryConfiguration.f10156b) {
            int i10 = 0;
            int[] iArr = telemetryConfiguration.f10158d;
            if (iArr == null) {
                int[] iArr2 = telemetryConfiguration.f10160f;
                if (iArr2 != null) {
                    while (i10 < iArr2.length) {
                        if (iArr2[i10] == i9) {
                            return null;
                        }
                        i10++;
                    }
                }
            } else {
                while (i10 < iArr.length) {
                    if (iArr[i10] != i9) {
                        i10++;
                    }
                }
            }
            if (a2.f9995p < telemetryConfiguration.f10159e) {
                return telemetryConfiguration;
            }
        }
        return null;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        A a2;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        long j9;
        long j10;
        C0548g c0548g = this.f10000a;
        if (c0548g.f()) {
            C0584t c0584t = (C0584t) C0583s.b().f10194a;
            if ((c0584t == null || c0584t.f10196b) && (a2 = (A) c0548g.f10067w.get(this.f10002c)) != null) {
                Object obj = a2.f9987b;
                if (obj instanceof AbstractC0571f) {
                    AbstractC0571f abstractC0571f = (AbstractC0571f) obj;
                    long j11 = this.f10003d;
                    int i14 = 0;
                    boolean z8 = j11 > 0;
                    int gCoreServiceId = abstractC0571f.getGCoreServiceId();
                    if (c0584t != null) {
                        z8 &= c0584t.f10197c;
                        boolean hasConnectionInfo = abstractC0571f.hasConnectionInfo();
                        i9 = c0584t.f10198d;
                        int i15 = c0584t.f10195a;
                        if (!hasConnectionInfo || abstractC0571f.isConnecting()) {
                            i11 = c0584t.f10199e;
                            i10 = i15;
                        } else {
                            C0574i a4 = a(a2, abstractC0571f, this.f10001b);
                            if (a4 == null) {
                                return;
                            }
                            boolean z9 = a4.f10157c && j11 > 0;
                            i11 = a4.f10159e;
                            i10 = i15;
                            z8 = z9;
                        }
                    } else {
                        i9 = 5000;
                        i10 = 0;
                        i11 = 100;
                    }
                    int i16 = i9;
                    int i17 = -1;
                    if (task.isSuccessful()) {
                        i13 = 0;
                    } else if (task.isCanceled()) {
                        i14 = -1;
                        i13 = 100;
                    } else {
                        Exception exception = task.getException();
                        if (exception instanceof com.google.android.gms.common.api.j) {
                            Status status = ((com.google.android.gms.common.api.j) exception).getStatus();
                            i12 = status.f9979a;
                            C1283b c1283b = status.f9982d;
                            if (c1283b != null) {
                                i13 = i12;
                                i14 = c1283b.f16532b;
                            }
                        } else {
                            i12 = 101;
                        }
                        i13 = i12;
                        i14 = -1;
                    }
                    if (z8) {
                        long currentTimeMillis = System.currentTimeMillis();
                        i17 = (int) (SystemClock.elapsedRealtime() - this.f10004e);
                        j9 = j11;
                        j10 = currentTimeMillis;
                    } else {
                        j9 = 0;
                        j10 = 0;
                    }
                    F f9 = new F(new C0582q(this.f10001b, i13, i14, j9, j10, null, null, gCoreServiceId, i17), i10, i16, i11);
                    zao zaoVar = c0548g.f10056A;
                    zaoVar.sendMessage(zaoVar.obtainMessage(18, f9));
                }
            }
        }
    }
}
