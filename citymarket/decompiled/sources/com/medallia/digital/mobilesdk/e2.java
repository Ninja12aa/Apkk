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
import java.util.ArrayList;
import java.util.zip.GZIPInputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* loaded from: classes3.dex */
final class e2 {

    /* renamed from: a, reason: collision with root package name */
    protected static final String f23333a = "medalliaDigitalSDK";

    /* renamed from: b, reason: collision with root package name */
    protected static final String f23334b = "PreviewApp";

    /* renamed from: c, reason: collision with root package name */
    private static final String f23335c = "com.medallia.digital.previewapp";

    /* renamed from: d, reason: collision with root package name */
    protected static final String f23336d = "resources";

    /* renamed from: e, reason: collision with root package name */
    protected static final String f23337e = "targetRuleEngine";

    /* renamed from: f, reason: collision with root package name */
    protected static final String f23338f = "configuration";

    /* renamed from: g, reason: collision with root package name */
    protected static final String f23339g = "configurationPropertyForLocale";

    /* renamed from: h, reason: collision with root package name */
    private static final String f23340h = "templates";

    /* renamed from: i, reason: collision with root package name */
    private static final String f23341i = "UTF-8";

    static class a extends t4 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f23342a;

        a(String str) {
            this.f23342a = str;
        }

