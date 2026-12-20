package androidx.work;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: Operation.java */
/* JADX INFO: loaded from: classes.dex */
public interface n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SuppressLint({"SyntheticAccessor"})
    public static final b.c f16168a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SuppressLint({"SyntheticAccessor"})
    public static final b.C0207b f16169b;

    /* JADX INFO: compiled from: Operation.java */
    public static abstract class b {

        /* JADX INFO: compiled from: Operation.java */
        public static final class a extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final Throwable f16170a;

            public a(@NonNull Throwable th) {
                this.f16170a = th;
            }

            @NonNull
            public final String toString() {
                return "FAILURE (" + this.f16170a.getMessage() + ")";
            }
        }

        /* JADX INFO: renamed from: androidx.work.n$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Operation.java */
        public static final class C0207b extends b {
            private C0207b() {
            }

            @NonNull
            public final String toString() {
                return "IN_PROGRESS";
            }
        }

        /* JADX INFO: compiled from: Operation.java */
        public static final class c extends b {
            private c() {
            }

            @NonNull
            public final String toString() {
                return "SUCCESS";
            }
        }
    }

    static {
        f16168a = new b.c();
        f16169b = new b.C0207b();
    }
}
