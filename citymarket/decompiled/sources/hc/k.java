package hc;

import java.util.Enumeration;
import java.util.NoSuchElementException;
import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes3.dex */
public class k implements ic.b {

    /* renamed from: d, reason: collision with root package name */
    protected int f28770d;

    /* renamed from: f, reason: collision with root package name */
    protected int f28772f;

    /* renamed from: c, reason: collision with root package name */
    protected String[] f28769c = new String[32];

    /* renamed from: e, reason: collision with root package name */
    protected int[] f28771e = new int[8];

    /* renamed from: g, reason: collision with root package name */
    protected String[] f28773g = new String[16];

    protected final class a implements Enumeration {

        /* renamed from: a, reason: collision with root package name */
        private String[] f28774a;

        /* renamed from: b, reason: collision with root package name */
        private int f28775b = 0;

        /* renamed from: c, reason: collision with root package name */
        private int f28776c;

        public a(String[] strArr, int i10) {
            this.f28774a = strArr;
            this.f28776c = i10;
        }

        @Override // java.util.Enumeration
        public boolean hasMoreElements() {
            return this.f28775b < this.f28776c;
        }

        @Override // java.util.Enumeration
        public Object nextElement() {
            int i10 = this.f28775b;
            if (i10 >= this.f28776c) {
                throw new NoSuchElementException("Illegal access to Namespace prefixes enumeration.");
            }
            String[] strArr = k.this.f28773g;
            this.f28775b = i10 + 1;
            return strArr[i10];
        }

        public String toString() {
            StringBuffer stringBuffer = new StringBuffer();
            for (int i10 = 0; i10 < this.f28776c; i10++) {
                stringBuffer.append(this.f28774a[i10]);
                stringBuffer.append(PolyshapeWriter.KEY_SEPERATOR);
            }
            return stringBuffer.toString();
        }
    }

    @Override // ic.b
    public int a() {
        return (this.f28770d - this.f28771e[this.f28772f]) / 2;
    }

    @Override // ic.b
    public String b(int i10) {
        return this.f28769c[this.f28771e[this.f28772f] + (i10 * 2)];
    }

    @Override // ic.b
    public void c() {
        int[] iArr = this.f28771e;
        int i10 = this.f28772f;
        this.f28772f = i10 - 1;
        this.f28770d = iArr[i10];
    }

    @Override // ic.b
    public void d() {
        int i10 = this.f28772f + 1;
        int[] iArr = this.f28771e;
        if (i10 == iArr.length) {
            int[] iArr2 = new int[iArr.length * 2];
            System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
            this.f28771e = iArr2;
        }
        int[] iArr3 = this.f28771e;
        int i11 = this.f28772f + 1;
        this.f28772f = i11;
        iArr3[i11] = this.f28770d;
    }

    @Override // ic.b
    public String e(String str) {
        for (int i10 = this.f28770d; i10 > 0; i10 -= 2) {
            String[] strArr = this.f28769c;
            if (strArr[i10 - 2] == str) {
                return strArr[i10 - 1];
            }
        }
        return null;
    }

    @Override // ic.b
    public Enumeration f() {
        if (this.f28773g.length < this.f28769c.length / 2) {
            this.f28773g = new String[this.f28770d];
        }
        int i10 = 2;
        int i11 = 0;
        while (i10 < this.f28770d - 2) {
            i10 += 2;
            String str = this.f28769c[i10];
            int i12 = 0;
            while (true) {
                if (i12 >= i11) {
                    this.f28773g[i11] = str;
                    i11++;
                    break;
                }
                if (this.f28773g[i12] == str) {
                    break;
                }
                i12++;
            }
        }
        return new a(this.f28773g, i11);
    }

    @Override // ic.b
    public boolean g(String str, String str2) {
        if (str == y.f28837b || str == y.f28838c) {
            return false;
        }
        for (int i10 = this.f28770d; i10 > this.f28771e[this.f28772f]; i10 -= 2) {
            String[] strArr = this.f28769c;
            if (strArr[i10 - 2] == str) {
                strArr[i10 - 1] = str2;
                return true;
            }
        }
        int i11 = this.f28770d;
        String[] strArr2 = this.f28769c;
        if (i11 == strArr2.length) {
            String[] strArr3 = new String[i11 * 2];
            System.arraycopy(strArr2, 0, strArr3, 0, i11);
            this.f28769c = strArr3;
        }
        String[] strArr4 = this.f28769c;
        int i12 = this.f28770d;
        strArr4[i12] = str;
        this.f28770d = i12 + 2;
        strArr4[i12 + 1] = str2;
        return true;
    }

    @Override // ic.b
    public String h(String str) {
        for (int i10 = this.f28770d; i10 > 0; i10 -= 2) {
            String[] strArr = this.f28769c;
            if (strArr[i10 - 1] == str) {
                int i11 = i10 - 2;
                if (e(strArr[i11]) == str) {
                    return this.f28769c[i11];
                }
            }
        }
        return null;
    }

    public boolean i(String str) {
        for (int i10 = this.f28770d; i10 > 0; i10 -= 2) {
            if (this.f28769c[i10 - 2] == str) {
                return true;
            }
        }
        return false;
    }

    @Override // ic.b
    public void reset() {
        this.f28772f = 0;
        this.f28771e[0] = 0;
        String[] strArr = this.f28769c;
        this.f28770d = 1;
        strArr[0] = y.f28837b;
        int i10 = 1 + 1;
        strArr[1] = ic.b.f29466a;
        int i11 = i10 + 1;
        this.f28770d = i11;
        strArr[i10] = y.f28838c;
        this.f28770d = i10 + 2;
        strArr[i11] = ic.b.f29467b;
        this.f28772f = 1;
    }
}
