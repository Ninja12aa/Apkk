package s;

import java.util.Arrays;
import java.util.Comparator;
import s.b;

/* loaded from: classes.dex */
public class h extends s.b {

    /* renamed from: g, reason: collision with root package name */
    private int f33557g;

    /* renamed from: h, reason: collision with root package name */
    private i[] f33558h;

    /* renamed from: i, reason: collision with root package name */
    private i[] f33559i;

    /* renamed from: j, reason: collision with root package name */
    private int f33560j;

    /* renamed from: k, reason: collision with root package name */
    b f33561k;

    /* renamed from: l, reason: collision with root package name */
    c f33562l;

    class a implements Comparator {
        a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(i iVar, i iVar2) {
            return iVar.f33570c - iVar2.f33570c;
        }
    }

    class b implements Comparable {

        /* renamed from: a, reason: collision with root package name */
        i f33564a;

        /* renamed from: b, reason: collision with root package name */
        h f33565b;

        public b(h hVar) {
            this.f33565b = hVar;
        }

        public boolean a(i iVar, float f10) {
            boolean z10 = true;
            if (!this.f33564a.f33568a) {
                for (int i10 = 0; i10 < 9; i10++) {
                    float f11 = iVar.f33576i[i10];
                    if (f11 != 0.0f) {
                        float f12 = f11 * f10;
                        if (Math.abs(f12) < 1.0E-4f) {
                            f12 = 0.0f;
                        }
                        this.f33564a.f33576i[i10] = f12;
                    } else {
                        this.f33564a.f33576i[i10] = 0.0f;
                    }
                }
                return true;
            }
            for (int i11 = 0; i11 < 9; i11++) {
                float[] fArr = this.f33564a.f33576i;
                float f13 = fArr[i11] + (iVar.f33576i[i11] * f10);
                fArr[i11] = f13;
                if (Math.abs(f13) < 1.0E-4f) {
                    this.f33564a.f33576i[i11] = 0.0f;
                } else {
                    z10 = false;
                }
            }
            if (z10) {
                h.this.G(this.f33564a);
            }
            return false;
        }

        public void b(i iVar) {
            this.f33564a = iVar;
        }

        public final boolean c() {
            for (int i10 = 8; i10 >= 0; i10--) {
                float f10 = this.f33564a.f33576i[i10];
                if (f10 > 0.0f) {
                    return false;
                }
                if (f10 < 0.0f) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.lang.Comparable
        public int compareTo(Object obj) {
            return this.f33564a.f33570c - ((i) obj).f33570c;
        }

        public final boolean d(i iVar) {
            int i10 = 8;
            while (true) {
                if (i10 < 0) {
                    break;
                }
                float f10 = iVar.f33576i[i10];
                float f11 = this.f33564a.f33576i[i10];
                if (f11 == f10) {
                    i10--;
                } else if (f11 < f10) {
                    return true;
                }
            }
            return false;
        }

        public void e() {
            Arrays.fill(this.f33564a.f33576i, 0.0f);
        }

        public String toString() {
            String str = "[ ";
            if (this.f33564a != null) {
                for (int i10 = 0; i10 < 9; i10++) {
                    str = str + this.f33564a.f33576i[i10] + " ";
                }
            }
            return str + "] " + this.f33564a;
        }
    }

    public h(c cVar) {
        super(cVar);
        this.f33557g = 128;
        this.f33558h = new i[128];
        this.f33559i = new i[128];
        this.f33560j = 0;
        this.f33561k = new b(this);
        this.f33562l = cVar;
    }

    private final void F(i iVar) {
        int i10;
        int i11 = this.f33560j + 1;
        i[] iVarArr = this.f33558h;
        if (i11 > iVarArr.length) {
            i[] iVarArr2 = (i[]) Arrays.copyOf(iVarArr, iVarArr.length * 2);
            this.f33558h = iVarArr2;
            this.f33559i = (i[]) Arrays.copyOf(iVarArr2, iVarArr2.length * 2);
        }
        i[] iVarArr3 = this.f33558h;
        int i12 = this.f33560j;
        iVarArr3[i12] = iVar;
        int i13 = i12 + 1;
        this.f33560j = i13;
        if (i13 > 1 && iVarArr3[i12].f33570c > iVar.f33570c) {
            int i14 = 0;
            while (true) {
                i10 = this.f33560j;
                if (i14 >= i10) {
                    break;
                }
                this.f33559i[i14] = this.f33558h[i14];
                i14++;
            }
            Arrays.sort(this.f33559i, 0, i10, new a());
            for (int i15 = 0; i15 < this.f33560j; i15++) {
                this.f33558h[i15] = this.f33559i[i15];
            }
        }
        iVar.f33568a = true;
        iVar.a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void G(i iVar) {
        int i10 = 0;
        while (i10 < this.f33560j) {
            if (this.f33558h[i10] == iVar) {
                while (true) {
                    int i11 = this.f33560j;
                    if (i10 >= i11 - 1) {
                        this.f33560j = i11 - 1;
                        iVar.f33568a = false;
                        return;
                    } else {
                        i[] iVarArr = this.f33558h;
                        int i12 = i10 + 1;
                        iVarArr[i10] = iVarArr[i12];
                        i10 = i12;
                    }
                }
            } else {
                i10++;
            }
        }
    }

    @Override // s.b
    public void C(s.b bVar, boolean z10) {
        i iVar = bVar.f33524a;
        if (iVar == null) {
            return;
        }
        b.a aVar = bVar.f33528e;
        int b10 = aVar.b();
        for (int i10 = 0; i10 < b10; i10++) {
            i e10 = aVar.e(i10);
            float h10 = aVar.h(i10);
            this.f33561k.b(e10);
            if (this.f33561k.a(iVar, h10)) {
                F(e10);
            }
            this.f33525b += bVar.f33525b * h10;
        }
        G(iVar);
    }

    @Override // s.b, s.d.a
    public void a(i iVar) {
        this.f33561k.b(iVar);
        this.f33561k.e();
        iVar.f33576i[iVar.f33572e] = 1.0f;
        F(iVar);
    }

    @Override // s.b, s.d.a
    public i b(d dVar, boolean[] zArr) {
        int i10 = -1;
        for (int i11 = 0; i11 < this.f33560j; i11++) {
            i iVar = this.f33558h[i11];
            if (!zArr[iVar.f33570c]) {
                this.f33561k.b(iVar);
                b bVar = this.f33561k;
                if (i10 == -1) {
                    if (!bVar.c()) {
                    }
                    i10 = i11;
                } else {
                    if (!bVar.d(this.f33558h[i10])) {
                    }
                    i10 = i11;
                }
            }
        }
        if (i10 == -1) {
            return null;
        }
        return this.f33558h[i10];
    }

    @Override // s.b, s.d.a
    public void clear() {
        this.f33560j = 0;
        this.f33525b = 0.0f;
    }

    @Override // s.b
    public String toString() {
        String str = " goal -> (" + this.f33525b + ") : ";
        for (int i10 = 0; i10 < this.f33560j; i10++) {
            this.f33561k.b(this.f33558h[i10]);
            str = str + this.f33561k + " ";
        }
        return str;
    }
}
