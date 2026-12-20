package A7;

import android.content.Context;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import com.huawei.hms.framework.common.BundleUtil;
import java.io.File;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: FileStore.java */
/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final File f163b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final File f164c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final File f165d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final File f166e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final File f167f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final File f168g;

    public i(Context context) {
        String string;
        String strC = p293s7.h.f35830a.c(context).c();
        this.f162a = strC;
        File filesDir = context.getFilesDir();
        this.f163b = filesDir;
        if (strC.isEmpty()) {
            string = ".com.google.firebase.crashlytics.files.v1";
        } else {
            StringBuilder sb2 = new StringBuilder(".crashlytics.v3");
            sb2.append(File.separator);
            sb2.append(strC.length() > 40 ? CommonUtils.j(strC) : strC.replaceAll("[^a-zA-Z0-9.]", BundleUtil.UNDERLINE_TAG));
            string = sb2.toString();
        }
        File file = new File(filesDir, string);
        d(file);
        this.f164c = file;
        File file2 = new File(file, "open-sessions");
        d(file2);
        this.f165d = file2;
        File file3 = new File(file, "reports");
        d(file3);
        this.f166e = file3;
        File file4 = new File(file, "priority-reports");
        d(file4);
        this.f167f = file4;
        File file5 = new File(file, "native-reports");
        d(file5);
        this.f168g = file5;
    }

    public static synchronized void d(File file) {
        try {
            if (file.exists()) {
                if (file.isDirectory()) {
                    return;
                }
                p293s7.f.f35828b.b("Unexpected non-directory file: " + file + "; deleting file and creating new directory.", null);
                file.delete();
            }
            if (!file.mkdirs()) {
                p293s7.f.f35828b.c("Could not create Crashlytics-specific directory: " + file, null);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static boolean e(File file) {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                e(file2);
            }
        }
        return file.delete();
    }

    public static <T> List<T> f(T[] tArr) {
        return tArr == null ? Collections.emptyList() : Arrays.asList(tArr);
    }

    public final void a(String str) {
        File file = new File(this.f163b, str);
        if (file.exists() && e(file)) {
            p293s7.f.f35828b.b("Deleted previous Crashlytics file system: " + file.getPath(), null);
        }
    }

    public final File b(String str) {
        File file = new File(this.f165d, str);
        file.mkdirs();
        File file2 = new File(file, "native");
        file2.mkdirs();
        return file2;
    }

    public final File c(String str, String str2) {
        File file = new File(this.f165d, str);
        file.mkdirs();
        return new File(file, str2);
    }
}
