package M4;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.os.Build;
import android.util.Log;
import c5.InterfaceC0783a;
import g5.C1025s;
import g5.InterfaceC1012f;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.sentry.protocol.User;
import io.sentry.rrweb.RRWebOptionsEvent;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class p implements InterfaceC0783a, io.flutter.plugin.common.d {

    /* renamed from: a0, reason: collision with root package name */
    public static String f2181a0;

    /* renamed from: e0, reason: collision with root package name */
    public static h f2185e0;

    /* renamed from: H, reason: collision with root package name */
    public Context f2186H;

    /* renamed from: L, reason: collision with root package name */
    public MethodChannel f2187L;

    /* renamed from: M, reason: collision with root package name */
    public static final HashMap f2176M = new HashMap();

    /* renamed from: Q, reason: collision with root package name */
    public static final HashMap f2177Q = new HashMap();

    /* renamed from: X, reason: collision with root package name */
    public static final Object f2178X = new Object();

    /* renamed from: Y, reason: collision with root package name */
    public static final Object f2179Y = new Object();

    /* renamed from: Z, reason: collision with root package name */
    public static int f2180Z = 0;

    /* renamed from: b0, reason: collision with root package name */
    public static int f2182b0 = 0;

    /* renamed from: c0, reason: collision with root package name */
    public static int f2183c0 = 1;

    /* renamed from: d0, reason: collision with root package name */
    public static int f2184d0 = 0;

    public static void a(p pVar, e eVar) {
        try {
            if (eVar.f2127d >= 1) {
                Log.d("Sqflite", eVar.h() + "closing database ");
            }
            eVar.a();
        } catch (Exception e5) {
            Log.e("Sqflite", "error " + e5 + " while closing database " + f2184d0);
        }
        synchronized (f2178X) {
            try {
                if (f2177Q.isEmpty() && f2185e0 != null) {
                    if (eVar.f2127d >= 1) {
                        Log.d("Sqflite", eVar.h() + "stopping thread");
                    }
                    f2185e0.b();
                    f2185e0 = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static e b(MethodCall methodCall, io.flutter.plugin.common.a aVar) {
        Integer num = (Integer) methodCall.a(User.JsonKeys.ID);
        int intValue = num.intValue();
        e eVar = (e) f2177Q.get(num);
        if (eVar != null) {
            return eVar;
        }
        aVar.c("sqlite_error", "database_closed " + intValue, null);
        return null;
    }

    public static HashMap c(int i6, boolean z3, boolean z4) {
        HashMap hashMap = new HashMap();
        hashMap.put(User.JsonKeys.ID, Integer.valueOf(i6));
        if (z3) {
            hashMap.put("recovered", Boolean.TRUE);
        }
        if (z4) {
            hashMap.put("recoveredInTransaction", Boolean.TRUE);
        }
        return hashMap;
    }

    @Override // c5.InterfaceC0783a
    public final void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        Context context = flutterPlugin$FlutterPluginBinding.f7745a;
        InterfaceC1012f interfaceC1012f = flutterPlugin$FlutterPluginBinding.f7746b;
        this.f2186H = context;
        MethodChannel methodChannel = new MethodChannel(interfaceC1012f, "com.tekartik.sqflite", C1025s.f7650a, interfaceC1012f.e());
        this.f2187L = methodChannel;
        methodChannel.b(this);
    }

    @Override // c5.InterfaceC0783a
    public final void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        this.f2186H = null;
        this.f2187L.b(null);
        this.f2187L = null;
    }

    /* JADX WARN: Type inference failed for: r0v37, types: [M4.j, java.lang.Object] */
    @Override // io.flutter.plugin.common.d
    public final void onMethodCall(final MethodCall methodCall, MethodChannel.Result result) {
        String str;
        final boolean z3;
        boolean z4;
        final int i6;
        i iVar;
        e eVar;
        String str2;
        String str3 = methodCall.f7810a;
        int i7 = 5;
        int i8 = 4;
        int i9 = 2;
        int i10 = 1;
        boolean z6 = false;
        boolean z7 = false;
        char c6 = 65535;
        switch (str3.hashCode()) {
            case -1319569547:
                if (str3.equals("execute")) {
                    c6 = 0;
                    break;
                }
                break;
            case -1253581933:
                if (str3.equals("closeDatabase")) {
                    c6 = 1;
                    break;
                }
                break;
            case -1249474914:
                if (str3.equals(RRWebOptionsEvent.EVENT_TAG)) {
                    c6 = 2;
                    break;
                }
                break;
            case -1183792455:
                if (str3.equals("insert")) {
                    c6 = 3;
                    break;
                }
                break;
            case -838846263:
                if (str3.equals("update")) {
                    c6 = 4;
                    break;
                }
                break;
            case -396289107:
                if (str3.equals("androidSetLocale")) {
                    c6 = 5;
                    break;
                }
                break;
            case -263511994:
                if (str3.equals("deleteDatabase")) {
                    c6 = 6;
                    break;
                }
                break;
            case -198450538:
                if (str3.equals("debugMode")) {
                    c6 = 7;
                    break;
                }
                break;
            case -17190427:
                if (str3.equals("openDatabase")) {
                    c6 = '\b';
                    break;
                }
                break;
            case 93509434:
                if (str3.equals("batch")) {
                    c6 = '\t';
                    break;
                }
                break;
            case 95458899:
                if (str3.equals("debug")) {
                    c6 = '\n';
                    break;
                }
                break;
            case 107944136:
                if (str3.equals("query")) {
                    c6 = 11;
                    break;
                }
                break;
            case 956410295:
                if (str3.equals("databaseExists")) {
                    c6 = '\f';
                    break;
                }
                break;
            case 1193546321:
                if (str3.equals("queryCursorNext")) {
                    c6 = '\r';
                    break;
                }
                break;
            case 1385449135:
                if (str3.equals("getPlatformVersion")) {
                    c6 = 14;
                    break;
                }
                break;
            case 1863829223:
                if (str3.equals("getDatabasesPath")) {
                    c6 = 15;
                    break;
                }
                break;
        }
        e eVar2 = null;
        switch (c6) {
            case 0:
                io.flutter.plugin.common.a aVar = (io.flutter.plugin.common.a) result;
                e b6 = b(methodCall, aVar);
                if (b6 == null) {
                    return;
                }
                f2185e0.c(b6, new l(methodCall, aVar, b6, i8));
                return;
            case 1:
                Integer num = (Integer) methodCall.a(User.JsonKeys.ID);
                int intValue = num.intValue();
                io.flutter.plugin.common.a aVar2 = (io.flutter.plugin.common.a) result;
                e b7 = b(methodCall, aVar2);
                if (b7 != null) {
                    if (b7.f2127d >= 1) {
                        Log.d("Sqflite", b7.h() + "closing " + intValue + " " + b7.f2125b);
                    }
                    String str4 = b7.f2125b;
                    synchronized (f2178X) {
                        try {
                            f2177Q.remove(num);
                            if (b7.f2124a) {
                                f2176M.remove(str4);
                            }
                        } finally {
                        }
                    }
                    f2185e0.c(b7, new n(this, b7, aVar2));
                    return;
                }
                return;
            case 2:
                Object a6 = methodCall.a("androidThreadPriority");
                if (a6 != null) {
                    f2182b0 = ((Integer) a6).intValue();
                }
                Object a7 = methodCall.a("androidThreadCount");
                if (a7 != null && !a7.equals(Integer.valueOf(f2183c0))) {
                    f2183c0 = ((Integer) a7).intValue();
                    h hVar = f2185e0;
                    if (hVar != null) {
                        hVar.b();
                        f2185e0 = null;
                    }
                }
                Integer num2 = (Integer) methodCall.a("logLevel");
                if (num2 != null) {
                    f2180Z = num2.intValue();
                }
                ((io.flutter.plugin.common.a) result).a(null);
                return;
            case 3:
                io.flutter.plugin.common.a aVar3 = (io.flutter.plugin.common.a) result;
                e b8 = b(methodCall, aVar3);
                if (b8 != null) {
                    f2185e0.c(b8, new l(methodCall, aVar3, b8, i10));
                    return;
                }
                return;
            case 4:
                io.flutter.plugin.common.a aVar4 = (io.flutter.plugin.common.a) result;
                e b9 = b(methodCall, aVar4);
                if (b9 != null) {
                    f2185e0.c(b9, new l(methodCall, aVar4, b9, i7));
                    return;
                }
                return;
            case 5:
                io.flutter.plugin.common.a aVar5 = (io.flutter.plugin.common.a) result;
                e b10 = b(methodCall, aVar5);
                if (b10 != null) {
                    f2185e0.c(b10, new l(methodCall, b10, aVar5));
                    return;
                }
                return;
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                String str5 = (String) methodCall.a("path");
                synchronized (f2178X) {
                    try {
                        if (a.a(f2180Z)) {
                            Log.d("Sqflite", "Look for " + str5 + " in " + f2176M.keySet());
                        }
                        HashMap hashMap = f2176M;
                        Integer num3 = (Integer) hashMap.get(str5);
                        if (num3 != null) {
                            HashMap hashMap2 = f2177Q;
                            e eVar3 = (e) hashMap2.get(num3);
                            if (eVar3 != null && eVar3.f2132i.isOpen()) {
                                if (a.a(f2180Z)) {
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(eVar3.h());
                                    sb.append("found single instance ");
                                    if (eVar3.j()) {
                                        str = "(in transaction) ";
                                    } else {
                                        str = "";
                                    }
                                    sb.append(str);
                                    sb.append(num3);
                                    sb.append(" ");
                                    sb.append(str5);
                                    Log.d("Sqflite", sb.toString());
                                }
                                hashMap2.remove(num3);
                                hashMap.remove(str5);
                                eVar2 = eVar3;
                            }
                        }
                    } finally {
                    }
                }
                o oVar = new o(this, eVar2, str5, (io.flutter.plugin.common.a) result);
                h hVar2 = f2185e0;
                if (hVar2 != null) {
                    hVar2.c(eVar2, oVar);
                    return;
                } else {
                    oVar.run();
                    return;
                }
            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                boolean equals = Boolean.TRUE.equals(methodCall.f7811b);
                if (equals) {
                    if (equals) {
                        f2180Z = 1;
                    }
                } else {
                    f2180Z = 0;
                }
                ((io.flutter.plugin.common.a) result).a(null);
                return;
            case '\b':
                final String str6 = (String) methodCall.a("path");
                final Boolean bool = (Boolean) methodCall.a("readOnly");
                if (str6 != null && !str6.equals(":memory:")) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (!Boolean.FALSE.equals(methodCall.a("singleInstance")) && !z3) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (z4) {
                    synchronized (f2178X) {
                        try {
                            if (a.a(f2180Z)) {
                                Log.d("Sqflite", "Look for " + str6 + " in " + f2176M.keySet());
                            }
                            Integer num4 = (Integer) f2176M.get(str6);
                            if (num4 != null && (eVar = (e) f2177Q.get(num4)) != null) {
                                if (!eVar.f2132i.isOpen()) {
                                    if (a.a(f2180Z)) {
                                        Log.d("Sqflite", eVar.h() + "single instance database of " + str6 + " not opened");
                                    }
                                } else {
                                    if (a.a(f2180Z)) {
                                        StringBuilder sb2 = new StringBuilder();
                                        sb2.append(eVar.h());
                                        sb2.append("re-opened single instance ");
                                        if (eVar.j()) {
                                            str2 = "(in transaction) ";
                                        } else {
                                            str2 = "";
                                        }
                                        sb2.append(str2);
                                        sb2.append(num4);
                                        sb2.append(" ");
                                        sb2.append(str6);
                                        Log.d("Sqflite", sb2.toString());
                                    }
                                    ((io.flutter.plugin.common.a) result).a(c(num4.intValue(), true, eVar.j()));
                                    return;
                                }
                            }
                        } finally {
                        }
                    }
                }
                Object obj = f2178X;
                synchronized (obj) {
                    i6 = f2184d0 + 1;
                    f2184d0 = i6;
                }
                final e eVar4 = new e(this.f2186H, str6, i6, z4, f2180Z);
                synchronized (obj) {
                    try {
                        if (f2185e0 == null) {
                            int i11 = f2183c0;
                            int i12 = f2182b0;
                            if (i11 == 1) {
                                ?? obj2 = new Object();
                                obj2.f2151a = i12;
                                iVar = obj2;
                            } else {
                                iVar = new i(i11, i12);
                            }
                            f2185e0 = iVar;
                            iVar.start();
                            if (eVar4.f2127d >= 1) {
                                Log.d("Sqflite", eVar4.h() + "starting worker pool with priority " + f2182b0);
                            }
                        }
                        eVar4.f2131h = f2185e0;
                        if (eVar4.f2127d >= 1) {
                            Log.d("Sqflite", eVar4.h() + "opened " + i6 + " " + str6);
                        }
                        final io.flutter.plugin.common.a aVar6 = (io.flutter.plugin.common.a) result;
                        final boolean z8 = z4;
                        f2185e0.c(eVar4, new Runnable() { // from class: M4.m
                            /* JADX WARN: Type inference failed for: r8v1, types: [android.database.DatabaseErrorHandler, java.lang.Object] */
                            @Override // java.lang.Runnable
                            public final void run() {
                                boolean z9 = z3;
                                String str7 = str6;
                                io.flutter.plugin.common.a aVar7 = aVar6;
                                Boolean bool2 = bool;
                                e eVar5 = eVar4;
                                MethodCall methodCall2 = methodCall;
                                boolean z10 = z8;
                                int i13 = i6;
                                synchronized (p.f2179Y) {
                                    if (!z9) {
                                        File file = new File(new File(str7).getParent());
                                        if (!file.exists() && !file.mkdirs() && !file.exists()) {
                                            aVar7.c("sqlite_error", "open_failed " + str7, null);
                                            return;
                                        }
                                    }
                                    try {
                                        if (Boolean.TRUE.equals(bool2)) {
                                            eVar5.f2132i = SQLiteDatabase.openDatabase(eVar5.f2125b, null, 1, new Object());
                                        } else {
                                            eVar5.k();
                                        }
                                        synchronized (p.f2178X) {
                                            if (z10) {
                                                try {
                                                    p.f2176M.put(str7, Integer.valueOf(i13));
                                                } finally {
                                                }
                                            }
                                            p.f2177Q.put(Integer.valueOf(i13), eVar5);
                                        }
                                        if (eVar5.f2127d >= 1) {
                                            Log.d("Sqflite", eVar5.h() + "opened " + i13 + " " + str7);
                                        }
                                        aVar7.a(p.c(i13, false, false));
                                    } catch (Exception e5) {
                                        eVar5.i(e5, new N4.c(methodCall2, aVar7));
                                    }
                                }
                            }
                        });
                    } finally {
                    }
                }
                return;
            case '\t':
                io.flutter.plugin.common.a aVar7 = (io.flutter.plugin.common.a) result;
                e b11 = b(methodCall, aVar7);
                if (b11 != null) {
                    f2185e0.c(b11, new l(b11, methodCall, aVar7));
                    return;
                }
                return;
            case '\n':
                String str7 = (String) methodCall.a("cmd");
                HashMap hashMap3 = new HashMap();
                if ("get".equals(str7)) {
                    int i13 = f2180Z;
                    if (i13 > 0) {
                        hashMap3.put("logLevel", Integer.valueOf(i13));
                    }
                    HashMap hashMap4 = f2177Q;
                    if (!hashMap4.isEmpty()) {
                        HashMap hashMap5 = new HashMap();
                        for (Map.Entry entry : hashMap4.entrySet()) {
                            e eVar5 = (e) entry.getValue();
                            HashMap hashMap6 = new HashMap();
                            hashMap6.put("path", eVar5.f2125b);
                            hashMap6.put("singleInstance", Boolean.valueOf(eVar5.f2124a));
                            int i14 = eVar5.f2127d;
                            if (i14 > 0) {
                                hashMap6.put("logLevel", Integer.valueOf(i14));
                            }
                            hashMap5.put(((Integer) entry.getKey()).toString(), hashMap6);
                        }
                        hashMap3.put("databases", hashMap5);
                    }
                }
                ((io.flutter.plugin.common.a) result).a(hashMap3);
                return;
            case 11:
                io.flutter.plugin.common.a aVar8 = (io.flutter.plugin.common.a) result;
                e b12 = b(methodCall, aVar8);
                if (b12 != null) {
                    f2185e0.c(b12, new l(methodCall, aVar8, b12, i9));
                    return;
                }
                return;
            case '\f':
                try {
                    z6 = new File((String) methodCall.a("path")).exists();
                } catch (Exception unused) {
                }
                ((io.flutter.plugin.common.a) result).a(Boolean.valueOf(z6));
                return;
            case '\r':
                io.flutter.plugin.common.a aVar9 = (io.flutter.plugin.common.a) result;
                e b13 = b(methodCall, aVar9);
                if (b13 != null) {
                    f2185e0.c(b13, new l(methodCall, aVar9, b13, z7 ? 1 : 0));
                    return;
                }
                return;
            case 14:
                ((io.flutter.plugin.common.a) result).a("Android " + Build.VERSION.RELEASE);
                return;
            case 15:
                if (f2181a0 == null) {
                    f2181a0 = this.f2186H.getDatabasePath("tekartik_sqflite.db").getParent();
                }
                ((io.flutter.plugin.common.a) result).a(f2181a0);
                return;
            default:
                ((io.flutter.plugin.common.a) result).b();
                return;
        }
    }
}
