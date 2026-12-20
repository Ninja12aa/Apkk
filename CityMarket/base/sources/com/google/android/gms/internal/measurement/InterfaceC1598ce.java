package com.google.android.gms.internal.measurement;

import android.net.Uri;
import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.ce, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1598ce {
    default InputStream a(Uri uri) throws Td {
        throw new Td("openForRead not supported by ".concat(zzc()));
    }

    default boolean b(Uri uri) throws Td {
        throw new Td("exists not supported by ".concat(zzc()));
    }

    default File c(Uri uri) throws Td {
        String strZzc = zzc();
        String strValueOf = String.valueOf(uri);
        StringBuilder sb2 = new StringBuilder(strZzc.length() + 28 + strValueOf.length());
        sb2.append("Cannot convert uri to file ");
        sb2.append(strZzc);
        sb2.append(' ');
        sb2.append(strValueOf);
        throw new Td(sb2.toString());
    }

    default OutputStream d(Uri uri) throws Td {
        throw new Td("openForWrite not supported by ".concat(zzc()));
    }

    default void e(Uri uri) throws Td {
        throw new Td("deleteFile not supported by ".concat(zzc()));
    }

    default void f(Uri uri, Uri uri2) throws Td {
        throw new Td("rename not supported by ".concat(zzc()));
    }

    String zzc();
}
