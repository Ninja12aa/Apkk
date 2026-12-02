package io.flutter.view;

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
import java.util.List;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class j {

    /* renamed from: A, reason: collision with root package name */
    public String f8368A;

    /* renamed from: B, reason: collision with root package name */
    public String f8369B;

    /* renamed from: C, reason: collision with root package name */
    public String f8370C;

    /* renamed from: D, reason: collision with root package name */
    public String f8371D;

    /* renamed from: E, reason: collision with root package name */
    public int f8372E;

    /* renamed from: F, reason: collision with root package name */
    public int f8373F;

    /* renamed from: I, reason: collision with root package name */
    public long f8376I;

    /* renamed from: J, reason: collision with root package name */
    public int f8377J;

    /* renamed from: K, reason: collision with root package name */
    public int f8378K;

    /* renamed from: L, reason: collision with root package name */
    public int f8379L;

    /* renamed from: M, reason: collision with root package name */
    public float f8380M;

    /* renamed from: N, reason: collision with root package name */
    public String f8381N;

    /* renamed from: O, reason: collision with root package name */
    public String f8382O;

    /* renamed from: P, reason: collision with root package name */
    public float f8383P;

    /* renamed from: Q, reason: collision with root package name */
    public float f8384Q;

    /* renamed from: R, reason: collision with root package name */
    public float f8385R;

    /* renamed from: S, reason: collision with root package name */
    public float f8386S;

    /* renamed from: T, reason: collision with root package name */
    public float[] f8387T;

    /* renamed from: U, reason: collision with root package name */
    public float[] f8388U;

    /* renamed from: V, reason: collision with root package name */
    public j f8389V;

    /* renamed from: Y, reason: collision with root package name */
    public ArrayList f8392Y;

    /* renamed from: Z, reason: collision with root package name */
    public g f8393Z;

    /* renamed from: a, reason: collision with root package name */
    public final k f8394a;

    /* renamed from: a0, reason: collision with root package name */
    public g f8395a0;

    /* renamed from: c, reason: collision with root package name */
    public long f8398c;

    /* renamed from: c0, reason: collision with root package name */
    public float[] f8399c0;

    /* renamed from: d, reason: collision with root package name */
    public int f8400d;

    /* renamed from: e, reason: collision with root package name */
    public int f8402e;

    /* renamed from: e0, reason: collision with root package name */
    public float[] f8403e0;

    /* renamed from: f, reason: collision with root package name */
    public int f8404f;

    /* renamed from: f0, reason: collision with root package name */
    public Rect f8405f0;

    /* renamed from: g, reason: collision with root package name */
    public int f8406g;

    /* renamed from: h, reason: collision with root package name */
    public int f8407h;

    /* renamed from: i, reason: collision with root package name */
    public int f8408i;
    public int j;

    /* renamed from: k, reason: collision with root package name */
    public int f8409k;

    /* renamed from: l, reason: collision with root package name */
    public float f8410l;

    /* renamed from: m, reason: collision with root package name */
    public float f8411m;

    /* renamed from: n, reason: collision with root package name */
    public float f8412n;

    /* renamed from: o, reason: collision with root package name */
    public String f8413o;

    /* renamed from: p, reason: collision with root package name */
    public String f8414p;

    /* renamed from: q, reason: collision with root package name */
    public ArrayList f8415q;

    /* renamed from: r, reason: collision with root package name */
    public String f8416r;

    /* renamed from: s, reason: collision with root package name */
    public List f8417s;

    /* renamed from: t, reason: collision with root package name */
    public String f8418t;

    /* renamed from: u, reason: collision with root package name */
    public ArrayList f8419u;

    /* renamed from: v, reason: collision with root package name */
    public String f8420v;

    /* renamed from: w, reason: collision with root package name */
    public ArrayList f8421w;

    /* renamed from: x, reason: collision with root package name */
    public String f8422x;

    /* renamed from: y, reason: collision with root package name */
    public ArrayList f8423y;

    /* renamed from: z, reason: collision with root package name */
    public String f8424z;

    /* renamed from: b, reason: collision with root package name */
    public int f8396b = -1;

    /* renamed from: G, reason: collision with root package name */
    public int f8374G = -1;

    /* renamed from: H, reason: collision with root package name */
    public boolean f8375H = false;

    /* renamed from: W, reason: collision with root package name */
    public final ArrayList f8390W = new ArrayList();

    /* renamed from: X, reason: collision with root package name */
    public final ArrayList f8391X = new ArrayList();

    /* renamed from: b0, reason: collision with root package name */
    public boolean f8397b0 = true;

    /* renamed from: d0, reason: collision with root package name */
    public boolean f8401d0 = true;

    public j(k kVar) {
        this.f8394a = kVar;
    }

    public static boolean a(j jVar, f fVar) {
        if ((jVar.f8400d & fVar.value) != 0) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, O3.y] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, O3.y] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object, O3.y] */
    public static CharSequence b(j jVar) {
        ?? obj = new Object();
        obj.f3284H = jVar.f8416r;
        obj.f3285L = jVar.f8417s;
        obj.f3286M = jVar.d();
        SpannableString l4 = obj.l();
        ?? obj2 = new Object();
        obj2.f3284H = jVar.f8414p;
        obj2.f3285L = jVar.f8415q;
        obj2.f3287Q = jVar.f8368A;
        obj2.f3286M = jVar.d();
        SpannableString l6 = obj2.l();
        ?? obj3 = new Object();
        obj3.f3284H = jVar.f8422x;
        obj3.f3285L = jVar.f8423y;
        obj3.f3286M = jVar.d();
        CharSequence[] charSequenceArr = {l4, l6, obj3.l()};
        CharSequence charSequence = null;
        for (int i6 = 0; i6 < 3; i6++) {
            CharSequence charSequence2 = charSequenceArr[i6];
            if (charSequence2 != null && charSequence2.length() > 0) {
                if (charSequence != null && charSequence.length() != 0) {
                    charSequence = TextUtils.concat(charSequence, ", ", charSequence2);
                } else {
                    charSequence = charSequence2;
                }
            }
        }
        return charSequence;
    }

    /* JADX WARN: Type inference failed for: r6v3, types: [io.flutter.view.n, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v3, types: [io.flutter.view.l, io.flutter.view.n, java.lang.Object] */
    public static ArrayList f(ByteBuffer byteBuffer, ByteBuffer[] byteBufferArr) {
        int i6 = byteBuffer.getInt();
        if (i6 == -1) {
            return null;
        }
        ArrayList arrayList = new ArrayList(i6);
        for (int i7 = 0; i7 < i6; i7++) {
            int i8 = byteBuffer.getInt();
            int i9 = byteBuffer.getInt();
            o oVar = o.values()[byteBuffer.getInt()];
            int i10 = d.f8362a[oVar.ordinal()];
            if (i10 != 1) {
                if (i10 == 2) {
                    ByteBuffer byteBuffer2 = byteBufferArr[byteBuffer.getInt()];
                    ?? obj = new Object();
                    obj.f8452a = i8;
                    obj.f8453b = i9;
                    obj.f8454c = oVar;
                    obj.f8451d = StandardCharsets.UTF_8.decode(byteBuffer2).toString();
                    arrayList.add(obj);
                }
            } else {
                byteBuffer.getInt();
                ?? obj2 = new Object();
                obj2.f8452a = i8;
                obj2.f8453b = i9;
                obj2.f8454c = oVar;
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }

    public static void k(float[] fArr, float[] fArr2, float[] fArr3) {
        Matrix.multiplyMV(fArr, 0, fArr2, 0, fArr3, 0);
        float f2 = fArr[3];
        fArr[0] = fArr[0] / f2;
        fArr[1] = fArr[1] / f2;
        fArr[2] = fArr[2] / f2;
        fArr[3] = 0.0f;
    }

    public final void c(ArrayList arrayList) {
        if (h(h.SCOPES_ROUTE)) {
            arrayList.add(this);
        }
        Iterator it = this.f8390W.iterator();
        while (it.hasNext()) {
            ((j) it.next()).c(arrayList);
        }
    }

    public final String d() {
        String str = this.f8369B;
        if (str != null && !str.isEmpty()) {
            return this.f8369B;
        }
        return this.f8394a.f8439m;
    }

    public final String e() {
        String str;
        if (h(h.NAMES_ROUTE) && (str = this.f8414p) != null && !str.isEmpty()) {
            return this.f8414p;
        }
        Iterator it = this.f8390W.iterator();
        while (it.hasNext()) {
            String e5 = ((j) it.next()).e();
            if (e5 != null && !e5.isEmpty()) {
                return e5;
            }
        }
        return null;
    }

    public final boolean g(h hVar) {
        if ((this.f8376I & hVar.value) != 0) {
            return true;
        }
        return false;
    }

    public final boolean h(h hVar) {
        if ((this.f8398c & hVar.value) != 0) {
            return true;
        }
        return false;
    }

    public final j i(float[] fArr, boolean z3) {
        float f2 = fArr[3];
        boolean z4 = false;
        float f6 = fArr[0] / f2;
        float f7 = fArr[1] / f2;
        if (f6 >= this.f8383P && f6 < this.f8385R && f7 >= this.f8384Q && f7 < this.f8386S) {
            float[] fArr2 = new float[4];
            Iterator it = this.f8391X.iterator();
            while (it.hasNext()) {
                j jVar = (j) it.next();
                if (!jVar.h(h.IS_HIDDEN)) {
                    if (jVar.f8397b0) {
                        jVar.f8397b0 = false;
                        if (jVar.f8399c0 == null) {
                            jVar.f8399c0 = new float[16];
                        }
                        if (!Matrix.invertM(jVar.f8399c0, 0, jVar.f8388U, 0)) {
                            Arrays.fill(jVar.f8399c0, 0.0f);
                        }
                    }
                    float[] fArr3 = fArr;
                    Matrix.multiplyMV(fArr2, 0, jVar.f8399c0, 0, fArr3, 0);
                    j i6 = jVar.i(fArr2, z3);
                    if (i6 != null) {
                        return i6;
                    }
                    fArr = fArr3;
                }
            }
            if (z3 && this.f8408i != -1) {
                z4 = true;
            }
            if (j() || z4) {
                return this;
            }
            return null;
        }
        return null;
    }

    public final boolean j() {
        String str;
        String str2;
        String str3;
        if (h(h.SCOPES_ROUTE)) {
            return false;
        }
        if (h(h.IS_FOCUSABLE)) {
            return true;
        }
        if (h(h.IS_ACCESSIBILITY_FOCUS_BLOCKED)) {
            return false;
        }
        if ((this.f8400d & (~k.f8426y)) == 0 && (this.f8398c & k.f8427z) == 0 && (((str = this.f8414p) == null || str.isEmpty()) && (((str2 = this.f8416r) == null || str2.isEmpty()) && ((str3 = this.f8422x) == null || str3.isEmpty())))) {
            return false;
        }
        return true;
    }

    public final void l(float[] fArr, HashSet hashSet, boolean z3) {
        hashSet.add(this);
        if (this.f8401d0) {
            z3 = true;
        }
        if (z3) {
            if (this.f8403e0 == null) {
                this.f8403e0 = new float[16];
            }
            if (this.f8387T == null) {
                this.f8387T = new float[16];
            }
            Matrix.multiplyMM(this.f8403e0, 0, fArr, 0, this.f8387T, 0);
            float[] fArr2 = {this.f8383P, this.f8384Q, 0.0f, 1.0f};
            float[] fArr3 = new float[4];
            float[] fArr4 = new float[4];
            float[] fArr5 = new float[4];
            float[] fArr6 = new float[4];
            k(fArr3, this.f8403e0, fArr2);
            fArr2[0] = this.f8385R;
            fArr2[1] = this.f8384Q;
            k(fArr4, this.f8403e0, fArr2);
            fArr2[0] = this.f8385R;
            fArr2[1] = this.f8386S;
            k(fArr5, this.f8403e0, fArr2);
            fArr2[0] = this.f8383P;
            fArr2[1] = this.f8386S;
            k(fArr6, this.f8403e0, fArr2);
            if (this.f8405f0 == null) {
                this.f8405f0 = new Rect();
            }
            this.f8405f0.set(Math.round(Math.min(fArr3[0], Math.min(fArr4[0], Math.min(fArr5[0], fArr6[0])))), Math.round(Math.min(fArr3[1], Math.min(fArr4[1], Math.min(fArr5[1], fArr6[1])))), Math.round(Math.max(fArr3[0], Math.max(fArr4[0], Math.max(fArr5[0], fArr6[0])))), Math.round(Math.max(fArr3[1], Math.max(fArr4[1], Math.max(fArr5[1], fArr6[1])))));
            this.f8401d0 = false;
        }
        Iterator it = this.f8390W.iterator();
        int i6 = -1;
        while (it.hasNext()) {
            j jVar = (j) it.next();
            jVar.f8374G = i6;
            i6 = jVar.f8396b;
            jVar.l(this.f8403e0, hashSet, z3);
        }
    }
}
