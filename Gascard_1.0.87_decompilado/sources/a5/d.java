package a5;

import B.AbstractC0025m0;
import B.G;
import O2.AbstractC0171b6;
import O3.q;
import P.n;
import W4.e;
import W4.f;
import android.app.ActivityManager;
import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Trace;
import android.util.DisplayMetrics;
import android.util.Log;
import com.google.android.libraries.barhopper.RecognitionOptions;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.plugins.googlemaps.r;
import io.sentry.hints.j;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import q5.AbstractC1625a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public boolean f5511a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f5512b;

    /* renamed from: c, reason: collision with root package name */
    public j f5513c;

    /* renamed from: d, reason: collision with root package name */
    public long f5514d;

    /* renamed from: e, reason: collision with root package name */
    public q f5515e;

    /* renamed from: f, reason: collision with root package name */
    public FlutterJNI f5516f;

    /* renamed from: g, reason: collision with root package name */
    public ExecutorService f5517g;

    /* renamed from: h, reason: collision with root package name */
    public Future f5518h;

    public static String c(Context context, String str) {
        File file = new File(str);
        try {
            String canonicalPath = file.getCanonicalPath();
            boolean startsWith = canonicalPath.startsWith(context.getApplicationContext().getFilesDir().getCanonicalPath() + File.separator);
            boolean endsWith = canonicalPath.endsWith(".so");
            if (startsWith && endsWith) {
                return canonicalPath;
            }
            Log.e("FlutterLoader", "External path " + canonicalPath + " rejected; not overriding aot-shared-library-name.");
            return null;
        } catch (IOException unused) {
            Log.e("FlutterLoader", "External path " + file.getPath() + " is not a valid path. Please ensure this shared AOT library exists.");
            return null;
        }
    }

    public static void d(Context context, String str, ArrayList arrayList) {
        String str2;
        try {
            str2 = c(context, str);
        } catch (IOException e5) {
            Log.e("FlutterLoader", "Error while validating AOT shared library name flag: " + str, e5);
            str2 = null;
        }
        if (str2 != null) {
            arrayList.add(0, f.f4960a.f4957a + str2);
            return;
        }
        Log.e("FlutterLoader", "Skipping unsafe AOT shared library name flag: " + str + ". Please ensure that the library is vetted and placed in your application's internal storage.");
    }

    public final void a(Context context, String[] strArr) {
        boolean z3;
        boolean z4;
        Iterator it;
        String str;
        if (this.f5512b) {
            return;
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            if (this.f5513c != null) {
                try {
                    AbstractC1625a.b("FlutterLoader#ensureInitializationComplete");
                    try {
                        c cVar = (c) this.f5518h.get();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add("--icu-symbol-prefix=_binary_icudtl_dat");
                        arrayList.add("--icu-native-lib-path=" + ((String) this.f5515e.f3253e) + File.separator + "libflutter.so");
                        Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), RecognitionOptions.ITF).metaData;
                        if (bundle != null) {
                            z3 = false;
                            z4 = false;
                            for (Iterator it2 = f.f4969k.iterator(); it2.hasNext(); it2 = it) {
                                e eVar = (e) it2.next();
                                String str2 = eVar.f4958b;
                                if (bundle.containsKey(str2)) {
                                    if (eVar == f.f4968i) {
                                        Log.w("FlutterLoader", "For testing purposes only: test flag specified in the manifest was loaded by the FlutterLoader.");
                                    } else if (!f.f4970l.contains(eVar)) {
                                        n nVar = f.f4971m;
                                        if (((e) nVar.get(eVar)) != null) {
                                            StringBuilder sb = new StringBuilder();
                                            it = it2;
                                            sb.append("If you are trying to specify ");
                                            sb.append(str2);
                                            sb.append(" in your application manifest, please make sure to use the new metadata key name: ");
                                            sb.append(((e) nVar.get(eVar)).f4958b);
                                            Log.w("FlutterLoader", sb.toString());
                                        } else {
                                            it = it2;
                                            if (!eVar.f4959c) {
                                                Log.e("FlutterLoader", "Flag with metadata key " + str2 + " is not allowed in release builds and will be ignored if specified in the application manifest or via the command line.");
                                            }
                                        }
                                        if (eVar == f.f4964e) {
                                            z3 = true;
                                        } else if (eVar == f.j) {
                                            z4 = true;
                                        } else {
                                            e eVar2 = f.f4967h;
                                            if (eVar == eVar2) {
                                                this.f5511a = bundle.getBoolean(eVar2.f4958b, false);
                                            } else {
                                                if (eVar != f.f4960a) {
                                                    if (eVar == f.f4961b) {
                                                    }
                                                }
                                                String string = bundle.getString(str2);
                                                if (string == null) {
                                                    Log.e("FlutterLoader", "Flag " + str2 + " was specified with an empty path. Please specify a path to the desired AOT shared library.");
                                                } else {
                                                    d(context, string, arrayList);
                                                }
                                            }
                                        }
                                        String str3 = eVar.f4957a;
                                        if (str3.endsWith("=")) {
                                            Object obj = bundle.get(str2);
                                            if (obj != null) {
                                                str = obj.toString();
                                            } else {
                                                str = null;
                                            }
                                            if (str == null) {
                                                Log.e("FlutterLoader", "Flag with metadata key " + str2 + " requires a value, but no value was found. Please specify a value.");
                                            } else {
                                                arrayList.add(str3 + str);
                                            }
                                        } else if (bundle.getBoolean(str2, false)) {
                                            arrayList.add(str3);
                                        }
                                    } else {
                                        throw new IllegalArgumentException(str2 + " is disabled and no longer allowed. Please remove this flag from your application manifest.");
                                    }
                                }
                                it = it2;
                            }
                        } else {
                            z3 = false;
                            z4 = false;
                        }
                        if (strArr != null) {
                            for (String str4 : strArr) {
                                e a6 = f.a(str4);
                                if (a6 == null) {
                                    arrayList.add(str4);
                                } else if (a6.equals(f.f4968i)) {
                                    Log.w("FlutterLoader", "For testing purposes only: test flag specified on the command line was loaded by the FlutterLoader.");
                                } else {
                                    e eVar3 = f.f4960a;
                                    if (!a6.equals(eVar3) && !a6.equals(f.f4961b)) {
                                        if (!a6.f4959c) {
                                            Log.e("FlutterLoader", "Command line argument " + str4 + " is not allowed in release builds and will be ignored if specified in the application manifest or via the command line.");
                                        } else {
                                            arrayList.add(str4);
                                        }
                                    }
                                    d(context, str4.substring(eVar3.f4957a.length()), arrayList);
                                }
                            }
                        }
                        StringBuilder sb2 = new StringBuilder();
                        e eVar4 = f.f4960a;
                        sb2.append(eVar4.f4957a);
                        sb2.append((String) this.f5515e.f3250b);
                        arrayList.add(sb2.toString());
                        arrayList.add(eVar4.f4957a + ((String) this.f5515e.f3253e) + File.separator + ((String) this.f5515e.f3250b));
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append("--cache-dir-path=");
                        sb3.append(cVar.f5510b);
                        arrayList.add(sb3.toString());
                        Object obj2 = this.f5515e.f3252d;
                        arrayList.add("--domain-network-policy=" + ((String) this.f5515e.f3252d));
                        this.f5513c.getClass();
                        if (!z3) {
                            ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(new ActivityManager.MemoryInfo());
                            arrayList.add(f.f4964e.f4957a + String.valueOf((int) ((r2.totalMem / 1000000.0d) / 2.0d)));
                        }
                        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
                        arrayList.add("--resource-cache-max-bytes-threshold=" + (displayMetrics.widthPixels * displayMetrics.heightPixels * 48));
                        arrayList.add("--prefetched-default-font-manager");
                        if (!z4) {
                            arrayList.add(f.j.f4957a + "true");
                        }
                        this.f5516f.init(context, (String[]) arrayList.toArray(new String[0]), null, cVar.f5509a, cVar.f5510b, SystemClock.uptimeMillis() - this.f5514d, Build.VERSION.SDK_INT);
                        this.f5512b = true;
                        Trace.endSection();
                    } finally {
                    }
                } catch (Exception e5) {
                    Log.e("FlutterLoader", "Flutter initialization failed.", e5);
                    throw new RuntimeException(e5);
                }
            } else {
                throw new IllegalStateException("ensureInitializationComplete must be called after startInitialization");
            }
        } else {
            throw new IllegalStateException("ensureInitializationComplete must be called on the main thread");
        }
    }

    public final String b(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append((String) this.f5515e.f3251c);
        return AbstractC0025m0.o(sb, File.separator, str);
    }

    public final void e(Context context) {
        j jVar = new j(9);
        if (this.f5513c != null) {
            return;
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            AbstractC1625a.b("FlutterLoader#startInitialization");
            try {
                Context applicationContext = context.getApplicationContext();
                this.f5513c = jVar;
                this.f5514d = SystemClock.uptimeMillis();
                this.f5515e = AbstractC0171b6.a(applicationContext);
                G a6 = G.a((DisplayManager) applicationContext.getSystemService("display"), this.f5516f);
                ((FlutterJNI) a6.f123b).setAsyncWaitForVsyncDelegate((r) a6.f125d);
                this.f5518h = this.f5517g.submit(new b(this, applicationContext));
                Trace.endSection();
                return;
            } catch (Throwable th) {
                try {
                    Trace.endSection();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        throw new IllegalStateException("startInitialization must be called on the main thread");
    }
}
