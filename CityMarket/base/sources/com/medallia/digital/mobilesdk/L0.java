package com.medallia.digital.mobilesdk;

import android.text.TextUtils;
import android.util.Pair;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.zip.GZIPInputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* JADX INFO: loaded from: classes3.dex */
final class L0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected static final String f23931a = "medalliaDigitalSDK";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected static final String f23932b = "PreviewApp";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f23933c = "com.medallia.digital.previewapp";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected static final String f23934d = "resources";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected static final String f23935e = "targetRuleEngine";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected static final String f23936f = "configuration";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected static final String f23937g = "configurationPropertyForLocale";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f23938h = "templates";

    public class a extends RunnableC2573n2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f23939a;

        public a(String str) {
            this.f23939a = str;
        }

        @Override // com.medallia.digital.mobilesdk.RunnableC2573n2
        public void a() {
            super.a();
            new File(this.f23939a).delete();
        }
    }

    public static synchronized Pair<String, Boolean> a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return b(new File(f(str)));
    }

    public static synchronized File a(String str, String str2) {
        if (!TextUtils.isEmpty(str) && str2 != null) {
            File file = new File(f(str));
            if (file.getParentFile() != null && !file.getParentFile().exists()) {
                J1.b("Directory for file was created = " + file.getParentFile().mkdirs());
            }
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                fileOutputStream.write(str2.getBytes());
                fileOutputStream.close();
                return file;
            } catch (IOException e10) {
                J1.c("Failed to store to file " + e10.getMessage());
                return null;
            }
        }
        return null;
    }

    public static synchronized File a(String str, byte[] bArr) {
        try {
            if (!TextUtils.isEmpty(str) && bArr != null) {
                File file = new File(f(str));
                try {
                    if (file.getParentFile() != null && !file.getParentFile().exists()) {
                        J1.b("Directory for file was created = " + file.getParentFile().mkdirs());
                    }
                    BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
                    bufferedOutputStream.write(bArr);
                    bufferedOutputStream.flush();
                    bufferedOutputStream.close();
                    return file;
                } catch (IOException unused) {
                    return null;
                }
            }
            return null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public static synchronized Boolean a(File file) {
        if (file == null) {
            return null;
        }
        return Boolean.valueOf(file.delete());
    }

    public static synchronized ArrayList<Pair<String, Boolean>> a(String str, File file) {
        Pair<String, Boolean> pairB;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        ArrayList<Pair<String, Boolean>> arrayList = new ArrayList<>();
        File file2 = new File(f(str));
        if (!file2.exists() || !file2.isDirectory()) {
            return null;
        }
        File[] fileArrListFiles = file2.listFiles();
        if (fileArrListFiles != null) {
            for (File file3 : fileArrListFiles) {
                if (file3 != null && !file3.equals(file) && (pairB = b(file3)) != null) {
                    arrayList.add(pairB);
                }
            }
        }
        return arrayList;
    }

    public static synchronized void a() {
        J1.a("Files");
        b(new File(d()));
    }

    public static double b() {
        File file = new File(d());
        if (file.exists() && file.isDirectory()) {
            return C2589q0.a(c(file));
        }
        return 0.0d;
    }

    private static Pair<String, Boolean> b(File file) {
        File[] fileArrListFiles;
        if (!file.exists()) {
            return null;
        }
        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                b(file2);
            }
        }
        boolean zDelete = file.delete();
        J1.b("File was deleted = " + zDelete);
        return new Pair<>(file.getPath(), Boolean.valueOf(zDelete));
    }

    public static synchronized Boolean b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        File file = new File(f(str));
        if (!file.exists()) {
            return null;
        }
        if (!file.isDirectory()) {
            return Boolean.valueOf(file.delete());
        }
        Pair<String, Boolean> pairB = b(file);
        if (pairB == null) {
            return null;
        }
        return (Boolean) pairB.second;
    }

    private static String b(String str, File file) throws IOException {
        String canonicalPath = new File(file, str).getCanonicalPath();
        if (canonicalPath.startsWith(file.getCanonicalPath())) {
            return canonicalPath;
        }
        return null;
    }

    public static double c() {
        return C2589q0.a(c(new File(f(f23934d))));
    }

    private static long c(File file) {
        File[] fileArrListFiles;
        long jC = 0;
        if (file != null && file.exists() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                jC += file2.isDirectory() ? c(file2) : file2.length();
            }
        }
        return jC;
    }

    public static void c(String str) {
        S3.b().a().execute(new a(str));
    }

    public static synchronized File d(String str) {
        if (str == null) {
            return null;
        }
        return new File(f(str));
    }

    public static String d() {
        String path = S1.c().b().getFilesDir().getPath();
        return (path.isEmpty() || !path.contains(f23933c)) ? path.concat("/medalliaDigitalSDK") : path.concat("/PreviewApp");
    }

    public static synchronized boolean d(File file) {
        if (file != null) {
            if (file.exists()) {
                return true;
            }
        }
        return false;
    }

    public static double e() {
        return C2589q0.a(c(new File(f(f23935e))));
    }

    public static FileInputStream e(String str) {
        try {
            return new FileInputStream(new File(str));
        } catch (FileNotFoundException e10) {
            J1.c(e10.getMessage());
            return null;
        }
    }

    public static synchronized String e(File file) {
        if (file != null) {
            try {
                if (file.exists()) {
                    StringBuilder sb2 = new StringBuilder();
                    try {
                        BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
                        while (true) {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                break;
                            }
                            sb2.append(line);
                        }
                        bufferedReader.close();
                    } catch (IOException e10) {
                        J1.c(e10.getMessage());
                    }
                    return sb2.toString();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return null;
    }

    public static double f() {
        return C2589q0.a(c(new File(f(f23938h))));
    }

    public static String f(String str) {
        if (str == null || !str.startsWith(d())) {
            return (str == null || !str.startsWith(W0.f24417c)) ? Dc.a.l(d(), W0.f24417c, str) : androidx.camera.camera2.pipe.internal.j.l(d(), str);
        }
        return str;
    }

    public static String g(String str) {
        if (str == null) {
            return null;
        }
        String strF = f(str);
        StringBuilder sb2 = new StringBuilder();
        try {
            File file = new File(strF);
            byte[] bArr = new byte[(int) file.length()];
            new DataInputStream(new BufferedInputStream(new FileInputStream(file))).readFully(bArr);
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            GZIPInputStream gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(gZIPInputStream, StandardCharsets.UTF_8));
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                sb2.append(line);
            }
            bufferedReader.close();
            gZIPInputStream.close();
            byteArrayInputStream.close();
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
        return sb2.toString();
    }

    public static boolean h(String str) {
        if (str == null) {
            return false;
        }
        String strF = f("");
        try {
            ZipInputStream zipInputStream = new ZipInputStream(new BufferedInputStream(new FileInputStream(f(str))));
            byte[] bArr = new byte[1024];
            while (true) {
                ZipEntry nextEntry = zipInputStream.getNextEntry();
                if (nextEntry == null) {
                    zipInputStream.close();
                    return true;
                }
                String strB = b(nextEntry.getName(), new File(strF));
                if (strB == null) {
                    J1.c("ZIP entry tried to write outside destination directory");
                    return false;
                }
                if (nextEntry.isDirectory()) {
                    new File(strB).mkdirs();
                } else {
                    new File(strB).getParentFile().mkdirs();
                    FileOutputStream fileOutputStream = new FileOutputStream(strB);
                    while (true) {
                        int i10 = zipInputStream.read(bArr);
                        if (i10 == -1) {
                            break;
                        }
                        fileOutputStream.write(bArr, 0, i10);
                    }
                    fileOutputStream.close();
                    zipInputStream.closeEntry();
                }
            }
        } catch (Exception e10) {
            J1.c(android.support.v4.media.session.c.i(e10, new StringBuilder("Could not unzip item ")));
            return false;
        }
    }
}
