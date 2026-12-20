package ob;

import hc.u;
import hc.x;
import java.io.CharConversionException;
import java.io.EOFException;
import ob.h;
import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes3.dex */
public class i extends h {

    /* renamed from: w0, reason: collision with root package name */
    private static final String[] f32210w0 = {"http://apache.org/xml/features/nonvalidating/load-external-dtd", "http://apache.org/xml/features/disallow-doctype-decl"};

    /* renamed from: x0, reason: collision with root package name */
    private static final Boolean[] f32211x0 = {Boolean.TRUE, Boolean.FALSE};

    /* renamed from: y0, reason: collision with root package name */
    private static final String[] f32212y0 = {"http://apache.org/xml/properties/internal/dtd-scanner", "http://apache.org/xml/properties/internal/validation-manager", "http://apache.org/xml/properties/internal/namespace-context"};

    /* renamed from: z0, reason: collision with root package name */
    private static final Object[] f32213z0 = {null, null, null};

    /* renamed from: d0, reason: collision with root package name */
    protected kc.e f32214d0;

    /* renamed from: e0, reason: collision with root package name */
    protected ub.c f32215e0;

    /* renamed from: f0, reason: collision with root package name */
    protected boolean f32216f0;

    /* renamed from: g0, reason: collision with root package name */
    protected String f32217g0;

    /* renamed from: h0, reason: collision with root package name */
    protected String f32218h0;

    /* renamed from: i0, reason: collision with root package name */
    protected String f32219i0;

    /* renamed from: m0, reason: collision with root package name */
    protected boolean f32223m0;

    /* renamed from: j0, reason: collision with root package name */
    protected ic.b f32220j0 = new hc.k();

    /* renamed from: k0, reason: collision with root package name */
    protected boolean f32221k0 = true;

    /* renamed from: l0, reason: collision with root package name */
    protected boolean f32222l0 = false;

    /* renamed from: n0, reason: collision with root package name */
    protected final h.a f32224n0 = new e();

    /* renamed from: o0, reason: collision with root package name */
    protected final h.a f32225o0 = new c();

    /* renamed from: p0, reason: collision with root package name */
    protected final h.a f32226p0 = new b();

    /* renamed from: q0, reason: collision with root package name */
    protected final h.a f32227q0 = new d();

    /* renamed from: r0, reason: collision with root package name */
    private final String[] f32228r0 = new String[3];

    /* renamed from: s0, reason: collision with root package name */
    private final ic.j f32229s0 = new ic.j();

    /* renamed from: t0, reason: collision with root package name */
    private final x f32230t0 = new x();

    /* renamed from: u0, reason: collision with root package name */
    private kc.k f32231u0 = null;

    /* renamed from: v0, reason: collision with root package name */
    private final pb.i f32232v0 = new pb.i(null, null, null, null, null);

    protected class a extends h.c {
        protected a() {
            super();
        }

        @Override // ob.h.c
        protected boolean b() {
            i.this.h0(12);
            i iVar = i.this;
            iVar.g0(iVar.f32227q0);
            return true;
        }

        @Override // ob.h.c
        protected void c(EOFException eOFException) {
            i.this.A("PrematureEOF", null);
        }

        @Override // ob.h.c
        protected boolean d() {
            if (!i.this.f32369h.C("DOCTYPE")) {
                return false;
            }
            i.this.h0(4);
            return true;
        }

        @Override // ob.h.c
        protected boolean e() {
            i iVar = i.this;
            if (iVar.H != null && !iVar.f32223m0 && !iVar.f32222l0 && (iVar.f32362a || iVar.f32221k0)) {
                iVar.e0();
                f();
                if (!i.this.d0()) {
                    return false;
                }
            } else if (!iVar.c0()) {
                return false;
            }
            i.this.h0(12);
            i iVar2 = i.this;
            iVar2.g0(iVar2.f32227q0);
            return true;
        }

