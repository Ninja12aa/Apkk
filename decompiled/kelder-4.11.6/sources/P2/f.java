package P2;

import F2.C;
import W2.u;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.ProviderInfo;
import android.os.Build;
import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes.dex */
public final class f {

    /* renamed from: f, reason: collision with root package name */
    public static Boolean f2862f = null;

    /* renamed from: g, reason: collision with root package name */
    public static String f2863g = null;

    /* renamed from: h, reason: collision with root package name */
    public static boolean f2864h = false;

    /* renamed from: i, reason: collision with root package name */
    public static int f2865i = -1;
    public static Boolean j;

    /* renamed from: n, reason: collision with root package name */
    public static k f2869n;

    /* renamed from: o, reason: collision with root package name */
    public static l f2870o;

    /* renamed from: a, reason: collision with root package name */
    public final Context f2871a;

    /* renamed from: k, reason: collision with root package name */
    public static final ThreadLocal f2866k = new ThreadLocal();

    /* renamed from: l, reason: collision with root package name */
    public static final F.h f2867l = new F.h(4);

    /* renamed from: m, reason: collision with root package name */
    public static final L3.a f2868m = new L3.a(8);

    /* renamed from: b, reason: collision with root package name */
    public static final u f2858b = new u(8);

    /* renamed from: c, reason: collision with root package name */
    public static final E1.g f2859c = new E1.g(9);

    /* renamed from: d, reason: collision with root package name */
    public static final I3.a f2860d = new I3.a(9);

    /* renamed from: e, reason: collision with root package name */
    public static final K3.b f2861e = new K3.b(9);

    public f(Context context) {
        this.f2871a = context;
    }

