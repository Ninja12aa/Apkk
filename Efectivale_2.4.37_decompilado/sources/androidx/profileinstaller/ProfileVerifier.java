package androidx.profileinstaller;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import androidx.annotation.DoNotInline;
import androidx.annotation.RestrictTo;
import j$.util.Objects;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class ProfileVerifier {

    /* renamed from: a, reason: collision with root package name */
    private static final androidx.concurrent.futures.c f3868a = androidx.concurrent.futures.c.q();

    /* renamed from: b, reason: collision with root package name */
    private static final Object f3869b = new Object();

    /* renamed from: c, reason: collision with root package name */
    private static CompilationStatus f3870c = null;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class CompilationStatus {

        /* renamed from: a, reason: collision with root package name */
        final int f3871a;

        /* renamed from: b, reason: collision with root package name */
        private final boolean f3872b;

        /* renamed from: c, reason: collision with root package name */
        private final boolean f3873c;

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        @Retention(RetentionPolicy.SOURCE)
        @RestrictTo
        /* loaded from: classes.dex */
        public @interface ResultCode {
        }

        CompilationStatus(int i6, boolean z6, boolean z7) {
            this.f3871a = i6;
            this.f3873c = z7;
            this.f3872b = z6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class a {
        @DoNotInline
        static PackageInfo a(PackageManager packageManager, Context context) {
            return packageManager.getPackageInfo(context.getPackageName(), PackageManager.PackageInfoFlags.of(0L));
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static class b {

        /* renamed from: a, reason: collision with root package name */
        final int f3874a;

        /* renamed from: b, reason: collision with root package name */
        final int f3875b;

        /* renamed from: c, reason: collision with root package name */
        final long f3876c;

        /* renamed from: d, reason: collision with root package name */
        final long f3877d;

        b(int i6, int i7, long j6, long j7) {
            this.f3874a = i6;
            this.f3875b = i7;
            this.f3876c = j6;
            this.f3877d = j7;
        }

        static b a(File file) {
            DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
            try {
                b bVar = new b(dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readLong(), dataInputStream.readLong());
                dataInputStream.close();
                return bVar;
            } finally {
            }
        }

        void b(File file) {
            file.delete();
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(file));
            try {
                dataOutputStream.writeInt(this.f3874a);
                dataOutputStream.writeInt(this.f3875b);
                dataOutputStream.writeLong(this.f3876c);
                dataOutputStream.writeLong(this.f3877d);
                dataOutputStream.close();
            } catch (Throwable th) {
                try {
                    dataOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && (obj instanceof b)) {
                b bVar = (b) obj;
                if (this.f3875b == bVar.f3875b && this.f3876c == bVar.f3876c && this.f3874a == bVar.f3874a && this.f3877d == bVar.f3877d) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(Integer.valueOf(this.f3875b), Long.valueOf(this.f3876c), Integer.valueOf(this.f3874a), Long.valueOf(this.f3877d));
        }
    }

    private static long a(Context context) {
        PackageManager packageManager = context.getApplicationContext().getPackageManager();
        if (Build.VERSION.SDK_INT >= 33) {
            return a.a(packageManager, context).lastUpdateTime;
        }
        return packageManager.getPackageInfo(context.getPackageName(), 0).lastUpdateTime;
    }

    private static CompilationStatus b(int i6, boolean z6, boolean z7) {
        CompilationStatus compilationStatus = new CompilationStatus(i6, z6, z7);
        f3870c = compilationStatus;
        f3868a.o(compilationStatus);
        return f3870c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Can't wrap try/catch for region: R(20:14|(1:79)(1:18)|19|(1:78)(1:23)|24|25|26|(2:63|64)(1:28)|29|(8:36|(1:40)|(1:47)|48|(2:55|56)|52|53|54)|(1:62)|(1:40)|(3:42|45|47)|48|(1:50)|55|56|52|53|54) */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00ce, code lost:
    
        r13 = 196608;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00a0, code lost:
    
        r3 = 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static CompilationStatus c(Context context, boolean z6) {
        boolean z7;
        boolean z8;
        b a7;
        b bVar;
        int i6;
        CompilationStatus compilationStatus;
        if (!z6 && (compilationStatus = f3870c) != null) {
            return compilationStatus;
        }
        synchronized (f3869b) {
            if (!z6) {
                try {
                    CompilationStatus compilationStatus2 = f3870c;
                    if (compilationStatus2 != null) {
                        return compilationStatus2;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            int i7 = Build.VERSION.SDK_INT;
            int i8 = 0;
            if (i7 >= 28 && i7 != 30) {
                File file = new File(new File("/data/misc/profiles/ref/", context.getPackageName()), "primary.prof");
                long length = file.length();
                if (file.exists() && length > 0) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                File file2 = new File(new File("/data/misc/profiles/cur/0/", context.getPackageName()), "primary.prof");
                long length2 = file2.length();
                if (file2.exists() && length2 > 0) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                try {
                    long a8 = a(context);
                    File file3 = new File(context.getFilesDir(), "profileInstalled");
                    if (file3.exists()) {
                        try {
                            a7 = b.a(file3);
                        } catch (IOException unused) {
                            return b(131072, z7, z8);
                        }
                    } else {
                        a7 = null;
                    }
                    if (a7 != null && a7.f3876c == a8 && (i6 = a7.f3875b) != 2) {
                        i8 = i6;
                        if (z6 && z8 && i8 != 1) {
                            i8 = 2;
                        }
                        if (a7 != null && a7.f3875b == 2 && i8 == 1 && length < a7.f3877d) {
                            i8 = 3;
                        }
                        int i9 = i8;
                        bVar = new b(1, i9, a8, length2);
                        if (a7 != null || !a7.equals(bVar)) {
                            bVar.b(file3);
                        }
                        return b(i9, z7, z8);
                    }
                    if (z8) {
                        i8 = 2;
                    }
                    if (z6) {
                        i8 = 2;
                    }
                    if (a7 != null) {
                        i8 = 3;
                    }
                    int i92 = i8;
                    bVar = new b(1, i92, a8, length2);
                    if (a7 != null) {
                    }
                    bVar.b(file3);
                    return b(i92, z7, z8);
                } catch (PackageManager.NameNotFoundException unused2) {
                    return b(65536, z7, z8);
                }
            }
            return b(262144, false, false);
        }
    }
}
