package k0;

import android.content.Context;
import androidx.work.i;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    private static final String f13146a = i.f("WrkDbPathHelper");

    /* renamed from: b, reason: collision with root package name */
    private static final String[] f13147b = {"-journal", "-shm", "-wal"};

    public static File a(Context context) {
        return c(context, "androidx.work.workdb");
    }

    public static File b(Context context) {
        return context.getDatabasePath("androidx.work.workdb");
    }

    private static File c(Context context, String str) {
        return new File(context.getNoBackupFilesDir(), str);
    }

    public static String d() {
        return "androidx.work.workdb";
    }

    public static void e(Context context) {
        String format;
        if (b(context).exists()) {
            i.c().a(f13146a, "Migrating WorkDatabase to the no-backup directory", new Throwable[0]);
            Map f6 = f(context);
            for (File file : f6.keySet()) {
                File file2 = (File) f6.get(file);
                if (file.exists() && file2 != null) {
                    if (file2.exists()) {
                        i.c().h(f13146a, String.format("Over-writing contents of %s", file2), new Throwable[0]);
                    }
                    if (file.renameTo(file2)) {
                        format = String.format("Migrated %s to %s", file, file2);
                    } else {
                        format = String.format("Renaming %s to %s failed", file, file2);
                    }
                    i.c().a(f13146a, format, new Throwable[0]);
                }
            }
        }
    }

    public static Map f(Context context) {
        HashMap hashMap = new HashMap();
        File b7 = b(context);
        File a7 = a(context);
        hashMap.put(b7, a7);
        for (String str : f13147b) {
            hashMap.put(new File(b7.getPath() + str), new File(a7.getPath() + str));
        }
        return hashMap;
    }
}
