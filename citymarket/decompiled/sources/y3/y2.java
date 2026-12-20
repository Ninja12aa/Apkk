package y3;

import android.content.Context;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Enumeration;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipInputStream;
import java.util.zip.ZipOutputStream;
import org.apache.commons.io.IOUtils;

/* loaded from: classes.dex */
public class y2 {

    /* renamed from: a, reason: collision with root package name */
    private final Context f36418a;

    /* renamed from: b, reason: collision with root package name */
    private final e3.z f36419b;

    public y2(Context context, e3.z zVar) {
        this.f36418a = context;
        this.f36419b = zVar;
    }

    private static void a(InputStream inputStream, File file) {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            b(inputStream, fileOutputStream);
            fileOutputStream.close();
        } catch (Throwable th) {
            try {
                fileOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private static void b(InputStream inputStream, OutputStream outputStream) {
        byte[] bArr = new byte[1024];
        while (true) {
            int read = inputStream.read(bArr);
            if (read < 0) {
                return;
            } else {
                outputStream.write(bArr, 0, read);
            }
        }
    }

    public static void c(String str) {
        File file = new File(str);
        if (file.isDirectory()) {
            return;
        }
        file.mkdirs();
    }

    private void d(String str, String str2) {
        c(str + str2);
    }

    public static boolean h(String str, String str2) {
        c(str2);
        try {
            String canonicalPath = new File(str2).getCanonicalPath();
            ZipFile zipFile = new ZipFile(str);
            Enumeration<? extends ZipEntry> entries = zipFile.entries();
            while (entries.hasMoreElements()) {
                ZipEntry nextElement = entries.nextElement();
                File file = new File(str2, nextElement.getName());
                if (!file.getCanonicalPath().startsWith(canonicalPath)) {
                    u3.g0.f34465j.c("Error in unzip file entry canonicalPath not match");
                    return false;
                }
                if (nextElement.isDirectory()) {
                    file.mkdirs();
                } else {
                    file.getParentFile().mkdirs();
                    InputStream inputStream = zipFile.getInputStream(nextElement);
                    try {
                        a(inputStream, file);
                        if (inputStream != null) {
                            inputStream.close();
                        }
                    } finally {
                    }
                }
            }
            return true;
        } catch (IOException e10) {
            u3.g0.f34465j.c("Error in unzip file" + e10.getMessage());
            return false;
        }
    }

    public static boolean i(String[] strArr, String str) {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(str);
            try {
                ZipOutputStream zipOutputStream = new ZipOutputStream(new BufferedOutputStream(fileOutputStream));
                try {
                    byte[] bArr = new byte[80000];
                    for (int i10 = 0; i10 < strArr.length; i10++) {
                        BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(strArr[i10]), 80000);
                        String str2 = strArr[i10];
                        zipOutputStream.putNextEntry(new ZipEntry(str2.substring(str2.lastIndexOf(com.medallia.digital.mobilesdk.o2.f23978c) + 1)));
                        while (true) {
                            int read = bufferedInputStream.read(bArr, 0, 80000);
                            if (read == -1) {
                                break;
                            }
                            zipOutputStream.write(bArr, 0, read);
                        }
                        bufferedInputStream.close();
                    }
                    zipOutputStream.close();
                    fileOutputStream.close();
                    return true;
                } finally {
                }
            } finally {
            }
        } catch (IOException e10) {
            u3.g0.f34465j.c("Error in zip compress" + e10.getMessage());
            return false;
        }
    }

    protected FileOutputStream e(String str) {
        return this.f36418a.openFileOutput(str, 0);
    }

    public void f(InputStream inputStream) {
        g(inputStream, null);
    }

    public void g(InputStream inputStream, String str) {
        try {
            ZipInputStream zipInputStream = new ZipInputStream(new BufferedInputStream(inputStream));
            try {
                byte[] bArr = new byte[200000];
                while (true) {
                    ZipEntry nextEntry = zipInputStream.getNextEntry();
                    if (nextEntry == null) {
                        zipInputStream.close();
                        return;
                    }
                    u3.g0.f34465j.h("ZipHelper", "Unzipping " + nextEntry.getName());
                    if (nextEntry.isDirectory()) {
                        d(str, nextEntry.getName());
                    } else {
                        FileOutputStream e10 = e(this.f36419b.k() + nextEntry.getName().replace(".json", ""));
                        try {
                            for (int read = zipInputStream.read(bArr, 0, 200000); read != -1; read = zipInputStream.read(bArr, 0, 200000)) {
                                e10.write(bArr, 0, read);
                            }
                            zipInputStream.closeEntry();
                            IOUtils.closeQuietly((OutputStream) e10);
                        } catch (Throwable th) {
                            IOUtils.closeQuietly((OutputStream) e10);
                            throw th;
                        }
                    }
                }
            } finally {
            }
        } catch (IOException e11) {
            u3.g0.f34465j.j("ZipHelper", "Exception unzipping", e11);
        }
    }
}
