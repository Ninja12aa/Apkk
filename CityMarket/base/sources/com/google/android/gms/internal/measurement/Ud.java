package com.google.android.gms.internal.measurement;

import java.io.File;
import java.io.FileInputStream;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Ud extends Wd implements Od {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f17744a;

    private Ud(FileInputStream fileInputStream, File file) {
        super(fileInputStream);
        this.f17744a = file;
    }

    public static Ud a(File file) {
        return new Ud(new FileInputStream(file), file);
    }

    @Override // com.google.android.gms.internal.measurement.Od
    public final File zza() {
        return this.f17744a;
    }
}
