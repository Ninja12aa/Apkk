package x4;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import com.genexus.android.core.activities.i0;
import e3.b0;
import e3.t0;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.UUID;
import u3.g0;
import x3.v;
import y3.n2;

/* loaded from: classes.dex */
public abstract class d extends ContentProvider {

    /* renamed from: j, reason: collision with root package name */
    private static h f36088j = null;

    /* renamed from: k, reason: collision with root package name */
    private static boolean f36089k = false;

    /* renamed from: a, reason: collision with root package name */
    private b0 f36094a;

    /* renamed from: b, reason: collision with root package name */
    private s3.b f36095b;

    /* renamed from: c, reason: collision with root package name */
    private t0 f36096c;

    /* renamed from: d, reason: collision with root package name */
    private int f36097d = 10;

    /* renamed from: e, reason: collision with root package name */
    private s3.a f36098e;

    /* renamed from: f, reason: collision with root package name */
    private String f36099f;

    /* renamed from: g, reason: collision with root package name */
    private r3.f f36100g;

    /* renamed from: h, reason: collision with root package name */
    private j f36101h;

    /* renamed from: i, reason: collision with root package name */
    private f3.b f36102i;

    /* renamed from: m, reason: collision with root package name */
    protected static UriMatcher f36091m = c();

    /* renamed from: l, reason: collision with root package name */
    public static String f36090l = "com.artech.providers.entityprovider";

    /* renamed from: n, reason: collision with root package name */
    public static final Uri f36092n = Uri.parse("content://" + f36090l + "/entity");

    /* renamed from: o, reason: collision with root package name */
    private static final String[] f36093o = {"_id", "suggest_text_1", "suggest_intent_query"};

    private void a(i iVar, boolean z10) {
        boolean z11 = true;
        boolean z12 = !iVar.h();
        if (iVar.h() && iVar.e() == 4) {
            z10 = true;
        } else {
            z11 = z12;
        }
        if (z11) {
            w(iVar, z10);
        }
    }

    protected static UriMatcher c() {
        UriMatcher uriMatcher = new UriMatcher(-1);
        uriMatcher.addURI(f36090l, "entity", 0);
        uriMatcher.addURI(f36090l, "entity/#", 1);
        uriMatcher.addURI(f36090l, "search_suggest_query", 2);
        uriMatcher.addURI(f36090l, "search_suggest_query/*", 2);
        return uriMatcher;
    }

    public static void d() {
        h hVar = f36088j;
        if (hVar != null) {
            hVar.clear();
        }
        g0.f34462g.b();
        n2.a();
    }

    private j f(s3.a aVar) {
        j jVar = new j(aVar);
        if (p()) {
            return f36088j.c(jVar);
        }
        j jVar2 = this.f36101h;
        return jVar2 != null ? jVar2 : j.a(jVar);
    }

    private i h(j jVar) {
        if (!p() || jVar.h()) {
            return i.k(jVar);
        }
        q(jVar);
        return new i(jVar, jVar.d(), 2, null, false);
    }

