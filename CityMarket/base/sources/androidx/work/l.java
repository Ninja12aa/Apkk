package androidx.work;

import android.util.Log;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: Logger.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f16164a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile a f16165b;

    /* JADX INFO: compiled from: Logger.java */
    public static class a extends l {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f16166c;

        public a(int i10) {
            super(i10);
            this.f16166c = i10;
        }

        @Override // androidx.work.l
        public final void a(@NonNull String str, @NonNull String str2) {
            if (this.f16166c <= 3) {
                Log.d(str, str2);
            }
        }

        @Override // androidx.work.l
        public final void b(@NonNull String str, @NonNull String str2, @NonNull Throwable th) {
            if (this.f16166c <= 3) {
                Log.d(str, str2, th);
            }
        }

        @Override // androidx.work.l
        public final void c(@NonNull String str, @NonNull String str2) {
            if (this.f16166c <= 6) {
                Log.e(str, str2);
            }
        }

        @Override // androidx.work.l
        public final void d(@NonNull String str, @NonNull String str2, @NonNull Throwable th) {
            if (this.f16166c <= 6) {
                Log.e(str, str2, th);
            }
        }

        @Override // androidx.work.l
        public final void f(@NonNull String str, @NonNull String str2) {
            if (this.f16166c <= 4) {
                Log.i(str, str2);
            }
        }

        @Override // androidx.work.l
        public final void h(@NonNull String str, @NonNull String str2) {
            if (this.f16166c <= 5) {
                Log.w(str, str2);
            }
        }

        @Override // androidx.work.l
        public final void i(@NonNull String str, @NonNull String str2, @NonNull RuntimeException runtimeException) {
            if (this.f16166c <= 5) {
                Log.w(str, str2, runtimeException);
            }
        }
    }

    public l(int i10) {
    }

    @NonNull
    public static l e() {
        a aVar;
        synchronized (f16164a) {
            try {
                if (f16165b == null) {
                    f16165b = new a(3);
                }
                aVar = f16165b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return aVar;
    }

    @NonNull
    public static String g(@NonNull String str) {
        int length = str.length();
        StringBuilder sb2 = new StringBuilder(23);
        sb2.append("WM-");
        if (length >= 20) {
            sb2.append(str.substring(0, 20));
        } else {
            sb2.append(str);
        }
        return sb2.toString();
    }

    public abstract void a(@NonNull String str, @NonNull String str2);

    public abstract void b(@NonNull String str, @NonNull String str2, @NonNull Throwable th);

    public abstract void c(@NonNull String str, @NonNull String str2);

    public abstract void d(@NonNull String str, @NonNull String str2, @NonNull Throwable th);

    public abstract void f(@NonNull String str, @NonNull String str2);

    public abstract void h(@NonNull String str, @NonNull String str2);

    public abstract void i(@NonNull String str, @NonNull String str2, @NonNull RuntimeException runtimeException);
}
