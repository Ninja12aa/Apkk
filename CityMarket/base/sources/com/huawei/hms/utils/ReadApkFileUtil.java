package com.huawei.hms.utils;

import android.annotation.TargetApi;
import android.content.Context;
import android.text.TextUtils;
import android.util.AndroidException;
import android.util.Base64;
import com.huawei.hms.api.ConnectionResult;
import com.huawei.hms.support.log.HMSLog;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.Signature;
import java.security.SignatureException;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Collections;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes3.dex */
public class ReadApkFileUtil {
    public static final String EMUI10_PK = "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAx4nUogUyMCmzHhaEb420yvpw9zBs+ETzE9Qm77bGxl1Iml9JEkBkNTsUWOstLgUBajNhV+BAMVBHKMEdzoQbL5kIHkTgUVM65yewd+5+BhrcB9OQ3LHp+0BN6aLKZh71T4WvsvHFhfhQpShuGWkRkSaVGLFTHxX70kpWLzeZ3RtqiEUNIufPR2SFCH6EmecJ+HdkmBOh603IblCpGxwSWse0fDI98wZBEmV88RFaiYEgyiezLlWvXzqIj6I/xuyd5nGAegjH2y3cmoDE6CubecoB1jf4KdgACXgdiQ4Oc63MfLGTor3l6RCqeUk4APAMtyhK83jc72W1sdXMd/sj2wIDAQAB";
    public static final String EMUI11_PK = "MIIBojANBgkqhkiG9w0BAQEFAAOCAY8AMIIBigKCAYEAqq2eRTMYr2JHLtvuZzfgPrgU8oatD4Rar9fOD7E00es2VhtB3vTyaT2BvYPUPA/nbkHRPak3EZX77CfWj9tzLgSHJE8XLk9C+2ESkdrxCDA6z7I8X+cBDnA05OlCJeZFjnUbjYB8SP8M3BttdrvqtVPxTkEJhchC7UXnMLaJ3kQ3ZPjN7ubjYzO4rv7EtEpqr2bX+qjnSLIZZuUXraxqfdBuhGDIYq62dNsqiyrhX1mfvA3+43N4ZIs3BdfSYII8BNFmFxf+gyf1aoq386R2kAjHcrfOOhjAbZh+R1OAGLWPCqi3E9nB8EsZkeoTW/oIP6pJvgL3bnxq+1viT2dmZyipMgcx/3N6FJqkd67j/sPMtPlHJuq8/s0silzs13jAw1WBV6tWHFkLGpkWGs8jp50wQtndtY8cCPl2XPGmdPN72agH+zsHuKqr/HOB2TuzzaO8rKlGIDQlzZcCSHB28nnvOyBVN9xzLkbYiLnHfd6bTwzNPeqjWrTnPwKyH3BPAgMBAAE=";
    public static final String KEY_SIGNATURE = "Signature:";
    public static final String KEY_SIGNATURE2 = "Signature2:";
    public static final String KEY_SIGNATURE3 = "Signature3:";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f23062b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static String f23063c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static String f23064d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pattern f23061a = Pattern.compile("\\s*|\t|\r|\n");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static String f23065e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static String f23066f = null;

    public static String a(BufferedReader bufferedReader) throws IOException {
        int i10 = bufferedReader.read();
        if (i10 == -1) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder(10);
        while (i10 != -1) {
            char c10 = (char) i10;
            if (c10 == '\n') {
                break;
            }
            if (sb2.length() >= 4096) {
                throw new IOException("cert line is too long!");
            }
            sb2.append(c10);
            i10 = bufferedReader.read();
        }
        String string = sb2.toString();
        return (string.isEmpty() || !string.endsWith("\r")) ? string : string.substring(0, string.length() - 1);
    }

    public static String b(String str) {
        return str != null ? f23061a.matcher(str).replaceAll("") : "";
    }

