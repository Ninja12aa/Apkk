package HTTPClient;

import com.google.common.base.Ascii;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;
import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes.dex */
abstract class e0 {

    /* renamed from: a, reason: collision with root package name */
    private static final char[] f86a = {PolyshapeWriter.KEY_POINT, PolyshapeWriter.KEY_LINE, PolyshapeWriter.KEY_POLYGON, PolyshapeWriter.KEY_MULTIPOINT, PolyshapeWriter.KEY_CIRCLE, PolyshapeWriter.KEY_BOX, '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static final byte[] a(String str) {
        try {
            return b(str.getBytes("8859_1"));
        } catch (UnsupportedEncodingException e10) {
            throw new Error(e10.toString());
        }
    }

    public static final byte[] b(byte[] bArr) {
        try {
            return MessageDigest.getInstance(MessageDigestAlgorithms.MD5).digest(bArr);
        } catch (NoSuchAlgorithmException e10) {
            throw new Error(e10.toString());
        }
    }

    public static final byte[] c(byte[] bArr, byte[] bArr2) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.MD5);
            messageDigest.update(bArr);
            return messageDigest.digest(bArr2);
        } catch (NoSuchAlgorithmException e10) {
            throw new Error(e10.toString());
        }
    }

    public static final String d(String str) {
        try {
            return g(b(str.getBytes("8859_1")));
        } catch (UnsupportedEncodingException e10) {
            throw new Error(e10.toString());
        }
    }

    public static final String e(byte[] bArr) {
        return g(b(bArr));
    }

    public static final String f(byte[] bArr, byte[] bArr2) {
        return g(c(bArr, bArr2));
    }

    public static final String g(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer(bArr.length * 2);
        for (int i10 = 0; i10 < bArr.length; i10++) {
            char[] cArr = f86a;
            stringBuffer.append(cArr[(bArr[i10] >> 4) & 15]);
            stringBuffer.append(cArr[bArr[i10] & Ascii.SI]);
        }
        return stringBuffer.toString();
    }
}