    public static int a(Context context, String str) {
        try {
            ClassLoader classLoader = context.getApplicationContext().getClassLoader();
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 61);
            sb.append("com.google.android.gms.dynamite.descriptors.");
            sb.append(str);
            sb.append(".ModuleDescriptor");
            Class<?> loadClass = classLoader.loadClass(sb.toString());
            Field declaredField = loadClass.getDeclaredField("MODULE_ID");
            Field declaredField2 = loadClass.getDeclaredField("MODULE_VERSION");
            if (C.l(declaredField.get(null), str)) {
                return declaredField2.getInt(null);
            }
            String valueOf = String.valueOf(declaredField.get(null));
            StringBuilder sb2 = new StringBuilder(valueOf.length() + 50 + String.valueOf(str).length() + 1);
            sb2.append("Module descriptor id '");
            sb2.append(valueOf);
            sb2.append("' didn't match expected id '");
            sb2.append(str);
            sb2.append("'");
            Log.e("DynamiteModule", sb2.toString());
            return 0;
        } catch (ClassNotFoundException unused) {
            StringBuilder sb3 = new StringBuilder(String.valueOf(str).length() + 45);
            sb3.append("Local module descriptor class for ");
            sb3.append(str);
            sb3.append(" not found.");
            Log.w("DynamiteModule", sb3.toString());
            return 0;
        } catch (Exception e6) {
            Log.e("DynamiteModule", "Failed to load module descriptor class: ".concat(String.valueOf(e6.getMessage())));
            return 0;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02ee A[Catch: all -> 0x00c0, TryCatch #0 {all -> 0x00c0, blocks: (B:5:0x0042, B:9:0x00b9, B:14:0x00c5, B:17:0x00cb, B:33:0x00f8, B:137:0x02b0, B:138:0x02b7, B:149:0x02c6, B:151:0x02ee, B:153:0x02ff, B:154:0x032f, B:155:0x0336, B:128:0x02ba, B:132:0x02bb, B:133:0x02c2, B:30:0x0337, B:31:0x0357, B:158:0x0358, B:159:0x03a9), top: B:4:0x0042 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0317 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0326 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x031d A[DONT_GENERATE] */
    /* JADX WARN: Type inference failed for: r30v0, types: [P2.e] */
    /* JADX WARN: Type inference failed for: r7v1, types: [F.h, java.lang.ThreadLocal] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static P2.f c(android.content.Context r29, P2.e r30, java.lang.String r31) {
        /*
            Method dump skipped, instructions count: 974
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: P2.f.c(android.content.Context, P2.e, java.lang.String):P2.f");
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x018e, code lost:
    
        if (r4 != false) goto L103;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int d(android.content.Context r13, java.lang.String r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 583
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: P2.f.d(android.content.Context, java.lang.String, boolean):int");
    }

    public static boolean e(Context context) {
        ApplicationInfo applicationInfo;
        Boolean bool = Boolean.TRUE;
        if (bool.equals(null) || bool.equals(j)) {
            return true;
        }
        boolean z2 = false;
        if (j == null) {
            ProviderInfo resolveContentProvider = context.getPackageManager().resolveContentProvider("com.google.android.gms.chimera", Build.VERSION.SDK_INT >= 29 ? 268435456 : 0);
            if (C2.g.f822b.c(context, 10000000) == 0 && resolveContentProvider != null && "com.google.android.gms".equals(resolveContentProvider.packageName)) {
                z2 = true;
            }
            j = Boolean.valueOf(z2);
            if (z2 && (applicationInfo = resolveContentProvider.applicationInfo) != null && (applicationInfo.flags & 129) == 0) {
                Log.i("DynamiteModule", "Non-system-image GmsCore APK, forcing V1");
                f2864h = true;
            }
        }
        if (!z2) {
            Log.e("DynamiteModule", "Invalid GmsCore APK, remote loading disabled.");
        }
        return z2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0137, code lost:
    
        if (r6 != false) goto L92;
     */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00e7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int f(android.content.Context r14, java.lang.String r15, boolean r16, boolean r17) {
        /*
            Method dump skipped, instructions count: 413
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: P2.f.f(android.content.Context, java.lang.String, boolean, boolean):int");
    }

    public static void g(ClassLoader classLoader) {
        l lVar;
        try {
            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.dynamiteloader.DynamiteLoaderV2").getConstructor(new Class[0]).newInstance(new Object[0]);
            if (iBinder == null) {
                lVar = null;
            } else {
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoaderV2");
                if (queryLocalInterface instanceof l) {
                    lVar = (l) queryLocalInterface;
                } else {
                    try {
                        lVar = new l(iBinder, "com.google.android.gms.dynamite.IDynamiteLoaderV2", 1);
                    } catch (IllegalAccessException e6) {
                        e = e6;
                        throw new b("Failed to instantiate dynamite loader", e);
                    } catch (InstantiationException e7) {
                        e = e7;
                        throw new b("Failed to instantiate dynamite loader", e);
                    } catch (NoSuchMethodException e8) {
                        e = e8;
                        throw new b("Failed to instantiate dynamite loader", e);
                    } catch (InvocationTargetException e9) {
                        e = e9;
                        throw new b("Failed to instantiate dynamite loader", e);
                    }
                }
            }
            f2870o = lVar;
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e10) {
            e = e10;
        }
    }

    public static k h(Context context) {
        k kVar;
        synchronized (f.class) {
            k kVar2 = f2869n;
            if (kVar2 != null) {
                return kVar2;
            }
            try {
                IBinder iBinder = (IBinder) context.createPackageContext("com.google.android.gms", 3).getClassLoader().loadClass("com.google.android.gms.chimera.container.DynamiteLoaderImpl").newInstance();
                if (iBinder == null) {
                    kVar = null;
                } else {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoader");
                    kVar = queryLocalInterface instanceof k ? (k) queryLocalInterface : new k(iBinder, "com.google.android.gms.dynamite.IDynamiteLoader", 1);
                }
                if (kVar != null) {
                    f2869n = kVar;
                    return kVar;
                }
            } catch (Exception e6) {
                String message = e6.getMessage();
                StringBuilder sb = new StringBuilder(String.valueOf(message).length() + 45);
                sb.append("Failed to load IDynamiteLoader from GmsCore: ");
                sb.append(message);
                Log.e("DynamiteModule", sb.toString());
            }
            return null;
        }
    }

    public final IBinder b(String str) {
        try {
            return (IBinder) this.f2871a.getClassLoader().loadClass(str).newInstance();
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e6) {
            throw new b("Failed to instantiate module class: ".concat(str), e6);
        }
    }
}
