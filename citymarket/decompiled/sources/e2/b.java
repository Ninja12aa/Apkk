package e2;

import android.util.Log;
import e2.g;
import e2.k;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.apache.commons.codec.language.Soundex;
import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes.dex */
class b {

    /* renamed from: a, reason: collision with root package name */
    private f f26554a;

    /* renamed from: b, reason: collision with root package name */
    private u f26555b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f26556c = false;

    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f26557a;

        /* renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f26558b;

        static {
            int[] iArr = new int[j.values().length];
            f26558b = iArr;
            try {
                iArr[j.first_child.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f26558b[j.last_child.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f26558b[j.only_child.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f26558b[j.first_of_type.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f26558b[j.last_of_type.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f26558b[j.only_of_type.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f26558b[j.root.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f26558b[j.empty.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f26558b[j.nth_child.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f26558b[j.nth_last_child.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f26558b[j.nth_of_type.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f26558b[j.nth_last_of_type.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f26558b[j.not.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f26558b[j.target.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f26558b[j.lang.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f26558b[j.link.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f26558b[j.visited.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f26558b[j.hover.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f26558b[j.active.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f26558b[j.focus.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f26558b[j.enabled.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f26558b[j.disabled.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f26558b[j.checked.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f26558b[j.indeterminate.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            int[] iArr2 = new int[c.values().length];
            f26557a = iArr2;
            try {
                iArr2[c.EQUALS.ordinal()] = 1;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f26557a[c.INCLUDES.ordinal()] = 2;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f26557a[c.DASHMATCH.ordinal()] = 3;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    /* renamed from: e2.b$b, reason: collision with other inner class name */
    private static class C0196b {

        /* renamed from: a, reason: collision with root package name */
        public final String f26559a;

        /* renamed from: b, reason: collision with root package name */
        final c f26560b;

        /* renamed from: c, reason: collision with root package name */
        public final String f26561c;

        C0196b(String str, c cVar, String str2) {
            this.f26559a = str;
            this.f26560b = cVar;
            this.f26561c = str2;
        }
    }

    private enum c {
        EXISTS,
        EQUALS,
        INCLUDES,
        DASHMATCH
    }

    private static class d extends k.i {

        private static class a {

            /* renamed from: a, reason: collision with root package name */
            public int f26567a;

            /* renamed from: b, reason: collision with root package name */
            public int f26568b;

            a(int i10, int i11) {
                this.f26567a = i10;
                this.f26568b = i11;
            }
        }

        d(String str) {
            super(str.replaceAll("(?s)/\\*.*?\\*/", ""));
        }

        private int C(int i10) {
            if (i10 >= 48 && i10 <= 57) {
                return i10 - 48;
            }
            if (i10 >= 65 && i10 <= 70) {
                return i10 - 55;
            }
            if (i10 < 97 || i10 > 102) {
                return -1;
            }
            return i10 - 87;
        }

        private a D() {
            e2.c cVar;
            a aVar;
            if (h()) {
                return null;
            }
            int i10 = this.f27032b;
            if (!f(PolyshapeWriter.KEY_ARG_START)) {
                return null;
            }
            A();
            int i11 = 1;
            if (g("odd")) {
                aVar = new a(2, 1);
            } else {
                if (g("even")) {
                    aVar = new a(2, 0);
                } else {
                    int i12 = (!f('+') && f(Soundex.SILENT_MARKER)) ? -1 : 1;
                    e2.c c10 = e2.c.c(this.f27031a, this.f27032b, this.f27033c, false);
                    if (c10 != null) {
                        this.f27032b = c10.a();
                    }
                    if (f('n') || f('N')) {
                        if (c10 == null) {
                            c10 = new e2.c(1L, this.f27032b);
                        }
                        A();
                        boolean f10 = f('+');
                        if (!f10 && (f10 = f(Soundex.SILENT_MARKER))) {
                            i11 = -1;
                        }
                        if (f10) {
                            A();
                            cVar = e2.c.c(this.f27031a, this.f27032b, this.f27033c, false);
                            if (cVar == null) {
                                this.f27032b = i10;
                                return null;
                            }
                            this.f27032b = cVar.a();
                        } else {
                            cVar = null;
                        }
                        int i13 = i11;
                        i11 = i12;
                        i12 = i13;
                    } else {
                        cVar = c10;
                        c10 = null;
                    }
                    aVar = new a(c10 == null ? 0 : i11 * c10.d(), cVar != null ? i12 * cVar.d() : 0);
                }
            }
            A();
            if (f(PolyshapeWriter.KEY_ARG_END)) {
                return aVar;
            }
            this.f27032b = i10;
            return null;
        }

        private String E() {
            if (h()) {
                return null;
            }
            String q10 = q();
            return q10 != null ? q10 : H();
        }

