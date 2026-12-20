package com.google.android.gms.internal.measurement;

import android.net.Uri;
import com.google.common.io.Files;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Md implements InterfaceC1598ce {
    public Md() {
        new Qd();
    }

    public Md(Qd qd2) {
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1598ce
    public final InputStream a(Uri uri) {
        return Ud.a(B8.h.x(uri));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1598ce
    public final boolean b(Uri uri) {
        return B8.h.x(uri).exists();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1598ce
    public final File c(Uri uri) {
        return B8.h.x(uri);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1598ce
    public final OutputStream d(Uri uri) throws IOException {
        File fileX = B8.h.x(uri);
        Files.a(fileX);
        return new Vd(new FileOutputStream(fileX), fileX);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1598ce
    public final void e(Uri uri) throws IOException {
        File fileX = B8.h.x(uri);
        if (fileX.isDirectory()) {
            throw new FileNotFoundException(String.format("%s is a directory", uri));
        }
        if (fileX.delete()) {
            return;
        }
        if (!fileX.exists()) {
            throw new FileNotFoundException(String.format("%s does not exist", uri));
        }
        throw new IOException(String.format("%s could not be deleted", uri));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1598ce
    public final void f(Uri uri, Uri uri2) throws IOException {
        File fileX = B8.h.x(uri);
        File fileX2 = B8.h.x(uri2);
        Files.a(fileX2);
        if (!fileX.renameTo(fileX2)) {
            throw new IOException(String.format("%s could not be renamed to %s", uri, uri2));
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1598ce
    public final String zzc() {
        return Constants.FILE;
    }
}