    public static String bytesToString(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
        char[] cArr2 = new char[bArr.length * 2];
        for (int i10 = 0; i10 < bArr.length; i10++) {
            byte b10 = bArr[i10];
            int i11 = i10 * 2;
            cArr2[i11] = cArr[(b10 & 255) >>> 4];
            cArr2[i11 + 1] = cArr[b10 & 15];
        }
        return String.valueOf(cArr2);
    }

    @TargetApi(ConnectionResult.SERVICE_MISSING_PERMISSION)
    public static ArrayList<String> c(byte[] bArr) {
        if (bArr == null) {
            HMSLog.e("ReadApkFileUtil", "manifest is null！");
            return null;
        }
        ArrayList<String> arrayList = new ArrayList<>();
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(byteArrayInputStream, StandardCharsets.UTF_8));
                try {
                    String strA = a(bufferedReader);
                    boolean z10 = false;
                    while (strA != null) {
                        if (strA.equals("Name: META-INF/HUAWEI.CER")) {
                            for (String strA2 = a(bufferedReader); strA2 != null; strA2 = a(bufferedReader)) {
                                if (strA2.startsWith("Name:")) {
                                    strA = strA2;
                                    break;
                                }
                            }
                            z10 = true;
                        }
                        if (strA.length() != 0) {
                            arrayList.add(strA);
                        }
                        strA = a(bufferedReader);
                    }
                    if (z10) {
                        bufferedReader.close();
                        byteArrayInputStream.close();
                        return arrayList;
                    }
                    bufferedReader.close();
                    byteArrayInputStream.close();
                    return null;
                } catch (Throwable th) {
                    try {
                        bufferedReader.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                try {
                    byteArrayInputStream.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        } catch (IOException unused) {
            HMSLog.e("ReadApkFileUtil", "getManifestLinesArrary IOException!");
            return null;
        }
    }

    public static boolean checkSignature() {
        if (f23064d != null) {
            try {
                if (d(Base64.decode(EMUI11_PK, 0), e(f23066f, "SHA-384"), i(f23064d), "SHA384withRSA")) {
                    HMSLog.i("ReadApkFileUtil", "verifyMDMSignatureV3 verify successful!");
                    return true;
                }
                HMSLog.i("ReadApkFileUtil", "verifyMDMSignatureV3 verify failure!");
                return false;
            } catch (Exception e10) {
                HMSLog.i("ReadApkFileUtil", "verifyMDMSignatureV3 MDM verify Exception!:" + e10.getMessage());
            }
        } else if (f23063c != null) {
            try {
                if (d(Base64.decode(EMUI10_PK, 0), e(f23066f, "SHA-256"), i(f23063c), "SHA256withRSA")) {
                    HMSLog.i("ReadApkFileUtil", "verifyMDMSignatureV2 verify successful!");
                    return true;
                }
                HMSLog.i("ReadApkFileUtil", "verifyMDMSignatureV2 verify failure!");
                return false;
            } catch (Exception e11) {
                HMSLog.i("ReadApkFileUtil", "verifyMDMSignatureV2 MDM verify Exception!:" + e11.getMessage());
            }
        } else {
            if (f23062b == null) {
                return false;
            }
            try {
                if (d(i("30820122300d06092a864886f70d01010105000382010f003082010a0282010100a3d269348ac59923f65e8111c337605e29a1d1bc54fa96c1445050dd14d8d63b10f9f0230bb87ef348183660bedcabfdec045e235ed96935799fcdb4af5c97717ff3b0954eaf1b723225b3a00f81cbd67ce6dc5a4c07f7741ad3bf1913a480c6e267ab1740f409edd2dc33c8b718a8e30e56d9a93f321723c1d0c9ea62115f996812ceef186954595e39a19b74245542c407f7dddb1d12e6eedcfc0bd7cd945ef7255ad0fc9e796258e0fb5e52a23013d15033a32b4071b65f3f924ae5c5761e22327b4d2ae60f4158a5eb15565ba079de29b81540f5fbb3be101a95357f367fc661d797074ff3826950029c52223e4594673a24a334cae62d63b838ba3df9770203010001"), e(f23066f, "SHA-256"), i(f23062b), "SHA256withRSA")) {
                    HMSLog.i("ReadApkFileUtil", "verifyMDMSignatureV1 verify successful!");
                    return true;
                }
                HMSLog.i("ReadApkFileUtil", "verifyMDMSignatureV1 verify failure!");
                return false;
            } catch (Exception e12) {
                HMSLog.i("ReadApkFileUtil", "verifyMDMSignatureV1 MDM verify Exception!:" + e12.getMessage());
            }
        }
    }

    public static boolean d(byte[] bArr, byte[] bArr2, byte[] bArr3, String str) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException {
        Signature signature = Signature.getInstance(str);
        signature.initVerify(KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(bArr)));
        signature.update(bArr2);
        return signature.verify(bArr3);
    }

