package com.huawei.location.crowdsourcing.upload;

import android.util.Pair;
import com.facebook.appevents.AppEventsConstants;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import com.huawei.location.crowdsourcing.upload.entity.FB;
import com.huawei.location.lite.common.log.LogLocation;
import com.huawei.location.lite.common.util.GsonUtil;
import com.huawei.secure.android.common.util.HexUtil;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes5.dex */
public class Vw {

    /* renamed from: com.huawei.location.crowdsourcing.upload.Vw$Vw, reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    private static class C0108Vw extends com.huawei.location.crowdsourcing.upload.http.yn {

        @SerializedName("patchPolicyList")
        com.huawei.location.crowdsourcing.upload.entity.yn E5;

        @SerializedName("reason")
        String yn = "";

        @SerializedName("resCode")
        int Vw = -1;

        @SerializedName("fileUniqueFlag")
        String FB = "";

        @SerializedName("currentTime")
        String LW = "";

        @SerializedName("uploadInfoList")
        List<yn> dC = new ArrayList();

        /* renamed from: com.huawei.location.crowdsourcing.upload.Vw$Vw$yn */
        /* loaded from: classes5.dex */
        static class yn {

            @SerializedName("uploadUrl")
            String yn = "";

            @SerializedName(FirebaseAnalytics.Param.METHOD)
            String Vw = "";

            @SerializedName("objectId")
            String FB = "";

            @SerializedName("headers")
            Map<String, String> LW = new HashMap();

            yn() {
            }

            public String toString() {
                return "UploadInfo{method='" + this.Vw + AbstractJsonLexerKt.END_OBJ;
            }
        }

        private C0108Vw() {
        }

