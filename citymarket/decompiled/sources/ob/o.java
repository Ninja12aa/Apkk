package ob;

import hc.t;
import hc.y;
import ob.h;
import ob.i;

/* loaded from: classes3.dex */
public class o extends i {
    protected boolean A0;
    protected boolean B0;
    private pb.m C0;
    private boolean D0;

    protected final class a extends i.a {
        protected a() {
            super();
        }

        private void g() {
            if (o.this.C0 == null) {
                o.this.A0 = true;
                return;
            }
            if (o.this.C0.j()) {
                return;
            }
            o oVar = o.this;
            oVar.A0 = true;
            oVar.B0 = oVar.C0.validate();
            kc.h P = o.this.C0.P();
            ic.g q10 = o.this.C0.q();
            P.i(q10);
            if (q10 != null) {
                q10.B(P);
            }
            o.this.C0.B(null);
            o.this.C0.i(null);
        }

        @Override // ob.i.a, ob.h.c
        protected boolean e() {
            o oVar = o.this;
            if (oVar.H == null || oVar.f32223m0 || oVar.f32222l0 || !(oVar.f32362a || oVar.f32221k0)) {
                g();
                if (!o.this.c0()) {
                    return false;
                }
            } else {
                oVar.e0();
                f();
                g();
                if (!o.this.d0()) {
                    return false;
                }
            }
            o.this.h0(12);
            o oVar2 = o.this;
            oVar2.g0(oVar2.f32227q0);
            return true;
        }
    }

    @Override // ob.i, ob.h
    protected h.a S() {
        return new a();
    }

    @Override // ob.h
    protected int a0() {
        this.J.b(this.N);
        if (!this.f32369h.C(this.N.f29470c)) {
            A("ETagRequired", new Object[]{this.N.f29470c});
        }
        this.f32369h.B();
        if (!this.f32369h.z(62)) {
            A("ETagUnterminated", new Object[]{this.N.f29470c});
        }
        int i10 = this.B - 2;
        this.B = i10;
        if (i10 < this.A[this.f32370i - 1]) {
            A("ElementEntityMismatch", new Object[]{this.I.f29470c});
        }
        ic.g gVar = this.f32206z;
        if (gVar != null) {
            gVar.y(this.N, null);
            if (this.A0) {
                this.f32220j0.c();
            }
        }
        return this.B;
    }

    @Override // ob.h
    protected boolean c0() {
        boolean z10;
        ic.c u10;
        this.f32369h.u(this.N);
        String str = this.N.f29470c;
        if (this.A0) {
            this.f32220j0.d();
            if (this.C == 6 && this.B0) {
                this.f32367f.j("http://www.w3.org/TR/1998/REC-xml-19980210", "MSG_GRAMMAR_NOT_FOUND", new Object[]{str}, (short) 1);
                String str2 = this.f32217g0;
                if (str2 == null || !str2.equals(str)) {
                    this.f32367f.j("http://www.w3.org/TR/1998/REC-xml-19980210", "RootElementTypeMustMatchDoctypedecl", new Object[]{this.f32217g0, str}, (short) 1);
                }
            }
        }
        this.I = this.J.c(this.N);
        this.P.f();
        while (true) {
            boolean B = this.f32369h.B();
            int k10 = this.f32369h.k();
            if (k10 == 62) {
                this.f32369h.n();
                z10 = false;
                break;
            }
            if (k10 == 47) {
                this.f32369h.n();
                if (!this.f32369h.z(62)) {
                    A("ElementUnterminated", new Object[]{str});
                }
                z10 = true;
            } else {
                if (!w(k10) || !B) {
                    A("ElementUnterminated", new Object[]{str});
                }
                p0(this.P);
            }
        }
        if (this.A0) {
            ic.c cVar = this.N;
            if (cVar.f29468a == y.f28838c) {
                this.f32367f.j("http://www.w3.org/TR/1999/REC-xml-names-19990114", "ElementXMLNSPrefix", new Object[]{cVar.f29470c}, (short) 2);
            }
            ic.c cVar2 = this.N;
            String str3 = cVar2.f29468a;
            if (str3 == null) {
                str3 = y.f28836a;
            }
            cVar2.f29471d = this.f32220j0.e(str3);
            ic.c cVar3 = this.I;
            ic.c cVar4 = this.N;
            cVar3.f29471d = cVar4.f29471d;
            if (cVar4.f29468a == null && cVar4.f29471d != null) {
                String str4 = y.f28836a;
                cVar4.f29468a = str4;
                cVar3.f29468a = str4;
            }
            String str5 = cVar4.f29468a;
            if (str5 != null && cVar4.f29471d == null) {
                this.f32367f.j("http://www.w3.org/TR/1999/REC-xml-names-19990114", "ElementPrefixUnbound", new Object[]{str5, cVar4.f29470c}, (short) 2);
            }
            int length = this.P.getLength();
            for (int i10 = 0; i10 < length; i10++) {
                this.P.s(i10, this.O);
                String str6 = this.O.f29468a;
                if (str6 == null) {
                    str6 = y.f28836a;
                }
                String e10 = this.f32220j0.e(str6);
                ic.c cVar5 = this.O;
                String str7 = cVar5.f29471d;
                if ((str7 == null || str7 != e10) && str6 != y.f28836a) {
                    cVar5.f29471d = e10;
                    if (e10 == null) {
                        this.f32367f.j("http://www.w3.org/TR/1999/REC-xml-names-19990114", "AttributePrefixUnbound", new Object[]{this.N.f29470c, cVar5.f29470c, str6}, (short) 2);
                    }
                    this.P.P(i10, e10);
                }
            }
            if (length > 1 && (u10 = this.P.u()) != null) {
                String str8 = u10.f29471d;
                if (str8 != null) {
                    this.f32367f.j("http://www.w3.org/TR/1999/REC-xml-names-19990114", "AttributeNSNotUnique", new Object[]{this.N.f29470c, u10.f29469b, str8}, (short) 2);
                } else {
                    this.f32367f.j("http://www.w3.org/TR/1999/REC-xml-names-19990114", "AttributeNotUnique", new Object[]{this.N.f29470c, u10.f29470c}, (short) 2);
                }
            }
        }
        ic.g gVar = this.f32206z;
        if (gVar != null) {
            if (z10) {
                int i11 = this.B - 1;
                this.B = i11;
                if (i11 < this.A[this.f32370i - 1]) {
                    A("ElementEntityMismatch", new Object[]{this.I.f29470c});
                }
                this.f32206z.Y(this.N, this.P, null);
                if (this.A0) {
                    this.f32220j0.c();
                }
                this.J.b(this.N);
            } else {
                gVar.I(this.N, this.P, null);
            }
        }
        return z10;
    }

