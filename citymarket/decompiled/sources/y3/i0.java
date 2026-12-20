package y3;

import android.graphics.Typeface;
import android.net.Uri;
import android.os.Build;
import i2.g;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.ListIterator;

/* loaded from: classes.dex */
public class i0 implements u3.k {

    /* renamed from: a, reason: collision with root package name */
    private final HashMap f36270a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    private final List f36271b = new ArrayList();

    class a implements g.c {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f36272a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f36273b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f36274c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f36275d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f36276e;

        a(int i10, boolean z10, String str, String str2, String str3) {
            this.f36272a = i10;
            this.f36273b = z10;
            this.f36274c = str;
            this.f36275d = str2;
            this.f36276e = str3;
        }

        @Override // i2.g.c
        public void a() {
            u3.g0.f34465j.c(String.format("Font '%s' download failed from %s", this.f36275d, this.f36276e));
        }

        @Override // i2.g.c
        public void b(int i10) {
        }

        @Override // i2.g.c
        public void c(Uri uri, String str) {
            Typeface i10 = i0.this.i(u3.g0.f34461f.h(uri.toString().substring(uri.toString().lastIndexOf(com.medallia.digital.mobilesdk.o2.f23978c) + 1)), this.f36272a, this.f36273b);
            if (i10 == null) {
                u3.g0.f34465j.c(String.format("Font '%s' file not found at %s", this.f36274c, uri.toString()));
                i10 = i0.this.k(this.f36275d, this.f36272a, this.f36273b);
            }
            i0.this.f(this.f36274c, i10);
        }
    }

    private static class b {

        /* renamed from: a, reason: collision with root package name */
        private final String f36278a;

        /* renamed from: b, reason: collision with root package name */
        private final z3.d f36279b;

        public b(String str, z3.d dVar) {
            this.f36278a = str;
            this.f36279b = dVar;
        }

        public String a() {
            return this.f36278a;
        }

        public z3.d b() {
            return this.f36279b;
        }
    }

    private boolean e(String str) {
        for (b bVar : this.f36271b) {
            if (x3.v.d(bVar.a()) && bVar.a().equals(str)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(String str, Typeface typeface) {
        this.f36270a.put(str, typeface);
        m(str);
    }

    private String g(String str, int i10, boolean z10) {
        return str.replace(".", "_") + "," + i10 + "," + z10;
    }

    private String h(String str, p3.l lVar) {
        p3.o g10 = lVar.g(str);
        if (g10 == null) {
            u3.g0.f34465j.c("Font '" + str + "' not found in theme class '" + lVar.j() + "'");
            return null;
        }
        String a10 = g10.a();
        if (a10 != null) {
            return a10;
        }
        u3.g0.f34465j.c("Font file name was empty for theme '" + lVar.j() + "'");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Typeface i(String str, int i10, boolean z10) {
        Typeface.Builder weight;
        Typeface.Builder italic;
        Typeface build;
        File file = new File(u3.g0.f34456a.i().getExternalFilesDir("Fonts"), str);
        if (!file.exists()) {
            return null;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            weight = h0.a(file).setWeight(i10);
            italic = weight.setItalic(z10);
            build = italic.build();
            if (build != null) {
                return build;
            }
        }
        Typeface createFromFile = Typeface.createFromFile(file);
        if (createFromFile == null || createFromFile.equals(Typeface.DEFAULT)) {
            return null;
        }
        return createFromFile;
    }

    private boolean j(String str, String str2, int i10, boolean z10) {
        if (!str.endsWith(".ttf") && !str.endsWith(".otf")) {
            u3.g0.f34465j.c(String.format("Unsupported Font file format for %s", str));
            return false;
        }
        String g10 = g(str2, i10, z10);
        if (e(g10) || !u3.g0.f34461f.d()) {
            return false;
        }
        String h10 = u3.g0.f34456a.get().f27247h.h(str);
        i2.g.f(Uri.parse(h10), u3.g0.f34456a.i(), "Fonts", new a(i10, z10, g10, str, h10));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Typeface k(String str, int i10, boolean z10) {
        Typeface typeface = Typeface.DEFAULT;
        if (Build.VERSION.SDK_INT >= 28) {
            typeface = Typeface.create(typeface, i10, z10);
        }
        if (str != null && !str.isEmpty()) {
            for (String str2 : u3.g0.f34473r.c(str, ',')) {
                Typeface create = Typeface.create(str2, 0);
                if (Build.VERSION.SDK_INT >= 28) {
                    create = Typeface.create(create, i10, z10);
                }
                if (!typeface.equals(create)) {
                    return create;
                }
            }
        }
        return typeface;
    }

    private Typeface l(String str, p3.l lVar, int i10, boolean z10) {
        String h10 = h(str, lVar);
        Typeface typeface = null;
        if (x3.v.d(h10)) {
            Typeface a10 = u3.g0.f34457b.a(h10, i10, z10);
            if (a10 == null) {
                a10 = i(h10, i10, z10);
            }
            if (a10 == null && j(h10, str, i10, z10)) {
                return null;
            }
            typeface = a10;
        }
        return typeface == null ? k(h10, i10, z10) : typeface;
    }

    private void m(String str) {
        ListIterator listIterator = this.f36271b.listIterator();
        while (listIterator.hasNext()) {
            b bVar = (b) listIterator.next();
            if (x3.v.d(bVar.a()) && bVar.a().equals(str) && bVar.b() != null) {
                bVar.b().a((Typeface) this.f36270a.get(str));
                listIterator.remove();
            }
        }
    }

    @Override // u3.k
    public Typeface a(p3.l lVar, String str, int i10, boolean z10, z3.d dVar) {
        String g10 = g(str, i10, z10);
        if (this.f36270a.containsKey(g10)) {
            return (Typeface) this.f36270a.get(g10);
        }
        if (e(g10)) {
            this.f36271b.add(new b(g10, dVar));
            return null;
        }
        Typeface l10 = l(str, lVar, i10, z10);
        if (l10 == null) {
            this.f36271b.add(new b(g10, dVar));
        } else {
            this.f36270a.put(g10, l10);
        }
        return l10;
    }
}
