package io.flutter.view;

import J5.B;
import android.graphics.Rect;
import android.opengl.Matrix;
import android.text.SpannableString;
import android.text.TextUtils;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class g {

    /* renamed from: A, reason: collision with root package name */
    public String f12915A;

    /* renamed from: B, reason: collision with root package name */
    public String f12916B;

    /* renamed from: C, reason: collision with root package name */
    public int f12917C;

    /* renamed from: F, reason: collision with root package name */
    public long f12920F;

    /* renamed from: G, reason: collision with root package name */
    public int f12921G;

    /* renamed from: H, reason: collision with root package name */
    public int f12922H;

    /* renamed from: I, reason: collision with root package name */
    public int f12923I;

    /* renamed from: J, reason: collision with root package name */
    public float f12924J;

    /* renamed from: K, reason: collision with root package name */
    public String f12925K;

    /* renamed from: L, reason: collision with root package name */
    public String f12926L;

    /* renamed from: M, reason: collision with root package name */
    public float f12927M;

    /* renamed from: N, reason: collision with root package name */
    public float f12928N;

    /* renamed from: O, reason: collision with root package name */
    public float f12929O;
    public float P;

    /* renamed from: Q, reason: collision with root package name */
    public float[] f12930Q;

    /* renamed from: R, reason: collision with root package name */
    public float[] f12931R;

    /* renamed from: S, reason: collision with root package name */
    public g f12932S;

    /* renamed from: V, reason: collision with root package name */
    public ArrayList f12935V;

    /* renamed from: W, reason: collision with root package name */
    public f f12936W;

    /* renamed from: X, reason: collision with root package name */
    public f f12937X;

    /* renamed from: Z, reason: collision with root package name */
    public float[] f12939Z;

    /* renamed from: a, reason: collision with root package name */
    public final h f12940a;

    /* renamed from: b0, reason: collision with root package name */
    public float[] f12943b0;

    /* renamed from: c, reason: collision with root package name */
    public long f12944c;

    /* renamed from: c0, reason: collision with root package name */
    public Rect f12945c0;

    /* renamed from: d, reason: collision with root package name */
    public int f12946d;

    /* renamed from: e, reason: collision with root package name */
    public int f12947e;

    /* renamed from: f, reason: collision with root package name */
    public int f12948f;

    /* renamed from: g, reason: collision with root package name */
    public int f12949g;

    /* renamed from: h, reason: collision with root package name */
    public int f12950h;

    /* renamed from: i, reason: collision with root package name */
    public int f12951i;

    /* renamed from: j, reason: collision with root package name */
    public int f12952j;

    /* renamed from: k, reason: collision with root package name */
    public int f12953k;
    public float l;
    public float m;

    /* renamed from: n, reason: collision with root package name */
    public float f12954n;

    /* renamed from: o, reason: collision with root package name */
    public String f12955o;

    /* renamed from: p, reason: collision with root package name */
    public String f12956p;

    /* renamed from: q, reason: collision with root package name */
    public ArrayList f12957q;

    /* renamed from: r, reason: collision with root package name */
    public String f12958r;

    /* renamed from: s, reason: collision with root package name */
    public ArrayList f12959s;

    /* renamed from: t, reason: collision with root package name */
    public String f12960t;

    /* renamed from: u, reason: collision with root package name */
    public ArrayList f12961u;

    /* renamed from: v, reason: collision with root package name */
    public String f12962v;

    /* renamed from: w, reason: collision with root package name */
    public ArrayList f12963w;

    /* renamed from: x, reason: collision with root package name */
    public String f12964x;

    /* renamed from: y, reason: collision with root package name */
    public ArrayList f12965y;

    /* renamed from: z, reason: collision with root package name */
    public String f12966z;

    /* renamed from: b, reason: collision with root package name */
    public int f12942b = -1;

    /* renamed from: D, reason: collision with root package name */
    public int f12918D = -1;

    /* renamed from: E, reason: collision with root package name */
    public boolean f12919E = false;

    /* renamed from: T, reason: collision with root package name */
    public final ArrayList f12933T = new ArrayList();

    /* renamed from: U, reason: collision with root package name */
    public final ArrayList f12934U = new ArrayList();

    /* renamed from: Y, reason: collision with root package name */
    public boolean f12938Y = true;

    /* renamed from: a0, reason: collision with root package name */
    public boolean f12941a0 = true;

    public g(h hVar) {
        this.f12940a = hVar;
    }

    public static boolean a(g gVar, e eVar) {
        return (gVar.f12946d & eVar.f12909a) != 0;
    }

    public static CharSequence b(g gVar) {
        int i9 = 28;
        boolean z8 = false;
        B b9 = new B(i9, z8);
        b9.f3830b = gVar.f12958r;
        b9.f3831c = gVar.f12959s;
        b9.f3832d = gVar.d();
        SpannableString i10 = b9.i();
        B b10 = new B(i9, z8);
        b10.f3830b = gVar.f12956p;
        b10.f3831c = gVar.f12957q;
        b10.f3833e = gVar.f12915A;
        b10.f3832d = gVar.d();
        SpannableString i11 = b10.i();
        B b11 = new B(i9, z8);
        b11.f3830b = gVar.f12964x;
        b11.f3831c = gVar.f12965y;
        b11.f3832d = gVar.d();
        CharSequence[] charSequenceArr = {i10, i11, b11.i()};
        CharSequence charSequence = null;
        for (int i12 = 0; i12 < 3; i12++) {
            CharSequence charSequence2 = charSequenceArr[i12];
            if (charSequence2 != null && charSequence2.length() > 0) {
                charSequence = (charSequence == null || charSequence.length() == 0) ? charSequence2 : TextUtils.concat(charSequence, ", ", charSequence2);
            }
        }
        return charSequence;
    }

    public static ArrayList f(ByteBuffer byteBuffer, ByteBuffer[] byteBufferArr) {
        int i9 = byteBuffer.getInt();
        if (i9 == -1) {
            return null;
        }
        ArrayList arrayList = new ArrayList(i9);
        for (int i10 = 0; i10 < i9; i10++) {
            int i11 = byteBuffer.getInt();
            int i12 = byteBuffer.getInt();
            int i13 = B.j.e(2)[byteBuffer.getInt()];
            int d4 = B.j.d(i13);
            if (d4 == 0) {
                byteBuffer.getInt();
                j jVar = new j();
                jVar.f12991a = i11;
                jVar.f12992b = i12;
                jVar.f12993c = i13;
                arrayList.add(jVar);
            } else if (d4 == 1) {
                ByteBuffer byteBuffer2 = byteBufferArr[byteBuffer.getInt()];
                i iVar = new i();
                iVar.f12991a = i11;
                iVar.f12992b = i12;
                iVar.f12993c = i13;
                iVar.f12990d = StandardCharsets.UTF_8.decode(byteBuffer2).toString();
                arrayList.add(iVar);
            }
        }
        return arrayList;
    }

    public static void j(float[] fArr, float[] fArr2, float[] fArr3) {
        Matrix.multiplyMV(fArr, 0, fArr2, 0, fArr3, 0);
        float f9 = fArr[3];
        fArr[0] = fArr[0] / f9;
        fArr[1] = fArr[1] / f9;
        fArr[2] = fArr[2] / f9;
        fArr[3] = 0.0f;
    }

    public final void c(ArrayList arrayList) {
        if (g(12)) {
            arrayList.add(this);
        }
        Iterator it = this.f12933T.iterator();
        while (it.hasNext()) {
            ((g) it.next()).c(arrayList);
        }
    }

    public final String d() {
        String str = this.f12916B;
        return (str == null || str.isEmpty()) ? this.f12940a.m : this.f12916B;
    }

    public final String e() {
        String str;
        if (g(13) && (str = this.f12956p) != null && !str.isEmpty()) {
            return this.f12956p;
        }
        Iterator it = this.f12933T.iterator();
        while (it.hasNext()) {
            String e9 = ((g) it.next()).e();
            if (e9 != null && !e9.isEmpty()) {
                return e9;
            }
        }
        return null;
    }

    public final boolean g(int i9) {
        return (this.f12944c & ((long) h.e.f(i9))) != 0;
    }

    public final g h(float[] fArr, boolean z8) {
        float f9 = fArr[3];
        boolean z9 = false;
        float f10 = fArr[0] / f9;
        float f11 = fArr[1] / f9;
        if (f10 < this.f12927M || f10 >= this.f12929O || f11 < this.f12928N || f11 >= this.P) {
            return null;
        }
        float[] fArr2 = new float[4];
        Iterator it = this.f12934U.iterator();
        while (it.hasNext()) {
            g gVar = (g) it.next();
            if (!gVar.g(14)) {
                if (gVar.f12938Y) {
                    gVar.f12938Y = false;
                    if (gVar.f12939Z == null) {
                        gVar.f12939Z = new float[16];
                    }
                    if (!Matrix.invertM(gVar.f12939Z, 0, gVar.f12931R, 0)) {
                        Arrays.fill(gVar.f12939Z, 0.0f);
                    }
                }
                float[] fArr3 = fArr;
                Matrix.multiplyMV(fArr2, 0, gVar.f12939Z, 0, fArr3, 0);
                g h9 = gVar.h(fArr2, z8);
                if (h9 != null) {
                    return h9;
                }
                fArr = fArr3;
            }
        }
        if (z8 && this.f12951i != -1) {
            z9 = true;
        }
        if (i() || z9) {
            return this;
        }
        return null;
    }

    public final boolean i() {
        if (g(12)) {
            return false;
        }
        if (g(22)) {
            return true;
        }
        if (g(32)) {
            return false;
        }
        int i9 = this.f12946d;
        int i10 = h.f12967y;
        if ((i9 & (-61)) != 0 || (this.f12944c & 10682871) != 0) {
            return true;
        }
        String str = this.f12956p;
        if (str != null && !str.isEmpty()) {
            return true;
        }
        String str2 = this.f12958r;
        if (str2 != null && !str2.isEmpty()) {
            return true;
        }
        String str3 = this.f12964x;
        return (str3 == null || str3.isEmpty()) ? false : true;
    }

    public final void k(float[] fArr, HashSet hashSet, boolean z8) {
        hashSet.add(this);
        if (this.f12941a0) {
            z8 = true;
        }
        if (z8) {
            if (this.f12943b0 == null) {
                this.f12943b0 = new float[16];
            }
            if (this.f12930Q == null) {
                this.f12930Q = new float[16];
            }
            Matrix.multiplyMM(this.f12943b0, 0, fArr, 0, this.f12930Q, 0);
            float[] fArr2 = {this.f12927M, this.f12928N, 0.0f, 1.0f};
            float[] fArr3 = new float[4];
            float[] fArr4 = new float[4];
            float[] fArr5 = new float[4];
            float[] fArr6 = new float[4];
            j(fArr3, this.f12943b0, fArr2);
            fArr2[0] = this.f12929O;
            fArr2[1] = this.f12928N;
            j(fArr4, this.f12943b0, fArr2);
            fArr2[0] = this.f12929O;
            fArr2[1] = this.P;
            j(fArr5, this.f12943b0, fArr2);
            fArr2[0] = this.f12927M;
            fArr2[1] = this.P;
            j(fArr6, this.f12943b0, fArr2);
            if (this.f12945c0 == null) {
                this.f12945c0 = new Rect();
            }
            this.f12945c0.set(Math.round(Math.min(fArr3[0], Math.min(fArr4[0], Math.min(fArr5[0], fArr6[0])))), Math.round(Math.min(fArr3[1], Math.min(fArr4[1], Math.min(fArr5[1], fArr6[1])))), Math.round(Math.max(fArr3[0], Math.max(fArr4[0], Math.max(fArr5[0], fArr6[0])))), Math.round(Math.max(fArr3[1], Math.max(fArr4[1], Math.max(fArr5[1], fArr6[1])))));
            this.f12941a0 = false;
        }
        Iterator it = this.f12933T.iterator();
        int i9 = -1;
        while (it.hasNext()) {
            g gVar = (g) it.next();
            gVar.f12918D = i9;
            i9 = gVar.f12942b;
            gVar.k(this.f12943b0, hashSet, z8);
        }
    }
}
