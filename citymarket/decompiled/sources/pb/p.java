package pb;

import hc.y;

/* loaded from: classes3.dex */
public class p extends l {

    /* renamed from: a0, reason: collision with root package name */
    private final ic.c f32823a0 = new ic.c();

    @Override // pb.l
    protected final void K(ic.c cVar, ic.d dVar, ic.a aVar) {
        this.f32797n.d();
        if (cVar.f29468a == y.f28838c) {
            this.f32793j.j("http://www.w3.org/TR/1999/REC-xml-names-19990114", "ElementXMLNSPrefix", new Object[]{cVar.f29470c}, (short) 2);
        }
        int length = dVar.getLength();
        for (int i10 = 0; i10 < length; i10++) {
            String a10 = dVar.a(i10);
            String r10 = dVar.r(i10);
            String str = y.f28838c;
            if (r10 == str || (r10 == y.f28836a && a10 == str)) {
                String a11 = this.f32792i.a(dVar.e(i10));
                if (r10 == str && a10 == str) {
                    this.f32793j.j("http://www.w3.org/TR/1999/REC-xml-names-19990114", "CantBindXMLNS", new Object[]{dVar.c(i10)}, (short) 2);
                }
                if (a11 == ic.b.f29467b) {
                    this.f32793j.j("http://www.w3.org/TR/1999/REC-xml-names-19990114", "CantBindXMLNS", new Object[]{dVar.c(i10)}, (short) 2);
                }
                if (a10 == y.f28837b) {
                    if (a11 != ic.b.f29466a) {
                        this.f32793j.j("http://www.w3.org/TR/1999/REC-xml-names-19990114", "CantBindXML", new Object[]{dVar.c(i10)}, (short) 2);
                    }
                } else if (a11 == ic.b.f29466a) {
                    this.f32793j.j("http://www.w3.org/TR/1999/REC-xml-names-19990114", "CantBindXML", new Object[]{dVar.c(i10)}, (short) 2);
                }
                String str2 = a10 != str ? a10 : y.f28836a;
                if (a11 != y.f28836a || a10 == str) {
                    ic.b bVar = this.f32797n;
                    if (a11.length() == 0) {
                        a11 = null;
                    }
                    bVar.g(str2, a11);
                } else {
                    this.f32793j.j("http://www.w3.org/TR/1999/REC-xml-names-19990114", "EmptyPrefixedAttName", new Object[]{dVar.c(i10)}, (short) 2);
                }
            }
        }
        String str3 = cVar.f29468a;
        if (str3 == null) {
            str3 = y.f28836a;
        }
        String e10 = this.f32797n.e(str3);
        cVar.f29471d = e10;
        if (cVar.f29468a == null && e10 != null) {
            cVar.f29468a = y.f28836a;
        }
        String str4 = cVar.f29468a;
        if (str4 != null && e10 == null) {
            this.f32793j.j("http://www.w3.org/TR/1999/REC-xml-names-19990114", "ElementPrefixUnbound", new Object[]{str4, cVar.f29470c}, (short) 2);
        }
        for (int i11 = 0; i11 < length; i11++) {
            dVar.s(i11, this.f32823a0);
            ic.c cVar2 = this.f32823a0;
            String str5 = cVar2.f29468a;
            if (str5 == null) {
                str5 = y.f28836a;
            }
            String str6 = cVar2.f29470c;
            String str7 = y.f28838c;
            if (str6 == str7) {
                cVar2.f29471d = this.f32797n.e(str7);
            } else if (str5 != y.f28836a) {
                cVar2.f29471d = this.f32797n.e(str5);
                if (this.f32823a0.f29471d == null) {
                    this.f32793j.j("http://www.w3.org/TR/1999/REC-xml-names-19990114", "AttributePrefixUnbound", new Object[]{cVar.f29470c, str6, str5}, (short) 2);
                }
            }
            dVar.n(i11, this.f32823a0);
        }
        int length2 = dVar.getLength();
        for (int i12 = 0; i12 < length2 - 1; i12++) {
            String d10 = dVar.d(i12);
            if (d10 != null && d10 != ic.b.f29467b) {
                String a12 = dVar.a(i12);
                for (int i13 = i12 + 1; i13 < length2; i13++) {
                    String a13 = dVar.a(i13);
                    String d11 = dVar.d(i13);
                    if (a12 == a13 && d10 == d11) {
                        this.f32793j.j("http://www.w3.org/TR/1999/REC-xml-names-19990114", "AttributeNSNotUnique", new Object[]{cVar.f29470c, a12, d10}, (short) 2);
                    }
                }
            }
        }
    }

    @Override // pb.l
    protected void t(ic.c cVar, ic.a aVar, boolean z10) {
        String str = cVar.f29468a;
        if (str == null) {
            str = y.f28836a;
        }
        String e10 = this.f32797n.e(str);
        cVar.f29471d = e10;
        if (e10 != null) {
            cVar.f29468a = str;
        }
        ic.g gVar = this.f32799p;
        if (gVar != null && !z10) {
            gVar.y(cVar, aVar);
        }
        this.f32797n.c();
    }
}
