package be;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
class j2 implements v0 {

    /* renamed from: a, reason: collision with root package name */
    protected ge.a f5501a = new ge.b();

    /* renamed from: b, reason: collision with root package name */
    protected ge.a f5502b = new ge.b();

    /* renamed from: c, reason: collision with root package name */
    protected List f5503c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    protected List f5504d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    protected List f5505e = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    protected StringBuilder f5506f = new StringBuilder();

    /* renamed from: g, reason: collision with root package name */
    protected String f5507g;

    /* renamed from: h, reason: collision with root package name */
    protected String f5508h;

    /* renamed from: i, reason: collision with root package name */
    protected String f5509i;

    /* renamed from: j, reason: collision with root package name */
    protected ee.e0 f5510j;

    /* renamed from: k, reason: collision with root package name */
    protected de.f f5511k;

    /* renamed from: l, reason: collision with root package name */
    protected boolean f5512l;

    /* renamed from: m, reason: collision with root package name */
    protected char[] f5513m;

    /* renamed from: n, reason: collision with root package name */
    protected int f5514n;

    /* renamed from: o, reason: collision with root package name */
    protected int f5515o;

    /* renamed from: p, reason: collision with root package name */
    protected int f5516p;

    private class a implements v0 {

        /* renamed from: a, reason: collision with root package name */
        private List f5517a = new ArrayList();

        /* renamed from: b, reason: collision with root package name */
        private String f5518b;

        /* renamed from: c, reason: collision with root package name */
        private String f5519c;

        /* renamed from: d, reason: collision with root package name */
        private int f5520d;

        /* renamed from: e, reason: collision with root package name */
        private int f5521e;

        public a(int i10, int i11) {
            this.f5520d = i10;
            this.f5521e = i11;
        }

        private String l() {
            int i10 = 0;
            int i11 = 0;
            while (i10 < this.f5520d) {
                i11 = j2.this.f5507g.indexOf(47, i11 + 1);
                i10++;
            }
            int i12 = i11;
            while (i10 <= this.f5521e) {
                i12 = j2.this.f5507g.indexOf(47, i12 + 1);
                if (i12 == -1) {
                    i12 = j2.this.f5507g.length();
                }
                i10++;
            }
            return j2.this.f5507g.substring(i11 + 1, i12);
        }

        private String m() {
            int i10 = j2.this.f5515o;
            int i11 = 0;
            int i12 = 0;
            while (true) {
                if (i11 > this.f5521e) {
                    break;
                }
                j2 j2Var = j2.this;
                if (i10 >= j2Var.f5514n) {
                    i10++;
                    break;
                }
                int i13 = i10 + 1;
                if (j2Var.f5513m[i10] == '/' && (i11 = i11 + 1) == this.f5520d) {
                    i10 = i13;
                    i12 = i10;
                } else {
                    i10 = i13;
                }
            }
            return new String(j2.this.f5513m, i12, (i10 - 1) - i12);
        }

        @Override // be.v0
        public v0 O0(int i10, int i11) {
            return j2.this.new a(this.f5520d + i10, this.f5521e - i11);
        }

        @Override // be.v0
        public v0 a0(int i10) {
            return O0(i10, 0);
        }

        @Override // be.v0
        public String b(String str) {
            String path = getPath();
            return path != null ? j2.this.w(path, str) : str;
        }

        @Override // be.v0
        public String g() {
            return (String) j2.this.f5504d.get(this.f5520d);
        }

        @Override // be.v0
        public String getFirst() {
            return (String) j2.this.f5505e.get(this.f5520d);
        }

        @Override // be.v0
        public String getLast() {
            return (String) j2.this.f5505e.get(this.f5521e);
        }

        @Override // be.v0
        public String getPath() {
            if (this.f5518b == null) {
                this.f5518b = l();
            }
            return this.f5518b;
        }

        @Override // be.v0
        public int h() {
            return ((Integer) j2.this.f5503c.get(this.f5520d)).intValue();
        }

        @Override // be.v0
        public boolean i() {
            j2 j2Var = j2.this;
            return j2Var.f5512l && this.f5521e >= j2Var.f5505e.size() - 1;
        }

        @Override // be.v0
        public boolean isEmpty() {
            return this.f5520d == this.f5521e;
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            if (this.f5517a.isEmpty()) {
                for (int i10 = this.f5520d; i10 <= this.f5521e; i10++) {
                    String str = (String) j2.this.f5505e.get(i10);
                    if (str != null) {
                        this.f5517a.add(str);
                    }
                }
            }
            return this.f5517a.iterator();
        }

