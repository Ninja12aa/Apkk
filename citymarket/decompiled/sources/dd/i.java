package dd;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.InputStream;

/* loaded from: classes3.dex */
public class i extends g {

    /* renamed from: b, reason: collision with root package name */
    private final k f26470b;

    /* renamed from: c, reason: collision with root package name */
    private final e f26471c;

    /* renamed from: d, reason: collision with root package name */
    private final byte[] f26472d;

    /* renamed from: e, reason: collision with root package name */
    private final byte[] f26473e;

    public i(k kVar, e eVar, byte[] bArr, byte[] bArr2) {
        super(false);
        this.f26470b = kVar;
        this.f26471c = eVar;
        this.f26472d = xd.a.d(bArr2);
        this.f26473e = xd.a.d(bArr);
    }

    public static i a(Object obj) {
        if (obj instanceof i) {
            return (i) obj;
        }
        if (obj instanceof DataInputStream) {
            DataInputStream dataInputStream = (DataInputStream) obj;
            k e10 = k.e(dataInputStream.readInt());
            e e11 = e.e(dataInputStream.readInt());
            byte[] bArr = new byte[16];
            dataInputStream.readFully(bArr);
            byte[] bArr2 = new byte[e10.d()];
            dataInputStream.readFully(bArr2);
            return new i(e10, e11, bArr2, bArr);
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
                i a10 = a(dataInputStream3);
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

    byte[] b() {
        return a.f().i(this.f26470b.f()).i(this.f26471c.f()).d(this.f26472d).d(this.f26473e).b();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        i iVar = (i) obj;
        if (this.f26470b.equals(iVar.f26470b) && this.f26471c.equals(iVar.f26471c) && xd.a.a(this.f26472d, iVar.f26472d)) {
            return xd.a.a(this.f26473e, iVar.f26473e);
        }
        return false;
    }

    @Override // dd.g, xd.c
    public byte[] getEncoded() {
        return b();
    }

    public int hashCode() {
        return (((((this.f26470b.hashCode() * 31) + this.f26471c.hashCode()) * 31) + xd.a.j(this.f26472d)) * 31) + xd.a.j(this.f26473e);
    }
}
