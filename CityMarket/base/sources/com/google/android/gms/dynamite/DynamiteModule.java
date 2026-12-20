package com.google.android.gms.dynamite;

import H5.o;
import android.content.ContentProviderClient;
import android.content.Context;
import android.content.pm.ApplicationInfo;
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
import androidx.annotation.NonNull;
import com.google.android.gms.common.util.DynamiteApi;
import com.huawei.hms.framework.common.ExceptionCode;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import p227o5.C3129f;
import p275r5.C3246o;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class DynamiteModule {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public static final f f17140d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public static final g f17141e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static Boolean f17142f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static String f17143g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f17144h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static int f17145i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static Boolean f17146j;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static B5.h f17150n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static B5.i f17151o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f17152a;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final ThreadLocal f17147k = new ThreadLocal();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final B5.f f17148l = new B5.f();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final com.google.android.gms.dynamite.b f17149m = new com.google.android.gms.dynamite.b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public static final c f17138b = new c();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public static final d f17139c = new d();

    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
    @DynamiteApi
    public static class DynamiteLoaderClassLoader {

        @NonNull
        public static ClassLoader sClassLoader;
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
    public static class a extends Exception {
        public /* synthetic */ a(String str, Throwable th, byte[] bArr) {
            super(str, th);
        }

        public /* synthetic */ a(String str, byte[] bArr) {
            super(str);
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
    public interface b {

        /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
        public interface a {
            int a(@NonNull Context context, @NonNull String str, boolean z10);

            int b(@NonNull Context context, @NonNull String str);
        }

        /* JADX INFO: renamed from: com.google.android.gms.dynamite.DynamiteModule$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
        public static class C0224b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f17153a = 0;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f17154b = 0;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f17155c = 0;
        }

        @NonNull
        C0224b a(@NonNull Context context, @NonNull String str, @NonNull a aVar);
    }

    static {
        new e();
        f17140d = new f();
        f17141e = new g();
        new h();
        new i();
        new com.google.android.gms.dynamite.a();
    }

    private DynamiteModule(Context context) {
        C3247p.h(context);
        this.f17152a = context;
    }

    public static int a(@NonNull Context context, @NonNull String str) {
        try {
            ClassLoader classLoader = context.getApplicationContext().getClassLoader();
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 61);
            sb2.append("com.google.android.gms.dynamite.descriptors.");
            sb2.append(str);
            sb2.append(".ModuleDescriptor");
            Class<?> clsLoadClass = classLoader.loadClass(sb2.toString());
            Field declaredField = clsLoadClass.getDeclaredField("MODULE_ID");
            Field declaredField2 = clsLoadClass.getDeclaredField("MODULE_VERSION");
            if (C3246o.a(declaredField.get(null), str)) {
                return declaredField2.getInt(null);
            }
            String strValueOf = String.valueOf(declaredField.get(null));
            StringBuilder sb3 = new StringBuilder(strValueOf.length() + 50 + String.valueOf(str).length() + 1);
            sb3.append("Module descriptor id '");
            sb3.append(strValueOf);
            sb3.append("' didn't match expected id '");
            sb3.append(str);
            sb3.append("'");
            Log.e("DynamiteModule", sb3.toString());
            return 0;
        } catch (ClassNotFoundException unused) {
            StringBuilder sb4 = new StringBuilder(String.valueOf(str).length() + 45);
            sb4.append("Local module descriptor class for ");
            sb4.append(str);
            sb4.append(" not found.");
            Log.w("DynamiteModule", sb4.toString());
            return 0;
        } catch (Exception e10) {
            Log.e("DynamiteModule", "Failed to load module descriptor class: ".concat(String.valueOf(e10.getMessage())));
            return 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0276 A[Catch: all -> 0x0187, a -> 0x018a, RemoteException -> 0x018d, TryCatch #7 {RemoteException -> 0x018d, a -> 0x018a, all -> 0x0187, blocks: (B:35:0x0101, B:41:0x010d, B:43:0x0114, B:44:0x0148, B:48:0x014e, B:50:0x0156, B:52:0x015a, B:53:0x0166, B:60:0x0173, B:68:0x01a3, B:70:0x01ab, B:71:0x01b2, B:72:0x01ba, B:67:0x0190, B:75:0x01bd, B:76:0x01be, B:77:0x01c6, B:78:0x01c7, B:79:0x01cf, B:82:0x01d2, B:83:0x01d3, B:85:0x020a, B:87:0x021d, B:89:0x0225, B:95:0x025e, B:97:0x0264, B:98:0x026d, B:99:0x0275, B:90:0x0234, B:91:0x023c, B:93:0x023f, B:94:0x024f, B:100:0x0276, B:101:0x027e, B:102:0x027f, B:103:0x0287, B:109:0x0294, B:45:0x0149, B:46:0x014b, B:36:0x0102, B:38:0x0108, B:39:0x010a, B:106:0x028a, B:107:0x0292, B:54:0x0167, B:58:0x0170), top: B:155:0x0101, inners: #0, #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:102:0x027f A[Catch: all -> 0x0187, a -> 0x018a, RemoteException -> 0x018d, TryCatch #7 {RemoteException -> 0x018d, a -> 0x018a, all -> 0x0187, blocks: (B:35:0x0101, B:41:0x010d, B:43:0x0114, B:44:0x0148, B:48:0x014e, B:50:0x0156, B:52:0x015a, B:53:0x0166, B:60:0x0173, B:68:0x01a3, B:70:0x01ab, B:71:0x01b2, B:72:0x01ba, B:67:0x0190, B:75:0x01bd, B:76:0x01be, B:77:0x01c6, B:78:0x01c7, B:79:0x01cf, B:82:0x01d2, B:83:0x01d3, B:85:0x020a, B:87:0x021d, B:89:0x0225, B:95:0x025e, B:97:0x0264, B:98:0x026d, B:99:0x0275, B:90:0x0234, B:91:0x023c, B:93:0x023f, B:94:0x024f, B:100:0x0276, B:101:0x027e, B:102:0x027f, B:103:0x0287, B:109:0x0294, B:45:0x0149, B:46:0x014b, B:36:0x0102, B:38:0x0108, B:39:0x010a, B:106:0x028a, B:107:0x0292, B:54:0x0167, B:58:0x0170), top: B:155:0x0101, inners: #0, #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:106:0x028a A[Catch: all -> 0x0288, TRY_ENTER, TryCatch #5 {, blocks: (B:36:0x0102, B:38:0x0108, B:39:0x010a, B:106:0x028a, B:107:0x0292), top: B:151:0x0102, outer: #7 }] */
    /* JADX WARN: Code duplicated, block: B:124:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:125:0x0301  */
    /* JADX WARN: Code duplicated, block: B:128:0x030a  */
    /* JADX WARN: Code duplicated, block: B:133:0x031c A[Catch: all -> 0x00c4, TryCatch #3 {all -> 0x00c4, blocks: (B:5:0x0043, B:9:0x00ba, B:17:0x00c9, B:20:0x00cf, B:33:0x00fd, B:110:0x0295, B:111:0x029d, B:114:0x02a0, B:115:0x02a1, B:116:0x02a9, B:117:0x02aa, B:119:0x02d2, B:121:0x02e3, B:131:0x0313, B:132:0x031b, B:133:0x031c, B:134:0x033d, B:135:0x033e, B:136:0x038d), top: B:150:0x0043, inners: #7 }] */
    /* JADX WARN: Code duplicated, block: B:148:0x0149 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:151:0x0102 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x00cf A[Catch: all -> 0x00c4, TRY_LEAVE, TryCatch #3 {all -> 0x00c4, blocks: (B:5:0x0043, B:9:0x00ba, B:17:0x00c9, B:20:0x00cf, B:33:0x00fd, B:110:0x0295, B:111:0x029d, B:114:0x02a0, B:115:0x02a1, B:116:0x02a9, B:117:0x02aa, B:119:0x02d2, B:121:0x02e3, B:131:0x0313, B:132:0x031b, B:133:0x031c, B:134:0x033d, B:135:0x033e, B:136:0x038d), top: B:150:0x0043, inners: #7 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:24:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:27:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:30:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:32:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:38:0x0108 A[Catch: all -> 0x0288, TryCatch #5 {, blocks: (B:36:0x0102, B:38:0x0108, B:39:0x010a, B:106:0x028a, B:107:0x0292), top: B:151:0x0102, outer: #7 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x010d A[Catch: all -> 0x0187, a -> 0x018a, RemoteException -> 0x018d, TRY_ENTER, TryCatch #7 {RemoteException -> 0x018d, a -> 0x018a, all -> 0x0187, blocks: (B:35:0x0101, B:41:0x010d, B:43:0x0114, B:44:0x0148, B:48:0x014e, B:50:0x0156, B:52:0x015a, B:53:0x0166, B:60:0x0173, B:68:0x01a3, B:70:0x01ab, B:71:0x01b2, B:72:0x01ba, B:67:0x0190, B:75:0x01bd, B:76:0x01be, B:77:0x01c6, B:78:0x01c7, B:79:0x01cf, B:82:0x01d2, B:83:0x01d3, B:85:0x020a, B:87:0x021d, B:89:0x0225, B:95:0x025e, B:97:0x0264, B:98:0x026d, B:99:0x0275, B:90:0x0234, B:91:0x023c, B:93:0x023f, B:94:0x024f, B:100:0x0276, B:101:0x027e, B:102:0x027f, B:103:0x0287, B:109:0x0294, B:45:0x0149, B:46:0x014b, B:36:0x0102, B:38:0x0108, B:39:0x010a, B:106:0x028a, B:107:0x0292, B:54:0x0167, B:58:0x0170), top: B:155:0x0101, inners: #0, #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x0114 A[Catch: all -> 0x0187, a -> 0x018a, RemoteException -> 0x018d, TryCatch #7 {RemoteException -> 0x018d, a -> 0x018a, all -> 0x0187, blocks: (B:35:0x0101, B:41:0x010d, B:43:0x0114, B:44:0x0148, B:48:0x014e, B:50:0x0156, B:52:0x015a, B:53:0x0166, B:60:0x0173, B:68:0x01a3, B:70:0x01ab, B:71:0x01b2, B:72:0x01ba, B:67:0x0190, B:75:0x01bd, B:76:0x01be, B:77:0x01c6, B:78:0x01c7, B:79:0x01cf, B:82:0x01d2, B:83:0x01d3, B:85:0x020a, B:87:0x021d, B:89:0x0225, B:95:0x025e, B:97:0x0264, B:98:0x026d, B:99:0x0275, B:90:0x0234, B:91:0x023c, B:93:0x023f, B:94:0x024f, B:100:0x0276, B:101:0x027e, B:102:0x027f, B:103:0x0287, B:109:0x0294, B:45:0x0149, B:46:0x014b, B:36:0x0102, B:38:0x0108, B:39:0x010a, B:106:0x028a, B:107:0x0292, B:54:0x0167, B:58:0x0170), top: B:155:0x0101, inners: #0, #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x014e A[Catch: all -> 0x0187, a -> 0x018a, RemoteException -> 0x018d, TRY_ENTER, TryCatch #7 {RemoteException -> 0x018d, a -> 0x018a, all -> 0x0187, blocks: (B:35:0x0101, B:41:0x010d, B:43:0x0114, B:44:0x0148, B:48:0x014e, B:50:0x0156, B:52:0x015a, B:53:0x0166, B:60:0x0173, B:68:0x01a3, B:70:0x01ab, B:71:0x01b2, B:72:0x01ba, B:67:0x0190, B:75:0x01bd, B:76:0x01be, B:77:0x01c6, B:78:0x01c7, B:79:0x01cf, B:82:0x01d2, B:83:0x01d3, B:85:0x020a, B:87:0x021d, B:89:0x0225, B:95:0x025e, B:97:0x0264, B:98:0x026d, B:99:0x0275, B:90:0x0234, B:91:0x023c, B:93:0x023f, B:94:0x024f, B:100:0x0276, B:101:0x027e, B:102:0x027f, B:103:0x0287, B:109:0x0294, B:45:0x0149, B:46:0x014b, B:36:0x0102, B:38:0x0108, B:39:0x010a, B:106:0x028a, B:107:0x0292, B:54:0x0167, B:58:0x0170), top: B:155:0x0101, inners: #0, #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x01c7 A[Catch: all -> 0x0187, a -> 0x018a, RemoteException -> 0x018d, TryCatch #7 {RemoteException -> 0x018d, a -> 0x018a, all -> 0x0187, blocks: (B:35:0x0101, B:41:0x010d, B:43:0x0114, B:44:0x0148, B:48:0x014e, B:50:0x0156, B:52:0x015a, B:53:0x0166, B:60:0x0173, B:68:0x01a3, B:70:0x01ab, B:71:0x01b2, B:72:0x01ba, B:67:0x0190, B:75:0x01bd, B:76:0x01be, B:77:0x01c6, B:78:0x01c7, B:79:0x01cf, B:82:0x01d2, B:83:0x01d3, B:85:0x020a, B:87:0x021d, B:89:0x0225, B:95:0x025e, B:97:0x0264, B:98:0x026d, B:99:0x0275, B:90:0x0234, B:91:0x023c, B:93:0x023f, B:94:0x024f, B:100:0x0276, B:101:0x027e, B:102:0x027f, B:103:0x0287, B:109:0x0294, B:45:0x0149, B:46:0x014b, B:36:0x0102, B:38:0x0108, B:39:0x010a, B:106:0x028a, B:107:0x0292, B:54:0x0167, B:58:0x0170), top: B:155:0x0101, inners: #0, #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x01d3 A[Catch: all -> 0x0187, a -> 0x018a, RemoteException -> 0x018d, TryCatch #7 {RemoteException -> 0x018d, a -> 0x018a, all -> 0x0187, blocks: (B:35:0x0101, B:41:0x010d, B:43:0x0114, B:44:0x0148, B:48:0x014e, B:50:0x0156, B:52:0x015a, B:53:0x0166, B:60:0x0173, B:68:0x01a3, B:70:0x01ab, B:71:0x01b2, B:72:0x01ba, B:67:0x0190, B:75:0x01bd, B:76:0x01be, B:77:0x01c6, B:78:0x01c7, B:79:0x01cf, B:82:0x01d2, B:83:0x01d3, B:85:0x020a, B:87:0x021d, B:89:0x0225, B:95:0x025e, B:97:0x0264, B:98:0x026d, B:99:0x0275, B:90:0x0234, B:91:0x023c, B:93:0x023f, B:94:0x024f, B:100:0x0276, B:101:0x027e, B:102:0x027f, B:103:0x0287, B:109:0x0294, B:45:0x0149, B:46:0x014b, B:36:0x0102, B:38:0x0108, B:39:0x010a, B:106:0x028a, B:107:0x0292, B:54:0x0167, B:58:0x0170), top: B:155:0x0101, inners: #0, #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x020a A[Catch: all -> 0x0187, a -> 0x018a, RemoteException -> 0x018d, TryCatch #7 {RemoteException -> 0x018d, a -> 0x018a, all -> 0x0187, blocks: (B:35:0x0101, B:41:0x010d, B:43:0x0114, B:44:0x0148, B:48:0x014e, B:50:0x0156, B:52:0x015a, B:53:0x0166, B:60:0x0173, B:68:0x01a3, B:70:0x01ab, B:71:0x01b2, B:72:0x01ba, B:67:0x0190, B:75:0x01bd, B:76:0x01be, B:77:0x01c6, B:78:0x01c7, B:79:0x01cf, B:82:0x01d2, B:83:0x01d3, B:85:0x020a, B:87:0x021d, B:89:0x0225, B:95:0x025e, B:97:0x0264, B:98:0x026d, B:99:0x0275, B:90:0x0234, B:91:0x023c, B:93:0x023f, B:94:0x024f, B:100:0x0276, B:101:0x027e, B:102:0x027f, B:103:0x0287, B:109:0x0294, B:45:0x0149, B:46:0x014b, B:36:0x0102, B:38:0x0108, B:39:0x010a, B:106:0x028a, B:107:0x0292, B:54:0x0167, B:58:0x0170), top: B:155:0x0101, inners: #0, #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x021d A[Catch: all -> 0x0187, a -> 0x018a, RemoteException -> 0x018d, TryCatch #7 {RemoteException -> 0x018d, a -> 0x018a, all -> 0x0187, blocks: (B:35:0x0101, B:41:0x010d, B:43:0x0114, B:44:0x0148, B:48:0x014e, B:50:0x0156, B:52:0x015a, B:53:0x0166, B:60:0x0173, B:68:0x01a3, B:70:0x01ab, B:71:0x01b2, B:72:0x01ba, B:67:0x0190, B:75:0x01bd, B:76:0x01be, B:77:0x01c6, B:78:0x01c7, B:79:0x01cf, B:82:0x01d2, B:83:0x01d3, B:85:0x020a, B:87:0x021d, B:89:0x0225, B:95:0x025e, B:97:0x0264, B:98:0x026d, B:99:0x0275, B:90:0x0234, B:91:0x023c, B:93:0x023f, B:94:0x024f, B:100:0x0276, B:101:0x027e, B:102:0x027f, B:103:0x0287, B:109:0x0294, B:45:0x0149, B:46:0x014b, B:36:0x0102, B:38:0x0108, B:39:0x010a, B:106:0x028a, B:107:0x0292, B:54:0x0167, B:58:0x0170), top: B:155:0x0101, inners: #0, #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x0225 A[Catch: all -> 0x0187, a -> 0x018a, RemoteException -> 0x018d, TryCatch #7 {RemoteException -> 0x018d, a -> 0x018a, all -> 0x0187, blocks: (B:35:0x0101, B:41:0x010d, B:43:0x0114, B:44:0x0148, B:48:0x014e, B:50:0x0156, B:52:0x015a, B:53:0x0166, B:60:0x0173, B:68:0x01a3, B:70:0x01ab, B:71:0x01b2, B:72:0x01ba, B:67:0x0190, B:75:0x01bd, B:76:0x01be, B:77:0x01c6, B:78:0x01c7, B:79:0x01cf, B:82:0x01d2, B:83:0x01d3, B:85:0x020a, B:87:0x021d, B:89:0x0225, B:95:0x025e, B:97:0x0264, B:98:0x026d, B:99:0x0275, B:90:0x0234, B:91:0x023c, B:93:0x023f, B:94:0x024f, B:100:0x0276, B:101:0x027e, B:102:0x027f, B:103:0x0287, B:109:0x0294, B:45:0x0149, B:46:0x014b, B:36:0x0102, B:38:0x0108, B:39:0x010a, B:106:0x028a, B:107:0x0292, B:54:0x0167, B:58:0x0170), top: B:155:0x0101, inners: #0, #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x0234 A[Catch: all -> 0x0187, a -> 0x018a, RemoteException -> 0x018d, TryCatch #7 {RemoteException -> 0x018d, a -> 0x018a, all -> 0x0187, blocks: (B:35:0x0101, B:41:0x010d, B:43:0x0114, B:44:0x0148, B:48:0x014e, B:50:0x0156, B:52:0x015a, B:53:0x0166, B:60:0x0173, B:68:0x01a3, B:70:0x01ab, B:71:0x01b2, B:72:0x01ba, B:67:0x0190, B:75:0x01bd, B:76:0x01be, B:77:0x01c6, B:78:0x01c7, B:79:0x01cf, B:82:0x01d2, B:83:0x01d3, B:85:0x020a, B:87:0x021d, B:89:0x0225, B:95:0x025e, B:97:0x0264, B:98:0x026d, B:99:0x0275, B:90:0x0234, B:91:0x023c, B:93:0x023f, B:94:0x024f, B:100:0x0276, B:101:0x027e, B:102:0x027f, B:103:0x0287, B:109:0x0294, B:45:0x0149, B:46:0x014b, B:36:0x0102, B:38:0x0108, B:39:0x010a, B:106:0x028a, B:107:0x0292, B:54:0x0167, B:58:0x0170), top: B:155:0x0101, inners: #0, #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x023d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:93:0x023f A[Catch: all -> 0x0187, a -> 0x018a, RemoteException -> 0x018d, TryCatch #7 {RemoteException -> 0x018d, a -> 0x018a, all -> 0x0187, blocks: (B:35:0x0101, B:41:0x010d, B:43:0x0114, B:44:0x0148, B:48:0x014e, B:50:0x0156, B:52:0x015a, B:53:0x0166, B:60:0x0173, B:68:0x01a3, B:70:0x01ab, B:71:0x01b2, B:72:0x01ba, B:67:0x0190, B:75:0x01bd, B:76:0x01be, B:77:0x01c6, B:78:0x01c7, B:79:0x01cf, B:82:0x01d2, B:83:0x01d3, B:85:0x020a, B:87:0x021d, B:89:0x0225, B:95:0x025e, B:97:0x0264, B:98:0x026d, B:99:0x0275, B:90:0x0234, B:91:0x023c, B:93:0x023f, B:94:0x024f, B:100:0x0276, B:101:0x027e, B:102:0x027f, B:103:0x0287, B:109:0x0294, B:45:0x0149, B:46:0x014b, B:36:0x0102, B:38:0x0108, B:39:0x010a, B:106:0x028a, B:107:0x0292, B:54:0x0167, B:58:0x0170), top: B:155:0x0101, inners: #0, #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x024f A[Catch: all -> 0x0187, a -> 0x018a, RemoteException -> 0x018d, TryCatch #7 {RemoteException -> 0x018d, a -> 0x018a, all -> 0x0187, blocks: (B:35:0x0101, B:41:0x010d, B:43:0x0114, B:44:0x0148, B:48:0x014e, B:50:0x0156, B:52:0x015a, B:53:0x0166, B:60:0x0173, B:68:0x01a3, B:70:0x01ab, B:71:0x01b2, B:72:0x01ba, B:67:0x0190, B:75:0x01bd, B:76:0x01be, B:77:0x01c6, B:78:0x01c7, B:79:0x01cf, B:82:0x01d2, B:83:0x01d3, B:85:0x020a, B:87:0x021d, B:89:0x0225, B:95:0x025e, B:97:0x0264, B:98:0x026d, B:99:0x0275, B:90:0x0234, B:91:0x023c, B:93:0x023f, B:94:0x024f, B:100:0x0276, B:101:0x027e, B:102:0x027f, B:103:0x0287, B:109:0x0294, B:45:0x0149, B:46:0x014b, B:36:0x0102, B:38:0x0108, B:39:0x010a, B:106:0x028a, B:107:0x0292, B:54:0x0167, B:58:0x0170), top: B:155:0x0101, inners: #0, #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x0264 A[Catch: all -> 0x0187, a -> 0x018a, RemoteException -> 0x018d, TryCatch #7 {RemoteException -> 0x018d, a -> 0x018a, all -> 0x0187, blocks: (B:35:0x0101, B:41:0x010d, B:43:0x0114, B:44:0x0148, B:48:0x014e, B:50:0x0156, B:52:0x015a, B:53:0x0166, B:60:0x0173, B:68:0x01a3, B:70:0x01ab, B:71:0x01b2, B:72:0x01ba, B:67:0x0190, B:75:0x01bd, B:76:0x01be, B:77:0x01c6, B:78:0x01c7, B:79:0x01cf, B:82:0x01d2, B:83:0x01d3, B:85:0x020a, B:87:0x021d, B:89:0x0225, B:95:0x025e, B:97:0x0264, B:98:0x026d, B:99:0x0275, B:90:0x0234, B:91:0x023c, B:93:0x023f, B:94:0x024f, B:100:0x0276, B:101:0x027e, B:102:0x027f, B:103:0x0287, B:109:0x0294, B:45:0x0149, B:46:0x014b, B:36:0x0102, B:38:0x0108, B:39:0x010a, B:106:0x028a, B:107:0x0292, B:54:0x0167, B:58:0x0170), top: B:155:0x0101, inners: #0, #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x026d A[Catch: all -> 0x0187, a -> 0x018a, RemoteException -> 0x018d, TryCatch #7 {RemoteException -> 0x018d, a -> 0x018a, all -> 0x0187, blocks: (B:35:0x0101, B:41:0x010d, B:43:0x0114, B:44:0x0148, B:48:0x014e, B:50:0x0156, B:52:0x015a, B:53:0x0166, B:60:0x0173, B:68:0x01a3, B:70:0x01ab, B:71:0x01b2, B:72:0x01ba, B:67:0x0190, B:75:0x01bd, B:76:0x01be, B:77:0x01c6, B:78:0x01c7, B:79:0x01cf, B:82:0x01d2, B:83:0x01d3, B:85:0x020a, B:87:0x021d, B:89:0x0225, B:95:0x025e, B:97:0x0264, B:98:0x026d, B:99:0x0275, B:90:0x0234, B:91:0x023c, B:93:0x023f, B:94:0x024f, B:100:0x0276, B:101:0x027e, B:102:0x027f, B:103:0x0287, B:109:0x0294, B:45:0x0149, B:46:0x014b, B:36:0x0102, B:38:0x0108, B:39:0x010a, B:106:0x028a, B:107:0x0292, B:54:0x0167, B:58:0x0170), top: B:155:0x0101, inners: #0, #5, #6 }] */
    @NonNull
    public static DynamiteModule c(@NonNull Context context, @NonNull b bVar, @NonNull String str) throws a {
        DynamiteModule dynamiteModule;
        Cursor cursor;
        int i10;
        Boolean bool;
        B5.h hVarH;
        int i11;
        A5.b bVarT3;
        Object objT3;
        B5.g gVar;
        B5.i iVar;
        B5.g gVar2;
        boolean z10;
        A5.b bVarT4;
        Cursor cursor2;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            throw new a("null application Context", null);
        }
        ThreadLocal threadLocal = f17147k;
        B5.g gVar3 = (B5.g) threadLocal.get();
        B5.g gVar4 = new B5.g(null);
        threadLocal.set(gVar4);
        B5.f fVar = f17148l;
        Long l9 = (Long) fVar.get();
        long jLongValue = l9.longValue();
        try {
            fVar.set(Long.valueOf(SystemClock.uptimeMillis()));
            b.C0224b c0224bA = bVar.a(context, str, f17149m);
            int i12 = c0224bA.f17153a;
            int i13 = c0224bA.f17154b;
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 26 + String.valueOf(i12).length() + 19 + String.valueOf(str).length() + 1 + String.valueOf(i13).length());
            sb2.append("Considering local module ");
            sb2.append(str);
            sb2.append(":");
            sb2.append(i12);
            sb2.append(" and remote module ");
            sb2.append(str);
            sb2.append(":");
            sb2.append(i13);
            Log.i("DynamiteModule", sb2.toString());
            int i14 = c0224bA.f17155c;
            if (i14 != 0) {
                if (i14 != -1) {
                    if (i14 == 1 || c0224bA.f17154b != 0) {
                        if (i14 == -1) {
                            Log.i("DynamiteModule", "Selected local version of ".concat(String.valueOf(str)));
                            DynamiteModule dynamiteModule2 = new DynamiteModule(applicationContext);
                            if (jLongValue == 0) {
                                fVar.remove();
                            } else {
                                fVar.set(l9);
                            }
                            cursor2 = gVar4.f364a;
                            if (cursor2 != null) {
                                cursor2.close();
                            }
                            threadLocal.set(gVar3);
                            return dynamiteModule2;
                        }
                        if (i14 == 1) {
                            StringBuilder sb3 = new StringBuilder(String.valueOf(i14).length() + 36);
                            sb3.append("VersionPolicy returned invalid code:");
                            sb3.append(i14);
                            throw new a(sb3.toString(), null);
                        }
                        try {
                            i10 = c0224bA.f17154b;
                            try {
                                synchronized (DynamiteModule.class) {
                                    if (e(context)) {
                                        throw new a("Remote loading disabled", null);
                                    }
                                    bool = f17142f;
                                }
                                if (bool != null) {
                                    throw new a("Failed to determine which loading route to use.", null);
                                }
                                if (bool.booleanValue()) {
                                    StringBuilder sb4 = new StringBuilder(String.valueOf(str).length() + 40 + String.valueOf(i10).length());
                                    sb4.append("Selected remote version of ");
                                    sb4.append(str);
                                    sb4.append(", version >= ");
                                    sb4.append(i10);
                                    Log.i("DynamiteModule", sb4.toString());
                                    synchronized (DynamiteModule.class) {
                                        iVar = f17151o;
                                    }
                                    if (iVar != null) {
                                        throw new a("DynamiteLoaderV2 was not cached.", null);
                                    }
                                    gVar2 = (B5.g) threadLocal.get();
                                    if (gVar2 != null || gVar2.f364a == null) {
                                        throw new a("No result cursor", null);
                                    }
                                    Context applicationContext2 = context.getApplicationContext();
                                    Cursor cursor3 = gVar2.f364a;
                                    A5.c.U3(null);
                                    synchronized (DynamiteModule.class) {
                                        z10 = f17145i >= 2;
                                    }
                                    if (z10) {
                                        Log.v("DynamiteModule", "Dynamite loader version >= 2, using loadModule2NoCrashUtils");
                                        bVarT4 = iVar.U3(A5.c.U3(applicationContext2), str, i10, A5.c.U3(cursor3));
                                    } else {
                                        Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to loadModule2");
                                        bVarT4 = iVar.T3(A5.c.U3(applicationContext2), str, i10, A5.c.U3(cursor3));
                                    }
                                    Context context2 = (Context) A5.c.T3(bVarT4);
                                    if (context2 == null) {
                                        throw new a("Failed to get module context", null);
                                    }
                                    dynamiteModule = new DynamiteModule(context2);
                                } else {
                                    StringBuilder sb5 = new StringBuilder(String.valueOf(str).length() + 40 + String.valueOf(i10).length());
                                    sb5.append("Selected remote version of ");
                                    sb5.append(str);
                                    sb5.append(", version >= ");
                                    sb5.append(i10);
                                    Log.i("DynamiteModule", sb5.toString());
                                    hVarH = h(context);
                                    if (hVarH != null) {
                                        throw new a("Failed to create IDynamiteLoader.", null);
                                    }
                                    Parcel parcelL = hVarH.l(6, hVarH.M3());
                                    i11 = parcelL.readInt();
                                    parcelL.recycle();
                                    if (i11 >= 3) {
                                        gVar = (B5.g) threadLocal.get();
                                        if (gVar != null) {
                                            throw new a("No cached result cursor holder", null);
                                        }
                                        bVarT3 = hVarH.V3(A5.c.U3(context), str, i10, A5.c.U3(gVar.f364a));
                                    } else if (i11 == 2) {
                                        Log.w("DynamiteModule", "IDynamite loader version = 2");
                                        bVarT3 = hVarH.U3(A5.c.U3(context), str, i10);
                                    } else {
                                        Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                                        bVarT3 = hVarH.T3(A5.c.U3(context), str, i10);
                                    }
                                    objT3 = A5.c.T3(bVarT3);
                                    if (objT3 != null) {
                                        throw new a("Failed to load remote module.", null);
                                    }
                                    dynamiteModule = new DynamiteModule((Context) objT3);
                                }
                                if (jLongValue == 0) {
                                    f17148l.remove();
                                } else {
                                    f17148l.set(l9);
                                }
                                cursor = gVar4.f364a;
                                if (cursor != null) {
                                    cursor.close();
                                }
                                f17147k.set(gVar3);
                                return dynamiteModule;
                            } catch (RemoteException e10) {
                                throw new a("Failed to load remote module.", e10, null);
                            } catch (a e11) {
                                throw e11;
                            } catch (Throwable th) {
                                throw new a("Failed to load remote module.", th, null);
                            }
                        } catch (a e12) {
                            String message = e12.getMessage();
                            StringBuilder sb6 = new StringBuilder(String.valueOf(message).length() + 30);
                            sb6.append("Failed to load remote module: ");
                            sb6.append(message);
                            Log.w("DynamiteModule", sb6.toString());
                            int i15 = c0224bA.f17153a;
                            if (i15 == 0 || bVar.a(context, str, new j(i15, 0)).f17155c != -1) {
                                throw new a("Remote load failed. No local fallback found.", e12, null);
                            }
                            Log.i("DynamiteModule", "Selected local version of ".concat(String.valueOf(str)));
                            dynamiteModule = new DynamiteModule(applicationContext);
                        }
                    }
                } else if (c0224bA.f17153a != 0) {
                    i14 = -1;
                    if (i14 == 1) {
                    }
                    if (i14 == -1) {
                        Log.i("DynamiteModule", "Selected local version of ".concat(String.valueOf(str)));
                        DynamiteModule dynamiteModule3 = new DynamiteModule(applicationContext);
                        if (jLongValue == 0) {
                            fVar.remove();
                        } else {
                            fVar.set(l9);
                        }
                        cursor2 = gVar4.f364a;
                        if (cursor2 != null) {
                            cursor2.close();
                        }
                        threadLocal.set(gVar3);
                        return dynamiteModule3;
                    }
                    if (i14 == 1) {
                        StringBuilder sb7 = new StringBuilder(String.valueOf(i14).length() + 36);
                        sb7.append("VersionPolicy returned invalid code:");
                        sb7.append(i14);
                        throw new a(sb7.toString(), null);
                    }
                    i10 = c0224bA.f17154b;
                    synchronized (DynamiteModule.class) {
                        if (e(context)) {
                            throw new a("Remote loading disabled", null);
                        }
                        bool = f17142f;
                        if (bool != null) {
                            throw new a("Failed to determine which loading route to use.", null);
                        }
                        if (bool.booleanValue()) {
                            StringBuilder sb8 = new StringBuilder(String.valueOf(str).length() + 40 + String.valueOf(i10).length());
                            sb8.append("Selected remote version of ");
                            sb8.append(str);
                            sb8.append(", version >= ");
                            sb8.append(i10);
                            Log.i("DynamiteModule", sb8.toString());
                            synchronized (DynamiteModule.class) {
                                iVar = f17151o;
                                if (iVar != null) {
                                    throw new a("DynamiteLoaderV2 was not cached.", null);
                                }
                                gVar2 = (B5.g) threadLocal.get();
                                if (gVar2 != null) {
                                }
                                throw new a("No result cursor", null);
                            }
                        }
                        StringBuilder sb9 = new StringBuilder(String.valueOf(str).length() + 40 + String.valueOf(i10).length());
                        sb9.append("Selected remote version of ");
                        sb9.append(str);
                        sb9.append(", version >= ");
                        sb9.append(i10);
                        Log.i("DynamiteModule", sb9.toString());
                        hVarH = h(context);
                        if (hVarH != null) {
                            throw new a("Failed to create IDynamiteLoader.", null);
                        }
                        Parcel parcelL2 = hVarH.l(6, hVarH.M3());
                        i11 = parcelL2.readInt();
                        parcelL2.recycle();
                        if (i11 >= 3) {
                            gVar = (B5.g) threadLocal.get();
                            if (gVar != null) {
                                throw new a("No cached result cursor holder", null);
                            }
                            bVarT3 = hVarH.V3(A5.c.U3(context), str, i10, A5.c.U3(gVar.f364a));
                        } else if (i11 == 2) {
                            Log.w("DynamiteModule", "IDynamite loader version = 2");
                            bVarT3 = hVarH.U3(A5.c.U3(context), str, i10);
                        } else {
                            Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                            bVarT3 = hVarH.T3(A5.c.U3(context), str, i10);
                        }
                        objT3 = A5.c.T3(bVarT3);
                        if (objT3 != null) {
                            throw new a("Failed to load remote module.", null);
                        }
                        dynamiteModule = new DynamiteModule((Context) objT3);
                        if (jLongValue == 0) {
                            f17148l.remove();
                        } else {
                            f17148l.set(l9);
                        }
                        cursor = gVar4.f364a;
                        if (cursor != null) {
                            cursor.close();
                        }
                        f17147k.set(gVar3);
                        return dynamiteModule;
                    }
                }
            }
            int i16 = c0224bA.f17153a;
            int i17 = c0224bA.f17154b;
            StringBuilder sb10 = new StringBuilder(String.valueOf(str).length() + 46 + String.valueOf(i16).length() + 23 + String.valueOf(i17).length() + 1);
            sb10.append("No acceptable module ");
            sb10.append(str);
            sb10.append(" found. Local version is ");
            sb10.append(i16);
            sb10.append(" and remote version is ");
            sb10.append(i17);
            sb10.append(".");
            throw new a(sb10.toString(), null);
        } catch (Throwable th2) {
            if (jLongValue == 0) {
                f17148l.remove();
            } else {
                f17148l.set(l9);
            }
            Cursor cursor4 = gVar4.f364a;
            if (cursor4 != null) {
                cursor4.close();
            }
            f17147k.set(gVar3);
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b3 A[Catch: all -> 0x003b, TryCatch #13 {all -> 0x003b, blocks: (B:10:0x002b, B:12:0x0037, B:52:0x00bc, B:17:0x0040, B:19:0x0047, B:21:0x004d, B:26:0x0053, B:28:0x0057, B:31:0x0060, B:33:0x0068, B:36:0x006f, B:43:0x009b, B:44:0x00a3, B:39:0x0076, B:41:0x007c, B:42:0x008d, B:47:0x00a6, B:50:0x00a9, B:51:0x00b3, B:18:0x0043), top: B:151:0x002b, inners: #0 }] */
    public static int d(@NonNull Context context, @NonNull String str, boolean z10) {
        Throwable th;
        RemoteException e10;
        int i10;
        Cursor cursor;
        try {
            synchronized (DynamiteModule.class) {
                Boolean bool = f17142f;
                boolean z11 = true;
                Cursor cursor2 = null;
                if (bool == null) {
                    try {
                        Field declaredField = context.getApplicationContext().getClassLoader().loadClass(DynamiteLoaderClassLoader.class.getName()).getDeclaredField("sClassLoader");
                        synchronized (declaredField.getDeclaringClass()) {
                            try {
                                ClassLoader classLoader = (ClassLoader) declaredField.get(null);
                                if (classLoader == ClassLoader.getSystemClassLoader()) {
                                    bool = Boolean.FALSE;
                                } else if (classLoader != null) {
                                    try {
                                        g(classLoader);
                                    } catch (a unused) {
                                    }
                                    bool = Boolean.TRUE;
                                } else {
                                    if (!e(context)) {
                                        return 0;
                                    }
                                    if (f17144h) {
                                        declaredField.set(null, ClassLoader.getSystemClassLoader());
                                        bool = Boolean.FALSE;
                                    } else {
                                        Boolean bool2 = Boolean.TRUE;
                                        if (bool2.equals(null)) {
                                            declaredField.set(null, ClassLoader.getSystemClassLoader());
                                            bool = Boolean.FALSE;
                                        } else {
                                            try {
                                                int iF = f(z10, true, str, context);
                                                String str2 = f17143g;
                                                if (str2 != null && !str2.isEmpty()) {
                                                    ClassLoader classLoaderA = B5.d.a();
                                                    if (classLoaderA == null) {
                                                        if (Build.VERSION.SDK_INT >= 29) {
                                                            B5.b.a();
                                                            String str3 = f17143g;
                                                            C3247p.h(str3);
                                                            classLoaderA = B5.a.a(ClassLoader.getSystemClassLoader(), str3);
                                                        } else {
                                                            String str4 = f17143g;
                                                            C3247p.h(str4);
                                                            classLoaderA = new B5.e(str4, ClassLoader.getSystemClassLoader());
                                                        }
                                                    }
                                                    g(classLoaderA);
                                                    declaredField.set(null, classLoaderA);
                                                    f17142f = bool2;
                                                    return iF;
                                                }
                                                return iF;
                                            } catch (a unused2) {
                                                declaredField.set(null, ClassLoader.getSystemClassLoader());
                                                bool = Boolean.FALSE;
                                            }
                                        }
                                    }
                                }
                                f17142f = bool;
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException e11) {
                        String string = e11.toString();
                        StringBuilder sb2 = new StringBuilder(string.length() + 30);
                        sb2.append("Failed to load module via V2: ");
                        sb2.append(string);
                        Log.w("DynamiteModule", sb2.toString());
                        bool = Boolean.FALSE;
                    }
                }
                if (bool.booleanValue()) {
                    try {
                        return f(z10, false, str, context);
                    } catch (a e12) {
                        String message = e12.getMessage();
                        StringBuilder sb3 = new StringBuilder(String.valueOf(message).length() + 42);
                        sb3.append("Failed to retrieve remote module version: ");
                        sb3.append(message);
                        Log.w("DynamiteModule", sb3.toString());
                        return 0;
                    }
                }
                B5.h hVarH = h(context);
                try {
                    if (hVarH == null) {
                        return 0;
                    }
                    try {
                        Parcel parcelL = hVarH.l(6, hVarH.M3());
                        int i11 = parcelL.readInt();
                        parcelL.recycle();
                        if (i11 >= 3) {
                            ThreadLocal threadLocal = f17147k;
                            B5.g gVar = (B5.g) threadLocal.get();
                            if (gVar != null && (cursor = gVar.f364a) != null) {
                                return cursor.getInt(0);
                            }
                            A5.c cVarU3 = A5.c.U3(context);
                            long jLongValue = ((Long) f17148l.get()).longValue();
                            Parcel parcelM3 = hVarH.M3();
                            o.b(parcelM3, cVarU3);
                            parcelM3.writeString(str);
                            parcelM3.writeInt(z10 ? 1 : 0);
                            parcelM3.writeLong(jLongValue);
                            Cursor cursor3 = (Cursor) A5.c.T3(p246p8.a.f(hVarH.l(7, parcelM3)));
                            if (cursor3 != null) {
                                try {
                                    if (cursor3.moveToFirst()) {
                                        i10 = cursor3.getInt(0);
                                        if (i10 > 0) {
                                            B5.g gVar2 = (B5.g) threadLocal.get();
                                            if (gVar2 == null || gVar2.f364a != null) {
                                                z11 = false;
                                            } else {
                                                gVar2.f364a = cursor3;
                                            }
                                            cursor2 = z11 ? null : cursor3;
                                        }
                                        if (cursor2 != null) {
                                            cursor2.close();
                                        }
                                    }
                                } catch (RemoteException e13) {
                                    e10 = e13;
                                    cursor2 = cursor3;
                                    String message2 = e10.getMessage();
                                    StringBuilder sb4 = new StringBuilder(String.valueOf(message2).length() + 42);
                                    sb4.append("Failed to retrieve remote module version: ");
                                    sb4.append(message2);
                                    Log.w("DynamiteModule", sb4.toString());
                                    if (cursor2 == null) {
                                        return 0;
                                    }
                                    cursor2.close();
                                    return 0;
                                } catch (Throwable th3) {
                                    th = th3;
                                    cursor2 = cursor3;
                                    if (cursor2 != null) {
                                        cursor2.close();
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
                        if (i11 == 2) {
                            Log.w("DynamiteModule", "IDynamite loader version = 2, no high precision latency measurement.");
                            A5.c cVarU4 = A5.c.U3(context);
                            Parcel parcelM4 = hVarH.M3();
                            o.b(parcelM4, cVarU4);
                            parcelM4.writeString(str);
                            parcelM4.writeInt(z10 ? 1 : 0);
                            Parcel parcelL2 = hVarH.l(5, parcelM4);
                            i10 = parcelL2.readInt();
                            parcelL2.recycle();
                        } else {
                            Log.w("DynamiteModule", "IDynamite loader version < 2, falling back to getModuleVersion2");
                            A5.c cVarU5 = A5.c.U3(context);
                            Parcel parcelM5 = hVarH.M3();
                            o.b(parcelM5, cVarU5);
                            parcelM5.writeString(str);
                            parcelM5.writeInt(z10 ? 1 : 0);
                            Parcel parcelL3 = hVarH.l(3, parcelM5);
                            i10 = parcelL3.readInt();
                            parcelL3.recycle();
                        }
                        return i10;
                    } catch (RemoteException e14) {
                        e10 = e14;
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            }
        } catch (Throwable th5) {
            try {
                C3247p.h(context);
            } catch (Exception e15) {
                Log.e("CrashUtils", "Error adding exception to DropBox!", e15);
            }
            throw th5;
        }
    }

    public static boolean e(Context context) {
        ApplicationInfo applicationInfo;
        Boolean bool = Boolean.TRUE;
        if (bool.equals(null) || bool.equals(f17146j)) {
            return true;
        }
        boolean z10 = false;
        if (f17146j == null) {
            ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider("com.google.android.gms.chimera", Build.VERSION.SDK_INT >= 29 ? 268435456 : 0);
            if (C3129f.f33903b.c(context, ExceptionCode.CRASH_EXCEPTION) == 0 && providerInfoResolveContentProvider != null && "com.google.android.gms".equals(providerInfoResolveContentProvider.packageName)) {
                z10 = true;
            }
            f17146j = Boolean.valueOf(z10);
            if (z10 && (applicationInfo = providerInfoResolveContentProvider.applicationInfo) != null && (applicationInfo.flags & 129) == 0) {
                Log.i("DynamiteModule", "Non-system-image GmsCore APK, forcing V1");
                f17144h = true;
            }
        }
        if (!z10) {
            Log.e("DynamiteModule", "Invalid GmsCore APK, remote loading disabled.");
        }
        return z10;
    }

    /* JADX WARN: Code duplicated, block: B:113:0x0196  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x0154: MOVE (r2 I:??[OBJECT, ARRAY]) = (r9 I:??[OBJECT, ARRAY]), block:B:100:0x0154 */
    public static int f(boolean z10, boolean z11, String str, Context context) throws Throwable {
        Cursor cursor;
        MatrixCursor matrixCursor;
        boolean z12;
        Cursor cursor2 = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        try {
            try {
                boolean z13 = true;
                Uri uriBuild = new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").path(true != z10 ? "api" : "api_force_staging").appendPath(str).appendQueryParameter("requestStartUptime", String.valueOf(((Long) f17148l.get()).longValue())).build();
                ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(uriBuild);
                boolean z14 = false;
                if (contentProviderClientAcquireUnstableContentProviderClient == null) {
                    matrixCursor = null;
                } else {
                    try {
                        Cursor cursorQuery = contentProviderClientAcquireUnstableContentProviderClient.query(uriBuild, null, null, null, null);
                        if (cursorQuery == null) {
                            contentProviderClientAcquireUnstableContentProviderClient.release();
                            matrixCursor = null;
                        } else {
                            try {
                                int count = cursorQuery.getCount();
                                int columnCount = cursorQuery.getColumnCount();
                                matrixCursor = new MatrixCursor(cursorQuery.getColumnNames(), count);
                                for (int i10 = 0; i10 < count; i10++) {
                                    if (!cursorQuery.moveToPosition(i10)) {
                                        throw new RemoteException("Cursor read incomplete (ContentProvider dead?)");
                                    }
                                    Object[] objArr4 = new Object[columnCount];
                                    for (int i11 = 0; i11 < columnCount; i11++) {
                                        int type = cursorQuery.getType(i11);
                                        if (type == 0) {
                                            objArr4[i11] = null;
                                        } else if (type == 1) {
                                            objArr4[i11] = Long.valueOf(cursorQuery.getLong(i11));
                                        } else if (type == 2) {
                                            objArr4[i11] = Double.valueOf(cursorQuery.getDouble(i11));
                                        } else if (type == 3) {
                                            objArr4[i11] = cursorQuery.getString(i11);
                                        } else {
                                            if (type != 4) {
                                                throw new RemoteException("Unknown column type");
                                            }
                                            objArr4[i11] = cursorQuery.getBlob(i11);
                                        }
                                    }
                                    matrixCursor.addRow(objArr4);
                                }
                                cursorQuery.close();
                                contentProviderClientAcquireUnstableContentProviderClient.release();
                            } catch (Throwable th) {
                                try {
                                    cursorQuery.close();
                                    throw th;
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                    throw th;
                                }
                            }
                        }
                    } catch (RemoteException unused) {
                    } catch (Throwable th3) {
                        contentProviderClientAcquireUnstableContentProviderClient.release();
                        throw th3;
                    }
                }
                if (matrixCursor != null) {
                    try {
                        if (matrixCursor.moveToFirst()) {
                            int i12 = matrixCursor.getInt(0);
                            if (i12 > 0) {
                                synchronized (DynamiteModule.class) {
                                    try {
                                        f17143g = matrixCursor.getString(2);
                                        int columnIndex = matrixCursor.getColumnIndex("loaderVersion");
                                        if (columnIndex >= 0) {
                                            f17145i = matrixCursor.getInt(columnIndex);
                                        }
                                        int columnIndex2 = matrixCursor.getColumnIndex("disableStandaloneDynamiteLoader2");
                                        if (columnIndex2 >= 0) {
                                            z12 = matrixCursor.getInt(columnIndex2) != 0;
                                            f17144h = z12;
                                        } else {
                                            z12 = false;
                                        }
                                    } catch (Throwable th4) {
                                        throw th4;
                                    }
                                }
                                B5.g gVar = (B5.g) f17147k.get();
                                if (gVar == null || gVar.f364a != null) {
                                    z13 = false;
                                } else {
                                    gVar.f364a = matrixCursor;
                                }
                                if (z13) {
                                    matrixCursor = null;
                                }
                                z14 = z12;
                            }
                            if (z11 && z14) {
                                throw new a("forcing fallback to container DynamiteLoader impl", objArr2 == true ? 1 : 0);
                            }
                            if (matrixCursor != null) {
                                matrixCursor.close();
                            }
                            return i12;
                        }
                    } catch (Exception e10) {
                        e = e10;
                        if (e instanceof a) {
                            throw e;
                        }
                        String message = e.getMessage();
                        StringBuilder sb2 = new StringBuilder(String.valueOf(message).length() + 25);
                        sb2.append("V2 version check failed: ");
                        sb2.append(message);
                        throw new a(sb2.toString(), e, objArr == true ? 1 : 0);
                    }
                }
                Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                throw new a("Failed to connect to dynamite module ContentResolver.", objArr3 == true ? 1 : 0);
            } catch (Throwable th5) {
                th = th5;
                cursor2 = cursor;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
        } catch (Exception e11) {
            e = e11;
        } catch (Throwable th6) {
            th = th6;
            if (cursor2 != null) {
                cursor2.close();
            }
            throw th;
        }
    }

    public static void g(ClassLoader classLoader) throws a {
        B5.i iVar;
        byte[] bArr = null;
        try {
            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.dynamiteloader.DynamiteLoaderV2").getConstructor(null).newInstance(null);
            if (iBinder == null) {
                iVar = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoaderV2");
                iVar = iInterfaceQueryLocalInterface instanceof B5.i ? (B5.i) iInterfaceQueryLocalInterface : new B5.i(iBinder);
            }
            f17151o = iVar;
        } catch (ClassNotFoundException e10) {
            e = e10;
            throw new a("Failed to instantiate dynamite loader", e, bArr);
        } catch (IllegalAccessException e11) {
            e = e11;
            throw new a("Failed to instantiate dynamite loader", e, bArr);
        } catch (InstantiationException e12) {
            e = e12;
            throw new a("Failed to instantiate dynamite loader", e, bArr);
        } catch (NoSuchMethodException e13) {
            e = e13;
            throw new a("Failed to instantiate dynamite loader", e, bArr);
        } catch (InvocationTargetException e14) {
            e = e14;
            throw new a("Failed to instantiate dynamite loader", e, bArr);
        }
    }

    public static B5.h h(Context context) {
        B5.h hVar;
        synchronized (DynamiteModule.class) {
            B5.h hVar2 = f17150n;
            if (hVar2 != null) {
                return hVar2;
            }
            try {
                IBinder iBinder = (IBinder) context.createPackageContext("com.google.android.gms", 3).getClassLoader().loadClass("com.google.android.gms.chimera.container.DynamiteLoaderImpl").newInstance();
                if (iBinder == null) {
                    hVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoader");
                    hVar = iInterfaceQueryLocalInterface instanceof B5.h ? (B5.h) iInterfaceQueryLocalInterface : new B5.h(iBinder);
                }
                if (hVar != null) {
                    f17150n = hVar;
                    return hVar;
                }
            } catch (Exception e10) {
                String message = e10.getMessage();
                StringBuilder sb2 = new StringBuilder(String.valueOf(message).length() + 45);
                sb2.append("Failed to load IDynamiteLoader from GmsCore: ");
                sb2.append(message);
                Log.e("DynamiteModule", sb2.toString());
            }
            return null;
        }
    }

    @NonNull
    public final IBinder b(@NonNull String str) throws a {
        try {
            return (IBinder) this.f17152a.getClassLoader().loadClass(str).newInstance();
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e10) {
            throw new a("Failed to instantiate module class: ".concat(String.valueOf(str)), e10, null);
        }
    }
}