        private List G() {
            if (h()) {
                return null;
            }
            int i10 = this.f27032b;
            if (!f(PolyshapeWriter.KEY_ARG_START)) {
                return null;
            }
            A();
            ArrayList arrayList = null;
            do {
                String H = H();
                if (H == null) {
                    this.f27032b = i10;
                    return null;
                }
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(H);
                A();
            } while (z());
            if (f(PolyshapeWriter.KEY_ARG_END)) {
                return arrayList;
            }
            this.f27032b = i10;
            return null;
        }

        private List K() {
            List list;
            List list2;
            if (h()) {
                return null;
            }
            int i10 = this.f27032b;
            if (!f(PolyshapeWriter.KEY_ARG_START)) {
                return null;
            }
            A();
            List L = L();
            if (L == null) {
                this.f27032b = i10;
                return null;
            }
            if (!f(PolyshapeWriter.KEY_ARG_END)) {
                this.f27032b = i10;
                return null;
            }
            Iterator it = L.iterator();
            while (it.hasNext() && (list = ((s) it.next()).f26625a) != null) {
                Iterator it2 = list.iterator();
                while (it2.hasNext() && (list2 = ((t) it2.next()).f26630d) != null) {
                    Iterator it3 = list2.iterator();
                    while (it3.hasNext()) {
                        if (((g) it3.next()) instanceof k) {
                            return null;
                        }
                    }
                }
            }
            return L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public List L() {
            a aVar = null;
            if (h()) {
                return null;
            }
            ArrayList arrayList = new ArrayList(1);
            s sVar = new s(aVar);
            while (!h() && M(sVar)) {
                if (z()) {
                    arrayList.add(sVar);
                    sVar = new s(aVar);
                }
            }
            if (!sVar.f()) {
                arrayList.add(sVar);
            }
            return arrayList;
        }

        /* JADX WARN: Multi-variable type inference failed */
        private void O(s sVar, t tVar) {
            g hVar;
            h hVar2;
            String H = H();
            if (H == null) {
                throw new e2.a("Invalid pseudo class");
            }
            j a10 = j.a(H);
            a aVar = null;
            switch (a.f26558b[a10.ordinal()]) {
                case 1:
                    hVar = new h(0, 1, true, false, null);
                    sVar.b();
                    tVar.b(hVar);
                    return;
                case 2:
                    hVar = new h(0, 1, false, false, null);
                    sVar.b();
                    tVar.b(hVar);
                    return;
                case 3:
                    hVar = new m(false, null);
                    sVar.b();
                    tVar.b(hVar);
                    return;
                case 4:
                    hVar = new h(0, 1, true, true, tVar.f26628b);
                    sVar.b();
                    tVar.b(hVar);
                    return;
                case 5:
                    hVar = new h(0, 1, false, true, tVar.f26628b);
                    sVar.b();
                    tVar.b(hVar);
                    return;
                case 6:
                    hVar = new m(true, tVar.f26628b);
                    sVar.b();
                    tVar.b(hVar);
                    return;
                case 7:
                    hVar = new n(aVar);
                    sVar.b();
                    tVar.b(hVar);
                    return;
                case 8:
                    hVar = new i(aVar);
                    sVar.b();
                    tVar.b(hVar);
                    return;
                case 9:
                case 10:
                case 11:
                case 12:
                    boolean z10 = a10 == j.nth_child || a10 == j.nth_of_type;
                    boolean z11 = a10 == j.nth_of_type || a10 == j.nth_last_of_type;
                    a D = D();
                    if (D == null) {
                        throw new e2.a("Invalid or missing parameter section for pseudo class: " + H);
                    }
                    h hVar3 = new h(D.f26567a, D.f26568b, z10, z11, tVar.f26628b);
                    sVar.b();
                    hVar2 = hVar3;
                    hVar = hVar2;
                    tVar.b(hVar);
                    return;
                case 13:
                    List K = K();
                    if (K == null) {
                        throw new e2.a("Invalid or missing parameter section for pseudo class: " + H);
                    }
                    k kVar = new k(K);
                    sVar.f26626b = kVar.b();
                    hVar2 = kVar;
                    hVar = hVar2;
                    tVar.b(hVar);
                    return;
                case 14:
                    hVar = new o(aVar);
                    sVar.b();
                    tVar.b(hVar);
                    return;
                case 15:
                    G();
                    hVar = new l(H);
                    sVar.b();
                    tVar.b(hVar);
                    return;
                case 16:
                case 17:
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                    hVar = new l(H);
                    sVar.b();
                    tVar.b(hVar);
                    return;
                default:
                    throw new e2.a("Unsupported pseudo class: " + H);
            }
        }

        private int P() {
            int i10;
            if (h()) {
                return this.f27032b;
            }
            int i11 = this.f27032b;
            int charAt = this.f27031a.charAt(i11);
            if (charAt == 45) {
                charAt = a();
            }
            if ((charAt < 65 || charAt > 90) && ((charAt < 97 || charAt > 122) && charAt != 95)) {
                i10 = i11;
            } else {
                while (true) {
                    int a10 = a();
                    if (a10 < 65 || a10 > 90) {
                        if (a10 < 97 || a10 > 122) {
                            if (a10 < 48 || a10 > 57) {
                                if (a10 != 45 && a10 != 95) {
                                    break;
                                }
                            }
                        }
                    }
                }
                i10 = this.f27032b;
            }
            this.f27032b = i11;
            return i10;
        }

        String F() {
            int C;
            if (h()) {
                return null;
            }
            char charAt = this.f27031a.charAt(this.f27032b);
            if (charAt != '\'' && charAt != '\"') {
                return null;
            }
            StringBuilder sb2 = new StringBuilder();
            this.f27032b++;
            loop0: while (true) {
                int intValue = l().intValue();
                while (intValue != -1 && intValue != charAt) {
                    if (intValue == 92) {
                        intValue = l().intValue();
                        if (intValue != -1) {
                            if (intValue != 10 && intValue != 13 && intValue != 12) {
                                int C2 = C(intValue);
                                if (C2 != -1) {
                                    for (int i10 = 1; i10 <= 5 && (C = C((intValue = l().intValue()))) != -1; i10++) {
                                        C2 = (C2 * 16) + C;
                                    }
                                    sb2.append((char) C2);
                                }
                            }
                        }
                    }
                    sb2.append((char) intValue);
                }
            }
            return sb2.toString();
        }

        String H() {
            int P = P();
            int i10 = this.f27032b;
            if (P == i10) {
                return null;
            }
            String substring = this.f27031a.substring(i10, P);
            this.f27032b = P;
            return substring;
        }

        String I() {
            char charAt;
            char c10;
            int C;
            StringBuilder sb2 = new StringBuilder();
            while (!h() && (charAt = this.f27031a.charAt(this.f27032b)) != '\'' && charAt != '\"' && charAt != '(' && charAt != ')' && !k(charAt) && !Character.isISOControl((int) charAt)) {
                this.f27032b++;
                if (charAt == '\\') {
                    if (!h()) {
                        String str = this.f27031a;
                        int i10 = this.f27032b;
                        this.f27032b = i10 + 1;
                        charAt = str.charAt(i10);
                        if (charAt != '\n' && charAt != '\r' && charAt != '\f') {
                            int C2 = C(charAt);
                            if (C2 != -1) {
                                for (int i11 = 1; i11 <= 5 && !h() && (C = C(this.f27031a.charAt(this.f27032b))) != -1; i11++) {
                                    this.f27032b++;
                                    C2 = (C2 * 16) + C;
                                }
                                c10 = (char) C2;
                                sb2.append(c10);
                            }
                        }
                    }
                }
                c10 = charAt;
                sb2.append(c10);
            }
            if (sb2.length() == 0) {
                return null;
            }
            return sb2.toString();
        }

        String J() {
            if (h()) {
                return null;
            }
            int i10 = this.f27032b;
            int charAt = this.f27031a.charAt(i10);
            int i11 = i10;
            while (charAt != -1 && charAt != 59 && charAt != 125 && charAt != 33 && !j(charAt)) {
                if (!k(charAt)) {
                    i11 = this.f27032b + 1;
                }
                charAt = a();
            }
            if (this.f27032b > i10) {
                return this.f27031a.substring(i10, i11);
            }
            this.f27032b = i10;
            return null;
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x0033  */
        /* JADX WARN: Removed duplicated region for block: B:17:0x0050  */
        /* JADX WARN: Removed duplicated region for block: B:44:0x0128  */
        /* JADX WARN: Removed duplicated region for block: B:46:0x012d  */
        /* JADX WARN: Removed duplicated region for block: B:94:0x0039  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        boolean M(s sVar) {
            e eVar;
            t tVar;
            String str;
            if (h()) {
                return false;
            }
            int i10 = this.f27032b;
            if (!sVar.f()) {
                if (f('>')) {
                    eVar = e.CHILD;
                } else if (f('+')) {
                    eVar = e.FOLLOWS;
                }
                A();
                if (f('*')) {
                    String H = H();
                    if (H != null) {
                        t tVar2 = new t(eVar, H);
                        sVar.c();
                        tVar = tVar2;
                    } else {
                        tVar = null;
                    }
                } else {
                    tVar = new t(eVar, null);
                }
                while (!h()) {
                    if (!f('.')) {
                        if (!f('#')) {
                            if (!f('[')) {
                                if (!f(':')) {
                                    break;
                                }
                                if (tVar == null) {
                                    tVar = new t(eVar, null);
                                }
                                O(sVar, tVar);
                            } else {
                                if (tVar == null) {
                                    tVar = new t(eVar, null);
                                }
                                A();
                                String H2 = H();
                                if (H2 == null) {
                                    throw new e2.a("Invalid attribute simpleSelectors");
                                }
                                A();
                                c cVar = f('=') ? c.EQUALS : g("~=") ? c.INCLUDES : g("|=") ? c.DASHMATCH : null;
                                if (cVar != null) {
                                    A();
                                    str = E();
                                    if (str == null) {
                                        throw new e2.a("Invalid attribute simpleSelectors");
                                    }
                                    A();
                                } else {
                                    str = null;
                                }
                                if (!f(']')) {
                                    throw new e2.a("Invalid attribute simpleSelectors");
                                }
                                if (cVar == null) {
                                    cVar = c.EXISTS;
                                }
                                tVar.a(H2, cVar, str);
                            }
                        } else {
                            if (tVar == null) {
                                tVar = new t(eVar, null);
                            }
                            String H3 = H();
                            if (H3 == null) {
                                throw new e2.a("Invalid \"#id\" simpleSelectors");
                            }
                            tVar.a("id", c.EQUALS, H3);
                            sVar.d();
                        }
                    } else {
                        if (tVar == null) {
                            tVar = new t(eVar, null);
                        }
                        String H4 = H();
                        if (H4 == null) {
                            throw new e2.a("Invalid \".class\" simpleSelectors");
                        }
                        tVar.a("class", c.EQUALS, H4);
                    }
                    sVar.b();
                }
                if (tVar == null) {
                    sVar.a(tVar);
                    return true;
                }
                this.f27032b = i10;
                return false;
            }
            eVar = null;
            if (f('*')) {
            }
            while (!h()) {
            }
            if (tVar == null) {
            }
        }

        String N() {
            if (h()) {
                return null;
            }
            int i10 = this.f27032b;
            if (!g("url(")) {
                return null;
            }
            A();
            String F = F();
            if (F == null) {
                F = I();
            }
            if (F == null) {
                this.f27032b = i10;
                return null;
            }
            A();
            if (h() || g(")")) {
                return F;
            }
            this.f27032b = i10;
            return null;
        }
    }

    private enum e {
        DESCENDANT,
        CHILD,
        FOLLOWS
    }

    enum f {
        all,
        aural,
        braille,
        embossed,
        handheld,
        print,
        projection,
        screen,
        speech,
        tty,
        tv
    }

    private interface g {
        boolean a(q qVar, g.l0 l0Var);
    }

    private static class h implements g {

        /* renamed from: a, reason: collision with root package name */
        private int f26585a;

        /* renamed from: b, reason: collision with root package name */
        private int f26586b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f26587c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f26588d;

        /* renamed from: e, reason: collision with root package name */
        private String f26589e;

        h(int i10, int i11, boolean z10, boolean z11, String str) {
            this.f26585a = i10;
            this.f26586b = i11;
            this.f26587c = z10;
            this.f26588d = z11;
            this.f26589e = str;
        }

        @Override // e2.b.g
        public boolean a(q qVar, g.l0 l0Var) {
            int i10;
            int i11;
            String n10 = (this.f26588d && this.f26589e == null) ? l0Var.n() : this.f26589e;
            g.j0 j0Var = l0Var.f26825b;
            if (j0Var != null) {
                Iterator it = j0Var.a().iterator();
                i10 = 0;
                i11 = 0;
                while (it.hasNext()) {
                    g.l0 l0Var2 = (g.l0) ((g.n0) it.next());
                    if (l0Var2 == l0Var) {
                        i10 = i11;
                    }
                    if (n10 == null || l0Var2.n().equals(n10)) {
                        i11++;
                    }
                }
            } else {
                i10 = 0;
                i11 = 1;
            }
            int i12 = this.f26587c ? i10 + 1 : i11 - i10;
            int i13 = this.f26585a;
            if (i13 == 0) {
                return i12 == this.f26586b;
            }
            int i14 = this.f26586b;
            if ((i12 - i14) % i13 == 0) {
                return Integer.signum(i12 - i14) == 0 || Integer.signum(i12 - this.f26586b) == Integer.signum(this.f26585a);
            }
            return false;
        }

        public String toString() {
            String str = this.f26587c ? "" : "last-";
            return this.f26588d ? String.format("nth-%schild(%dn%+d of type <%s>)", str, Integer.valueOf(this.f26585a), Integer.valueOf(this.f26586b), this.f26589e) : String.format("nth-%schild(%dn%+d)", str, Integer.valueOf(this.f26585a), Integer.valueOf(this.f26586b));
        }
    }

    private static class i implements g {
        private i() {
        }

        /* synthetic */ i(a aVar) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // e2.b.g
        public boolean a(q qVar, g.l0 l0Var) {
            return !(l0Var instanceof g.j0) || ((g.j0) l0Var).a().size() == 0;
        }

        public String toString() {
            return "empty";
        }
    }

    private enum j {
        target,
        root,
        nth_child,
        nth_last_child,
        nth_of_type,
        nth_last_of_type,
        first_child,
        last_child,
        first_of_type,
        last_of_type,
        only_child,
        only_of_type,
        empty,
        not,
        lang,
        link,
        visited,
        hover,
        active,
        focus,
        enabled,
        disabled,
        checked,
        indeterminate,
        UNSUPPORTED;


        /* renamed from: z, reason: collision with root package name */
        private static final Map f26615z = new HashMap();

        static {
            for (j jVar : values()) {
                if (jVar != UNSUPPORTED) {
                    f26615z.put(jVar.name().replace('_', Soundex.SILENT_MARKER), jVar);
                }
            }
        }

        public static j a(String str) {
            j jVar = (j) f26615z.get(str);
            return jVar != null ? jVar : UNSUPPORTED;
        }
    }

    private static class k implements g {

        /* renamed from: a, reason: collision with root package name */
        private List f26616a;

        k(List list) {
            this.f26616a = list;
        }

        @Override // e2.b.g
        public boolean a(q qVar, g.l0 l0Var) {
            Iterator it = this.f26616a.iterator();
            while (it.hasNext()) {
                if (b.l(qVar, (s) it.next(), l0Var)) {
                    return false;
                }
            }
            return true;
        }

        int b() {
            Iterator it = this.f26616a.iterator();
            int i10 = Integer.MIN_VALUE;
            while (it.hasNext()) {
                int i11 = ((s) it.next()).f26626b;
                if (i11 > i10) {
                    i10 = i11;
                }
            }
            return i10;
        }

        public String toString() {
            return "not(" + this.f26616a + ")";
        }
    }

    private static class l implements g {

        /* renamed from: a, reason: collision with root package name */
        private String f26617a;

        l(String str) {
            this.f26617a = str;
        }

        @Override // e2.b.g
        public boolean a(q qVar, g.l0 l0Var) {
            return false;
        }

        public String toString() {
            return this.f26617a;
        }
    }

    private static class m implements g {

        /* renamed from: a, reason: collision with root package name */
        private boolean f26618a;

        /* renamed from: b, reason: collision with root package name */
        private String f26619b;

        public m(boolean z10, String str) {
            this.f26618a = z10;
            this.f26619b = str;
        }

        @Override // e2.b.g
        public boolean a(q qVar, g.l0 l0Var) {
            String n10 = (this.f26618a && this.f26619b == null) ? l0Var.n() : this.f26619b;
            g.j0 j0Var = l0Var.f26825b;
            if (j0Var == null) {
                return true;
            }
            Iterator it = j0Var.a().iterator();
            int i10 = 0;
            while (it.hasNext()) {
                g.l0 l0Var2 = (g.l0) ((g.n0) it.next());
                if (n10 == null || l0Var2.n().equals(n10)) {
                    i10++;
                }
            }
            return i10 == 1;
        }

        public String toString() {
            return this.f26618a ? String.format("only-of-type <%s>", this.f26619b) : String.format("only-child", new Object[0]);
        }
    }

    private static class n implements g {
        private n() {
        }

        /* synthetic */ n(a aVar) {
            this();
        }

        @Override // e2.b.g
        public boolean a(q qVar, g.l0 l0Var) {
            return l0Var.f26825b == null;
        }

        public String toString() {
            return "root";
        }
    }

    private static class o implements g {
        private o() {
        }

        /* synthetic */ o(a aVar) {
            this();
        }

        @Override // e2.b.g
        public boolean a(q qVar, g.l0 l0Var) {
            return qVar != null && l0Var == qVar.f26623a;
        }

        public String toString() {
            return "target";
        }
    }

    static class p {

        /* renamed from: a, reason: collision with root package name */
        s f26620a;

        /* renamed from: b, reason: collision with root package name */
        g.e0 f26621b;

        /* renamed from: c, reason: collision with root package name */
        u f26622c;

        p(s sVar, g.e0 e0Var, u uVar) {
            this.f26620a = sVar;
            this.f26621b = e0Var;
            this.f26622c = uVar;
        }

        public String toString() {
            return String.valueOf(this.f26620a) + " {...} (src=" + this.f26622c + ")";
        }
    }

    static class q {

        /* renamed from: a, reason: collision with root package name */
        g.l0 f26623a;

        q() {
        }

        public String toString() {
            g.l0 l0Var = this.f26623a;
            return l0Var != null ? String.format("<%s id=\"%s\">", l0Var.n(), this.f26623a.f26814c) : "";
        }
    }

    static class r {

        /* renamed from: a, reason: collision with root package name */
        private List f26624a = null;

        r() {
        }

        void a(p pVar) {
            if (this.f26624a == null) {
                this.f26624a = new ArrayList();
            }
            for (int i10 = 0; i10 < this.f26624a.size(); i10++) {
                if (((p) this.f26624a.get(i10)).f26620a.f26626b > pVar.f26620a.f26626b) {
                    this.f26624a.add(i10, pVar);
                    return;
                }
            }
            this.f26624a.add(pVar);
        }

        void b(r rVar) {
            if (rVar.f26624a == null) {
                return;
            }
            if (this.f26624a == null) {
                this.f26624a = new ArrayList(rVar.f26624a.size());
            }
            Iterator it = rVar.f26624a.iterator();
            while (it.hasNext()) {
                a((p) it.next());
            }
        }

        List c() {
            return this.f26624a;
        }

        boolean d() {
            List list = this.f26624a;
            return list == null || list.isEmpty();
        }

        void e(u uVar) {
            List list = this.f26624a;
            if (list == null) {
                return;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((p) it.next()).f26622c == uVar) {
                    it.remove();
                }
            }
        }

        int f() {
            List list = this.f26624a;
            if (list != null) {
                return list.size();
            }
            return 0;
        }

        public String toString() {
            if (this.f26624a == null) {
                return "";
            }
            StringBuilder sb2 = new StringBuilder();
            Iterator it = this.f26624a.iterator();
            while (it.hasNext()) {
                sb2.append(((p) it.next()).toString());
                sb2.append('\n');
            }
            return sb2.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class s {

        /* renamed from: a, reason: collision with root package name */
        List f26625a;

        /* renamed from: b, reason: collision with root package name */
        int f26626b;

        private s() {
            this.f26625a = null;
            this.f26626b = 0;
        }

        void a(t tVar) {
            if (this.f26625a == null) {
                this.f26625a = new ArrayList();
            }
            this.f26625a.add(tVar);
        }

        void b() {
            this.f26626b += 1000;
        }

        void c() {
            this.f26626b++;
        }

        void d() {
            this.f26626b += 1000000;
        }

        t e(int i10) {
            return (t) this.f26625a.get(i10);
        }

        boolean f() {
            List list = this.f26625a;
            return list == null || list.isEmpty();
        }

        int g() {
            List list = this.f26625a;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            Iterator it = this.f26625a.iterator();
            while (it.hasNext()) {
                sb2.append((t) it.next());
                sb2.append(PolyshapeWriter.KEY_SEPERATOR);
            }
            sb2.append('[');
            sb2.append(this.f26626b);
            sb2.append(']');
            return sb2.toString();
        }

        /* synthetic */ s(a aVar) {
            this();
        }
    }

    private static class t {

        /* renamed from: a, reason: collision with root package name */
        e f26627a;

        /* renamed from: b, reason: collision with root package name */
        String f26628b;

        /* renamed from: c, reason: collision with root package name */
        List f26629c = null;

        /* renamed from: d, reason: collision with root package name */
        List f26630d = null;

        t(e eVar, String str) {
            this.f26627a = null;
            this.f26628b = null;
            this.f26627a = eVar == null ? e.DESCENDANT : eVar;
            this.f26628b = str;
        }

        void a(String str, c cVar, String str2) {
            if (this.f26629c == null) {
                this.f26629c = new ArrayList();
            }
            this.f26629c.add(new C0196b(str, cVar, str2));
        }

        void b(g gVar) {
            if (this.f26630d == null) {
                this.f26630d = new ArrayList();
            }
            this.f26630d.add(gVar);
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x0071  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001c  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public String toString() {
            String str;
            List<C0196b> list;
            List<g> list2;
            String str2;
            String str3;
            StringBuilder sb2 = new StringBuilder();
            e eVar = this.f26627a;
            if (eVar != e.CHILD) {
                str3 = eVar == e.FOLLOWS ? "+ " : "> ";
                str = this.f26628b;
                if (str == null) {
                    str = "*";
                }
                sb2.append(str);
                list = this.f26629c;
                if (list != null) {
                    for (C0196b c0196b : list) {
                        sb2.append('[');
                        sb2.append(c0196b.f26559a);
                        int i10 = a.f26557a[c0196b.f26560b.ordinal()];
                        if (i10 != 1) {
                            if (i10 == 2) {
                                str2 = "~=";
                            } else if (i10 != 3) {
                                sb2.append(']');
                            } else {
                                str2 = "|=";
                            }
                            sb2.append(str2);
                        } else {
                            sb2.append('=');
                        }
                        sb2.append(c0196b.f26561c);
                        sb2.append(']');
                    }
                }
                list2 = this.f26630d;
                if (list2 != null) {
                    for (g gVar : list2) {
                        sb2.append(':');
                        sb2.append(gVar);
                    }
                }
                return sb2.toString();
            }
            sb2.append(str3);
            str = this.f26628b;
            if (str == null) {
            }
            sb2.append(str);
            list = this.f26629c;
            if (list != null) {
            }
            list2 = this.f26630d;
            if (list2 != null) {
            }
            return sb2.toString();
        }
    }

    enum u {
        Document,
        RenderOptions
    }

    b(f fVar, u uVar) {
        this.f26554a = fVar;
        this.f26555b = uVar;
    }

    private static int a(List list, int i10, g.l0 l0Var) {
        int i11 = 0;
        if (i10 < 0) {
            return 0;
        }
        Object obj = list.get(i10);
        g.j0 j0Var = l0Var.f26825b;
        if (obj != j0Var) {
            return -1;
        }
        Iterator it = j0Var.a().iterator();
        while (it.hasNext()) {
            if (((g.n0) it.next()) == l0Var) {
                return i11;
            }
            i11++;
        }
        return -1;
    }

    static boolean b(String str, f fVar) {
        d dVar = new d(str);
        dVar.A();
        return c(h(dVar), fVar);
    }

    private static boolean c(List list, f fVar) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            f fVar2 = (f) it.next();
            if (fVar2 == f.all || fVar2 == fVar) {
                return true;
            }
        }
        return false;
    }

    private void e(r rVar, d dVar) {
        String H = dVar.H();
        dVar.A();
        if (H == null) {
            throw new e2.a("Invalid '@' rule");
        }
        if (!this.f26556c && H.equals("media")) {
            List h10 = h(dVar);
            if (!dVar.f('{')) {
                throw new e2.a("Invalid @media rule: missing rule set");
            }
            dVar.A();
            if (c(h10, this.f26554a)) {
                this.f26556c = true;
                rVar.b(j(dVar));
                this.f26556c = false;
            } else {
                j(dVar);
            }
            if (!dVar.h() && !dVar.f('}')) {
                throw new e2.a("Invalid @media rule: expected '}' at end of rule set");
            }
        } else if (this.f26556c || !H.equals("import")) {
            p("Ignoring @%s rule", H);
            o(dVar);
        } else {
            String N = dVar.N();
            if (N == null) {
                N = dVar.F();
            }
            if (N == null) {
                throw new e2.a("Invalid @import rule: expected string or url()");
            }
            dVar.A();
            h(dVar);
            if (!dVar.h() && !dVar.f(';')) {
                throw new e2.a("Invalid @media rule: expected '}' at end of rule set");
            }
            e2.g.h();
        }
        dVar.A();
    }

    public static List f(String str) {
        d dVar = new d(str);
        ArrayList arrayList = null;
        while (!dVar.h()) {
            String r10 = dVar.r();
            if (r10 != null) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(r10);
                dVar.A();
            }
        }
        return arrayList;
    }

