package p107gc;

import java.util.Hashtable;

/* JADX INFO: renamed from: gc.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2837x {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Hashtable f28490h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC2821u1 f28491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f28492b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f28493c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public O1 f28494d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public O1 f28495e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[] f28496f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final byte[] f28497g;

    static {
        Hashtable hashtable = new Hashtable();
        f28490h = hashtable;
        hashtable.put("GOST3411", 32);
        hashtable.put("MD2", 16);
        hashtable.put("MD4", 64);
        hashtable.put("MD5", 64);
        hashtable.put("RIPEMD128", 64);
        hashtable.put("RIPEMD160", 64);
        hashtable.put("SHA-1", 64);
        hashtable.put("SHA-224", 64);
        hashtable.put("SHA-256", 64);
        hashtable.put("SHA-384", 128);
        hashtable.put("SHA-512", 128);
        hashtable.put("Tiger", 64);
        hashtable.put("Whirlpool", 64);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C2837x(InterfaceC2821u1 interfaceC2821u1) {
        int iIntValue;
        if (interfaceC2821u1 instanceof E3) {
            iIntValue = ((E3) interfaceC2821u1).e();
        } else {
            Integer num = (Integer) f28490h.get(interfaceC2821u1.a());
            if (num == null) {
                throw new IllegalArgumentException("unknown digest passed: " + interfaceC2821u1.a());
            }
            iIntValue = num.intValue();
        }
        this(interfaceC2821u1, iIntValue);
    }

    private C2837x(InterfaceC2821u1 interfaceC2821u1, int i10) {
        this.f28491a = interfaceC2821u1;
        int iD = interfaceC2821u1.d();
        this.f28492b = iD;
        this.f28493c = i10;
        this.f28496f = new byte[i10];
        this.f28497g = new byte[i10 + iD];
    }

    public final int a(byte[] bArr) {
        InterfaceC2821u1 interfaceC2821u1 = this.f28491a;
        byte[] bArr2 = this.f28497g;
        int i10 = this.f28493c;
        interfaceC2821u1.a(i10, bArr2);
        O1 o10 = this.f28495e;
        if (o10 != null) {
            ((O1) interfaceC2821u1).e(o10);
            interfaceC2821u1.b(i10, interfaceC2821u1.d(), bArr2);
        } else {
            interfaceC2821u1.b(0, bArr2.length, bArr2);
        }
        int iA = interfaceC2821u1.a(0, bArr);
        while (i10 < bArr2.length) {
            bArr2[i10] = 0;
            i10++;
        }
        O1 o11 = this.f28494d;
        if (o11 != null) {
            ((O1) interfaceC2821u1).e(o11);
        } else {
            byte[] bArr3 = this.f28496f;
            interfaceC2821u1.b(0, bArr3.length, bArr3);
        }
        return iA;
    }
}
