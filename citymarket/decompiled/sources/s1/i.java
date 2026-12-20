package s1;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Typeface;
import com.medallia.digital.mobilesdk.j3;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import k1.x;
import n1.o;
import n1.q;
import org.apache.commons.io.IOUtils;
import p1.b;
import q1.k;
import r1.p;
import w1.l;

/* loaded from: classes.dex */
public class i extends s1.b {
    private final StringBuilder D;
    private final RectF E;
    private final Matrix F;
    private final Paint G;
    private final Paint H;
    private final Map I;
    private final androidx.collection.d J;
    private final List K;
    private final o L;
    private final com.airbnb.lottie.o M;
    private final k1.i N;
    private n1.a O;
    private n1.a P;
    private n1.a Q;
    private n1.a R;
    private n1.a S;
    private n1.a T;
    private n1.a U;
    private n1.a V;
    private n1.a W;
    private n1.a X;

    class a extends Paint {
        a(int i10) {
            super(i10);
            setStyle(Paint.Style.FILL);
        }
    }

    class b extends Paint {
        b(int i10) {
            super(i10);
            setStyle(Paint.Style.STROKE);
        }
    }

    static /* synthetic */ class c {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f33686a;

        static {
            int[] iArr = new int[b.a.values().length];
            f33686a = iArr;
            try {
                iArr[b.a.LEFT_ALIGN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f33686a[b.a.RIGHT_ALIGN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f33686a[b.a.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private static class d {

        /* renamed from: a, reason: collision with root package name */
        private String f33687a;

        /* renamed from: b, reason: collision with root package name */
        private float f33688b;

        private d() {
            this.f33687a = "";
            this.f33688b = 0.0f;
        }

        void c(String str, float f10) {
            this.f33687a = str;
            this.f33688b = f10;
        }

        /* synthetic */ d(a aVar) {
            this();
        }
    }

    i(com.airbnb.lottie.o oVar, e eVar) {
        super(oVar, eVar);
        q1.b bVar;
        q1.b bVar2;
        q1.a aVar;
        q1.a aVar2;
        this.D = new StringBuilder(2);
        this.E = new RectF();
        this.F = new Matrix();
        this.G = new a(1);
        this.H = new b(1);
        this.I = new HashMap();
        this.J = new androidx.collection.d();
        this.K = new ArrayList();
        this.M = oVar;
        this.N = eVar.b();
        o a10 = eVar.s().a();
        this.L = a10;
        a10.a(this);
        i(a10);
        k t10 = eVar.t();
        if (t10 != null && (aVar2 = t10.f32849a) != null) {
            n1.a a11 = aVar2.a();
            this.O = a11;
            a11.a(this);
            i(this.O);
        }
        if (t10 != null && (aVar = t10.f32850b) != null) {
            n1.a a12 = aVar.a();
            this.Q = a12;
            a12.a(this);
            i(this.Q);
        }
        if (t10 != null && (bVar2 = t10.f32851c) != null) {
            n1.a a13 = bVar2.a();
            this.S = a13;
            a13.a(this);
            i(this.S);
        }
        if (t10 == null || (bVar = t10.f32852d) == null) {
            return;
        }
        n1.a a14 = bVar.a();
        this.U = a14;
        a14.a(this);
        i(this.U);
    }

    private String O(String str, int i10) {
        int codePointAt = str.codePointAt(i10);
        int charCount = Character.charCount(codePointAt) + i10;
        while (charCount < str.length()) {
            int codePointAt2 = str.codePointAt(charCount);
            if (!c0(codePointAt2)) {
                break;
            }
            charCount += Character.charCount(codePointAt2);
            codePointAt = (codePointAt * 31) + codePointAt2;
        }
        long j10 = codePointAt;
        if (this.J.d(j10)) {
            return (String) this.J.f(j10);
        }
        this.D.setLength(0);
        while (i10 < charCount) {
            int codePointAt3 = str.codePointAt(i10);
            this.D.appendCodePoint(codePointAt3);
            i10 += Character.charCount(codePointAt3);
        }
        String sb2 = this.D.toString();
        this.J.j(j10, sb2);
        return sb2;
    }

    private void P(p1.b bVar, int i10) {
        n1.a aVar = this.P;
        if (aVar == null && (aVar = this.O) == null) {
            this.G.setColor(bVar.f32528h);
        } else {
            this.G.setColor(((Integer) aVar.h()).intValue());
        }
        n1.a aVar2 = this.R;
        if (aVar2 == null && (aVar2 = this.Q) == null) {
            this.H.setColor(bVar.f32529i);
        } else {
            this.H.setColor(((Integer) aVar2.h()).intValue());
        }
        int intValue = ((((this.f33639x.h() == null ? 100 : ((Integer) this.f33639x.h().h()).intValue()) * j3.f23711c) / 100) * i10) / j3.f23711c;
        this.G.setAlpha(intValue);
        this.H.setAlpha(intValue);
        n1.a aVar3 = this.T;
        if (aVar3 == null && (aVar3 = this.S) == null) {
            this.H.setStrokeWidth(bVar.f32530j * l.e());
        } else {
            this.H.setStrokeWidth(((Float) aVar3.h()).floatValue());
        }
    }

    private void Q(String str, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawText(str, 0, str.length(), 0.0f, 0.0f, paint);
    }

    private void R(p1.d dVar, float f10, p1.b bVar, Canvas canvas) {
        Paint paint;
        List Z = Z(dVar);
        for (int i10 = 0; i10 < Z.size(); i10++) {
            Path path = ((m1.d) Z.get(i10)).getPath();
            path.computeBounds(this.E, false);
            this.F.reset();
            this.F.preTranslate(0.0f, (-bVar.f32527g) * l.e());
            this.F.preScale(f10, f10);
            path.transform(this.F);
            if (bVar.f32531k) {
                U(path, this.G, canvas);
                paint = this.H;
            } else {
                U(path, this.H, canvas);
                paint = this.G;
            }
            U(path, paint, canvas);
        }
    }

    private void S(String str, p1.b bVar, Canvas canvas) {
        Paint paint;
        if (bVar.f32531k) {
            Q(str, this.G, canvas);
            paint = this.H;
        } else {
            Q(str, this.H, canvas);
            paint = this.G;
        }
        Q(str, paint, canvas);
    }

    private void T(String str, p1.b bVar, Canvas canvas, float f10) {
        int i10 = 0;
        while (i10 < str.length()) {
            String O = O(str, i10);
            i10 += O.length();
            S(O, bVar, canvas);
            canvas.translate(this.G.measureText(O) + f10, 0.0f);
        }
    }

    private void U(Path path, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawPath(path, paint);
    }

    private void V(String str, p1.b bVar, p1.c cVar, Canvas canvas, float f10, float f11, float f12) {
        for (int i10 = 0; i10 < str.length(); i10++) {
            p1.d dVar = (p1.d) this.N.c().e(p1.d.c(str.charAt(i10), cVar.a(), cVar.c()));
            if (dVar != null) {
                R(dVar, f11, bVar, canvas);
                canvas.translate((((float) dVar.b()) * f11 * l.e()) + f12, 0.0f);
            }
        }
    }

    private void W(p1.b bVar, p1.c cVar, Canvas canvas) {
        Typeface b02 = b0(cVar);
        if (b02 == null) {
            return;
        }
        String str = bVar.f32521a;
        this.M.X();
        this.G.setTypeface(b02);
        n1.a aVar = this.W;
        float floatValue = aVar != null ? ((Float) aVar.h()).floatValue() : bVar.f32523c;
        this.G.setTextSize(l.e() * floatValue);
        this.H.setTypeface(this.G.getTypeface());
        this.H.setTextSize(this.G.getTextSize());
        float f10 = bVar.f32525e / 10.0f;
        n1.a aVar2 = this.V;
        if (aVar2 != null || (aVar2 = this.U) != null) {
            f10 += ((Float) aVar2.h()).floatValue();
        }
        float e10 = ((f10 * l.e()) * floatValue) / 100.0f;
        List a02 = a0(str);
        int size = a02.size();
        int i10 = 0;
        int i11 = -1;
        while (i10 < size) {
            String str2 = (String) a02.get(i10);
            PointF pointF = bVar.f32533m;
            int i12 = i10;
            List e02 = e0(str2, pointF == null ? 0.0f : pointF.x, cVar, 0.0f, e10, false);
            for (int i13 = 0; i13 < e02.size(); i13++) {
                d dVar = (d) e02.get(i13);
                i11++;
                canvas.save();
                d0(canvas, bVar, i11, dVar.f33688b);
                T(dVar.f33687a, bVar, canvas, e10);
                canvas.restore();
            }
            i10 = i12 + 1;
        }
    }

    private void X(p1.b bVar, Matrix matrix, p1.c cVar, Canvas canvas) {
        n1.a aVar = this.W;
        float floatValue = (aVar != null ? ((Float) aVar.h()).floatValue() : bVar.f32523c) / 100.0f;
        float g10 = l.g(matrix);
        List a02 = a0(bVar.f32521a);
        int size = a02.size();
        float f10 = bVar.f32525e / 10.0f;
        n1.a aVar2 = this.V;
        if (aVar2 != null || (aVar2 = this.U) != null) {
            f10 += ((Float) aVar2.h()).floatValue();
        }
        float f11 = f10;
        int i10 = 0;
        int i11 = -1;
        while (i10 < size) {
            String str = (String) a02.get(i10);
            PointF pointF = bVar.f32533m;
            int i12 = i10;
            List e02 = e0(str, pointF == null ? 0.0f : pointF.x, cVar, floatValue, f11, true);
            int i13 = 0;
            while (i13 < e02.size()) {
                d dVar = (d) e02.get(i13);
                int i14 = i11 + 1;
                canvas.save();
                d0(canvas, bVar, i14, dVar.f33688b);
                V(dVar.f33687a, bVar, cVar, canvas, g10, floatValue, f11);
                canvas.restore();
                i13++;
                e02 = e02;
                i11 = i14;
            }
            i10 = i12 + 1;
        }
    }

    private d Y(int i10) {
        for (int size = this.K.size(); size < i10; size++) {
            this.K.add(new d(null));
        }
        return (d) this.K.get(i10 - 1);
    }

    private List Z(p1.d dVar) {
        if (this.I.containsKey(dVar)) {
            return (List) this.I.get(dVar);
        }
        List a10 = dVar.a();
        int size = a10.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(new m1.d(this.M, this, (p) a10.get(i10), this.N));
        }
        this.I.put(dVar, arrayList);
        return arrayList;
    }

    private List a0(String str) {
        return Arrays.asList(str.replaceAll(IOUtils.LINE_SEPARATOR_WINDOWS, "\r").replaceAll("\u0003", "\r").replaceAll(IOUtils.LINE_SEPARATOR_UNIX, "\r").split("\r"));
    }

    private Typeface b0(p1.c cVar) {
        Typeface typeface;
        n1.a aVar = this.X;
        if (aVar != null && (typeface = (Typeface) aVar.h()) != null) {
            return typeface;
        }
        Typeface Y = this.M.Y(cVar);
        return Y != null ? Y : cVar.d();
    }

    private boolean c0(int i10) {
        return Character.getType(i10) == 16 || Character.getType(i10) == 27 || Character.getType(i10) == 6 || Character.getType(i10) == 28 || Character.getType(i10) == 8 || Character.getType(i10) == 19;
    }

    private void d0(Canvas canvas, p1.b bVar, int i10, float f10) {
        float f11;
        PointF pointF = bVar.f32532l;
        PointF pointF2 = bVar.f32533m;
        float e10 = l.e();
        float f12 = (i10 * bVar.f32526f * e10) + (pointF == null ? 0.0f : (bVar.f32526f * e10) + pointF.y);
        float f13 = pointF == null ? 0.0f : pointF.x;
        float f14 = pointF2 != null ? pointF2.x : 0.0f;
        int i11 = c.f33686a[bVar.f32524d.ordinal()];
        if (i11 != 1) {
            if (i11 == 2) {
                f11 = f13 + f14;
            } else {
                if (i11 != 3) {
                    return;
                }
                f11 = f13 + (f14 / 2.0f);
                f10 /= 2.0f;
            }
            f13 = f11 - f10;
        }
        canvas.translate(f13, f12);
    }

    private List e0(String str, float f10, p1.c cVar, float f11, float f12, boolean z10) {
        float measureText;
        float f13 = 0.0f;
        int i10 = 0;
        int i11 = 0;
        boolean z11 = false;
        float f14 = 0.0f;
        int i12 = 0;
        float f15 = 0.0f;
        for (int i13 = 0; i13 < str.length(); i13++) {
            char charAt = str.charAt(i13);
            if (z10) {
                p1.d dVar = (p1.d) this.N.c().e(p1.d.c(charAt, cVar.a(), cVar.c()));
                if (dVar != null) {
                    measureText = ((float) dVar.b()) * f11 * l.e();
                }
            } else {
                measureText = this.G.measureText(str.substring(i13, i13 + 1));
            }
            float f16 = measureText + f12;
            if (charAt == ' ') {
                z11 = true;
                f15 = f16;
            } else if (z11) {
                i12 = i13;
                f14 = f16;
                z11 = false;
            } else {
                f14 += f16;
            }
            f13 += f16;
            if (f10 > 0.0f && f13 >= f10 && charAt != ' ') {
                i10++;
                d Y = Y(i10);
                if (i12 == i11) {
                    Y.c(str.substring(i11, i13).trim(), (f13 - f16) - ((r9.length() - r7.length()) * f15));
                    i11 = i13;
                    i12 = i11;
                    f13 = f16;
                    f14 = f13;
                } else {
                    Y.c(str.substring(i11, i12 - 1).trim(), ((f13 - f14) - ((r7.length() - r13.length()) * f15)) - f15);
                    f13 = f14;
                    i11 = i12;
                }
            }
        }
        if (f13 > 0.0f) {
            i10++;
            Y(i10).c(str.substring(i11), f13);
        }
        return this.K.subList(0, i10);
    }

    @Override // s1.b, m1.e
    public void c(RectF rectF, Matrix matrix, boolean z10) {
        super.c(rectF, matrix, z10);
        rectF.set(0.0f, 0.0f, this.N.b().width(), this.N.b().height());
    }

    @Override // s1.b, p1.f
    public void g(Object obj, x1.c cVar) {
        n1.a aVar;
        super.g(obj, cVar);
        if (obj == x.f30005a) {
            n1.a aVar2 = this.P;
            if (aVar2 != null) {
                G(aVar2);
            }
            if (cVar == null) {
                this.P = null;
                return;
            }
            q qVar = new q(cVar);
            this.P = qVar;
            qVar.a(this);
            aVar = this.P;
        } else if (obj == x.f30006b) {
            n1.a aVar3 = this.R;
            if (aVar3 != null) {
                G(aVar3);
            }
            if (cVar == null) {
                this.R = null;
                return;
            }
            q qVar2 = new q(cVar);
            this.R = qVar2;
            qVar2.a(this);
            aVar = this.R;
        } else if (obj == x.f30023s) {
            n1.a aVar4 = this.T;
            if (aVar4 != null) {
                G(aVar4);
            }
            if (cVar == null) {
                this.T = null;
                return;
            }
            q qVar3 = new q(cVar);
            this.T = qVar3;
            qVar3.a(this);
            aVar = this.T;
        } else if (obj == x.f30024t) {
            n1.a aVar5 = this.V;
            if (aVar5 != null) {
                G(aVar5);
            }
            if (cVar == null) {
                this.V = null;
                return;
            }
            q qVar4 = new q(cVar);
            this.V = qVar4;
            qVar4.a(this);
            aVar = this.V;
        } else if (obj == x.F) {
            n1.a aVar6 = this.W;
            if (aVar6 != null) {
                G(aVar6);
            }
            if (cVar == null) {
                this.W = null;
                return;
            }
            q qVar5 = new q(cVar);
            this.W = qVar5;
            qVar5.a(this);
            aVar = this.W;
        } else {
            if (obj != x.M) {
                if (obj == x.O) {
                    this.L.q(cVar);
                    return;
                }
                return;
            }
            n1.a aVar7 = this.X;
            if (aVar7 != null) {
                G(aVar7);
            }
            if (cVar == null) {
                this.X = null;
                return;
            }
            q qVar6 = new q(cVar);
            this.X = qVar6;
            qVar6.a(this);
            aVar = this.X;
        }
        i(aVar);
    }

    @Override // s1.b
    void t(Canvas canvas, Matrix matrix, int i10) {
        p1.b bVar = (p1.b) this.L.h();
        p1.c cVar = (p1.c) this.N.g().get(bVar.f32522b);
        if (cVar == null) {
            return;
        }
        canvas.save();
        canvas.concat(matrix);
        P(bVar, i10);
        if (this.M.e1()) {
            X(bVar, matrix, cVar, canvas);
        } else {
            W(bVar, cVar, canvas);
        }
        canvas.restore();
    }
}
