package be;

/* loaded from: classes3.dex */
class m3 {

    /* renamed from: a, reason: collision with root package name */
    protected String f5573a;

    /* renamed from: b, reason: collision with root package name */
    protected char[] f5574b;

    /* renamed from: c, reason: collision with root package name */
    protected int f5575c;

    public m3() {
        this(16);
    }

    public void a(char c10) {
        f(this.f5575c + 1);
        char[] cArr = this.f5574b;
        int i10 = this.f5575c;
        this.f5575c = i10 + 1;
        cArr[i10] = c10;
    }

    public void b(m3 m3Var) {
        d(m3Var.f5574b, 0, m3Var.f5575c);
    }

    public void c(String str) {
        f(this.f5575c + str.length());
        str.getChars(0, str.length(), this.f5574b, this.f5575c);
        this.f5575c += str.length();
    }

    public void d(char[] cArr, int i10, int i11) {
        f(this.f5575c + i11);
        System.arraycopy(cArr, i10, this.f5574b, this.f5575c, i11);
        this.f5575c += i11;
    }

    public void e() {
        this.f5573a = null;
        this.f5575c = 0;
    }

    protected void f(int i10) {
        char[] cArr = this.f5574b;
        if (cArr.length < i10) {
            char[] cArr2 = new char[Math.max(i10, cArr.length * 2)];
            System.arraycopy(this.f5574b, 0, cArr2, 0, this.f5575c);
            this.f5574b = cArr2;
        }
    }

    public int g() {
        return this.f5575c;
    }

    public String toString() {
        return new String(this.f5574b, 0, this.f5575c);
    }

    public m3(int i10) {
        this.f5574b = new char[i10];
    }
}
