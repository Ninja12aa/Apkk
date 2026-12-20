package p076ec;

import android.annotation.SuppressLint;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.os.Build;
import android.util.Log;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.StandardMethodCodec;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import p091fc.a;
import p091fc.d;

/* JADX INFO: compiled from: SqflitePlugin.java */
/* JADX INFO: loaded from: classes3.dex */
public class u implements FlutterPlugin, MethodChannel.MethodCallHandler {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static String f26993h;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static j f26997l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f26998a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MethodChannel f26999b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final HashMap f26988c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @SuppressLint({"UseSparseArrays"})
    public static final HashMap f26989d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Object f26990e = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Object f26991f = new Object();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static int f26992g = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static int f26994i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static int f26995j = 1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static int f26996k = 0;

    public u() {
    }

    public u(Context context) {
        this.f26998a = context.getApplicationContext();
    }

    public static void a(u uVar, f fVar) {
        uVar.getClass();
        try {
            if (l.a(fVar.f26928d)) {
                Log.d("Sqflite", fVar.h() + "closing database ");
            }
            fVar.a();
        } catch (Exception e10) {
            Log.e("Sqflite", "error " + e10 + " while closing database " + f26996k);
        }
        synchronized (f26990e) {
            try {
                if (f26989d.isEmpty() && f26997l != null) {
                    if (l.a(fVar.f26928d)) {
                        Log.d("Sqflite", fVar.h() + "stopping thread");
                    }
                    f26997l.c();
                    f26997l = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static f b(MethodCall methodCall, MethodChannel.Result result) {
        Integer num = (Integer) methodCall.argument("id");
        int iIntValue = num.intValue();
        f fVar = (f) f26989d.get(num);
        if (fVar != null) {
            return fVar;
        }
        result.error("sqlite_error", "database_closed " + iIntValue, null);
        return null;
    }

    public static HashMap c(int i10, boolean z10, boolean z11) {
        HashMap map = new HashMap();
        map.put("id", Integer.valueOf(i10));
        if (z10) {
            map.put("recovered", Boolean.TRUE);
        }
        if (z11) {
            map.put("recoveredInTransaction", Boolean.TRUE);
        }
        return map;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        Context applicationContext = flutterPluginBinding.getApplicationContext();
        BinaryMessenger binaryMessenger = flutterPluginBinding.getBinaryMessenger();
        this.f26998a = applicationContext;
        MethodChannel methodChannel = new MethodChannel(binaryMessenger, "com.tekartik.sqflite", StandardMethodCodec.INSTANCE, binaryMessenger.makeBackgroundTaskQueue());
        this.f26999b = methodChannel;
        methodChannel.setMethodCallHandler(this);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        this.f26998a = null;
        this.f26999b.setMethodCallHandler(null);
        this.f26999b = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public final void onMethodCall(final MethodCall methodCall, final MethodChannel.Result result) {
        final int i10;
        f fVar;
        int i11 = 2;
        String str = methodCall.method;
        str.getClass();
        final int i12 = 1;
        f fVar2 = null;
        boolean zExists = false;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        switch (str) {
            case "execute":
                final f fVarB = b(methodCall, result);
                if (fVarB == null) {
                    return;
                }
                f26997l.b(fVarB, new Runnable() { // from class: ec.q
                    @Override // java.lang.Runnable
                    public final void run() {
                        final f fVar3 = fVarB;
                        MethodChannel.Result result2 = result;
                        MethodCall methodCall2 = methodCall;
                        switch (i12) {
                            case 0:
                                HashMap map = u.f26988c;
                                final d dVar = new d(methodCall2, result2);
                                final int i13 = 0;
                                fVar3.l(dVar, new Runnable() { // from class: ec.c
                                    /* JADX WARN: Type inference fix 'apply assigned field type' failed
                                    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                                    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                                    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                                    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                                     */
                                    @Override // java.lang.Runnable
                                    public final void run() throws Throwable {
                                        switch (i13) {
                                            case 0:
                                                fVar3.e(dVar);
                                                break;
                                            default:
                                                f fVar4 = fVar3;
                                                a aVar = dVar;
                                                Object objA = aVar.a("inTransaction");
                                                Boolean bool = objA instanceof Boolean ? (Boolean) objA : null;
                                                boolean z10 = Boolean.TRUE.equals(bool) && aVar.e() && ((Integer) aVar.a("transactionId")) == null;
                                                if (z10) {
                                                    int i14 = fVar4.f26935k + 1;
                                                    fVar4.f26935k = i14;
                                                    fVar4.f26936l = Integer.valueOf(i14);
                                                }
                                                if (!fVar4.g(aVar)) {
                                                    if (z10) {
                                                        fVar4.f26936l = null;
                                                    }
                                                } else if (!z10) {
                                                    if (Boolean.FALSE.equals(bool)) {
                                                        fVar4.f26936l = null;
                                                    }
                                                    aVar.c(null);
                                                } else {
                                                    HashMap map2 = new HashMap();
                                                    map2.put("transactionId", fVar4.f26936l);
                                                    aVar.c(map2);
                                                }
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                HashMap map2 = u.f26988c;
                                final d dVar2 = new d(methodCall2, result2);
                                final int i14 = 1;
                                fVar3.l(dVar2, new Runnable() { // from class: ec.c
                                    /* JADX WARN: Type inference fix 'apply assigned field type' failed
                                    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                                    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                                    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                                    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                                     */
                                    @Override // java.lang.Runnable
                                    public final void run() throws Throwable {
                                        switch (i14) {
                                            case 0:
                                                fVar3.e(dVar2);
                                                break;
                                            default:
                                                f fVar4 = fVar3;
                                                a aVar = dVar2;
                                                Object objA = aVar.a("inTransaction");
                                                Boolean bool = objA instanceof Boolean ? (Boolean) objA : null;
                                                boolean z10 = Boolean.TRUE.equals(bool) && aVar.e() && ((Integer) aVar.a("transactionId")) == null;
                                                if (z10) {
                                                    int i15 = fVar4.f26935k + 1;
                                                    fVar4.f26935k = i15;
                                                    fVar4.f26936l = Integer.valueOf(i15);
                                                }
                                                if (!fVar4.g(aVar)) {
                                                    if (z10) {
                                                        fVar4.f26936l = null;
                                                    }
                                                } else if (!z10) {
                                                    if (Boolean.FALSE.equals(bool)) {
                                                        fVar4.f26936l = null;
                                                    }
                                                    aVar.c(null);
                                                } else {
                                                    HashMap map3 = new HashMap();
                                                    map3.put("transactionId", fVar4.f26936l);
                                                    aVar.c(map3);
                                                }
                                                break;
                                        }
                                    }
                                });
                                break;
                        }
                    }
                });
                return;
            case "closeDatabase":
                Integer num = (Integer) methodCall.argument("id");
                int iIntValue = num.intValue();
                f fVarB2 = b(methodCall, result);
                if (fVarB2 == null) {
                    return;
                }
                if (l.a(fVarB2.f26928d)) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(fVarB2.h());
                    sb2.append("closing ");
                    sb2.append(iIntValue);
                    sb2.append(" ");
                    p246p8.a.l(fVarB2.f26926b, "Sqflite", sb2);
                }
                String str2 = fVarB2.f26926b;
                synchronized (f26990e) {
                    try {
                        f26989d.remove(num);
                        if (fVarB2.f26925a) {
                            f26988c.remove(str2);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                f26997l.b(fVarB2, new s(this, fVarB2, result));
                return;
            case "options":
                Object objArgument = methodCall.argument("androidThreadPriority");
                if (objArgument != null) {
                    f26994i = ((Integer) objArgument).intValue();
                }
                Object objArgument2 = methodCall.argument("androidThreadCount");
                if (objArgument2 != null && !objArgument2.equals(Integer.valueOf(f26995j))) {
                    f26995j = ((Integer) objArgument2).intValue();
                    j jVar = f26997l;
                    if (jVar != null) {
                        jVar.c();
                        f26997l = null;
                    }
                }
                Integer num2 = (Integer) methodCall.argument("logLevel");
                if (num2 != null) {
                    f26992g = num2.intValue();
                }
                result.success(null);
                return;
            case "insert":
                f fVarB3 = b(methodCall, result);
                if (fVarB3 == null) {
                    return;
                }
                f26997l.b(fVarB3, new p(methodCall, result, fVarB3));
                return;
            case "update":
                f fVarB4 = b(methodCall, result);
                if (fVarB4 == null) {
                    return;
                }
                f26997l.b(fVarB4, new o(methodCall, result, fVarB4, i11));
                return;
            case "androidSetLocale":
                f fVarB5 = b(methodCall, result);
                if (fVarB5 == null) {
                    return;
                }
                f26997l.b(fVarB5, new o(fVarB5, methodCall, result));
                return;
            case "deleteDatabase":
                String str3 = (String) methodCall.argument("path");
                synchronized (f26990e) {
                    try {
                        if (l.b(f26992g)) {
                            Log.d("Sqflite", "Look for " + str3 + " in " + f26988c.keySet());
                        }
                        HashMap map = f26988c;
                        Integer num3 = (Integer) map.get(str3);
                        if (num3 != null) {
                            HashMap map2 = f26989d;
                            f fVar3 = (f) map2.get(num3);
                            if (fVar3 != null && fVar3.f26933i.isOpen()) {
                                if (l.b(f26992g)) {
                                    StringBuilder sb3 = new StringBuilder();
                                    sb3.append(fVar3.h());
                                    sb3.append("found single instance ");
                                    sb3.append(fVar3.j() ? "(in transaction) " : "");
                                    sb3.append(num3);
                                    sb3.append(" ");
                                    sb3.append(str3);
                                    Log.d("Sqflite", sb3.toString());
                                }
                                map2.remove(num3);
                                map.remove(str3);
                                fVar2 = fVar3;
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                t tVar = new t(this, fVar2, str3, result);
                j jVar2 = f26997l;
                if (jVar2 != null) {
                    jVar2.b(fVar2, tVar);
                    return;
                } else {
                    tVar.run();
                    return;
                }
            case "debugMode":
                boolean zEquals = Boolean.TRUE.equals(methodCall.arguments());
                if (!zEquals) {
                    f26992g = 0;
                } else if (zEquals) {
                    f26992g = 1;
                }
                result.success(null);
                return;
            case "openDatabase":
                final String str4 = (String) methodCall.argument("path");
                final Boolean bool = (Boolean) methodCall.argument("readOnly");
                final boolean z10 = str4 == null || str4.equals(":memory:");
                boolean z11 = (Boolean.FALSE.equals(methodCall.argument("singleInstance")) || z10) ? false : true;
                if (z11) {
                    synchronized (f26990e) {
                        try {
                            if (l.b(f26992g)) {
                                Log.d("Sqflite", "Look for " + str4 + " in " + f26988c.keySet());
                            }
                            Integer num4 = (Integer) f26988c.get(str4);
                            if (num4 != null && (fVar = (f) f26989d.get(num4)) != null) {
                                if (fVar.f26933i.isOpen()) {
                                    if (l.b(f26992g)) {
                                        StringBuilder sb4 = new StringBuilder();
                                        sb4.append(fVar.h());
                                        sb4.append("re-opened single instance ");
                                        sb4.append(fVar.j() ? "(in transaction) " : "");
                                        sb4.append(num4);
                                        sb4.append(" ");
                                        sb4.append(str4);
                                        Log.d("Sqflite", sb4.toString());
                                    }
                                    result.success(c(num4.intValue(), true, fVar.j()));
                                    return;
                                }
                                if (l.b(f26992g)) {
                                    Log.d("Sqflite", fVar.h() + "single instance database of " + str4 + " not opened");
                                }
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                }
                Object obj = f26990e;
                synchronized (obj) {
                    i10 = f26996k + 1;
                    f26996k = i10;
                    break;
                }
                final f fVar4 = new f(this.f26998a, str4, i10, z11, f26992g);
                synchronized (obj) {
                    try {
                        if (f26997l == null) {
                            int i13 = f26995j;
                            int i14 = f26994i;
                            j mVar = i13 == 1 ? new m("Sqflite", i14) : new k("Sqflite", i13, i14);
                            f26997l = mVar;
                            mVar.start();
                            if (l.a(fVar4.f26928d)) {
                                Log.d("Sqflite", fVar4.h() + "starting worker pool with priority " + f26994i);
                            }
                        }
                        fVar4.f26932h = f26997l;
                        if (l.a(fVar4.f26928d)) {
                            Log.d("Sqflite", fVar4.h() + "opened " + i10 + " " + str4);
                        }
                        final boolean z12 = z11;
                        f26997l.b(fVar4, new Runnable() { // from class: ec.r
                            /* JADX WARN: Code duplicated, block: B:19:0x0057 A[Catch: all -> 0x004c, Exception -> 0x00bd, TryCatch #0 {Exception -> 0x00bd, blocks: (B:17:0x004f, B:19:0x0057, B:20:0x0066), top: B:42:0x004f, outer: #2 }] */
                            /* JADX WARN: Code duplicated, block: B:20:0x0066 A[Catch: all -> 0x004c, Exception -> 0x00bd, TRY_LEAVE, TryCatch #0 {Exception -> 0x00bd, blocks: (B:17:0x004f, B:19:0x0057, B:20:0x0066), top: B:42:0x004f, outer: #2 }] */
                            /* JADX WARN: Code duplicated, block: B:23:0x006c A[DONT_INVERT] */
                            /* JADX WARN: Code duplicated, block: B:27:0x007a A[Catch: all -> 0x0078, TryCatch #1 {all -> 0x0078, blocks: (B:24:0x006e, B:27:0x007a, B:28:0x0083), top: B:43:0x006e, outer: #2 }] */
                            /* JADX WARN: Code duplicated, block: B:31:0x008c A[Catch: all -> 0x004c, TryCatch #2 {, blocks: (B:6:0x0018, B:8:0x002c, B:10:0x0032, B:12:0x0038, B:13:0x0049, B:17:0x004f, B:19:0x0057, B:21:0x0069, B:22:0x006b, B:29:0x0084, B:31:0x008c, B:32:0x00b1, B:35:0x00bc, B:20:0x0066, B:37:0x00be, B:38:0x00c6, B:24:0x006e, B:27:0x007a, B:28:0x0083), top: B:45:0x0018, inners: #0, #1 }] */
                            /* JADX WARN: Code duplicated, block: B:43:0x006e A[EXC_TOP_SPLITTER, SYNTHETIC] */
                            /* JADX WARN: Instruction removed from duplicated block: B:31:0x008c, please report this as an issue */
                            @Override // java.lang.Runnable
                            public final void run() {
                                boolean z13 = z10;
                                String str5 = str4;
                                MethodChannel.Result result2 = result;
                                Boolean bool2 = bool;
                                f fVar5 = fVar4;
                                MethodCall methodCall2 = methodCall;
                                boolean z14 = z12;
                                int i15 = i10;
                                synchronized (u.f26991f) {
                                    if (z13) {
                                        if (Boolean.TRUE.equals(bool2)) {
                                            fVar5.f26933i = SQLiteDatabase.openDatabase(fVar5.f26926b, null, 1, new e(fVar5));
                                        } else {
                                            fVar5.k();
                                        }
                                        synchronized (u.f26990e) {
                                            if (!z14) {
                                                u.f26989d.put(Integer.valueOf(i15), fVar5);
                                                if (l.a(fVar5.f26928d)) {
                                                    Log.d("Sqflite", fVar5.h() + "opened " + i15 + " " + str5);
                                                }
                                                result2.success(u.c(i15, false, false));
                                                return;
                                            }
                                            u.f26988c.put(str5, Integer.valueOf(i15));
                                            u.f26989d.put(Integer.valueOf(i15), fVar5);
                                            if (l.a(fVar5.f26928d)) {
                                                Log.d("Sqflite", fVar5.h() + "opened " + i15 + " " + str5);
                                            }
                                            result2.success(u.c(i15, false, false));
                                            return;
                                        }
                                    }
                                    File file = new File(new File(str5).getParent());
                                    if (!file.exists() && !file.mkdirs() && !file.exists()) {
                                        result2.error("sqlite_error", "open_failed " + str5, null);
                                        return;
                                    }
                                    try {
                                        if (Boolean.TRUE.equals(bool2)) {
                                            fVar5.f26933i = SQLiteDatabase.openDatabase(fVar5.f26926b, null, 1, new e(fVar5));
                                        } else {
                                            fVar5.k();
                                        }
                                        synchronized (u.f26990e) {
                                            if (!z14) {
                                                try {
                                                    u.f26988c.put(str5, Integer.valueOf(i15));
                                                    u.f26989d.put(Integer.valueOf(i15), fVar5);
                                                } catch (Throwable th4) {
                                                    throw th4;
                                                }
                                            } else {
                                                u.f26989d.put(Integer.valueOf(i15), fVar5);
                                            }
                                        }
                                        if (l.a(fVar5.f26928d)) {
                                            Log.d("Sqflite", fVar5.h() + "opened " + i15 + " " + str5);
                                        }
                                        result2.success(u.c(i15, false, false));
                                        return;
                                    } catch (Exception e10) {
                                        fVar5.i(e10, new d(methodCall2, result2));
                                        return;
                                    }
                                    throw th;
                                }
                            }
                        });
                    } catch (Throwable th4) {
                        throw th4;
                    }
                    break;
                }
                return;
            case "batch":
                f fVarB6 = b(methodCall, result);
                if (fVarB6 == null) {
                    return;
                }
                f26997l.b(fVarB6, new p(fVarB6, methodCall, result));
                return;
            case "debug":
                String str5 = (String) methodCall.argument("cmd");
                HashMap map3 = new HashMap();
                if ("get".equals(str5)) {
                    int i15 = f26992g;
                    if (i15 > 0) {
                        map3.put("logLevel", Integer.valueOf(i15));
                    }
                    HashMap map4 = f26989d;
                    if (!map4.isEmpty()) {
                        HashMap map5 = new HashMap();
                        for (Map.Entry entry : map4.entrySet()) {
                            f fVar5 = (f) entry.getValue();
                            HashMap map6 = new HashMap();
                            map6.put("path", fVar5.f26926b);
                            map6.put("singleInstance", Boolean.valueOf(fVar5.f26925a));
                            int i16 = fVar5.f26928d;
                            if (i16 > 0) {
                                map6.put("logLevel", Integer.valueOf(i16));
                            }
                            map5.put(((Integer) entry.getKey()).toString(), map6);
                        }
                        map3.put("databases", map5);
                    }
                }
                result.success(map3);
                return;
            case "query":
                final f fVarB7 = b(methodCall, result);
                if (fVarB7 == null) {
                    return;
                }
                j jVar3 = f26997l;
                final Object[] objArr3 = objArr == true ? 1 : 0;
                jVar3.b(fVarB7, new Runnable() { // from class: ec.q
                    @Override // java.lang.Runnable
                    public final void run() {
                        final f fVar6 = fVarB7;
                        MethodChannel.Result result2 = result;
                        MethodCall methodCall2 = methodCall;
                        switch (objArr3) {
                            case 0:
                                HashMap map7 = u.f26988c;
                                final d dVar = new d(methodCall2, result2);
                                final int i17 = 0;
                                fVar6.l(dVar, new Runnable() { // from class: ec.c
                                    /* JADX WARN: Type inference fix 'apply assigned field type' failed
                                    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                                    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                                    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                                    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                                     */
                                    @Override // java.lang.Runnable
                                    public final void run() throws Throwable {
                                        switch (i17) {
                                            case 0:
                                                fVar6.e(dVar);
                                                break;
                                            default:
                                                f fVar7 = fVar6;
                                                a aVar = dVar;
                                                Object objA = aVar.a("inTransaction");
                                                Boolean bool2 = objA instanceof Boolean ? (Boolean) objA : null;
                                                boolean z13 = Boolean.TRUE.equals(bool2) && aVar.e() && ((Integer) aVar.a("transactionId")) == null;
                                                if (z13) {
                                                    int i18 = fVar7.f26935k + 1;
                                                    fVar7.f26935k = i18;
                                                    fVar7.f26936l = Integer.valueOf(i18);
                                                }
                                                if (!fVar7.g(aVar)) {
                                                    if (z13) {
                                                        fVar7.f26936l = null;
                                                    }
                                                } else if (!z13) {
                                                    if (Boolean.FALSE.equals(bool2)) {
                                                        fVar7.f26936l = null;
                                                    }
                                                    aVar.c(null);
                                                } else {
                                                    HashMap map8 = new HashMap();
                                                    map8.put("transactionId", fVar7.f26936l);
                                                    aVar.c(map8);
                                                }
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                HashMap map8 = u.f26988c;
                                final d dVar2 = new d(methodCall2, result2);
                                final int i18 = 1;
                                fVar6.l(dVar2, new Runnable() { // from class: ec.c
                                    /* JADX WARN: Type inference fix 'apply assigned field type' failed
                                    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                                    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                                    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                                    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                                     */
                                    @Override // java.lang.Runnable
                                    public final void run() throws Throwable {
                                        switch (i18) {
                                            case 0:
                                                fVar6.e(dVar2);
                                                break;
                                            default:
                                                f fVar7 = fVar6;
                                                a aVar = dVar2;
                                                Object objA = aVar.a("inTransaction");
                                                Boolean bool2 = objA instanceof Boolean ? (Boolean) objA : null;
                                                boolean z13 = Boolean.TRUE.equals(bool2) && aVar.e() && ((Integer) aVar.a("transactionId")) == null;
                                                if (z13) {
                                                    int i19 = fVar7.f26935k + 1;
                                                    fVar7.f26935k = i19;
                                                    fVar7.f26936l = Integer.valueOf(i19);
                                                }
                                                if (!fVar7.g(aVar)) {
                                                    if (z13) {
                                                        fVar7.f26936l = null;
                                                    }
                                                } else if (!z13) {
                                                    if (Boolean.FALSE.equals(bool2)) {
                                                        fVar7.f26936l = null;
                                                    }
                                                    aVar.c(null);
                                                } else {
                                                    HashMap map9 = new HashMap();
                                                    map9.put("transactionId", fVar7.f26936l);
                                                    aVar.c(map9);
                                                }
                                                break;
                                        }
                                    }
                                });
                                break;
                        }
                    }
                });
                return;
            case "databaseExists":
                try {
                    zExists = new File((String) methodCall.argument("path")).exists();
                    break;
                } catch (Exception unused) {
                }
                result.success(Boolean.valueOf(zExists));
                return;
            case "queryCursorNext":
                f fVarB8 = b(methodCall, result);
                if (fVarB8 == null) {
                    return;
                }
                f26997l.b(fVarB8, new o(methodCall, result, fVarB8, objArr2 == true ? 1 : 0));
                return;
            case "getPlatformVersion":
                result.success("Android " + Build.VERSION.RELEASE);
                return;
            case "getDatabasesPath":
                if (f26993h == null) {
                    f26993h = this.f26998a.getDatabasePath("tekartik_sqflite.db").getParent();
                }
                result.success(f26993h);
                return;
            default:
                result.notImplemented();
                return;
        }
    }
}
