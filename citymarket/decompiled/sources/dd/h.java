package dd;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: classes3.dex */
public class h extends g {

    /* renamed from: l, reason: collision with root package name */
    private static a f26457l;

    /* renamed from: m, reason: collision with root package name */
    private static a[] f26458m;

    /* renamed from: b, reason: collision with root package name */
    private final byte[] f26459b;

    /* renamed from: c, reason: collision with root package name */
    private final k f26460c;

    /* renamed from: d, reason: collision with root package name */
    private final e f26461d;

    /* renamed from: e, reason: collision with root package name */
    private final int f26462e;

    /* renamed from: f, reason: collision with root package name */
    private final byte[] f26463f;

    /* renamed from: g, reason: collision with root package name */
    private int f26464g;

    /* renamed from: h, reason: collision with root package name */
    private i f26465h;

    /* renamed from: i, reason: collision with root package name */
    private int f26466i;

    /* renamed from: j, reason: collision with root package name */
    private Map f26467j;

    /* renamed from: k, reason: collision with root package name */
    private uc.a f26468k;

    private static class a {

        /* renamed from: a, reason: collision with root package name */
        private final int f26469a;

        a(int i10) {
            this.f26469a = i10;
        }

        public boolean equals(Object obj) {
            return (obj instanceof a) && ((a) obj).f26469a == this.f26469a;
        }

        public int hashCode() {
            return this.f26469a;
        }
    }

    static {
        a aVar = new a(1);
        f26457l = aVar;
        a[] aVarArr = new a[129];
        f26458m = aVarArr;
        aVarArr[1] = aVar;
        int i10 = 2;
        while (true) {
            a[] aVarArr2 = f26458m;
            if (i10 >= aVarArr2.length) {
                return;
            }
            aVarArr2[i10] = new a(i10);
            i10++;
        }
    }

    public h(k kVar, e eVar, int i10, byte[] bArr, int i11, byte[] bArr2) {
        super(true);
        this.f26460c = kVar;
        this.f26461d = eVar;
        this.f26464g = i10;
        this.f26459b = xd.a.d(bArr);
        this.f26462e = i11;
        this.f26463f = xd.a.d(bArr2);
        this.f26466i = 1 << (kVar.c() + 1);
        this.f26467j = new WeakHashMap();
        this.f26468k = b.a(kVar.b());
    }

    private byte[] a(int i10) {
        int c10 = 1 << j().c();
        if (i10 >= c10) {
            m.a(d(), this.f26468k);
            m.c(i10, this.f26468k);
            m.b((short) -32126, this.f26468k);
            m.a(l.a(h(), d(), i10 - c10, g()), this.f26468k);
            byte[] bArr = new byte[this.f26468k.e()];
            this.f26468k.a(bArr, 0);
            return bArr;
        }
        int i11 = i10 * 2;
        byte[] b10 = b(i11);
        byte[] b11 = b(i11 + 1);
        m.a(d(), this.f26468k);
        m.c(i10, this.f26468k);
        m.b((short) -31869, this.f26468k);
        m.a(b10, this.f26468k);
        m.a(b11, this.f26468k);
        byte[] bArr2 = new byte[this.f26468k.e()];
        this.f26468k.a(bArr2, 0);
        return bArr2;
    }

