package com.google.android.gms.internal.measurement;

import com.google.common.annotations.GoogleInternal;
import java.io.File;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1617e extends AbstractC1634f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f17974e = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f17971b = "com/google/android/libraries/phenotype/client/Phlogger";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f17972c = "logInternal";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f17973d = "Phlogger.java";

    public /* synthetic */ C1617e(String str, String str2, int i10, String str3, byte[] bArr) {
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1634f
    public final String a() {
        return this.f17971b.replace('/', '.');
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1634f
    public final String b() {
        return this.f17972c;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1634f
    public final int c() {
        return 44;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1634f
    public final String d() {
        char c10 = File.separatorChar;
        String str = this.f17973d;
        return str.substring(str.lastIndexOf(c10) + 1);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1634f
    @GoogleInternal
    public final String e() {
        return this.f17973d;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1617e) {
            C1617e c1617e = (C1617e) obj;
            if (this.f17972c.equals(c1617e.f17972c)) {
                String str = this.f17971b;
                String str2 = c1617e.f17971b;
                if (str != str2) {
                    if (str.length() == str2.length()) {
                        for (int i10 = 0; i10 < str.length(); i10++) {
                            char cCharAt = str.charAt(i10);
                            char cCharAt2 = str2.charAt(i10);
                            if (cCharAt == cCharAt2 || ((cCharAt & (-2)) == 46 && (cCharAt ^ cCharAt2) == 1)) {
                            }
                        }
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i10 = this.f17974e;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = ((this.f17972c.hashCode() + 4867) * 31) + 44;
        this.f17974e = iHashCode;
        return iHashCode;
    }
}