    private g.e0 g(d dVar) {
        g.e0 e0Var = new g.e0();
        do {
            String H = dVar.H();
            dVar.A();
            if (!dVar.f(':')) {
                throw new e2.a("Expected ':'");
            }
            dVar.A();
            String J = dVar.J();
            if (J == null) {
                throw new e2.a("Expected property value");
            }
            dVar.A();
            if (dVar.f('!')) {
                dVar.A();
                if (!dVar.g("important")) {
                    throw new e2.a("Malformed rule set: found unexpected '!'");
                }
                dVar.A();
            }
            dVar.f(';');
            e2.k.S0(e0Var, H, J);
            dVar.A();
            if (dVar.h()) {
                break;
            }
        } while (!dVar.f('}'));
        return e0Var;
    }

    private static List h(d dVar) {
        String w10;
        ArrayList arrayList = new ArrayList();
        while (!dVar.h() && (w10 = dVar.w()) != null) {
            try {
                arrayList.add(f.valueOf(w10));
            } catch (IllegalArgumentException unused) {
            }
            if (!dVar.z()) {
                break;
            }
        }
        return arrayList;
    }

    private boolean i(r rVar, d dVar) {
        List L = dVar.L();
        if (L == null || L.isEmpty()) {
            return false;
        }
        if (!dVar.f('{')) {
            throw new e2.a("Malformed rule block: expected '{'");
        }
        dVar.A();
        g.e0 g10 = g(dVar);
        dVar.A();
        Iterator it = L.iterator();
        while (it.hasNext()) {
            rVar.a(new p((s) it.next(), g10, this.f26555b));
        }
        return true;
    }

