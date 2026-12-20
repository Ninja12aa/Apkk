package org.apache.commons.codec.digest;

import com.google.common.primitives.UnsignedBytes;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.commons.codec.Charsets;

/* loaded from: classes3.dex */
public class Sha2Crypt {
    private static final int ROUNDS_DEFAULT = 5000;
    private static final int ROUNDS_MAX = 999999999;
    private static final int ROUNDS_MIN = 1000;
    private static final String ROUNDS_PREFIX = "rounds=";
    private static final Pattern SALT_PATTERN = Pattern.compile("^\\$([56])\\$(rounds=(\\d+)\\$)?([\\.\\/a-zA-Z0-9]{1,16}).*");
    private static final int SHA256_BLOCKSIZE = 32;
    static final String SHA256_PREFIX = "$5$";
    private static final int SHA512_BLOCKSIZE = 64;
    static final String SHA512_PREFIX = "$6$";

    public static String sha256Crypt(byte[] bArr) {
        return sha256Crypt(bArr, null);
    }

    private static String sha2Crypt(byte[] bArr, String str, String str2, int i10, String str3) {
        int i11;
        boolean z10;
        byte b10;
        int length = bArr.length;
        if (str == null) {
            throw new IllegalArgumentException("Salt must not be null");
        }
        Matcher matcher = SALT_PATTERN.matcher(str);
        if (!matcher.find()) {
            throw new IllegalArgumentException("Invalid salt value: " + str);
        }
        if (matcher.group(3) != null) {
            i11 = Math.max(1000, Math.min(ROUNDS_MAX, Integer.parseInt(matcher.group(3))));
            z10 = true;
        } else {
            i11 = ROUNDS_DEFAULT;
            z10 = false;
        }
        String group = matcher.group(4);
        byte[] bytes = group.getBytes(Charsets.UTF_8);
        int length2 = bytes.length;
        MessageDigest digest = DigestUtils.getDigest(str3);
        digest.update(bArr);
        digest.update(bytes);
        MessageDigest digest2 = DigestUtils.getDigest(str3);
        digest2.update(bArr);
        digest2.update(bytes);
        digest2.update(bArr);
        byte[] digest3 = digest2.digest();
        int length3 = bArr.length;
        while (length3 > i10) {
            digest.update(digest3, 0, i10);
            length3 -= i10;
        }
        digest.update(digest3, 0, length3);
        for (int length4 = bArr.length; length4 > 0; length4 >>= 1) {
            if ((length4 & 1) != 0) {
                digest.update(digest3, 0, i10);
            } else {
                digest.update(bArr);
            }
        }
        byte[] digest4 = digest.digest();
        MessageDigest digest5 = DigestUtils.getDigest(str3);
        for (int i12 = 1; i12 <= length; i12++) {
            digest5.update(bArr);
        }
        byte[] digest6 = digest5.digest();
        byte[] bArr2 = new byte[length];
        int i13 = 0;
        while (i13 < length - i10) {
            System.arraycopy(digest6, 0, bArr2, i13, i10);
            i13 += i10;
        }
        System.arraycopy(digest6, 0, bArr2, i13, length - i13);
        MessageDigest digest7 = DigestUtils.getDigest(str3);
        for (int i14 = 1; i14 <= (digest4[0] & UnsignedBytes.MAX_VALUE) + 16; i14++) {
            digest7.update(bytes);
        }
        byte[] digest8 = digest7.digest();
        byte[] bArr3 = new byte[length2];
        int i15 = 0;
        while (i15 < length2 - i10) {
            System.arraycopy(digest8, 0, bArr3, i15, i10);
            i15 += i10;
        }
        System.arraycopy(digest8, 0, bArr3, i15, length2 - i15);
        MessageDigest messageDigest = digest;
        int i16 = 0;
        while (i16 <= i11 - 1) {
            messageDigest = DigestUtils.getDigest(str3);
            int i17 = i16 & 1;
            byte[] bArr4 = bytes;
            if (i17 != 0) {
                messageDigest.update(bArr2, 0, length);
            } else {
                messageDigest.update(digest4, 0, i10);
            }
            if (i16 % 3 != 0) {
                messageDigest.update(bArr3, 0, length2);
            }
            if (i16 % 7 != 0) {
                messageDigest.update(bArr2, 0, length);
            }
            if (i17 != 0) {
                messageDigest.update(digest4, 0, i10);
            } else {
                messageDigest.update(bArr2, 0, length);
            }
            digest4 = messageDigest.digest();
            i16++;
            bytes = bArr4;
        }
        byte[] bArr5 = bytes;
        StringBuilder sb2 = new StringBuilder(str2);
        if (z10) {
            sb2.append(ROUNDS_PREFIX);
            sb2.append(i11);
            sb2.append("$");
        }
        sb2.append(group);
        sb2.append("$");
        if (i10 == 32) {
            B64.b64from24bit(digest4[0], digest4[10], digest4[20], 4, sb2);
            B64.b64from24bit(digest4[21], digest4[1], digest4[11], 4, sb2);
            B64.b64from24bit(digest4[12], digest4[22], digest4[2], 4, sb2);
            B64.b64from24bit(digest4[3], digest4[13], digest4[23], 4, sb2);
            B64.b64from24bit(digest4[24], digest4[4], digest4[14], 4, sb2);
            B64.b64from24bit(digest4[15], digest4[25], digest4[5], 4, sb2);
            B64.b64from24bit(digest4[6], digest4[16], digest4[26], 4, sb2);
            B64.b64from24bit(digest4[27], digest4[7], digest4[17], 4, sb2);
            B64.b64from24bit(digest4[18], digest4[28], digest4[8], 4, sb2);
            B64.b64from24bit(digest4[9], digest4[19], digest4[29], 4, sb2);
            B64.b64from24bit((byte) 0, digest4[31], digest4[30], 3, sb2);
            b10 = 0;
        } else {
            B64.b64from24bit(digest4[0], digest4[21], digest4[42], 4, sb2);
            B64.b64from24bit(digest4[22], digest4[43], digest4[1], 4, sb2);
            B64.b64from24bit(digest4[44], digest4[2], digest4[23], 4, sb2);
            B64.b64from24bit(digest4[3], digest4[24], digest4[45], 4, sb2);
            B64.b64from24bit(digest4[25], digest4[46], digest4[4], 4, sb2);
            B64.b64from24bit(digest4[47], digest4[5], digest4[26], 4, sb2);
            B64.b64from24bit(digest4[6], digest4[27], digest4[48], 4, sb2);
            B64.b64from24bit(digest4[28], digest4[49], digest4[7], 4, sb2);
            B64.b64from24bit(digest4[50], digest4[8], digest4[29], 4, sb2);
            B64.b64from24bit(digest4[9], digest4[30], digest4[51], 4, sb2);
            B64.b64from24bit(digest4[31], digest4[52], digest4[10], 4, sb2);
            B64.b64from24bit(digest4[53], digest4[11], digest4[32], 4, sb2);
            B64.b64from24bit(digest4[12], digest4[33], digest4[54], 4, sb2);
            B64.b64from24bit(digest4[34], digest4[55], digest4[13], 4, sb2);
            B64.b64from24bit(digest4[56], digest4[14], digest4[35], 4, sb2);
            B64.b64from24bit(digest4[15], digest4[36], digest4[57], 4, sb2);
            B64.b64from24bit(digest4[37], digest4[58], digest4[16], 4, sb2);
            B64.b64from24bit(digest4[59], digest4[17], digest4[38], 4, sb2);
            B64.b64from24bit(digest4[18], digest4[39], digest4[60], 4, sb2);
            B64.b64from24bit(digest4[40], digest4[61], digest4[19], 4, sb2);
            B64.b64from24bit(digest4[62], digest4[20], digest4[41], 4, sb2);
            b10 = 0;
            B64.b64from24bit((byte) 0, (byte) 0, digest4[63], 2, sb2);
        }
        Arrays.fill(digest8, b10);
        Arrays.fill(bArr2, b10);
        Arrays.fill(bArr3, b10);
        messageDigest.reset();
        digest7.reset();
        Arrays.fill(bArr, b10);
        Arrays.fill(bArr5, b10);
        return sb2.toString();
    }

