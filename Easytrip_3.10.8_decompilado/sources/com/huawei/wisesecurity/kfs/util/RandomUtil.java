package com.huawei.wisesecurity.kfs.util;

import com.huawei.secure.android.common.encrypt.utils.EncryptUtil;
import com.huawei.wisesecurity.kfs.crypto.codec.Encoder;
import com.huawei.wisesecurity.kfs.exception.CodecException;
import com.huawei.wisesecurity.kfs.log.LogKfs;

/* loaded from: classes5.dex */
public final class RandomUtil {
    private static final String TAG = "RandomUtil";

    public static byte[] generateRandomBytes(int i) {
        EncryptUtil.setBouncycastleFlag(true);
        return EncryptUtil.generateSecureRandom(i);
    }

    public static String generateRandomBytesBase64(int i) {
        try {
            return Encoder.BASE64.encode(generateRandomBytes(i));
        } catch (CodecException unused) {
            LogKfs.e(TAG, "base64 encode failed", new Object[0]);
            return "";
        }
    }

    public static String generateRandomHexString(int i, boolean z) {
        return HexUtil.encodeHexString(generateRandomBytes(i), z);
    }
}
