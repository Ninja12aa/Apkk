package j4;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.os.Build;
import android.util.Log;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.StandardMethodCodec;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import k4.C1507c;

/* loaded from: classes.dex */
public class o implements FlutterPlugin, MethodChannel.MethodCallHandler {

    /* renamed from: Z, reason: collision with root package name */
    public static String f10346Z;

    /* renamed from: d0, reason: collision with root package name */
    public static h f10350d0;

    /* renamed from: S, reason: collision with root package name */
    public Context f10351S;

    /* renamed from: T, reason: collision with root package name */
    public MethodChannel f10352T;

    /* renamed from: U, reason: collision with root package name */
    public static final HashMap f10341U = new HashMap();

    /* renamed from: V, reason: collision with root package name */
    public static final HashMap f10342V = new HashMap();

    /* renamed from: W, reason: collision with root package name */
    public static final Object f10343W = new Object();

    /* renamed from: X, reason: collision with root package name */
    public static final Object f10344X = new Object();

    /* renamed from: Y, reason: collision with root package name */
    public static int f10345Y = 0;

    /* renamed from: a0, reason: collision with root package name */
    public static int f10347a0 = 0;

    /* renamed from: b0, reason: collision with root package name */
    public static int f10348b0 = 1;

    /* renamed from: c0, reason: collision with root package name */
    public static int f10349c0 = 0;

