package com.google.android.gms.internal.measurement;

import java.io.File;
import java.io.FileOutputStream;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Vd extends Xd implements Od {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FileOutputStream f17783a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final File f17784b;

    public Vd(FileOutputStream fileOutputStream, File file) {
        super(fileOutputStream);
        this.f17783a = fileOutputStream;
        this.f17784b = file;
    }

    @Override // com.google.android.gms.internal.measurement.Od
    public final File zza() {
        return this.f17784b;
    }
}
