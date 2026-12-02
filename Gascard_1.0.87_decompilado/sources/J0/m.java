package J0;

import N2.u;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import java.io.File;
import java.io.IOException;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class m {

    /* renamed from: a, reason: collision with root package name */
    public static final a0.n f1555a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final Object f1556b = new Object();

    /* renamed from: c, reason: collision with root package name */
    public static u f1557c = null;

    public static long a(Context context) {
        PackageManager packageManager = context.getApplicationContext().getPackageManager();
        if (Build.VERSION.SDK_INT >= 33) {
            return k.a(packageManager, context).lastUpdateTime;
        }
        return packageManager.getPackageInfo(context.getPackageName(), 0).lastUpdateTime;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, N2.u] */
    public static u b() {
        ?? obj = new Object();
        f1557c = obj;
        f1555a.j(obj);
        return f1557c;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(21:14|(1:80)(1:18)|19|(1:79)(1:23)|24|25|26|(2:64|65)(1:28)|29|(9:36|(1:40)|(1:47)|48|(2:56|57)|52|53|54|55)|(1:63)|(1:40)|(3:42|45|47)|48|(1:50)|56|57|52|53|54|55) */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x009e, code lost:
    
        r6 = 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void c(Context context, boolean z3) {
        boolean z4;
        boolean z6;
        l a6;
        l lVar;
        int i6;
        if (z3 || f1557c == null) {
            synchronized (f1556b) {
                if (!z3) {
                    try {
                        if (f1557c != null) {
                            return;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                int i7 = Build.VERSION.SDK_INT;
                if (i7 >= 28 && i7 != 30) {
                    File file = new File(new File("/data/misc/profiles/ref/", context.getPackageName()), "primary.prof");
                    long length = file.length();
                    int i8 = 0;
                    if (file.exists() && length > 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    File file2 = new File(new File("/data/misc/profiles/cur/0/", context.getPackageName()), "primary.prof");
                    long length2 = file2.length();
                    if (file2.exists() && length2 > 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    try {
                        long a7 = a(context);
                        File file3 = new File(context.getFilesDir(), "profileInstalled");
                        if (file3.exists()) {
                            try {
                                a6 = l.a(file3);
                            } catch (IOException unused) {
                                b();
                                return;
                            }
                        } else {
                            a6 = null;
                        }
                        if (a6 != null && a6.f1553c == a7 && (i6 = a6.f1552b) != 2) {
                            i8 = i6;
                            if (z3 && z6 && i8 != 1) {
                                i8 = 2;
                            }
                            if (a6 != null && a6.f1552b == 2 && i8 == 1 && length < a6.f1554d) {
                                i8 = 3;
                            }
                            lVar = new l(1, i8, a7, length2);
                            if (a6 != null || !a6.equals(lVar)) {
                                lVar.b(file3);
                            }
                            b();
                            return;
                        }
                        if (z6) {
                            i8 = 2;
                        }
                        if (z3) {
                            i8 = 2;
                        }
                        if (a6 != null) {
                            i8 = 3;
                        }
                        lVar = new l(1, i8, a7, length2);
                        if (a6 != null) {
                        }
                        lVar.b(file3);
                        b();
                        return;
                    } catch (PackageManager.NameNotFoundException unused2) {
                        b();
                        return;
                    }
                }
                b();
            }
        }
    }
}