        @Override // com.medallia.digital.mobilesdk.t4
        public void a() {
            super.a();
            new File(this.f23342a).delete();
        }
    }

    e2() {
    }

    protected static synchronized Pair<String, Boolean> a(String str) {
        synchronized (e2.class) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            return b(new File(f(str)));
        }
    }

    protected static double b() {
        File file = new File(d());
        if (file.exists() && file.isDirectory()) {
            return l1.a(c(file));
        }
        return 0.0d;
    }

    protected static double c() {
        return l1.a(c(new File(f(f23336d))));
    }

    protected static synchronized File d(String str) {
        synchronized (e2.class) {
            if (str == null) {
                return null;
            }
            return new File(f(str));
        }
    }

    protected static double e() {
        return l1.a(c(new File(f(f23337e))));
    }

    protected static double f() {
        return l1.a(c(new File(f(f23340h))));
    }

    protected static String g(String str) {
        if (str == null) {
            return null;
        }
        String f10 = f(str);
        StringBuilder sb2 = new StringBuilder();
        try {
            File file = new File(f10);
            byte[] bArr = new byte[(int) file.length()];
            new DataInputStream(new BufferedInputStream(new FileInputStream(file))).readFully(bArr);
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            GZIPInputStream gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(gZIPInputStream, "UTF-8"));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                sb2.append(readLine);
            }
            bufferedReader.close();
            gZIPInputStream.close();
            byteArrayInputStream.close();
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
        return sb2.toString();
    }

    protected static boolean h(String str) {
        if (str == null) {
            return false;
        }
        String f10 = f("");
        try {
            ZipInputStream zipInputStream = new ZipInputStream(new BufferedInputStream(new FileInputStream(f(str))));
            byte[] bArr = new byte[1024];
            while (true) {
                ZipEntry nextEntry = zipInputStream.getNextEntry();
                if (nextEntry == null) {
                    zipInputStream.close();
                    return true;
                }
                String b10 = b(nextEntry.getName(), new File(f10));
                if (b10 == null) {
                    z3.c("ZIP entry tried to write outside destination directory");
                    return false;
                }
                if (nextEntry.isDirectory()) {
                    new File(b10).mkdirs();
                } else {
                    new File(b10).getParentFile().mkdirs();
                    FileOutputStream fileOutputStream = new FileOutputStream(b10);
                    while (true) {
                        int read = zipInputStream.read(bArr);
                        if (read == -1) {
                            break;
                        }
                        fileOutputStream.write(bArr, 0, read);
                    }
                    fileOutputStream.close();
                    zipInputStream.closeEntry();
                }
            }
        } catch (Exception e10) {
            z3.c("Could not unzip item " + e10.getMessage());
            return false;
        }
    }

    protected static synchronized File a(String str, String str2) {
        synchronized (e2.class) {
            if (!TextUtils.isEmpty(str) && str2 != null) {
                File file = new File(f(str));
                if (file.getParentFile() != null && !file.getParentFile().exists()) {
                    z3.b("Directory for file was created = " + file.getParentFile().mkdirs());
                }
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    fileOutputStream.write(str2.getBytes());
                    fileOutputStream.close();
                    return file;
                } catch (IOException e10) {
                    z3.c("Failed to store to file " + e10.getMessage());
                    return null;
                }
            }
            return null;
        }
    }

    private static Pair<String, Boolean> b(File file) {
        File[] listFiles;
        if (!file.exists()) {
            return null;
        }
        if (file.isDirectory() && (listFiles = file.listFiles()) != null) {
            for (File file2 : listFiles) {
                b(file2);
            }
        }
        boolean delete = file.delete();
        z3.b("File was deleted = " + delete);
        return new Pair<>(file.getPath(), Boolean.valueOf(delete));
    }

    private static long c(File file) {
        File[] listFiles;
        long j10 = 0;
        if (file != null && file.exists() && (listFiles = file.listFiles()) != null) {
            for (File file2 : listFiles) {
                j10 += file2.isDirectory() ? c(file2) : file2.length();
            }
        }
        return j10;
    }

    protected static String d() {
        String path = g4.c().b().getFilesDir().getPath();
        return (path.isEmpty() || !path.contains(f23335c)) ? String.format("%s/%s", path, f23333a) : String.format("%s/%s", path, f23334b);
    }

    protected static FileInputStream e(String str) {
        try {
            return new FileInputStream(new File(str));
        } catch (FileNotFoundException e10) {
            z3.c(e10.getMessage());
            return null;
        }
    }

    protected static String f(String str) {
        return (str == null || !str.startsWith(d())) ? (str == null || !str.startsWith(o2.f23978c)) ? String.format("%s/%s", d(), str) : String.format("%s%s", d(), str) : str;
    }

    protected static synchronized File a(String str, byte[] bArr) {
        synchronized (e2.class) {
            try {
                if (!TextUtils.isEmpty(str) && bArr != null) {
                    File file = new File(f(str));
                    try {
                        if (file.getParentFile() != null && !file.getParentFile().exists()) {
                            z3.b("Directory for file was created = " + file.getParentFile().mkdirs());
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
    }

    protected static synchronized Boolean b(String str) {
        synchronized (e2.class) {
            Boolean bool = null;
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
            Pair<String, Boolean> b10 = b(file);
            if (b10 != null) {
                bool = (Boolean) b10.second;
            }
            return bool;
        }
    }

    protected static void c(String str) {
        v7.b().a().execute(new a(str));
    }

    protected static synchronized boolean d(File file) {
        boolean z10;
        synchronized (e2.class) {
            if (file != null) {
                z10 = file.exists();
            }
        }
        return z10;
    }

    protected static synchronized String e(File file) {
        synchronized (e2.class) {
            if (file != null) {
                try {
                    if (file.exists()) {
                        StringBuilder sb2 = new StringBuilder();
                        try {
                            BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
                            while (true) {
                                String readLine = bufferedReader.readLine();
                                if (readLine == null) {
                                    break;
                                }
                                sb2.append(readLine);
                            }
                            bufferedReader.close();
                        } catch (IOException e10) {
                            z3.c(e10.getMessage());
                        }
                        return sb2.toString();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return null;
        }
    }

    protected static synchronized Boolean a(File file) {
        synchronized (e2.class) {
            if (file == null) {
                return null;
            }
            return Boolean.valueOf(file.delete());
        }
    }

    private static String b(String str, File file) {
        String canonicalPath = new File(file, str).getCanonicalPath();
        if (canonicalPath.startsWith(file.getCanonicalPath())) {
            return canonicalPath;
        }
        return null;
    }

    protected static synchronized ArrayList<Pair<String, Boolean>> a(String str, File file) {
        Pair<String, Boolean> b10;
        synchronized (e2.class) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            ArrayList<Pair<String, Boolean>> arrayList = new ArrayList<>();
            File file2 = new File(f(str));
            if (!file2.exists() || !file2.isDirectory()) {
                return null;
            }
            File[] listFiles = file2.listFiles();
            if (listFiles != null) {
                for (File file3 : listFiles) {
                    if (file3 != null && !file3.equals(file) && (b10 = b(file3)) != null) {
                        arrayList.add(b10);
                    }
                }
            }
            return arrayList;
        }
    }

    protected static synchronized void a() {
        synchronized (e2.class) {
            z3.a("Files");
            b(new File(d()));
        }
    }
}
