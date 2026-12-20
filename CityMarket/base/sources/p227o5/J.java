package p227o5;

import android.content.pm.PackageManager;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public class J {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final J f33880d = new J(true, 3, 1, null, null, -1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f33881a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f33882b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Throwable f33883c;

    private J(boolean z10, int i10, int i11, String str, Throwable th, long j10) {
        this.f33881a = z10;
        this.f33882b = str;
        this.f33883c = th;
    }

    public /* synthetic */ J(boolean z10, int i10, int i11, String str, Throwable th, long j10, byte[] bArr) {
        this(false, 1, 5, null, null, -1L);
    }

    public static J b(@NonNull String str) {
        return new J(false, 1, 5, str, null, -1L);
    }

    public static J c(@NonNull String str, @NonNull Exception exc) {
        return new J(false, 1, 5, str, exc, -1L);
    }

    public static J d(int i10, long j10) {
        return new J(true, i10, 1, null, null, j10);
    }

    public static J e(int i10, int i11, @NonNull String str, PackageManager.NameNotFoundException nameNotFoundException) {
        return new J(false, i10, i11, str, nameNotFoundException, -1L);
    }

    public String a() {
        return this.f33882b;
    }
}
