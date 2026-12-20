package p107gc;

/* JADX INFO: loaded from: classes3.dex */
public class E2 extends B4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f27688b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f27689c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f27690d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f27691e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[] f27692f;

    public E2(int i10, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        this.f27687a = i10;
        this.f27688b = C2761k0.d(bArr);
        this.f27689c = C2761k0.d(bArr2);
        this.f27690d = C2761k0.d(bArr3);
        this.f27691e = C2761k0.d(bArr4);
        this.f27692f = C2761k0.d(bArr5);
    }

    @Override // p107gc.InterfaceC2823u3
    public final o5 c() {
        B3 b10 = new B3();
        b10.b(new C2777m4(0L));
        B3 b11 = new B3();
        b11.b(new C2777m4(this.f27687a));
        b11.b(new R4(this.f27688b));
        b11.b(new R4(this.f27689c));
        b11.b(new R4(this.f27690d));
        b11.b(new R4(this.f27691e));
        b10.b(new C2706b(b11));
        b10.b(new C(true, 0, new R4(this.f27692f)));
        return new C2706b(b10);
    }
}
