package HTTPClient;

import com.google.common.base.Ascii;
import com.google.common.net.HttpHeaders;
import java.io.IOException;

/* loaded from: classes.dex */
class d1 implements t {

    /* renamed from: a, reason: collision with root package name */
    q0 f80a;

    public d1(q0 q0Var) {
        this.f80a = q0Var;
    }

    private static String b(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer(bArr.length * 3);
        for (int i10 = 0; i10 < bArr.length; i10++) {
            stringBuffer.append(Character.forDigit((bArr[i10] >>> 4) & 15, 16));
            stringBuffer.append(Character.forDigit(bArr[i10] & Ascii.SI, 16));
            stringBuffer.append(':');
        }
        stringBuffer.setLength(stringBuffer.length() - 1);
        return stringBuffer.toString();
    }

    @Override // HTTPClient.t
    public void a(byte[] bArr, long j10) {
        try {
            String a10 = this.f80a.a(HttpHeaders.CONTENT_MD5);
            if (a10 == null) {
                a10 = this.f80a.b(HttpHeaders.CONTENT_MD5);
            }
            if (a10 == null) {
                return;
            }
            byte[] b10 = j.b(a10.trim().getBytes("8859_1"));
            for (int i10 = 0; i10 < bArr.length; i10++) {
                if (bArr[i10] != b10[i10]) {
                    throw new IOException("MD5-Digest mismatch: expected " + b(b10) + " but calculated " + b(bArr));
                }
            }
            b0.c(32, "CMD5M: hash successfully verified");
        } catch (IOException unused) {
        }
    }
}