    private r j(d dVar) {
        r rVar = new r();
        while (!dVar.h()) {
            try {
                if (!dVar.g("<!--") && !dVar.g("-->")) {
                    if (!dVar.f('@')) {
                        if (!i(rVar, dVar)) {
                            break;
                        }
                    } else {
                        e(rVar, dVar);
                    }
                }
            } catch (e2.a e10) {
                Log.e("CSSParser", "CSS parser terminated early due to error: " + e10.getMessage());
            }
        }
        return rVar;
    }

    private static boolean k(q qVar, s sVar, int i10, List list, int i11, g.l0 l0Var) {
        t e10 = sVar.e(i10);
        if (!n(qVar, e10, list, i11, l0Var)) {
            return false;
        }
        e eVar = e10.f26627a;
        if (eVar == e.DESCENDANT) {
            if (i10 == 0) {
                return true;
            }
            while (i11 >= 0) {
                if (m(qVar, sVar, i10 - 1, list, i11)) {
                    return true;
                }
                i11--;
            }
            return false;
        }
        if (eVar == e.CHILD) {
            return m(qVar, sVar, i10 - 1, list, i11);
        }
        int a10 = a(list, i11, l0Var);
        if (a10 <= 0) {
            return false;
        }
        return k(qVar, sVar, i10 - 1, list, i11, (g.l0) l0Var.f26825b.a().get(a10 - 1));
    }