        public String toString() {
            return "Resp{reason='" + this.yn + "', resCode='" + this.Vw + "', fileUniqueFlag='" + this.FB + "', currentTime='" + this.LW + "', uploadInfoList=" + this.dC + ", patchPolicyList=" + this.E5 + AbstractJsonLexerKt.END_OBJ;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes5.dex */
    public static class yn {

        @SerializedName("fileSize")
        final long FB;

        @SerializedName("fileSha256")
        final String Vw;

        @SerializedName("fileMd5")
        final String yn = "";

        yn(String str, long j) {
            this.Vw = str;
            this.FB = j;
        }
    }

    private static long yn(com.huawei.location.crowdsourcing.upload.entity.yn ynVar, long j) {
        long Vw = ynVar.Vw();
        long ceil = (long) Math.ceil(j / ynVar.yn());
        return ceil > ynVar.Vw() ? ceil : Vw;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005b A[Catch: all -> 0x0050, LOOP:0: B:4:0x000c->B:26:0x005b, LOOP_END, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0050, blocks: (B:6:0x000d, B:8:0x0015, B:17:0x0027, B:20:0x002f, B:34:0x0037, B:26:0x005b, B:22:0x003b, B:31:0x0042), top: B:5:0x000d, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0057 A[EDGE_INSN: B:27:0x0057->B:28:0x0057 BREAK  A[LOOP:0: B:4:0x000c->B:26:0x005b], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static List<yn> yn(File file, long j) {
        String str;
        ArrayList arrayList = new ArrayList();
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            while (true) {
                yn ynVar = null;
                try {
                    try {
                        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                        byte[] bArr = new byte[1024];
                        long j2 = j;
                        while (j2 > 0) {
                            try {
                                int read = fileInputStream.read(bArr, 0, j2 < ((long) 1024) ? (int) j2 : 1024);
                                if (read == -1) {
                                    break;
                                }
                                messageDigest.update(bArr, 0, read);
                                j2 -= read;
                            } catch (IOException unused) {
                                str = "read file error";
                                LogLocation.e("GetUploadInfo", str);
                                if (ynVar != null) {
                                }
                            }
                        }
                        long j3 = j - j2;
                        if (j3 > 0) {
                            ynVar = new yn(HexUtil.byteArray2HexStr(messageDigest.digest()), j3);
                        }
                    } finally {
                    }
                } catch (NoSuchAlgorithmException unused2) {
                    str = "NoSuchAlgorithmException SHA-256";
                }
                if (ynVar != null) {
                    break;
                }
                arrayList.add(ynVar);
            }
            fileInputStream.close();
        } catch (IOException unused3) {
            LogLocation.e("GetUploadInfo", "IOException");
        }
        return arrayList;
    }

    public Pair<com.huawei.location.crowdsourcing.upload.entity.yn, com.huawei.location.crowdsourcing.upload.entity.FB> yn(com.huawei.location.crowdsourcing.upload.entity.Vw vw, String str, Map<String, String> map, String str2, com.huawei.location.crowdsourcing.upload.entity.yn ynVar) {
        com.huawei.location.crowdsourcing.upload.entity.FB fb;
        File file = new File(str);
        if (!file.exists()) {
            LogLocation.e("GetUploadInfo", "file not exist");
            return null;
        }
        long length = file.length();
        com.huawei.location.crowdsourcing.upload.http.FB fb2 = new com.huawei.location.crowdsourcing.upload.http.FB(vw.yn, "/v2/getUploadInfo");
        fb2.yn(map).FB("logType", AppEventsConstants.EVENT_PARAM_VALUE_NO).FB("fileName", file.getName()).FB("fileSize", String.valueOf(length)).FB("encryptKey", AppEventsConstants.EVENT_PARAM_VALUE_NO).FB("others", "others").dC(vw.Vw, str2).Vw(SDKConstants.PARAM_APP_ID, str2);
        long yn2 = yn(ynVar, length);
        List<yn> yn3 = yn(file, yn2);
        C0108Vw c0108Vw = (C0108Vw) fb2.LW("fileHashList", GsonUtil.getInstance().toJsonTree(yn3, yn3.getClass()).getAsJsonArray().toString()).FB("patchSize", String.valueOf(yn2)).FB("patchNum", String.valueOf(((ArrayList) yn3).size())).FB("patchVer", ynVar.FB()).yn(C0108Vw.class);
        if (c0108Vw == null) {
            LogLocation.e("GetUploadInfo", "server return null");
            return null;
        }
        if (c0108Vw.Vw == 200009) {
            ynVar = c0108Vw.E5;
            if (ynVar == null) {
                LogLocation.e("GetUploadInfo", "200009 without patchPolicy");
                return null;
            }
            long yn4 = yn(ynVar, length);
            yn3 = yn(file, yn4);
            c0108Vw = (C0108Vw) fb2.LW("fileHashList", GsonUtil.getInstance().toJsonTree(yn3, yn3.getClass()).getAsJsonArray().toString()).FB("patchSize", String.valueOf(yn4)).FB("patchNum", String.valueOf(((ArrayList) yn3).size())).FB("patchVer", ynVar.FB()).yn(C0108Vw.class);
            if (c0108Vw == null) {
                LogLocation.e("GetUploadInfo", "redo failed");
                return null;
            }
        }
        if (!com.huawei.location.activity.model.Vw.Vw(c0108Vw.Vw)) {
            LogLocation.e("GetUploadInfo", "server return not success. error info:" + com.huawei.location.activity.model.Vw.yn(c0108Vw.Vw));
            return null;
        }
        if (c0108Vw.dC == null || yn3.size() != c0108Vw.dC.size()) {
            LogLocation.e("GetUploadInfo", "size diff");
            fb = null;
        } else {
            String str3 = c0108Vw.FB;
            if (str3 == null) {
                str3 = "";
            }
            String str4 = c0108Vw.LW;
            if (str4 == null) {
                str4 = "";
            }
            fb = new com.huawei.location.crowdsourcing.upload.entity.FB(str3, str4);
            for (int i = 0; i < yn3.size(); i++) {
                C0108Vw.yn ynVar2 = c0108Vw.dC.get(i);
                String str5 = ynVar2.yn;
                if (str5 == null) {
                    str5 = "";
                }
                Map map2 = ynVar2.LW;
                if (map2 == null) {
                    map2 = new HashMap();
                }
                fb.FB.add(new FB.yn(str5, yn3.get(i).FB, map2));
            }
        }
        if (fb == null) {
            return null;
        }
        return new Pair<>(ynVar, fb);
    }
}
