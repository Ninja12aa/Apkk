package com.google.android.gms.internal.measurement;

import java.io.File;
import java.io.FileOutputStream;

/* renamed from: com.google.android.gms.internal.measurement.h7, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0850h7 extends AbstractC0870j7 implements InterfaceC0820e7 {

    /* renamed from: S, reason: collision with root package name */
    public final FileOutputStream f7362S;

    /* renamed from: T, reason: collision with root package name */
    public final File f7363T;

    public C0850h7(FileOutputStream fileOutputStream, File file) {
        super(fileOutputStream);
        this.f7362S = fileOutputStream;
        this.f7363T = file;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0820e7
    public final File zza() {
        return this.f7363T;
    }
}
