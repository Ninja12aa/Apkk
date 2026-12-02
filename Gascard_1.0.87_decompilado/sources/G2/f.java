package G2;

import android.content.ContentProviderClient;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Build;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.dynamite.DynamiteModule$DynamiteLoaderClassLoader;
import dalvik.system.PathClassLoader;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import o4.C1501b;
import p4.C1546a;
import v2.v;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: c, reason: collision with root package name */
    public static final C1546a f1094c;

    /* renamed from: d, reason: collision with root package name */
    public static Boolean f1095d = null;

    /* renamed from: e, reason: collision with root package name */
    public static String f1096e = null;

    /* renamed from: f, reason: collision with root package name */
    public static boolean f1097f = false;

    /* renamed from: g, reason: collision with root package name */
    public static int f1098g = -1;

    /* renamed from: h, reason: collision with root package name */
    public static Boolean f1099h;

    /* renamed from: k, reason: collision with root package name */
    public static final n1.h f1101k;

    /* renamed from: l, reason: collision with root package name */
    public static m f1102l;

    /* renamed from: m, reason: collision with root package name */
    public static n f1103m;

    /* renamed from: a, reason: collision with root package name */
    public final Context f1104a;

    /* renamed from: i, reason: collision with root package name */
    public static final ThreadLocal f1100i = new ThreadLocal();
    public static final j j = new j(0);

    /* renamed from: b, reason: collision with root package name */
    public static final C1501b f1093b = new Object();

    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, o4.b] */
    static {
        int i6 = 3;
        f1101k = new n1.h(i6);
        f1094c = new C1546a(i6);
    }

    public f(Context context) {
        this.f1104a = context;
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
            if (!v.k(declaredField.get(null), str)) {
                String valueOf = String.valueOf(declaredField.get(null));
                StringBuilder sb2 = new StringBuilder(valueOf.length() + 50 + String.valueOf(str).length() + 1);
                sb2.append("Module descriptor id '");
                sb2.append(valueOf);
                sb2.append("' didn't match expected id '");
                sb2.append(str);
                sb2.append("'");
                Log.e("DynamiteModule", sb2.toString());
                return 0;
            }
            return declaredField2.getInt(null);
        } catch (ClassNotFoundException unused) {
            StringBuilder sb3 = new StringBuilder(String.valueOf(str).length() + 45);
            sb3.append("Local module descriptor class for ");
            sb3.append(str);
            sb3.append(" not found.");
            Log.w("DynamiteModule", sb3.toString());
            return 0;
        } catch (Exception e5) {
            Log.e("DynamiteModule", "Failed to load module descriptor class: ".concat(String.valueOf(e5.getMessage())));
            return 0;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0312 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0321 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0318 A[DONT_GENERATE] */
    /* JADX WARN: Type inference failed for: r15v0, types: [G2.k, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.ThreadLocal, G2.j] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static f c(Context context, e eVar, String str) {
        Context context2;
        int i6;
        f fVar;
        int i7;
        F2.a s6;
        n nVar;
        boolean z3;
        F2.a s7;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            ThreadLocal threadLocal = f1100i;
            k kVar = (k) threadLocal.get();
            ?? obj = new Object();
            threadLocal.set(obj);
            ?? r7 = j;
            Long l4 = (Long) r7.get();
            long longValue = l4.longValue();
            try {
                r7.set(Long.valueOf(SystemClock.uptimeMillis()));
                d b6 = eVar.b(context, str, f1101k);
                int i8 = b6.f1090a;
                int i9 = b6.f1091b;
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 26 + String.valueOf(i8).length() + 19 + String.valueOf(str).length() + 1 + String.valueOf(i9).length());
                sb.append("Considering local module ");
                sb.append(str);
                sb.append(":");
                sb.append(i8);
                sb.append(" and remote module ");
                sb.append(str);
                sb.append(":");
                sb.append(i9);
                Log.i("DynamiteModule", sb.toString());
                int i10 = b6.f1092c;
                if (i10 != 0) {
                    if (i10 == -1) {
                        if (b6.f1090a != 0) {
                            i10 = -1;
                        }
                    }
                    if (i10 != 1 || b6.f1091b != 0) {
                        if (i10 == -1) {
                            Log.i("DynamiteModule", "Selected local version of ".concat(String.valueOf(str)));
                            f fVar2 = new f(applicationContext);
                            if (longValue == 0) {
                                r7.remove();
                            } else {
                                r7.set(l4);
                            }
                            Cursor cursor = obj.f1109a;
                            if (cursor != null) {
                                cursor.close();
                            }
                            threadLocal.set(kVar);
                            return fVar2;
                        }
                        if (i10 == 1) {
                            try {
                                try {
                                    i7 = b6.f1091b;
                                } catch (b e5) {
                                    e = e5;
                                    context2 = context;
                                    String message = e.getMessage();
                                    StringBuilder sb2 = new StringBuilder(String.valueOf(message).length() + 30);
                                    sb2.append("Failed to load remote module: ");
                                    sb2.append(message);
                                    Log.w("DynamiteModule", sb2.toString());
                                    i6 = b6.f1090a;
                                    if (i6 == 0 && eVar.b(context2, str, new l(i6)).f1092c == -1) {
                                        Log.i("DynamiteModule", "Selected local version of ".concat(String.valueOf(str)));
                                        fVar = new f(applicationContext);
                                        return fVar;
                                    }
                                    throw new Exception("Remote load failed. No local fallback found.", e);
                                }
                            } catch (b e6) {
                                e = e6;
                                context2 = r7;
                                String message2 = e.getMessage();
                                StringBuilder sb22 = new StringBuilder(String.valueOf(message2).length() + 30);
                                sb22.append("Failed to load remote module: ");
                                sb22.append(message2);
                                Log.w("DynamiteModule", sb22.toString());
                                i6 = b6.f1090a;
                                if (i6 == 0) {
                                }
                                throw new Exception("Remote load failed. No local fallback found.", e);
                            }
                            try {
                                try {
                                    try {
                                        synchronized (f.class) {
                                            try {
                                                if (e(context)) {
                                                    Boolean bool = f1095d;
                                                    if (bool != null) {
                                                        if (bool.booleanValue()) {
                                                            StringBuilder sb3 = new StringBuilder(String.valueOf(str).length() + 40 + String.valueOf(i7).length());
                                                            sb3.append("Selected remote version of ");
                                                            sb3.append(str);
                                                            sb3.append(", version >= ");
                                                            sb3.append(i7);
                                                            Log.i("DynamiteModule", sb3.toString());
                                                            synchronized (f.class) {
                                                                nVar = f1103m;
                                                            }
                                                            if (nVar != null) {
                                                                k kVar2 = (k) threadLocal.get();
                                                                if (kVar2 != null && kVar2.f1109a != null) {
                                                                    Context applicationContext2 = context.getApplicationContext();
                                                                    Cursor cursor2 = kVar2.f1109a;
                                                                    new F2.b(null);
                                                                    synchronized (f.class) {
                                                                        if (f1098g >= 2) {
                                                                            z3 = true;
                                                                        } else {
                                                                            z3 = false;
                                                                        }
                                                                    }
                                                                    if (z3) {
                                                                        Log.v("DynamiteModule", "Dynamite loader version >= 2, using loadModule2NoCrashUtils");
                                                                        s7 = nVar.t(new F2.b(applicationContext2), str, i7, new F2.b(cursor2));
                                                                    } else {
                                                                        Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to loadModule2");
                                                                        s7 = nVar.s(new F2.b(applicationContext2), str, i7, new F2.b(cursor2));
                                                                    }
                                                                    Context context3 = (Context) F2.b.s(s7);
                                                                    if (context3 != null) {
                                                                        fVar = new f(context3);
                                                                    } else {
                                                                        throw new Exception("Failed to get module context");
                                                                    }
                                                                } else {
                                                                    throw new Exception("No result cursor");
                                                                }
                                                            } else {
                                                                throw new Exception("DynamiteLoaderV2 was not cached.");
                                                            }
                                                        } else {
                                                            StringBuilder sb4 = new StringBuilder(String.valueOf(str).length() + 40 + String.valueOf(i7).length());
                                                            sb4.append("Selected remote version of ");
                                                            sb4.append(str);
                                                            sb4.append(", version >= ");
                                                            sb4.append(i7);
                                                            Log.i("DynamiteModule", sb4.toString());
                                                            m h6 = h(context);
                                                            if (h6 != null) {
                                                                Parcel k6 = h6.k(h6.o(), 6);
                                                                int readInt = k6.readInt();
                                                                k6.recycle();
                                                                if (readInt >= 3) {
                                                                    k kVar3 = (k) threadLocal.get();
                                                                    if (kVar3 != null) {
                                                                        s6 = h6.v(new F2.b(context), str, i7, new F2.b(kVar3.f1109a));
                                                                    } else {
                                                                        throw new Exception("No cached result cursor holder");
                                                                    }
                                                                } else if (readInt == 2) {
                                                                    Log.w("DynamiteModule", "IDynamite loader version = 2");
                                                                    s6 = h6.t(new F2.b(context), str, i7);
                                                                } else {
                                                                    Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                                                                    s6 = h6.s(new F2.b(context), str, i7);
                                                                }
                                                                Object s8 = F2.b.s(s6);
                                                                if (s8 != null) {
                                                                    fVar = new f((Context) s8);
                                                                } else {
                                                                    throw new Exception("Failed to load remote module.");
                                                                }
                                                            } else {
                                                                throw new Exception("Failed to create IDynamiteLoader.");
                                                            }
                                                        }
                                                        return fVar;
                                                    }
                                                    throw new Exception("Failed to determine which loading route to use.");
                                                }
                                                throw new Exception("Remote loading disabled");
                                            } catch (Throwable th) {
                                                th = th;
                                                throw th;
                                            }
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                    }
                                } catch (b e7) {
                                    throw e7;
                                } catch (RemoteException e8) {
                                    e = e8;
                                    throw new Exception("Failed to load remote module.", e);
                                } catch (Throwable th3) {
                                    th = th3;
                                    throw new Exception("Failed to load remote module.", th);
                                }
                            } catch (b e9) {
                                throw e9;
                            } catch (RemoteException e10) {
                                e = e10;
                                throw new Exception("Failed to load remote module.", e);
                            } catch (Throwable th4) {
                                th = th4;
                                throw new Exception("Failed to load remote module.", th);
                            }
                        } else {
                            StringBuilder sb5 = new StringBuilder(String.valueOf(i10).length() + 36);
                            sb5.append("VersionPolicy returned invalid code:");
                            sb5.append(i10);
                            throw new Exception(sb5.toString());
                        }
                    }
                }
                int i11 = b6.f1090a;
                int i12 = b6.f1091b;
                StringBuilder sb6 = new StringBuilder(String.valueOf(str).length() + 46 + String.valueOf(i11).length() + 23 + String.valueOf(i12).length() + 1);
                sb6.append("No acceptable module ");
                sb6.append(str);
                sb6.append(" found. Local version is ");
                sb6.append(i11);
                sb6.append(" and remote version is ");
                sb6.append(i12);
                sb6.append(".");
                throw new Exception(sb6.toString());
            } finally {
                if (longValue == 0) {
                    j.remove();
                } else {
                    j.set(l4);
                }
                Cursor cursor3 = obj.f1109a;
                if (cursor3 != null) {
                    cursor3.close();
                }
                f1100i.set(kVar);
            }
        }
        throw new Exception("null application Context");
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x018e, code lost:
    
        if (r4 != false) goto L103;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int d(Context context, String str, boolean z3) {
        Field declaredField;
        Throwable th;
        RemoteException remoteException;
        int readInt;
        Cursor cursor;
        try {
            synchronized (f.class) {
                Boolean bool = f1095d;
                boolean z4 = true;
                Cursor cursor2 = null;
                if (bool == null) {
                    try {
                        declaredField = context.getApplicationContext().getClassLoader().loadClass(DynamiteModule$DynamiteLoaderClassLoader.class.getName()).getDeclaredField("sClassLoader");
                    } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException e5) {
                        String obj = e5.toString();
                        StringBuilder sb = new StringBuilder(obj.length() + 30);
                        sb.append("Failed to load module via V2: ");
                        sb.append(obj);
                        Log.w("DynamiteModule", sb.toString());
                        bool = Boolean.FALSE;
                    }
                    synchronized (declaredField.getDeclaringClass()) {
                        ClassLoader classLoader = (ClassLoader) declaredField.get(null);
                        if (classLoader == ClassLoader.getSystemClassLoader()) {
                            bool = Boolean.FALSE;
                        } else if (classLoader != null) {
                            try {
                                g(classLoader);
                            } catch (b unused) {
                            }
                            bool = Boolean.TRUE;
                        } else {
                            if (!e(context)) {
                                return 0;
                            }
                            if (!f1097f) {
                                Boolean bool2 = Boolean.TRUE;
                                if (!bool2.equals(null)) {
                                    try {
                                        int f2 = f(context, str, z3, true);
                                        String str2 = f1096e;
                                        if (str2 != null && !str2.isEmpty()) {
                                            ClassLoader j6 = h.j();
                                            if (j6 == null) {
                                                if (Build.VERSION.SDK_INT >= 29) {
                                                    a.b();
                                                    String str3 = f1096e;
                                                    v.g(str3);
                                                    j6 = a.a(ClassLoader.getSystemClassLoader(), str3);
                                                } else {
                                                    String str4 = f1096e;
                                                    v.g(str4);
                                                    j6 = new PathClassLoader(str4, ClassLoader.getSystemClassLoader());
                                                }
                                            }
                                            g(j6);
                                            declaredField.set(null, j6);
                                            f1095d = bool2;
                                            return f2;
                                        }
                                        return f2;
                                    } catch (b unused2) {
                                        declaredField.set(null, ClassLoader.getSystemClassLoader());
                                        bool = Boolean.FALSE;
                                    }
                                }
                            }
                            declaredField.set(null, ClassLoader.getSystemClassLoader());
                            bool = Boolean.FALSE;
                        }
                        f1095d = bool;
                    }
                }
                if (bool.booleanValue()) {
                    try {
                        return f(context, str, z3, false);
                    } catch (b e6) {
                        String message = e6.getMessage();
                        StringBuilder sb2 = new StringBuilder(String.valueOf(message).length() + 42);
                        sb2.append("Failed to retrieve remote module version: ");
                        sb2.append(message);
                        Log.w("DynamiteModule", sb2.toString());
                        return 0;
                    }
                }
                m h6 = h(context);
                try {
                    if (h6 == null) {
                        return 0;
                    }
                    try {
                        Parcel k6 = h6.k(h6.o(), 6);
                        int readInt2 = k6.readInt();
                        k6.recycle();
                        if (readInt2 >= 3) {
                            ThreadLocal threadLocal = f1100i;
                            k kVar = (k) threadLocal.get();
                            if (kVar != null && (cursor = kVar.f1109a) != null) {
                                return cursor.getInt(0);
                            }
                            Cursor cursor3 = (Cursor) F2.b.s(h6.u(new F2.b(context), str, z3, ((Long) j.get()).longValue()));
                            if (cursor3 != null) {
                                try {
                                    if (cursor3.moveToFirst()) {
                                        readInt = cursor3.getInt(0);
                                        if (readInt > 0) {
                                            k kVar2 = (k) threadLocal.get();
                                            if (kVar2 != null && kVar2.f1109a == null) {
                                                kVar2.f1109a = cursor3;
                                            } else {
                                                z4 = false;
                                            }
                                        }
                                        cursor2 = cursor3;
                                        if (cursor2 != null) {
                                            cursor2.close();
                                        }
                                    }
                                } catch (RemoteException e7) {
                                    remoteException = e7;
                                    cursor2 = cursor3;
                                    String message2 = remoteException.getMessage();
                                    StringBuilder sb3 = new StringBuilder(String.valueOf(message2).length() + 42);
                                    sb3.append("Failed to retrieve remote module version: ");
                                    sb3.append(message2);
                                    Log.w("DynamiteModule", sb3.toString());
                                    if (cursor2 == null) {
                                        return 0;
                                    }
                                    cursor2.close();
                                    return 0;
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
                            if (cursor3 == null) {
                                return 0;
                            }
                            cursor3.close();
                            return 0;
                        }
                        if (readInt2 == 2) {
                            Log.w("DynamiteModule", "IDynamite loader version = 2, no high precision latency measurement.");
                            F2.b bVar = new F2.b(context);
                            Parcel o6 = h6.o();
                            K2.h.b(o6, bVar);
                            o6.writeString(str);
                            o6.writeInt(z3 ? 1 : 0);
                            Parcel k7 = h6.k(o6, 5);
                            readInt = k7.readInt();
                            k7.recycle();
                        } else {
                            Log.w("DynamiteModule", "IDynamite loader version < 2, falling back to getModuleVersion2");
                            F2.b bVar2 = new F2.b(context);
                            Parcel o7 = h6.o();
                            K2.h.b(o7, bVar2);
                            o7.writeString(str);
                            o7.writeInt(z3 ? 1 : 0);
                            Parcel k8 = h6.k(o7, 3);
                            readInt = k8.readInt();
                            k8.recycle();
                        }
                        return readInt;
                    } catch (RemoteException e8) {
                        remoteException = e8;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
        } finally {
        }
    }

    public static boolean e(Context context) {
        int i6;
        ApplicationInfo applicationInfo;
        Boolean bool = Boolean.TRUE;
        if (bool.equals(null) || bool.equals(f1099h)) {
            return true;
        }
        boolean z3 = false;
        if (f1099h == null) {
            PackageManager packageManager = context.getPackageManager();
            if (Build.VERSION.SDK_INT >= 29) {
                i6 = 268435456;
            } else {
                i6 = 0;
            }
            ProviderInfo resolveContentProvider = packageManager.resolveContentProvider("com.google.android.gms.chimera", i6);
            if (s2.f.f12779b.c(context, 10000000) == 0 && resolveContentProvider != null && "com.google.android.gms".equals(resolveContentProvider.packageName)) {
                z3 = true;
            }
            f1099h = Boolean.valueOf(z3);
            if (z3 && (applicationInfo = resolveContentProvider.applicationInfo) != null && (applicationInfo.flags & 129) == 0) {
                Log.i("DynamiteModule", "Non-system-image GmsCore APK, forcing V1");
                f1097f = true;
            }
        }
        if (!z3) {
            Log.e("DynamiteModule", "Invalid GmsCore APK, remote loading disabled.");
        }
        return z3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0137, code lost:
    
        if (r6 != false) goto L92;
     */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00e7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int f(Context context, String str, boolean z3, boolean z4) {
        Exception exc;
        Throwable th;
        Cursor query;
        MatrixCursor matrixCursor;
        boolean z6;
        MatrixCursor matrixCursor2 = null;
        try {
            try {
                long longValue = ((Long) j.get()).longValue();
                String str2 = "api_force_staging";
                boolean z7 = true;
                if (true != z3) {
                    str2 = "api";
                }
                Uri build = new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").path(str2).appendPath(str).appendQueryParameter("requestStartUptime", String.valueOf(longValue)).build();
                ContentProviderClient acquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(build);
                boolean z8 = false;
                if (acquireUnstableContentProviderClient != null) {
                    try {
                        query = acquireUnstableContentProviderClient.query(build, null, null, null, null);
                    } catch (RemoteException unused) {
                    } catch (Throwable th2) {
                        acquireUnstableContentProviderClient.release();
                        throw th2;
                    }
                    if (query != null) {
                        try {
                            int count = query.getCount();
                            int columnCount = query.getColumnCount();
                            matrixCursor = new MatrixCursor(query.getColumnNames(), count);
                            for (int i6 = 0; i6 < count; i6++) {
                                if (query.moveToPosition(i6)) {
                                    Object[] objArr = new Object[columnCount];
                                    for (int i7 = 0; i7 < columnCount; i7++) {
                                        int type = query.getType(i7);
                                        if (type != 0) {
                                            if (type != 1) {
                                                if (type != 2) {
                                                    if (type != 3) {
                                                        if (type == 4) {
                                                            objArr[i7] = query.getBlob(i7);
                                                        } else {
                                                            throw new RemoteException("Unknown column type");
                                                        }
                                                    } else {
                                                        objArr[i7] = query.getString(i7);
                                                    }
                                                } else {
                                                    objArr[i7] = Double.valueOf(query.getDouble(i7));
                                                }
                                            } else {
                                                objArr[i7] = Long.valueOf(query.getLong(i7));
                                            }
                                        } else {
                                            objArr[i7] = null;
                                        }
                                    }
                                    matrixCursor.addRow(objArr);
                                } else {
                                    throw new RemoteException("Cursor read incomplete (ContentProvider dead?)");
                                }
                            }
                            query.close();
                            acquireUnstableContentProviderClient.release();
                            if (matrixCursor != null) {
                                try {
                                    if (matrixCursor.moveToFirst()) {
                                        int i8 = matrixCursor.getInt(0);
                                        if (i8 > 0) {
                                            synchronized (f.class) {
                                                try {
                                                    f1096e = matrixCursor.getString(2);
                                                    int columnIndex = matrixCursor.getColumnIndex("loaderVersion");
                                                    if (columnIndex >= 0) {
                                                        f1098g = matrixCursor.getInt(columnIndex);
                                                    }
                                                    int columnIndex2 = matrixCursor.getColumnIndex("disableStandaloneDynamiteLoader2");
                                                    if (columnIndex2 >= 0) {
                                                        if (matrixCursor.getInt(columnIndex2) != 0) {
                                                            z6 = true;
                                                        } else {
                                                            z6 = false;
                                                        }
                                                        f1097f = z6;
                                                    } else {
                                                        z6 = false;
                                                    }
                                                } finally {
                                                }
                                            }
                                            k kVar = (k) f1100i.get();
                                            if (kVar != null && kVar.f1109a == null) {
                                                kVar.f1109a = matrixCursor;
                                            } else {
                                                z7 = false;
                                            }
                                            z8 = z6;
                                        }
                                        matrixCursor2 = matrixCursor;
                                        if (z4 && z8) {
                                            throw new Exception("forcing fallback to container DynamiteLoader impl");
                                        }
                                        if (matrixCursor2 != null) {
                                            matrixCursor2.close();
                                        }
                                        return i8;
                                    }
                                } catch (Exception e5) {
                                    exc = e5;
                                    if (!(exc instanceof b)) {
                                        String message = exc.getMessage();
                                        StringBuilder sb = new StringBuilder(String.valueOf(message).length() + 25);
                                        sb.append("V2 version check failed: ");
                                        sb.append(message);
                                        throw new Exception(sb.toString(), exc);
                                    }
                                    throw exc;
                                } catch (Throwable th3) {
                                    th = th3;
                                    matrixCursor2 = matrixCursor;
                                    if (matrixCursor2 != null) {
                                        matrixCursor2.close();
                                        throw th;
                                    }
                                    throw th;
                                }
                            }
                            Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                            throw new Exception("Failed to connect to dynamite module ContentResolver.");
                        } catch (Throwable th4) {
                            try {
                                query.close();
                                throw th4;
                            } catch (Throwable th5) {
                                th4.addSuppressed(th5);
                                throw th4;
                            }
                        }
                    }
                    acquireUnstableContentProviderClient.release();
                }
                matrixCursor = null;
                if (matrixCursor != null) {
                }
                Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                throw new Exception("Failed to connect to dynamite module ContentResolver.");
            } catch (Throwable th6) {
                th = th6;
            }
        } catch (Exception e6) {
            exc = e6;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [H2.a] */
    public static void g(ClassLoader classLoader) {
        try {
            n nVar = null;
            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.dynamiteloader.DynamiteLoaderV2").getConstructor(null).newInstance(null);
            if (iBinder != null) {
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoaderV2");
                if (queryLocalInterface instanceof n) {
                    nVar = (n) queryLocalInterface;
                } else {
                    nVar = new H2.a(iBinder, "com.google.android.gms.dynamite.IDynamiteLoaderV2", 2);
                }
            }
            f1103m = nVar;
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e5) {
            throw new Exception("Failed to instantiate dynamite loader", e5);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static m h(Context context) {
        m mVar;
        synchronized (f.class) {
            m mVar2 = f1102l;
            if (mVar2 != null) {
                return mVar2;
            }
            try {
                IBinder iBinder = (IBinder) context.createPackageContext("com.google.android.gms", 3).getClassLoader().loadClass("com.google.android.gms.chimera.container.DynamiteLoaderImpl").newInstance();
                if (iBinder == null) {
                    mVar = 0;
                } else {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoader");
                    if (queryLocalInterface instanceof m) {
                        mVar = (m) queryLocalInterface;
                    } else {
                        mVar = new H2.a(iBinder, "com.google.android.gms.dynamite.IDynamiteLoader", 2);
                    }
                }
                if (mVar != 0) {
                    f1102l = mVar;
                    return mVar;
                }
            } catch (Exception e5) {
                String message = e5.getMessage();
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
            return (IBinder) this.f1104a.getClassLoader().loadClass(str).newInstance();
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e5) {
            throw new Exception("Failed to instantiate module class: ".concat(str), e5);
        }
    }
}
