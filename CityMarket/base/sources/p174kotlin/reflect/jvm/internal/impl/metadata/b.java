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
public final class b extends h implements q {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f32104e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f32105f = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f32106a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List<ProtoBuf$Effect> f32107b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte f32108c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f32109d;

    /* JADX INFO: compiled from: ProtoBuf.java */
    public static class a extends p174kotlin.reflect.jvm.internal.impl.protobuf.b<b> {
        @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.r
        public final Object a(d dVar, f fVar) {
            return new b(dVar, fVar);
        }
    }

    /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.metadata.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class C0401b extends h.b<b, C0401b> implements q {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f32110b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public List<ProtoBuf$Effect> f32111c = Collections.emptyList();

        private C0401b() {
        }

        public static C0401b m() {
            return new C0401b();
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0404a, kotlin.reflect.jvm.internal.impl.protobuf.p.a
        public final /* bridge */ /* synthetic */ p.a S(d dVar, f fVar) throws Throwable {
            p(dVar, fVar);
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.p.a
        public final p b() {
            b bVarN = n();
            if (bVarN.a()) {
                return bVarN;
            }
            throw new v(bVarN);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.b, p174kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0404a
        /* JADX INFO: renamed from: clone */
        public final Object i() {
            C0401b c0401b = new C0401b();
            c0401b.o(n());
            return c0401b;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.b, p174kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0404a
        /* JADX INFO: renamed from: i */
        public final p174kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0404a clone() {
            C0401b c0401b = new C0401b();
            c0401b.o(n());
            return c0401b;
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
            C0401b c0401b = new C0401b();
            c0401b.o(n());
            return c0401b;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.b
        public final /* bridge */ /* synthetic */ h.b l(h hVar) {
            o((b) hVar);
            return this;
        }

        public final b n() {
            b bVar = new b(this);
            if ((this.f32110b & 1) == 1) {
                this.f32111c = Collections.unmodifiableList(this.f32111c);
                this.f32110b &= -2;
            }
            bVar.f32107b = this.f32111c;
            return bVar;
        }

        public final void o(b bVar) {
            if (bVar == b.f32104e) {
                return;
            }
            if (!bVar.f32107b.isEmpty()) {
                if (this.f32111c.isEmpty()) {
                    this.f32111c = bVar.f32107b;
                    this.f32110b &= -2;
                } else {
                    if ((this.f32110b & 1) != 1) {
                        this.f32111c = new ArrayList(this.f32111c);
                        this.f32110b |= 1;
                    }
                    this.f32111c.addAll(bVar.f32107b);
                }
            }
            this.f32467a = this.f32467a.c(bVar.f32106a);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0019  */
        public final void p(d dVar, f fVar) throws Throwable {
            b bVar = null;
            try {
                try {
                    o((b) b.f32105f.a(dVar, fVar));
                } catch (j e10) {
                    b bVar2 = (b) e10.f32485a;
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        bVar = bVar2;
                        if (bVar != null) {
                            o(bVar);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (bVar != null) {
                    o(bVar);
                }
                throw th;
            }
        }
    }

    static {
        b bVar = new b(true);
        f32104e = bVar;
        bVar.f32107b = Collections.emptyList();
    }

    private b(d dVar, f fVar) {
        this.f32108c = (byte) -1;
        this.f32109d = -1;
        this.f32107b = Collections.emptyList();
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
                                this.f32107b = new ArrayList();
                                z11 = true;
                            }
                            this.f32107b.add((ProtoBuf$Effect) dVar.h(ProtoBuf$Effect.f31948j, fVar));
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
                    this.f32107b = Collections.unmodifiableList(this.f32107b);
                }
                try {
                    eVarJ.i();
                } catch (IOException unused) {
                } finally {
                    this.f32106a = bVarP.c();
                }
                throw th;
            }
        }
        if (z11) {
            this.f32107b = Collections.unmodifiableList(this.f32107b);
        }
        try {
            eVarJ.i();
        } catch (IOException unused2) {
        } finally {
            this.f32106a = bVarP.c();
        }
    }

    private b(h.b bVar) {
        super(bVar);
        this.f32108c = (byte) -1;
        this.f32109d = -1;
        this.f32106a = bVar.f32467a;
    }

    private b(boolean z10) {
        this.f32108c = (byte) -1;
        this.f32109d = -1;
        this.f32106a = c.f32436a;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.q
    public final boolean a() {
        byte b10 = this.f32108c;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        for (int i10 = 0; i10 < this.f32107b.size(); i10++) {
            if (!this.f32107b.get(i10).a()) {
                this.f32108c = (byte) 0;
                return false;
            }
        }
        this.f32108c = (byte) 1;
        return true;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.p
    public final p.a c() {
        C0401b c0401bM = C0401b.m();
        c0401bM.o(this);
        return c0401bM;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.p
    public final int d() {
        int i10 = this.f32109d;
        if (i10 != -1) {
            return i10;
        }
        int iD = 0;
        for (int i11 = 0; i11 < this.f32107b.size(); i11++) {
            iD += e.d(1, this.f32107b.get(i11));
        }
        int size = this.f32106a.size() + iD;
        this.f32109d = size;
        return size;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.p
    public final p.a f() {
        return C0401b.m();
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.p
    public final void h(e eVar) {
        d();
        for (int i10 = 0; i10 < this.f32107b.size(); i10++) {
            eVar.o(1, this.f32107b.get(i10));
        }
        eVar.r(this.f32106a);
    }
}
