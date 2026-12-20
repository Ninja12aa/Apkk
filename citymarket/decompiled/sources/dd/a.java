package dd;

import java.io.ByteArrayOutputStream;

/* loaded from: classes3.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private final ByteArrayOutputStream f26431a = new ByteArrayOutputStream();

    private a() {
    }

    public static a f() {
        return new a();
    }

    public a a(boolean z10) {
        this.f26431a.write(z10 ? 1 : 0);
        return this;
    }

    public byte[] b() {
        return this.f26431a.toByteArray();
    }

    public a c(xd.c cVar) {
        try {
            this.f26431a.write(cVar.getEncoded());
            return this;
        } catch (Exception e10) {
            throw new RuntimeException(e10.getMessage(), e10);
        }
    }

    public a d(byte[] bArr) {
        try {
            this.f26431a.write(bArr);
            return this;
        } catch (Exception e10) {
            throw new RuntimeException(e10.getMessage(), e10);
        }
    }

    public a e(byte[][] bArr) {
        try {
            for (byte[] bArr2 : bArr) {
                this.f26431a.write(bArr2);
            }
            return this;
        } catch (Exception e10) {
            throw new RuntimeException(e10.getMessage(), e10);
        }
    }

    public a g(int i10, int i11) {
        while (this.f26431a.size() < i11) {
            this.f26431a.write(i10);
        }
        return this;
    }

    public a h(int i10) {
        int i11 = i10 & 65535;
        this.f26431a.write((byte) (i11 >>> 8));
        this.f26431a.write((byte) i11);
        return this;
    }

    public a i(int i10) {
        this.f26431a.write((byte) (i10 >>> 24));
        this.f26431a.write((byte) (i10 >>> 16));
        this.f26431a.write((byte) (i10 >>> 8));
        this.f26431a.write((byte) i10);
        return this;
    }

    public a j(long j10) {
        i((int) (j10 >>> 32));
        i((int) j10);
        return this;
    }
}