    private i i(int i10, j jVar, boolean z10, int i11) {
        b0 b0Var;
        if (p() && !z10 && (b0Var = this.f36094a) != null && b0Var.o() != 0 && jVar.c() != null) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(jVar.c());
            calendar.add(13, this.f36094a.o());
            if (new Date().before(calendar.getTime())) {
                q(jVar);
                return i.l(jVar);
            }
        }
        i k10 = k(i10, jVar, 0, i11, jVar.g());
        if (k10.j()) {
            q(jVar);
            if (p()) {
                f36088j.f(jVar);
            }
        } else {
            a(k10, true);
        }
        return k10;
    }

    private i j(int i10, j jVar, int i11) {
        q(jVar);
        i k10 = k(i10, jVar, jVar.f(), i11, null);
        a(k10, false);
        return k10;
    }

    private i k(int i10, j jVar, int i11, int i12, Date date) {
        if (!p()) {
            date = null;
        }
        Date date2 = date;
        b0 b0Var = this.f36094a;
        boolean z10 = true;
        boolean d10 = b0Var != null ? b0Var.d() : true;
        if (d10) {
            if (i12 == 0) {
                i12 = this.f36097d;
            }
            if (i12 == -1) {
                i12 = 0;
            }
        }
        s3.c f10 = this.f36095b.f(this.f36098e, i10, i11, i12, date2);
        if (!f10.c()) {
            return i.a(jVar, f10.b(), f10.a());
        }
        jVar.j(new Date());
        if (f10.d()) {
            return i.l(jVar);
        }
        ArrayList arrayList = new ArrayList(f10.getData());
        Date e10 = i11 == 0 ? f10.e() : jVar.g();
        if (d10 && i12 > 0 && arrayList.size() == i12) {
            z10 = false;
        }
        jVar.k(z10, e10, i11 + arrayList.size(), UUID.randomUUID().toString());
        return new i(jVar, jVar.d(), 3, arrayList, false);
    }

    private static Cursor o(b0 b0Var, String str) {
        MatrixCursor matrixCursor = new MatrixCursor(f36093o);
        if (g0.f34473r.i(str) && b0Var != null && b0Var.getFilter().e() != null) {
            j jVar = new j(new s3.a(b0Var));
            int e10 = b0Var.getFilter().e().e();
            ArrayList arrayList = new ArrayList();
            for (String str2 : b0Var.getFilter().e().b()) {
                if (b0Var.l(str2) != null) {
                    arrayList.add(str2);
                }
            }
            if (arrayList.size() != 0) {
                Integer num = 0;
                for (String str3 : f36088j.b(jVar, arrayList, str, e10)) {
                    matrixCursor.addRow(new String[]{num.toString(), str3, str3});
                    num = Integer.valueOf(num.intValue() + 1);
                }
            }
        }
        return matrixCursor;
    }

    private boolean p() {
        if (f36089k || !this.f36095b.h()) {
            return false;
        }
        b0 b0Var = this.f36094a;
        return b0Var == null || b0Var.m();
    }

    private int q(j jVar) {
        if (this.f36100g == null) {
            r3.f fVar = new r3.f();
            if (p()) {
                Iterator it = f36088j.e(jVar).iterator();
                while (it.hasNext()) {
                    fVar.z((r3.b) it.next());
                }
            }
            this.f36100g = fVar;
        }
        return this.f36100g.size();
    }

    private void t(t0 t0Var) {
        this.f36096c = t0Var;
        this.f36095b = g0.f34456a.s(f3.b.e(this.f36102i, this.f36094a.getParent().h0()));
    }

    static void v(h hVar) {
        h hVar2 = f36088j;
        if (hVar2 != null) {
            hVar2.a();
        }
        f36088j = hVar;
    }

    private void w(i iVar, boolean z10) {
        if (z10) {
            this.f36100g = new r3.f();
        }
        r3.f fVar = this.f36100g;
        if (fVar == null) {
            return;
        }
        Iterator it = iVar.b().iterator();
        while (it.hasNext()) {
            fVar.z((r3.b) it.next());
        }
        if (p()) {
            if (z10) {
                try {
                    f36088j.d(iVar.c());
                } catch (g e10) {
                    g0.f34465j.e("EntityStorage error", e10);
                    f36089k = true;
                }
            }
            if (iVar.b().size() != 0) {
                f36088j.g(iVar.c(), iVar.b());
                return;
            }
            return;
        }
        this.f36101h = iVar.c();
    }

    public String[] b() {
        return new String[0];
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    public String[] e() {
        return new String[0];
    }

    public i g(int i10, int i11, int i12) {
        j f10 = f(this.f36098e);
        if (i11 == 1) {
            return i(i10, f10, false, i12);
        }
        if (i11 == 2) {
            return f10.i() ? i.l(f10) : j(i10, f10, i12);
        }
        if (i11 == 3) {
            return i(i10, f10, true, i12);
        }
        if (i11 == 4) {
            return h(f10);
        }
        throw new IllegalArgumentException(String.format("Invalid requestType (%s)", Integer.valueOf(i11)));
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        int match = f36091m.match(uri);
        if (match == 0) {
            return "vnd.android.cursor.dir/com.artech.data.entities";
        }
        if (match == 1) {
            return "vnd.android.cursor.item/com.artech.data.entity";
        }
        if (match == 2) {
            return "vnd.android.cursor.dir/vnd.android.search.suggest";
        }
        throw new IllegalArgumentException("Unknown URL " + uri);
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    public s3.a l() {
        return this.f36098e;
    }

    public r3.f m() {
        return this.f36100g != null ? new r3.f(this.f36100g) : new r3.f();
    }

    public int n() {
        return this.f36097d;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return false;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        b0 b10;
        String i10 = uri.getPathSegments().size() > 2 ? v.i(uri.getLastPathSegment()) : null;
        int match = f36091m.match(uri);
        if (match == 0) {
            b10 = i0.b();
        } else {
            if (match != 2) {
                return null;
            }
            b10 = i0.b();
            i10 = strArr2[0];
        }
        return o(b10, i10);
    }

    public void r(s3.a aVar) {
        if (this.f36098e == null || !this.f36099f.equalsIgnoreCase(aVar.toString())) {
            this.f36098e = aVar;
            this.f36099f = aVar.toString();
            this.f36100g = null;
            this.f36101h = null;
        }
    }

    public void s(b0 b0Var, f3.b bVar) {
        this.f36094a = b0Var;
        this.f36102i = bVar;
        t(b0Var.i());
    }

    public void u(int i10) {
        this.f36097d = i10;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }
}
