package ic;

/* loaded from: classes3.dex */
public class j {

    /* renamed from: a, reason: collision with root package name */
    public char[] f29472a;

    /* renamed from: b, reason: collision with root package name */
    public int f29473b;

    /* renamed from: c, reason: collision with root package name */
    public int f29474c;

    public j() {
    }

    public j(char[] cArr, int i10, int i11) {
        e(cArr, i10, i11);
    }

    public void a() {
        this.f29472a = null;
        this.f29473b = 0;
        this.f29474c = -1;
    }

    public boolean b(String str) {
        if (str == null || this.f29474c != str.length()) {
            return false;
        }
        for (int i10 = 0; i10 < this.f29474c; i10++) {
            if (this.f29472a[this.f29473b + i10] != str.charAt(i10)) {
                return false;
            }
        }
        return true;
    }

    public boolean c(char[] cArr, int i10, int i11) {
        if (cArr == null || this.f29474c != i11) {
            return false;
        }
        for (int i12 = 0; i12 < i11; i12++) {
            if (this.f29472a[this.f29473b + i12] != cArr[i10 + i12]) {
                return false;
            }
        }
        return true;
    }

    public void d(j jVar) {
        e(jVar.f29472a, jVar.f29473b, jVar.f29474c);
    }

    public void e(char[] cArr, int i10, int i11) {
        this.f29472a = cArr;
        this.f29473b = i10;
        this.f29474c = i11;
    }

    public String toString() {
        int i10 = this.f29474c;
        return i10 > 0 ? new String(this.f29472a, this.f29473b, i10) : "";
    }
}
