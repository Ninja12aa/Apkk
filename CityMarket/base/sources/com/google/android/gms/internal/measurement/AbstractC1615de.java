package com.google.android.gms.internal.measurement;

import android.net.Uri;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.de, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1615de implements InterfaceC1598ce {
    @Override // com.google.android.gms.internal.measurement.InterfaceC1598ce
    public final OutputStream d(Uri uri) {
        return g().d(h(uri));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1598ce
    public final void e(Uri uri) throws IOException {
        g().e(h(uri));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1598ce
    public final void f(Uri uri, Uri uri2) throws IOException {
        g().f(h(uri), h(uri2));
    }

    public abstract Md g();

    public Uri h(Uri uri) {
        throw null;
    }
}