    public static String sha512Crypt(byte[] bArr) {
        return sha512Crypt(bArr, null);
    }

    public static String sha256Crypt(byte[] bArr, String str) {
        if (str == null) {
            str = SHA256_PREFIX + B64.getRandomSalt(8);
        }
        return sha2Crypt(bArr, str, SHA256_PREFIX, 32, MessageDigestAlgorithms.SHA_256);
    }

    public static String sha512Crypt(byte[] bArr, String str) {
        if (str == null) {
            str = SHA512_PREFIX + B64.getRandomSalt(8);
        }
        return sha2Crypt(bArr, str, SHA512_PREFIX, 64, MessageDigestAlgorithms.SHA_512);
    }

    public static String sha256Crypt(byte[] bArr, String str, Random random) {
        if (str == null) {
            str = SHA256_PREFIX + B64.getRandomSalt(8, random);
        }
        return sha2Crypt(bArr, str, SHA256_PREFIX, 32, MessageDigestAlgorithms.SHA_256);
    }

    public static String sha512Crypt(byte[] bArr, String str, Random random) {
        if (str == null) {
            str = SHA512_PREFIX + B64.getRandomSalt(8, random);
        }
        return sha2Crypt(bArr, str, SHA512_PREFIX, 64, MessageDigestAlgorithms.SHA_512);
    }
}