    static boolean l(q qVar, s sVar, g.l0 l0Var) {
        ArrayList arrayList = new ArrayList();
        for (Object obj = l0Var.f26825b; obj != null; obj = ((g.n0) obj).f26825b) {
            arrayList.add(0, obj);
        }
        int size = arrayList.size() - 1;
        return sVar.g() == 1 ? n(qVar, sVar.e(0), arrayList, size, l0Var) : k(qVar, sVar, sVar.g() - 1, arrayList, size, l0Var);
    }

    private static boolean m(q qVar, s sVar, int i10, List list, int i11) {
        t e10 = sVar.e(i10);
        g.l0 l0Var = (g.l0) list.get(i11);
        if (!n(qVar, e10, list, i11, l0Var)) {
            return false;
        }
        e eVar = e10.f26627a;
        if (eVar == e.DESCENDANT) {
            if (i10 == 0) {
                return true;
            }
            while (i11 > 0) {
                i11--;
                if (m(qVar, sVar, i10 - 1, list, i11)) {
                    return true;
                }
            }
            return false;
        }
        if (eVar == e.CHILD) {
            return m(qVar, sVar, i10 - 1, list, i11 - 1);
        }
        int a10 = a(list, i11, l0Var);
        if (a10 <= 0) {
            return false;
        }
        return k(qVar, sVar, i10 - 1, list, i11, (g.l0) l0Var.f26825b.a().get(a10 - 1));
    }

