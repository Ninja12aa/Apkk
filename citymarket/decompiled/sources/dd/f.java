package dd;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.InputStream;
import java.util.Arrays;

/* loaded from: classes3.dex */
class f implements xd.c {

    /* renamed from: a, reason: collision with root package name */
    private final e f26454a;

    /* renamed from: b, reason: collision with root package name */
    private final byte[] f26455b;

    /* renamed from: c, reason: collision with root package name */
    private final byte[] f26456c;

    public f(e eVar, byte[] bArr, byte[] bArr2) {
        this.f26454a = eVar;
        this.f26455b = bArr;
        this.f26456c = bArr2;
    }

    public static f a(Object obj) {
        if (obj instanceof f) {
            return (f) obj;
        }
        if (obj instanceof DataInputStream) {
            DataInputStream dataInputStream = (DataInputStream) obj;
            e e10 = e.e(dataInputStream.readInt());
            byte[] bArr = new byte[e10.c()];
            dataInputStream.readFully(bArr);
            byte[] bArr2 = new byte[e10.d() * e10.c()];
            dataInputStream.readFully(bArr2);
            return new f(e10, bArr, bArr2);
        }
        if (!(obj instanceof byte[])) {
            if (obj instanceof InputStream) {
                return a(zd.a.b((InputStream) obj));
            }
            throw new IllegalArgumentException("cannot parse " + obj);
        }
        DataInputStream dataInputStream2 = null;
        try {
            DataInputStream dataInputStream3 = new DataInputStream(new ByteArrayInputStream((byte[]) obj));
            try {
                f a10 = a(dataInputStream3);
                dataInputStream3.close();
                return a10;
            } catch (Throwable th) {
                th = th;
                dataInputStream2 = dataInputStream3;
                if (dataInputStream2 != null) {
                    dataInputStream2.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        f fVar = (f) obj;
        e eVar = this.f26454a;
        if (eVar == null ? fVar.f26454a != null : !eVar.equals(fVar.f26454a)) {
            return false;
        }
        if (Arrays.equals(this.f26455b, fVar.f26455b)) {
            return Arrays.equals(this.f26456c, fVar.f26456c);
        }
        return false;
    }

    @Override // xd.c
    public byte[] getEncoded() {
        return a.f().i(this.f26454a.f()).d(this.f26455b).d(this.f26456c).b();
    }

    public int hashCode() {
        e eVar = this.f26454a;
        return ((((eVar != null ? eVar.hashCode() : 0) * 31) + Arrays.hashCode(this.f26455b)) * 31) + Arrays.hashCode(this.f26456c);
    }
}