    private byte[] c(a aVar) {
        synchronized (this.f26467j) {
            try {
                byte[] bArr = (byte[]) this.f26467j.get(aVar);
                if (bArr != null) {
                    return bArr;
                }
                byte[] a10 = a(aVar.f26469a);
                this.f26467j.put(aVar, a10);
                return a10;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static h e(Object obj) {
        DataInputStream dataInputStream;
        if (obj instanceof h) {
            return (h) obj;
        }
        if (!(obj instanceof DataInputStream)) {
            if (!(obj instanceof byte[])) {
                if (obj instanceof InputStream) {
                    return e(zd.a.b((InputStream) obj));
                }
                throw new IllegalArgumentException("cannot parse " + obj);
            }
            DataInputStream dataInputStream2 = null;
            try {
                dataInputStream = new DataInputStream(new ByteArrayInputStream((byte[]) obj));
            } catch (Throwable th) {
                th = th;
            }
            try {
                h e10 = e(dataInputStream);
                dataInputStream.close();
                return e10;
            } catch (Throwable th2) {
                th = th2;
                dataInputStream2 = dataInputStream;
                if (dataInputStream2 != null) {
                    dataInputStream2.close();
                }
                throw th;
            }
        }
        DataInputStream dataInputStream3 = (DataInputStream) obj;
        if (dataInputStream3.readInt() != 0) {
            throw new IllegalStateException("expected version 0 lms private key");
        }
        k e11 = k.e(dataInputStream3.readInt());
        e e12 = e.e(dataInputStream3.readInt());
        byte[] bArr = new byte[16];
        dataInputStream3.readFully(bArr);
        int readInt = dataInputStream3.readInt();
        int readInt2 = dataInputStream3.readInt();
        int readInt3 = dataInputStream3.readInt();
        if (readInt3 < 0) {
            throw new IllegalStateException("secret length less than zero");
        }
        if (readInt3 <= dataInputStream3.available()) {
            byte[] bArr2 = new byte[readInt3];
            dataInputStream3.readFully(bArr2);
            return new h(e11, e12, readInt, bArr, readInt2, bArr2);
        }
        throw new IOException("secret length exceeded " + dataInputStream3.available());
    }

    public static h f(byte[] bArr, byte[] bArr2) {
        h e10 = e(bArr);
        e10.f26465h = i.a(bArr2);
        return e10;
    }

    byte[] b(int i10) {
        if (i10 >= this.f26466i) {
            return a(i10);
        }
        a[] aVarArr = f26458m;
        return c(i10 < aVarArr.length ? aVarArr[i10] : new a(i10));
    }

    public byte[] d() {
        return xd.a.d(this.f26459b);
    }

    public boolean equals(Object obj) {
        i iVar;
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        h hVar = (h) obj;
        if (this.f26464g != hVar.f26464g || this.f26462e != hVar.f26462e || !xd.a.a(this.f26459b, hVar.f26459b)) {
            return false;
        }
        k kVar = this.f26460c;
        if (kVar == null ? hVar.f26460c != null : !kVar.equals(hVar.f26460c)) {
            return false;
        }
        e eVar = this.f26461d;
        if (eVar == null ? hVar.f26461d != null : !eVar.equals(hVar.f26461d)) {
            return false;
        }
        if (!xd.a.a(this.f26463f, hVar.f26463f)) {
            return false;
        }
        i iVar2 = this.f26465h;
        if (iVar2 == null || (iVar = hVar.f26465h) == null) {
            return true;
        }
        return iVar2.equals(iVar);
    }

    public byte[] g() {
        return xd.a.d(this.f26463f);
    }

    @Override // dd.g, xd.c
    public byte[] getEncoded() {
        return dd.a.f().i(0).i(this.f26460c.f()).i(this.f26461d.f()).d(this.f26459b).i(this.f26464g).i(this.f26462e).i(this.f26463f.length).d(this.f26463f).b();
    }

    public e h() {
        return this.f26461d;
    }

    public int hashCode() {
        int j10 = ((this.f26464g * 31) + xd.a.j(this.f26459b)) * 31;
        k kVar = this.f26460c;
        int hashCode = (j10 + (kVar != null ? kVar.hashCode() : 0)) * 31;
        e eVar = this.f26461d;
        int hashCode2 = (((((hashCode + (eVar != null ? eVar.hashCode() : 0)) * 31) + this.f26462e) * 31) + xd.a.j(this.f26463f)) * 31;
        i iVar = this.f26465h;
        return hashCode2 + (iVar != null ? iVar.hashCode() : 0);
    }

    public i i() {
        i iVar;
        synchronized (this) {
            try {
                if (this.f26465h == null) {
                    this.f26465h = new i(this.f26460c, this.f26461d, c(f26457l), this.f26459b);
                }
                iVar = this.f26465h;
            } catch (Throwable th) {
                throw th;
            }
        }
        return iVar;
    }

    public k j() {
        return this.f26460c;
    }
}
