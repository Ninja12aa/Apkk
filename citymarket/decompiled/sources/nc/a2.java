package nc;

/* loaded from: classes3.dex */
public class a2 {

    /* renamed from: a, reason: collision with root package name */
    private String f31952a;

    /* renamed from: b, reason: collision with root package name */
    private int f31953b = 0;

    public a2(String str) {
        this.f31952a = str;
    }

    public boolean a() {
        return this.f31953b != -1;
    }

    public String b() {
        int i10 = this.f31953b;
        if (i10 == -1) {
            return null;
        }
        int indexOf = this.f31952a.indexOf(46, i10);
        if (indexOf == -1) {
            String substring = this.f31952a.substring(this.f31953b);
            this.f31953b = -1;
            return substring;
        }
        String substring2 = this.f31952a.substring(this.f31953b, indexOf);
        this.f31953b = indexOf + 1;
        return substring2;
    }
}
