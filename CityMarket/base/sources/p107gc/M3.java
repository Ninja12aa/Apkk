package p107gc;

import okhttp3.internal.ws.RealWebSocket;

/* JADX INFO: loaded from: classes3.dex */
public class M3 extends AbstractC2790p {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final byte[] f27875f = {105, 0, 114, 34, 100, -55, 4, 35, -115, 58, -37, -106, 70, -23, 42, -60, 24, -2, -84, -108, 0, -19, 7, 18, -64, -122, -36, -62, -17, 76, -87, 43};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final V0 f27876b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C2801q4 f27877c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f27878d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f27879e;

    public M3(H h10) {
        super(h10);
        this.f27878d = 0L;
        this.f27876b = new V0(h10, h10.c() * 8);
    }

    @Override // p107gc.H
    public final int a(int i10, int i11, byte[] bArr, byte[] bArr2) {
        V0 v10 = this.f27876b;
        d(bArr, i10, v10.f28036f, bArr2, i11);
        return v10.f28036f;
    }

    @Override // p107gc.H
    public final String a() {
        String strA = this.f27876b.a();
        return strA.substring(0, strA.indexOf(47)) + "/G" + strA.substring(strA.indexOf(47) + 1);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p107gc.AbstractC2790p
    public final byte b(byte b10) {
        long j10 = this.f27878d;
        V0 v10 = this.f27876b;
        if (j10 > 0 && j10 % RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE == 0) {
            H h10 = v10.f28367a;
            h10.c(false, this.f27877c);
            byte[] bArr = new byte[32];
            byte[] bArr2 = f27875f;
            h10.a(0, 0, bArr2, bArr);
            h10.a(8, 8, bArr2, bArr);
            h10.a(16, 16, bArr2, bArr);
            h10.a(24, 24, bArr2, bArr);
            C2801q4 c2801q4 = new C2801q4(bArr);
            this.f27877c = c2801q4;
            h10.c(true, c2801q4);
            byte[] bArrD = C2761k0.d(v10.f28033c);
            h10.a(0, 0, bArrD, bArrD);
            v10.c(this.f27879e, new C2819u(this.f27877c, bArrD));
        }
        this.f27878d++;
        return v10.b(b10);
    }

    @Override // p107gc.H
    public final void b() {
        this.f27878d = 0L;
        this.f27876b.b();
    }

    @Override // p107gc.H
    public final int c() {
        return this.f27876b.f28036f;
    }

    @Override // p107gc.H
    public final void c(boolean z10, InterfaceC2815t1 interfaceC2815t1) {
        this.f27878d = 0L;
        this.f27876b.c(z10, interfaceC2815t1);
        this.f27879e = z10;
        if (interfaceC2815t1 instanceof C2819u) {
            interfaceC2815t1 = ((C2819u) interfaceC2815t1).f28431b;
        }
        if (interfaceC2815t1 instanceof C2843y) {
            interfaceC2815t1 = ((C2843y) interfaceC2815t1).f28515b;
        }
        if (interfaceC2815t1 instanceof F) {
            interfaceC2815t1 = ((F) interfaceC2815t1).f27695a;
        }
        this.f27877c = (C2801q4) interfaceC2815t1;
    }
}
