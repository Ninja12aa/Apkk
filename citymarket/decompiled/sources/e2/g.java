package e2;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Picture;
import android.graphics.RectF;
import com.google.api.client.http.HttpStatusCodes;
import e2.b;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.apache.commons.io.IOUtils;

/* loaded from: classes.dex */
public class g {

    /* renamed from: g, reason: collision with root package name */
    private static boolean f26670g = true;

    /* renamed from: a, reason: collision with root package name */
    private f0 f26671a = null;

    /* renamed from: b, reason: collision with root package name */
    private String f26672b = "";

    /* renamed from: c, reason: collision with root package name */
    private String f26673c = "";

    /* renamed from: d, reason: collision with root package name */
    private float f26674d = 96.0f;

    /* renamed from: e, reason: collision with root package name */
    private b.r f26675e = new b.r();

    /* renamed from: f, reason: collision with root package name */
    private Map f26676f = new HashMap();

    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f26677a;

        static {
            int[] iArr = new int[d1.values().length];
            f26677a = iArr;
            try {
                iArr[d1.px.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f26677a[d1.em.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f26677a[d1.ex.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f26677a[d1.in.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f26677a[d1.cm.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f26677a[d1.mm.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f26677a[d1.pt.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f26677a[d1.pc.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f26677a[d1.percent.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    static class a0 extends z {
        a0() {
        }

        @Override // e2.g.z, e2.g.n0
        String n() {
            return "polygon";
        }
    }

    static abstract class a1 extends y0 {

        /* renamed from: o, reason: collision with root package name */
        List f26678o;

        /* renamed from: p, reason: collision with root package name */
        List f26679p;

        /* renamed from: q, reason: collision with root package name */
        List f26680q;

        /* renamed from: r, reason: collision with root package name */
        List f26681r;

        a1() {
        }
    }

    static class b {

        /* renamed from: a, reason: collision with root package name */
        float f26682a;

        /* renamed from: b, reason: collision with root package name */
        float f26683b;

        /* renamed from: c, reason: collision with root package name */
        float f26684c;

        /* renamed from: d, reason: collision with root package name */
        float f26685d;

        b(float f10, float f11, float f12, float f13) {
            this.f26682a = f10;
            this.f26683b = f11;
            this.f26684c = f12;
            this.f26685d = f13;
        }

        static b a(float f10, float f11, float f12, float f13) {
            return new b(f10, f11, f12 - f10, f13 - f11);
        }

        float b() {
            return this.f26682a + this.f26684c;
        }

        float c() {
            return this.f26683b + this.f26685d;
        }

        RectF d() {
            return new RectF(this.f26682a, this.f26683b, b(), c());
        }

        void e(b bVar) {
            float f10 = bVar.f26682a;
            if (f10 < this.f26682a) {
                this.f26682a = f10;
            }
            float f11 = bVar.f26683b;
            if (f11 < this.f26683b) {
                this.f26683b = f11;
            }
            if (bVar.b() > b()) {
                this.f26684c = bVar.b() - this.f26682a;
            }
            if (bVar.c() > c()) {
                this.f26685d = bVar.c() - this.f26683b;
            }
        }

        public String toString() {
            return "[" + this.f26682a + " " + this.f26683b + " " + this.f26684c + " " + this.f26685d + "]";
        }

        b(b bVar) {
            this.f26682a = bVar.f26682a;
            this.f26683b = bVar.f26683b;
            this.f26684c = bVar.f26684c;
            this.f26685d = bVar.f26685d;
        }
    }

    static class b0 extends l {

        /* renamed from: o, reason: collision with root package name */
        p f26686o;

        /* renamed from: p, reason: collision with root package name */
        p f26687p;

        /* renamed from: q, reason: collision with root package name */
        p f26688q;

        /* renamed from: r, reason: collision with root package name */
        p f26689r;

        /* renamed from: s, reason: collision with root package name */
        p f26690s;

        /* renamed from: t, reason: collision with root package name */
        p f26691t;

        b0() {
        }

        @Override // e2.g.n0
        String n() {
            return "rect";
        }
    }

    interface b1 {
    }

    static class c {

        /* renamed from: a, reason: collision with root package name */
        p f26692a;

        /* renamed from: b, reason: collision with root package name */
        p f26693b;

        /* renamed from: c, reason: collision with root package name */
        p f26694c;

        /* renamed from: d, reason: collision with root package name */
        p f26695d;

        c(p pVar, p pVar2, p pVar3, p pVar4) {
            this.f26692a = pVar;
            this.f26693b = pVar2;
            this.f26694c = pVar3;
            this.f26695d = pVar4;
        }
    }

    static class c0 extends l0 implements j0 {
        c0() {
        }

        @Override // e2.g.j0
        public List a() {
            return Collections.emptyList();
        }

        @Override // e2.g.j0
        public void b(n0 n0Var) {
        }

        @Override // e2.g.n0
        String n() {
            return "solidColor";
        }
    }

    static class c1 extends n0 implements x0 {

        /* renamed from: c, reason: collision with root package name */
        String f26696c;

        /* renamed from: d, reason: collision with root package name */
        private b1 f26697d;

        c1(String str) {
            this.f26696c = str;
        }

        @Override // e2.g.x0
        public b1 g() {
            return this.f26697d;
        }

        public String toString() {
            return "TextChild: '" + this.f26696c + "'";
        }
    }

    static class d extends l {

        /* renamed from: o, reason: collision with root package name */
        p f26698o;

        /* renamed from: p, reason: collision with root package name */
        p f26699p;

        /* renamed from: q, reason: collision with root package name */
        p f26700q;

        d() {
        }

        @Override // e2.g.n0
        String n() {
            return "circle";
        }
    }

    static class d0 extends l0 implements j0 {

        /* renamed from: h, reason: collision with root package name */
        Float f26701h;

        d0() {
        }

        @Override // e2.g.j0
        public List a() {
            return Collections.emptyList();
        }

        @Override // e2.g.j0
        public void b(n0 n0Var) {
        }

        @Override // e2.g.n0
        String n() {
            return "stop";
        }
    }

    enum d1 {
        px,
        em,
        ex,
        in,
        cm,
        mm,
        pt,
        pc,
        percent
    }

    static class e extends m implements t {

        /* renamed from: p, reason: collision with root package name */
        Boolean f26712p;

        e() {
        }

        @Override // e2.g.m, e2.g.n0
        String n() {
            return "clipPath";
        }
    }

    static class e0 implements Cloneable {
        Boolean A;
        Boolean B;
        o0 C;
        Float D;
        String E;
        a F;
        String G;
        o0 H;
        Float I;
        o0 J;
        Float K;
        i L;
        e M;

        /* renamed from: a, reason: collision with root package name */
        long f26713a = 0;

        /* renamed from: b, reason: collision with root package name */
        o0 f26714b;

        /* renamed from: c, reason: collision with root package name */
        a f26715c;

        /* renamed from: d, reason: collision with root package name */
        Float f26716d;

        /* renamed from: e, reason: collision with root package name */
        o0 f26717e;

        /* renamed from: f, reason: collision with root package name */
        Float f26718f;

        /* renamed from: g, reason: collision with root package name */
        p f26719g;

        /* renamed from: h, reason: collision with root package name */
        c f26720h;

        /* renamed from: i, reason: collision with root package name */
        d f26721i;

        /* renamed from: j, reason: collision with root package name */
        Float f26722j;

        /* renamed from: k, reason: collision with root package name */
        p[] f26723k;

        /* renamed from: l, reason: collision with root package name */
        p f26724l;

        /* renamed from: m, reason: collision with root package name */
        Float f26725m;

        /* renamed from: n, reason: collision with root package name */
        f f26726n;

        /* renamed from: o, reason: collision with root package name */
        List f26727o;

        /* renamed from: p, reason: collision with root package name */
        p f26728p;

        /* renamed from: q, reason: collision with root package name */
        Integer f26729q;

        /* renamed from: r, reason: collision with root package name */
        b f26730r;

        /* renamed from: s, reason: collision with root package name */
        EnumC0197g f26731s;

        /* renamed from: t, reason: collision with root package name */
        h f26732t;

        /* renamed from: u, reason: collision with root package name */
        f f26733u;

        /* renamed from: v, reason: collision with root package name */
        Boolean f26734v;

        /* renamed from: w, reason: collision with root package name */
        c f26735w;

        /* renamed from: x, reason: collision with root package name */
        String f26736x;

        /* renamed from: y, reason: collision with root package name */
        String f26737y;

        /* renamed from: z, reason: collision with root package name */
        String f26738z;

        public enum a {
            NonZero,
            EvenOdd
        }

        public enum b {
            Normal,
            Italic,
            Oblique
        }

        public enum c {
            Butt,
            Round,
            Square
        }

        public enum d {
            Miter,
            Round,
            Bevel
        }

        public enum e {
            auto,
            optimizeQuality,
            optimizeSpeed
        }

        public enum f {
            Start,
            Middle,
            End
        }

        /* renamed from: e2.g$e0$g, reason: collision with other inner class name */
        public enum EnumC0197g {
            None,
            Underline,
            Overline,
            LineThrough,
            Blink
        }

        public enum h {
            LTR,
            RTL
        }

        public enum i {
            None,
            NonScalingStroke
        }

        e0() {
        }

        static e0 a() {
            e0 e0Var = new e0();
            e0Var.f26713a = -1L;
            f fVar = f.f26779b;
            e0Var.f26714b = fVar;
            a aVar = a.NonZero;
            e0Var.f26715c = aVar;
            Float valueOf = Float.valueOf(1.0f);
            e0Var.f26716d = valueOf;
            e0Var.f26717e = null;
            e0Var.f26718f = valueOf;
            e0Var.f26719g = new p(1.0f);
            e0Var.f26720h = c.Butt;
            e0Var.f26721i = d.Miter;
            e0Var.f26722j = Float.valueOf(4.0f);
            e0Var.f26723k = null;
            e0Var.f26724l = new p(0.0f);
            e0Var.f26725m = valueOf;
            e0Var.f26726n = fVar;
            e0Var.f26727o = null;
            e0Var.f26728p = new p(12.0f, d1.pt);
            e0Var.f26729q = Integer.valueOf(HttpStatusCodes.STATUS_CODE_BAD_REQUEST);
            e0Var.f26730r = b.Normal;
            e0Var.f26731s = EnumC0197g.None;
            e0Var.f26732t = h.LTR;
            e0Var.f26733u = f.Start;
            Boolean bool = Boolean.TRUE;
            e0Var.f26734v = bool;
            e0Var.f26735w = null;
            e0Var.f26736x = null;
            e0Var.f26737y = null;
            e0Var.f26738z = null;
            e0Var.A = bool;
            e0Var.B = bool;
            e0Var.C = fVar;
            e0Var.D = valueOf;
            e0Var.E = null;
            e0Var.F = aVar;
            e0Var.G = null;
            e0Var.H = null;
            e0Var.I = valueOf;
            e0Var.J = null;
            e0Var.K = valueOf;
            e0Var.L = i.None;
            e0Var.M = e.auto;
            return e0Var;
        }

        void b(boolean z10) {
            Boolean bool = Boolean.TRUE;
            this.A = bool;
            if (!z10) {
                bool = Boolean.FALSE;
            }
            this.f26734v = bool;
            this.f26735w = null;
            this.E = null;
            this.f26725m = Float.valueOf(1.0f);
            this.C = f.f26779b;
            this.D = Float.valueOf(1.0f);
            this.G = null;
            this.H = null;
            this.I = Float.valueOf(1.0f);
            this.J = null;
            this.K = Float.valueOf(1.0f);
            this.L = i.None;
        }

        protected Object clone() {
            e0 e0Var = (e0) super.clone();
            p[] pVarArr = this.f26723k;
            if (pVarArr != null) {
                e0Var.f26723k = (p[]) pVarArr.clone();
            }
            return e0Var;
        }
    }

    static class e1 extends m {

        /* renamed from: p, reason: collision with root package name */
        String f26774p;

        /* renamed from: q, reason: collision with root package name */
        p f26775q;

        /* renamed from: r, reason: collision with root package name */
        p f26776r;

        /* renamed from: s, reason: collision with root package name */
        p f26777s;

        /* renamed from: t, reason: collision with root package name */
        p f26778t;

        e1() {
        }

        @Override // e2.g.m, e2.g.n0
        String n() {
            return "use";
        }
    }

    static class f extends o0 {

        /* renamed from: b, reason: collision with root package name */
        static final f f26779b = new f(-16777216);

        /* renamed from: c, reason: collision with root package name */
        static final f f26780c = new f(0);

        /* renamed from: a, reason: collision with root package name */
        int f26781a;

        f(int i10) {
            this.f26781a = i10;
        }

        public String toString() {
            return String.format("#%08x", Integer.valueOf(this.f26781a));
        }
    }

    static class f0 extends r0 {

        /* renamed from: q, reason: collision with root package name */
        p f26782q;

        /* renamed from: r, reason: collision with root package name */
        p f26783r;

        /* renamed from: s, reason: collision with root package name */
        p f26784s;

        /* renamed from: t, reason: collision with root package name */
        p f26785t;

        /* renamed from: u, reason: collision with root package name */
        public String f26786u;

        f0() {
        }

        @Override // e2.g.n0
        String n() {
            return "svg";
        }
    }

    static class f1 extends r0 implements t {
        f1() {
        }

        @Override // e2.g.n0
        String n() {
            return "view";
        }
    }

    /* renamed from: e2.g$g, reason: collision with other inner class name */
    static class C0198g extends o0 {

        /* renamed from: a, reason: collision with root package name */
        private static C0198g f26787a = new C0198g();

        private C0198g() {
        }

        static C0198g a() {
            return f26787a;
        }
    }

    interface g0 {
        Set c();

        void d(Set set);

        String e();

        void f(Set set);

        Set getRequiredFeatures();

        void h(Set set);

        void i(String str);

        void k(Set set);

        Set l();

        Set m();
    }

    static class h extends m implements t {
        h() {
        }

        @Override // e2.g.m, e2.g.n0
        String n() {
            return "defs";
        }
    }

    static abstract class h0 extends k0 implements j0, g0 {

        /* renamed from: i, reason: collision with root package name */
        List f26788i = new ArrayList();

        /* renamed from: j, reason: collision with root package name */
        Set f26789j = null;

        /* renamed from: k, reason: collision with root package name */
        String f26790k = null;

        /* renamed from: l, reason: collision with root package name */
        Set f26791l = null;

        /* renamed from: m, reason: collision with root package name */
        Set f26792m = null;

        /* renamed from: n, reason: collision with root package name */
        Set f26793n = null;

        h0() {
        }

        @Override // e2.g.j0
        public List a() {
            return this.f26788i;
        }

        @Override // e2.g.j0
        public void b(n0 n0Var) {
            this.f26788i.add(n0Var);
        }

        @Override // e2.g.g0
        public Set c() {
            return null;
        }

        @Override // e2.g.g0
        public void d(Set set) {
            this.f26792m = set;
        }

        @Override // e2.g.g0
        public String e() {
            return this.f26790k;
        }

        @Override // e2.g.g0
        public void f(Set set) {
            this.f26793n = set;
        }

        @Override // e2.g.g0
        public Set getRequiredFeatures() {
            return this.f26789j;
        }

        @Override // e2.g.g0
        public void h(Set set) {
            this.f26789j = set;
        }

        @Override // e2.g.g0
        public void i(String str) {
            this.f26790k = str;
        }

        @Override // e2.g.g0
        public void k(Set set) {
            this.f26791l = set;
        }

        @Override // e2.g.g0
        public Set l() {
            return this.f26792m;
        }

        @Override // e2.g.g0
        public Set m() {
            return this.f26793n;
        }
    }

    static class i extends l {

        /* renamed from: o, reason: collision with root package name */
        p f26794o;

        /* renamed from: p, reason: collision with root package name */
        p f26795p;

        /* renamed from: q, reason: collision with root package name */
        p f26796q;

        /* renamed from: r, reason: collision with root package name */
        p f26797r;

        i() {
        }

        @Override // e2.g.n0
        String n() {
            return "ellipse";
        }
    }

    static abstract class i0 extends k0 implements g0 {

        /* renamed from: i, reason: collision with root package name */
        Set f26798i = null;

        /* renamed from: j, reason: collision with root package name */
        String f26799j = null;

        /* renamed from: k, reason: collision with root package name */
        Set f26800k = null;

        /* renamed from: l, reason: collision with root package name */
        Set f26801l = null;

        /* renamed from: m, reason: collision with root package name */
        Set f26802m = null;

        i0() {
        }

        @Override // e2.g.g0
        public Set c() {
            return this.f26800k;
        }

        @Override // e2.g.g0
        public void d(Set set) {
            this.f26801l = set;
        }

        @Override // e2.g.g0
        public String e() {
            return this.f26799j;
        }

        @Override // e2.g.g0
        public void f(Set set) {
            this.f26802m = set;
        }

        @Override // e2.g.g0
        public Set getRequiredFeatures() {
            return this.f26798i;
        }

        @Override // e2.g.g0
        public void h(Set set) {
            this.f26798i = set;
        }

        @Override // e2.g.g0
        public void i(String str) {
            this.f26799j = str;
        }

        @Override // e2.g.g0
        public void k(Set set) {
            this.f26800k = set;
        }

        @Override // e2.g.g0
        public Set l() {
            return this.f26801l;
        }

        @Override // e2.g.g0
        public Set m() {
            return this.f26802m;
        }
    }

    static abstract class j extends l0 implements j0 {

        /* renamed from: h, reason: collision with root package name */
        List f26803h = new ArrayList();

        /* renamed from: i, reason: collision with root package name */
        Boolean f26804i;

        /* renamed from: j, reason: collision with root package name */
        Matrix f26805j;

        /* renamed from: k, reason: collision with root package name */
        k f26806k;

        /* renamed from: l, reason: collision with root package name */
        String f26807l;

        j() {
        }

        @Override // e2.g.j0
        public List a() {
            return this.f26803h;
        }

        @Override // e2.g.j0
        public void b(n0 n0Var) {
            if (n0Var instanceof d0) {
                this.f26803h.add(n0Var);
                return;
            }
            throw new e2.j("Gradient elements cannot contain " + n0Var + " elements.");
        }
    }

    interface j0 {
        List a();

        void b(n0 n0Var);
    }

    enum k {
        pad,
        reflect,
        repeat
    }

    static abstract class k0 extends l0 {

        /* renamed from: h, reason: collision with root package name */
        b f26812h = null;

        k0() {
        }
    }

    static abstract class l extends i0 implements n {

        /* renamed from: n, reason: collision with root package name */
        Matrix f26813n;

        l() {
        }

        @Override // e2.g.n
        public void j(Matrix matrix) {
            this.f26813n = matrix;
        }
    }

    static abstract class l0 extends n0 {

        /* renamed from: c, reason: collision with root package name */
        String f26814c = null;

        /* renamed from: d, reason: collision with root package name */
        Boolean f26815d = null;

        /* renamed from: e, reason: collision with root package name */
        e0 f26816e = null;

        /* renamed from: f, reason: collision with root package name */
        e0 f26817f = null;

        /* renamed from: g, reason: collision with root package name */
        List f26818g = null;

        l0() {
        }

        public String toString() {
            return n();
        }
    }

    static class m extends h0 implements n {

        /* renamed from: o, reason: collision with root package name */
        Matrix f26819o;

        m() {
        }

        @Override // e2.g.n
        public void j(Matrix matrix) {
            this.f26819o = matrix;
        }

        @Override // e2.g.n0
        String n() {
            return "group";
        }
    }

    static class m0 extends j {

        /* renamed from: m, reason: collision with root package name */
        p f26820m;

        /* renamed from: n, reason: collision with root package name */
        p f26821n;

        /* renamed from: o, reason: collision with root package name */
        p f26822o;

        /* renamed from: p, reason: collision with root package name */
        p f26823p;

        m0() {
        }

        @Override // e2.g.n0
        String n() {
            return "linearGradient";
        }
    }

    interface n {
        void j(Matrix matrix);
    }

    static class n0 {

        /* renamed from: a, reason: collision with root package name */
        g f26824a;

        /* renamed from: b, reason: collision with root package name */
        j0 f26825b;

        n0() {
        }

        abstract String n();
    }

    static class o extends p0 implements n {

        /* renamed from: p, reason: collision with root package name */
        String f26826p;

        /* renamed from: q, reason: collision with root package name */
        p f26827q;

        /* renamed from: r, reason: collision with root package name */
        p f26828r;

        /* renamed from: s, reason: collision with root package name */
        p f26829s;

        /* renamed from: t, reason: collision with root package name */
        p f26830t;

        /* renamed from: u, reason: collision with root package name */
        Matrix f26831u;

        o() {
        }

        @Override // e2.g.n
        public void j(Matrix matrix) {
            this.f26831u = matrix;
        }

        @Override // e2.g.n0
        String n() {
            return "image";
        }
    }

    static abstract class o0 implements Cloneable {
        o0() {
        }
    }

    static class p implements Cloneable {

        /* renamed from: a, reason: collision with root package name */
        float f26832a;

        /* renamed from: b, reason: collision with root package name */
        d1 f26833b;

        p(float f10) {
            this.f26832a = f10;
            this.f26833b = d1.px;
        }

        float a() {
            return this.f26832a;
        }

        float b(float f10) {
            int i10 = a.f26677a[this.f26833b.ordinal()];
            if (i10 == 1) {
                return this.f26832a;
            }
            switch (i10) {
                case 4:
                    return this.f26832a * f10;
                case 5:
                    return (this.f26832a * f10) / 2.54f;
                case 6:
                    return (this.f26832a * f10) / 25.4f;
                case 7:
                    return (this.f26832a * f10) / 72.0f;
                case 8:
                    return (this.f26832a * f10) / 6.0f;
                default:
                    return this.f26832a;
            }
        }

        float c(e2.h hVar) {
            if (this.f26833b != d1.percent) {
                return e(hVar);
            }
            b S = hVar.S();
            if (S == null) {
                return this.f26832a;
            }
            float f10 = S.f26684c;
            if (f10 == S.f26685d) {
                return (this.f26832a * f10) / 100.0f;
            }
            return (this.f26832a * ((float) (Math.sqrt((f10 * f10) + (r7 * r7)) / 1.414213562373095d))) / 100.0f;
        }

        float d(e2.h hVar, float f10) {
            return this.f26833b == d1.percent ? (this.f26832a * f10) / 100.0f : e(hVar);
        }

        float e(e2.h hVar) {
            switch (a.f26677a[this.f26833b.ordinal()]) {
                case 9:
                    b S = hVar.S();
                    if (S != null) {
                        break;
                    } else {
                        break;
                    }
            }
            return this.f26832a;
        }

        float f(e2.h hVar) {
            if (this.f26833b != d1.percent) {
                return e(hVar);
            }
            b S = hVar.S();
            return S == null ? this.f26832a : (this.f26832a * S.f26685d) / 100.0f;
        }

        boolean g() {
            return this.f26832a < 0.0f;
        }

        boolean h() {
            return this.f26832a == 0.0f;
        }

        public String toString() {
            return String.valueOf(this.f26832a) + this.f26833b;
        }

        p(float f10, d1 d1Var) {
            this.f26832a = f10;
            this.f26833b = d1Var;
        }
    }

    static abstract class p0 extends h0 {

        /* renamed from: o, reason: collision with root package name */
        e2.e f26834o = null;

        p0() {
        }
    }

    static class q extends l {

        /* renamed from: o, reason: collision with root package name */
        p f26835o;

        /* renamed from: p, reason: collision with root package name */
        p f26836p;

        /* renamed from: q, reason: collision with root package name */
        p f26837q;

        /* renamed from: r, reason: collision with root package name */
        p f26838r;

        q() {
        }

        @Override // e2.g.n0
        String n() {
            return "line";
        }
    }

    static class q0 extends j {

        /* renamed from: m, reason: collision with root package name */
        p f26839m;

        /* renamed from: n, reason: collision with root package name */
        p f26840n;

        /* renamed from: o, reason: collision with root package name */
        p f26841o;

        /* renamed from: p, reason: collision with root package name */
        p f26842p;

        /* renamed from: q, reason: collision with root package name */
        p f26843q;

        q0() {
        }

        @Override // e2.g.n0
        String n() {
            return "radialGradient";
        }
    }

    static class r extends r0 implements t {

        /* renamed from: q, reason: collision with root package name */
        boolean f26844q;

        /* renamed from: r, reason: collision with root package name */
        p f26845r;

        /* renamed from: s, reason: collision with root package name */
        p f26846s;

        /* renamed from: t, reason: collision with root package name */
        p f26847t;

        /* renamed from: u, reason: collision with root package name */
        p f26848u;

        /* renamed from: v, reason: collision with root package name */
        Float f26849v;

        r() {
        }

        @Override // e2.g.n0
        String n() {
            return "marker";
        }
    }

    static abstract class r0 extends p0 {

        /* renamed from: p, reason: collision with root package name */
        b f26850p;

        r0() {
        }
    }

    static class s extends h0 implements t {

        /* renamed from: o, reason: collision with root package name */
        Boolean f26851o;

        /* renamed from: p, reason: collision with root package name */
        Boolean f26852p;

        /* renamed from: q, reason: collision with root package name */
        p f26853q;

        /* renamed from: r, reason: collision with root package name */
        p f26854r;

        /* renamed from: s, reason: collision with root package name */
        p f26855s;

        /* renamed from: t, reason: collision with root package name */
        p f26856t;

        s() {
        }

        @Override // e2.g.n0
        String n() {
            return "mask";
        }
    }

    static class s0 extends m {
        s0() {
        }

        @Override // e2.g.m, e2.g.n0
        String n() {
            return "switch";
        }
    }

    interface t {
    }

    static class t0 extends r0 implements t {
        t0() {
        }

        @Override // e2.g.n0
        String n() {
            return "symbol";
        }
    }

    static class u extends o0 {

        /* renamed from: a, reason: collision with root package name */
        String f26857a;

        /* renamed from: b, reason: collision with root package name */
        o0 f26858b;

        u(String str, o0 o0Var) {
            this.f26857a = str;
            this.f26858b = o0Var;
        }

        public String toString() {
            return this.f26857a + " " + this.f26858b;
        }
    }

    static class u0 extends y0 implements x0 {

        /* renamed from: o, reason: collision with root package name */
        String f26859o;

        /* renamed from: p, reason: collision with root package name */
        private b1 f26860p;

        u0() {
        }

        @Override // e2.g.x0
        public b1 g() {
            return this.f26860p;
        }

        @Override // e2.g.n0
        String n() {
            return "tref";
        }

        public void o(b1 b1Var) {
            this.f26860p = b1Var;
        }
    }

    static class v extends l {

        /* renamed from: o, reason: collision with root package name */
        w f26861o;

        /* renamed from: p, reason: collision with root package name */
        Float f26862p;

        v() {
        }

        @Override // e2.g.n0
        String n() {
            return "path";
        }
    }

    static class v0 extends a1 implements x0 {

        /* renamed from: s, reason: collision with root package name */
        private b1 f26863s;

        v0() {
        }

        @Override // e2.g.x0
        public b1 g() {
            return this.f26863s;
        }

        @Override // e2.g.n0
        String n() {
            return "tspan";
        }

        public void o(b1 b1Var) {
            this.f26863s = b1Var;
        }
    }

    static class w implements x {

        /* renamed from: b, reason: collision with root package name */
        private int f26865b = 0;

        /* renamed from: d, reason: collision with root package name */
        private int f26867d = 0;

        /* renamed from: a, reason: collision with root package name */
        private byte[] f26864a = new byte[8];

        /* renamed from: c, reason: collision with root package name */
        private float[] f26866c = new float[16];

        w() {
        }

        private void f(byte b10) {
            int i10 = this.f26865b;
            byte[] bArr = this.f26864a;
            if (i10 == bArr.length) {
                byte[] bArr2 = new byte[bArr.length * 2];
                System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                this.f26864a = bArr2;
            }
            byte[] bArr3 = this.f26864a;
            int i11 = this.f26865b;
            this.f26865b = i11 + 1;
            bArr3[i11] = b10;
        }

        private void g(int i10) {
            float[] fArr = this.f26866c;
            if (fArr.length < this.f26867d + i10) {
                float[] fArr2 = new float[fArr.length * 2];
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                this.f26866c = fArr2;
            }
        }

        @Override // e2.g.x
        public void a(float f10, float f11, float f12, float f13) {
            f((byte) 3);
            g(4);
            float[] fArr = this.f26866c;
            int i10 = this.f26867d;
            fArr[i10] = f10;
            fArr[i10 + 1] = f11;
            fArr[i10 + 2] = f12;
            this.f26867d = i10 + 4;
            fArr[i10 + 3] = f13;
        }

        @Override // e2.g.x
        public void b(float f10, float f11) {
            f((byte) 0);
            g(2);
            float[] fArr = this.f26866c;
            int i10 = this.f26867d;
            fArr[i10] = f10;
            this.f26867d = i10 + 2;
            fArr[i10 + 1] = f11;
        }

        @Override // e2.g.x
        public void c(float f10, float f11, float f12, float f13, float f14, float f15) {
            f((byte) 2);
            g(6);
            float[] fArr = this.f26866c;
            int i10 = this.f26867d;
            fArr[i10] = f10;
            fArr[i10 + 1] = f11;
            fArr[i10 + 2] = f12;
            fArr[i10 + 3] = f13;
            fArr[i10 + 4] = f14;
            this.f26867d = i10 + 6;
            fArr[i10 + 5] = f15;
        }

        @Override // e2.g.x
        public void close() {
            f((byte) 8);
        }

        @Override // e2.g.x
        public void d(float f10, float f11, float f12, boolean z10, boolean z11, float f13, float f14) {
            f((byte) ((z10 ? 2 : 0) | 4 | (z11 ? 1 : 0)));
            g(5);
            float[] fArr = this.f26866c;
            int i10 = this.f26867d;
            fArr[i10] = f10;
            fArr[i10 + 1] = f11;
            fArr[i10 + 2] = f12;
            fArr[i10 + 3] = f13;
            this.f26867d = i10 + 5;
            fArr[i10 + 4] = f14;
        }

        @Override // e2.g.x
        public void e(float f10, float f11) {
            f((byte) 1);
            g(2);
            float[] fArr = this.f26866c;
            int i10 = this.f26867d;
            fArr[i10] = f10;
            this.f26867d = i10 + 2;
            fArr[i10 + 1] = f11;
        }

        void h(x xVar) {
            int i10 = 0;
            for (int i11 = 0; i11 < this.f26865b; i11++) {
                byte b10 = this.f26864a[i11];
                if (b10 == 0) {
                    float[] fArr = this.f26866c;
                    int i12 = i10 + 1;
                    float f10 = fArr[i10];
                    i10 += 2;
                    xVar.b(f10, fArr[i12]);
                } else if (b10 == 1) {
                    float[] fArr2 = this.f26866c;
                    int i13 = i10 + 1;
                    float f11 = fArr2[i10];
                    i10 += 2;
                    xVar.e(f11, fArr2[i13]);
                } else if (b10 == 2) {
                    float[] fArr3 = this.f26866c;
                    float f12 = fArr3[i10];
                    float f13 = fArr3[i10 + 1];
                    float f14 = fArr3[i10 + 2];
                    float f15 = fArr3[i10 + 3];
                    int i14 = i10 + 5;
                    float f16 = fArr3[i10 + 4];
                    i10 += 6;
                    xVar.c(f12, f13, f14, f15, f16, fArr3[i14]);
                } else if (b10 == 3) {
                    float[] fArr4 = this.f26866c;
                    float f17 = fArr4[i10];
                    float f18 = fArr4[i10 + 1];
                    int i15 = i10 + 3;
                    float f19 = fArr4[i10 + 2];
                    i10 += 4;
                    xVar.a(f17, f18, f19, fArr4[i15]);
                } else if (b10 != 8) {
                    boolean z10 = (b10 & 2) != 0;
                    boolean z11 = (b10 & 1) != 0;
                    float[] fArr5 = this.f26866c;
                    float f20 = fArr5[i10];
                    float f21 = fArr5[i10 + 1];
                    float f22 = fArr5[i10 + 2];
                    int i16 = i10 + 4;
                    float f23 = fArr5[i10 + 3];
                    i10 += 5;
                    xVar.d(f20, f21, f22, z10, z11, f23, fArr5[i16]);
                } else {
                    xVar.close();
                }
            }
        }

        boolean i() {
            return this.f26865b == 0;
        }
    }

    static class w0 extends a1 implements b1, n {

        /* renamed from: s, reason: collision with root package name */
        Matrix f26868s;

        w0() {
        }

        @Override // e2.g.n
        public void j(Matrix matrix) {
            this.f26868s = matrix;
        }

        @Override // e2.g.n0
        String n() {
            return "text";
        }
    }

    interface x {
        void a(float f10, float f11, float f12, float f13);

        void b(float f10, float f11);

        void c(float f10, float f11, float f12, float f13, float f14, float f15);

        void close();

        void d(float f10, float f11, float f12, boolean z10, boolean z11, float f13, float f14);

        void e(float f10, float f11);
    }

    interface x0 {
        b1 g();
    }

    static class y extends r0 implements t {

        /* renamed from: q, reason: collision with root package name */
        Boolean f26869q;

        /* renamed from: r, reason: collision with root package name */
        Boolean f26870r;

        /* renamed from: s, reason: collision with root package name */
        Matrix f26871s;

        /* renamed from: t, reason: collision with root package name */
        p f26872t;

        /* renamed from: u, reason: collision with root package name */
        p f26873u;

        /* renamed from: v, reason: collision with root package name */
        p f26874v;

        /* renamed from: w, reason: collision with root package name */
        p f26875w;

        /* renamed from: x, reason: collision with root package name */
        String f26876x;

        y() {
        }

        @Override // e2.g.n0
        String n() {
            return "pattern";
        }
    }

    static abstract class y0 extends h0 {
        y0() {
        }

        @Override // e2.g.h0, e2.g.j0
        public void b(n0 n0Var) {
            if (n0Var instanceof x0) {
                this.f26788i.add(n0Var);
                return;
            }
            throw new e2.j("Text content elements cannot contain " + n0Var + " elements.");
        }
    }

    static class z extends l {

        /* renamed from: o, reason: collision with root package name */
        float[] f26877o;

        z() {
        }

        @Override // e2.g.n0
        String n() {
            return "polyline";
        }
    }

    static class z0 extends y0 implements x0 {

        /* renamed from: o, reason: collision with root package name */
        String f26878o;

        /* renamed from: p, reason: collision with root package name */
        p f26879p;

        /* renamed from: q, reason: collision with root package name */
        private b1 f26880q;

        z0() {
        }

        @Override // e2.g.x0
        public b1 g() {
            return this.f26880q;
        }

        @Override // e2.g.n0
        String n() {
            return "textPath";
        }

        public void o(b1 b1Var) {
            this.f26880q = b1Var;
        }
    }

    g() {
    }

    private String c(String str) {
        String substring;
        String str2;
        String str3 = "\"";
        if (!str.startsWith("\"") || !str.endsWith("\"")) {
            str3 = "'";
            if (str.startsWith("'") && str.endsWith("'")) {
                substring = str.substring(1, str.length() - 1);
                str2 = "\\'";
            }
            return str.replace("\\\n", "").replace("\\A", IOUtils.LINE_SEPARATOR_UNIX);
        }
        substring = str.substring(1, str.length() - 1);
        str2 = "\\\"";
        str = substring.replace(str2, str3);
        return str.replace("\\\n", "").replace("\\A", IOUtils.LINE_SEPARATOR_UNIX);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private l0 f(j0 j0Var, String str) {
        l0 f10;
        l0 l0Var = (l0) j0Var;
        if (str.equals(l0Var.f26814c)) {
            return l0Var;
        }
        for (Object obj : j0Var.a()) {
            if (obj instanceof l0) {
                l0 l0Var2 = (l0) obj;
                if (str.equals(l0Var2.f26814c)) {
                    return l0Var2;
                }
                if ((obj instanceof j0) && (f10 = f((j0) obj, str)) != null) {
                    return f10;
                }
            }
        }
        return null;
    }

    static e2.i h() {
        return null;
    }

    public static g i(InputStream inputStream) {
        return new e2.k().z(inputStream, f26670g);
    }

    public static g j(Context context, int i10) {
        return k(context.getResources(), i10);
    }

    public static g k(Resources resources, int i10) {
        e2.k kVar = new e2.k();
        InputStream openRawResource = resources.openRawResource(i10);
        try {
            return kVar.z(openRawResource, f26670g);
        } finally {
            try {
                openRawResource.close();
            } catch (IOException unused) {
            }
        }
    }

    void a(b.r rVar) {
        this.f26675e.b(rVar);
    }

    void b() {
        this.f26675e.e(b.u.RenderOptions);
    }

    List d() {
        return this.f26675e.c();
    }

    public RectF e() {
        f0 f0Var = this.f26671a;
        if (f0Var == null) {
            throw new IllegalArgumentException("SVG document is empty");
        }
        b bVar = f0Var.f26850p;
        if (bVar == null) {
            return null;
        }
        return bVar.d();
    }

    l0 g(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        if (str.equals(this.f26671a.f26814c)) {
            return this.f26671a;
        }
        if (this.f26676f.containsKey(str)) {
            return (l0) this.f26676f.get(str);
        }
        l0 f10 = f(this.f26671a, str);
        this.f26676f.put(str, f10);
        return f10;
    }

    f0 l() {
        return this.f26671a;
    }

    boolean m() {
        return !this.f26675e.d();
    }

    public Picture n() {
        return p(null);
    }

    public Picture o(int i10, int i11, e2.f fVar) {
        Picture picture = new Picture();
        Canvas beginRecording = picture.beginRecording(i10, i11);
        if (fVar == null || fVar.f26669f == null) {
            fVar = fVar == null ? new e2.f() : new e2.f(fVar);
            fVar.g(0.0f, 0.0f, i10, i11);
        }
        new e2.h(beginRecording, this.f26674d).G0(this, fVar);
        picture.endRecording();
        return picture;
    }

    public Picture p(e2.f fVar) {
        p pVar;
        b bVar = (fVar == null || !fVar.e()) ? this.f26671a.f26850p : fVar.f26667d;
        if (fVar != null && fVar.f()) {
            return o((int) Math.ceil(fVar.f26669f.b()), (int) Math.ceil(fVar.f26669f.c()), fVar);
        }
        f0 f0Var = this.f26671a;
        p pVar2 = f0Var.f26784s;
        if (pVar2 != null) {
            d1 d1Var = pVar2.f26833b;
            d1 d1Var2 = d1.percent;
            if (d1Var != d1Var2 && (pVar = f0Var.f26785t) != null && pVar.f26833b != d1Var2) {
                return o((int) Math.ceil(pVar2.b(this.f26674d)), (int) Math.ceil(this.f26671a.f26785t.b(this.f26674d)), fVar);
            }
        }
        if (pVar2 != null && bVar != null) {
            return o((int) Math.ceil(pVar2.b(this.f26674d)), (int) Math.ceil((bVar.f26685d * r1) / bVar.f26684c), fVar);
        }
        p pVar3 = f0Var.f26785t;
        if (pVar3 == null || bVar == null) {
            return o(512, 512, fVar);
        }
        return o((int) Math.ceil((bVar.f26684c * r1) / bVar.f26685d), (int) Math.ceil(pVar3.b(this.f26674d)), fVar);
    }

    n0 q(String str) {
        if (str == null) {
            return null;
        }
        String c10 = c(str);
        if (c10.length() <= 1 || !c10.startsWith("#")) {
            return null;
        }
        return g(c10.substring(1));
    }

    void r(String str) {
        this.f26673c = str;
    }

    void s(f0 f0Var) {
        this.f26671a = f0Var;
    }

    void t(String str) {
        this.f26672b = str;
    }
}
