package p174kotlin.reflect.jvm.internal.impl.metadata;

import com.google.mlkit.common.MlKitException;
import java.io.IOException;
import p174kotlin.reflect.jvm.internal.impl.protobuf.d;
import p174kotlin.reflect.jvm.internal.impl.protobuf.e;
import p174kotlin.reflect.jvm.internal.impl.protobuf.f;
import p174kotlin.reflect.jvm.internal.impl.protobuf.h;
import p174kotlin.reflect.jvm.internal.impl.protobuf.j;
import p174kotlin.reflect.jvm.internal.impl.protobuf.p;
import p174kotlin.reflect.jvm.internal.impl.protobuf.v;

/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes3.dex */
public final class c extends h.d<c> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final c f32112g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f32113h = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p174kotlin.reflect.jvm.internal.impl.protobuf.c f32114b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f32115c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f32116d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte f32117e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f32118f;

    /* JADX INFO: compiled from: ProtoBuf.java */
    public static class a extends p174kotlin.reflect.jvm.internal.impl.protobuf.b<c> {
        @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.r
        public final Object a(d dVar, f fVar) {
            return new c(dVar, fVar);
        }
    }

    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends h.c<c, b> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f32119d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f32120e;

        private b() {
        }

        public static b o() {
            return new b();
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0404a, kotlin.reflect.jvm.internal.impl.protobuf.p.a
        public final /* bridge */ /* synthetic */ p.a S(d dVar, f fVar) throws Throwable {
            q(dVar, fVar);
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.p.a
        public final p b() {
            c cVar = new c(this);
            int i10 = (this.f32119d & 1) != 1 ? 0 : 1;
            cVar.f32116d = this.f32120e;
            cVar.f32115c = i10;
            if (cVar.a()) {
                return cVar;
            }
            throw new v(cVar);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.c, kotlin.reflect.jvm.internal.impl.protobuf.h.b, p174kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0404a
        /* JADX INFO: renamed from: clone */
        public final Object i() {
            b bVar = new b();
            c cVar = new c(this);
            int i10 = (this.f32119d & 1) != 1 ? 0 : 1;
            cVar.f32116d = this.f32120e;
            cVar.f32115c = i10;
            bVar.p(cVar);
            return bVar;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.c, kotlin.reflect.jvm.internal.impl.protobuf.h.b, p174kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0404a
        /* JADX INFO: renamed from: i */
        public final p174kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0404a clone() {
            b bVar = new b();
            c cVar = new c(this);
            int i10 = (this.f32119d & 1) != 1 ? 0 : 1;
            cVar.f32116d = this.f32120e;
            cVar.f32115c = i10;
            bVar.p(cVar);
            return bVar;
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0404a
        /* JADX INFO: renamed from: j */
        public final /* bridge */ /* synthetic */ p174kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0404a S(d dVar, f fVar) throws Throwable {
            q(dVar, fVar);
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.c, kotlin.reflect.jvm.internal.impl.protobuf.h.b
        /* JADX INFO: renamed from: k */
        public final h.b clone() {
            b bVar = new b();
            c cVar = new c(this);
            int i10 = (this.f32119d & 1) != 1 ? 0 : 1;
            cVar.f32116d = this.f32120e;
            cVar.f32115c = i10;
            bVar.p(cVar);
            return bVar;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.b
        public final /* bridge */ /* synthetic */ h.b l(h hVar) {
            p((c) hVar);
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.c
        /* JADX INFO: renamed from: m */
        public final h.c i() {
            b bVar = new b();
            c cVar = new c(this);
            int i10 = (this.f32119d & 1) != 1 ? 0 : 1;
            cVar.f32116d = this.f32120e;
            cVar.f32115c = i10;
            bVar.p(cVar);
            return bVar;
        }

        public final void p(c cVar) {
            if (cVar == c.f32112g) {
                return;
            }
            if ((cVar.f32115c & 1) == 1) {
                int i10 = cVar.f32116d;
                this.f32119d = 1 | this.f32119d;
                this.f32120e = i10;
            }
            n(cVar);
            this.f32467a = this.f32467a.c(cVar.f32114b);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0019  */
        public final void q(d dVar, f fVar) throws Throwable {
            c cVar = null;
            try {
                try {
                    p((c) c.f32113h.a(dVar, fVar));
                } catch (j e10) {
                    c cVar2 = (c) e10.f32485a;
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        cVar = cVar2;
                        if (cVar != null) {
                            p(cVar);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (cVar != null) {
                    p(cVar);
                }
                throw th;
            }
        }
    }

    static {
        c cVar = new c(true);
        f32112g = cVar;
        cVar.f32116d = 0;
    }

    private c(d dVar, f fVar) {
        this.f32117e = (byte) -1;
        this.f32118f = -1;
        boolean z10 = false;
        this.f32116d = 0;
        kotlin.reflect.jvm.internal.impl.protobuf.c.b bVarP = p174kotlin.reflect.jvm.internal.impl.protobuf.c.p();
        e eVarJ = e.j(bVarP, 1);
        while (!z10) {
            try {
                try {
                    int iO = dVar.o();
                    if (iO != 0) {
                        if (iO == 8) {
                            this.f32115c |= 1;
                            this.f32116d = dVar.l();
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
                try {
                    eVarJ.i();
                } catch (IOException unused) {
                } finally {
                    this.f32114b = bVarP.c();
                }
                n();
                throw th;
            }
        }
        try {
            eVarJ.i();
        } catch (IOException unused2) {
        } finally {
            this.f32114b = bVarP.c();
        }
        n();
    }

    private c(h.c<c, ?> cVar) {
        super(cVar);
        this.f32117e = (byte) -1;
        this.f32118f = -1;
        this.f32114b = cVar.f32467a;
    }

    private c(boolean z10) {
        this.f32117e = (byte) -1;
        this.f32118f = -1;
        this.f32114b = p174kotlin.reflect.jvm.internal.impl.protobuf.c.f32436a;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.q
    public final boolean a() {
        byte b10 = this.f32117e;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        if (j()) {
            this.f32117e = (byte) 1;
            return true;
        }
        this.f32117e = (byte) 0;
        return false;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.p
    public final p.a c() {
        b bVarO = b.o();
        bVarO.p(this);
        return bVarO;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.p
    public final int d() {
        int i10 = this.f32118f;
        if (i10 != -1) {
            return i10;
        }
        int size = this.f32114b.size() + k() + ((this.f32115c & 1) == 1 ? e.b(1, this.f32116d) : 0);
        this.f32118f = size;
        return size;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.p
    public final p.a f() {
        return b.o();
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.q
    public final p g() {
        return f32112g;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.p
    public final void h(e eVar) {
        d();
        h.d<MessageType>.a aVarO = o();
        if ((this.f32115c & 1) == 1) {
            eVar.m(1, this.f32116d);
        }
        aVarO.a(MlKitException.CODE_SCANNER_UNAVAILABLE, eVar);
        eVar.r(this.f32114b);
    }
}
