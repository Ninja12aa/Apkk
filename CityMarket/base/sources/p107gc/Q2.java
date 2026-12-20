package p107gc;

/* JADX INFO: loaded from: classes3.dex */
public class Q2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27947a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f27948b = 0;

    public Q2(String str) {
        this.f27947a = str;
    }

    public final String a() {
        int i10 = this.f27948b;
        if (i10 == -1) {
            return null;
        }
        String str = this.f27947a;
        int iIndexOf = str.indexOf(46, i10);
        if (iIndexOf == -1) {
            String strSubstring = str.substring(this.f27948b);
            this.f27948b = -1;
            return strSubstring;
        }
        String strSubstring2 = str.substring(this.f27948b, iIndexOf);
        this.f27948b = iIndexOf + 1;
        return strSubstring2;
    }
}
