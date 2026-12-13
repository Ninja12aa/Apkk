package L1;

import B2.v;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.os.Build;
import android.util.Log;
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
import java.io.Serializable;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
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
import org.apache.tika.fork.ForkServer;
import org.apache.tika.metadata.TikaCoreProperties;
import z5.C1563d;

/* loaded from: classes.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public static final C1563d f4285a = new C1563d(9);

    /* renamed from: b, reason: collision with root package name */
    public static final byte[] f4286b = {112, 114, 111, 0};

    /* renamed from: c, reason: collision with root package name */
    public static final byte[] f4287c = {112, 114, 109, 0};

    /* renamed from: d, reason: collision with root package name */
    public static final byte[] f4288d = {48, 49, 53, 0};

    /* renamed from: e, reason: collision with root package name */
    public static final byte[] f4289e = {48, 49, 48, 0};

    /* renamed from: f, reason: collision with root package name */
    public static final byte[] f4290f = {48, 48, 57, 0};

    /* renamed from: g, reason: collision with root package name */
    public static final byte[] f4291g = {48, 48, 53, 0};

    /* renamed from: h, reason: collision with root package name */
    public static final byte[] f4292h = {48, 48, 49, 0};

    /* renamed from: i, reason: collision with root package name */
    public static final byte[] f4293i = {48, 48, 49, 0};

    /* renamed from: j, reason: collision with root package name */
    public static final byte[] f4294j = {48, 48, 50, 0};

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

    public static byte[] b(P0.e[] eVarArr, byte[] bArr) {
        int i9 = 0;
        int i10 = 0;
        for (P0.e eVar : eVarArr) {
            i10 += ((((eVar.f5253i * 2) + 7) & (-8)) / 8) + (eVar.f5250f * 2) + d(bArr, (String) eVar.f5246b, (String) eVar.f5247c).getBytes(StandardCharsets.UTF_8).length + 16 + eVar.f5252h;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(i10);
        if (Arrays.equals(bArr, f4290f)) {
            int length = eVarArr.length;
            while (i9 < length) {
                P0.e eVar2 = eVarArr[i9];
                q(byteArrayOutputStream, eVar2, d(bArr, (String) eVar2.f5246b, (String) eVar2.f5247c));
                p(byteArrayOutputStream, eVar2);
                i9++;
            }
        } else {
            for (P0.e eVar3 : eVarArr) {
                q(byteArrayOutputStream, eVar3, d(bArr, (String) eVar3.f5246b, (String) eVar3.f5247c));
            }
            int length2 = eVarArr.length;
            while (i9 < length2) {
                p(byteArrayOutputStream, eVarArr[i9]);
                i9++;
            }
        }
        if (byteArrayOutputStream.size() == i10) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new IllegalStateException("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + i10);
    }

    public static boolean c(File file) {
        if (!file.isDirectory()) {
            file.delete();
            return true;
        }
        File[] listFiles = file.listFiles();
        if (listFiles == null) {
            return false;
        }
        boolean z8 = true;
        for (File file2 : listFiles) {
            z8 = c(file2) && z8;
        }
        return z8;
    }

    public static String d(byte[] bArr, String str, String str2) {
        byte[] bArr2 = f4292h;
        boolean equals = Arrays.equals(bArr, bArr2);
        byte[] bArr3 = f4291g;
        Object obj = (equals || Arrays.equals(bArr, bArr3)) ? TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER : "!";
        if (str.length() <= 0) {
            if ("!".equals(obj)) {
                return str2.replace(TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER, "!");
            }
            if (TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER.equals(obj)) {
                return str2.replace("!", TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER);
            }
        } else {
            if (str2.equals("classes.dex")) {
                return str;
            }
            if (str2.contains("!") || str2.contains(TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER)) {
                if ("!".equals(obj)) {
                    return str2.replace(TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER, "!");
                }
                if (TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER.equals(obj)) {
                    return str2.replace("!", TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER);
                }
            } else if (!str2.endsWith(".apk")) {
                return v.n(B.j.b(str), (Arrays.equals(bArr, bArr2) || Arrays.equals(bArr, bArr3)) ? TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER : "!", str2);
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

    public static byte[] f(InputStream inputStream, int i9) {
        byte[] bArr = new byte[i9];
        int i10 = 0;
        while (i10 < i9) {
            int read = inputStream.read(bArr, i10, i9 - i10);
            if (read < 0) {
                throw new IllegalStateException(h.e.i(i9, "Not enough bytes to read: "));
            }
            i10 += read;
        }
        return bArr;
    }

    public static int[] g(ByteArrayInputStream byteArrayInputStream, int i9) {
        int[] iArr = new int[i9];
        int i10 = 0;
        for (int i11 = 0; i11 < i9; i11++) {
            i10 += (int) m(byteArrayInputStream, 2);
            iArr[i11] = i10;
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
    public static byte[] h(FileInputStream fileInputStream, int i9, int i10) {
        Inflater inflater = new Inflater();
        try {
            byte[] bArr = new byte[i10];
            byte[] bArr2 = new byte[2048];
            int i11 = 0;
            int i12 = 0;
            while (!inflater.finished() && !inflater.needsDictionary() && i11 < i9) {
                int read = fileInputStream.read(bArr2);
                if (read < 0) {
                    throw new IllegalStateException("Invalid zip data. Stream ended after $totalBytesRead bytes. Expected " + i9 + " bytes");
                }
                inflater.setInput(bArr2, 0, read);
                try {
                    i12 += inflater.inflate(bArr, i12, i10 - i12);
                    i11 += read;
                } catch (DataFormatException e9) {
                    throw new IllegalStateException(e9.getMessage());
                }
            }
            throw new IllegalStateException("Didn't read enough bytes during decompression. expected=" + i9 + " actual=" + i11);
        } finally {
            inflater.end();
        }
    }

    public static P0.e[] i(FileInputStream fileInputStream, byte[] bArr, byte[] bArr2, P0.e[] eVarArr) {
        byte[] bArr3 = f4293i;
        if (!Arrays.equals(bArr, bArr3)) {
            if (!Arrays.equals(bArr, f4294j)) {
                throw new IllegalStateException("Unsupported meta version");
            }
            int m = (int) m(fileInputStream, 2);
            byte[] h9 = h(fileInputStream, (int) m(fileInputStream, 4), (int) m(fileInputStream, 4));
            if (fileInputStream.read() > 0) {
                throw new IllegalStateException("Content found after the end of file");
            }
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(h9);
            try {
                P0.e[] k2 = k(byteArrayInputStream, bArr2, m, eVarArr);
                byteArrayInputStream.close();
                return k2;
            } catch (Throwable th) {
                try {
                    byteArrayInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (Arrays.equals(f4288d, bArr2)) {
            throw new IllegalStateException("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
        }
        if (!Arrays.equals(bArr, bArr3)) {
            throw new IllegalStateException("Unsupported meta version");
        }
        int m2 = (int) m(fileInputStream, 1);
        byte[] h10 = h(fileInputStream, (int) m(fileInputStream, 4), (int) m(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            throw new IllegalStateException("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(h10);
        try {
            P0.e[] j9 = j(byteArrayInputStream2, m2, eVarArr);
            byteArrayInputStream2.close();
            return j9;
        } catch (Throwable th3) {
            try {
                byteArrayInputStream2.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    public static P0.e[] j(ByteArrayInputStream byteArrayInputStream, int i9, P0.e[] eVarArr) {
        if (byteArrayInputStream.available() == 0) {
            return new P0.e[0];
        }
        if (i9 != eVarArr.length) {
            throw new IllegalStateException("Mismatched number of dex files found in metadata");
        }
        String[] strArr = new String[i9];
        int[] iArr = new int[i9];
        for (int i10 = 0; i10 < i9; i10++) {
            int m = (int) m(byteArrayInputStream, 2);
            iArr[i10] = (int) m(byteArrayInputStream, 2);
            strArr[i10] = new String(f(byteArrayInputStream, m), StandardCharsets.UTF_8);
        }
        for (int i11 = 0; i11 < i9; i11++) {
            P0.e eVar = eVarArr[i11];
            if (!((String) eVar.f5247c).equals(strArr[i11])) {
                throw new IllegalStateException("Order of dexfiles in metadata did not match baseline");
            }
            int i12 = iArr[i11];
            eVar.f5250f = i12;
            eVar.f5248d = g(byteArrayInputStream, i12);
        }
        return eVarArr;
    }

    public static P0.e[] k(ByteArrayInputStream byteArrayInputStream, byte[] bArr, int i9, P0.e[] eVarArr) {
        if (byteArrayInputStream.available() == 0) {
            return new P0.e[0];
        }
        if (i9 != eVarArr.length) {
            throw new IllegalStateException("Mismatched number of dex files found in metadata");
        }
        for (int i10 = 0; i10 < i9; i10++) {
            m(byteArrayInputStream, 2);
            String str = new String(f(byteArrayInputStream, (int) m(byteArrayInputStream, 2)), StandardCharsets.UTF_8);
            long m = m(byteArrayInputStream, 4);
            int m2 = (int) m(byteArrayInputStream, 2);
            P0.e eVar = null;
            if (eVarArr.length > 0) {
                int indexOf = str.indexOf("!");
                if (indexOf < 0) {
                    indexOf = str.indexOf(TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER);
                }
                String substring = indexOf > 0 ? str.substring(indexOf + 1) : str;
                int i11 = 0;
                while (true) {
                    if (i11 >= eVarArr.length) {
                        break;
                    }
                    if (((String) eVarArr[i11].f5247c).equals(substring)) {
                        eVar = eVarArr[i11];
                        break;
                    }
                    i11++;
                }
            }
            if (eVar == null) {
                throw new IllegalStateException("Missing profile key: ".concat(str));
            }
            eVar.f5254j = m;
            int[] g2 = g(byteArrayInputStream, m2);
            if (Arrays.equals(bArr, f4292h)) {
                eVar.f5250f = m2;
                eVar.f5248d = g2;
            }
        }
        return eVarArr;
    }

    public static P0.e[] l(FileInputStream fileInputStream, byte[] bArr, String str) {
        if (!Arrays.equals(bArr, f4289e)) {
            throw new IllegalStateException("Unsupported version");
        }
        int m = (int) m(fileInputStream, 1);
        byte[] h9 = h(fileInputStream, (int) m(fileInputStream, 4), (int) m(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            throw new IllegalStateException("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(h9);
        try {
            P0.e[] n2 = n(byteArrayInputStream, str, m);
            byteArrayInputStream.close();
            return n2;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static long m(InputStream inputStream, int i9) {
        byte[] f9 = f(inputStream, i9);
        long j9 = 0;
        for (int i10 = 0; i10 < i9; i10++) {
            j9 += (f9[i10] & ForkServer.ERROR) << (i10 * 8);
        }
        return j9;
    }

    public static P0.e[] n(ByteArrayInputStream byteArrayInputStream, String str, int i9) {
        TreeMap treeMap;
        if (byteArrayInputStream.available() == 0) {
            return new P0.e[0];
        }
        P0.e[] eVarArr = new P0.e[i9];
        for (int i10 = 0; i10 < i9; i10++) {
            int m = (int) m(byteArrayInputStream, 2);
            int m2 = (int) m(byteArrayInputStream, 2);
            eVarArr[i10] = new P0.e(str, new String(f(byteArrayInputStream, m), StandardCharsets.UTF_8), m(byteArrayInputStream, 4), m2, (int) m(byteArrayInputStream, 4), (int) m(byteArrayInputStream, 4), new int[m2], new TreeMap());
        }
        for (int i11 = 0; i11 < i9; i11++) {
            P0.e eVar = eVarArr[i11];
            int available = byteArrayInputStream.available() - eVar.f5252h;
            int i12 = 0;
            while (true) {
                int available2 = byteArrayInputStream.available();
                treeMap = (TreeMap) eVar.f5249e;
                if (available2 <= available) {
                    break;
                }
                i12 += (int) m(byteArrayInputStream, 2);
                treeMap.put(Integer.valueOf(i12), 1);
                for (int m8 = (int) m(byteArrayInputStream, 2); m8 > 0; m8--) {
                    m(byteArrayInputStream, 2);
                    int m9 = (int) m(byteArrayInputStream, 1);
                    if (m9 != 6 && m9 != 7) {
                        while (m9 > 0) {
                            m(byteArrayInputStream, 1);
                            for (int m10 = (int) m(byteArrayInputStream, 1); m10 > 0; m10--) {
                                m(byteArrayInputStream, 2);
                            }
                            m9--;
                        }
                    }
                }
            }
            if (byteArrayInputStream.available() != available) {
                throw new IllegalStateException("Read too much data during profile line parse");
            }
            eVar.f5248d = g(byteArrayInputStream, eVar.f5250f);
            int i13 = eVar.f5253i;
            BitSet valueOf = BitSet.valueOf(f(byteArrayInputStream, (((i13 * 2) + 7) & (-8)) / 8));
            for (int i14 = 0; i14 < i13; i14++) {
                int i15 = valueOf.get(i14) ? 2 : 0;
                if (valueOf.get(i14 + i13)) {
                    i15 |= 4;
                }
                if (i15 != 0) {
                    Integer num = (Integer) treeMap.get(Integer.valueOf(i14));
                    if (num == null) {
                        num = 0;
                    }
                    treeMap.put(Integer.valueOf(i14), Integer.valueOf(i15 | num.intValue()));
                }
            }
        }
        return eVarArr;
    }

    /* JADX WARN: Finally extract failed */
    public static boolean o(ByteArrayOutputStream byteArrayOutputStream, byte[] bArr, P0.e[] eVarArr) {
        long j9;
        ArrayList arrayList;
        int length;
        byte[] bArr2 = f4288d;
        int i9 = 0;
        if (!Arrays.equals(bArr, bArr2)) {
            byte[] bArr3 = f4289e;
            if (Arrays.equals(bArr, bArr3)) {
                byte[] b9 = b(eVarArr, bArr3);
                u(byteArrayOutputStream, eVarArr.length, 1);
                u(byteArrayOutputStream, b9.length, 4);
                byte[] a2 = a(b9);
                u(byteArrayOutputStream, a2.length, 4);
                byteArrayOutputStream.write(a2);
                return true;
            }
            byte[] bArr4 = f4291g;
            if (Arrays.equals(bArr, bArr4)) {
                u(byteArrayOutputStream, eVarArr.length, 1);
                for (P0.e eVar : eVarArr) {
                    int size = ((TreeMap) eVar.f5249e).size() * 4;
                    String d4 = d(bArr4, (String) eVar.f5246b, (String) eVar.f5247c);
                    Charset charset = StandardCharsets.UTF_8;
                    v(byteArrayOutputStream, d4.getBytes(charset).length);
                    v(byteArrayOutputStream, ((int[]) eVar.f5248d).length);
                    u(byteArrayOutputStream, size, 4);
                    u(byteArrayOutputStream, eVar.f5251g, 4);
                    byteArrayOutputStream.write(d4.getBytes(charset));
                    Iterator it = ((TreeMap) eVar.f5249e).keySet().iterator();
                    while (it.hasNext()) {
                        v(byteArrayOutputStream, ((Integer) it.next()).intValue());
                        v(byteArrayOutputStream, 0);
                    }
                    for (int i10 : (int[]) eVar.f5248d) {
                        v(byteArrayOutputStream, i10);
                    }
                }
                return true;
            }
            byte[] bArr5 = f4290f;
            if (Arrays.equals(bArr, bArr5)) {
                byte[] b10 = b(eVarArr, bArr5);
                u(byteArrayOutputStream, eVarArr.length, 1);
                u(byteArrayOutputStream, b10.length, 4);
                byte[] a4 = a(b10);
                u(byteArrayOutputStream, a4.length, 4);
                byteArrayOutputStream.write(a4);
                return true;
            }
            byte[] bArr6 = f4292h;
            if (!Arrays.equals(bArr, bArr6)) {
                return false;
            }
            v(byteArrayOutputStream, eVarArr.length);
            for (P0.e eVar2 : eVarArr) {
                String d7 = d(bArr6, (String) eVar2.f5246b, (String) eVar2.f5247c);
                Charset charset2 = StandardCharsets.UTF_8;
                v(byteArrayOutputStream, d7.getBytes(charset2).length);
                TreeMap treeMap = (TreeMap) eVar2.f5249e;
                v(byteArrayOutputStream, treeMap.size());
                v(byteArrayOutputStream, ((int[]) eVar2.f5248d).length);
                u(byteArrayOutputStream, eVar2.f5251g, 4);
                byteArrayOutputStream.write(d7.getBytes(charset2));
                Iterator it2 = treeMap.keySet().iterator();
                while (it2.hasNext()) {
                    v(byteArrayOutputStream, ((Integer) it2.next()).intValue());
                }
                for (int i11 : (int[]) eVar2.f5248d) {
                    v(byteArrayOutputStream, i11);
                }
            }
            return true;
        }
        ArrayList arrayList2 = new ArrayList(3);
        ArrayList arrayList3 = new ArrayList(3);
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        try {
            v(byteArrayOutputStream2, eVarArr.length);
            int i12 = 2;
            int i13 = 2;
            for (P0.e eVar3 : eVarArr) {
                u(byteArrayOutputStream2, eVar3.f5251g, 4);
                u(byteArrayOutputStream2, eVar3.f5254j, 4);
                u(byteArrayOutputStream2, eVar3.f5253i, 4);
                String d9 = d(bArr2, (String) eVar3.f5246b, (String) eVar3.f5247c);
                Charset charset3 = StandardCharsets.UTF_8;
                int length2 = d9.getBytes(charset3).length;
                v(byteArrayOutputStream2, length2);
                i13 = i13 + 14 + length2;
                byteArrayOutputStream2.write(d9.getBytes(charset3));
            }
            byte[] byteArray = byteArrayOutputStream2.toByteArray();
            if (i13 != byteArray.length) {
                throw new IllegalStateException("Expected size " + i13 + ", does not match actual size " + byteArray.length);
            }
            j jVar = new j(1, false, byteArray);
            byteArrayOutputStream2.close();
            arrayList2.add(jVar);
            ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
            int i14 = 0;
            int i15 = 0;
            while (i14 < eVarArr.length) {
                try {
                    P0.e eVar4 = eVarArr[i14];
                    v(byteArrayOutputStream3, i14);
                    v(byteArrayOutputStream3, eVar4.f5250f);
                    i15 = i15 + 4 + (eVar4.f5250f * i12);
                    int[] iArr = (int[]) eVar4.f5248d;
                    int length3 = iArr.length;
                    int i16 = i9;
                    int i17 = i12;
                    int i18 = i16;
                    while (i18 < length3) {
                        int i19 = iArr[i18];
                        v(byteArrayOutputStream3, i19 - i16);
                        i18++;
                        i16 = i19;
                    }
                    i14++;
                    i12 = i17;
                    i9 = 0;
                } catch (Throwable th) {
                }
            }
            byte[] byteArray2 = byteArrayOutputStream3.toByteArray();
            if (i15 != byteArray2.length) {
                throw new IllegalStateException("Expected size " + i15 + ", does not match actual size " + byteArray2.length);
            }
            j jVar2 = new j(3, true, byteArray2);
            byteArrayOutputStream3.close();
            arrayList2.add(jVar2);
            byteArrayOutputStream3 = new ByteArrayOutputStream();
            int i20 = 0;
            int i21 = 0;
            while (i20 < eVarArr.length) {
                try {
                    P0.e eVar5 = eVarArr[i20];
                    Iterator it3 = ((TreeMap) eVar5.f5249e).entrySet().iterator();
                    int i22 = 0;
                    while (it3.hasNext()) {
                        i22 |= ((Integer) ((Map.Entry) it3.next()).getValue()).intValue();
                    }
                    ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
                    try {
                        r(byteArrayOutputStream4, i22, eVar5);
                        byte[] byteArray3 = byteArrayOutputStream4.toByteArray();
                        byteArrayOutputStream4.close();
                        byteArrayOutputStream4 = new ByteArrayOutputStream();
                        try {
                            s(byteArrayOutputStream4, eVar5);
                            byte[] byteArray4 = byteArrayOutputStream4.toByteArray();
                            byteArrayOutputStream4.close();
                            v(byteArrayOutputStream3, i20);
                            int length4 = byteArray3.length + 2 + byteArray4.length;
                            int i23 = i21 + 6;
                            ArrayList arrayList4 = arrayList3;
                            u(byteArrayOutputStream3, length4, 4);
                            v(byteArrayOutputStream3, i22);
                            byteArrayOutputStream3.write(byteArray3);
                            byteArrayOutputStream3.write(byteArray4);
                            i21 = i23 + length4;
                            i20++;
                            arrayList3 = arrayList4;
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
            if (i21 != byteArray5.length) {
                throw new IllegalStateException("Expected size " + i21 + ", does not match actual size " + byteArray5.length);
            }
            j jVar3 = new j(4, true, byteArray5);
            byteArrayOutputStream3.close();
            arrayList2.add(jVar3);
            long j10 = 4;
            long size2 = j10 + j10 + 4 + (arrayList2.size() * 16);
            u(byteArrayOutputStream, arrayList2.size(), 4);
            int i24 = 0;
            while (i24 < arrayList2.size()) {
                j jVar4 = (j) arrayList2.get(i24);
                int i25 = jVar4.f4306a;
                if (i25 == 1) {
                    j9 = 0;
                } else if (i25 == 2) {
                    j9 = 1;
                } else if (i25 == 3) {
                    j9 = 2;
                } else if (i25 == 4) {
                    j9 = 3;
                } else {
                    if (i25 != 5) {
                        throw null;
                    }
                    j9 = 4;
                }
                u(byteArrayOutputStream, j9, 4);
                u(byteArrayOutputStream, size2, 4);
                byte[] bArr7 = jVar4.f4307b;
                if (jVar4.f4308c) {
                    long length5 = bArr7.length;
                    byte[] a6 = a(bArr7);
                    arrayList = arrayList5;
                    arrayList.add(a6);
                    u(byteArrayOutputStream, a6.length, 4);
                    u(byteArrayOutputStream, length5, 4);
                    length = a6.length;
                } else {
                    arrayList = arrayList5;
                    arrayList.add(bArr7);
                    u(byteArrayOutputStream, bArr7.length, 4);
                    u(byteArrayOutputStream, 0L, 4);
                    length = bArr7.length;
                }
                size2 += length;
                i24++;
                arrayList5 = arrayList;
            }
            ArrayList arrayList6 = arrayList5;
            for (int i26 = 0; i26 < arrayList6.size(); i26++) {
                byteArrayOutputStream.write((byte[]) arrayList6.get(i26));
            }
            return true;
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

    public static void p(ByteArrayOutputStream byteArrayOutputStream, P0.e eVar) {
        s(byteArrayOutputStream, eVar);
        int[] iArr = (int[]) eVar.f5248d;
        int length = iArr.length;
        int i9 = 0;
        int i10 = 0;
        while (i9 < length) {
            int i11 = iArr[i9];
            v(byteArrayOutputStream, i11 - i10);
            i9++;
            i10 = i11;
        }
        int i12 = eVar.f5253i;
        byte[] bArr = new byte[(((i12 * 2) + 7) & (-8)) / 8];
        for (Map.Entry entry : ((TreeMap) eVar.f5249e).entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            int intValue2 = ((Integer) entry.getValue()).intValue();
            if ((intValue2 & 2) != 0) {
                int i13 = intValue / 8;
                bArr[i13] = (byte) (bArr[i13] | (1 << (intValue % 8)));
            }
            if ((intValue2 & 4) != 0) {
                int i14 = intValue + i12;
                int i15 = i14 / 8;
                bArr[i15] = (byte) ((1 << (i14 % 8)) | bArr[i15]);
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void q(ByteArrayOutputStream byteArrayOutputStream, P0.e eVar, String str) {
        Charset charset = StandardCharsets.UTF_8;
        v(byteArrayOutputStream, str.getBytes(charset).length);
        v(byteArrayOutputStream, eVar.f5250f);
        u(byteArrayOutputStream, eVar.f5252h, 4);
        u(byteArrayOutputStream, eVar.f5251g, 4);
        u(byteArrayOutputStream, eVar.f5253i, 4);
        byteArrayOutputStream.write(str.getBytes(charset));
    }

    public static void r(ByteArrayOutputStream byteArrayOutputStream, int i9, P0.e eVar) {
        int bitCount = Integer.bitCount(i9 & (-2));
        int i10 = eVar.f5253i;
        byte[] bArr = new byte[(((bitCount * i10) + 7) & (-8)) / 8];
        for (Map.Entry entry : ((TreeMap) eVar.f5249e).entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            int intValue2 = ((Integer) entry.getValue()).intValue();
            int i11 = 0;
            for (int i12 = 1; i12 <= 4; i12 <<= 1) {
                if (i12 != 1 && (i12 & i9) != 0) {
                    if ((i12 & intValue2) == i12) {
                        int i13 = (i11 * i10) + intValue;
                        int i14 = i13 / 8;
                        bArr[i14] = (byte) ((1 << (i13 % 8)) | bArr[i14]);
                    }
                    i11++;
                }
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void s(ByteArrayOutputStream byteArrayOutputStream, P0.e eVar) {
        int i9 = 0;
        for (Map.Entry entry : ((TreeMap) eVar.f5249e).entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            if ((((Integer) entry.getValue()).intValue() & 1) != 0) {
                v(byteArrayOutputStream, intValue - i9);
                v(byteArrayOutputStream, 0);
                i9 = intValue;
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:(3:53|54|55)|57|(3:235|236|(4:238|239|240|241)(2:245|246))|59|(3:67|68|(3:75|76|(4:78|79|80|(1:74))(2:81|82))(3:(1:71)|72|(0)))|98|(2:102|(5:106|107|108|109|(2:111|112)(3:113|114|115))(2:104|105))|129|(1:131)(3:135|136|(13:140|141|142|143|144|145|147|148|149|(3:154|155|(9:157|(2:158|(1:160)(1:161))|162|163|164|165|166|167|168))|151|152|153)(2:138|139))|(1:133)|134) */
    /* JADX WARN: Code restructure failed: missing block: B:254:0x0139, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:255:0x013a, code lost:
    
        r20.d(7, r0);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01d3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0107 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x02e9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x016f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v66, types: [P0.e[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r9v16, types: [P0.e[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void t(Context context, Executor executor, c cVar, boolean z8) {
        boolean z9;
        FileInputStream fileInputStream;
        ?? r72;
        Serializable serializable;
        P0.e[] eVarArr;
        P0.e[] eVarArr2;
        byte[] bArr;
        ?? r73;
        boolean z10;
        boolean z11;
        Throwable th;
        Throwable th2;
        boolean z12;
        boolean z13;
        byte[] bArr2;
        ByteArrayOutputStream byteArrayOutputStream;
        int i9;
        a aVar;
        FileInputStream a2;
        boolean z14;
        boolean z15;
        Context applicationContext = context.getApplicationContext();
        String packageName = applicationContext.getPackageName();
        ApplicationInfo applicationInfo = applicationContext.getApplicationInfo();
        AssetManager assets = applicationContext.getAssets();
        String name = new File(applicationInfo.sourceDir).getName();
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
            File filesDir = context.getFilesDir();
            if (!z8) {
                File file = new File(filesDir, "profileinstaller_profileWrittenFor_lastUpdateTime.dat");
                if (file.exists()) {
                    try {
                        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
                        try {
                            long readLong = dataInputStream.readLong();
                            dataInputStream.close();
                            z15 = readLong == packageInfo.lastUpdateTime;
                            if (z15) {
                                cVar.d(2, null);
                            }
                        } finally {
                        }
                    } catch (IOException unused) {
                    }
                    if (z15) {
                        Log.d("ProfileInstaller", "Skipping profile installation for " + context.getPackageName());
                        i.c(context, false);
                        return;
                    }
                }
                z15 = false;
                if (z15) {
                }
            }
            Log.d("ProfileInstaller", "Installing profile for " + context.getPackageName());
            File file2 = new File(new File("/data/misc/profiles/cur/0", packageName), "primary.prof");
            a aVar2 = new a(assets, executor, cVar, name, file2);
            byte[] bArr3 = (byte[]) aVar2.f4280e;
            if (bArr3 != null) {
                if (file2.exists()) {
                    if (!file2.canWrite()) {
                        aVar2.b(4, null);
                    }
                    aVar2.f4276a = true;
                    byte[] bArr4 = f4286b;
                    try {
                        try {
                            fileInputStream = aVar2.a(assets, "dexopt/baseline.prof");
                        } catch (FileNotFoundException e9) {
                            cVar.d(6, e9);
                            fileInputStream = null;
                            r72 = 8;
                            r73 = 8;
                            if (fileInputStream != null) {
                            }
                            eVarArr = (P0.e[]) aVar2.f4283h;
                            if (eVarArr != null) {
                            }
                            c cVar2 = (c) aVar2.f4279d;
                            eVarArr2 = (P0.e[]) aVar2.f4283h;
                            if (eVarArr2 != null) {
                            }
                            bArr = (byte[]) aVar2.f4281f;
                            if (bArr != null) {
                            }
                            if (z11) {
                            }
                            z13 = z11;
                            z14 = z12;
                            i.c(context, (z13 || !z8) ? false : z14);
                        } catch (IOException e10) {
                            cVar.d(7, e10);
                            fileInputStream = null;
                            r72 = 8;
                            r73 = 8;
                            if (fileInputStream != null) {
                            }
                            eVarArr = (P0.e[]) aVar2.f4283h;
                            if (eVarArr != null) {
                            }
                            c cVar22 = (c) aVar2.f4279d;
                            eVarArr2 = (P0.e[]) aVar2.f4283h;
                            if (eVarArr2 != null) {
                            }
                            bArr = (byte[]) aVar2.f4281f;
                            if (bArr != null) {
                            }
                            if (z11) {
                            }
                            z13 = z11;
                            z14 = z12;
                            i.c(context, (z13 || !z8) ? false : z14);
                        }
                        if (fileInputStream != null) {
                            try {
                                try {
                                } catch (IllegalStateException e11) {
                                    cVar.d(8, e11);
                                    fileInputStream.close();
                                    serializable = null;
                                    aVar2.f4283h = serializable;
                                    eVarArr = (P0.e[]) aVar2.f4283h;
                                    if (eVarArr != null) {
                                    }
                                    c cVar222 = (c) aVar2.f4279d;
                                    eVarArr2 = (P0.e[]) aVar2.f4283h;
                                    if (eVarArr2 != null) {
                                    }
                                    bArr = (byte[]) aVar2.f4281f;
                                    if (bArr != null) {
                                    }
                                    if (z11) {
                                    }
                                    z13 = z11;
                                    z14 = z12;
                                    i.c(context, (z13 || !z8) ? false : z14);
                                }
                            } catch (IOException e12) {
                                cVar.d(7, e12);
                                fileInputStream.close();
                                serializable = null;
                                aVar2.f4283h = serializable;
                                eVarArr = (P0.e[]) aVar2.f4283h;
                                if (eVarArr != null) {
                                }
                                c cVar2222 = (c) aVar2.f4279d;
                                eVarArr2 = (P0.e[]) aVar2.f4283h;
                                if (eVarArr2 != null) {
                                }
                                bArr = (byte[]) aVar2.f4281f;
                                if (bArr != null) {
                                }
                                if (z11) {
                                }
                                z13 = z11;
                                z14 = z12;
                                i.c(context, (z13 || !z8) ? false : z14);
                            }
                            if (!Arrays.equals(bArr4, f(fileInputStream, 4))) {
                                throw new IllegalStateException("Invalid magic");
                            }
                            ?? l = l(fileInputStream, f(fileInputStream, 4), aVar2.f4277b);
                            try {
                                fileInputStream.close();
                                serializable = l;
                            } catch (IOException e13) {
                                cVar.d(7, e13);
                                serializable = l;
                            }
                            aVar2.f4283h = serializable;
                        }
                        eVarArr = (P0.e[]) aVar2.f4283h;
                        if (eVarArr != null && ((i9 = Build.VERSION.SDK_INT) >= 31 || i9 == 24 || i9 == 25)) {
                            try {
                                a2 = aVar2.a(assets, "dexopt/baseline.profm");
                            } catch (FileNotFoundException e14) {
                                cVar.d(9, e14);
                            } catch (IOException e15) {
                                cVar.d(7, e15);
                            } catch (IllegalStateException e16) {
                                aVar2.f4283h = null;
                                cVar.d(8, e16);
                            }
                            if (a2 == null) {
                                try {
                                    if (!Arrays.equals(f4287c, f(a2, 4))) {
                                        throw new IllegalStateException("Invalid magic");
                                    }
                                    aVar2.f4283h = i(a2, f(a2, 4), bArr3, eVarArr);
                                    a2.close();
                                    aVar = aVar2;
                                    if (aVar != null) {
                                        aVar2 = aVar;
                                    }
                                } finally {
                                }
                            } else {
                                if (a2 != null) {
                                    a2.close();
                                }
                                aVar = null;
                                if (aVar != null) {
                                }
                            }
                        }
                        c cVar22222 = (c) aVar2.f4279d;
                        eVarArr2 = (P0.e[]) aVar2.f4283h;
                        if (eVarArr2 != null && (bArr2 = (byte[]) aVar2.f4280e) != null) {
                            if (aVar2.f4276a) {
                                throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                            }
                            try {
                                byteArrayOutputStream = new ByteArrayOutputStream();
                                try {
                                    byteArrayOutputStream.write(bArr4);
                                    byteArrayOutputStream.write(bArr2);
                                } finally {
                                }
                            } catch (IOException e17) {
                                cVar22222.d(7, e17);
                            } catch (IllegalStateException e18) {
                                cVar22222.d(8, e18);
                            }
                            if (o(byteArrayOutputStream, bArr2, eVarArr2)) {
                                aVar2.f4281f = byteArrayOutputStream.toByteArray();
                                byteArrayOutputStream.close();
                                aVar2.f4283h = null;
                            } else {
                                cVar22222.d(5, null);
                                aVar2.f4283h = null;
                                byteArrayOutputStream.close();
                            }
                        }
                        bArr = (byte[]) aVar2.f4281f;
                        if (bArr != null) {
                            z11 = false;
                            z12 = true;
                        } else {
                            try {
                                if (!aVar2.f4276a) {
                                    throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                }
                                try {
                                    try {
                                        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                                        try {
                                            try {
                                                FileOutputStream fileOutputStream = new FileOutputStream((File) aVar2.f4282g);
                                                try {
                                                    try {
                                                        FileChannel channel = fileOutputStream.getChannel();
                                                        try {
                                                            FileLock tryLock = channel.tryLock();
                                                            try {
                                                                try {
                                                                    if (tryLock != null) {
                                                                        try {
                                                                            if (tryLock.isValid()) {
                                                                                byte[] bArr5 = new byte[512];
                                                                                while (true) {
                                                                                    int read = byteArrayInputStream.read(bArr5);
                                                                                    if (read <= 0) {
                                                                                        break;
                                                                                    } else {
                                                                                        fileOutputStream.write(bArr5, 0, read);
                                                                                    }
                                                                                }
                                                                                z12 = true;
                                                                                aVar2.b(1, null);
                                                                                tryLock.close();
                                                                                channel.close();
                                                                                fileOutputStream.close();
                                                                                byteArrayInputStream.close();
                                                                                aVar2.f4281f = null;
                                                                                aVar2.f4283h = null;
                                                                                z11 = true;
                                                                            }
                                                                        } catch (Throwable th3) {
                                                                            th = th3;
                                                                            Throwable th4 = th;
                                                                            if (tryLock == null) {
                                                                                throw th4;
                                                                            }
                                                                            try {
                                                                                tryLock.close();
                                                                                throw th4;
                                                                            } catch (Throwable th5) {
                                                                                th4.addSuppressed(th5);
                                                                                throw th4;
                                                                            }
                                                                        }
                                                                    }
                                                                    throw new IOException("Unable to acquire a lock on the underlying file channel.");
                                                                } catch (Throwable th6) {
                                                                    th = th6;
                                                                    Throwable th7 = th;
                                                                    if (channel == null) {
                                                                        throw th7;
                                                                    }
                                                                    try {
                                                                        channel.close();
                                                                        throw th7;
                                                                    } catch (Throwable th8) {
                                                                        th7.addSuppressed(th8);
                                                                        throw th7;
                                                                    }
                                                                }
                                                            } catch (Throwable th9) {
                                                                th = th9;
                                                            }
                                                        } catch (Throwable th10) {
                                                            th = th10;
                                                        }
                                                    } catch (Throwable th11) {
                                                        th = th11;
                                                        th2 = th;
                                                        try {
                                                            fileOutputStream.close();
                                                            throw th2;
                                                        } catch (Throwable th12) {
                                                            th2.addSuppressed(th12);
                                                            throw th2;
                                                        }
                                                    }
                                                } catch (Throwable th13) {
                                                    th = th13;
                                                    th2 = th;
                                                    fileOutputStream.close();
                                                    throw th2;
                                                }
                                            } catch (Throwable th14) {
                                                th = th14;
                                                th = th;
                                                try {
                                                    byteArrayInputStream.close();
                                                    throw th;
                                                } catch (Throwable th15) {
                                                    th.addSuppressed(th15);
                                                    throw th;
                                                }
                                            }
                                        } catch (Throwable th16) {
                                            th = th16;
                                            th = th;
                                            byteArrayInputStream.close();
                                            throw th;
                                        }
                                    } catch (FileNotFoundException e19) {
                                        e = e19;
                                        aVar2.b(6, e);
                                        z10 = r73;
                                        z11 = false;
                                        z12 = z10;
                                        if (z11) {
                                        }
                                        z13 = z11;
                                        z14 = z12;
                                        i.c(context, (z13 || !z8) ? false : z14);
                                    } catch (IOException e20) {
                                        e = e20;
                                        aVar2.b(7, e);
                                        z10 = r72;
                                        z11 = false;
                                        z12 = z10;
                                        if (z11) {
                                        }
                                        z13 = z11;
                                        z14 = z12;
                                        i.c(context, (z13 || !z8) ? false : z14);
                                    }
                                } catch (FileNotFoundException e21) {
                                    e = e21;
                                    r73 = 1;
                                    aVar2.b(6, e);
                                    z10 = r73;
                                    z11 = false;
                                    z12 = z10;
                                    if (z11) {
                                    }
                                    z13 = z11;
                                    z14 = z12;
                                    i.c(context, (z13 || !z8) ? false : z14);
                                } catch (IOException e22) {
                                    e = e22;
                                    r72 = 1;
                                    aVar2.b(7, e);
                                    z10 = r72;
                                    z11 = false;
                                    z12 = z10;
                                    if (z11) {
                                    }
                                    z13 = z11;
                                    z14 = z12;
                                    i.c(context, (z13 || !z8) ? false : z14);
                                }
                            } finally {
                                aVar2.f4281f = null;
                                aVar2.f4283h = null;
                            }
                        }
                        if (z11) {
                            e(packageInfo, filesDir);
                        }
                        z13 = z11;
                        z14 = z12;
                    } finally {
                    }
                    r72 = 8;
                    r73 = 8;
                } else {
                    try {
                        if (!file2.createNewFile()) {
                            aVar2.b(4, null);
                        }
                        aVar2.f4276a = true;
                        byte[] bArr42 = f4286b;
                        fileInputStream = aVar2.a(assets, "dexopt/baseline.prof");
                        r72 = 8;
                        r73 = 8;
                        if (fileInputStream != null) {
                        }
                        eVarArr = (P0.e[]) aVar2.f4283h;
                        if (eVarArr != null) {
                            a2 = aVar2.a(assets, "dexopt/baseline.profm");
                            if (a2 == null) {
                            }
                        }
                        c cVar222222 = (c) aVar2.f4279d;
                        eVarArr2 = (P0.e[]) aVar2.f4283h;
                        if (eVarArr2 != null) {
                            if (aVar2.f4276a) {
                            }
                        }
                        bArr = (byte[]) aVar2.f4281f;
                        if (bArr != null) {
                        }
                        if (z11) {
                        }
                        z13 = z11;
                        z14 = z12;
                    } catch (IOException unused2) {
                        z9 = true;
                        aVar2.b(4, null);
                    }
                }
                i.c(context, (z13 || !z8) ? false : z14);
            }
            aVar2.b(3, Integer.valueOf(Build.VERSION.SDK_INT));
            z9 = true;
            z13 = false;
            z14 = z9;
            i.c(context, (z13 || !z8) ? false : z14);
        } catch (PackageManager.NameNotFoundException e23) {
            cVar.d(7, e23);
            i.c(context, false);
        }
    }

    public static void u(ByteArrayOutputStream byteArrayOutputStream, long j9, int i9) {
        byte[] bArr = new byte[i9];
        for (int i10 = 0; i10 < i9; i10++) {
            bArr[i10] = (byte) ((j9 >> (i10 * 8)) & 255);
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void v(ByteArrayOutputStream byteArrayOutputStream, int i9) {
        u(byteArrayOutputStream, i9, 2);
    }
}