    public static void a(o oVar, C1478e c1478e) {
        try {
            if (c1478e.f10295d >= 1) {
                Log.d("Sqflite", c1478e.i() + "closing database ");
            }
            c1478e.b();
        } catch (Exception e6) {
            Log.e("Sqflite", "error " + e6 + " while closing database " + f10349c0);
        }
        synchronized (f10343W) {
            try {
                if (f10342V.isEmpty() && f10350d0 != null) {
                    if (c1478e.f10295d >= 1) {
                        Log.d("Sqflite", c1478e.i() + "stopping thread");
                    }
                    f10350d0.c();
                    f10350d0 = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static C1478e b(MethodCall methodCall, MethodChannel.Result result) {
        Integer num = (Integer) methodCall.argument(ViewHierarchyConstants.ID_KEY);
        int intValue = num.intValue();
        C1478e c1478e = (C1478e) f10342V.get(num);
        if (c1478e != null) {
            return c1478e;
        }
        result.error("sqlite_error", "database_closed " + intValue, null);
        return null;
    }

    public static HashMap c(int i5, boolean z2, boolean z6) {
        HashMap hashMap = new HashMap();
        hashMap.put(ViewHierarchyConstants.ID_KEY, Integer.valueOf(i5));
        if (z2) {
            hashMap.put("recovered", Boolean.TRUE);
        }
        if (z6) {
            hashMap.put("recoveredInTransaction", Boolean.TRUE);
        }
        return hashMap;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        Context applicationContext = flutterPluginBinding.getApplicationContext();
        BinaryMessenger binaryMessenger = flutterPluginBinding.getBinaryMessenger();
        this.f10351S = applicationContext;
        MethodChannel methodChannel = new MethodChannel(binaryMessenger, "com.tekartik.sqflite", StandardMethodCodec.INSTANCE, binaryMessenger.makeBackgroundTaskQueue());
        this.f10352T = methodChannel;
        methodChannel.setMethodCallHandler(this);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        this.f10351S = null;
        this.f10352T.setMethodCallHandler(null);
        this.f10352T = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public final void onMethodCall(final MethodCall methodCall, final MethodChannel.Result result) {
        int i5;
        int i6;
        int i7;
        C1478e c1478e;
        int i8;
        boolean z2;
        final int i9;
        C1478e c1478e2;
        Object[] objArr;
        i5 = 5;
        i6 = 2;
        i7 = 4;
        String str = methodCall.method;
        str.getClass();
        c1478e = null;
        i8 = 1;
        z2 = false;
        objArr = 0;
        switch (str) {
            case "execute":
                C1478e b2 = b(methodCall, result);
                if (b2 == null) {
                    return;
                }
                f10350d0.a(b2, new k(methodCall, result, b2, i7));
                return;
            case "closeDatabase":
                Integer num = (Integer) methodCall.argument(ViewHierarchyConstants.ID_KEY);
                int intValue = num.intValue();
                C1478e b4 = b(methodCall, result);
                if (b4 == null) {
                    return;
                }
                if (b4.f10295d >= 1) {
                    Log.d("Sqflite", b4.i() + "closing " + intValue + " " + b4.f10293b);
                }
                String str2 = b4.f10293b;
                synchronized (f10343W) {
                    try {
                        f10342V.remove(num);
                        if (b4.f10292a) {
                            f10341U.remove(str2);
                        }
                    } finally {
                    }
                }
                f10350d0.a(b4, new m(this, b4, result));
                return;
            case "options":
                Object argument = methodCall.argument("androidThreadPriority");
                if (argument != null) {
                    f10347a0 = ((Integer) argument).intValue();
                }
                Object argument2 = methodCall.argument("androidThreadCount");
                if (argument2 != null && !argument2.equals(Integer.valueOf(f10348b0))) {
                    f10348b0 = ((Integer) argument2).intValue();
                    h hVar = f10350d0;
                    if (hVar != null) {
                        hVar.c();
                        f10350d0 = null;
                    }
                }
                Integer num2 = (Integer) methodCall.argument("logLevel");
                if (num2 != null) {
                    f10345Y = num2.intValue();
                }
                result.success(null);
                return;
            case "insert":
                C1478e b6 = b(methodCall, result);
                if (b6 == null) {
                    return;
                }
                f10350d0.a(b6, new k(methodCall, result, b6, i8));
                return;
            case "update":
                C1478e b7 = b(methodCall, result);
                if (b7 == null) {
                    return;
                }
                f10350d0.a(b7, new k(methodCall, result, b7, i5));
                return;
            case "androidSetLocale":
                C1478e b8 = b(methodCall, result);
                if (b8 == null) {
                    return;
                }
                f10350d0.a(b8, new k(methodCall, b8, result));
                return;
            case "deleteDatabase":
                String str3 = (String) methodCall.argument("path");
                synchronized (f10343W) {
                    try {
                        if (AbstractC1474a.a(f10345Y)) {
                            Log.d("Sqflite", "Look for " + str3 + " in " + f10341U.keySet());
                        }
                        HashMap hashMap = f10341U;
                        Integer num3 = (Integer) hashMap.get(str3);
                        if (num3 != null) {
                            HashMap hashMap2 = f10342V;
                            C1478e c1478e3 = (C1478e) hashMap2.get(num3);
                            if (c1478e3 != null && c1478e3.f10300i.isOpen()) {
                                if (AbstractC1474a.a(f10345Y)) {
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(c1478e3.i());
                                    sb.append("found single instance ");
                                    sb.append(c1478e3.k() ? "(in transaction) " : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
                                    sb.append(num3);
                                    sb.append(" ");
                                    sb.append(str3);
                                    Log.d("Sqflite", sb.toString());
                                }
                                hashMap2.remove(num3);
                                hashMap.remove(str3);
                                c1478e = c1478e3;
                            }
                        }
                    } finally {
                    }
                }
                n nVar = new n(this, c1478e, str3, result);
                h hVar2 = f10350d0;
                if (hVar2 != null) {
                    hVar2.a(c1478e, nVar);
                    return;
                } else {
                    nVar.run();
                    return;
                }
            case "debugMode":
                boolean equals = Boolean.TRUE.equals(methodCall.arguments());
                if (!equals) {
                    f10345Y = 0;
                } else if (equals) {
                    f10345Y = 1;
                }
                result.success(null);
                return;
            case "openDatabase":
                final String str4 = (String) methodCall.argument("path");
                final Boolean bool = (Boolean) methodCall.argument("readOnly");
                boolean z6 = str4 == null || str4.equals(":memory:");
                boolean z7 = (Boolean.FALSE.equals(methodCall.argument("singleInstance")) || z6) ? false : true;
                if (z7) {
                    synchronized (f10343W) {
                        try {
                            if (AbstractC1474a.a(f10345Y)) {
                                Log.d("Sqflite", "Look for " + str4 + " in " + f10341U.keySet());
                            }
                            Integer num4 = (Integer) f10341U.get(str4);
                            if (num4 != null && (c1478e2 = (C1478e) f10342V.get(num4)) != null) {
                                if (c1478e2.f10300i.isOpen()) {
                                    if (AbstractC1474a.a(f10345Y)) {
                                        StringBuilder sb2 = new StringBuilder();
                                        sb2.append(c1478e2.i());
                                        sb2.append("re-opened single instance ");
                                        sb2.append(c1478e2.k() ? "(in transaction) " : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
                                        sb2.append(num4);
                                        sb2.append(" ");
                                        sb2.append(str4);
                                        Log.d("Sqflite", sb2.toString());
                                    }
                                    result.success(c(num4.intValue(), true, c1478e2.k()));
                                    return;
                                }
                                if (AbstractC1474a.a(f10345Y)) {
                                    Log.d("Sqflite", c1478e2.i() + "single instance database of " + str4 + " not opened");
                                }
                            }
                        } finally {
                        }
                    }
                }
                Object obj = f10343W;
                synchronized (obj) {
                    i9 = f10349c0 + 1;
                    f10349c0 = i9;
                }
                final C1478e c1478e4 = new C1478e(this.f10351S, str4, i9, z7, f10345Y);
                synchronized (obj) {
                    try {
                        if (f10350d0 == null) {
                            int i10 = f10348b0;
                            int i11 = f10347a0;
                            h aVar = i10 == 1 ? new B4.a(i11, 4) : new i(i10, i11);
                            f10350d0 = aVar;
                            aVar.start();
                            if (c1478e4.f10295d >= 1) {
                                Log.d("Sqflite", c1478e4.i() + "starting worker pool with priority " + f10347a0);
                            }
                        }
                        c1478e4.f10299h = f10350d0;
                        if (c1478e4.f10295d >= 1) {
                            Log.d("Sqflite", c1478e4.i() + "opened " + i9 + " " + str4);
                        }
                        final boolean z8 = z6;
                        final boolean z9 = z7;
                        f10350d0.a(c1478e4, new Runnable() { // from class: j4.l
                            @Override // java.lang.Runnable
                            public final void run() {
                                boolean z10 = z8;
                                String str5 = str4;
                                MethodChannel.Result result2 = result;
                                Boolean bool2 = bool;
                                C1478e c1478e5 = c1478e4;
                                MethodCall methodCall2 = methodCall;
                                boolean z11 = z9;
                                int i12 = i9;
                                synchronized (o.f10344X) {
                                    if (!z10) {
                                        File file = new File(new File(str5).getParent());
                                        if (!file.exists() && !file.mkdirs() && !file.exists()) {
                                            result2.error("sqlite_error", "open_failed " + str5, null);
                                            return;
                                        }
                                    }
                                    try {
                                        if (Boolean.TRUE.equals(bool2)) {
                                            c1478e5.f10300i = SQLiteDatabase.openDatabase(c1478e5.f10293b, null, 1, new C1477d());
                                        } else {
                                            c1478e5.l();
                                        }
                                        synchronized (o.f10343W) {
                                            if (z11) {
                                                try {
                                                    o.f10341U.put(str5, Integer.valueOf(i12));
                                                } finally {
                                                }
                                            }
                                            o.f10342V.put(Integer.valueOf(i12), c1478e5);
                                        }
                                        if (c1478e5.f10295d >= 1) {
                                            Log.d("Sqflite", c1478e5.i() + "opened " + i12 + " " + str5);
                                        }
                                        result2.success(o.c(i12, false, false));
                                    } catch (Exception e6) {
                                        c1478e5.j(e6, new C1507c(methodCall2, result2));
                                    }
                                }
                            }
                        });
                    } finally {
                    }
                }
                return;
            case "batch":
                C1478e b9 = b(methodCall, result);
                if (b9 == null) {
                    return;
                }
                f10350d0.a(b9, new k(b9, methodCall, result));
                return;
            case "debug":
                String str5 = (String) methodCall.argument("cmd");
                HashMap hashMap3 = new HashMap();
                if ("get".equals(str5)) {
                    int i12 = f10345Y;
                    if (i12 > 0) {
                        hashMap3.put("logLevel", Integer.valueOf(i12));
                    }
                    HashMap hashMap4 = f10342V;
                    if (!hashMap4.isEmpty()) {
                        HashMap hashMap5 = new HashMap();
                        for (Map.Entry entry : hashMap4.entrySet()) {
                            C1478e c1478e5 = (C1478e) entry.getValue();
                            HashMap hashMap6 = new HashMap();
                            hashMap6.put("path", c1478e5.f10293b);
                            hashMap6.put("singleInstance", Boolean.valueOf(c1478e5.f10292a));
                            int i13 = c1478e5.f10295d;
                            if (i13 > 0) {
                                hashMap6.put("logLevel", Integer.valueOf(i13));
                            }
                            hashMap5.put(((Integer) entry.getKey()).toString(), hashMap6);
                        }
                        hashMap3.put("databases", hashMap5);
                    }
                }
                result.success(hashMap3);
                return;
            case "query":
                C1478e b10 = b(methodCall, result);
                if (b10 == null) {
                    return;
                }
                f10350d0.a(b10, new k(methodCall, result, b10, i6));
                return;
            case "databaseExists":
                try {
                    z2 = new File((String) methodCall.argument("path")).exists();
                } catch (Exception unused) {
                }
                result.success(Boolean.valueOf(z2));
                return;
            case "queryCursorNext":
                C1478e b11 = b(methodCall, result);
                if (b11 == null) {
                    return;
                }
                f10350d0.a(b11, new k(methodCall, result, b11, objArr == true ? 1 : 0));
                return;
            case "getPlatformVersion":
                result.success("Android " + Build.VERSION.RELEASE);
                return;
            case "getDatabasesPath":
                if (f10346Z == null) {
                    f10346Z = this.f10351S.getDatabasePath("tekartik_sqflite.db").getParent();
                }
                result.success(f10346Z);
                return;
            default:
                result.notImplemented();
                return;
        }
    }
}