        protected void f() {
            i.this.f32232v0.m(null, null, i.this.f32368g.z().e(), null);
            i.this.f32232v0.p(i.this.N.f29470c);
            i iVar = i.this;
            kc.k c10 = iVar.H.c(iVar.f32232v0);
            if (c10 != null) {
                i iVar2 = i.this;
                iVar2.f32217g0 = iVar2.N.f29470c;
                iVar2.f32218h0 = c10.e();
                i.this.f32219i0 = c10.f();
                i iVar3 = i.this;
                ic.g gVar = iVar3.f32206z;
                if (gVar != null) {
                    gVar.D(iVar3.f32217g0, iVar3.f32218h0, iVar3.f32219i0, null);
                }
                try {
                    ub.c cVar = i.this.f32215e0;
                    if (cVar != null && cVar.b()) {
                        i.this.f32214d0.h(null);
                        i iVar4 = i.this;
                        iVar4.f32368g.Q(iVar4);
                    }
                    i.this.f32214d0.h(c10);
                    while (i.this.f32214d0.l(true)) {
                    }
                    i iVar42 = i.this;
                    iVar42.f32368g.Q(iVar42);
                } catch (Throwable th) {
                    i iVar5 = i.this;
                    iVar5.f32368g.Q(iVar5);
                    throw th;
                }
            }
        }
    }

