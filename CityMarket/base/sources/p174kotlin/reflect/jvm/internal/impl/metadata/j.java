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
import p174kotlin.reflect.jvm.internal.impl.protobuf.p;
import p174kotlin.reflect.jvm.internal.impl.protobuf.q;
import p174kotlin.reflect.jvm.internal.impl.protobuf.v;

/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes3.dex */
public final class j extends h implements q {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final j f32258g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f32259h = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f32260a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f32261b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List<ProtoBuf$Type> f32262c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f32263d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte f32264e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f32265f;

    /* JADX INFO: compiled from: ProtoBuf.java */
    public static class a extends p174kotlin.reflect.jvm.internal.impl.protobuf.b<j> {
        @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.r
        public final Object a(d dVar, f fVar) {
            return new j(dVar, fVar);
        }
    }

    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends h.b<j, b> implements q {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f32266b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public List<ProtoBuf$Type> f32267c = Collections.emptyList();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f32268d = -1;

        private b() {
        }

        public static b m() {
            return new b();
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0404a, kotlin.reflect.jvm.internal.impl.protobuf.p.a
        public final /* bridge */ /* synthetic */ p.a S(d dVar, f fVar) throws Throwable {
            p(dVar, fVar);
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.p.a
        public final p b() {
            j jVarN = n();
            if (jVarN.a()) {
                return jVarN;
            }
            throw new v(jVarN);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.b, p174kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0404a
        /* JADX INFO: renamed from: clone */
        public final Object i() {
            b bVar = new b();
            bVar.o(n());
            return bVar;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.b, p174kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0404a
        /* JADX INFO: renamed from: i */
        public final p174kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0404a clone() {
            b bVar = new b();
            bVar.o(n());
            return bVar;
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0404a
        /* JADX INFO: renamed from: j */
        public final /* bridge */ /* synthetic */ p174kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0404a S(d dVar, f fVar) throws Throwable {
            p(dVar, fVar);
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.b
        /* JADX INFO: renamed from: k */
        public final h.b clone() {
            b bVar = new b();
            bVar.o(n());
            return bVar;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.b
        public final /* bridge */ /* synthetic */ h.b l(h hVar) {
            o((j) hVar);
            return this;
        }

        public final j n() {
            j jVar = new j(this);
            int i10 = this.f32266b;
            if ((i10 & 1) == 1) {
                this.f32267c = Collections.unmodifiableList(this.f32267c);
                this.f32266b &= -2;
            }
            jVar.f32262c = this.f32267c;
            int i11 = (i10 & 2) != 2 ? 0 : 1;
            jVar.f32263d = this.f32268d;
            jVar.f32261b = i11;
            return jVar;
        }

        public final void o(j jVar) {
            if (jVar == j.f32258g) {
                return;
            }
            if (!jVar.f32262c.isEmpty()) {
                if (this.f32267c.isEmpty()) {
                    this.f32267c = jVar.f32262c;
                    this.f32266b &= -2;
                } else {
                    if ((this.f32266b & 1) != 1) {
                        this.f32267c = new ArrayList(this.f32267c);
                        this.f32266b |= 1;
                    }
                    this.f32267c.addAll(jVar.f32262c);
                }
            }
            if ((jVar.f32261b & 1) == 1) {
                int i10 = jVar.f32263d;
                this.f32266b |= 2;
                this.f32268d = i10;
            }
            this.f32467a = this.f32467a.c(jVar.f32260a);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0019  */
        public final void p(d dVar, f fVar) throws Throwable {
            j jVar = null;
            try {
                try {
                    o((j) j.f32259h.a(dVar, fVar));
                } catch (p174kotlin.reflect.jvm.internal.impl.protobuf.j e10) {
                    j jVar2 = (j) e10.f32485a;
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        jVar = jVar2;
                        if (jVar != null) {
                            o(jVar);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (jVar != null) {
                    o(jVar);
                }
                throw th;
            }
        }
    }

    static {
        j jVar = new j(true);
        f32258g = jVar;
        jVar.f32262c = Collections.emptyList();
        jVar.f32263d = -1;
    }

    private j(d dVar, f fVar) {
        this.f32264e = (byte) -1;
        this.f32265f = -1;
        this.f32262c = Collections.emptyList();
        this.f32263d = -1;
        c.b bVarP = c.p();
        e eVarJ = e.j(bVarP, 1);
        boolean z10 = false;
        boolean z11 = false;
        while (!z10) {
            try {
                try {
                    int iO = dVar.o();
                    if (iO != 0) {
                        if (iO == 10) {
                            if (!z11) {
                                this.f32262c = new ArrayList();
                                z11 = true;
                            }
                            this.f32262c.add((ProtoBuf$Type) dVar.h(ProtoBuf$Type.f32005u, fVar));
                        } else if (iO == 16) {
                            this.f32261b |= 1;
                            this.f32263d = dVar.l();
                        } else if (!dVar.r(iO, eVarJ)) {
                        }
                    }
                    z10 = true;
                } catch (Throwable th) {
                    if (z11) {
                        this.f32262c = Collections.unmodifiableList(this.f32262c);
                    }
                    try {
                        eVarJ.i();
                    } catch (IOException unused) {
                    } finally {
                        this.f32260a = bVarP.c();
                    }
                    throw th;
                }
            } catch (p174kotlin.reflect.jvm.internal.impl.protobuf.j e10) {
                e10.f32485a = this;
                throw e10;
            } catch (IOException e11) {
                p174kotlin.reflect.jvm.internal.impl.protobuf.j jVar = new p174kotlin.reflect.jvm.internal.impl.protobuf.j(e11.getMessage());
                jVar.f32485a = this;
                throw jVar;
            }
        }
        if (z11) {
            this.f32262c = Collections.unmodifiableList(this.f32262c);
        }
        try {
            eVarJ.i();
        } catch (IOException unused2) {
        } finally {
            this.f32260a = bVarP.c();
        }
    }

    private j(h.b bVar) {
        super(bVar);
        this.f32264e = (byte) -1;
        this.f32265f = -1;
        this.f32260a = bVar.f32467a;
    }

    private j(boolean z10) {
        this.f32264e = (byte) -1;
        this.f32265f = -1;
        this.f32260a = c.f32436a;
    }

    public static b j(j jVar) {
        b bVarM = b.m();
        bVarM.o(jVar);
        return bVarM;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.q
    public final boolean a() {
        byte b10 = this.f32264e;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        for (int i10 = 0; i10 < this.f32262c.size(); i10++) {
            if (!this.f32262c.get(i10).a()) {
                this.f32264e = (byte) 0;
                return false;
            }
        }
        this.f32264e = (byte) 1;
        return true;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.p
    public final p.a c() {
        return j(this);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.p
    public final int d() {
        int i10 = this.f32265f;
        if (i10 != -1) {
            return i10;
        }
        int iB = 0;
        for (int i11 = 0; i11 < this.f32262c.size(); i11++) {
            iB += e.d(1, this.f32262c.get(i11));
        }
        if ((this.f32261b & 1) == 1) {
            iB += e.b(2, this.f32263d);
        }
        int size = this.f32260a.size() + iB;
        this.f32265f = size;
        return size;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.p
    public final p.a f() {
        return b.m();
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.p
    public final void h(e eVar) {
        d();
        for (int i10 = 0; i10 < this.f32262c.size(); i10++) {
            eVar.o(1, this.f32262c.get(i10));
        }
        if ((this.f32261b & 1) == 1) {
            eVar.m(2, this.f32263d);
        }
        eVar.r(this.f32260a);
    }

    public final b k() {
        return j(this);
    }
}
