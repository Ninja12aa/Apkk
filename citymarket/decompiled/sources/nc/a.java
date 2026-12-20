package nc;

/* loaded from: classes3.dex */
public abstract class a extends s {

    /* renamed from: a, reason: collision with root package name */
    protected final boolean f31948a;

    /* renamed from: b, reason: collision with root package name */
    protected final int f31949b;

    /* renamed from: c, reason: collision with root package name */
    protected final byte[] f31950c;

    a(boolean z10, int i10, byte[] bArr) {
        this.f31948a = z10;
        this.f31949b = i10;
        this.f31950c = xd.a.d(bArr);
    }

    public int C() {
        return this.f31949b;
    }

    @Override // nc.s, nc.m
    public int hashCode() {
        boolean z10 = this.f31948a;
        return ((z10 ? 1 : 0) ^ this.f31949b) ^ xd.a.j(this.f31950c);
    }

    public String toString() {
        String str;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("[");
        if (z()) {
            stringBuffer.append("CONSTRUCTED ");
        }
        stringBuffer.append("APPLICATION ");
        stringBuffer.append(Integer.toString(C()));
        stringBuffer.append("]");
        if (this.f31950c != null) {
            stringBuffer.append(" #");
            str = yd.c.d(this.f31950c);
        } else {
            str = " #null";
        }
        stringBuffer.append(str);
        stringBuffer.append(" ");
        return stringBuffer.toString();
    }

    @Override // nc.s
    boolean u(s sVar) {
        if (!(sVar instanceof a)) {
            return false;
        }
        a aVar = (a) sVar;
        return this.f31948a == aVar.f31948a && this.f31949b == aVar.f31949b && xd.a.a(this.f31950c, aVar.f31950c);
    }

    @Override // nc.s
    int w() {
        return b2.b(this.f31949b) + b2.a(this.f31950c.length) + this.f31950c.length;
    }

    @Override // nc.s
    public boolean z() {
        return this.f31948a;
    }
}
