package com.huawei.secure.android.common.util;

import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.huawei.location.sdm.Sdm$$ExternalSyntheticApiModelOutline0;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipInputStream;

/* loaded from: classes5.dex */
public class ZipUtil {
    private static final String a = "ZipUtil";
    private static final int b = 104857600;
    private static final int c = 100;
    private static final int d = 4096;
    private static final String e = "..";
    private static final String[] f = {"..\\", "../", "./", ".\\.\\", "%00", "..%2F", "..%5C", ".%2F"};

    /* JADX WARN: Code restructure failed: missing block: B:108:0x006f, code lost:
    
        android.util.Log.e(r9, "zipPath is a invalid path: " + d(r6));
        r8 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00f3, code lost:
    
        r8 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00f5, code lost:
    
        android.util.Log.e(r8, "unzipFileNew: over than top size");
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00f8, code lost:
    
        r9 = false;
        r11 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x00fb, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01b3  */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.io.Closeable, java.util.zip.ZipFile] */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static List<File> a(File file, File file2, long j, boolean z, boolean z2) {
        String str;
        boolean z3;
        boolean z4;
        ZipFile m;
        boolean z5;
        ZipEntry nextElement;
        String name;
        BufferedInputStream bufferedInputStream;
        BufferedOutputStream bufferedOutputStream;
        FileOutputStream fileOutputStream = null;
        if (file == null || file2 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        String str2 = a;
        boolean z6 = true;
        try {
            if (!z2) {
                m = new ZipFile(file);
            } else {
                LogsUtil.i(a, "not a utf8 zip file, use gbk open zip file : " + file);
                Sdm$$ExternalSyntheticApiModelOutline0.m4460m();
                m = Sdm$$ExternalSyntheticApiModelOutline0.m(file, Charset.forName("GBK"));
            }
            ?? r10 = m;
            try {
                try {
                    Enumeration<? extends ZipEntry> entries = r10.entries();
                    boolean z7 = true;
                    int i = 0;
                    while (true) {
                        try {
                            if (!entries.hasMoreElements()) {
                                z5 = z7;
                                break;
                            }
                            try {
                                nextElement = entries.nextElement();
                                name = nextElement.getName();
                            } catch (IllegalArgumentException e2) {
                                str = str2;
                                LogsUtil.i(str, "not a utf8 zip file, IllegalArgumentException : " + e2.getMessage());
                                if (Build.VERSION.SDK_INT >= 24) {
                                    List<File> a2 = a(file, file2, j, z, true);
                                    IOUtil.closeSecure((Closeable) r10);
                                    if (!z7) {
                                        a(arrayList);
                                    }
                                    return a2;
                                }
                                LogsUtil.e(str, "File is not a utf8 zip file and Build.VERSION_CODES < 24");
                            }
                            if (!TextUtils.isEmpty(name)) {
                                String normalize = Normalizer.normalize(name, Normalizer.Form.NFKC);
                                if (e(normalize)) {
                                    break;
                                }
                                File file3 = new File(file2, normalize.replaceAll("\\\\", "/"));
                                if (z && file3.exists() && file3.isFile()) {
                                    e(file3);
                                }
                                arrayList.add(file3);
                                if (nextElement.isDirectory()) {
                                    if (!a(file3)) {
                                        IOUtil.closeSecure((Closeable) r10);
                                        a(arrayList);
                                        return null;
                                    }
                                } else {
                                    if (!b(file3)) {
                                        IOUtil.closeSecure((Closeable) r10);
                                        a(arrayList);
                                        return null;
                                    }
                                    try {
                                        bufferedInputStream = new BufferedInputStream(r10.getInputStream(nextElement));
                                        try {
                                            FileOutputStream fileOutputStream2 = new FileOutputStream(file3);
                                            try {
                                                bufferedOutputStream = new BufferedOutputStream(fileOutputStream2);
                                                try {
                                                    byte[] bArr = new byte[1024];
                                                    while (true) {
                                                        int read = bufferedInputStream.read(bArr);
                                                        if (read == -1) {
                                                            str = str2;
                                                            z3 = false;
                                                            break;
                                                        }
                                                        i += read;
                                                        String str3 = str2;
                                                        if (i > j) {
                                                            break;
                                                        }
                                                        try {
                                                            bufferedOutputStream.write(bArr, 0, read);
                                                            str2 = str3;
                                                        } catch (Throwable th) {
                                                            th = th;
                                                            fileOutputStream = fileOutputStream2;
                                                            IOUtil.closeSecure((InputStream) bufferedInputStream);
                                                            IOUtil.closeSecure((OutputStream) bufferedOutputStream);
                                                            IOUtil.closeSecure((OutputStream) fileOutputStream);
                                                            throw th;
                                                        }
                                                    }
                                                    try {
                                                        IOUtil.closeSecure((InputStream) bufferedInputStream);
                                                        IOUtil.closeSecure((OutputStream) bufferedOutputStream);
                                                        IOUtil.closeSecure((OutputStream) fileOutputStream2);
                                                        str2 = str;
                                                    } catch (IOException e3) {
                                                        e = e3;
                                                        fileOutputStream = r10;
                                                        try {
                                                            Log.e(str, "unzip new IOException : " + e.getMessage());
                                                            IOUtil.closeSecure((Closeable) fileOutputStream);
                                                            a(arrayList);
                                                            return arrayList;
                                                        } catch (Throwable th2) {
                                                            th = th2;
                                                            z4 = z3;
                                                            z6 = z4;
                                                            IOUtil.closeSecure((Closeable) fileOutputStream);
                                                            if (!z6) {
                                                            }
                                                            throw th;
                                                        }
                                                    }
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                }
                                            } catch (Throwable th4) {
                                                th = th4;
                                                bufferedOutputStream = null;
                                            }
                                        } catch (Throwable th5) {
                                            th = th5;
                                            bufferedOutputStream = null;
                                        }
                                    } catch (Throwable th6) {
                                        th = th6;
                                        bufferedInputStream = null;
                                        bufferedOutputStream = null;
                                    }
                                }
                            }
                            str = str2;
                            str2 = str;
                        } catch (Throwable th7) {
                            th = th7;
                            fileOutputStream = r10;
                            z4 = z7;
                            z6 = z4;
                            IOUtil.closeSecure((Closeable) fileOutputStream);
                            if (!z6) {
                                a(arrayList);
                            }
                            throw th;
                        }
                    }
                    IOUtil.closeSecure((Closeable) r10);
                    if (!z5) {
                        a(arrayList);
                    }
                } catch (Throwable th8) {
                    th = th8;
                    z4 = true;
                    fileOutputStream = r10;
                }
            } catch (IOException e4) {
                e = e4;
                str = str2;
                z3 = false;
            }
        } catch (IOException e5) {
            e = e5;
            str = a;
            z3 = false;
        } catch (Throwable th9) {
            th = th9;
            IOUtil.closeSecure((Closeable) fileOutputStream);
            if (!z6) {
            }
            throw th;
        }
        return arrayList;
    }

    private static boolean b(File file) {
        if (file == null) {
            return false;
        }
        if (file.exists()) {
            return file.isFile();
        }
        if (!a(file.getParentFile())) {
            return false;
        }
        try {
            return file.createNewFile();
        } catch (IOException unused) {
            Log.e(a, "createOrExistsFile IOException ");
            return false;
        }
    }

    private static File c(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return b(str);
    }

    private static String d(String str) {
        int lastIndexOf;
        return (TextUtils.isEmpty(str) || (lastIndexOf = str.lastIndexOf(File.separator)) == -1) ? str : str.substring(lastIndexOf + 1);
    }

    private static void e(File file) {
        if (file == null) {
            return;
        }
        if (file.isFile()) {
            c(file);
            return;
        }
        if (file.isDirectory()) {
            File[] listFiles = file.listFiles();
            if (listFiles != null && listFiles.length != 0) {
                for (File file2 : listFiles) {
                    e(file2);
                }
                c(file);
                return;
            }
            c(file);
        }
    }

    @Deprecated
    public static boolean unZip(String str, String str2, boolean z) throws SecurityCommonException {
        return unZip(str, str2, 104857600L, 100, z);
    }

    public static List<File> unZipNew(String str, String str2, boolean z) throws SecurityCommonException {
        return unZipNew(str, str2, 104857600L, 100, z);
    }

    private static void c(File file) {
        if (file == null || file.delete()) {
            return;
        }
        LogsUtil.e(a, "delete file error");
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x00d2, code lost:
    
        android.util.Log.e(com.huawei.secure.android.common.util.ZipUtil.a, "unzip  over than top size");
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00d7, code lost:
    
        r2 = 0;
        r10 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0071, code lost:
    
        android.util.Log.e(com.huawei.secure.android.common.util.ZipUtil.a, "zipPath is a invalid path: " + d(r13));
        r2 = r3;
        r10 = r2;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x015f  */
    @Deprecated
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean unZip(String str, String str2, long j, int i, boolean z) throws SecurityCommonException {
        ZipInputStream zipInputStream;
        BufferedOutputStream bufferedOutputStream;
        FileOutputStream fileOutputStream;
        int i2;
        FileOutputStream fileOutputStream2;
        FileInputStream fileInputStream;
        boolean z2;
        FileOutputStream fileOutputStream3;
        String str3 = str2;
        int i3 = 0;
        if (!a(str, str2, j, i)) {
            return false;
        }
        if (str3.endsWith(File.separator) && str2.length() > File.separator.length()) {
            str3 = str3.substring(0, str2.length() - File.separator.length());
        }
        int i4 = 4096;
        byte[] bArr = new byte[4096];
        ArrayList arrayList = new ArrayList();
        FileInputStream fileInputStream2 = null;
        BufferedOutputStream bufferedOutputStream2 = null;
        fileInputStream2 = null;
        try {
            fileInputStream = new FileInputStream(str);
            try {
                zipInputStream = new ZipInputStream(new BufferedInputStream(fileInputStream));
                int i5 = 0;
                int i6 = 1;
                fileOutputStream2 = null;
                while (true) {
                    try {
                        try {
                            ZipEntry nextEntry = zipInputStream.getNextEntry();
                            if (nextEntry == null) {
                                i2 = i3;
                                break;
                            }
                            String replaceAll = nextEntry.getName().replaceAll("\\\\", "/");
                            File file = new File(str3, replaceAll);
                            String normalize = Normalizer.normalize(replaceAll, Normalizer.Form.NFKC);
                            if (e(normalize)) {
                                break;
                            }
                            if (z && file.exists() && file.isFile()) {
                                e(file);
                            }
                            if (nextEntry.isDirectory()) {
                                d(file);
                                arrayList.add(file);
                                i2 = i3;
                            } else {
                                File parentFile = file.getParentFile();
                                if (parentFile != null && !parentFile.exists()) {
                                    d(parentFile);
                                }
                                fileOutputStream = new FileOutputStream(file);
                                try {
                                    bufferedOutputStream = new BufferedOutputStream(fileOutputStream);
                                    while (true) {
                                        try {
                                            try {
                                                int read = zipInputStream.read(bArr, i3, i4);
                                                if (read == -1) {
                                                    i2 = i3;
                                                    break;
                                                }
                                                i5 += read;
                                                if (i5 <= j) {
                                                    bufferedOutputStream.write(bArr, 0, read);
                                                    i3 = 0;
                                                    i4 = 4096;
                                                } else {
                                                    try {
                                                        break;
                                                    } catch (IOException e2) {
                                                        e = e2;
                                                        fileOutputStream3 = fileOutputStream;
                                                        i2 = 0;
                                                        fileOutputStream = fileOutputStream3;
                                                        fileInputStream2 = fileInputStream;
                                                        try {
                                                            LogsUtil.e(a, "Unzip IOException : " + e.getMessage());
                                                            z2 = i2;
                                                            fileInputStream = fileInputStream2;
                                                            bufferedOutputStream2 = bufferedOutputStream;
                                                            fileOutputStream2 = fileOutputStream;
                                                            a(fileInputStream, bufferedOutputStream2, zipInputStream, fileOutputStream2);
                                                            if (z2 == 0) {
                                                            }
                                                            return z2;
                                                        } catch (Throwable th) {
                                                            th = th;
                                                            a(fileInputStream2, bufferedOutputStream, zipInputStream, fileOutputStream);
                                                            throw th;
                                                        }
                                                    }
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                                fileInputStream2 = fileInputStream;
                                                a(fileInputStream2, bufferedOutputStream, zipInputStream, fileOutputStream);
                                                throw th;
                                            }
                                        } catch (IOException e3) {
                                            e = e3;
                                            i2 = i3;
                                        }
                                    }
                                    try {
                                        arrayList.add(file);
                                        bufferedOutputStream.flush();
                                        IOUtil.closeSecure((OutputStream) bufferedOutputStream);
                                        IOUtil.closeSecure((OutputStream) fileOutputStream);
                                        bufferedOutputStream2 = bufferedOutputStream;
                                        fileOutputStream2 = fileOutputStream;
                                    } catch (IOException e4) {
                                        e = e4;
                                        fileOutputStream3 = fileOutputStream;
                                        fileOutputStream = fileOutputStream3;
                                        fileInputStream2 = fileInputStream;
                                        LogsUtil.e(a, "Unzip IOException : " + e.getMessage());
                                        z2 = i2;
                                        fileInputStream = fileInputStream2;
                                        bufferedOutputStream2 = bufferedOutputStream;
                                        fileOutputStream2 = fileOutputStream;
                                        a(fileInputStream, bufferedOutputStream2, zipInputStream, fileOutputStream2);
                                        if (z2 == 0) {
                                        }
                                        return z2;
                                    }
                                } catch (IOException e5) {
                                    e = e5;
                                    i2 = i3;
                                    bufferedOutputStream = bufferedOutputStream2;
                                    fileInputStream2 = fileInputStream;
                                    LogsUtil.e(a, "Unzip IOException : " + e.getMessage());
                                    z2 = i2;
                                    fileInputStream = fileInputStream2;
                                    bufferedOutputStream2 = bufferedOutputStream;
                                    fileOutputStream2 = fileOutputStream;
                                    a(fileInputStream, bufferedOutputStream2, zipInputStream, fileOutputStream2);
                                    if (z2 == 0) {
                                    }
                                    return z2;
                                } catch (Throwable th3) {
                                    th = th3;
                                    bufferedOutputStream = bufferedOutputStream2;
                                    fileInputStream2 = fileInputStream;
                                    a(fileInputStream2, bufferedOutputStream, zipInputStream, fileOutputStream);
                                    throw th;
                                }
                            }
                            try {
                                zipInputStream.closeEntry();
                                i3 = i2;
                                i4 = 4096;
                            } catch (IOException e6) {
                                e = e6;
                                FileOutputStream fileOutputStream4 = fileOutputStream2;
                                bufferedOutputStream = bufferedOutputStream2;
                                fileOutputStream3 = fileOutputStream4;
                                fileOutputStream = fileOutputStream3;
                                fileInputStream2 = fileInputStream;
                                LogsUtil.e(a, "Unzip IOException : " + e.getMessage());
                                z2 = i2;
                                fileInputStream = fileInputStream2;
                                bufferedOutputStream2 = bufferedOutputStream;
                                fileOutputStream2 = fileOutputStream;
                                a(fileInputStream, bufferedOutputStream2, zipInputStream, fileOutputStream2);
                                if (z2 == 0) {
                                }
                                return z2;
                            }
                        } catch (IOException e7) {
                            e = e7;
                            i2 = i3;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        fileOutputStream = fileOutputStream2;
                    }
                }
                try {
                    IOUtil.closeSecure((InputStream) zipInputStream);
                    IOUtil.closeSecure((InputStream) fileInputStream);
                    z2 = i6;
                } catch (IOException e8) {
                    e = e8;
                    fileOutputStream = fileOutputStream2;
                    bufferedOutputStream = bufferedOutputStream2;
                    fileInputStream2 = fileInputStream;
                    LogsUtil.e(a, "Unzip IOException : " + e.getMessage());
                    z2 = i2;
                    fileInputStream = fileInputStream2;
                    bufferedOutputStream2 = bufferedOutputStream;
                    fileOutputStream2 = fileOutputStream;
                    a(fileInputStream, bufferedOutputStream2, zipInputStream, fileOutputStream2);
                    if (z2 == 0) {
                    }
                    return z2;
                }
            } catch (IOException e9) {
                e = e9;
                i2 = 0;
                zipInputStream = null;
                bufferedOutputStream = null;
                fileOutputStream = null;
            } catch (Throwable th5) {
                th = th5;
                zipInputStream = null;
                bufferedOutputStream = null;
                fileOutputStream = null;
            }
        } catch (IOException e10) {
            e = e10;
            i2 = 0;
            zipInputStream = null;
            bufferedOutputStream = null;
            fileOutputStream = null;
        } catch (Throwable th6) {
            th = th6;
            zipInputStream = null;
            bufferedOutputStream = null;
            fileOutputStream = null;
        }
        a(fileInputStream, bufferedOutputStream2, zipInputStream, fileOutputStream2);
        if (z2 == 0) {
            a(arrayList);
        }
        return z2;
    }

    public static List<File> unZipNew(String str, String str2, long j, int i, boolean z) throws SecurityCommonException {
        if (!a(str, str2, j, i)) {
            return null;
        }
        if (str2.endsWith(File.separator) && str2.length() > File.separator.length()) {
            str2 = str2.substring(0, str2.length() - File.separator.length());
        }
        return a(c(str), c(str2), j, z, false);
    }

    private static void d(File file) {
        if (file == null || file.exists() || file.mkdirs()) {
            return;
        }
        LogsUtil.e(a, "mkdirs error , files exists or IOException.");
    }

    private static File b(String str) {
        a(str);
        return new File(str);
    }

    private static boolean e(String str) {
        if (TextUtils.isEmpty(str)) {
            Log.e(a, "isContainInvalidStr: name is null");
            return false;
        }
        if (str.equals(e)) {
            return true;
        }
        for (String str2 : f) {
            if (str.contains(str2)) {
                return true;
            }
        }
        return false;
    }

    private static void a(String str) {
        if (TextUtils.isEmpty(str) || !e(str)) {
            return;
        }
        Log.e(a, "IllegalArgumentException--path is not a standard path");
        throw new IllegalArgumentException("path is not a standard path");
    }

    private static boolean a(File file) {
        return file != null && (!file.exists() ? !file.mkdirs() : !file.isDirectory());
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:28:0x00c2
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1166)
        	at jadx.core.dex.visitors.regions.RegionMaker.processTryCatchBlocks(RegionMaker.java:1022)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:55)
        */
    private static boolean a(java.lang.String r18, long r19, int r21, boolean r22) {
        /*
            r1 = r18
            r2 = r19
            r4 = r21
            java.lang.String r0 = "not a utf8 zip file, use gbk open zip file : "
            java.lang.String r5 = "close zipFile IOException "
            java.lang.String r6 = "ZipUtil"
            r7 = 0
            r8 = 0
            if (r22 != 0) goto L1a
            java.util.zip.ZipFile r0 = new java.util.zip.ZipFile     // Catch: java.lang.Throwable -> L17 java.io.IOException -> La3
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L17 java.io.IOException -> La3
        L15:
            r7 = r0
            goto L37
        L17:
            r0 = move-exception
            goto Lc6
        L1a:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L17 java.io.IOException -> La3
            r9.<init>(r0)     // Catch: java.lang.Throwable -> L17 java.io.IOException -> La3
            r9.append(r1)     // Catch: java.lang.Throwable -> L17 java.io.IOException -> La3
            java.lang.String r0 = r9.toString()     // Catch: java.lang.Throwable -> L17 java.io.IOException -> La3
            com.huawei.secure.android.common.util.LogsUtil.i(r6, r0)     // Catch: java.lang.Throwable -> L17 java.io.IOException -> La3
            com.huawei.location.sdm.Sdm$$ExternalSyntheticApiModelOutline0.m4460m()     // Catch: java.lang.Throwable -> L17 java.io.IOException -> La3
            java.lang.String r0 = "GBK"
            java.nio.charset.Charset r0 = java.nio.charset.Charset.forName(r0)     // Catch: java.lang.Throwable -> L17 java.io.IOException -> La3
            java.util.zip.ZipFile r0 = com.huawei.location.sdm.Sdm$$ExternalSyntheticApiModelOutline0.m(r1, r0)     // Catch: java.lang.Throwable -> L17 java.io.IOException -> La3
            goto L15
        L37:
            java.util.Enumeration r9 = r7.entries()     // Catch: java.lang.Throwable -> L17 java.io.IOException -> La3
            r10 = 1
            r11 = 0
            r13 = r8
            r0 = r10
        L40:
            boolean r14 = r9.hasMoreElements()     // Catch: java.lang.Throwable -> L17 java.io.IOException -> La3
            if (r14 == 0) goto L9e
            java.lang.Object r14 = r9.nextElement()     // Catch: java.lang.Throwable -> L17 java.lang.IllegalArgumentException -> L73 java.io.IOException -> La3
            java.util.zip.ZipEntry r14 = (java.util.zip.ZipEntry) r14     // Catch: java.lang.Throwable -> L17 java.lang.IllegalArgumentException -> L73 java.io.IOException -> La3
            long r15 = r14.getSize()     // Catch: java.lang.Throwable -> L17 java.io.IOException -> La3
            long r11 = r11 + r15
            int r13 = r13 + 1
            java.lang.String r15 = r14.getName()     // Catch: java.lang.Throwable -> L17 java.io.IOException -> La3
            boolean r15 = e(r15)     // Catch: java.lang.Throwable -> L17 java.io.IOException -> La3
            if (r15 != 0) goto L6d
            if (r13 >= r4) goto L6d
            int r15 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r15 > 0) goto L6d
            long r14 = r14.getSize()     // Catch: java.lang.Throwable -> L17 java.io.IOException -> La3
            r16 = -1
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r14 != 0) goto L40
        L6d:
            java.lang.String r0 = "File name is invalid or too many files or too big"
            com.huawei.secure.android.common.util.LogsUtil.e(r6, r0)     // Catch: java.lang.Throwable -> L17 java.io.IOException -> La3
            goto L9f
        L73:
            r0 = move-exception
            java.lang.StringBuilder r14 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L17 java.io.IOException -> La3
            r14.<init>()     // Catch: java.lang.Throwable -> L17 java.io.IOException -> La3
            java.lang.String r15 = "not a utf8 zip file, IllegalArgumentException : "
            r14.append(r15)     // Catch: java.lang.Throwable -> L17 java.io.IOException -> La3
            java.lang.String r0 = r0.getMessage()     // Catch: java.lang.Throwable -> L17 java.io.IOException -> La3
            r14.append(r0)     // Catch: java.lang.Throwable -> L17 java.io.IOException -> La3
            java.lang.String r0 = r14.toString()     // Catch: java.lang.Throwable -> L17 java.io.IOException -> La3
            com.huawei.secure.android.common.util.LogsUtil.i(r6, r0)     // Catch: java.lang.Throwable -> L17 java.io.IOException -> La3
            int r0 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L17 java.io.IOException -> La3
            r14 = 24
            if (r0 < r14) goto L97
            boolean r0 = a(r1, r2, r4, r10)     // Catch: java.lang.Throwable -> L17 java.io.IOException -> La3
            goto L9e
        L97:
            java.lang.String r0 = "File is not a utf8 zip file and Build.VERSION_CODES < 24"
            com.huawei.secure.android.common.util.LogsUtil.e(r6, r0)     // Catch: java.lang.Throwable -> L17 java.io.IOException -> La3
            r0 = r8
            goto L40
        L9e:
            r8 = r0
        L9f:
            r7.close()     // Catch: java.io.IOException -> Lc2
            goto Lc5
        La3:
            r0 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L17
            r1.<init>()     // Catch: java.lang.Throwable -> L17
            java.lang.String r2 = "not a valid zip file, IOException : "
            r1.append(r2)     // Catch: java.lang.Throwable -> L17
            java.lang.String r0 = r0.getMessage()     // Catch: java.lang.Throwable -> L17
            r1.append(r0)     // Catch: java.lang.Throwable -> L17
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Throwable -> L17
            com.huawei.secure.android.common.util.LogsUtil.e(r6, r0)     // Catch: java.lang.Throwable -> L17
            if (r7 == 0) goto Lc5
            r7.close()     // Catch: java.io.IOException -> Lc2
            goto Lc5
        Lc2:
            com.huawei.secure.android.common.util.LogsUtil.e(r6, r5)
        Lc5:
            return r8
        Lc6:
            if (r7 == 0) goto Lcf
            r7.close()     // Catch: java.io.IOException -> Lcc
            goto Lcf
        Lcc:
            com.huawei.secure.android.common.util.LogsUtil.e(r6, r5)
        Lcf:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.secure.android.common.util.ZipUtil.a(java.lang.String, long, int, boolean):boolean");
    }

    private static boolean a(String str, String str2, long j, int i) throws SecurityCommonException {
        if (!TextUtils.isEmpty(str) && !e(str)) {
            if (!TextUtils.isEmpty(str2) && !e(str2)) {
                if (a(str, j, i, false)) {
                    return true;
                }
                LogsUtil.e(a, "zip file contains valid chars or too many files");
                throw new SecurityCommonException("unsecure zipfile!");
            }
            LogsUtil.e(a, "target directory is not valid");
            return false;
        }
        LogsUtil.e(a, "zip file is not valid");
        return false;
    }

    private static boolean a(List<File> list) {
        try {
            Iterator<File> it = list.iterator();
            while (it.hasNext()) {
                e(it.next());
            }
            return true;
        } catch (Exception e2) {
            LogsUtil.e(a, "unzip fail delete file failed" + e2.getMessage());
            return false;
        }
    }

    private static void a(FileInputStream fileInputStream, BufferedOutputStream bufferedOutputStream, ZipInputStream zipInputStream, FileOutputStream fileOutputStream) {
        IOUtil.closeSecure((InputStream) fileInputStream);
        IOUtil.closeSecure((OutputStream) bufferedOutputStream);
        IOUtil.closeSecure((InputStream) zipInputStream);
        IOUtil.closeSecure((OutputStream) fileOutputStream);
    }
}
