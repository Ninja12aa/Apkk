package c6;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.JarURLConnection;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import okio.Sink;
import okio.Source;
import okio.j0;
import okio.o0;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class l extends okio.j {

    /* renamed from: g, reason: collision with root package name */
    private static final a f5787g = new a(null);

    /* renamed from: h, reason: collision with root package name */
    private static final o0 f5788h = o0.a.e(o0.f14208e, "/", false, 1, null);

    /* renamed from: b, reason: collision with root package name */
    private final ClassLoader f5789b;

    /* renamed from: e, reason: collision with root package name */
    private final okio.j f5790e;

    /* renamed from: f, reason: collision with root package name */
    private final Lazy f5791f;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a {
        public /* synthetic */ a(s5.f fVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean c(o0 o0Var) {
            return !kotlin.text.l.p(o0Var.e(), ".class", true);
        }

        public final o0 b() {
            return l.f5788h;
        }

        public final o0 d(o0 o0Var, o0 o0Var2) {
            s5.h.f(o0Var, "<this>");
            s5.h.f(o0Var2, "base");
            return b().i(kotlin.text.l.x(kotlin.text.l.i0(o0Var.toString(), o0Var2.toString()), '\\', '/', false, 4, null));
        }

        private a() {
        }
    }

    public l(ClassLoader classLoader, boolean z6, okio.j jVar) {
        s5.h.f(classLoader, "classLoader");
        s5.h.f(jVar, "systemFileSystem");
        this.f5789b = classLoader;
        this.f5790e = jVar;
        this.f5791f = g5.h.a(new Function0() { // from class: c6.j
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                List B;
                B = l.B(l.this);
                return B;
            }
        });
        if (z6) {
            y().size();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List B(l lVar) {
        return lVar.R(lVar.f5789b);
    }

    private final List R(ClassLoader classLoader) {
        Enumeration<URL> resources = classLoader.getResources("");
        s5.h.e(resources, "getResources(...)");
        ArrayList list = Collections.list(resources);
        s5.h.e(list, "list(...)");
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        int i6 = 0;
        int i7 = 0;
        while (i7 < size) {
            Object obj = list.get(i7);
            i7++;
            URL url = (URL) obj;
            s5.h.c(url);
            g5.k S = S(url);
            if (S != null) {
                arrayList.add(S);
            }
        }
        Enumeration<URL> resources2 = classLoader.getResources("META-INF/MANIFEST.MF");
        s5.h.e(resources2, "getResources(...)");
        ArrayList list2 = Collections.list(resources2);
        s5.h.e(list2, "list(...)");
        ArrayList arrayList2 = new ArrayList();
        int size2 = list2.size();
        while (i6 < size2) {
            Object obj2 = list2.get(i6);
            i6++;
            URL url2 = (URL) obj2;
            s5.h.c(url2);
            g5.k T = T(url2);
            if (T != null) {
                arrayList2.add(T);
            }
        }
        return kotlin.collections.m.N(arrayList, arrayList2);
    }

    private final g5.k S(URL url) {
        if (!s5.h.a(url.getProtocol(), "file")) {
            return null;
        }
        return g5.o.a(this.f5790e, o0.a.d(o0.f14208e, new File(url.toURI()), false, 1, null));
    }

    private final g5.k T(URL url) {
        int Y;
        String url2 = url.toString();
        s5.h.e(url2, "toString(...)");
        if (!kotlin.text.l.C(url2, "jar:file:", false, 2, null) || (Y = kotlin.text.l.Y(url2, "!", 0, false, 6, null)) == -1) {
            return null;
        }
        o0.a aVar = o0.f14208e;
        String substring = url2.substring(4, Y);
        s5.h.e(substring, "substring(...)");
        return g5.o.a(r.h(o0.a.d(aVar, new File(URI.create(substring)), false, 1, null), this.f5790e, new Function1() { // from class: c6.k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                boolean W;
                W = l.W((n) obj);
                return Boolean.valueOf(W);
            }
        }), f5788h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean W(n nVar) {
        s5.h.f(nVar, "entry");
        return f5787g.c(nVar.b());
    }

    private final String b0(o0 o0Var) {
        return m(o0Var).h(f5788h).toString();
    }

    private final o0 m(o0 o0Var) {
        return f5788h.k(o0Var, true);
    }

    private final List y() {
        return (List) this.f5791f.getValue();
    }

    @Override // okio.j
    public Sink appendingSink(o0 o0Var, boolean z6) {
        s5.h.f(o0Var, "file");
        throw new IOException(this + " is read-only");
    }

    @Override // okio.j
    public void atomicMove(o0 o0Var, o0 o0Var2) {
        s5.h.f(o0Var, "source");
        s5.h.f(o0Var2, "target");
        throw new IOException(this + " is read-only");
    }

    @Override // okio.j
    public o0 canonicalize(o0 o0Var) {
        s5.h.f(o0Var, "path");
        return m(o0Var);
    }

    @Override // okio.j
    public void createDirectory(o0 o0Var, boolean z6) {
        s5.h.f(o0Var, "dir");
        throw new IOException(this + " is read-only");
    }

    @Override // okio.j
    public void createSymlink(o0 o0Var, o0 o0Var2) {
        s5.h.f(o0Var, "source");
        s5.h.f(o0Var2, "target");
        throw new IOException(this + " is read-only");
    }

    @Override // okio.j
    public void delete(o0 o0Var, boolean z6) {
        s5.h.f(o0Var, "path");
        throw new IOException(this + " is read-only");
    }

    @Override // okio.j
    public List list(o0 o0Var) {
        s5.h.f(o0Var, "dir");
        String b02 = b0(o0Var);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        boolean z6 = false;
        for (g5.k kVar : y()) {
            okio.j jVar = (okio.j) kVar.a();
            o0 o0Var2 = (o0) kVar.b();
            try {
                List list = jVar.list(o0Var2.i(b02));
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (f5787g.c((o0) obj)) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(kotlin.collections.m.t(arrayList, 10));
                int size = arrayList.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj2 = arrayList.get(i6);
                    i6++;
                    arrayList2.add(f5787g.d((o0) obj2, o0Var2));
                }
                kotlin.collections.m.w(linkedHashSet, arrayList2);
                z6 = true;
            } catch (IOException unused) {
            }
        }
        if (z6) {
            return kotlin.collections.m.T(linkedHashSet);
        }
        throw new FileNotFoundException("file not found: " + o0Var);
    }

    @Override // okio.j
    public List listOrNull(o0 o0Var) {
        s5.h.f(o0Var, "dir");
        String b02 = b0(o0Var);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = y().iterator();
        boolean z6 = false;
        while (true) {
            ArrayList arrayList = null;
            if (!it.hasNext()) {
                break;
            }
            g5.k kVar = (g5.k) it.next();
            okio.j jVar = (okio.j) kVar.a();
            o0 o0Var2 = (o0) kVar.b();
            List listOrNull = jVar.listOrNull(o0Var2.i(b02));
            if (listOrNull != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : listOrNull) {
                    if (f5787g.c((o0) obj)) {
                        arrayList2.add(obj);
                    }
                }
                ArrayList arrayList3 = new ArrayList(kotlin.collections.m.t(arrayList2, 10));
                int size = arrayList2.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj2 = arrayList2.get(i6);
                    i6++;
                    arrayList3.add(f5787g.d((o0) obj2, o0Var2));
                }
                arrayList = arrayList3;
            }
            if (arrayList != null) {
                kotlin.collections.m.w(linkedHashSet, arrayList);
                z6 = true;
            }
        }
        if (!z6) {
            return null;
        }
        return kotlin.collections.m.T(linkedHashSet);
    }

    @Override // okio.j
    public okio.i metadataOrNull(o0 o0Var) {
        s5.h.f(o0Var, "path");
        if (!f5787g.c(o0Var)) {
            return null;
        }
        String b02 = b0(o0Var);
        for (g5.k kVar : y()) {
            okio.i metadataOrNull = ((okio.j) kVar.a()).metadataOrNull(((o0) kVar.b()).i(b02));
            if (metadataOrNull != null) {
                return metadataOrNull;
            }
        }
        return null;
    }

    @Override // okio.j
    public okio.h openReadOnly(o0 o0Var) {
        s5.h.f(o0Var, "file");
        if (f5787g.c(o0Var)) {
            String b02 = b0(o0Var);
            for (g5.k kVar : y()) {
                try {
                    return ((okio.j) kVar.a()).openReadOnly(((o0) kVar.b()).i(b02));
                } catch (FileNotFoundException unused) {
                }
            }
            throw new FileNotFoundException("file not found: " + o0Var);
        }
        throw new FileNotFoundException("file not found: " + o0Var);
    }

    @Override // okio.j
    public okio.h openReadWrite(o0 o0Var, boolean z6, boolean z7) {
        s5.h.f(o0Var, "file");
        throw new IOException("resources are not writable");
    }

    @Override // okio.j
    public Sink sink(o0 o0Var, boolean z6) {
        s5.h.f(o0Var, "file");
        throw new IOException(this + " is read-only");
    }

    @Override // okio.j
    public Source source(o0 o0Var) {
        s5.h.f(o0Var, "file");
        if (f5787g.c(o0Var)) {
            o0 o0Var2 = f5788h;
            URL resource = this.f5789b.getResource(o0.l(o0Var2, o0Var, false, 2, null).h(o0Var2).toString());
            if (resource != null) {
                URLConnection openConnection = resource.openConnection();
                if (openConnection instanceof JarURLConnection) {
                    ((JarURLConnection) openConnection).setUseCaches(false);
                }
                InputStream inputStream = openConnection.getInputStream();
                s5.h.e(inputStream, "getInputStream(...)");
                return j0.i(inputStream);
            }
            throw new FileNotFoundException("file not found: " + o0Var);
        }
        throw new FileNotFoundException("file not found: " + o0Var);
    }

    public /* synthetic */ l(ClassLoader classLoader, boolean z6, okio.j jVar, int i6, s5.f fVar) {
        this(classLoader, z6, (i6 & 4) != 0 ? okio.j.SYSTEM : jVar);
    }
}