    protected final class b implements h.a {
        protected b() {
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x0008 A[ADDED_TO_REGION, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:35:0x00d2 A[Catch: all -> 0x0044, CharConversionException -> 0x0047, c -> 0x004b, EOFException -> 0x0173, TryCatch #3 {CharConversionException -> 0x0047, blocks: (B:4:0x0009, B:5:0x0011, B:70:0x0014, B:71:0x0043, B:6:0x004f, B:19:0x0057, B:20:0x0067, B:23:0x0072, B:24:0x00a7, B:26:0x00ab, B:29:0x00bd, B:33:0x00cc, B:35:0x00d2, B:37:0x00de, B:38:0x00e5, B:40:0x00f8, B:41:0x0105, B:43:0x0110, B:45:0x0117, B:47:0x0155, B:48:0x011d, B:50:0x0123, B:52:0x012c, B:55:0x0140, B:57:0x014a, B:60:0x0153, B:63:0x00af, B:65:0x00b3), top: B:3:0x0009, outer: #1 }] */
        /* JADX WARN: Removed duplicated region for block: B:9:0x0169 A[SYNTHETIC] */
        @Override // ob.h.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean a(boolean z10) {
            ub.c cVar;
            boolean z11;
            i iVar;
            i iVar2;
            l lVar;
            i.this.f32368g.Q(null);
            while (true) {
                boolean z12 = false;
                try {
                    try {
                        try {
                            i iVar3 = i.this;
                            switch (iVar3.C) {
                                case 17:
                                    if ((!iVar3.f32362a && !iVar3.f32221k0) || ((cVar = iVar3.f32215e0) != null && cVar.b())) {
                                        z11 = false;
                                        iVar = i.this;
                                        if (!iVar.f32214d0.p(true, iVar.F, !iVar.E && z11)) {
                                            if (!i.this.f32369h.z(93)) {
                                                i.this.A("EXPECTED_SQUARE_BRACKET_TO_CLOSE_INTERNAL_SUBSET", null);
                                            }
                                            i.this.f32369h.B();
                                            if (!i.this.f32369h.z(62)) {
                                                i iVar4 = i.this;
                                                iVar4.A("DoctypedeclUnterminated", new Object[]{iVar4.f32217g0});
                                            }
                                            i iVar5 = i.this;
                                            iVar5.B--;
                                            if (iVar5.f32219i0 == null) {
                                                if (iVar5.f32231u0 == null) {
                                                    i iVar6 = i.this;
                                                    iVar6.G = iVar6.f32368g.G() && !i.this.F;
                                                    break;
                                                } else {
                                                    i iVar7 = i.this;
                                                    iVar7.G = !iVar7.F;
                                                    if (!z11) {
                                                        break;
                                                    } else {
                                                        iVar7.f32214d0.h(iVar7.f32231u0);
                                                        i.this.f32231u0 = null;
                                                        i.this.h0(19);
                                                    }
                                                }
                                            } else {
                                                iVar5.G = !iVar5.F;
                                                if (!z11) {
                                                    break;
                                                } else {
                                                    iVar5.h0(18);
                                                }
                                            }
                                        }
                                        if (z10 && !z12) {
                                            i iVar8 = i.this;
                                            iVar8.f32368g.Q(iVar8);
                                            return true;
                                        }
                                    }
                                    z11 = true;
                                    iVar = i.this;
                                    if (!iVar.f32214d0.p(true, iVar.F, !iVar.E && z11)) {
                                    }
                                    if (z10) {
                                    }
                                    break;
                                case 18:
                                    pb.i iVar9 = iVar3.f32232v0;
                                    i iVar10 = i.this;
                                    iVar9.m(iVar10.f32218h0, iVar10.f32219i0, null, null);
                                    i.this.f32232v0.p(i.this.f32217g0);
                                    i iVar11 = i.this;
                                    i.this.f32214d0.h(iVar11.f32368g.a(iVar11.f32232v0));
                                    i.this.h0(19);
                                    z12 = true;
                                    if (z10) {
                                    }
                                    break;
                                case 19:
                                    if (!iVar3.f32214d0.l(true)) {
                                        i.this.h0(5);
                                        i iVar12 = i.this;
                                        iVar12.g0(iVar12.f32225o0);
                                        iVar2 = i.this;
                                        lVar = iVar2.f32368g;
                                        break;
                                    }
                                    if (z10) {
                                    }
                                    break;
                                default:
                                    StringBuilder sb2 = new StringBuilder();
                                    sb2.append("DTDDispatcher#dispatch: scanner state=");
                                    sb2.append(i.this.C);
                                    sb2.append(" (");
                                    i iVar13 = i.this;
                                    sb2.append(iVar13.T(iVar13.C));
                                    sb2.append(PolyshapeWriter.KEY_ARG_END);
                                    throw new ic.k(sb2.toString());
                            }
                        } catch (CharConversionException e10) {
                            i.this.f32367f.k("http://www.w3.org/TR/1998/REC-xml-19980210", "CharConversionFailure", null, (short) 2, e10);
                            i iVar14 = i.this;
                            iVar14.f32368g.Q(iVar14);
                            return false;
                        }
                    } catch (EOFException unused) {
                        i.this.A("PrematureEOF", null);
                        i iVar142 = i.this;
                        iVar142.f32368g.Q(iVar142);
                        return false;
                    } catch (sb.c e11) {
                        i.this.f32367f.k(e11.b(), e11.c(), e11.a(), (short) 2, e11);
                        i iVar1422 = i.this;
                        iVar1422.f32368g.Q(iVar1422);
                        return false;
                    }
                } catch (Throwable th) {
                    i iVar15 = i.this;
                    iVar15.f32368g.Q(iVar15);
                    throw th;
                }
            }
            i.this.h0(5);
            i iVar16 = i.this;
            iVar16.g0(iVar16.f32225o0);
            iVar2 = i.this;
            lVar = iVar2.f32368g;
            lVar.Q(iVar2);
            i iVar17 = i.this;
            iVar17.f32368g.Q(iVar17);
            return true;
        }
    }

    protected final class c implements h.a {
        protected c() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:53:0x00a9, code lost:
        
            r8.f32235a.h0(18);
            r9 = r8.f32235a;
            r9.g0(r9.f32226p0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:67:0x00d7, code lost:
        
            r9 = r8.f32235a;
            r9.f32214d0.h(r9.f32231u0);
            r8.f32235a.f32231u0 = null;
            r8.f32235a.h0(19);
            r9 = r8.f32235a;
            r9.g0(r9.f32226p0);
         */
        /* JADX WARN: Removed duplicated region for block: B:20:0x0000 A[ADDED_TO_REGION, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:8:0x01af A[SYNTHETIC] */
        @Override // ob.h.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean a(boolean z10) {
            String str;
            i iVar;
            i iVar2;
            ub.c cVar;
            ub.c cVar2;
            boolean z11;
            while (true) {
                try {
                    i iVar3 = i.this;
                    switch (iVar3.C) {
                        case 1:
                            iVar3.B++;
                            str = "MarkupNotRecognizedInProlog";
                            if (iVar3.f32369h.z(33)) {
                                if (!i.this.f32369h.z(45)) {
                                    if (!i.this.f32369h.C("DOCTYPE")) {
                                        iVar = i.this;
                                        iVar.A(str, null);
                                        z11 = false;
                                        if (z10 && !z11) {
                                            if (z10) {
                                                if (i.this.f32369h.n() != 60) {
                                                    i.this.A("RootElementRequired", null);
                                                }
                                                i.this.h0(6);
                                                i iVar4 = i.this;
                                                iVar4.g0(iVar4.M);
                                                break;
                                            }
                                        }
                                    } else {
                                        i.this.h0(4);
                                    }
                                } else {
                                    if (!i.this.f32369h.z(45)) {
                                        i.this.A("InvalidCommentStart", null);
                                    }
                                    i.this.h0(2);
                                }
                                z11 = true;
                                if (z10) {
                                }
                            } else {
                                i iVar5 = i.this;
                                if (iVar5.w(iVar5.f32369h.k())) {
                                    i.this.h0(6);
                                    i iVar6 = i.this;
                                    iVar6.g0(iVar6.M);
                                    break;
                                } else if (i.this.f32369h.z(63)) {
                                    i.this.h0(3);
                                    z11 = true;
                                    if (z10) {
                                    }
                                } else {
                                    i iVar7 = i.this;
                                    if (iVar7.x(iVar7.f32369h.k())) {
                                        i.this.h0(6);
                                        i iVar8 = i.this;
                                        iVar8.g0(iVar8.M);
                                        break;
                                    } else {
                                        iVar = i.this;
                                        iVar.A(str, null);
                                        z11 = false;
                                        if (z10) {
                                        }
                                    }
                                }
                            }
                            break;
                        case 2:
                            iVar3.Y();
                            iVar2 = i.this;
                            iVar2.h0(5);
                            z11 = false;
                            if (z10) {
                            }
                            break;
                        case 3:
                            iVar3.H();
                            iVar2 = i.this;
                            iVar2.h0(5);
                            z11 = false;
                            if (z10) {
                            }
                            break;
                        case 4:
                            if (iVar3.f32222l0) {
                                iVar3.A("DoctypeNotAllowed", null);
                            }
                            i iVar9 = i.this;
                            if (iVar9.f32223m0) {
                                iVar9.A("AlreadySeenDoctype", null);
                            }
                            i iVar10 = i.this;
                            iVar10.f32223m0 = true;
                            if (iVar10.n0()) {
                                i.this.h0(17);
                                i iVar11 = i.this;
                                iVar11.g0(iVar11.f32226p0);
                                break;
                            } else {
                                i iVar12 = i.this;
                                if (iVar12.f32219i0 != null) {
                                    iVar12.G = !iVar12.F;
                                    if ((iVar12.f32362a || iVar12.f32221k0) && ((cVar2 = iVar12.f32215e0) == null || !cVar2.b())) {
                                    }
                                } else if (iVar12.f32231u0 != null) {
                                    i iVar13 = i.this;
                                    iVar13.G = !iVar13.F;
                                    if ((iVar13.f32362a || iVar13.f32221k0) && ((cVar = iVar13.f32215e0) == null || !cVar.b())) {
                                    }
                                }
                                i.this.f32214d0.h(null);
                                iVar2 = i.this;
                                iVar2.h0(5);
                                z11 = false;
                                if (z10) {
                                }
                            }
                            break;
                        case 5:
                            iVar3.f32369h.B();
                            if (i.this.f32369h.z(60)) {
                                i.this.h0(1);
                            } else if (i.this.f32369h.z(38)) {
                                i.this.h0(8);
                            } else {
                                i.this.h0(7);
                            }
                            z11 = true;
                            if (z10) {
                            }
                            break;
                        case 6:
                        default:
                            z11 = false;
                            if (z10) {
                            }
                            break;
                        case 7:
                            iVar3.A("ContentIllegalInProlog", null);
                            i.this.f32369h.n();
                        case 8:
                            iVar = i.this;
                            str = "ReferenceIllegalInProlog";
                            iVar.A(str, null);
                            z11 = false;
                            if (z10) {
                            }
                            break;
                    }
                    return true;
                } catch (CharConversionException e10) {
                    i.this.f32367f.k("http://www.w3.org/TR/1998/REC-xml-19980210", "CharConversionFailure", null, (short) 2, e10);
                    return false;
                } catch (EOFException unused) {
                    i.this.A("PrematureEOF", null);
                    return false;
                } catch (sb.c e11) {
                    i.this.f32367f.k(e11.b(), e11.c(), e11.a(), (short) 2, e11);
                    return false;
                }
            }
        }
    }

    protected final class d implements h.a {
        protected d() {
        }

        @Override // ob.h.a
        public boolean a(boolean z10) {
            i iVar;
            i iVar2;
            while (true) {
                boolean z11 = false;
                try {
                    i iVar3 = i.this;
                    int i10 = iVar3.C;
                    if (i10 != 1) {
                        if (i10 == 2) {
                            if (!iVar3.f32369h.C("--")) {
                                i.this.A("InvalidCommentStart", null);
                            }
                            i.this.Y();
                            iVar2 = i.this;
                        } else if (i10 == 3) {
                            iVar3.H();
                            iVar2 = i.this;
                        } else if (i10 != 7) {
                            if (i10 == 8) {
                                iVar3.A("ReferenceIllegalInTrailingMisc", null);
                                iVar2 = i.this;
                            } else if (i10 == 12) {
                                iVar3.f32369h.B();
                                if (i.this.f32369h.z(60)) {
                                    i.this.h0(1);
                                } else {
                                    i.this.h0(7);
                                }
                                z11 = true;
                            } else if (i10 == 14) {
                                return false;
                            }
                        } else {
                            if (iVar3.f32369h.k() == -1) {
                                i.this.h0(14);
                                return false;
                            }
                            i.this.A("ContentIllegalInTrailingMisc", null);
                            i.this.f32369h.n();
                            iVar2 = i.this;
                        }
                        iVar2.h0(12);
                    } else {
                        iVar3.B++;
                        if (iVar3.f32369h.z(63)) {
                            i.this.h0(3);
                        } else if (i.this.f32369h.z(33)) {
                            i.this.h0(2);
                        } else if (i.this.f32369h.z(47)) {
                            i.this.A("MarkupNotRecognizedInMisc", null);
                        } else {
                            i iVar4 = i.this;
                            if (iVar4.w(iVar4.f32369h.k())) {
                                i.this.A("MarkupNotRecognizedInMisc", null);
                                i.this.c0();
                                iVar = i.this;
                            } else {
                                i iVar5 = i.this;
                                if (iVar5.x(iVar5.f32369h.k())) {
                                    i.this.A("MarkupNotRecognizedInMisc", null);
                                    i.this.c0();
                                    iVar = i.this;
                                } else {
                                    i.this.A("MarkupNotRecognizedInMisc", null);
                                }
                            }
                            iVar.h0(7);
                        }
                        z11 = true;
                    }
                    if (!z10 && !z11) {
                        return true;
                    }
                } catch (sb.c e10) {
                    i.this.f32367f.k(e10.b(), e10.c(), e10.a(), (short) 2, e10);
                    return false;
                } catch (CharConversionException e11) {
                    i.this.f32367f.k("http://www.w3.org/TR/1998/REC-xml-19980210", "CharConversionFailure", null, (short) 2, e11);
                    return false;
                } catch (EOFException unused) {
                    i iVar6 = i.this;
                    if (iVar6.B != 0) {
                        iVar6.A("PrematureEOF", null);
                        return false;
                    }
                    iVar6.h0(14);
                    return false;
                }
            }
        }
    }

    protected final class e implements h.a {
        protected e() {
        }

        @Override // ob.h.a
        public boolean a(boolean z10) {
            i.this.h0(5);
            i iVar = i.this;
            iVar.g0(iVar.f32225o0);
            try {
                if (i.this.f32369h.C("<?xml")) {
                    i iVar2 = i.this;
                    iVar2.B++;
                    if (u.i(iVar2.f32369h.k())) {
                        i.this.f32230t0.a();
                        i.this.f32230t0.h("xml");
                        if (i.this.f32363b) {
                            while (u.g(i.this.f32369h.k())) {
                                i.this.f32230t0.f((char) i.this.f32369h.n());
                            }
                        } else {
                            while (u.i(i.this.f32369h.k())) {
                                i.this.f32230t0.f((char) i.this.f32369h.n());
                            }
                        }
                        i iVar3 = i.this;
                        String b10 = iVar3.f32366e.b(iVar3.f32230t0.f29472a, i.this.f32230t0.f29473b, i.this.f32230t0.f29474c);
                        i iVar4 = i.this;
                        iVar4.I(b10, iVar4.f32229s0);
                    } else {
                        i.this.f0(false);
                    }
                }
                i.this.f32368g.f32261x.f32320r = true;
                return true;
            } catch (EOFException unused) {
                i.this.A("PrematureEOF", null);
                return false;
            } catch (sb.c e10) {
                i.this.f32367f.k(e10.b(), e10.c(), e10.a(), (short) 2, e10);
                return false;
            } catch (CharConversionException e11) {
                i.this.f32367f.k("http://www.w3.org/TR/1998/REC-xml-19980210", "CharConversionFailure", null, (short) 2, e11);
                return false;
            }
        }
    }

    @Override // ob.h, kc.a
    public Object F(String str) {
        int i10 = 0;
        while (true) {
            String[] strArr = f32212y0;
            if (i10 >= strArr.length) {
                return super.F(str);
            }
            if (strArr[i10].equals(str)) {
                return f32213z0[i10];
            }
            i10++;
        }
    }

    @Override // ob.h, kc.a
    public String[] M() {
        String[] M = super.M();
        int length = M != null ? M.length : 0;
        String[] strArr = f32212y0;
        String[] strArr2 = new String[strArr.length + length];
        if (M != null) {
            System.arraycopy(M, 0, strArr2, 0, M.length);
        }
        System.arraycopy(strArr, 0, strArr2, length, strArr.length);
        return strArr2;
    }

    @Override // ob.h, kc.a
    public String[] N() {
        String[] N = super.N();
        int length = N != null ? N.length : 0;
        String[] strArr = f32210w0;
        String[] strArr2 = new String[strArr.length + length];
        if (N != null) {
            System.arraycopy(N, 0, strArr2, 0, N.length);
        }
        System.arraycopy(strArr, 0, strArr2, length, strArr.length);
        return strArr2;
    }

    @Override // ob.h
    protected h.a S() {
        return new a();
    }

    @Override // ob.h
    protected String T(int i10) {
        if (i10 == 0) {
            return "SCANNER_STATE_XML_DECL";
        }
        if (i10 == 5) {
            return "SCANNER_STATE_PROLOG";
        }
        if (i10 == 12) {
            return "SCANNER_STATE_TRAILING_MISC";
        }
        switch (i10) {
            case 17:
                return "SCANNER_STATE_DTD_INTERNAL_DECLS";
            case 18:
                return "SCANNER_STATE_DTD_EXTERNAL";
            case 19:
                return "SCANNER_STATE_DTD_EXTERNAL_DECLS";
            default:
                return super.T(i10);
        }
    }

    @Override // ob.h, ob.q, ob.k
    public void a(String str, ic.a aVar) {
        super.a(str, aVar);
        if (this.f32206z == null || !str.equals("[xml]")) {
            return;
        }
        this.f32206z.a0(null);
    }

    @Override // ob.h, ob.q, kc.a
    public void b(String str, Object obj) {
        super.b(str, obj);
        if (str.startsWith("http://apache.org/xml/properties/")) {
            int length = str.length() - 33;
            if (length == 20 && str.endsWith("internal/dtd-scanner")) {
                this.f32214d0 = (kc.e) obj;
            }
            if (length == 26 && str.endsWith("internal/namespace-context") && obj != null) {
                this.f32220j0 = (ic.b) obj;
            }
        }
    }

    @Override // ob.h, ob.q, ob.k
    public void e(String str, ic.i iVar, String str2, ic.a aVar) {
        super.e(str, iVar, str2, aVar);
        if (!str.equals("[xml]") && this.f32369h.i()) {
            h0(16);
        }
        if (this.f32206z == null || !str.equals("[xml]")) {
            return;
        }
        this.f32206z.W(this.f32369h, str2, this.f32220j0, null);
    }

    @Override // ob.h, ob.q, kc.a
    public void f(String str, boolean z10) {
        super.f(str, z10);
        if (str.startsWith("http://apache.org/xml/features/")) {
            int length = str.length() - 31;
            if (length == 31 && str.endsWith("nonvalidating/load-external-dtd")) {
                this.f32221k0 = z10;
            } else if (length == 21 && str.endsWith("disallow-doctype-decl")) {
                this.f32222l0 = z10;
            }
        }
    }

    @Override // kc.g
    public void h(kc.k kVar) {
        this.f32368g.Q(this);
        this.f32368g.V(kVar);
    }

    @Override // ob.h, kc.a
    public Boolean n(String str) {
        int i10 = 0;
        while (true) {
            String[] strArr = f32210w0;
            if (i10 >= strArr.length) {
                return super.n(str);
            }
            if (strArr[i10].equals(str)) {
                return f32211x0[i10];
            }
            i10++;
        }
    }

    protected boolean n0() {
        if (!this.f32369h.B()) {
            A("MSG_SPACE_REQUIRED_BEFORE_ROOT_ELEMENT_TYPE_IN_DOCTYPEDECL", null);
        }
        String s10 = this.f32369h.s();
        this.f32217g0 = s10;
        if (s10 == null) {
            A("MSG_ROOT_ELEMENT_TYPE_REQUIRED", null);
        }
        if (this.f32369h.B()) {
            G(this.f32228r0, false);
            String[] strArr = this.f32228r0;
            this.f32219i0 = strArr[0];
            this.f32218h0 = strArr[1];
            this.f32369h.B();
        }
        boolean z10 = this.f32219i0 != null;
        this.E = z10;
        if (!z10 && this.H != null) {
            this.f32232v0.m(null, null, this.f32368g.z().e(), null);
            this.f32232v0.p(this.f32217g0);
            kc.k c10 = this.H.c(this.f32232v0);
            this.f32231u0 = c10;
            this.E = c10 != null;
        }
        ic.g gVar = this.f32206z;
        if (gVar != null) {
            kc.k kVar = this.f32231u0;
            if (kVar == null) {
                gVar.D(this.f32217g0, this.f32218h0, this.f32219i0, null);
            } else {
                gVar.D(this.f32217g0, kVar.e(), this.f32231u0.f(), null);
            }
        }
        if (this.f32369h.z(91)) {
            return true;
        }
        this.f32369h.B();
        if (!this.f32369h.z(62)) {
            A("DoctypedeclUnterminated", new Object[]{this.f32217g0});
        }
        this.B--;
        return false;
    }

    @Override // ob.h, ob.q, kc.a
    public void r(kc.b bVar) {
        super.r(bVar);
        this.f32217g0 = null;
        this.f32218h0 = null;
        this.f32219i0 = null;
        this.f32223m0 = false;
        this.f32216f0 = false;
        this.f32231u0 = null;
        if (this.f32365d) {
            try {
                this.f32221k0 = bVar.e("http://apache.org/xml/features/nonvalidating/load-external-dtd");
            } catch (kc.c unused) {
                this.f32221k0 = true;
            }
            try {
                this.f32222l0 = bVar.e("http://apache.org/xml/features/disallow-doctype-decl");
            } catch (kc.c unused2) {
                this.f32222l0 = false;
            }
            this.f32214d0 = (kc.e) bVar.a("http://apache.org/xml/properties/internal/dtd-scanner");
            try {
                this.f32215e0 = (ub.c) bVar.a("http://apache.org/xml/properties/internal/validation-manager");
            } catch (kc.c unused3) {
                this.f32215e0 = null;
            }
            try {
                this.f32220j0 = (ic.b) bVar.a("http://apache.org/xml/properties/internal/namespace-context");
            } catch (kc.c unused4) {
            }
            if (this.f32220j0 == null) {
                this.f32220j0 = new hc.k();
            }
        }
        this.f32220j0.reset();
        h0(0);
        g0(this.f32224n0);
    }
}
