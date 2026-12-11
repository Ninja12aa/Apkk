package com.google.android.gms.internal.measurement;

import Y2.AbstractC0420g0;
import android.net.Uri;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* renamed from: com.google.android.gms.internal.measurement.d7, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0810d7 implements InterfaceC0910n7 {
    @Override // com.google.android.gms.internal.measurement.InterfaceC0910n7
    public final C0840g7 a(Uri uri) {
        File b2 = AbstractC0801c8.b(uri);
        return new C0840g7(new FileInputStream(b2), b2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0910n7
    public final boolean b(Uri uri) {
        return AbstractC0801c8.b(uri).exists();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0910n7
    public final OutputStream c(Uri uri) {
        File b2 = AbstractC0801c8.b(uri);
        AbstractC0420g0.a(b2);
        return new C0850h7(new FileOutputStream(b2), b2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0910n7
    public final void d(Uri uri) {
        File b2 = AbstractC0801c8.b(uri);
        if (b2.isDirectory()) {
            throw new FileNotFoundException(String.format("%s is a directory", uri));
        }
        if (b2.delete()) {
            return;
        }
        if (!b2.exists()) {
            throw new FileNotFoundException(String.format("%s does not exist", uri));
        }
        throw new IOException(String.format("%s could not be deleted", uri));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0910n7
    public final void e(Uri uri, Uri uri2) {
        File b2 = AbstractC0801c8.b(uri);
        File b4 = AbstractC0801c8.b(uri2);
        AbstractC0420g0.a(b4);
        if (!b2.renameTo(b4)) {
            throw new IOException(String.format("%s could not be renamed to %s", uri, uri2));
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0910n7
    public final File f(Uri uri) {
        return AbstractC0801c8.b(uri);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0910n7
    public final String zzc() {
        return Constants.FILE;
    }
}
