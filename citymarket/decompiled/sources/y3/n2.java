package y3;

import android.content.Context;
import android.os.Environment;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import org.apache.commons.io.FileUtils;

/* loaded from: classes.dex */
public abstract class n2 {
    public static void a() {
        Context i10 = u3.g0.f34456a.i();
        b(i10, Environment.DIRECTORY_PICTURES);
        b(i10, Environment.DIRECTORY_MOVIES);
        b(i10, Environment.DIRECTORY_MUSIC);
    }

    private static void b(Context context, String str) {
        File[] listFiles;
        File externalFilesDir = context.getExternalFilesDir(str);
        if (externalFilesDir == null || !externalFilesDir.exists() || (listFiles = externalFilesDir.listFiles()) == null || listFiles.length <= 0) {
            return;
        }
        u3.g0.f34465j.b("Clear External Temp Directory: " + externalFilesDir.getPath());
        for (File file : listFiles) {
            if (!file.isDirectory()) {
                FileUtils.deleteQuietly(file);
            }
        }
    }

    public static File c(Context context, String str, String str2) {
        return d(context, str, null, str2);
    }

    public static File d(Context context, String str, String str2, String str3) {
        File externalFilesDir = context.getExternalFilesDir(str);
        if (externalFilesDir == null || !externalFilesDir.exists()) {
            throw new IOException(String.format("Could not access the external files directory path for '%s'.", str));
        }
        if (str2 == null || str2.isEmpty()) {
            str2 = new SimpleDateFormat("yyyy-MM-dd--HH-mm-ss-SSS", Locale.US).format(new Date());
        }
        return File.createTempFile(str2, str3, externalFilesDir);
    }

    public static String e() {
        return i(false).getAbsolutePath();
    }

    public static File f(boolean z10) {
        File externalCacheDir;
        Context i10 = u3.g0.f34456a.i();
        return (!z10 || (externalCacheDir = i10.getExternalCacheDir()) == null) ? i10.getCacheDir() : externalCacheDir;
    }

    public static String g() {
        return i(true).getAbsolutePath();
    }

    public static File h(String str, boolean z10) {
        File file = new File(i(z10), str);
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    public static File i(boolean z10) {
        Context i10 = u3.g0.f34456a.i();
        File externalFilesDir = (z10 && Environment.getExternalStorageState().equals("mounted")) ? u3.g0.f34456a.i().getExternalFilesDir(null) : i10.getFilesDir();
        if (externalFilesDir == null) {
            externalFilesDir = i10.getFilesDir();
        }
        if (!externalFilesDir.exists()) {
            externalFilesDir.mkdirs();
        }
        return externalFilesDir;
    }

    public static String j() {
        return f(false).getAbsolutePath();
    }

    public static boolean k(String str) {
        return str != null && (str.startsWith("file://") || str.startsWith("/mnt/") || str.startsWith("/sdcard/") || str.startsWith("/data/") || str.startsWith("/storage/"));
    }
}
