package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.ie, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1700ie {
    default InputStream a(InputStream inputStream) throws IOException {
        if (inputStream != null) {
            inputStream.close();
        }
        throw new Td("wrapForRead not supported by ".concat(String.valueOf(zza())));
    }

    default OutputStream b(OutputStream outputStream) throws IOException {
        if (outputStream != null) {
            outputStream.close();
        }
        throw new Td("wrapForWrite not supported by ".concat(String.valueOf(zza())));
    }

    String zza();
}