        @Override // be.v0
        public String k(String str) {
            String path = getPath();
            return path != null ? j2.this.x(path, str) : str;
        }

        public String toString() {
            if (this.f5519c == null) {
                this.f5519c = m();
            }
            return this.f5519c;
        }

        @Override // be.v0
        public boolean y0() {
            return this.f5521e - this.f5520d >= 1;
        }
    }

    public j2(String str, de.f fVar, ee.i iVar) {
        this.f5510j = iVar.a();
        this.f5511k = fVar;
        this.f5509i = str;
        E(str);
    }

    private boolean A(String str) {
        return str == null || str.length() == 0;
    }

    private boolean B(char c10) {
        return Character.isLetterOrDigit(c10);
    }

    private boolean C(char c10) {
        return c10 == '_' || c10 == '-' || c10 == ':';
    }

    private boolean D(char c10) {
        return B(c10) || C(c10);
    }

    private void E(String str) {
        if (str != null) {
            int length = str.length();
            this.f5514n = length;
            char[] cArr = new char[length];
            this.f5513m = cArr;
            str.getChars(0, length, cArr, 0);
        }
        H();
    }

    private void H() {
        char c10 = this.f5513m[this.f5516p];
        if (c10 == '/') {
            throw new i2("Path '%s' in %s references document root", this.f5509i, this.f5511k);
        }
        if (c10 == '.') {
            J();
        }
        while (this.f5516p < this.f5514n) {
            if (this.f5512l) {
                throw new i2("Path '%s' in %s references an invalid attribute", this.f5509i, this.f5511k);
            }
            I();
        }
        K();
        s();
    }

    private void I() {
        char c10 = this.f5513m[this.f5516p];
        if (c10 == '/') {
            throw new i2("Invalid path expression '%s' in %s", this.f5509i, this.f5511k);
        }
        if (c10 == '@') {
            m();
        } else {
            t();
        }
        l();
    }

    private void J() {
        char[] cArr = this.f5513m;
        if (cArr.length > 1) {
            int i10 = this.f5516p;
            if (cArr[i10 + 1] != '/') {
                throw new i2("Path '%s' in %s has an illegal syntax", this.f5509i, this.f5511k);
            }
            this.f5516p = i10 + 1;
        }
        int i11 = this.f5516p + 1;
        this.f5516p = i11;
        this.f5515o = i11;
    }

    private void K() {
        int i10 = this.f5516p;
        int i11 = i10 - 1;
        char[] cArr = this.f5513m;
        if (i11 < cArr.length && cArr[i10 - 1] != '/') {
            return;
        }
        this.f5516p = i10 - 1;
    }

    private void l() {
        if (this.f5505e.size() > this.f5503c.size()) {
            this.f5503c.add(1);
        }
    }

    private void m() {
        char c10;
        int i10 = this.f5516p + 1;
        this.f5516p = i10;
        do {
            int i11 = this.f5516p;
            if (i11 >= this.f5514n) {
                if (i11 <= i10) {
                    throw new i2("Attribute reference in '%s' for %s is empty", this.f5509i, this.f5511k);
                }
                this.f5512l = true;
                o(i10, i11 - i10);
                return;
            }
            char[] cArr = this.f5513m;
            this.f5516p = i11 + 1;
            c10 = cArr[i11];
        } while (D(c10));
        throw new i2("Illegal character '%s' in attribute for '%s' in %s", Character.valueOf(c10), this.f5509i, this.f5511k);
    }

    private void o(int i10, int i11) {
        String str = new String(this.f5513m, i10, i11);
        if (i11 > 0) {
            q(str);
        }
    }

    private void q(String str) {
        String b10 = this.f5510j.b(str);
        this.f5504d.add(null);
        this.f5505e.add(b10);
    }

    private void s() {
        int size = this.f5505e.size();
        int i10 = size - 1;
        for (int i11 = 0; i11 < size; i11++) {
            String str = (String) this.f5504d.get(i11);
            String str2 = (String) this.f5505e.get(i11);
            int intValue = ((Integer) this.f5503c.get(i11)).intValue();
            if (i11 > 0) {
                this.f5506f.append('/');
            }
            if (this.f5512l && i11 == i10) {
                this.f5506f.append('@');
                this.f5506f.append(str2);
            } else {
                if (str != null) {
                    this.f5506f.append(str);
                    this.f5506f.append(':');
                }
                this.f5506f.append(str2);
                this.f5506f.append('[');
                this.f5506f.append(intValue);
                this.f5506f.append(']');
            }
        }
        this.f5507g = this.f5506f.toString();
    }