    private static boolean n(q qVar, t tVar, List list, int i10, g.l0 l0Var) {
        List list2;
        String str = tVar.f26628b;
        if (str != null && !str.equals(l0Var.n().toLowerCase(Locale.US))) {
            return false;
        }
        List<C0196b> list3 = tVar.f26629c;
        if (list3 != null) {
            for (C0196b c0196b : list3) {
                String str2 = c0196b.f26559a;
                str2.hashCode();
                if (str2.equals("id")) {
                    if (!c0196b.f26561c.equals(l0Var.f26814c)) {
                        return false;
                    }
                } else if (!str2.equals("class") || (list2 = l0Var.f26818g) == null || !list2.contains(c0196b.f26561c)) {
                    return false;
                }
            }
        }
        List list4 = tVar.f26630d;
        if (list4 == null) {
            return true;
        }
        Iterator it = list4.iterator();
        while (it.hasNext()) {
            if (!((g) it.next()).a(qVar, l0Var)) {
                return false;
            }
        }
        return true;
    }

    private void o(d dVar) {
        int i10 = 0;
        while (!dVar.h()) {
            int intValue = dVar.l().intValue();
            if (intValue == 59 && i10 == 0) {
                return;
            }
            if (intValue == 123) {
                i10++;
            } else if (intValue == 125 && i10 > 0 && i10 - 1 == 0) {
                return;
            }
        }
    }

    private static void p(String str, Object... objArr) {
        Log.w("CSSParser", String.format(str, objArr));
    }

    r d(String str) {
        d dVar = new d(str);
        dVar.A();
        return j(dVar);
    }
}