    @Override // ob.h
    protected boolean d0() {
        boolean z10;
        ic.c u10;
        String str = this.N.f29470c;
        if (this.A0) {
            this.f32220j0.d();
            if (this.C == 6 && this.B0) {
                this.f32367f.j("http://www.w3.org/TR/1998/REC-xml-19980210", "MSG_GRAMMAR_NOT_FOUND", new Object[]{str}, (short) 1);
                String str2 = this.f32217g0;
                if (str2 == null || !str2.equals(str)) {
                    this.f32367f.j("http://www.w3.org/TR/1998/REC-xml-19980210", "RootElementTypeMustMatchDoctypedecl", new Object[]{this.f32217g0, str}, (short) 1);
                }
            }
        }
        this.I = this.J.c(this.N);
        this.P.f();
        while (true) {
            int k10 = this.f32369h.k();
            if (k10 == 62) {
                this.f32369h.n();
                z10 = false;
                break;
            }
            if (k10 == 47) {
                this.f32369h.n();
                if (!this.f32369h.z(62)) {
                    A("ElementUnterminated", new Object[]{str});
                }
                z10 = true;
            } else {
                if (!w(k10) || !this.D0) {
                    A("ElementUnterminated", new Object[]{str});
                }
                p0(this.P);
                this.D0 = this.f32369h.B();
            }
        }
        if (this.A0) {
            ic.c cVar = this.N;
            if (cVar.f29468a == y.f28838c) {
                this.f32367f.j("http://www.w3.org/TR/1999/REC-xml-names-19990114", "ElementXMLNSPrefix", new Object[]{cVar.f29470c}, (short) 2);
            }
            ic.c cVar2 = this.N;
            String str3 = cVar2.f29468a;
            if (str3 == null) {
                str3 = y.f28836a;
            }
            cVar2.f29471d = this.f32220j0.e(str3);
            ic.c cVar3 = this.I;
            ic.c cVar4 = this.N;
            cVar3.f29471d = cVar4.f29471d;
            if (cVar4.f29468a == null && cVar4.f29471d != null) {
                String str4 = y.f28836a;
                cVar4.f29468a = str4;
                cVar3.f29468a = str4;
            }
            String str5 = cVar4.f29468a;
            if (str5 != null && cVar4.f29471d == null) {
                this.f32367f.j("http://www.w3.org/TR/1999/REC-xml-names-19990114", "ElementPrefixUnbound", new Object[]{str5, cVar4.f29470c}, (short) 2);
            }
            int length = this.P.getLength();
            for (int i10 = 0; i10 < length; i10++) {
                this.P.s(i10, this.O);
                String str6 = this.O.f29468a;
                if (str6 == null) {
                    str6 = y.f28836a;
                }
                String e10 = this.f32220j0.e(str6);
                ic.c cVar5 = this.O;
                String str7 = cVar5.f29471d;
                if ((str7 == null || str7 != e10) && str6 != y.f28836a) {
                    cVar5.f29471d = e10;
                    if (e10 == null) {
                        this.f32367f.j("http://www.w3.org/TR/1999/REC-xml-names-19990114", "AttributePrefixUnbound", new Object[]{this.N.f29470c, cVar5.f29470c, str6}, (short) 2);
                    }
                    this.P.P(i10, e10);
                }
            }
            if (length > 1 && (u10 = this.P.u()) != null) {
                String str8 = u10.f29471d;
                if (str8 != null) {
                    this.f32367f.j("http://www.w3.org/TR/1999/REC-xml-names-19990114", "AttributeNSNotUnique", new Object[]{this.N.f29470c, u10.f29469b, str8}, (short) 2);
                } else {
                    this.f32367f.j("http://www.w3.org/TR/1999/REC-xml-names-19990114", "AttributeNotUnique", new Object[]{this.N.f29470c, u10.f29470c}, (short) 2);
                }
            }
        }
        ic.g gVar = this.f32206z;
        if (gVar != null) {
            if (z10) {
                int i11 = this.B - 1;
                this.B = i11;
                if (i11 < this.A[this.f32370i - 1]) {
                    A("ElementEntityMismatch", new Object[]{this.I.f29470c});
                }
                this.f32206z.Y(this.N, this.P, null);
                if (this.A0) {
                    this.f32220j0.c();
                }
                this.J.b(this.N);
            } else {
                gVar.I(this.N, this.P, null);
            }
        }
        return z10;
    }

