package a5;

import P2.I4;
import P2.J4;
import P2.Q4;
import P2.R4;
import android.content.Context;
import android.os.Build;
import android.os.Trace;
import io.flutter.embedding.engine.FlutterJNI;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Callable;
import q5.AbstractC1625a;
import v4.C1853a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5506a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5507b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f5508c;

    public /* synthetic */ b(u4.c cVar, C1853a c1853a) {
        this.f5507b = cVar;
        this.f5508c = c1853a;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        String str;
        String str2;
        String str3;
        J4 j42;
        int i6 = this.f5506a;
        String str4 = "";
        Object obj = this.f5508c;
        Object obj2 = this.f5507b;
        switch (i6) {
            case 0:
                d dVar = (d) obj;
                Context context = (Context) obj2;
                AbstractC1625a.b("FlutterLoader initTask");
                int i7 = 0;
                try {
                    try {
                        FlutterJNI flutterJNI = dVar.f5516f;
                        flutterJNI.loadLibrary(context);
                        flutterJNI.updateRefreshRate();
                        dVar.f5517g.execute(new A.d(29, this));
                        File filesDir = context.getFilesDir();
                        if (filesDir == null) {
                            filesDir = new File(context.getDataDir().getPath(), "files");
                        }
                        String path = filesDir.getPath();
                        File codeCacheDir = context.getCodeCacheDir();
                        if (codeCacheDir == null) {
                            codeCacheDir = context.getCacheDir();
                        }
                        if (codeCacheDir == null) {
                            codeCacheDir = new File(context.getDataDir().getPath(), "cache");
                        }
                        String path2 = codeCacheDir.getPath();
                        File dir = context.getDir("flutter", 0);
                        if (dir == null) {
                            dir = new File(context.getDataDir().getPath(), "app_flutter");
                        }
                        dir.getPath();
                        c cVar = new c(path, path2);
                        Trace.endSection();
                        return cVar;
                    } catch (UnsatisfiedLinkError e5) {
                        if (!e5.toString().contains("couldn't find \"libflutter.so\"") && !e5.toString().contains("dlopen failed: library \"libflutter.so\" not found")) {
                            throw e5;
                        }
                        String property = System.getProperty("os.arch");
                        File file = new File((String) dVar.f5515e.f3253e);
                        String[] list = file.list();
                        ArrayList arrayList = new ArrayList();
                        String[] strArr = Build.SUPPORTED_ABIS;
                        int length = strArr.length;
                        int i8 = 0;
                        while (i8 < length) {
                            String str5 = strArr[i8];
                            StringBuilder sb = new StringBuilder();
                            sb.append("!");
                            String str6 = File.separator;
                            sb.append(str6);
                            sb.append("lib");
                            sb.append(str6);
                            sb.append(str5);
                            String sb2 = sb.toString();
                            String[] strArr2 = context.getApplicationInfo().splitSourceDirs;
                            ArrayList arrayList2 = new ArrayList();
                            if (strArr2 != null) {
                                int length2 = strArr2.length;
                                while (i7 < length2) {
                                    arrayList2.add(strArr2[i7] + sb2);
                                    i7++;
                                    str4 = str4;
                                }
                                str3 = str4;
                                arrayList.addAll(arrayList2);
                            } else {
                                str3 = str4;
                            }
                            String str7 = context.getApplicationInfo().sourceDir;
                            if (str7 != null && !str7.isEmpty()) {
                                arrayList.add(str7 + sb2);
                            }
                            i8++;
                            str4 = str3;
                            i7 = 0;
                        }
                        String str8 = str4;
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append("Could not load libflutter.so this is possibly because the application is running on an architecture that Flutter Android does not support (e.g. x86) see https://docs.flutter.dev/deployment/android#what-are-the-supported-target-architectures for more detail.\nApp is using cpu architecture: ");
                        sb3.append(property);
                        sb3.append(", and the native libraries directory (with path ");
                        sb3.append(file.getAbsolutePath());
                        sb3.append(") ");
                        if (file.exists()) {
                            str = "contains the following files: " + Arrays.toString(list);
                        } else {
                            str = "does not exist";
                        }
                        sb3.append(str);
                        if (arrayList.isEmpty()) {
                            str2 = str8;
                        } else {
                            str2 = ", and the split and source libraries directory (with path(s) " + arrayList + ")";
                        }
                        sb3.append(str2);
                        sb3.append(".");
                        throw new UnsupportedOperationException(sb3.toString(), e5);
                    }
                } finally {
                }
            default:
                u4.c cVar2 = (u4.c) obj2;
                C1853a c1853a = (C1853a) obj;
                HashMap hashMap = J4.f3423Y;
                R4.b();
                int i9 = Q4.f3464a;
                R4.b();
                if (!Boolean.parseBoolean("")) {
                    j42 = I4.f3420Z;
                } else {
                    HashMap hashMap2 = J4.f3423Y;
                    if (hashMap2.get("detectorTaskWithResource#run") == null) {
                        hashMap2.put("detectorTaskWithResource#run", new J4("detectorTaskWithResource#run"));
                    }
                    j42 = (J4) hashMap2.get("detectorTaskWithResource#run");
                }
                J4 j43 = j42;
                j43.a();
                try {
                    List h6 = cVar2.f13991L.h(c1853a);
                    j43.close();
                    return h6;
                } finally {
                }
        }
    }

    public b(d dVar, Context context) {
        this.f5508c = dVar;
        this.f5507b = context;
    }
}
