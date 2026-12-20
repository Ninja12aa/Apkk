package com.google.android.gms.internal.mlkit_vision_barcode;

import W5.InterfaceC1241f;
import android.content.Context;
import android.os.SystemClock;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import p275r5.C3245n;
import p275r5.C3250t;
import p275r5.C3252v;
import p275r5.InterfaceC3251u;
import p307t5.i;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes.dex */
public final class zzwr {
    private final InterfaceC3251u zza;
    private final AtomicLong zzb = new AtomicLong(-1);

    public zzwr(Context context, String str) {
        C3252v c3252v = C3252v.f35650c;
        C3252v.a aVar = new C3252v.a(null);
        aVar.f35652a = "mlkit:vision";
        this.zza = new i(context, new C3252v(aVar.f35652a, null));
    }

    public static zzwr zza(Context context) {
        return new zzwr(context, "mlkit:vision");
    }

    public final /* synthetic */ void zzb(long j10, Exception exc) {
        this.zzb.set(j10);
    }

    public final synchronized void zzc(int i10, int i11, long j10, long j11) {
        AtomicLong atomicLong = this.zzb;
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (atomicLong.get() != -1 && jElapsedRealtime - this.zzb.get() <= TimeUnit.MINUTES.toMillis(30L)) {
            return;
        }
        ((i) this.zza).i(new C3250t(0, Arrays.asList(new C3245n(i10, i11, 0, j10, j11, null, null, 0, -1)))).c(new InterfaceC1241f() { // from class: com.google.android.gms.internal.mlkit_vision_barcode.zzwq
            @Override // W5.InterfaceC1241f
            public final void onFailure(Exception exc) {
                this.zza.zzb(jElapsedRealtime, exc);
            }
        });
    }
}
