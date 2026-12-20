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
import p174kotlin.reflect.jvm.internal.impl.protobuf.q;
import p174kotlin.reflect.jvm.internal.impl.protobuf.v;

/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes3.dex */
public final class l extends h implements q {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final l f32373e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f32374f = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f32375a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List<ProtoBuf$VersionRequirement> f32376b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte f32377c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f32378d;

    /* JADX INFO: compiled from: ProtoBuf.java */
    public static class a extends p174kotlin.reflect.jvm.internal.impl.protobuf.b<l> {
        @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.r
        public final Object a(d dVar, f fVar) {
            return new l(dVar, fVar);
        }
    }

    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends h.b<l, b> implements q {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f32379b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public List<ProtoBuf$VersionRequirement> f32380c = Collections.emptyList();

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
            l lVarN = n();
            if (lVarN.a()) {
                return lVarN;
            }
            throw new v(lVarN);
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
            o((l) hVar);
            return this;
        }

        public final l n() {
            l lVar = new l(this);
            if ((this.f32379b & 1) == 1) {
                this.f32380c = Collections.unmodifiableList(this.f32380c);
                this.f32379b &= -2;
            }
            lVar.f32376b = this.f32380c;
            return lVar;
        }

        public final void o(l lVar) {
            if (lVar == l.f32373e) {
                return;
            }
            if (!lVar.f32376b.isEmpty()) {
                if (this.f32380c.isEmpty()) {
                    this.f32380c = lVar.f32376b;
                    this.f32379b &= -2;
                } else {
                    if ((this.f32379b & 1) != 1) {
                        this.f32380c = new ArrayList(this.f32380c);
                        this.f32379b |= 1;
                    }
                    this.f32380c.addAll(lVar.f32376b);
                }
            }
            this.f32467a = this.f32467a.c(lVar.f32375a);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0019  */
        public final void p(d dVar, f fVar) throws Throwable {
            l lVar = null;
            try {
                try {
                    o((l) l.f32374f.a(dVar, fVar));
                } catch (j e10) {
                    l lVar2 = (l) e10.f32485a;
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        lVar = lVar2;
                        if (lVar != null) {
                            o(lVar);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (lVar != null) {
                    o(lVar);
                }
                throw th;
            }
        }
    }

    static {
        l lVar = new l(true);
        f32373e = lVar;
        lVar.f32376b = Collections.emptyList();
    }

    private l(d dVar, f fVar) {
        this.f32377c = (byte) -1;
        this.f32378d = -1;
        this.f32376b = Collections.emptyList();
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
                                this.f32376b = new ArrayList();
                                z11 = true;
                            }
                            this.f32376b.add((ProtoBuf$VersionRequirement) dVar.h(ProtoBuf$VersionRequirement.f32073l, fVar));
                        } else if (!dVar.r(iO, eVarJ)) {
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
                if (z11) {
                    this.f32376b = Collections.unmodifiableList(this.f32376b);
                }
                try {
                    eVarJ.i();
                } catch (IOException unused) {
                } finally {
                    this.f32375a = bVarP.c();
                }
                throw th;
            }
        }
        if (z11) {
            this.f32376b = Collections.unmodifiableList(this.f32376b);
        }
        try {
            eVarJ.i();
        } catch (IOException unused2) {
        } finally {
            this.f32375a = bVarP.c();
        }
    }

    private l(h.b bVar) {
        super(bVar);
        this.f32377c = (byte) -1;
        this.f32378d = -1;
        this.f32375a = bVar.f32467a;
    }

    private l(boolean z10) {
        this.f32377c = (byte) -1;
        this.f32378d = -1;
        this.f32375a = c.f32436a;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.q
    public final boolean a() {
        byte b10 = this.f32377c;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        this.f32377c = (byte) 1;
        return true;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.p
    public final p.a c() {
        b bVarM = b.m();
        bVarM.o(this);
        return bVarM;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.p
    public final int d() {
        int i10 = this.f32378d;
        if (i10 != -1) {
            return i10;
        }
        int iD = 0;
        for (int i11 = 0; i11 < this.f32376b.size(); i11++) {
            iD += e.d(1, this.f32376b.get(i11));
        }
        int size = this.f32375a.size() + iD;
        this.f32378d = size;
        return size;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.p
    public final p.a f() {
        return b.m();
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.p
    public final void h(e eVar) {
        d();
        for (int i10 = 0; i10 < this.f32376b.size(); i10++) {
            eVar.o(1, this.f32376b.get(i10));
        }
        eVar.r(this.f32375a);
    }

    public final b j() {
        b bVarM = b.m();
        bVarM.o(this);
        return bVarM;
    }
}
