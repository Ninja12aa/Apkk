package dd;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.InputStream;
import java.util.Arrays;

/* loaded from: classes3.dex */
class j implements xd.c {

    /* renamed from: a, reason: collision with root package name */
    private final int f26474a;

    /* renamed from: b, reason: collision with root package name */
    private final f f26475b;

    /* renamed from: c, reason: collision with root package name */
    private final k f26476c;

    /* renamed from: d, reason: collision with root package name */
    private final byte[][] f26477d;

    public j(int i10, f fVar, k kVar, byte[][] bArr) {
        this.f26474a = i10;
        this.f26475b = fVar;
        this.f26476c = kVar;
        this.f26477d = bArr;
    }

    public static j a(Object obj) {
        if (obj instanceof j) {
            return (j) obj;
        }
        if (obj instanceof DataInputStream) {
            DataInputStream dataInputStream = (DataInputStream) obj;
            int readInt = dataInputStream.readInt();
            f a10 = f.a(obj);
            k e10 = k.e(dataInputStream.readInt());
            int c10 = e10.c();
            byte[][] bArr = new byte[c10][];
            for (int i10 = 0; i10 < c10; i10++) {
                byte[] bArr2 = new byte[e10.d()];
                bArr[i10] = bArr2;
                dataInputStream.readFully(bArr2);
            }
            return new j(readInt, a10, e10, bArr);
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
                j a11 = a(dataInputStream3);
                dataInputStream3.close();
                return a11;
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
        j jVar = (j) obj;
        if (this.f26474a != jVar.f26474a) {
            return false;
        }
        f fVar = this.f26475b;
        if (fVar == null ? jVar.f26475b != null : !fVar.equals(jVar.f26475b)) {
            return false;
        }
        k kVar = this.f26476c;
        if (kVar == null ? jVar.f26476c == null : kVar.equals(jVar.f26476c)) {
            return Arrays.deepEquals(this.f26477d, jVar.f26477d);
        }
        return false;
    }

    @Override // xd.c
    public byte[] getEncoded() {
        return a.f().i(this.f26474a).d(this.f26475b.getEncoded()).i(this.f26476c.f()).e(this.f26477d).b();
    }

    public int hashCode() {
        int i10 = this.f26474a * 31;
        f fVar = this.f26475b;
        int hashCode = (i10 + (fVar != null ? fVar.hashCode() : 0)) * 31;
        k kVar = this.f26476c;
        return ((hashCode + (kVar != null ? kVar.hashCode() : 0)) * 31) + Arrays.deepHashCode(this.f26477d);
    }
}
