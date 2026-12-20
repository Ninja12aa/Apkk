package p174kotlin.reflect.jvm.internal.impl.metadata;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p174kotlin.reflect.jvm.internal.impl.protobuf.c;
import p174kotlin.reflect.jvm.internal.impl.protobuf.d;
import p174kotlin.reflect.jvm.internal.impl.protobuf.e;
import p174kotlin.reflect.jvm.internal.impl.protobuf.f;
import p174kotlin.reflect.jvm.internal.impl.protobuf.h;
import p174kotlin.reflect.jvm.internal.impl.protobuf.j;
import p174kotlin.reflect.jvm.internal.impl.protobuf.p;
import p174kotlin.reflect.jvm.internal.impl.protobuf.v;

/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends h.d<a> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f32091i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final C0400a f32092j = new C0400a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f32093b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f32094c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f32095d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public List<k> f32096e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List<Integer> f32097f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte f32098g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f32099h;

    /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.metadata.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static class C0400a extends p174kotlin.reflect.jvm.internal.impl.protobuf.b<a> {
        @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.r
        public final Object a(d dVar, f fVar) {
            return new a(dVar, fVar);
        }
    }

    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends h.c<a, b> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f32100d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f32101e = 6;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public List<k> f32102f = Collections.emptyList();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public List<Integer> f32103g = Collections.emptyList();

        private b() {
        }

        public static b o() {
            return new b();
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0404a, kotlin.reflect.jvm.internal.impl.protobuf.p.a
        public final /* bridge */ /* synthetic */ p.a S(d dVar, f fVar) throws Throwable {
            r(dVar, fVar);
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.p.a
        public final p b() {
            a aVarP = p();
            if (aVarP.a()) {
                return aVarP;
            }
            throw new v(aVarP);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.c, kotlin.reflect.jvm.internal.impl.protobuf.h.b, p174kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0404a
        /* JADX INFO: renamed from: clone */
        public final Object i() {
            b bVar = new b();
            bVar.q(p());
            return bVar;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.c, kotlin.reflect.jvm.internal.impl.protobuf.h.b, p174kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0404a
        /* JADX INFO: renamed from: i */
        public final p174kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0404a clone() {
            b bVar = new b();
            bVar.q(p());
            return bVar;
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0404a
        /* JADX INFO: renamed from: j */
        public final /* bridge */ /* synthetic */ p174kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0404a S(d dVar, f fVar) throws Throwable {
            r(dVar, fVar);
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.c, kotlin.reflect.jvm.internal.impl.protobuf.h.b
        /* JADX INFO: renamed from: k */
        public final h.b clone() {
            b bVar = new b();
            bVar.q(p());
            return bVar;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.b
        public final /* bridge */ /* synthetic */ h.b l(h hVar) {
            q((a) hVar);
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.c
        /* JADX INFO: renamed from: m */
        public final h.c i() {
            b bVar = new b();
            bVar.q(p());
            return bVar;
        }

        public final a p() {
            a aVar = new a(this);
            int i10 = this.f32100d;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            aVar.f32095d = this.f32101e;
            if ((i10 & 2) == 2) {
                this.f32102f = Collections.unmodifiableList(this.f32102f);
                this.f32100d &= -3;
            }
            aVar.f32096e = this.f32102f;
            if ((this.f32100d & 4) == 4) {
                this.f32103g = Collections.unmodifiableList(this.f32103g);
                this.f32100d &= -5;
            }
            aVar.f32097f = this.f32103g;
            aVar.f32094c = i11;
            return aVar;
        }

        public final void q(a aVar) {
            if (aVar == a.f32091i) {
                return;
            }
            if ((aVar.f32094c & 1) == 1) {
                int i10 = aVar.f32095d;
                this.f32100d = 1 | this.f32100d;
                this.f32101e = i10;
            }
            if (!aVar.f32096e.isEmpty()) {
                if (this.f32102f.isEmpty()) {
                    this.f32102f = aVar.f32096e;
                    this.f32100d &= -3;
                } else {
                    if ((this.f32100d & 2) != 2) {
                        this.f32102f = new ArrayList(this.f32102f);
                        this.f32100d |= 2;
                    }
                    this.f32102f.addAll(aVar.f32096e);
                }
            }
            if (!aVar.f32097f.isEmpty()) {
                if (this.f32103g.isEmpty()) {
                    this.f32103g = aVar.f32097f;
                    this.f32100d &= -5;
                } else {
                    if ((this.f32100d & 4) != 4) {
                        this.f32103g = new ArrayList(this.f32103g);
                        this.f32100d |= 4;
                    }
                    this.f32103g.addAll(aVar.f32097f);
                }
            }
            n(aVar);
            this.f32467a = this.f32467a.c(aVar.f32093b);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0019  */
        public final void r(d dVar, f fVar) throws Throwable {
            a aVar = null;
            try {
                try {
                    q((a) a.f32092j.a(dVar, fVar));
                } catch (j e10) {
                    a aVar2 = (a) e10.f32485a;
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        aVar = aVar2;
                        if (aVar != null) {
                            q(aVar);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (aVar != null) {
                    q(aVar);
                }
                throw th;
            }
        }
    }

    static {
        a aVar = new a(true);
        f32091i = aVar;
        aVar.f32095d = 6;
        aVar.f32096e = Collections.emptyList();
        aVar.f32097f = Collections.emptyList();
    }

    private a(d dVar, f fVar) {
        this.f32098g = (byte) -1;
        this.f32099h = -1;
        this.f32095d = 6;
        this.f32096e = Collections.emptyList();
        this.f32097f = Collections.emptyList();
        c.b bVarP = c.p();
        e eVarJ = e.j(bVarP, 1);
        boolean z10 = false;
        int i10 = 0;
        while (!z10) {
            try {
                try {
                    int iO = dVar.o();
                    if (iO != 0) {
                        if (iO == 8) {
                            this.f32094c |= 1;
                            this.f32095d = dVar.l();
                        } else if (iO == 18) {
                            if ((i10 & 2) != 2) {
                                this.f32096e = new ArrayList();
                                i10 |= 2;
                            }
                            this.f32096e.add((k) dVar.h(k.f32355m, fVar));
                        } else if (iO == 248) {
                            if ((i10 & 4) != 4) {
                                this.f32097f = new ArrayList();
                                i10 |= 4;
                            }
                            this.f32097f.add(Integer.valueOf(dVar.l()));
                        } else if (iO == 250) {
                            int iE = dVar.e(dVar.l());
                            if ((i10 & 4) != 4 && dVar.b() > 0) {
                                this.f32097f = new ArrayList();
                                i10 |= 4;
                            }
                            while (dVar.b() > 0) {
                                this.f32097f.add(Integer.valueOf(dVar.l()));
                            }
                            dVar.d(iE);
                        } else if (!p(dVar, eVarJ, fVar, iO)) {
                        }
                    }
                    z10 = true;
                } catch (j e10) {
                    e10.f32485a = this;
                    throw e10;
                } catch (IOException e11) {
                    j jVar = new j(e11.getMessage());
                    jVar.f32485a = this;
                    throw jVar;
                }
            } catch (Throwable th) {
                if ((i10 & 2) == 2) {
                    this.f32096e = Collections.unmodifiableList(this.f32096e);
                }
                if ((i10 & 4) == 4) {
                    this.f32097f = Collections.unmodifiableList(this.f32097f);
                }
                try {
                    eVarJ.i();
                } catch (IOException unused) {
                } finally {
                    this.f32093b = bVarP.c();
                }
                n();
                throw th;
            }
        }
        if ((i10 & 2) == 2) {
            this.f32096e = Collections.unmodifiableList(this.f32096e);
        }
        if ((i10 & 4) == 4) {
            this.f32097f = Collections.unmodifiableList(this.f32097f);
        }
        try {
            eVarJ.i();
        } catch (IOException unused2) {
        } finally {
            this.f32093b = bVarP.c();
        }
        n();
    }

    private a(h.c<a, ?> cVar) {
        super(cVar);
        this.f32098g = (byte) -1;
        this.f32099h = -1;
        this.f32093b = cVar.f32467a;
    }

    private a(boolean z10) {
        this.f32098g = (byte) -1;
        this.f32099h = -1;
        this.f32093b = c.f32436a;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.q
    public final boolean a() {
        byte b10 = this.f32098g;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        for (int i10 = 0; i10 < this.f32096e.size(); i10++) {
            if (!this.f32096e.get(i10).a()) {
                this.f32098g = (byte) 0;
                return false;
            }
        }
        if (j()) {
            this.f32098g = (byte) 1;
            return true;
        }
        this.f32098g = (byte) 0;
        return false;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.p
    public final p.a c() {
        b bVarO = b.o();
        bVarO.q(this);
        return bVarO;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.p
    public final int d() {
        int i10 = this.f32099h;
        if (i10 != -1) {
            return i10;
        }
        int iB = (this.f32094c & 1) == 1 ? e.b(1, this.f32095d) : 0;
        for (int i11 = 0; i11 < this.f32096e.size(); i11++) {
            iB += e.d(2, this.f32096e.get(i11));
        }
        int iC = 0;
        for (int i12 = 0; i12 < this.f32097f.size(); i12++) {
            iC += e.c(this.f32097f.get(i12).intValue());
        }
        int size = this.f32093b.size() + k() + (this.f32097f.size() * 2) + iB + iC;
        this.f32099h = size;
        return size;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.p
    public final p.a f() {
        return b.o();
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.q
    public final p g() {
        return f32091i;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.p
    public final void h(e eVar) {
        d();
        h.d<MessageType>.a aVarO = o();
        if ((this.f32094c & 1) == 1) {
            eVar.m(1, this.f32095d);
        }
        for (int i10 = 0; i10 < this.f32096e.size(); i10++) {
            eVar.o(2, this.f32096e.get(i10));
        }
        for (int i11 = 0; i11 < this.f32097f.size(); i11++) {
            eVar.m(31, this.f32097f.get(i11).intValue());
        }
        aVarO.a(19000, eVar);
        eVar.r(this.f32093b);
    }
}