    private void t() {
        int i10 = this.f5516p;
        int i11 = 0;
        while (true) {
            int i12 = this.f5516p;
            if (i12 >= this.f5514n) {
                break;
            }
            char[] cArr = this.f5513m;
            this.f5516p = i12 + 1;
            char c10 = cArr[i12];
            if (D(c10)) {
                i11++;
            } else if (c10 == '@') {
                this.f5516p--;
            } else if (c10 == '[') {
                y();
            } else if (c10 != '/') {
                throw new i2("Illegal character '%s' in element for '%s' in %s", Character.valueOf(c10), this.f5509i, this.f5511k);
            }
        }
        u(i10, i11);
    }

    private void u(int i10, int i11) {
        String str = new String(this.f5513m, i10, i11);
        if (i11 > 0) {
            v(str);
        }
    }

    private void v(String str) {
        String str2;
        int indexOf = str.indexOf(58);
        if (indexOf > 0) {
            str2 = str.substring(0, indexOf);
            str = str.substring(indexOf + 1);
        } else {
            str2 = null;
        }
        String k10 = this.f5510j.k(str);
        this.f5504d.add(str2);
        this.f5505e.add(k10);
    }

    private void y() {
        int i10;
        if (this.f5513m[this.f5516p - 1] == '[') {
            i10 = 0;
            while (true) {
                int i11 = this.f5516p;
                if (i11 >= this.f5514n) {
                    break;
                }
                char[] cArr = this.f5513m;
                this.f5516p = i11 + 1;
                char c10 = cArr[i11];
                if (!z(c10)) {
                    break;
                } else {
                    i10 = ((i10 * 10) + c10) - 48;
                }
            }
        } else {
            i10 = 0;
        }
        char[] cArr2 = this.f5513m;
        int i12 = this.f5516p;
        this.f5516p = i12 + 1;
        if (cArr2[i12 - 1] != ']') {
            throw new i2("Invalid index for path '%s' in %s", this.f5509i, this.f5511k);
        }
        this.f5503c.add(Integer.valueOf(i10));
    }

    private boolean z(char c10) {
        return Character.isDigit(c10);
    }

    @Override // be.v0
    public v0 O0(int i10, int i11) {
        int size = (this.f5505e.size() - 1) - i11;
        return size >= i10 ? new a(i10, size) : new a(i10, i10);
    }

    @Override // be.v0
    public v0 a0(int i10) {
        return O0(i10, 0);
    }

    @Override // be.v0
    public String b(String str) {
        if (A(this.f5507g)) {
            return this.f5510j.b(str);
        }
        String str2 = (String) this.f5501a.a(str);
        if (str2 == null && (str2 = w(this.f5507g, str)) != null) {
            this.f5501a.b(str, str2);
        }
        return str2;
    }

    @Override // be.v0
    public String g() {
        return (String) this.f5504d.get(0);
    }

    @Override // be.v0
    public String getFirst() {
        return (String) this.f5505e.get(0);
    }

    @Override // be.v0
    public String getLast() {
        return (String) this.f5505e.get(this.f5505e.size() - 1);
    }

    @Override // be.v0
    public String getPath() {
        return this.f5507g;
    }

    @Override // be.v0
    public int h() {
        return ((Integer) this.f5503c.get(0)).intValue();
    }

    @Override // be.v0
    public boolean i() {
        return this.f5512l;
    }

    @Override // be.v0
    public boolean isEmpty() {
        return A(this.f5507g);
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return this.f5505e.iterator();
    }

    @Override // be.v0
    public String k(String str) {
        if (A(this.f5507g)) {
            return this.f5510j.k(str);
        }
        String str2 = (String) this.f5502b.a(str);
        if (str2 == null && (str2 = x(this.f5507g, str)) != null) {
            this.f5502b.b(str, str2);
        }
        return str2;
    }

    public String toString() {
        int i10 = this.f5516p;
        int i11 = this.f5515o;
        int i12 = i10 - i11;
        if (this.f5508h == null) {
            this.f5508h = new String(this.f5513m, i11, i12);
        }
        return this.f5508h;
    }

    protected String w(String str, String str2) {
        String b10 = this.f5510j.b(str2);
        if (A(str)) {
            return b10;
        }
        return str + "/@" + b10;
    }

    protected String x(String str, String str2) {
        String k10 = this.f5510j.k(str2);
        if (A(k10)) {
            return str;
        }
        if (A(str)) {
            return k10;
        }
        return str + com.medallia.digital.mobilesdk.o2.f23978c + k10 + "[1]";
    }

    @Override // be.v0
    public boolean y0() {
        return this.f5505e.size() > 1;
    }
}
