package nc;

import com.google.android.gms.common.api.Api;
import com.medallia.digital.mobilesdk.j3;
import java.io.ByteArrayInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;

/* loaded from: classes3.dex */
abstract class b2 {

    /* renamed from: a, reason: collision with root package name */
    private static final long f31960a = Runtime.getRuntime().maxMemory();

    static int a(int i10) {
        int i11 = 1;
        if (i10 > 127) {
            int i12 = 1;
            while (true) {
                i10 >>>= 8;
                if (i10 == 0) {
                    break;
                }
                i12++;
            }
            for (int i13 = (i12 - 1) * 8; i13 >= 0; i13 -= 8) {
                i11++;
            }
        }
        return i11;
    }

    static int b(int i10) {
        if (i10 < 31) {
            return 1;
        }
        if (i10 < 128) {
            return 2;
        }
        byte[] bArr = new byte[5];
        int i11 = 4;
        bArr[4] = (byte) (i10 & j3.f23712d);
        do {
            i10 >>= 7;
            i11--;
            bArr[i11] = (byte) ((i10 & j3.f23712d) | 128);
        } while (i10 > 127);
        return 6 - i11;
    }

    static int c(InputStream inputStream) {
        if (inputStream instanceof z1) {
            return ((z1) inputStream).a();
        }
        if (inputStream instanceof j) {
            return ((j) inputStream).e();
        }
        if (inputStream instanceof ByteArrayInputStream) {
            return ((ByteArrayInputStream) inputStream).available();
        }
        if (inputStream instanceof FileInputStream) {
            try {
                FileChannel channel = ((FileInputStream) inputStream).getChannel();
                long size = channel != null ? channel.size() : 2147483647L;
                if (size < 2147483647L) {
                    return (int) size;
                }
            } catch (IOException unused) {
            }
        }
        long j10 = f31960a;
        return j10 > 2147483647L ? Api.BaseClientBuilder.API_PRIORITY_OTHER : (int) j10;
    }
}
