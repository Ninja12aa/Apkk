package p293s7;

import android.util.Log;
import java.io.IOException;

/* JADX INFO: compiled from: Logger.java */
/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f f35828b = new f("FirebaseCrashlytics");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f35829a;

    public f(String str) {
        this.f35829a = str;
    }

    public static f d() {
        return f35828b;
    }

    public final boolean a(int i10) {
        return 4 <= i10 || Log.isLoggable(this.f35829a, i10);
    }

    public final void b(String str, IOException iOException) {
        if (a(3)) {
            Log.d(this.f35829a, str, iOException);
        }
    }

    public final void c(String str, Exception exc) {
        if (a(6)) {
            Log.e(this.f35829a, str, exc);
        }
    }

    public final void e(String str) {
        if (a(4)) {
            Log.i(this.f35829a, str, null);
        }
    }

    public final void f(String str) {
        if (a(2)) {
            Log.v(this.f35829a, str, null);
        }
    }

    public final void g(String str, Exception exc) {
        if (a(5)) {
            Log.w(this.f35829a, str, exc);
        }
    }
}
