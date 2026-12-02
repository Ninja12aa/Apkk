package com.google.android.gms.dynamite;

import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.util.DynamiteApi;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.errorprone.annotations.concurrent.GuardedBy;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class DynamiteModule {

    /* renamed from: h, reason: collision with root package name */
    private static Boolean f7616h = null;

    /* renamed from: i, reason: collision with root package name */
    private static String f7617i = null;

    /* renamed from: j, reason: collision with root package name */
    private static boolean f7618j = false;

    /* renamed from: k, reason: collision with root package name */
    private static int f7619k = -1;

    /* renamed from: l, reason: collision with root package name */
    private static Boolean f7620l;

    /* renamed from: q, reason: collision with root package name */
    private static m f7625q;

    /* renamed from: r, reason: collision with root package name */
    private static n f7626r;

    /* renamed from: a, reason: collision with root package name */
    private final Context f7627a;

    /* renamed from: m, reason: collision with root package name */
    private static final ThreadLocal f7621m = new ThreadLocal();

    /* renamed from: n, reason: collision with root package name */
    private static final ThreadLocal f7622n = new b();

    /* renamed from: o, reason: collision with root package name */
    private static final VersionPolicy.IVersions f7623o = new c();

    /* renamed from: b, reason: collision with root package name */
    public static final VersionPolicy f7610b = new d();

    /* renamed from: c, reason: collision with root package name */
    public static final VersionPolicy f7611c = new e();

    /* renamed from: d, reason: collision with root package name */
    public static final VersionPolicy f7612d = new f();

    /* renamed from: e, reason: collision with root package name */
    public static final VersionPolicy f7613e = new g();

    /* renamed from: f, reason: collision with root package name */
    public static final VersionPolicy f7614f = new h();

    /* renamed from: g, reason: collision with root package name */
    public static final VersionPolicy f7615g = new i();

    /* renamed from: p, reason: collision with root package name */
    public static final VersionPolicy f7624p = new j();

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @DynamiteApi
    /* loaded from: classes.dex */
    public static class DynamiteLoaderClassLoader {

        @Nullable
        @GuardedBy
        public static ClassLoader sClassLoader;
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface VersionPolicy {

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        @KeepForSdk
        /* loaded from: classes.dex */
        public interface IVersions {
            int a(Context context, String str, boolean z6);

            int b(Context context, String str);
        }

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        public static class a {

            /* renamed from: a, reason: collision with root package name */
            public int f7628a = 0;

            /* renamed from: b, reason: collision with root package name */
            public int f7629b = 0;

            /* renamed from: c, reason: collision with root package name */
            public int f7630c = 0;
        }

        a a(Context context, String str, IVersions iVersions);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class a extends Exception {
        /* synthetic */ a(String str, d2.f fVar) {
            super(str);
        }

        /* synthetic */ a(String str, Throwable th, d2.f fVar) {
            super(str, th);
        }
    }

    private DynamiteModule(Context context) {
        t1.e.m(context);
        this.f7627a = context;
    }

    public static int a(Context context, String str) {
        try {
            Class<?> loadClass = context.getApplicationContext().getClassLoader().loadClass("com.google.android.gms.dynamite.descriptors." + str + ".ModuleDescriptor");
            Field declaredField = loadClass.getDeclaredField("MODULE_ID");
            Field declaredField2 = loadClass.getDeclaredField("MODULE_VERSION");
            if (!t1.d.a(declaredField.get(null), str)) {
                Log.e("DynamiteModule", "Module descriptor id '" + String.valueOf(declaredField.get(null)) + "' didn't match expected id '" + str + "'");
                return 0;
            }
            return declaredField2.getInt(null);
        } catch (ClassNotFoundException unused) {
            Log.w("DynamiteModule", "Local module descriptor class for " + str + " not found.");
            return 0;
        } catch (Exception e6) {
            Log.e("DynamiteModule", "Failed to load module descriptor class: ".concat(String.valueOf(e6.getMessage())));
            return 0;
        }
    }

    public static int c(Context context, String str) {
        return f(context, str, false);
    }

    public static DynamiteModule e(Context context, VersionPolicy versionPolicy, String str) {
        long j6;
        VersionPolicy.a a7;
        int i6;
        DynamiteModule h6;
        Boolean bool;
        IObjectWrapper H0;
        DynamiteModule dynamiteModule;
        n nVar;
        boolean z6;
        IObjectWrapper E0;
        Context applicationContext = context.getApplicationContext();
        d2.f fVar = null;
        if (applicationContext != null) {
            ThreadLocal threadLocal = f7621m;
            k kVar = (k) threadLocal.get();
            k kVar2 = new k(null);
            threadLocal.set(kVar2);
            ThreadLocal threadLocal2 = f7622n;
            Long l6 = (Long) threadLocal2.get();
            long longValue = l6.longValue();
            try {
                threadLocal2.set(Long.valueOf(SystemClock.elapsedRealtime()));
                a7 = versionPolicy.a(context, str, f7623o);
                i6 = a7.f7628a;
                j6 = 0;
            } catch (Throwable th) {
                th = th;
                j6 = 0;
            }
            try {
                Log.i("DynamiteModule", "Considering local module " + str + ":" + i6 + " and remote module " + str + ":" + a7.f7629b);
                int i7 = a7.f7630c;
                if (i7 != 0) {
                    if (i7 == -1) {
                        if (a7.f7628a != 0) {
                            i7 = -1;
                        }
                    }
                    if (i7 != 1 || a7.f7629b != 0) {
                        if (i7 == -1) {
                            h6 = h(applicationContext, str);
                        } else if (i7 == 1) {
                            try {
                                int i8 = a7.f7629b;
                                try {
                                    synchronized (DynamiteModule.class) {
                                        if (k(context)) {
                                            bool = f7616h;
                                        } else {
                                            throw new a("Remote loading disabled", null);
                                        }
                                    }
                                    if (bool != null) {
                                        if (bool.booleanValue()) {
                                            Log.i("DynamiteModule", "Selected remote version of " + str + ", version >= " + i8);
                                            synchronized (DynamiteModule.class) {
                                                nVar = f7626r;
                                            }
                                            if (nVar != null) {
                                                k kVar3 = (k) threadLocal.get();
                                                if (kVar3 != null && kVar3.f7631a != null) {
                                                    Context applicationContext2 = context.getApplicationContext();
                                                    Cursor cursor = kVar3.f7631a;
                                                    com.google.android.gms.dynamic.b.F0(null);
                                                    synchronized (DynamiteModule.class) {
                                                        if (f7619k >= 2) {
                                                            z6 = true;
                                                        } else {
                                                            z6 = false;
                                                        }
                                                    }
                                                    if (z6) {
                                                        E0 = nVar.F0(com.google.android.gms.dynamic.b.F0(applicationContext2), str, i8, com.google.android.gms.dynamic.b.F0(cursor));
                                                    } else {
                                                        Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to loadModule2");
                                                        E0 = nVar.E0(com.google.android.gms.dynamic.b.F0(applicationContext2), str, i8, com.google.android.gms.dynamic.b.F0(cursor));
                                                    }
                                                    Context context2 = (Context) com.google.android.gms.dynamic.b.E0(E0);
                                                    if (context2 != null) {
                                                        dynamiteModule = new DynamiteModule(context2);
                                                    } else {
                                                        throw new a("Failed to get module context", fVar);
                                                    }
                                                } else {
                                                    throw new a("No result cursor", null);
                                                }
                                            } else {
                                                throw new a("DynamiteLoaderV2 was not cached.", null);
                                            }
                                        } else {
                                            Log.i("DynamiteModule", "Selected remote version of " + str + ", version >= " + i8);
                                            m l7 = l(context);
                                            if (l7 != null) {
                                                int E02 = l7.E0();
                                                if (E02 >= 3) {
                                                    k kVar4 = (k) threadLocal.get();
                                                    if (kVar4 != null) {
                                                        H0 = l7.I0(com.google.android.gms.dynamic.b.F0(context), str, i8, com.google.android.gms.dynamic.b.F0(kVar4.f7631a));
                                                    } else {
                                                        throw new a("No cached result cursor holder", null);
                                                    }
                                                } else if (E02 == 2) {
                                                    Log.w("DynamiteModule", "IDynamite loader version = 2");
                                                    H0 = l7.J0(com.google.android.gms.dynamic.b.F0(context), str, i8);
                                                } else {
                                                    Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                                                    H0 = l7.H0(com.google.android.gms.dynamic.b.F0(context), str, i8);
                                                }
                                                Object E03 = com.google.android.gms.dynamic.b.E0(H0);
                                                if (E03 != null) {
                                                    dynamiteModule = new DynamiteModule((Context) E03);
                                                } else {
                                                    throw new a("Failed to load remote module.", null);
                                                }
                                            } else {
                                                throw new a("Failed to create IDynamiteLoader.", null);
                                            }
                                        }
                                        h6 = dynamiteModule;
                                    } else {
                                        throw new a("Failed to determine which loading route to use.", null);
                                    }
                                } catch (RemoteException e6) {
                                    throw new a("Failed to load remote module.", e6, null);
                                } catch (a e7) {
                                    throw e7;
                                } catch (Throwable th2) {
                                    a2.f.a(context, th2);
                                    throw new a("Failed to load remote module.", th2, null);
                                }
                            } catch (a e8) {
                                Log.w("DynamiteModule", "Failed to load remote module: " + e8.getMessage());
                                int i9 = a7.f7628a;
                                if (i9 != 0 && versionPolicy.a(context, str, new l(i9, 0)).f7630c == -1) {
                                    h6 = h(applicationContext, str);
                                } else {
                                    throw new a("Remote load failed. No local fallback found.", e8, null);
                                }
                            }
                        } else {
                            throw new a("VersionPolicy returned invalid code:" + i7, null);
                        }
                        if (longValue == 0) {
                            f7622n.remove();
                        } else {
                            f7622n.set(l6);
                        }
                        Cursor cursor2 = kVar2.f7631a;
                        if (cursor2 != null) {
                            cursor2.close();
                        }
                        f7621m.set(kVar);
                        return h6;
                    }
                }
                throw new a("No acceptable module " + str + " found. Local version is " + a7.f7628a + " and remote version is " + a7.f7629b + ".", null);
            } catch (Throwable th3) {
                th = th3;
                if (longValue == j6) {
                    f7622n.remove();
                } else {
                    f7622n.set(l6);
                }
                Cursor cursor3 = kVar2.f7631a;
                if (cursor3 != null) {
                    cursor3.close();
                }
                f7621m.set(kVar);
                throw th;
            }
        }
        throw new a("null application Context", null);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x01c7 -> B:24:0x01cc). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x01c9 -> B:24:0x01cc). Please report as a decompilation issue!!! */
    public static int f(Context context, String str, boolean z6) {
        Field declaredField;
        Throwable th;
        RemoteException remoteException;
        Cursor cursor;
        try {
            synchronized (DynamiteModule.class) {
                Boolean bool = f7616h;
                Cursor cursor2 = null;
                int i6 = 0;
                if (bool == null) {
                    try {
                        declaredField = context.getApplicationContext().getClassLoader().loadClass(DynamiteLoaderClassLoader.class.getName()).getDeclaredField("sClassLoader");
                    } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException e6) {
                        Log.w("DynamiteModule", "Failed to load module via V2: " + e6.toString());
                        bool = Boolean.FALSE;
                    }
                    synchronized (declaredField.getDeclaringClass()) {
                        ClassLoader classLoader = (ClassLoader) declaredField.get(null);
                        if (classLoader == ClassLoader.getSystemClassLoader()) {
                            bool = Boolean.FALSE;
                        } else if (classLoader != null) {
                            try {
                                i(classLoader);
                            } catch (a unused) {
                            }
                            bool = Boolean.TRUE;
                        } else {
                            if (!k(context)) {
                                return 0;
                            }
                            if (!f7618j) {
                                Boolean bool2 = Boolean.TRUE;
                                if (!bool2.equals(null)) {
                                    try {
                                        int g6 = g(context, str, z6, true);
                                        String str2 = f7617i;
                                        if (str2 != null && !str2.isEmpty()) {
                                            ClassLoader a7 = d2.d.a();
                                            if (a7 == null) {
                                                if (Build.VERSION.SDK_INT >= 29) {
                                                    d2.b.a();
                                                    String str3 = f7617i;
                                                    t1.e.m(str3);
                                                    a7 = d2.a.a(str3, ClassLoader.getSystemClassLoader());
                                                } else {
                                                    String str4 = f7617i;
                                                    t1.e.m(str4);
                                                    a7 = new com.google.android.gms.dynamite.a(str4, ClassLoader.getSystemClassLoader());
                                                }
                                            }
                                            i(a7);
                                            declaredField.set(null, a7);
                                            f7616h = bool2;
                                            return g6;
                                        }
                                        return g6;
                                    } catch (a unused2) {
                                        declaredField.set(null, ClassLoader.getSystemClassLoader());
                                        bool = Boolean.FALSE;
                                    }
                                }
                            }
                            declaredField.set(null, ClassLoader.getSystemClassLoader());
                            bool = Boolean.FALSE;
                        }
                        f7616h = bool;
                    }
                }
                if (bool.booleanValue()) {
                    try {
                        return g(context, str, z6, false);
                    } catch (a e7) {
                        Log.w("DynamiteModule", "Failed to retrieve remote module version: " + e7.getMessage());
                        return 0;
                    }
                }
                m l6 = l(context);
                try {
                    if (l6 != null) {
                        try {
                            int E0 = l6.E0();
                            if (E0 >= 3) {
                                k kVar = (k) f7621m.get();
                                if (kVar != null && (cursor = kVar.f7631a) != null) {
                                    i6 = cursor.getInt(0);
                                } else {
                                    Cursor cursor3 = (Cursor) com.google.android.gms.dynamic.b.E0(l6.K0(com.google.android.gms.dynamic.b.F0(context), str, z6, ((Long) f7622n.get()).longValue()));
                                    if (cursor3 != null) {
                                        try {
                                            if (cursor3.moveToFirst()) {
                                                int i7 = cursor3.getInt(0);
                                                if (i7 <= 0 || !j(cursor3)) {
                                                    cursor2 = cursor3;
                                                }
                                                if (cursor2 != null) {
                                                    cursor2.close();
                                                }
                                                i6 = i7;
                                            }
                                        } catch (RemoteException e8) {
                                            remoteException = e8;
                                            cursor2 = cursor3;
                                            Log.w("DynamiteModule", "Failed to retrieve remote module version: " + remoteException.getMessage());
                                            if (cursor2 != null) {
                                                cursor2.close();
                                            }
                                            return i6;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            cursor2 = cursor3;
                                            if (cursor2 != null) {
                                                cursor2.close();
                                                throw th;
                                            }
                                            throw th;
                                        }
                                    }
                                    Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                                    if (cursor3 != null) {
                                        cursor3.close();
                                    }
                                }
                            } else if (E0 == 2) {
                                Log.w("DynamiteModule", "IDynamite loader version = 2, no high precision latency measurement.");
                                i6 = l6.G0(com.google.android.gms.dynamic.b.F0(context), str, z6);
                            } else {
                                Log.w("DynamiteModule", "IDynamite loader version < 2, falling back to getModuleVersion2");
                                i6 = l6.F0(com.google.android.gms.dynamic.b.F0(context), str, z6);
                            }
                        } catch (RemoteException e9) {
                            remoteException = e9;
                        }
                    }
                    return i6;
                } catch (Throwable th3) {
                    th = th3;
                }
            }
        } catch (Throwable th4) {
            a2.f.a(context, th4);
            throw th4;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x00a8, code lost:
    
        r9.close();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:61:? A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static int g(Context context, String str, boolean z6, boolean z7) {
        Throwable th;
        Exception exc;
        ?? r12 = 0;
        ?? r13 = 0;
        ?? r14 = 0;
        ?? r15 = 0;
        try {
            try {
                ContentResolver contentResolver = context.getContentResolver();
                long longValue = ((Long) f7622n.get()).longValue();
                String str2 = "api_force_staging";
                boolean z8 = true;
                if (true != z6) {
                    str2 = "api";
                }
                Cursor query = contentResolver.query(new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").path(str2).appendPath(str).appendQueryParameter("requestStartTime", String.valueOf(longValue)).build(), null, null, null, null);
                if (query != null) {
                    try {
                        if (query.moveToFirst()) {
                            boolean z9 = false;
                            int i6 = query.getInt(0);
                            if (i6 > 0) {
                                synchronized (DynamiteModule.class) {
                                    try {
                                        f7617i = query.getString(2);
                                        int columnIndex = query.getColumnIndex("loaderVersion");
                                        if (columnIndex >= 0) {
                                            f7619k = query.getInt(columnIndex);
                                        }
                                        int columnIndex2 = query.getColumnIndex("disableStandaloneDynamiteLoader2");
                                        if (columnIndex2 >= 0) {
                                            if (query.getInt(columnIndex2) == 0) {
                                                z8 = false;
                                            }
                                            f7618j = z8;
                                            z9 = z8;
                                        }
                                    } finally {
                                    }
                                }
                                if (j(query)) {
                                    query = null;
                                }
                            }
                            if (z7 && z9) {
                                throw new a("forcing fallback to container DynamiteLoader impl", r14 == true ? 1 : 0);
                            }
                            return i6;
                        }
                    } catch (Exception e6) {
                        exc = e6;
                        if (exc instanceof a) {
                            throw exc;
                        }
                        throw new a("V2 version check failed: " + exc.getMessage(), exc, r13 == true ? 1 : 0);
                    }
                }
                Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                throw new a("Failed to connect to dynamite module ContentResolver.", r15 == true ? 1 : 0);
            } catch (Throwable th2) {
                th = th2;
                r12 = context;
                if (r12 == 0) {
                    r12.close();
                    throw th;
                }
                throw th;
            }
        } catch (Exception e7) {
            exc = e7;
        } catch (Throwable th3) {
            th = th3;
            if (r12 == 0) {
            }
        }
    }

    private static DynamiteModule h(Context context, String str) {
        Log.i("DynamiteModule", "Selected local version of ".concat(String.valueOf(str)));
        return new DynamiteModule(context);
    }

    private static void i(ClassLoader classLoader) {
        n nVar;
        d2.f fVar = null;
        try {
            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.dynamiteloader.DynamiteLoaderV2").getConstructor(null).newInstance(null);
            if (iBinder == null) {
                nVar = null;
            } else {
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoaderV2");
                if (queryLocalInterface instanceof n) {
                    nVar = (n) queryLocalInterface;
                } else {
                    nVar = new n(iBinder);
                }
            }
            f7626r = nVar;
        } catch (ClassNotFoundException e6) {
            e = e6;
            throw new a("Failed to instantiate dynamite loader", e, fVar);
        } catch (IllegalAccessException e7) {
            e = e7;
            throw new a("Failed to instantiate dynamite loader", e, fVar);
        } catch (InstantiationException e8) {
            e = e8;
            throw new a("Failed to instantiate dynamite loader", e, fVar);
        } catch (NoSuchMethodException e9) {
            e = e9;
            throw new a("Failed to instantiate dynamite loader", e, fVar);
        } catch (InvocationTargetException e10) {
            e = e10;
            throw new a("Failed to instantiate dynamite loader", e, fVar);
        }
    }

    private static boolean j(Cursor cursor) {
        k kVar = (k) f7621m.get();
        if (kVar != null && kVar.f7631a == null) {
            kVar.f7631a = cursor;
            return true;
        }
        return false;
    }

    private static boolean k(Context context) {
        ApplicationInfo applicationInfo;
        Boolean bool = Boolean.TRUE;
        if (bool.equals(null) || bool.equals(f7620l)) {
            return true;
        }
        boolean z6 = false;
        if (f7620l == null) {
            ProviderInfo resolveContentProvider = context.getPackageManager().resolveContentProvider("com.google.android.gms.chimera", 0);
            if (com.google.android.gms.common.b.h().j(context, 10000000) == 0 && resolveContentProvider != null && "com.google.android.gms".equals(resolveContentProvider.packageName)) {
                z6 = true;
            }
            f7620l = Boolean.valueOf(z6);
            if (z6 && (applicationInfo = resolveContentProvider.applicationInfo) != null && (applicationInfo.flags & 129) == 0) {
                Log.i("DynamiteModule", "Non-system-image GmsCore APK, forcing V1");
                f7618j = true;
            }
        }
        if (!z6) {
            Log.e("DynamiteModule", "Invalid GmsCore APK, remote loading disabled.");
        }
        return z6;
    }

    private static m l(Context context) {
        m mVar;
        synchronized (DynamiteModule.class) {
            m mVar2 = f7625q;
            if (mVar2 != null) {
                return mVar2;
            }
            try {
                IBinder iBinder = (IBinder) context.createPackageContext("com.google.android.gms", 3).getClassLoader().loadClass("com.google.android.gms.chimera.container.DynamiteLoaderImpl").newInstance();
                if (iBinder == null) {
                    mVar = null;
                } else {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoader");
                    if (queryLocalInterface instanceof m) {
                        mVar = (m) queryLocalInterface;
                    } else {
                        mVar = new m(iBinder);
                    }
                }
                if (mVar != null) {
                    f7625q = mVar;
                    return mVar;
                }
            } catch (Exception e6) {
                Log.e("DynamiteModule", "Failed to load IDynamiteLoader from GmsCore: " + e6.getMessage());
            }
            return null;
        }
    }

    public Context b() {
        return this.f7627a;
    }

    public IBinder d(String str) {
        try {
            return (IBinder) this.f7627a.getClassLoader().loadClass(str).newInstance();
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e6) {
            throw new a("Failed to instantiate module class: ".concat(String.valueOf(str)), e6, null);
        }
    }
}
