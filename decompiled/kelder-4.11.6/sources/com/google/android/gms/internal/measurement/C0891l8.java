package com.google.android.gms.internal.measurement;

import java.io.File;

/* renamed from: com.google.android.gms.internal.measurement.l8, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0891l8 extends AbstractC0901m8 {

    /* renamed from: b, reason: collision with root package name */
    public int f7436b;

    @Override // com.google.android.gms.internal.measurement.AbstractC0901m8
    public final String a() {
        return "com/google/android/libraries/phenotype/client/Phlogger".replace('/', '.');
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0901m8
    public final String b() {
        return "logInternal";
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0901m8
    public final int c() {
        return 44;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0901m8
    public final String d() {
        return "Phlogger.java".substring("Phlogger.java".lastIndexOf(File.separatorChar) + 1);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0901m8
    public final String e() {
        return "Phlogger.java";
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0891l8)) {
            return false;
        }
        ((C0891l8) obj).getClass();
        return true;
    }

    public final int hashCode() {
        int i5 = this.f7436b;
        if (i5 != 0) {
            return i5;
        }
        this.f7436b = -1391114360;
        return -1391114360;
    }
}
