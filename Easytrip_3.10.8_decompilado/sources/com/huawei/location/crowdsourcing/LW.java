package com.huawei.location.crowdsourcing;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import com.facebook.gamingservices.internal.TournamentShareDialogURIBuilder;
import com.google.gson.JsonSyntaxException;
import com.huawei.hms.mlsdk.common.MLApplicationSetting;
import com.huawei.location.crowdsourcing.Config;
import com.huawei.location.lite.common.grs.LocationNlpGrsHelper;
import com.huawei.location.lite.common.grs.LocationNlpGrsServiceEnum;
import com.huawei.location.lite.common.log.LogLocation;
import com.huawei.location.lite.common.util.APKUtil;
import com.huawei.location.lite.common.util.GsonUtil;
import com.huawei.location.lite.common.util.ROMUtil;
import com.huawei.location.lite.common.util.SystemPropertiesUtil;
import com.huawei.secure.android.common.encrypt.aes.AesGcm;
import com.huawei.secure.android.common.encrypt.aes.CipherUtil;
import com.huawei.secure.android.common.encrypt.rsa.RSAEncrypt;
import com.huawei.secure.android.common.encrypt.utils.EncryptUtil;
import com.huawei.secure.android.common.encrypt.utils.HexUtil;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import java.util.UUID;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import javax.crypto.Cipher;
import javax.crypto.CipherOutputStream;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public final class LW implements com.huawei.location.crowdsourcing.common.yn {
    private com.huawei.location.crowdsourcing.upload.entity.yn FB = com.huawei.location.crowdsourcing.upload.entity.yn.yn;
    private final Map<String, String> LW = new TreeMap();
    private com.huawei.location.crowdsourcing.upload.entity.Vw Vw;
    private final File dC;
    private com.huawei.location.crowdsourcing.upload.entity.Vw yn;

    /* JADX INFO: Access modifiers changed from: package-private */
    public LW(String str) {
        this.dC = new File(str + File.separator + "crowdsourcing_upload");
        FB();
    }

    private void FB() {
        Config config;
        config = Config.FB.yn;
        String G3 = config.G3();
        if (!G3.isEmpty()) {
            LogLocation.i("Uploader", "read patch policy");
            try {
                this.FB = (com.huawei.location.crowdsourcing.upload.entity.yn) GsonUtil.getInstance().fromJson(G3, com.huawei.location.crowdsourcing.upload.entity.yn.class);
            } catch (JsonSyntaxException unused) {
                LogLocation.e("Uploader", "read patch policy failed");
            }
        }
        if (this.FB == null) {
            this.FB = com.huawei.location.crowdsourcing.upload.entity.yn.yn;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00d4 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void LW() {
        Config config;
        String str;
        Config config2;
        String canonicalPath;
        com.huawei.location.crowdsourcing.upload.entity.FB fb;
        boolean z;
        Config config3;
        com.huawei.location.crowdsourcing.upload.entity.Vw vw;
        Config config4;
        String str2;
        File[] listFiles = this.dC.listFiles();
        if (listFiles == null) {
            LogLocation.e("Uploader", "upload folder not valid");
            return;
        }
        if (listFiles.length == 0) {
            LogLocation.e("Uploader", "files length is 0");
            return;
        }
        Object systemService = Vw.Vw().getSystemService("connectivity");
        if (systemService instanceof ConnectivityManager) {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) systemService).getActiveNetworkInfo();
            if (activeNetworkInfo == null || !activeNetworkInfo.isConnectedOrConnecting()) {
                LogLocation.e("Uploader", "network not available");
                return;
            }
        } else {
            LogLocation.e("Uploader", "not get CONNECTIVITY_SERVICE, treat as connected");
        }
        for (File file : listFiles) {
            try {
                canonicalPath = file.getCanonicalPath();
                String Vw = com.huawei.location.crowdsourcing.common.util.dC.Vw(Vw.Vw());
                fb = null;
                if (!TextUtils.equals(this.LW.get(MLApplicationSetting.BundleKeyConstants.AppInfo.COUNTRY_CODE), Vw)) {
                    LogLocation.d("Uploader", "update mcc:" + Vw);
                    this.LW.put(MLApplicationSetting.BundleKeyConstants.AppInfo.COUNTRY_CODE, Vw);
                    this.yn = null;
                }
            } catch (IOException unused) {
                str = "get path failed";
            }
            if (this.yn == null) {
                this.Vw = null;
                LogLocation.i("Uploader", "get log server");
                String grsHostAddress = LocationNlpGrsHelper.getGrsHostAddress(LocationNlpGrsServiceEnum.LOG_SERVICE);
                if (TextUtils.isEmpty(grsHostAddress)) {
                    str2 = "not get log server domain";
                } else {
                    Uri parse = Uri.parse(grsHostAddress);
                    String scheme = parse.getScheme();
                    if (scheme == null || !scheme.toLowerCase(Locale.ENGLISH).equals(TournamentShareDialogURIBuilder.scheme)) {
                        LogLocation.e("Uploader", "not https");
                        vw = null;
                        this.yn = vw;
                        if (vw != null) {
                            LogLocation.i("Uploader", "get log server");
                        } else {
                            LogLocation.e("Uploader", "not get log server");
                            str = "upload cloud failed";
                            LogLocation.e("Uploader", str);
                            config2 = Config.FB.yn;
                            config2.kN();
                            return;
                        }
                    } else {
                        String authority = parse.getAuthority();
                        if (TextUtils.isEmpty(authority)) {
                            str2 = "not get domain";
                        } else {
                            config4 = Config.FB.yn;
                            vw = new com.huawei.location.crowdsourcing.upload.entity.Vw(authority, config4.Ot());
                            this.yn = vw;
                            if (vw != null) {
                            }
                        }
                    }
                }
                LogLocation.e("Uploader", str2);
                vw = null;
                this.yn = vw;
                if (vw != null) {
                }
            }
            if (this.Vw == null) {
                com.huawei.location.crowdsourcing.upload.entity.Vw yn = new com.huawei.location.crowdsourcing.upload.yn().yn(this.yn, this.LW, "1063");
                this.Vw = yn;
                if (yn == null) {
                    LogLocation.e("Uploader", "not get server domain");
                    str = "upload cloud failed";
                    LogLocation.e("Uploader", str);
                    config2 = Config.FB.yn;
                    config2.kN();
                    return;
                }
                LogLocation.i("Uploader", "got server domain");
            }
            com.huawei.location.crowdsourcing.upload.entity.Vw vw2 = this.Vw;
            String FB = this.FB.FB();
            Pair<com.huawei.location.crowdsourcing.upload.entity.yn, com.huawei.location.crowdsourcing.upload.entity.FB> yn2 = new com.huawei.location.crowdsourcing.upload.Vw().yn(vw2, canonicalPath, this.LW, "1063", this.FB);
            if (yn2 != null) {
                com.huawei.location.crowdsourcing.upload.entity.yn ynVar = (com.huawei.location.crowdsourcing.upload.entity.yn) yn2.first;
                this.FB = ynVar;
                if (!TextUtils.equals(ynVar.FB(), FB)) {
                    LogLocation.i("Uploader", "save policy");
                    com.huawei.location.crowdsourcing.upload.entity.yn ynVar2 = this.FB;
                    config3 = Config.FB.yn;
                    config3.Vw(GsonUtil.getInstance().toJson(ynVar2));
                }
                fb = (com.huawei.location.crowdsourcing.upload.entity.FB) yn2.second;
            }
            if (fb == null) {
                LogLocation.e("Uploader", "not get upload info");
            } else {
                LogLocation.i("Uploader", "got upload info");
                if (new com.huawei.location.crowdsourcing.upload.LW().yn(fb.FB, canonicalPath)) {
                    LogLocation.i("Uploader", "upload file");
                    com.huawei.location.crowdsourcing.upload.entity.Vw vw3 = this.Vw;
                    String str3 = fb.yn;
                    String str4 = fb.Vw;
                    if (str3 == null || str4 == null) {
                        LogLocation.e("Uploader", "param check failed");
                        z = false;
                    } else {
                        z = new com.huawei.location.crowdsourcing.upload.FB().yn(this.LW, vw3, "1063", str3, str4);
                    }
                    if (!z) {
                        LogLocation.e("Uploader", "notify success failed");
                    } else {
                        LogLocation.i("Uploader", "notify success finish");
                        if (!file.delete()) {
                            str = "delete file failed";
                            LogLocation.e("Uploader", str);
                            config2 = Config.FB.yn;
                            config2.kN();
                            return;
                        }
                    }
                } else {
                    LogLocation.e("Uploader", "upload file failed");
                }
            }
            str = "upload cloud failed";
            LogLocation.e("Uploader", str);
            config2 = Config.FB.yn;
            config2.kN();
            return;
        }
        LogLocation.i("Uploader", "upload cloud success");
        config = Config.FB.yn;
        config.lS();
    }

    private static String yn(String str) {
        return str.replaceAll("[^a-zA-Z0-9().]", "-");
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a8, code lost:
    
        r11 = "AesGcm.decrypt Exception";
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00aa, code lost:
    
        com.huawei.location.lite.common.log.LogLocation.e("Uploader", r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00b1, code lost:
    
        r11 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00ae, code lost:
    
        r11 = "HexUtil.hexStr2ByteArray Exception";
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:48:0x010b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean yn(byte[] bArr, String str, String str2) {
        Config config;
        String str3;
        String str4;
        byte[] bArr2;
        boolean z;
        boolean z2;
        boolean z3;
        File file = new File(str);
        File file2 = new File(str2);
        byte[] generateSecureRandom = EncryptUtil.generateSecureRandom(16);
        byte[] hexStr2ByteArray = HexUtil.hexStr2ByteArray(Config.oc());
        byte[] hexStr2ByteArray2 = HexUtil.hexStr2ByteArray(Config.oc());
        config = Config.FB.yn;
        byte[] encrypt = RSAEncrypt.encrypt(hexStr2ByteArray2, EncryptUtil.getPublicKey(config.dW()));
        boolean z4 = false;
        if (encrypt == null || encrypt.length != 384) {
            str3 = "encrypt key get error";
        } else if (hexStr2ByteArray == null || hexStr2ByteArray.length == 0) {
            str3 = "store get aes key error";
        } else {
            Cipher aesGcmEncryptCipher = CipherUtil.getAesGcmEncryptCipher(hexStr2ByteArray, generateSecureRandom);
            if (aesGcmEncryptCipher == null) {
                LogLocation.e("Uploader", "get cipher failed");
                return false;
            }
            LogLocation.i("Uploader", "get cipher success. file");
            try {
                try {
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8));
                    try {
                        try {
                            FileOutputStream fileOutputStream = new FileOutputStream(file2);
                            try {
                                try {
                                    ZipOutputStream zipOutputStream = new ZipOutputStream(new CipherOutputStream(fileOutputStream, aesGcmEncryptCipher));
                                    try {
                                        fileOutputStream.write(encrypt);
                                        fileOutputStream.write(generateSecureRandom);
                                        zipOutputStream.putNextEntry(new ZipEntry(file.getName()));
                                        zipOutputStream.write(bArr);
                                        while (true) {
                                            String readLine = bufferedReader.readLine();
                                            z2 = true;
                                            if (readLine == null) {
                                                z3 = true;
                                                break;
                                            }
                                            byte[] hexStr2ByteArray3 = HexUtil.hexStr2ByteArray(readLine);
                                            if (hexStr2ByteArray3 == null || hexStr2ByteArray3.length <= 0) {
                                                break;
                                            }
                                            byte[] decrypt = AesGcm.decrypt(hexStr2ByteArray3, hexStr2ByteArray);
                                            if (decrypt == null || decrypt.length == 0) {
                                                break;
                                            }
                                            zipOutputStream.write(decrypt);
                                        }
                                        boolean z5 = !z3;
                                        zipOutputStream.finish();
                                        if (z3) {
                                            try {
                                                LogLocation.i("Uploader", "compress success");
                                            } catch (Throwable th) {
                                                th = th;
                                                try {
                                                    throw th;
                                                } finally {
                                                }
                                            }
                                        } else {
                                            LogLocation.e("Uploader", "compress error, key or file has been illegal changed!");
                                            z2 = false;
                                        }
                                        zipOutputStream.close();
                                        fileOutputStream.close();
                                        bufferedReader.close();
                                        z4 = z5;
                                        z = z2;
                                    } catch (Throwable th2) {
                                        th = th2;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    try {
                                        throw th;
                                    } finally {
                                    }
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                throw th;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            try {
                                throw th;
                            } catch (Throwable th6) {
                                try {
                                    bufferedReader.close();
                                } catch (Throwable th7) {
                                    th.addSuppressed(th7);
                                }
                                throw th6;
                            }
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        throw th;
                    }
                } catch (FileNotFoundException unused) {
                    str4 = "compress FileNotFoundException";
                    bArr2 = generateSecureRandom;
                    LogLocation.e("Uploader", str4);
                    z = bArr2;
                    if (z4) {
                    }
                    return z;
                } catch (IOException unused2) {
                    str4 = "compress IOException";
                    bArr2 = generateSecureRandom;
                    LogLocation.e("Uploader", str4);
                    z = bArr2;
                    if (z4) {
                    }
                    return z;
                }
            } catch (FileNotFoundException unused3) {
                generateSecureRandom = null;
                str4 = "compress FileNotFoundException";
                bArr2 = generateSecureRandom;
                LogLocation.e("Uploader", str4);
                z = bArr2;
                if (z4) {
                }
                return z;
            } catch (IOException unused4) {
                generateSecureRandom = null;
                str4 = "compress IOException";
                bArr2 = generateSecureRandom;
                LogLocation.e("Uploader", str4);
                z = bArr2;
                if (z4) {
                }
                return z;
            }
            if (z4) {
                file.delete();
            }
            return z;
        }
        LogLocation.e("Uploader", str3);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean Vw() {
        Config config;
        String str;
        String str2;
        File file = this.dC;
        if (file.exists()) {
            if (file.isDirectory()) {
                if (!file.canWrite()) {
                    str2 = "folder can not write";
                    LogLocation.e("FileUtil", str2);
                    str = "regularize folder failed";
                }
            } else if (!file.delete()) {
                str2 = "folder delete failed";
                LogLocation.e("FileUtil", str2);
                str = "regularize folder failed";
            }
            LogLocation.e("Uploader", str);
            return false;
        }
        if (!this.dC.exists() && !this.dC.mkdir()) {
            str = "create folder failed";
            LogLocation.e("Uploader", str);
            return false;
        }
        Map<String, String> map = this.LW;
        config = Config.FB.yn;
        map.put("shaSN", config.Yx());
        this.LW.put("model", Build.PRODUCT);
        this.LW.put("romVersion", SystemPropertiesUtil.getVersion());
        this.LW.put("emuiVersion", SystemPropertiesUtil.getEMUIVersion());
        this.LW.put("osVersion", SystemPropertiesUtil.getAndroidVersion());
        return true;
    }

    @Override // com.huawei.location.crowdsourcing.common.yn
    public void yn() {
        LogLocation.w("Uploader", "Stop");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean Vw(String str) {
        Config config;
        Config unused;
        LogLocation.i("Uploader", "packageName is " + Vw.Vw().getPackageName());
        config = Config.FB.yn;
        if (!config.Eu()) {
            LogLocation.d("Uploader", "not reach upload interval");
            return false;
        }
        LogLocation.i("Uploader", "start upload");
        if (!this.dC.isDirectory()) {
            LogLocation.e("Uploader", "not folder");
            return false;
        }
        File[] listFiles = this.dC.listFiles();
        if (listFiles == null) {
            LogLocation.e("Uploader", "upload folder not valid");
        } else {
            for (File file : listFiles) {
                if (file.isFile()) {
                    long abs = Math.abs(System.currentTimeMillis() - file.lastModified());
                    unused = Config.FB.yn;
                    if (abs >= 2592000000L) {
                        if (file.delete()) {
                            LogLocation.i("Uploader", "delete expired success");
                        } else {
                            LogLocation.e("Uploader", "delete expired failed");
                        }
                    }
                } else {
                    LogLocation.e("Uploader", file.delete() ? "delete invalid success" : "delete invalid failed");
                }
            }
        }
        LW();
        LogLocation.i("Uploader", "first upload end");
        String[] list = this.dC.list();
        if (list == null) {
            LogLocation.e("Uploader", "upload folder not valid");
        } else if (list.length != 0) {
            LogLocation.e("Uploader", "upload folder not empty, can not compress");
        } else {
            try {
                String canonicalPath = this.dC.getCanonicalPath();
                String uuid = UUID.randomUUID().toString();
                StringBuilder sb = new StringBuilder();
                sb.append(canonicalPath);
                sb.append(File.separator);
                String str2 = Build.PRODUCT;
                sb.append(String.format(Locale.ENGLISH, "%s_%s_%s_%s.zip", yn(str2), yn(SystemPropertiesUtil.getVersion()), uuid, new SimpleDateFormat("yyyyMMddHHmmssSSS", Locale.US).format(new Date(System.currentTimeMillis()))));
                String sb2 = sb.toString();
                String valueOf = String.valueOf('\r');
                String valueOf2 = String.valueOf('\n');
                String yn = yn(str2);
                String yn2 = yn(SystemPropertiesUtil.getVersion());
                String packageName = Vw.Vw().getPackageName();
                String emuiVerName = ROMUtil.getEmuiVerName();
                if (TextUtils.isEmpty(emuiVerName)) {
                    emuiVerName = Build.VERSION.RELEASE;
                }
                if (emuiVerName == null) {
                    emuiVerName = "";
                }
                if (yn(("{\"LogVersion\":\"002\",\"LogSubversion\":\"101\",\"ProductName\":\"" + yn + "\",\"ProductVersion\":\"" + yn2 + "\",\"hms\":\"true\",\"S1\":\"" + uuid + "\",\"VERSION\":\"" + APKUtil.getVersionName() + "\",\"PVer\":\"\",\"package_name\":\"" + packageName + "\",\"Os_version\":\"" + emuiVerName + "\",\"Product_info\":\"" + (Build.BRAND + " " + Build.MODEL) + "\"}" + valueOf + valueOf2).getBytes(StandardCharsets.UTF_8), str, sb2)) {
                    LW();
                    return true;
                }
                LogLocation.e("Uploader", "compress file failed");
                if (new File(sb2).delete()) {
                    LogLocation.i("Uploader", "delete failed file success");
                }
            } catch (IOException unused2) {
                LogLocation.e("Uploader", "get path failed");
            }
        }
        return false;
    }
}
