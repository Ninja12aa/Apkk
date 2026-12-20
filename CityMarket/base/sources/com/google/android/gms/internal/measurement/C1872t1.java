package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.Locale;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.t1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1872t1 extends IOException {
    public C1872t1() {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1872t1(long j10, long j11, int i10, Throwable th) {
        Locale locale = Locale.US;
        StringBuilder sbM = android.support.v4.media.session.c.m(j10, "Pos: ", ", limit: ");
        sbM.append(j11);
        sbM.append(", len: ");
        sbM.append(i10);
        super("CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(sbM.toString()), th);
    }

    public C1872t1(Throwable th) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.", th);
    }
}
