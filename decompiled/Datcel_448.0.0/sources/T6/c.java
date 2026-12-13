package T6;

import A6.m;
import android.content.Context;
import android.os.Build;
import android.os.Trace;
import g5.C0764g;
import g5.E;
import g5.F;
import io.flutter.embedding.engine.FlutterJNI;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.Callable;
import l5.i;
import org.apache.tika.utils.StringUtils;
import v7.AbstractC1397a;

/* loaded from: classes.dex */
public final class c implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6531a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6532b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f6533c;

    public /* synthetic */ c(int i9, Object obj, Object obj2) {
        this.f6531a = i9;
        this.f6533c = obj;
        this.f6532b = obj2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f6531a) {
            case 0:
                e eVar = (e) this.f6533c;
                Context context = (Context) this.f6532b;
                AbstractC1397a.b("FlutterLoader initTask");
                try {
                    eVar.getClass();
                    FlutterJNI flutterJNI = eVar.f6540e;
                    int i9 = 0;
                    try {
                        flutterJNI.loadLibrary(context);
                        flutterJNI.updateRefreshRate();
                        eVar.f6541f.execute(new m(this, 22));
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
                        d dVar = new d(path, path2);
                        Trace.endSection();
                        return dVar;
                    } catch (UnsatisfiedLinkError e9) {
                        if (!e9.toString().contains("couldn't find \"libflutter.so\"") && !e9.toString().contains("dlopen failed: library \"libflutter.so\" not found")) {
                            throw e9;
                        }
                        String property = System.getProperty("os.arch");
                        File file = new File((String) eVar.f6539d.f3948e);
                        String[] list = file.list();
                        ArrayList arrayList = new ArrayList();
                        String[] strArr = Build.SUPPORTED_ABIS;
                        int length = strArr.length;
                        int i10 = 0;
                        while (i10 < length) {
                            String str = strArr[i10];
                            StringBuilder sb = new StringBuilder();
                            sb.append("!");
                            String str2 = File.separator;
                            sb.append(str2);
                            sb.append("lib");
                            sb.append(str2);
                            sb.append(str);
                            String sb2 = sb.toString();
                            String[] strArr2 = context.getApplicationInfo().splitSourceDirs;
                            ArrayList arrayList2 = new ArrayList();
                            if (strArr2 != null) {
                                int length2 = strArr2.length;
                                for (int i11 = i9; i11 < length2; i11++) {
                                    arrayList2.add(strArr2[i11] + sb2);
                                }
                                arrayList.addAll(arrayList2);
                            }
                            String str3 = context.getApplicationInfo().sourceDir;
                            if (str3 != null && !str3.isEmpty()) {
                                arrayList.add(str3 + sb2);
                            }
                            i10++;
                            i9 = 0;
                        }
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append("Could not load libflutter.so this is possibly because the application is running on an architecture that Flutter Android does not support (e.g. x86) see https://docs.flutter.dev/deployment/android#what-are-the-supported-target-architectures for more detail.\nApp is using cpu architecture: ");
                        sb3.append(property);
                        sb3.append(", and the native libraries directory (with path ");
                        sb3.append(file.getAbsolutePath());
                        sb3.append(") ");
                        sb3.append(file.exists() ? "contains the following files: " + Arrays.toString(list) : "does not exist");
                        sb3.append(arrayList.isEmpty() ? StringUtils.EMPTY : ", and the split and source libraries directory (with path(s) " + arrayList + ")");
                        sb3.append(".");
                        throw new UnsupportedOperationException(sb3.toString(), e9);
                    }
                } finally {
                }
            case 1:
                ((E) this.f6533c).f12143g.d((i) this.f6532b);
                return null;
            case 2:
                E e10 = (E) this.f6533c;
                i5.b bVar = e10.f12143g;
                C0764g c0764g = (C0764g) this.f6532b;
                bVar.j(i.a(c0764g));
                return E.a(e10, new h5.b(h5.d.f12346e, c0764g));
            default:
                E e11 = (E) this.f6533c;
                i iVar = (i) e11.f12139c.get((F) this.f6532b);
                if (iVar == null) {
                    return Collections.EMPTY_LIST;
                }
                e11.f12143g.j(iVar);
                return E.b(e11, iVar, new h5.b(new h5.d(2, iVar.f14190b, true), C0764g.f12192d));
        }
    }
}
