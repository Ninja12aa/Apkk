package I8;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3018a = AbstractC0635c.s().getFilesDir().getPath();

    public static boolean d(File file) {
        File[] fileArrListFiles;
        if (!file.exists() || !file.isDirectory() || (fileArrListFiles = file.listFiles()) == null || fileArrListFiles.length == 0) {
            return false;
        }
        for (File file2 : fileArrListFiles) {
            if (file2.isFile()) {
                if (!file2.delete()) {
                    W.c("hmsSdk", "delete file failed : " + file2.getName());
                }
            } else if (file2.isDirectory()) {
                d(file2);
            }
        }
        return file.delete();
    }

    public static void e() {
        d(new File(AbstractC0635c.s().getFilesDir().getPath() + "/hms"));
    }

    public final String a(String str) {
        return this.f3018a + "/hms/component/".replace("component", str);
    }

    public final void b(String str, String str2) throws Throwable {
        boolean zCreateNewFile;
        File file = new File(a(str));
        File file2 = new File(a(str), "hianalytics_".concat(str));
        if (!file.exists() && file.mkdirs()) {
            W.c("hmsSdk", "file directory is mkdirs");
        }
        if (file2.exists()) {
            zCreateNewFile = true;
        } else {
            try {
                zCreateNewFile = file2.createNewFile();
            } catch (IOException unused) {
                W.f("hmsSdk", "create new file error!");
                zCreateNewFile = false;
            }
        }
        if (zCreateNewFile) {
            B8.h.g(file2, str2);
        } else {
            W.f("hmsSdk", "refreshComponent():file is not found,and file is create failed");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.io.Closeable, java.io.FileInputStream] */
    public final String c(String str) throws Throwable {
        boolean zCreateNewFile;
        ?? fileInputStream;
        String str2;
        ?? r10;
        String str3;
        File file = new File(a(str), "hianalytics_".concat(str));
        if (file.exists()) {
            zCreateNewFile = true;
        } else {
            try {
                zCreateNewFile = file.createNewFile();
            } catch (IOException unused) {
                W.f("hmsSdk", "create new file error!");
                zCreateNewFile = false;
            }
        }
        if (!zCreateNewFile) {
            String strC = S8.b.c(128);
            B8.h.g(file, strC);
            return strC;
        }
        String str4 = "";
        ?? r11 = 0;
        ?? r12 = 0;
        ?? r13 = 0;
        try {
            try {
                fileInputStream = new FileInputStream(file);
                try {
                    C0651t c0651t = new C0651t(1024);
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i10 = fileInputStream.read(bArr);
                        if (i10 == -1) {
                            break;
                        }
                        c0651t.a(i10, bArr);
                    }
                    int i11 = c0651t.f3085b;
                    if (i11 == 0) {
                        B8.h.f(fileInputStream);
                        r11 = i11;
                        str3 = str4;
                    } else {
                        String str5 = new String(c0651t.b(), "UTF-8");
                        B8.h.f(fileInputStream);
                        str3 = str5;
                        r11 = str5;
                    }
                } catch (FileNotFoundException unused2) {
                    r12 = fileInputStream;
                    str2 = "getInfoFromFile(): No files need to be read";
                    r10 = r12;
                    W.f("hmsSdk", str2);
                    B8.h.f(r10);
                    r11 = r10;
                    str3 = str4;
                } catch (IOException unused3) {
                    r13 = fileInputStream;
                    str2 = "getInfoFromFile(): stream.read or new string exception";
                    r10 = r13;
                    W.f("hmsSdk", str2);
                    B8.h.f(r10);
                    r11 = r10;
                    str3 = str4;
                } catch (Throwable th) {
                    th = th;
                    B8.h.f(fileInputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                fileInputStream = r11;
            }
        } catch (FileNotFoundException unused4) {
        } catch (IOException unused5) {
        }
        return str3;
    }
}