    @Override // ob.h
    protected void e0() {
        this.f32369h.u(this.N);
        this.D0 = this.f32369h.B();
    }

    protected void p0(t tVar) {
        int i10;
        String e10;
        this.f32369h.u(this.O);
        this.f32369h.B();
        if (!this.f32369h.z(61)) {
            A("EqRequiredInAttribute", new Object[]{this.I.f29470c, this.O.f29470c});
        }
        this.f32369h.B();
        if (this.A0) {
            i10 = tVar.getLength();
            tVar.t(this.O, y.f28840e, null);
        } else {
            int length = tVar.getLength();
            int o10 = tVar.o(this.O, y.f28840e, null);
            if (length == tVar.getLength()) {
                A("AttributeNotUnique", new Object[]{this.I.f29470c, this.O.f29470c});
            }
            i10 = o10;
        }
        boolean C = C(this.Q, this.R, this.O.f29470c, this.G, this.I.f29470c);
        String jVar = this.Q.toString();
        tVar.h(i10, jVar);
        if (!C) {
            tVar.q(i10, this.R.toString());
        }
        tVar.g(i10, true);
        if (this.A0) {
            ic.c cVar = this.O;
            String str = cVar.f29469b;
            String str2 = cVar.f29468a;
            String str3 = str2 != null ? str2 : y.f28836a;
            String str4 = y.f28838c;
            if (str3 == str4 || (str3 == y.f28836a && str == str4)) {
                String a10 = this.f32366e.a(jVar);
                if (str3 == str4 && str == str4) {
                    this.f32367f.j("http://www.w3.org/TR/1999/REC-xml-names-19990114", "CantBindXMLNS", new Object[]{this.O}, (short) 2);
                }
                if (a10 == ic.b.f29467b) {
                    this.f32367f.j("http://www.w3.org/TR/1999/REC-xml-names-19990114", "CantBindXMLNS", new Object[]{this.O}, (short) 2);
                }
                if (str == y.f28837b) {
                    if (a10 != ic.b.f29466a) {
                        this.f32367f.j("http://www.w3.org/TR/1999/REC-xml-names-19990114", "CantBindXML", new Object[]{this.O}, (short) 2);
                    }
                } else if (a10 == ic.b.f29466a) {
                    this.f32367f.j("http://www.w3.org/TR/1999/REC-xml-names-19990114", "CantBindXML", new Object[]{this.O}, (short) 2);
                }
                String str5 = str != str4 ? str : y.f28836a;
                if (a10 == y.f28836a && str != str4) {
                    this.f32367f.j("http://www.w3.org/TR/1999/REC-xml-names-19990114", "EmptyPrefixedAttName", new Object[]{this.O}, (short) 2);
                }
                this.f32220j0.g(str5, a10.length() != 0 ? a10 : null);
                e10 = this.f32220j0.e(str4);
            } else if (str2 == null) {
                return;
            } else {
                e10 = this.f32220j0.e(str2);
            }
            tVar.P(i10, e10);
        }
    }

    public void q0(pb.m mVar) {
        this.C0 = mVar;
    }

    @Override // ob.i, ob.h, ob.q, kc.a
    public void r(kc.b bVar) {
        super.r(bVar);
        this.B0 = false;
        this.A0 = false;
    }
}
