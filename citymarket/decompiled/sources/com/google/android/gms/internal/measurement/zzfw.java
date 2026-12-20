package com.google.android.gms.internal.measurement;

import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.List;
import java.util.Vector;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
final class zzfw {
    private final ConcurrentHashMap<zzfv, List<Throwable>> zza = new ConcurrentHashMap<>(16, 0.75f, 10);
    private final ReferenceQueue<Throwable> zzb = new ReferenceQueue<>();

    zzfw() {
    }

    public final List<Throwable> zza(Throwable th, boolean z10) {
        while (true) {
            Reference<? extends Throwable> poll = this.zzb.poll();
            if (poll == null) {
                break;
            }
            this.zza.remove(poll);
        }
        List<Throwable> list = this.zza.get(new zzfv(th, null));
        if (list != null) {
            return list;
        }
        Vector vector = new Vector(2);
        List<Throwable> putIfAbsent = this.zza.putIfAbsent(new zzfv(th, this.zzb), vector);
        return putIfAbsent == null ? vector : putIfAbsent;
    }
}
