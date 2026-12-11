package com.google.android.gms.internal.measurement;

import android.os.StrictMode;
import java.security.SecureRandom;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes.dex */
public final class J7 {

    /* renamed from: c, reason: collision with root package name */
    public static final J7 f6989c;

    /* renamed from: a, reason: collision with root package name */
    public final UUID f6990a;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicLong f6991b;

    static {
        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            f6989c = new J7(UUID.randomUUID(), new SecureRandom().nextLong());
        } finally {
            StrictMode.setThreadPolicy(allowThreadDiskReads);
        }
    }

    public J7(UUID uuid, long j) {
        this.f6990a = uuid;
        this.f6991b = new AtomicLong((j ^ 25214903917L) & 281474976710655L);
    }

    public final long a() {
        AtomicLong atomicLong;
        long j;
        do {
            atomicLong = this.f6991b;
            j = atomicLong.get();
        } while (!atomicLong.compareAndSet(j, ((25214903917L * (((j * 25214903917L) + 11) & 281474976710655L)) + 11) & 281474976710655L));
        return (((int) (r5 >>> 16)) << 32) + ((int) (r3 >>> 16));
    }

    public final UUID b() {
        long a3 = a() & (-61441);
        long a6 = a() >>> 2;
        UUID uuid = this.f6990a;
        return new UUID(a3 ^ uuid.getMostSignificantBits(), a6 ^ uuid.getLeastSignificantBits());
    }
}
