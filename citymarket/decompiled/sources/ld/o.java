package ld;

/* loaded from: classes3.dex */
public abstract class o {

    /* renamed from: a, reason: collision with root package name */
    private final int f30652a;

    /* renamed from: b, reason: collision with root package name */
    private final long f30653b;

    /* renamed from: c, reason: collision with root package name */
    private final int f30654c;

    /* renamed from: d, reason: collision with root package name */
    private final int f30655d;

    protected static abstract class a {

        /* renamed from: a, reason: collision with root package name */
        private final int f30656a;

        /* renamed from: b, reason: collision with root package name */
        private int f30657b = 0;

        /* renamed from: c, reason: collision with root package name */
        private long f30658c = 0;

        /* renamed from: d, reason: collision with root package name */
        private int f30659d = 0;

        protected a(int i10) {
            this.f30656a = i10;
        }

        protected abstract a e();

        protected a f(int i10) {
            this.f30659d = i10;
            return e();
        }

        protected a g(int i10) {
            this.f30657b = i10;
            return e();
        }

        protected a h(long j10) {
            this.f30658c = j10;
            return e();
        }
    }

    protected o(a aVar) {
        this.f30652a = aVar.f30657b;
        this.f30653b = aVar.f30658c;
        this.f30654c = aVar.f30656a;
        this.f30655d = aVar.f30659d;
    }

    public final int a() {
        return this.f30655d;
    }

    protected final int b() {
        return this.f30652a;
    }

    protected final long c() {
        return this.f30653b;
    }

    protected byte[] d() {
        byte[] bArr = new byte[32];
        xd.e.c(this.f30652a, bArr, 0);
        xd.e.h(this.f30653b, bArr, 4);
        xd.e.c(this.f30654c, bArr, 12);
        xd.e.c(this.f30655d, bArr, 28);
        return bArr;
    }
}
