package x9;

import com.google.android.gms.common.api.Api;
import java.io.File;
import java.util.ArrayDeque;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class g implements ga.d {

    /* renamed from: a, reason: collision with root package name */
    private final File f36146a;

    /* renamed from: b, reason: collision with root package name */
    private final h f36147b;

    /* renamed from: c, reason: collision with root package name */
    private final z9.l f36148c;

    /* renamed from: d, reason: collision with root package name */
    private final z9.l f36149d;

    /* renamed from: e, reason: collision with root package name */
    private final z9.p f36150e;

    /* renamed from: f, reason: collision with root package name */
    private final int f36151f;

    private static abstract class a extends c {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(File file) {
            super(file);
            aa.k.f(file, "rootDir");
        }
    }

    private final class b extends o9.b {

        /* renamed from: c, reason: collision with root package name */
        private final ArrayDeque f36152c;

        private final class a extends a {

            /* renamed from: b, reason: collision with root package name */
            private boolean f36154b;

            /* renamed from: c, reason: collision with root package name */
            private File[] f36155c;

            /* renamed from: d, reason: collision with root package name */
            private int f36156d;

            /* renamed from: e, reason: collision with root package name */
            private boolean f36157e;

            /* renamed from: f, reason: collision with root package name */
            final /* synthetic */ b f36158f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(b bVar, File file) {
                super(file);
                aa.k.f(file, "rootDir");
                this.f36158f = bVar;
            }

            @Override // x9.g.c
            public File b() {
                if (!this.f36157e && this.f36155c == null) {
                    z9.l lVar = g.this.f36148c;
                    if (lVar != null && !((Boolean) lVar.j(a())).booleanValue()) {
                        return null;
                    }
                    File[] listFiles = a().listFiles();
                    this.f36155c = listFiles;
                    if (listFiles == null) {
                        z9.p pVar = g.this.f36150e;
                        if (pVar != null) {
                            pVar.n(a(), new x9.a(a(), null, "Cannot list files in a directory", 2, null));
                        }
                        this.f36157e = true;
                    }
                }
                File[] fileArr = this.f36155c;
                if (fileArr != null) {
                    int i10 = this.f36156d;
                    aa.k.c(fileArr);
                    if (i10 < fileArr.length) {
                        File[] fileArr2 = this.f36155c;
                        aa.k.c(fileArr2);
                        int i11 = this.f36156d;
                        this.f36156d = i11 + 1;
                        return fileArr2[i11];
                    }
                }
                if (!this.f36154b) {
                    this.f36154b = true;
                    return a();
                }
                z9.l lVar2 = g.this.f36149d;
                if (lVar2 != null) {
                    lVar2.j(a());
                }
                return null;
            }
        }

        /* renamed from: x9.g$b$b, reason: collision with other inner class name */
        private final class C0320b extends c {

            /* renamed from: b, reason: collision with root package name */
            private boolean f36159b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ b f36160c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0320b(b bVar, File file) {
                super(file);
                aa.k.f(file, "rootFile");
                this.f36160c = bVar;
            }

            @Override // x9.g.c
            public File b() {
                if (this.f36159b) {
                    return null;
                }
                this.f36159b = true;
                return a();
            }
        }

        private final class c extends a {

            /* renamed from: b, reason: collision with root package name */
            private boolean f36161b;

            /* renamed from: c, reason: collision with root package name */
            private File[] f36162c;

            /* renamed from: d, reason: collision with root package name */
            private int f36163d;

            /* renamed from: e, reason: collision with root package name */
            final /* synthetic */ b f36164e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(b bVar, File file) {
                super(file);
                aa.k.f(file, "rootDir");
                this.f36164e = bVar;
            }

            /* JADX WARN: Code restructure failed: missing block: B:29:0x007f, code lost:
            
                if (r0.length == 0) goto L31;
             */
            @Override // x9.g.c
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public File b() {
                z9.p pVar;
                if (!this.f36161b) {
                    z9.l lVar = g.this.f36148c;
                    if (lVar != null && !((Boolean) lVar.j(a())).booleanValue()) {
                        return null;
                    }
                    this.f36161b = true;
                    return a();
                }
                File[] fileArr = this.f36162c;
                if (fileArr != null) {
                    int i10 = this.f36163d;
                    aa.k.c(fileArr);
                    if (i10 >= fileArr.length) {
                        z9.l lVar2 = g.this.f36149d;
                        if (lVar2 != null) {
                            lVar2.j(a());
                        }
                        return null;
                    }
                }
                if (this.f36162c == null) {
                    File[] listFiles = a().listFiles();
                    this.f36162c = listFiles;
                    if (listFiles == null && (pVar = g.this.f36150e) != null) {
                        pVar.n(a(), new x9.a(a(), null, "Cannot list files in a directory", 2, null));
                    }
                    File[] fileArr2 = this.f36162c;
                    if (fileArr2 != null) {
                        aa.k.c(fileArr2);
                    }
                    z9.l lVar3 = g.this.f36149d;
                    if (lVar3 != null) {
                        lVar3.j(a());
                    }
                    return null;
                }
                File[] fileArr3 = this.f36162c;
                aa.k.c(fileArr3);
                int i11 = this.f36163d;
                this.f36163d = i11 + 1;
                return fileArr3[i11];
            }
        }

        public /* synthetic */ class d {

            /* renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f36165a;

            static {
                int[] iArr = new int[h.values().length];
                try {
                    iArr[h.TOP_DOWN.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[h.BOTTOM_UP.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f36165a = iArr;
            }
        }

        public b() {
            ArrayDeque arrayDeque = new ArrayDeque();
            this.f36152c = arrayDeque;
            if (g.this.f36146a.isDirectory()) {
                arrayDeque.push(e(g.this.f36146a));
            } else if (g.this.f36146a.isFile()) {
                arrayDeque.push(new C0320b(this, g.this.f36146a));
            } else {
                b();
            }
        }

        private final a e(File file) {
            int i10 = d.f36165a[g.this.f36147b.ordinal()];
            if (i10 == 1) {
                return new c(this, file);
            }
            if (i10 == 2) {
                return new a(this, file);
            }
            throw new n9.l();
        }

        private final File f() {
            File b10;
            while (true) {
                c cVar = (c) this.f36152c.peek();
                if (cVar == null) {
                    return null;
                }
                b10 = cVar.b();
                if (b10 == null) {
                    this.f36152c.pop();
                } else {
                    if (aa.k.a(b10, cVar.a()) || !b10.isDirectory() || this.f36152c.size() >= g.this.f36151f) {
                        break;
                    }
                    this.f36152c.push(e(b10));
                }
            }
            return b10;
        }

        @Override // o9.b
        protected void a() {
            File f10 = f();
            if (f10 != null) {
                c(f10);
            } else {
                b();
            }
        }
    }

    private static abstract class c {

        /* renamed from: a, reason: collision with root package name */
        private final File f36166a;

        public c(File file) {
            aa.k.f(file, "root");
            this.f36166a = file;
        }

        public final File a() {
            return this.f36166a;
        }

        public abstract File b();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public g(File file, h hVar) {
        this(file, hVar, null, null, null, 0, 32, null);
        aa.k.f(file, "start");
        aa.k.f(hVar, "direction");
    }

    @Override // ga.d
    public Iterator iterator() {
        return new b();
    }

    private g(File file, h hVar, z9.l lVar, z9.l lVar2, z9.p pVar, int i10) {
        this.f36146a = file;
        this.f36147b = hVar;
        this.f36148c = lVar;
        this.f36149d = lVar2;
        this.f36150e = pVar;
        this.f36151f = i10;
    }

    /* synthetic */ g(File file, h hVar, z9.l lVar, z9.l lVar2, z9.p pVar, int i10, int i11, aa.g gVar) {
        this(file, (i11 & 2) != 0 ? h.TOP_DOWN : hVar, lVar, lVar2, pVar, (i11 & 32) != 0 ? Api.BaseClientBuilder.API_PRIORITY_OTHER : i10);
    }
}
