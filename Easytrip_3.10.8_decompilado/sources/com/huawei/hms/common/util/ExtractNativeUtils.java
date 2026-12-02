package com.huawei.hms.common.util;

import android.content.Context;
import android.os.Build;
import com.huawei.hms.feature.dynamic.ModuleCopy;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* loaded from: classes3.dex */
public class ExtractNativeUtils {
    public static final String a = "ExtractNativeUtils";
    public static final int b = 0;
    public static final int c = -1;
    public static final int d = 50;
    public static final int e = 52428800;
    public static final Pattern f = Pattern.compile("lib/([^/]+)/(.*\\.so)$");

    /* loaded from: classes3.dex */
    public static class b {
        public String a;
        public ZipEntry b;
        public String c;

        public b(ZipEntry zipEntry, String str, String str2) {
            this.b = zipEntry;
            this.a = str;
            this.c = str2;
        }
    }

    public static int a(File file, String str) {
        Logger.i(a, "begin extractNativeLibrary");
        int i = 0;
        ZipFile zipFile = null;
        try {
            try {
                ZipFile zipFile2 = new ZipFile(file);
                try {
                    try {
                        Enumeration<? extends ZipEntry> entries = zipFile2.entries();
                        HashMap hashMap = new HashMap();
                        int a2 = a(entries, (HashMap<String, HashSet<b>>) hashMap, 0);
                        if (a2 == -1) {
                            Logger.e(a, "Unsafe zip name!");
                            try {
                                zipFile2.close();
                            } catch (IOException e2) {
                                Logger.e(a, "IOException:", e2);
                            }
                            return -1;
                        }
                        if (a2 > 50) {
                            Logger.e(a, "the total number is larger than the max");
                            try {
                                zipFile2.close();
                            } catch (IOException e3) {
                                Logger.e(a, "IOException:", e3);
                            }
                            return -1;
                        }
                        Iterator it = hashMap.keySet().iterator();
                        int i2 = 0;
                        while (it.hasNext()) {
                            try {
                                Set<b> set = (Set) hashMap.get((String) it.next());
                                if (set == null) {
                                    Logger.e(a, "Get nativeZipEntries failed.");
                                    try {
                                        zipFile2.close();
                                    } catch (IOException e4) {
                                        Logger.e(a, "IOException:", e4);
                                    }
                                    return -1;
                                }
                                for (b bVar : set) {
                                    String str2 = str + File.separator + bVar.c;
                                    ModuleCopy.makeDirectory(str2);
                                    new File(str2).setExecutable(true, false);
                                    i2 = a(zipFile2, bVar, str2);
                                    if (i2 != 0) {
                                        try {
                                            zipFile2.close();
                                        } catch (IOException e5) {
                                            Logger.e(a, "IOException:", e5);
                                        }
                                        return i2;
                                    }
                                    new File(str2, bVar.a).setReadable(true, false);
                                }
                            } catch (IOException e6) {
                                e = e6;
                                i = i2;
                                zipFile = zipFile2;
                                Logger.e(a, "catch IOException ", e);
                                if (zipFile != null) {
                                    try {
                                        zipFile.close();
                                    } catch (IOException e7) {
                                        e = e7;
                                        i2 = i;
                                        Logger.e(a, "IOException:", e);
                                        return i2;
                                    }
                                }
                                return i;
                            }
                        }
                        try {
                            zipFile2.close();
                            return i2;
                        } catch (IOException e8) {
                            e = e8;
                            Logger.e(a, "IOException:", e);
                            return i2;
                        }
                    } catch (IOException e9) {
                        e = e9;
                    }
                } catch (Throwable th) {
                    th = th;
                    zipFile = zipFile2;
                    if (zipFile != null) {
                        try {
                            zipFile.close();
                        } catch (IOException e10) {
                            Logger.e(a, "IOException:", e10);
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e11) {
            e = e11;
        }
    }

    public static int a(Enumeration enumeration, HashMap<String, HashSet<b>> hashMap, int i) {
        while (enumeration.hasMoreElements()) {
            Object nextElement = enumeration.nextElement();
            if (nextElement != null && (nextElement instanceof ZipEntry)) {
                ZipEntry zipEntry = (ZipEntry) nextElement;
                String name = zipEntry.getName();
                if (name.contains("../")) {
                    Logger.e(a, "Unsafe zip name!");
                    return -1;
                }
                Matcher matcher = f.matcher(name);
                if (matcher.matches()) {
                    String group = matcher.group(1);
                    String group2 = matcher.group(2);
                    HashSet<b> hashSet = hashMap.get(group);
                    if (hashSet == null) {
                        hashSet = new HashSet<>();
                        hashMap.put(group, hashSet);
                    }
                    hashSet.add(new b(zipEntry, group2, group));
                    i++;
                }
            }
        }
        return i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x002d, code lost:
    
        com.huawei.hms.common.util.Logger.e(com.huawei.hms.common.util.ExtractNativeUtils.a, "so file too big , " + r10.c + " , " + r10.a);
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x009c, code lost:
    
        if (r9 == 0) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0086, code lost:
    
        if (r9 == 0) goto L53;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00aa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.util.zip.ZipFile] */
    /* JADX WARN: Type inference failed for: r9v10, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int a(ZipFile zipFile, b bVar, String str) {
        InputStream inputStream;
        IOException e2;
        int i = -1;
        FileOutputStream fileOutputStream = null;
        try {
            try {
                byte[] bArr = new byte[4096];
                FileOutputStream fileOutputStream2 = new FileOutputStream(new File(str, bVar.a));
                try {
                    zipFile = zipFile.getInputStream(bVar.b);
                    int i2 = 0;
                    while (true) {
                        try {
                            int read = zipFile.read(bArr);
                            if (read <= 0) {
                                i = 0;
                                break;
                            }
                            i2 += read;
                            if (i2 > 52428800) {
                                break;
                            }
                            fileOutputStream2.write(bArr, 0, read);
                        } catch (FileNotFoundException unused) {
                            fileOutputStream = zipFile;
                            zipFile = fileOutputStream;
                            fileOutputStream = fileOutputStream2;
                            Logger.e(a, "FileNotFoundException");
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.close();
                                } catch (IOException e3) {
                                    Logger.e(a, "IOException", e3);
                                }
                            }
                        } catch (IOException e4) {
                            e2 = e4;
                            fileOutputStream = zipFile;
                            zipFile = fileOutputStream;
                            fileOutputStream = fileOutputStream2;
                            Logger.e(a, "IOException", e2);
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.close();
                                } catch (IOException e5) {
                                    Logger.e(a, "IOException", e5);
                                }
                            }
                        } catch (Throwable th) {
                            th = th;
                            fileOutputStream = fileOutputStream2;
                            Throwable th2 = th;
                            inputStream = zipFile;
                            th = th2;
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.close();
                                } catch (IOException e6) {
                                    Logger.e(a, "IOException", e6);
                                }
                            }
                            if (inputStream != null) {
                                throw th;
                            }
                            try {
                                inputStream.close();
                                throw th;
                            } catch (IOException e7) {
                                Logger.e(a, "IOException", e7);
                                throw th;
                            }
                        }
                    }
                    try {
                        fileOutputStream2.close();
                    } catch (IOException e8) {
                        Logger.e(a, "IOException", e8);
                    }
                } catch (FileNotFoundException unused2) {
                } catch (IOException e9) {
                    e2 = e9;
                } catch (Throwable th3) {
                    th = th3;
                    zipFile = 0;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (FileNotFoundException unused3) {
            zipFile = 0;
        } catch (IOException e10) {
            e2 = e10;
            zipFile = 0;
        } catch (Throwable th5) {
            th = th5;
            inputStream = null;
            if (fileOutputStream != null) {
            }
            if (inputStream != null) {
            }
        }
        try {
            zipFile.close();
        } catch (IOException e11) {
            Logger.e(a, "IOException", e11);
        }
        return i;
    }

    public static boolean a(Context context, String str) {
        if (Build.VERSION.SDK_INT <= 23) {
            Logger.i(a, "The android version is below android 6.");
            return true;
        }
        try {
            if ((context.getPackageManager().getPackageArchiveInfo(str, 128).applicationInfo.flags & 268435456) == 268435456) {
                Logger.i(a, "The extract-native-flag has set, need to extract.");
                return true;
            }
            Logger.i(a, "The extract-native-flag has not set, No need to extract.");
            return false;
        } catch (Exception unused) {
            Logger.w(a, "Get package name failed: name not found.");
            return true;
        }
    }
}
