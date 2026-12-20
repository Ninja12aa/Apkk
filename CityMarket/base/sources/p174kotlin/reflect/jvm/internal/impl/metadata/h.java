package p174kotlin.reflect.jvm.internal.impl.metadata;

import java.io.IOException;
import p174kotlin.reflect.jvm.internal.impl.protobuf.c;
import p174kotlin.reflect.jvm.internal.impl.protobuf.d;
import p174kotlin.reflect.jvm.internal.impl.protobuf.e;
import p174kotlin.reflect.jvm.internal.impl.protobuf.f;
import p174kotlin.reflect.jvm.internal.impl.protobuf.j;
import p174kotlin.reflect.jvm.internal.impl.protobuf.m;
import p174kotlin.reflect.jvm.internal.impl.protobuf.n;
import p174kotlin.reflect.jvm.internal.impl.protobuf.o;
import p174kotlin.reflect.jvm.internal.impl.protobuf.p;
import p174kotlin.reflect.jvm.internal.impl.protobuf.q;
import p174kotlin.reflect.jvm.internal.impl.protobuf.v;

/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes3.dex */
public final class h extends p174kotlin.reflect.jvm.internal.impl.protobuf.h implements q {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final h f32225e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f32226f = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f32227a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public n f32228b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte f32229c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f32230d;

    /* JADX INFO: compiled from: ProtoBuf.java */
    public static class a extends p174kotlin.reflect.jvm.internal.impl.protobuf.b<h> {
        @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.r
        public final Object a(d dVar, f fVar) {
            return new h(dVar, fVar);
        }
    }

    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends kotlin.reflect.jvm.internal.impl.protobuf.h.b<h, b> implements q {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f32231b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public n f32232c = m.f32489b;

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
            h hVarN = n();
            if (hVarN.a()) {
                return hVarN;
            }
            throw new v(hVarN);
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
        public final kotlin.reflect.jvm.internal.impl.protobuf.h.b clone() {
            b bVar = new b();
            bVar.o(n());
            return bVar;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.b
        public final /* bridge */ /* synthetic */ kotlin.reflect.jvm.internal.impl.protobuf.h.b l(p174kotlin.reflect.jvm.internal.impl.protobuf.h hVar) {
            o((h) hVar);
            return this;
        }

        public final h n() {
            h hVar = new h(this);
            if ((this.f32231b & 1) == 1) {
                this.f32232c = this.f32232c.P0();
                this.f32231b &= -2;
            }
            hVar.f32228b = this.f32232c;
            return hVar;
        }

        public final void o(h hVar) {
            if (hVar == h.f32225e) {
                return;
            }
            if (!hVar.f32228b.isEmpty()) {
                if (this.f32232c.isEmpty()) {
                    this.f32232c = hVar.f32228b;
                    this.f32231b &= -2;
                } else {
                    if ((this.f32231b & 1) != 1) {
                        this.f32232c = new m(this.f32232c);
                        this.f32231b |= 1;
                    }
                    this.f32232c.addAll(hVar.f32228b);
                }
            }
            this.f32467a = this.f32467a.c(hVar.f32227a);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0019  */
        public final void p(d dVar, f fVar) throws Throwable {
            h hVar = null;
            try {
                try {
                    o((h) h.f32226f.a(dVar, fVar));
                } catch (j e10) {
                    h hVar2 = (h) e10.f32485a;
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        hVar = hVar2;
                        if (hVar != null) {
                            o(hVar);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (hVar != null) {
                    o(hVar);
                }
                throw th;
            }
        }
    }

    static {
        h hVar = new h(true);
        f32225e = hVar;
        hVar.f32228b = m.f32489b;
    }

    private h(d dVar, f fVar) {
        this.f32229c = (byte) -1;
        this.f32230d = -1;
        this.f32228b = m.f32489b;
        c.b bVarP = c.p();
        e eVarJ = e.j(bVarP, 1);
        boolean z10 = false;
        boolean z11 = false;
        while (!z10) {
            try {
                try {
                    try {
                        int iO = dVar.o();
                        if (iO != 0) {
                            if (iO == 10) {
                                o oVarF = dVar.f();
                                if (!z11) {
                                    this.f32228b = new m();
                                    z11 = true;
                                }
                                this.f32228b.i0(oVarF);
                            } else if (!dVar.r(iO, eVarJ)) {
                            }
                        }
                        z10 = true;
                    } catch (j e10) {
                        e10.f32485a = this;
                        throw e10;
                    }
                } catch (IOException e11) {
                    j jVar = new j(e11.getMessage());
                    jVar.f32485a = this;
                    throw jVar;
                }
            } catch (Throwable th) {
                if (z11) {
                    this.f32228b = this.f32228b.P0();
                }
                try {
                    eVarJ.i();
                } catch (IOException unused) {
                } finally {
                    this.f32227a = bVarP.c();
                }
                throw th;
            }
        }
        if (z11) {
            this.f32228b = this.f32228b.P0();
        }
        try {
            eVarJ.i();
        } catch (IOException unused2) {
        } finally {
            this.f32227a = bVarP.c();
        }
    }

    private h(kotlin.reflect.jvm.internal.impl.protobuf.h.b bVar) {
        super(bVar);
        this.f32229c = (byte) -1;
        this.f32230d = -1;
        this.f32227a = bVar.f32467a;
    }

    private h(boolean z10) {
        this.f32229c = (byte) -1;
        this.f32230d = -1;
        this.f32227a = c.f32436a;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.q
    public final boolean a() {
        byte b10 = this.f32229c;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        this.f32229c = (byte) 1;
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
        int i10 = this.f32230d;
        if (i10 != -1) {
            return i10;
        }
        int size = 0;
        for (int i11 = 0; i11 < this.f32228b.size(); i11++) {
            c cVarG0 = this.f32228b.G0(i11);
            size += cVarG0.size() + e.f(cVarG0.size());
        }
        int size2 = this.f32227a.size() + this.f32228b.size() + size;
        this.f32230d = size2;
        return size2;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.p
    public final p.a f() {
        return b.m();
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.p
    public final void h(e eVar) {
        d();
        for (int i10 = 0; i10 < this.f32228b.size(); i10++) {
            c cVarG0 = this.f32228b.G0(i10);
            eVar.x(1, 2);
            eVar.v(cVarG0.size());
            eVar.r(cVarG0);
        }
        eVar.r(this.f32227a);
    }
}
