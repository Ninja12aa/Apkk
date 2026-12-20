package p107gc;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes3.dex */
public class S3 implements V4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2825v f27969a;

    public S3(C2825v c2825v) {
        this.f27969a = c2825v;
    }

    @Override // p107gc.InterfaceC2802r0
    public final o5 a() throws IOException {
        InputStream inputStreamB = b();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[4096];
        while (true) {
            int i10 = inputStreamB.read(bArr, 0, 4096);
            if (i10 < 0) {
                return new K3(byteArrayOutputStream.toByteArray());
            }
            byteArrayOutputStream.write(bArr, 0, i10);
        }
    }

    @Override // p107gc.V4
    public final InputStream b() {
        return new C2822u2(this.f27969a);
    }

    @Override // p107gc.InterfaceC2823u3
    public final o5 c() {
        try {
            return a();
        } catch (IOException e10) {
            throw new h5("IOException converting stream to byte array: " + e10.getMessage(), e10);
        }
    }
}
