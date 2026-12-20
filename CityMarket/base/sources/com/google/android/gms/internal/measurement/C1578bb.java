package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.io.InputStream;
import java.util.Objects;
import java.util.zip.DataFormatException;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.bb, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1578bb extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1612db f17909a;

    public C1578bb(C1612db c1612db) {
        Objects.requireNonNull(c1612db);
        this.f17909a = c1612db;
    }

    @Override // java.io.InputStream
    public final int read() {
        byte[] bArr = new byte[1];
        if (read(bArr, 0, 1) == -1) {
            return -1;
        }
        return bArr[0];
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        C1612db c1612db = this.f17909a;
        try {
            int iInflate = c1612db.f17966a.inflate(bArr, i10, i11);
            if (iInflate > 0) {
                return iInflate;
            }
            if (i11 == 0) {
                return 0;
            }
            if (c1612db.f17966a.getRemaining() == 0) {
                return -1;
            }
            int remaining = c1612db.f17966a.getRemaining();
            StringBuilder sb2 = new StringBuilder(String.valueOf(i11).length() + 70 + String.valueOf(remaining).length());
            sb2.append("Read no bytes (requested up to ");
            sb2.append(i11);
            sb2.append(") but did not reach end of stream, had ");
            sb2.append(remaining);
            throw new IOException(sb2.toString());
        } catch (DataFormatException e10) {
            throw new IOException(e10);
        }
    }
}
