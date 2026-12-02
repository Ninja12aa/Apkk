package okio;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.zip.Inflater;
import okio.o0;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class y0 extends j {

    /* renamed from: h, reason: collision with root package name */
    private static final a f14262h = new a(null);

    /* renamed from: i, reason: collision with root package name */
    private static final o0 f14263i = o0.a.e(o0.f14208e, "/", false, 1, null);

    /* renamed from: b, reason: collision with root package name */
    private final o0 f14264b;

    /* renamed from: e, reason: collision with root package name */
    private final j f14265e;

    /* renamed from: f, reason: collision with root package name */
    private final Map f14266f;

    /* renamed from: g, reason: collision with root package name */
    private final String f14267g;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static final class a {
        public /* synthetic */ a(s5.f fVar) {
            this();
        }

        private a() {
        }
    }

    public y0(o0 o0Var, j jVar, Map map, String str) {
        s5.h.f(o0Var, "zipPath");
        s5.h.f(jVar, "fileSystem");
        s5.h.f(map, "entries");
        this.f14264b = o0Var;
        this.f14265e = jVar;
        this.f14266f = map;
        this.f14267g = str;
    }

    private final o0 b(o0 o0Var) {
        return f14263i.k(o0Var, true);
    }

    private final List c(o0 o0Var, boolean z6) {
        c6.n nVar = (c6.n) this.f14266f.get(b(o0Var));
        if (nVar == null) {
            if (!z6) {
                return null;
            }
            throw new IOException("not a directory: " + o0Var);
        }
        return kotlin.collections.m.T(nVar.c());
    }

    @Override // okio.j
    public Sink appendingSink(o0 o0Var, boolean z6) {
        s5.h.f(o0Var, "file");
        throw new IOException("zip file systems are read-only");
    }

    @Override // okio.j
    public void atomicMove(o0 o0Var, o0 o0Var2) {
        s5.h.f(o0Var, "source");
        s5.h.f(o0Var2, "target");
        throw new IOException("zip file systems are read-only");
    }

    @Override // okio.j
    public o0 canonicalize(o0 o0Var) {
        s5.h.f(o0Var, "path");
        o0 b7 = b(o0Var);
        if (this.f14266f.containsKey(b7)) {
            return b7;
        }
        throw new FileNotFoundException(String.valueOf(o0Var));
    }

    @Override // okio.j
    public void createDirectory(o0 o0Var, boolean z6) {
        s5.h.f(o0Var, "dir");
        throw new IOException("zip file systems are read-only");
    }

    @Override // okio.j
    public void createSymlink(o0 o0Var, o0 o0Var2) {
        s5.h.f(o0Var, "source");
        s5.h.f(o0Var2, "target");
        throw new IOException("zip file systems are read-only");
    }

    @Override // okio.j
    public void delete(o0 o0Var, boolean z6) {
        s5.h.f(o0Var, "path");
        throw new IOException("zip file systems are read-only");
    }

    @Override // okio.j
    public List list(o0 o0Var) {
        s5.h.f(o0Var, "dir");
        List c7 = c(o0Var, true);
        s5.h.c(c7);
        return c7;
    }

    @Override // okio.j
    public List listOrNull(o0 o0Var) {
        s5.h.f(o0Var, "dir");
        return c(o0Var, false);
    }

    @Override // okio.j
    public i metadataOrNull(o0 o0Var) {
        Throwable th;
        Throwable th2;
        s5.h.f(o0Var, "path");
        c6.n nVar = (c6.n) this.f14266f.get(b(o0Var));
        Long l6 = null;
        if (nVar == null) {
            return null;
        }
        if (nVar.i() != -1) {
            h openReadOnly = this.f14265e.openReadOnly(this.f14264b);
            try {
                BufferedSource c7 = j0.c(openReadOnly.W(nVar.i()));
                try {
                    nVar = c6.r.n(c7, nVar);
                    if (c7 != null) {
                        try {
                            c7.close();
                        } catch (Throwable th3) {
                            th2 = th3;
                        }
                    }
                    th2 = null;
                } catch (Throwable th4) {
                    if (c7 != null) {
                        try {
                            c7.close();
                        } catch (Throwable th5) {
                            g5.b.a(th4, th5);
                        }
                    }
                    th2 = th4;
                    nVar = null;
                }
            } catch (Throwable th6) {
                if (openReadOnly != null) {
                    try {
                        openReadOnly.close();
                    } catch (Throwable th7) {
                        g5.b.a(th6, th7);
                    }
                }
                th = th6;
                nVar = null;
            }
            if (th2 == null) {
                if (openReadOnly != null) {
                    try {
                        openReadOnly.close();
                    } catch (Throwable th8) {
                        th = th8;
                    }
                }
                th = null;
                if (th != null) {
                    throw th;
                }
            } else {
                throw th2;
            }
        }
        boolean z6 = !nVar.k();
        boolean k6 = nVar.k();
        if (!nVar.k()) {
            l6 = Long.valueOf(nVar.j());
        }
        return new i(z6, k6, null, l6, nVar.f(), nVar.h(), nVar.g(), null, 128, null);
    }

    @Override // okio.j
    public h openReadOnly(o0 o0Var) {
        s5.h.f(o0Var, "file");
        throw new UnsupportedOperationException("not implemented yet!");
    }

    @Override // okio.j
    public h openReadWrite(o0 o0Var, boolean z6, boolean z7) {
        s5.h.f(o0Var, "file");
        throw new IOException("zip entries are not writable");
    }

    @Override // okio.j
    public Sink sink(o0 o0Var, boolean z6) {
        s5.h.f(o0Var, "file");
        throw new IOException("zip file systems are read-only");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v8 */
    @Override // okio.j
    public Source source(o0 o0Var) {
        s5.h.f(o0Var, "file");
        c6.n nVar = (c6.n) this.f14266f.get(b(o0Var));
        if (nVar != null) {
            h openReadOnly = this.f14265e.openReadOnly(this.f14264b);
            BufferedSource th = null;
            try {
                BufferedSource c7 = j0.c(openReadOnly.W(nVar.i()));
                if (openReadOnly != null) {
                    try {
                        openReadOnly.close();
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
                th = th;
                th = c7;
            } catch (Throwable th3) {
                th = th3;
                if (openReadOnly != null) {
                    try {
                        openReadOnly.close();
                    } catch (Throwable th4) {
                        g5.b.a(th, th4);
                    }
                }
            }
            if (th == 0) {
                c6.r.r(th);
                if (nVar.e() == 0) {
                    return new c6.i(th, nVar.j(), true);
                }
                return new c6.i(new s(new c6.i(th, nVar.d(), true), new Inflater(true)), nVar.j(), false);
            }
            throw th;
        }
        throw new FileNotFoundException("no such file: " + o0Var);
    }
}
