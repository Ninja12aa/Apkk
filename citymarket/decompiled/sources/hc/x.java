package hc;

/* loaded from: classes3.dex */
public class x extends ic.j {
    public x() {
        this(32);
    }

    @Override // ic.j
    public void a() {
        this.f29473b = 0;
        this.f29474c = 0;
    }

    public void f(char c10) {
        int i10 = this.f29474c;
        int i11 = i10 + 1;
        char[] cArr = this.f29472a;
        if (i11 > cArr.length) {
            int length = cArr.length * 2;
            if (length < cArr.length + 32) {
                length = cArr.length + 32;
            }
            char[] cArr2 = new char[length];
            System.arraycopy(cArr, 0, cArr2, 0, i10);
            this.f29472a = cArr2;
        }
        char[] cArr3 = this.f29472a;
        int i12 = this.f29474c;
        cArr3[i12] = c10;
        this.f29474c = i12 + 1;
    }

    public void g(ic.j jVar) {
        i(jVar.f29472a, jVar.f29473b, jVar.f29474c);
    }

    public void h(String str) {
        int length = str.length();
        int i10 = this.f29474c;
        int i11 = i10 + length;
        char[] cArr = this.f29472a;
        if (i11 > cArr.length) {
            int length2 = cArr.length * 2;
            if (length2 < i10 + length + 32) {
                length2 = cArr.length + length + 32;
            }
            char[] cArr2 = new char[length2];
            System.arraycopy(cArr, 0, cArr2, 0, i10);
            this.f29472a = cArr2;
        }
        str.getChars(0, length, this.f29472a, this.f29474c);
        this.f29474c += length;
    }

    public void i(char[] cArr, int i10, int i11) {
        int i12 = this.f29474c;
        int i13 = i12 + i11;
        char[] cArr2 = this.f29472a;
        if (i13 > cArr2.length) {
            int length = cArr2.length * 2;
            if (length < i12 + i11 + 32) {
                length = cArr2.length + i11 + 32;
            }
            char[] cArr3 = new char[length];
            System.arraycopy(cArr2, 0, cArr3, 0, i12);
            this.f29472a = cArr3;
        }
        System.arraycopy(cArr, i10, this.f29472a, this.f29474c, i11);
        this.f29474c += i11;
    }

    public x(int i10) {
        this.f29472a = new char[i10];
    }

    public x(String str) {
        this(str.length());
        h(str);
    }
}
