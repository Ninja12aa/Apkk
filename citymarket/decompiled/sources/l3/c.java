package l3;

import android.content.Context;
import e3.f0;
import e3.j0;
import e3.p0;
import e3.t0;
import java.util.LinkedHashMap;
import java.util.List;
import u3.g0;
import x3.v;

/* loaded from: classes.dex */
public final class c extends i {

    /* renamed from: a, reason: collision with root package name */
    public static final a f30471a = new a(null);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }

        private final void b(j0 j0Var, t3.b bVar) {
            t3.a e10 = bVar.e("Attributes");
            int length = e10.length();
            for (int i10 = 0; i10 < length; i10++) {
                t3.b M = e10.M(i10);
                if (M != null) {
                    String string = M.getString("InternalName");
                    if (string == null) {
                        string = M.getString("Name");
                    }
                    e3.d e11 = g0.f34456a.getDefinition().e(string);
                    if (e11 == null) {
                        g0.f34465j.t("Load Entity Attributes", "Attribute Definition not found for " + string);
                    } else {
                        e3.h hVar = new e3.h(e11);
                        for (String str : M.m()) {
                            hVar.b(str, M.get(str));
                        }
                        j0Var.f27142s.add(hVar);
                    }
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final t0 c(t3.b bVar) {
            t3.b c10 = bVar.c("GxObject");
            if (c10 == null) {
                throw new Exception("missing GxObject");
            }
            t3.b c11 = c10.c("Structure");
            if (c11 == null) {
                throw new Exception("missing Structure");
            }
            t3.b c12 = c10.c("Relations");
            if (c12 == null) {
                throw new Exception("missing Relations");
            }
            t0 t0Var = new t0(c10.getString("Name"));
            t0Var.l(j.c(c10));
            d(t0Var, c11);
            e(t0Var, c12);
            return t0Var;
        }

        private final void d(t0 t0Var, t3.b bVar) {
            j0 j0Var;
            List list;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            t3.a e10 = bVar.e("Levels");
            int length = e10.length();
            for (int i10 = 0; i10 < length; i10++) {
                t3.b M = e10.M(i10);
                if (M != null) {
                    String i11 = v.i(M.getString("ParentLevel"));
                    aa.k.e(i11, "parentLevel");
                    if (i11.length() == 0) {
                        j0Var = t0Var.f27214c;
                        aa.k.e(j0Var, "structureDef.Root");
                        String i12 = v.i(M.getString("Name"));
                        aa.k.e(i12, "toLowerCase(level.getString(\"Name\"))");
                        j0 j0Var2 = t0Var.f27214c;
                        aa.k.e(j0Var2, "structureDef.Root");
                        linkedHashMap.put(i12, j0Var2);
                    } else {
                        j0Var = new j0(null);
                        j0Var.h1(true);
                        String i13 = v.i(M.getString("Name"));
                        aa.k.e(i13, "toLowerCase(level.getString(\"Name\"))");
                        linkedHashMap.put(i13, j0Var);
                    }
                    b(j0Var, M);
                    j0Var.g0(M);
                    j0Var.getName();
                    j0Var.setName(M.getString("LevelName"));
                    j0Var.u1(M.getString("Description"));
                    if (i11.length() > 0) {
                        j0 j0Var3 = (j0) linkedHashMap.get(i11);
                        if (j0Var3 != null && (list = j0Var3.f27143t) != null) {
                            list.add(j0Var);
                        }
                        j0Var.w1(j0Var3);
                    }
                }
            }
        }

        private final void e(t0 t0Var, t3.b bVar) {
            t3.b c10 = bVar.c("ManyToOne");
            if (c10 == null) {
                return;
            }
            t3.a e10 = c10.e("references");
            int length = e10.length();
            for (int i10 = 0; i10 < length; i10++) {
                t3.b M = e10.M(i10);
                if (M != null) {
                    p0 f10 = f(M);
                    if (f10.a() == null || !aa.k.a(f10.a(), t0Var.getName())) {
                        t0Var.f27215d.add(f10);
                    }
                }
            }
        }

        private final p0 f(t3.b bVar) {
            String l10;
            e3.d e10;
            String l11;
            e3.d e11;
            p0 p0Var = new p0();
            p0Var.setName(bVar.getString("Name"));
            p0Var.d(bVar.getString("BusinessComponent"));
            t3.b c10 = bVar.c("ForeignKey");
            if (c10 == null) {
                return p0Var;
            }
            t3.a e12 = c10.e("KeyAttributes");
            t3.b c11 = bVar.c("InferredAttributes");
            if (c11 != null) {
                t3.a e13 = c11.e("Attributes");
                int length = e13.length();
                for (int i10 = 0; i10 < length; i10++) {
                    t3.b M = e13.M(i10);
                    if (M != null && (e11 = g0.f34456a.getDefinition().e((l11 = M.l("Name")))) != null) {
                        e11.b("AtributeSuperType", M.l("AtributeSuperType"));
                        p0Var.b().add(l11);
                    }
                }
            }
            int length2 = e12.length();
            for (int i11 = 0; i11 < length2; i11++) {
                t3.b M2 = e12.M(i11);
                if (M2 != null && (e10 = g0.f34456a.getDefinition().e((l10 = M2.l("Name")))) != null) {
                    e10.b("AtributeSuperType", M2.l("AtributeSuperType"));
                    p0Var.c().add(l10);
                }
            }
            return p0Var;
        }
    }

    @Override // l3.i
    public f0 k(Context context, String str) {
        aa.k.f(context, "context");
        aa.k.f(str, "data");
        String i10 = v.i(str);
        t3.b c10 = i.c(context, i10 + ".bc");
        if (c10 == null) {
            c10 = i.c(context, i10);
        }
        if (c10 != null) {
            return f30471a.c(c10);
        }
        return null;
    }
}
