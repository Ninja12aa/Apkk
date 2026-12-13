package L1;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.AssetFileDescriptor;
import android.os.Build;
import java.io.File;
import java.io.IOException;

/* loaded from: classes.dex */
public abstract class i {

    /* renamed from: a, reason: collision with root package name */
    public static final z.i f4303a = new z.i();

    /* renamed from: b, reason: collision with root package name */
    public static final Object f4304b = new Object();

    /* renamed from: c, reason: collision with root package name */
    public static i4.e f4305c = null;

    public static long a(Context context) {
        PackageManager packageManager = context.getApplicationContext().getPackageManager();
        return Build.VERSION.SDK_INT >= 33 ? g.a(packageManager, context).lastUpdateTime : packageManager.getPackageInfo(context.getPackageName(), 0).lastUpdateTime;
    }

    public static i4.e b() {
        i4.e eVar = new i4.e(11);
        f4305c = eVar;
        z.i iVar = f4303a;
        iVar.getClass();
        if (z.h.f17895f.g(iVar, null, eVar)) {
            z.h.c(iVar);
        }
        return f4305c;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(17:33|34|35|(2:75|76)(1:37)|38|(9:45|(1:49)|(1:56)|57|(2:65|66)|61|62|63|64)|(1:72)(1:(1:74))|(1:49)|(3:51|54|56)|57|(1:59)|65|66|61|62|63|64) */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00c5, code lost:
    
        r5 = 327680;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void c(Context context, boolean z8) {
        boolean z9;
        h a2;
        h hVar;
        int i9;
        if (z8 || f4305c == null) {
            synchronized (f4304b) {
                if (!z8) {
                    if (f4305c != null) {
                        return;
                    }
                }
                int i10 = 0;
                try {
                    AssetFileDescriptor openFd = context.getAssets().openFd("dexopt/baseline.prof");
                    try {
                        z9 = openFd.getLength() > 0;
                        openFd.close();
                    } finally {
                    }
                } catch (IOException unused) {
                    z9 = false;
                }
                int i11 = Build.VERSION.SDK_INT;
                if (i11 >= 28 && i11 != 30) {
                    File file = new File(new File("/data/misc/profiles/ref/", context.getPackageName()), "primary.prof");
                    long length = file.length();
                    boolean z10 = file.exists() && length > 0;
                    File file2 = new File(new File("/data/misc/profiles/cur/0/", context.getPackageName()), "primary.prof");
                    long length2 = file2.length();
                    boolean z11 = file2.exists() && length2 > 0;
                    try {
                        long a4 = a(context);
                        File file3 = new File(context.getFilesDir(), "profileInstalled");
                        if (file3.exists()) {
                            try {
                                a2 = h.a(file3);
                            } catch (IOException unused2) {
                                b();
                                return;
                            }
                        } else {
                            a2 = null;
                        }
                        if (a2 != null && a2.f4301c == a4 && (i9 = a2.f4300b) != 2) {
                            i10 = i9;
                            if (z8 && z11 && i10 != 1) {
                                i10 = 2;
                            }
                            if (a2 != null && a2.f4300b == 2 && i10 == 1 && length < a2.f4302d) {
                                i10 = 3;
                            }
                            hVar = new h(1, i10, a4, length2);
                            if (a2 != null || !a2.equals(hVar)) {
                                hVar.b(file3);
                            }
                            b();
                            return;
                        }
                        if (z10) {
                            i10 = 1;
                        } else if (z11) {
                            i10 = 2;
                        }
                        if (z8) {
                            i10 = 2;
                        }
                        if (a2 != null) {
                            i10 = 3;
                        }
                        hVar = new h(1, i10, a4, length2);
                        if (a2 != null) {
                        }
                        hVar.b(file3);
                        b();
                        return;
                    } catch (PackageManager.NameNotFoundException unused3) {
                        b();
                        return;
                    }
                }
                b();
            }
        }
    }
}
