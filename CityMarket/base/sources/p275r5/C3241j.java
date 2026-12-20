package p275r5;

import android.util.Log;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: r5.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3241j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f35598a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f35599b;

    public C3241j(@NonNull String str) {
        this(str, null);
    }

    public C3241j(@NonNull String str, String str2) {
        C3247p.i(str, "log tag cannot be null");
        C3247p.c(str.length() <= 23, "tag \"%s\" is longer than the %d character maximum", str, 23);
        this.f35598a = str;
        this.f35599b = (str2 == null || str2.length() <= 0) ? null : str2;
    }

    public final void a(@NonNull String str, @NonNull String str2) {
        if (Log.isLoggable(this.f35598a, 3)) {
            Log.d(str, f(str2));
        }
    }

    public final void b(@NonNull String str, @NonNull String str2) {
        if (Log.isLoggable(this.f35598a, 6)) {
            Log.e(str, f(str2));
        }
    }

    public final void c(@NonNull String str, @NonNull String str2, @NonNull Exception exc) {
        if (Log.isLoggable(this.f35598a, 6)) {
            Log.e(str, f(str2), exc);
        }
    }

    public final void d(@NonNull String str, @NonNull String str2) {
        if (Log.isLoggable(this.f35598a, 4)) {
            Log.i(str, f(str2));
        }
    }

    public final void e(@NonNull String str, @NonNull String str2) {
        if (Log.isLoggable(this.f35598a, 5)) {
            Log.w(str, f(str2));
        }
    }

    public final String f(String str) {
        String str2 = this.f35599b;
        return str2 == null ? str : str2.concat(str);
    }
}
