package J0;

import B.AbstractC0025m0;
import B.n0;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.os.Build;
import android.util.Log;
import com.google.android.libraries.barhopper.RecognitionOptions;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.Executor;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.Inflater;
import o4.C1501b;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    public static final C1501b f1539a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final byte[] f1540b = {112, 114, 111, 0};

    /* renamed from: c, reason: collision with root package name */
    public static final byte[] f1541c = {112, 114, 109, 0};

    /* renamed from: d, reason: collision with root package name */
    public static final byte[] f1542d = {48, 49, 53, 0};

    /* renamed from: e, reason: collision with root package name */
    public static final byte[] f1543e = {48, 49, 48, 0};

    /* renamed from: f, reason: collision with root package name */
    public static final byte[] f1544f = {48, 48, 57, 0};

    /* renamed from: g, reason: collision with root package name */
    public static final byte[] f1545g = {48, 48, 53, 0};

    /* renamed from: h, reason: collision with root package name */
    public static final byte[] f1546h = {48, 48, 49, 0};

    /* renamed from: i, reason: collision with root package name */
    public static final byte[] f1547i = {48, 48, 49, 0};
    public static final byte[] j = {48, 48, 50, 0};

    public static byte[] a(byte[] bArr) {
        Deflater deflater = new Deflater(1);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
            try {
                deflaterOutputStream.write(bArr);
                deflaterOutputStream.close();
                deflater.end();
                return byteArrayOutputStream.toByteArray();
            } finally {
            }
        } catch (Throwable th) {
            deflater.end();
            throw th;
        }
    }

    public static byte[] b(b[] bVarArr, byte[] bArr) {
        int i6 = 0;
        for (b bVar : bVarArr) {
            i6 += ((((bVar.f1536g * 2) + 7) & (-8)) / 8) + (bVar.f1534e * 2) + d(bVar.f1530a, bVar.f1531b, bArr).getBytes(StandardCharsets.UTF_8).length + 16 + bVar.f1535f;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(i6);
        if (Arrays.equals(bArr, f1544f)) {
            for (b bVar2 : bVarArr) {
                p(byteArrayOutputStream, bVar2, d(bVar2.f1530a, bVar2.f1531b, bArr));
                r(byteArrayOutputStream, bVar2);
                int[] iArr = bVar2.f1537h;
                int length = iArr.length;
                int i7 = 0;
                int i8 = 0;
                while (i7 < length) {
                    int i9 = iArr[i7];
                    u(byteArrayOutputStream, i9 - i8);
                    i7++;
                    i8 = i9;
                }
                q(byteArrayOutputStream, bVar2);
            }
        } else {
            for (b bVar3 : bVarArr) {
                p(byteArrayOutputStream, bVar3, d(bVar3.f1530a, bVar3.f1531b, bArr));
            }
            for (b bVar4 : bVarArr) {
                r(byteArrayOutputStream, bVar4);
                int[] iArr2 = bVar4.f1537h;
                int length2 = iArr2.length;
                int i10 = 0;
                int i11 = 0;
                while (i10 < length2) {
                    int i12 = iArr2[i10];
                    u(byteArrayOutputStream, i12 - i11);
                    i10++;
                    i11 = i12;
                }
                q(byteArrayOutputStream, bVar4);
            }
        }
        if (byteArrayOutputStream.size() == i6) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new IllegalStateException("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + i6);
    }

    public static boolean c(File file) {
        if (file.isDirectory()) {
            File[] listFiles = file.listFiles();
            if (listFiles == null) {
                return false;
            }
            boolean z3 = true;
            for (File file2 : listFiles) {
                if (c(file2) && z3) {
                    z3 = true;
                } else {
                    z3 = false;
                }
            }
            return z3;
        }
        file.delete();
        return true;
    }

    public static String d(String str, String str2, byte[] bArr) {
        Object obj;
        byte[] bArr2 = f1546h;
        boolean equals = Arrays.equals(bArr, bArr2);
        byte[] bArr3 = f1545g;
        String str3 = "!";
        if (!equals && !Arrays.equals(bArr, bArr3)) {
            obj = "!";
        } else {
            obj = ":";
        }
        if (str.length() <= 0) {
            if ("!".equals(obj)) {
                return str2.replace(":", "!");
            }
            if (":".equals(obj)) {
                return str2.replace("!", ":");
            }
        } else {
            if (str2.equals("classes.dex")) {
                return str;
            }
            if (!str2.contains("!") && !str2.contains(":")) {
                if (!str2.endsWith(".apk")) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(str);
                    if (Arrays.equals(bArr, bArr2) || Arrays.equals(bArr, bArr3)) {
                        str3 = ":";
                    }
                    return AbstractC0025m0.o(sb, str3, str2);
                }
            } else {
                if ("!".equals(obj)) {
                    return str2.replace(":", "!");
                }
                if (":".equals(obj)) {
                    return str2.replace("!", ":");
                }
            }
        }
        return str2;
    }

    public static void e(PackageInfo packageInfo, File file) {
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(new File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat")));
            try {
                dataOutputStream.writeLong(packageInfo.lastUpdateTime);
                dataOutputStream.close();
            } finally {
            }
        } catch (IOException unused) {
        }
    }

    public static byte[] f(InputStream inputStream, int i6) {
        byte[] bArr = new byte[i6];
        int i7 = 0;
        while (i7 < i6) {
            int read = inputStream.read(bArr, i7, i6 - i7);
            if (read >= 0) {
                i7 += read;
            } else {
                throw new IllegalStateException(AbstractC0025m0.i(i6, "Not enough bytes to read: "));
            }
        }
        return bArr;
    }

    public static int[] g(ByteArrayInputStream byteArrayInputStream, int i6) {
        int[] iArr = new int[i6];
        int i7 = 0;
        for (int i8 = 0; i8 < i6; i8++) {
            i7 += (int) m(byteArrayInputStream, 2);
            iArr[i8] = i7;
        }
        return iArr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x005d, code lost:
    
        if (r0.finished() == false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0062, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x006a, code lost:
    
        throw new java.lang.IllegalStateException("Inflater did not finish");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static byte[] h(FileInputStream fileInputStream, int i6, int i7) {
        Inflater inflater = new Inflater();
        try {
            byte[] bArr = new byte[i7];
            byte[] bArr2 = new byte[RecognitionOptions.PDF417];
            int i8 = 0;
            int i9 = 0;
            while (!inflater.finished() && !inflater.needsDictionary() && i8 < i6) {
                int read = fileInputStream.read(bArr2);
                if (read >= 0) {
                    inflater.setInput(bArr2, 0, read);
                    try {
                        i9 += inflater.inflate(bArr, i9, i7 - i9);
                        i8 += read;
                    } catch (DataFormatException e5) {
                        throw new IllegalStateException(e5.getMessage());
                    }
                } else {
                    throw new IllegalStateException("Invalid zip data. Stream ended after $totalBytesRead bytes. Expected " + i6 + " bytes");
                }
            }
            throw new IllegalStateException("Didn't read enough bytes during decompression. expected=" + i6 + " actual=" + i8);
        } finally {
            inflater.end();
        }
    }

    public static b[] i(FileInputStream fileInputStream, byte[] bArr, byte[] bArr2, b[] bVarArr) {
        byte[] bArr3 = f1547i;
        if (Arrays.equals(bArr, bArr3)) {
            if (!Arrays.equals(f1542d, bArr2)) {
                if (Arrays.equals(bArr, bArr3)) {
                    int m6 = (int) m(fileInputStream, 1);
                    byte[] h6 = h(fileInputStream, (int) m(fileInputStream, 4), (int) m(fileInputStream, 4));
                    if (fileInputStream.read() <= 0) {
                        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(h6);
                        try {
                            b[] j6 = j(byteArrayInputStream, m6, bVarArr);
                            byteArrayInputStream.close();
                            return j6;
                        } catch (Throwable th) {
                            try {
                                byteArrayInputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    }
                    throw new IllegalStateException("Content found after the end of file");
                }
                throw new IllegalStateException("Unsupported meta version");
            }
            throw new IllegalStateException("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
        }
        if (Arrays.equals(bArr, j)) {
            int m7 = (int) m(fileInputStream, 2);
            byte[] h7 = h(fileInputStream, (int) m(fileInputStream, 4), (int) m(fileInputStream, 4));
            if (fileInputStream.read() <= 0) {
                ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(h7);
                try {
                    b[] k6 = k(byteArrayInputStream2, bArr2, m7, bVarArr);
                    byteArrayInputStream2.close();
                    return k6;
                } catch (Throwable th3) {
                    try {
                        byteArrayInputStream2.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            }
            throw new IllegalStateException("Content found after the end of file");
        }
        throw new IllegalStateException("Unsupported meta version");
    }

    public static b[] j(ByteArrayInputStream byteArrayInputStream, int i6, b[] bVarArr) {
        if (byteArrayInputStream.available() == 0) {
            return new b[0];
        }
        if (i6 == bVarArr.length) {
            String[] strArr = new String[i6];
            int[] iArr = new int[i6];
            for (int i7 = 0; i7 < i6; i7++) {
                int m6 = (int) m(byteArrayInputStream, 2);
                iArr[i7] = (int) m(byteArrayInputStream, 2);
                strArr[i7] = new String(f(byteArrayInputStream, m6), StandardCharsets.UTF_8);
            }
            for (int i8 = 0; i8 < i6; i8++) {
                b bVar = bVarArr[i8];
                if (bVar.f1531b.equals(strArr[i8])) {
                    int i9 = iArr[i8];
                    bVar.f1534e = i9;
                    bVar.f1537h = g(byteArrayInputStream, i9);
                } else {
                    throw new IllegalStateException("Order of dexfiles in metadata did not match baseline");
                }
            }
            return bVarArr;
        }
        throw new IllegalStateException("Mismatched number of dex files found in metadata");
    }

    public static b[] k(ByteArrayInputStream byteArrayInputStream, byte[] bArr, int i6, b[] bVarArr) {
        String str;
        if (byteArrayInputStream.available() == 0) {
            return new b[0];
        }
        if (i6 == bVarArr.length) {
            for (int i7 = 0; i7 < i6; i7++) {
                m(byteArrayInputStream, 2);
                String str2 = new String(f(byteArrayInputStream, (int) m(byteArrayInputStream, 2)), StandardCharsets.UTF_8);
                long m6 = m(byteArrayInputStream, 4);
                int m7 = (int) m(byteArrayInputStream, 2);
                b bVar = null;
                if (bVarArr.length > 0) {
                    int indexOf = str2.indexOf("!");
                    if (indexOf < 0) {
                        indexOf = str2.indexOf(":");
                    }
                    if (indexOf > 0) {
                        str = str2.substring(indexOf + 1);
                    } else {
                        str = str2;
                    }
                    int i8 = 0;
                    while (true) {
                        if (i8 >= bVarArr.length) {
                            break;
                        }
                        if (bVarArr[i8].f1531b.equals(str)) {
                            bVar = bVarArr[i8];
                            break;
                        }
                        i8++;
                    }
                }
                if (bVar != null) {
                    bVar.f1533d = m6;
                    int[] g6 = g(byteArrayInputStream, m7);
                    if (Arrays.equals(bArr, f1546h)) {
                        bVar.f1534e = m7;
                        bVar.f1537h = g6;
                    }
                } else {
                    throw new IllegalStateException("Missing profile key: ".concat(str2));
                }
            }
            return bVarArr;
        }
        throw new IllegalStateException("Mismatched number of dex files found in metadata");
    }

    public static b[] l(FileInputStream fileInputStream, byte[] bArr, String str) {
        if (Arrays.equals(bArr, f1543e)) {
            int m6 = (int) m(fileInputStream, 1);
            byte[] h6 = h(fileInputStream, (int) m(fileInputStream, 4), (int) m(fileInputStream, 4));
            if (fileInputStream.read() <= 0) {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(h6);
                try {
                    b[] n6 = n(byteArrayInputStream, str, m6);
                    byteArrayInputStream.close();
                    return n6;
                } catch (Throwable th) {
                    try {
                        byteArrayInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
            throw new IllegalStateException("Content found after the end of file");
        }
        throw new IllegalStateException("Unsupported version");
    }

    public static long m(InputStream inputStream, int i6) {
        byte[] f2 = f(inputStream, i6);
        long j6 = 0;
        for (int i7 = 0; i7 < i6; i7++) {
            j6 += (f2[i7] & 255) << (i7 * 8);
        }
        return j6;
    }

    public static b[] n(ByteArrayInputStream byteArrayInputStream, String str, int i6) {
        int i7;
        int i8 = 0;
        if (byteArrayInputStream.available() == 0) {
            return new b[0];
        }
        b[] bVarArr = new b[i6];
        for (int i9 = 0; i9 < i6; i9++) {
            int m6 = (int) m(byteArrayInputStream, 2);
            int m7 = (int) m(byteArrayInputStream, 2);
            bVarArr[i9] = new b(str, new String(f(byteArrayInputStream, m6), StandardCharsets.UTF_8), m(byteArrayInputStream, 4), m7, (int) m(byteArrayInputStream, 4), (int) m(byteArrayInputStream, 4), new int[m7], new TreeMap());
        }
        int i10 = 0;
        while (i10 < i6) {
            b bVar = bVarArr[i10];
            int available = byteArrayInputStream.available();
            int i11 = bVar.f1535f;
            int i12 = bVar.f1536g;
            TreeMap treeMap = bVar.f1538i;
            int i13 = available - i11;
            int i14 = i8;
            while (byteArrayInputStream.available() > i13) {
                i14 += (int) m(byteArrayInputStream, 2);
                treeMap.put(Integer.valueOf(i14), 1);
                int m8 = (int) m(byteArrayInputStream, 2);
                while (m8 > 0) {
                    m(byteArrayInputStream, 2);
                    int m9 = (int) m(byteArrayInputStream, 1);
                    if (m9 != 6 && m9 != 7) {
                        while (m9 > 0) {
                            m(byteArrayInputStream, 1);
                            int i15 = i8;
                            int i16 = i10;
                            for (int m10 = (int) m(byteArrayInputStream, 1); m10 > 0; m10--) {
                                m(byteArrayInputStream, 2);
                            }
                            m9--;
                            i8 = i15;
                            i10 = i16;
                        }
                    }
                    m8--;
                    i8 = i8;
                    i10 = i10;
                }
            }
            int i17 = i8;
            int i18 = i10;
            if (byteArrayInputStream.available() == i13) {
                bVar.f1537h = g(byteArrayInputStream, bVar.f1534e);
                BitSet valueOf = BitSet.valueOf(f(byteArrayInputStream, (((i12 * 2) + 7) & (-8)) / 8));
                for (int i19 = i17; i19 < i12; i19++) {
                    if (valueOf.get(i19)) {
                        i7 = 2;
                    } else {
                        i7 = i17;
                    }
                    if (valueOf.get(i19 + i12)) {
                        i7 |= 4;
                    }
                    if (i7 != 0) {
                        Integer num = (Integer) treeMap.get(Integer.valueOf(i19));
                        if (num == null) {
                            num = Integer.valueOf(i17);
                        }
                        treeMap.put(Integer.valueOf(i19), Integer.valueOf(i7 | num.intValue()));
                    }
                }
                i10 = i18 + 1;
                i8 = i17;
            } else {
                throw new IllegalStateException("Read too much data during profile line parse");
            }
        }
        return bVarArr;
    }

    /* JADX WARN: Finally extract failed */
    public static boolean o(ByteArrayOutputStream byteArrayOutputStream, byte[] bArr, b[] bVarArr) {
        ArrayList arrayList;
        int length;
        byte[] bArr2 = f1542d;
        int i6 = 0;
        if (Arrays.equals(bArr, bArr2)) {
            ArrayList arrayList2 = new ArrayList(3);
            ArrayList arrayList3 = new ArrayList(3);
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            try {
                u(byteArrayOutputStream2, bVarArr.length);
                int i7 = 2;
                int i8 = 2;
                for (b bVar : bVarArr) {
                    t(byteArrayOutputStream2, bVar.f1532c, 4);
                    t(byteArrayOutputStream2, bVar.f1533d, 4);
                    t(byteArrayOutputStream2, bVar.f1536g, 4);
                    String d6 = d(bVar.f1530a, bVar.f1531b, bArr2);
                    Charset charset = StandardCharsets.UTF_8;
                    int length2 = d6.getBytes(charset).length;
                    u(byteArrayOutputStream2, length2);
                    i8 = i8 + 14 + length2;
                    byteArrayOutputStream2.write(d6.getBytes(charset));
                }
                byte[] byteArray = byteArrayOutputStream2.toByteArray();
                if (i8 == byteArray.length) {
                    n nVar = new n(c.DEX_FILES, byteArray, false);
                    byteArrayOutputStream2.close();
                    arrayList2.add(nVar);
                    ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
                    int i9 = 0;
                    for (int i10 = 0; i10 < bVarArr.length; i10++) {
                        try {
                            b bVar2 = bVarArr[i10];
                            u(byteArrayOutputStream3, i10);
                            u(byteArrayOutputStream3, bVar2.f1534e);
                            i9 = i9 + 4 + (bVar2.f1534e * i7);
                            int[] iArr = bVar2.f1537h;
                            int length3 = iArr.length;
                            int i11 = 0;
                            int i12 = 0;
                            while (i11 < length3) {
                                int i13 = iArr[i11];
                                u(byteArrayOutputStream3, i13 - i12);
                                i11++;
                                i7 = i7;
                                i12 = i13;
                            }
                        } catch (Throwable th) {
                        }
                    }
                    byte[] byteArray2 = byteArrayOutputStream3.toByteArray();
                    if (i9 == byteArray2.length) {
                        n nVar2 = new n(c.CLASSES, byteArray2, true);
                        byteArrayOutputStream3.close();
                        arrayList2.add(nVar2);
                        byteArrayOutputStream3 = new ByteArrayOutputStream();
                        int i14 = 0;
                        int i15 = 0;
                        while (i14 < bVarArr.length) {
                            try {
                                b bVar3 = bVarArr[i14];
                                Iterator it = bVar3.f1538i.entrySet().iterator();
                                int i16 = i6;
                                while (it.hasNext()) {
                                    i16 |= ((Integer) ((Map.Entry) it.next()).getValue()).intValue();
                                }
                                ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
                                try {
                                    q(byteArrayOutputStream4, bVar3);
                                    byte[] byteArray3 = byteArrayOutputStream4.toByteArray();
                                    byteArrayOutputStream4.close();
                                    byteArrayOutputStream4 = new ByteArrayOutputStream();
                                    try {
                                        r(byteArrayOutputStream4, bVar3);
                                        byte[] byteArray4 = byteArrayOutputStream4.toByteArray();
                                        byteArrayOutputStream4.close();
                                        u(byteArrayOutputStream3, i14);
                                        int length4 = byteArray3.length + 2 + byteArray4.length;
                                        int i17 = i15 + 6;
                                        ArrayList arrayList4 = arrayList3;
                                        t(byteArrayOutputStream3, length4, 4);
                                        u(byteArrayOutputStream3, i16);
                                        byteArrayOutputStream3.write(byteArray3);
                                        byteArrayOutputStream3.write(byteArray4);
                                        i15 = i17 + length4;
                                        i14++;
                                        arrayList3 = arrayList4;
                                        i6 = 0;
                                    } finally {
                                    }
                                } finally {
                                }
                            } finally {
                                try {
                                    byteArrayOutputStream3.close();
                                    throw th;
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                            }
                        }
                        ArrayList arrayList5 = arrayList3;
                        byte[] byteArray5 = byteArrayOutputStream3.toByteArray();
                        if (i15 == byteArray5.length) {
                            n nVar3 = new n(c.METHODS, byteArray5, true);
                            byteArrayOutputStream3.close();
                            arrayList2.add(nVar3);
                            long j6 = 4;
                            long size = j6 + j6 + 4 + (arrayList2.size() * 16);
                            t(byteArrayOutputStream, arrayList2.size(), 4);
                            int i18 = 0;
                            while (i18 < arrayList2.size()) {
                                n nVar4 = (n) arrayList2.get(i18);
                                c cVar = nVar4.f1558a;
                                byte[] bArr3 = nVar4.f1559b;
                                t(byteArrayOutputStream, cVar.a(), 4);
                                t(byteArrayOutputStream, size, 4);
                                if (nVar4.f1560c) {
                                    long length5 = bArr3.length;
                                    byte[] a6 = a(bArr3);
                                    arrayList = arrayList5;
                                    arrayList.add(a6);
                                    t(byteArrayOutputStream, a6.length, 4);
                                    t(byteArrayOutputStream, length5, 4);
                                    length = a6.length;
                                } else {
                                    arrayList = arrayList5;
                                    arrayList.add(bArr3);
                                    t(byteArrayOutputStream, bArr3.length, 4);
                                    t(byteArrayOutputStream, 0L, 4);
                                    length = bArr3.length;
                                }
                                size += length;
                                i18++;
                                arrayList5 = arrayList;
                            }
                            ArrayList arrayList6 = arrayList5;
                            for (int i19 = 0; i19 < arrayList6.size(); i19++) {
                                byteArrayOutputStream.write((byte[]) arrayList6.get(i19));
                            }
                            return true;
                        }
                        throw new IllegalStateException("Expected size " + i15 + ", does not match actual size " + byteArray5.length);
                    }
                    throw new IllegalStateException("Expected size " + i9 + ", does not match actual size " + byteArray2.length);
                }
                throw new IllegalStateException("Expected size " + i8 + ", does not match actual size " + byteArray.length);
            } catch (Throwable th3) {
                try {
                    byteArrayOutputStream2.close();
                    throw th3;
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                    throw th3;
                }
            }
        }
        byte[] bArr4 = f1543e;
        if (Arrays.equals(bArr, bArr4)) {
            byte[] b6 = b(bVarArr, bArr4);
            t(byteArrayOutputStream, bVarArr.length, 1);
            t(byteArrayOutputStream, b6.length, 4);
            byte[] a7 = a(b6);
            t(byteArrayOutputStream, a7.length, 4);
            byteArrayOutputStream.write(a7);
            return true;
        }
        byte[] bArr5 = f1545g;
        if (Arrays.equals(bArr, bArr5)) {
            t(byteArrayOutputStream, bVarArr.length, 1);
            for (b bVar4 : bVarArr) {
                int size2 = bVar4.f1538i.size() * 4;
                String d7 = d(bVar4.f1530a, bVar4.f1531b, bArr5);
                Charset charset2 = StandardCharsets.UTF_8;
                u(byteArrayOutputStream, d7.getBytes(charset2).length);
                u(byteArrayOutputStream, bVar4.f1537h.length);
                t(byteArrayOutputStream, size2, 4);
                t(byteArrayOutputStream, bVar4.f1532c, 4);
                byteArrayOutputStream.write(d7.getBytes(charset2));
                Iterator it2 = bVar4.f1538i.keySet().iterator();
                while (it2.hasNext()) {
                    u(byteArrayOutputStream, ((Integer) it2.next()).intValue());
                    u(byteArrayOutputStream, 0);
                }
                for (int i20 : bVar4.f1537h) {
                    u(byteArrayOutputStream, i20);
                }
            }
            return true;
        }
        byte[] bArr6 = f1544f;
        if (Arrays.equals(bArr, bArr6)) {
            byte[] b7 = b(bVarArr, bArr6);
            t(byteArrayOutputStream, bVarArr.length, 1);
            t(byteArrayOutputStream, b7.length, 4);
            byte[] a8 = a(b7);
            t(byteArrayOutputStream, a8.length, 4);
            byteArrayOutputStream.write(a8);
            return true;
        }
        byte[] bArr7 = f1546h;
        if (Arrays.equals(bArr, bArr7)) {
            u(byteArrayOutputStream, bVarArr.length);
            for (b bVar5 : bVarArr) {
                String str = bVar5.f1530a;
                TreeMap treeMap = bVar5.f1538i;
                String d8 = d(str, bVar5.f1531b, bArr7);
                Charset charset3 = StandardCharsets.UTF_8;
                u(byteArrayOutputStream, d8.getBytes(charset3).length);
                u(byteArrayOutputStream, treeMap.size());
                u(byteArrayOutputStream, bVar5.f1537h.length);
                t(byteArrayOutputStream, bVar5.f1532c, 4);
                byteArrayOutputStream.write(d8.getBytes(charset3));
                Iterator it3 = treeMap.keySet().iterator();
                while (it3.hasNext()) {
                    u(byteArrayOutputStream, ((Integer) it3.next()).intValue());
                }
                for (int i21 : bVar5.f1537h) {
                    u(byteArrayOutputStream, i21);
                }
            }
            return true;
        }
        return false;
    }

    public static void p(ByteArrayOutputStream byteArrayOutputStream, b bVar, String str) {
        Charset charset = StandardCharsets.UTF_8;
        u(byteArrayOutputStream, str.getBytes(charset).length);
        u(byteArrayOutputStream, bVar.f1534e);
        t(byteArrayOutputStream, bVar.f1535f, 4);
        t(byteArrayOutputStream, bVar.f1532c, 4);
        t(byteArrayOutputStream, bVar.f1536g, 4);
        byteArrayOutputStream.write(str.getBytes(charset));
    }

    public static void q(ByteArrayOutputStream byteArrayOutputStream, b bVar) {
        byte[] bArr = new byte[(((bVar.f1536g * 2) + 7) & (-8)) / 8];
        for (Map.Entry entry : bVar.f1538i.entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            int intValue2 = ((Integer) entry.getValue()).intValue();
            if ((intValue2 & 2) != 0) {
                int i6 = intValue / 8;
                bArr[i6] = (byte) (bArr[i6] | (1 << (intValue % 8)));
            }
            if ((intValue2 & 4) != 0) {
                int i7 = intValue + bVar.f1536g;
                int i8 = i7 / 8;
                bArr[i8] = (byte) ((1 << (i7 % 8)) | bArr[i8]);
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void r(ByteArrayOutputStream byteArrayOutputStream, b bVar) {
        int i6 = 0;
        for (Map.Entry entry : bVar.f1538i.entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            if ((((Integer) entry.getValue()).intValue() & 1) != 0) {
                u(byteArrayOutputStream, intValue - i6);
                u(byteArrayOutputStream, 0);
                i6 = intValue;
            }
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:67:0x015d. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01c6 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01cd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x00fe A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x029e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0169 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void s(Context context, Executor executor, e eVar, boolean z3) {
        boolean z4;
        FileInputStream fileInputStream;
        byte[] bArr;
        ?? r7;
        b[] bVarArr;
        b[] bVarArr2;
        b[] bVarArr3;
        byte[] bArr2;
        boolean z6;
        boolean z7;
        ?? r72;
        boolean z8;
        boolean z9;
        ByteArrayOutputStream byteArrayOutputStream;
        int i6;
        n0 n0Var;
        FileInputStream h6;
        boolean z10;
        boolean z11;
        boolean z12;
        Context applicationContext = context.getApplicationContext();
        String packageName = applicationContext.getPackageName();
        ApplicationInfo applicationInfo = applicationContext.getApplicationInfo();
        AssetManager assets = applicationContext.getAssets();
        String name = new File(applicationInfo.sourceDir).getName();
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
            File filesDir = context.getFilesDir();
            if (!z3) {
                File file = new File(filesDir, "profileinstaller_profileWrittenFor_lastUpdateTime.dat");
                if (file.exists()) {
                    try {
                        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
                        try {
                            long readLong = dataInputStream.readLong();
                            dataInputStream.close();
                            if (readLong == packageInfo.lastUpdateTime) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            if (z12) {
                                eVar.k(2, null);
                            }
                        } finally {
                        }
                    } catch (IOException unused) {
                    }
                    if (z12) {
                        Log.d("ProfileInstaller", "Skipping profile installation for " + context.getPackageName());
                        m.c(context, false);
                        return;
                    }
                }
                z12 = false;
                if (z12) {
                }
            }
            Log.d("ProfileInstaller", "Installing profile for " + context.getPackageName());
            int i7 = Build.VERSION.SDK_INT;
            File file2 = new File(new File("/data/misc/profiles/cur/0", packageName), "primary.prof");
            n0 n0Var2 = new n0(assets, executor, eVar, name, file2);
            byte[] bArr3 = (byte[]) n0Var2.f275d;
            if (bArr3 == null) {
                n0Var2.i(3, Integer.valueOf(i7));
            } else {
                if (file2.exists()) {
                    if (!file2.canWrite()) {
                        n0Var2.i(4, null);
                    }
                } else {
                    try {
                        file2.createNewFile();
                    } catch (IOException unused2) {
                        z4 = true;
                        n0Var2.i(4, null);
                    }
                }
                n0Var2.f272a = true;
                try {
                    try {
                        fileInputStream = n0Var2.h(assets, "dexopt/baseline.prof");
                    } catch (FileNotFoundException e5) {
                        eVar.k(6, e5);
                        fileInputStream = null;
                        bArr = f1540b;
                        r7 = 8;
                        r72 = 8;
                        if (fileInputStream != null) {
                        }
                        bVarArr2 = (b[]) n0Var2.f278g;
                        if (bVarArr2 != null) {
                            if (i6 != 24) {
                                switch (i6) {
                                }
                            }
                            try {
                                h6 = n0Var2.h(assets, "dexopt/baseline.profm");
                                if (h6 == null) {
                                }
                            } catch (FileNotFoundException e6) {
                                eVar.k(9, e6);
                            } catch (IOException e7) {
                                eVar.k(7, e7);
                            } catch (IllegalStateException e8) {
                                n0Var2.f278g = null;
                                eVar.k(8, e8);
                            }
                        }
                        e eVar2 = (e) n0Var2.f274c;
                        bVarArr3 = (b[]) n0Var2.f278g;
                        byte[] bArr4 = (byte[]) n0Var2.f275d;
                        if (bVarArr3 != null) {
                            if (!n0Var2.f272a) {
                            }
                        }
                        bArr2 = (byte[]) n0Var2.f279h;
                        if (bArr2 == null) {
                        }
                        if (z7) {
                        }
                        z9 = z7;
                        z10 = z8;
                        if (!z9) {
                        }
                        z11 = false;
                        m.c(context, z11);
                    } catch (IOException e9) {
                        eVar.k(7, e9);
                        fileInputStream = null;
                        bArr = f1540b;
                        r7 = 8;
                        r72 = 8;
                        if (fileInputStream != null) {
                        }
                        bVarArr2 = (b[]) n0Var2.f278g;
                        if (bVarArr2 != null) {
                        }
                        e eVar22 = (e) n0Var2.f274c;
                        bVarArr3 = (b[]) n0Var2.f278g;
                        byte[] bArr42 = (byte[]) n0Var2.f275d;
                        if (bVarArr3 != null) {
                        }
                        bArr2 = (byte[]) n0Var2.f279h;
                        if (bArr2 == null) {
                        }
                        if (z7) {
                        }
                        z9 = z7;
                        z10 = z8;
                        if (!z9) {
                        }
                        z11 = false;
                        m.c(context, z11);
                    }
                    if (fileInputStream != null) {
                        try {
                        } catch (IOException e10) {
                            eVar.k(7, e10);
                            try {
                                fileInputStream.close();
                            } catch (IOException e11) {
                                eVar.k(7, e11);
                            }
                            bVarArr = null;
                            n0Var2.f278g = bVarArr;
                            bVarArr2 = (b[]) n0Var2.f278g;
                            if (bVarArr2 != null) {
                            }
                            e eVar222 = (e) n0Var2.f274c;
                            bVarArr3 = (b[]) n0Var2.f278g;
                            byte[] bArr422 = (byte[]) n0Var2.f275d;
                            if (bVarArr3 != null) {
                            }
                            bArr2 = (byte[]) n0Var2.f279h;
                            if (bArr2 == null) {
                            }
                            if (z7) {
                            }
                            z9 = z7;
                            z10 = z8;
                            if (!z9) {
                            }
                            z11 = false;
                            m.c(context, z11);
                        } catch (IllegalStateException e12) {
                            eVar.k(8, e12);
                            fileInputStream.close();
                            bVarArr = null;
                            n0Var2.f278g = bVarArr;
                            bVarArr2 = (b[]) n0Var2.f278g;
                            if (bVarArr2 != null) {
                            }
                            e eVar2222 = (e) n0Var2.f274c;
                            bVarArr3 = (b[]) n0Var2.f278g;
                            byte[] bArr4222 = (byte[]) n0Var2.f275d;
                            if (bVarArr3 != null) {
                            }
                            bArr2 = (byte[]) n0Var2.f279h;
                            if (bArr2 == null) {
                            }
                            if (z7) {
                            }
                            z9 = z7;
                            z10 = z8;
                            if (!z9) {
                            }
                            z11 = false;
                            m.c(context, z11);
                        }
                        if (Arrays.equals(bArr, f(fileInputStream, 4))) {
                            bVarArr = l(fileInputStream, f(fileInputStream, 4), (String) n0Var2.f277f);
                            try {
                                fileInputStream.close();
                            } catch (IOException e13) {
                                eVar.k(7, e13);
                            }
                            n0Var2.f278g = bVarArr;
                        } else {
                            throw new IllegalStateException("Invalid magic");
                        }
                    }
                    bVarArr2 = (b[]) n0Var2.f278g;
                    if (bVarArr2 != null && (i6 = Build.VERSION.SDK_INT) <= 34) {
                        if (i6 != 24 && i6 != 25) {
                            switch (i6) {
                            }
                        }
                        h6 = n0Var2.h(assets, "dexopt/baseline.profm");
                        if (h6 == null) {
                            try {
                                if (Arrays.equals(f1541c, f(h6, 4))) {
                                    n0Var2.f278g = i(h6, f(h6, 4), bArr3, bVarArr2);
                                    h6.close();
                                    n0Var = n0Var2;
                                    if (n0Var != null) {
                                        n0Var2 = n0Var;
                                    }
                                } else {
                                    throw new IllegalStateException("Invalid magic");
                                }
                            } finally {
                            }
                        } else {
                            if (h6 != null) {
                                h6.close();
                            }
                            n0Var = null;
                            if (n0Var != null) {
                            }
                        }
                    }
                    e eVar22222 = (e) n0Var2.f274c;
                    bVarArr3 = (b[]) n0Var2.f278g;
                    byte[] bArr42222 = (byte[]) n0Var2.f275d;
                    if (bVarArr3 != null && bArr42222 != null) {
                        if (!n0Var2.f272a) {
                            try {
                                byteArrayOutputStream = new ByteArrayOutputStream();
                                try {
                                    byteArrayOutputStream.write(bArr);
                                    byteArrayOutputStream.write(bArr42222);
                                } finally {
                                }
                            } catch (IOException e14) {
                                eVar22222.k(7, e14);
                            } catch (IllegalStateException e15) {
                                eVar22222.k(8, e15);
                            }
                            if (!o(byteArrayOutputStream, bArr42222, bVarArr3)) {
                                eVar22222.k(5, null);
                                n0Var2.f278g = null;
                                byteArrayOutputStream.close();
                            } else {
                                n0Var2.f279h = byteArrayOutputStream.toByteArray();
                                byteArrayOutputStream.close();
                                n0Var2.f278g = null;
                            }
                        } else {
                            throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                        }
                    }
                    bArr2 = (byte[]) n0Var2.f279h;
                    if (bArr2 == null) {
                        z7 = false;
                        z8 = true;
                    } else {
                        try {
                            if (n0Var2.f272a) {
                                try {
                                    try {
                                        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr2);
                                        try {
                                            FileOutputStream fileOutputStream = new FileOutputStream((File) n0Var2.f276e);
                                            try {
                                                try {
                                                    byte[] bArr5 = new byte[RecognitionOptions.UPC_A];
                                                    while (true) {
                                                        int read = byteArrayInputStream.read(bArr5);
                                                        if (read > 0) {
                                                            fileOutputStream.write(bArr5, 0, read);
                                                        } else {
                                                            z8 = true;
                                                            try {
                                                                n0Var2.i(1, null);
                                                                fileOutputStream.close();
                                                                byteArrayInputStream.close();
                                                                n0Var2.f279h = null;
                                                                n0Var2.f278g = null;
                                                                z7 = true;
                                                            } catch (Throwable th) {
                                                                th = th;
                                                                Throwable th2 = th;
                                                                try {
                                                                    fileOutputStream.close();
                                                                    throw th2;
                                                                } catch (Throwable th3) {
                                                                    th2.addSuppressed(th3);
                                                                    throw th2;
                                                                }
                                                            }
                                                        }
                                                    }
                                                } catch (Throwable th4) {
                                                    th = th4;
                                                    Throwable th5 = th;
                                                    try {
                                                        byteArrayInputStream.close();
                                                        throw th5;
                                                    } catch (Throwable th6) {
                                                        th5.addSuppressed(th6);
                                                        throw th5;
                                                    }
                                                }
                                            } catch (Throwable th7) {
                                                th = th7;
                                            }
                                        } catch (Throwable th8) {
                                            th = th8;
                                        }
                                    } catch (FileNotFoundException e16) {
                                        e = e16;
                                        r72 = 1;
                                        n0Var2.i(6, e);
                                        z6 = r72;
                                        z7 = false;
                                        z8 = z6;
                                        if (z7) {
                                        }
                                        z9 = z7;
                                        z10 = z8;
                                        if (!z9) {
                                        }
                                        z11 = false;
                                        m.c(context, z11);
                                    } catch (IOException e17) {
                                        e = e17;
                                        r7 = 1;
                                        n0Var2.i(7, e);
                                        z6 = r7;
                                        z7 = false;
                                        z8 = z6;
                                        if (z7) {
                                        }
                                        z9 = z7;
                                        z10 = z8;
                                        if (!z9) {
                                        }
                                        z11 = false;
                                        m.c(context, z11);
                                    }
                                } catch (FileNotFoundException e18) {
                                    e = e18;
                                    n0Var2.i(6, e);
                                    z6 = r72;
                                    z7 = false;
                                    z8 = z6;
                                    if (z7) {
                                    }
                                    z9 = z7;
                                    z10 = z8;
                                    if (!z9) {
                                    }
                                    z11 = false;
                                    m.c(context, z11);
                                } catch (IOException e19) {
                                    e = e19;
                                    n0Var2.i(7, e);
                                    z6 = r7;
                                    z7 = false;
                                    z8 = z6;
                                    if (z7) {
                                    }
                                    z9 = z7;
                                    z10 = z8;
                                    if (!z9) {
                                    }
                                    z11 = false;
                                    m.c(context, z11);
                                }
                            } else {
                                throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                            }
                        } finally {
                            n0Var2.f279h = null;
                            n0Var2.f278g = null;
                        }
                    }
                    if (z7) {
                        e(packageInfo, filesDir);
                    }
                    z9 = z7;
                    z10 = z8;
                    if (!z9 && z3) {
                        z11 = z10;
                    } else {
                        z11 = false;
                    }
                    m.c(context, z11);
                } finally {
                }
                bArr = f1540b;
                r7 = 8;
                r72 = 8;
            }
            z4 = true;
            z9 = false;
            z10 = z4;
            if (!z9) {
            }
            z11 = false;
            m.c(context, z11);
        } catch (PackageManager.NameNotFoundException e20) {
            eVar.k(7, e20);
            m.c(context, false);
        }
    }

    public static void t(ByteArrayOutputStream byteArrayOutputStream, long j6, int i6) {
        byte[] bArr = new byte[i6];
        for (int i7 = 0; i7 < i6; i7++) {
            bArr[i7] = (byte) ((j6 >> (i7 * 8)) & 255);
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void u(ByteArrayOutputStream byteArrayOutputStream, int i6) {
        t(byteArrayOutputStream, i6, 2);
    }
}