    @TargetApi(ConnectionResult.SERVICE_MISSING_PERMISSION)
    public static byte[] e(String str, String str2) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance(str2);
        messageDigest.update(str.getBytes(StandardCharsets.UTF_8.name()));
        return messageDigest.digest();
    }

    @TargetApi(ConnectionResult.SERVICE_MISSING_PERMISSION)
    public static byte[] f(ArrayList<String> arrayList) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(byteArrayOutputStream, StandardCharsets.UTF_8));
        try {
            try {
                Collections.sort(arrayList);
                int size = arrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    String str = arrayList.get(i10);
                    bufferedWriter.write(str, 0, str.length());
                    bufferedWriter.write("\r\n", 0, 2);
                }
                bufferedWriter.flush();
            } catch (Exception e10) {
                HMSLog.i("ReadApkFileUtil", "getManifestBytesbySorted Exception!" + e10.getMessage());
            }
            return byteArrayOutputStream.toByteArray();
        } finally {
            IOUtils.closeQuietly((OutputStream) byteArrayOutputStream);
            IOUtils.closeQuietly((Writer) bufferedWriter);
        }
    }

    public static byte[] g(ZipFile zipFile, String str) throws Throwable {
        Throwable th;
        InputStream inputStream;
        Exception e10;
        Throwable th2;
        BufferedInputStream bufferedInputStream;
        ByteArrayOutputStream byteArrayOutputStream;
        OutputStream outputStream;
        OutputStream outputStream2;
        OutputStream outputStream3;
        ZipEntry entry = zipFile.getEntry(str);
        OutputStream outputStream4 = null;
        outputStream4 = null;
        if (entry == null) {
            return null;
        }
        try {
            inputStream = zipFile.getInputStream(entry);
            if (inputStream == null) {
                IOUtils.closeQuietly(inputStream);
                IOUtils.closeQuietly((InputStream) null);
                IOUtils.closeQuietly((OutputStream) null);
                IOUtils.closeQuietly((OutputStream) null);
                return null;
            }
            try {
                bufferedInputStream = new BufferedInputStream(inputStream);
                try {
                    byte[] bArr = new byte[4096];
                    byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(byteArrayOutputStream);
                        try {
                            for (int i10 = bufferedInputStream.read(bArr, 0, 4096); i10 > 0; i10 = bufferedInputStream.read(bArr, 0, 4096)) {
                                bufferedOutputStream.write(bArr, 0, i10);
                            }
                            bufferedOutputStream.flush();
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            IOUtils.closeQuietly(inputStream);
                            IOUtils.closeQuietly((InputStream) bufferedInputStream);
                            IOUtils.closeQuietly((OutputStream) byteArrayOutputStream);
                            IOUtils.closeQuietly((OutputStream) bufferedOutputStream);
                            return byteArray;
                        } catch (Exception e11) {
                            e10 = e11;
                            outputStream = bufferedOutputStream;
                            try {
                                HMSLog.i("ReadApkFileUtil", "getManifestBytes Exception!" + e10.getMessage());
                                IOUtils.closeQuietly(inputStream);
                                IOUtils.closeQuietly((InputStream) bufferedInputStream);
                                IOUtils.closeQuietly((OutputStream) byteArrayOutputStream);
                                IOUtils.closeQuietly(outputStream);
                                return null;
                            } catch (Throwable th3) {
                                th2 = th3;
                                outputStream3 = outputStream;
                                bufferedInputStream = bufferedInputStream;
                                outputStream2 = outputStream3;
                                outputStream4 = outputStream2;
                                IOUtils.closeQuietly(inputStream);
                                IOUtils.closeQuietly((InputStream) bufferedInputStream);
                                IOUtils.closeQuietly((OutputStream) byteArrayOutputStream);
                                IOUtils.closeQuietly(outputStream4);
                                throw th2;
                            }
                        } catch (Throwable th4) {
                            th2 = th4;
                            outputStream2 = bufferedOutputStream;
                            outputStream4 = outputStream2;
                            IOUtils.closeQuietly(inputStream);
                            IOUtils.closeQuietly((InputStream) bufferedInputStream);
                            IOUtils.closeQuietly((OutputStream) byteArrayOutputStream);
                            IOUtils.closeQuietly(outputStream4);
                            throw th2;
                        }
                    } catch (Exception e12) {
                        e10 = e12;
                        outputStream = null;
                    } catch (Throwable th5) {
                        th2 = th5;
                        IOUtils.closeQuietly(inputStream);
                        IOUtils.closeQuietly((InputStream) bufferedInputStream);
                        IOUtils.closeQuietly((OutputStream) byteArrayOutputStream);
                        IOUtils.closeQuietly(outputStream4);
                        throw th2;
                    }
                } catch (Exception e13) {
                    e10 = e13;
                    byteArrayOutputStream = null;
                    outputStream = byteArrayOutputStream;
                    HMSLog.i("ReadApkFileUtil", "getManifestBytes Exception!" + e10.getMessage());
                    IOUtils.closeQuietly(inputStream);
                    IOUtils.closeQuietly((InputStream) bufferedInputStream);
                    IOUtils.closeQuietly((OutputStream) byteArrayOutputStream);
                    IOUtils.closeQuietly(outputStream);
                    return null;
                } catch (Throwable th6) {
                    th2 = th6;
                    byteArrayOutputStream = null;
                    outputStream3 = null;
                    bufferedInputStream = bufferedInputStream;
                    outputStream2 = outputStream3;
                    outputStream4 = outputStream2;
                    IOUtils.closeQuietly(inputStream);
                    IOUtils.closeQuietly((InputStream) bufferedInputStream);
                    IOUtils.closeQuietly((OutputStream) byteArrayOutputStream);
                    IOUtils.closeQuietly(outputStream4);
                    throw th2;
                }
            } catch (Exception e14) {
                e10 = e14;
                bufferedInputStream = null;
                byteArrayOutputStream = null;
                outputStream = byteArrayOutputStream;
                HMSLog.i("ReadApkFileUtil", "getManifestBytes Exception!" + e10.getMessage());
                IOUtils.closeQuietly(inputStream);
                IOUtils.closeQuietly((InputStream) bufferedInputStream);
                IOUtils.closeQuietly((OutputStream) byteArrayOutputStream);
                IOUtils.closeQuietly(outputStream);
                return null;
            } catch (Throwable th7) {
                th = th7;
                th2 = th;
                bufferedInputStream = null;
                byteArrayOutputStream = null;
                IOUtils.closeQuietly(inputStream);
                IOUtils.closeQuietly((InputStream) bufferedInputStream);
                IOUtils.closeQuietly((OutputStream) byteArrayOutputStream);
                IOUtils.closeQuietly(outputStream4);
                throw th2;
            }
        } catch (Exception e15) {
            e10 = e15;
            inputStream = null;
        } catch (Throwable th8) {
            th = th8;
            inputStream = null;
        }
    }

    public static String getHmsPath(Context context) {
        try {
            return context.getPackageManager().getApplicationInfo("com.huawei.hwid", 128).sourceDir;
        } catch (AndroidException | RuntimeException unused) {
            HMSLog.e("ReadApkFileUtil", "HMS is not found!");
            return null;
        }
    }

    @TargetApi(ConnectionResult.SERVICE_MISSING_PERMISSION)
    public static void h(byte[] bArr) throws Throwable {
        Throwable th;
        BufferedReader bufferedReader;
        ByteArrayInputStream byteArrayInputStream;
        if (bArr == null) {
            HMSLog.e("ReadApkFileUtil", "manifest is null！");
            return;
        }
        StringBuffer stringBuffer = new StringBuffer();
        ByteArrayInputStream byteArrayInputStream2 = null;
        bufferedReader = null;
        BufferedReader bufferedReader2 = null;
        BufferedReader bufferedReader3 = null;
        f23062b = null;
        f23063c = null;
        f23064d = null;
        try {
            byteArrayInputStream = new ByteArrayInputStream(bArr);
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(byteArrayInputStream, StandardCharsets.UTF_8));
                try {
                    String strA = a(bufferedReader);
                    while (strA != null) {
                        if (strA.length() != 0) {
                            if (strA.startsWith("ApkHash:")) {
                                f23065e = b(strA.substring(strA.indexOf(":") + 1));
                            }
                            if (strA.startsWith(KEY_SIGNATURE)) {
                                f23062b = b(strA.substring(strA.indexOf(":") + 1));
                                strA = a(bufferedReader);
                            } else if (strA.startsWith(KEY_SIGNATURE2)) {
                                f23063c = b(strA.substring(strA.indexOf(":") + 1));
                                strA = a(bufferedReader);
                            } else if (strA.startsWith(KEY_SIGNATURE3)) {
                                f23064d = b(strA.substring(strA.indexOf(":") + 1));
                                strA = a(bufferedReader);
                            } else {
                                stringBuffer.append(strA);
                                stringBuffer.append("\r\n");
                            }
                        }
                        strA = a(bufferedReader);
                    }
                    f23066f = stringBuffer.toString();
                } catch (Exception unused) {
                    bufferedReader3 = bufferedReader;
                    try {
                        HMSLog.e("ReadApkFileUtil", "loadApkCert Exception!");
                        bufferedReader = bufferedReader3;
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedReader = bufferedReader3;
                        byteArrayInputStream2 = byteArrayInputStream;
                        byteArrayInputStream = byteArrayInputStream2;
                        bufferedReader2 = bufferedReader;
                        IOUtils.closeQuietly((InputStream) byteArrayInputStream);
                        IOUtils.closeQuietly((Reader) bufferedReader2);
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    bufferedReader2 = bufferedReader;
                    IOUtils.closeQuietly((InputStream) byteArrayInputStream);
                    IOUtils.closeQuietly((Reader) bufferedReader2);
                    throw th;
                }
            } catch (Exception unused2) {
            } catch (Throwable th4) {
                th = th4;
                IOUtils.closeQuietly((InputStream) byteArrayInputStream);
                IOUtils.closeQuietly((Reader) bufferedReader2);
                throw th;
            }
        } catch (Exception unused3) {
            byteArrayInputStream = null;
        } catch (Throwable th5) {
            th = th5;
            bufferedReader = null;
            byteArrayInputStream = byteArrayInputStream2;
            bufferedReader2 = bufferedReader;
            IOUtils.closeQuietly((InputStream) byteArrayInputStream);
            IOUtils.closeQuietly((Reader) bufferedReader2);
            throw th;
        }
        IOUtils.closeQuietly((InputStream) byteArrayInputStream);
        IOUtils.closeQuietly((Reader) bufferedReader);
    }

    public static byte[] i(String str) {
        if (TextUtils.isEmpty(str)) {
            return new byte[0];
        }
        int length = str.length();
        byte[] bArr = new byte[length % 2 == 0 ? length / 2 : (length / 2) + 1];
        for (int i10 = 0; i10 < length; i10 += 2) {
            int i11 = i10 + 1;
            if (i11 < length) {
                bArr[i10 / 2] = (byte) (Character.digit(str.charAt(i11), 16) + (Character.digit(str.charAt(i10), 16) << 4));
            } else {
                bArr[i10 / 2] = (byte) (Character.digit(str.charAt(i10), 16) << 4);
            }
        }
        return bArr;
    }

    @TargetApi(ConnectionResult.SERVICE_MISSING_PERMISSION)
    public static boolean isCertFound(String str) throws Throwable {
        ZipFile zipFile;
        boolean z10 = false;
        ZipFile zipFile2 = null;
        try {
            try {
                zipFile = new ZipFile(str);
                try {
                    boolean z11 = zipFile.getEntry("META-INF/HUAWEI.CER") != null;
                    if (z11) {
                        h(g(zipFile, "META-INF/HUAWEI.CER"));
                    }
                    try {
                        zipFile.close();
                    } catch (IOException e10) {
                        HMSLog.e("ReadApkFileUtil", "zipFile.close Exception!" + e10.getMessage());
                    }
                    z10 = z11;
                } catch (Exception e11) {
                    e = e11;
                    zipFile2 = zipFile;
                    HMSLog.e("ReadApkFileUtil", "isCertFound Exception!" + e.getMessage());
                    if (zipFile2 != null) {
                        try {
                            zipFile2.close();
                        } catch (IOException e12) {
                            HMSLog.e("ReadApkFileUtil", "zipFile.close Exception!" + e12.getMessage());
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    if (zipFile != null) {
                        try {
                            zipFile.close();
                        } catch (IOException e13) {
                            HMSLog.e("ReadApkFileUtil", "zipFile.close Exception!" + e13.getMessage());
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                zipFile = zipFile2;
            }
        } catch (Exception e14) {
            e = e14;
        }
        return z10;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00a6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static boolean verifyApkHash(String str) throws Throwable {
        ZipFile zipFile;
        ZipFile zipFile2 = null;
        try {
            try {
                zipFile = new ZipFile(str);
                try {
                    byte[] bArrG = g(zipFile, "META-INF/MANIFEST.MF");
                    ArrayList<String> arrayListC = c(bArrG);
                    if (arrayListC != null) {
                        bArrG = f(arrayListC);
                    }
                    MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                    messageDigest.update(bArrG);
                    String strBytesToString = bytesToString(messageDigest.digest());
                    String str2 = f23065e;
                    if (str2 == null || !str2.equals(strBytesToString)) {
                        try {
                            zipFile.close();
                            return false;
                        } catch (Exception e10) {
                            HMSLog.i("ReadApkFileUtil", "close stream Exception!" + e10.getMessage());
                            return false;
                        }
                    }
                    try {
                        zipFile.close();
                        return true;
                    } catch (Exception e11) {
                        HMSLog.i("ReadApkFileUtil", "close stream Exception!" + e11.getMessage());
                        return true;
                    }
                } catch (Exception e12) {
                    e = e12;
                    zipFile2 = zipFile;
                    HMSLog.i("ReadApkFileUtil", "verifyApkHash Exception!" + e.getMessage());
                    if (zipFile2 == null) {
                        return false;
                    }
                    try {
                        zipFile2.close();
                        return false;
                    } catch (Exception e13) {
                        HMSLog.i("ReadApkFileUtil", "close stream Exception!" + e13.getMessage());
                        return false;
                    }
                    if (zipFile != null) {
                        try {
                            zipFile.close();
                        } catch (Exception e14) {
                            HMSLog.i("ReadApkFileUtil", "close stream Exception!" + e14.getMessage());
                        }
                    }
                    throw th;
                } catch (Throwable th) {
                    th = th;
                    if (zipFile != null) {
                        zipFile.close();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                zipFile = zipFile2;
            }
        } catch (Exception e15) {
            e = e15;
        }
    }
}
