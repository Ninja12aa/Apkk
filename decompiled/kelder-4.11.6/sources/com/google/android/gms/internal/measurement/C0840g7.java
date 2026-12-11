package com.google.android.gms.internal.measurement;

import java.io.File;
import java.io.FileInputStream;

/* renamed from: com.google.android.gms.internal.measurement.g7, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0840g7 extends AbstractC0860i7 implements InterfaceC0820e7 {

    /* renamed from: S, reason: collision with root package name */
    public final File f7342S;

    public C0840g7(FileInputStream fileInputStream, File file) {
        super(fileInputStream);
        this.f7342S = file;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0820e7
    public final File zza() {
        return this.f7342S;
    }
}
