package p174kotlin.reflect.jvm.internal.impl.metadata;

import com.google.mlkit.common.MlKitException;
import java.io.IOException;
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
public final class k extends h.d<k> {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final k f32354l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final a f32355m = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f32356b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f32357c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f32358d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f32359e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ProtoBuf$Type f32360f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f32361g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ProtoBuf$Type f32362h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f32363i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public byte f32364j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f32365k;

    /* JADX INFO: compiled from: ProtoBuf.java */
    public static class a extends p174kotlin.reflect.jvm.internal.impl.protobuf.b<k> {
        @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.r
        public final Object a(d dVar, f fVar) {
            return new k(dVar, fVar);
        }
    }

    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends h.c<k, b> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f32366d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f32367e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f32368f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public ProtoBuf$Type f32369g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f32370h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public ProtoBuf$Type f32371i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f32372j;

        private b() {
            ProtoBuf$Type protoBuf$Type = ProtoBuf$Type.f32004t;
            this.f32369g = protoBuf$Type;
            this.f32371i = protoBuf$Type;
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
            k kVarP = p();
            if (kVarP.a()) {
                return kVarP;
            }
            throw new v(kVarP);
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
            q((k) hVar);
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.c
        /* JADX INFO: renamed from: m */
        public final h.c i() {
            b bVar = new b();
            bVar.q(p());
            return bVar;
        }

        public final k p() {
            k kVar = new k(this);
            int i10 = this.f32366d;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            kVar.f32358d = this.f32367e;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            kVar.f32359e = this.f32368f;
            if ((i10 & 4) == 4) {
                i11 |= 4;
            }
            kVar.f32360f = this.f32369g;
            if ((i10 & 8) == 8) {
                i11 |= 8;
            }
            kVar.f32361g = this.f32370h;
            if ((i10 & 16) == 16) {
                i11 |= 16;
            }
            kVar.f32362h = this.f32371i;
            if ((i10 & 32) == 32) {
                i11 |= 32;
            }
            kVar.f32363i = this.f32372j;
            kVar.f32357c = i11;
            return kVar;
        }

        public final void q(k kVar) {
            ProtoBuf$Type protoBuf$Type;
            ProtoBuf$Type protoBuf$Type2;
            if (kVar == k.f32354l) {
                return;
            }
            int i10 = kVar.f32357c;
            if ((i10 & 1) == 1) {
                int i11 = kVar.f32358d;
                this.f32366d = 1 | this.f32366d;
                this.f32367e = i11;
            }
            if ((i10 & 2) == 2) {
                int i12 = kVar.f32359e;
                this.f32366d = 2 | this.f32366d;
                this.f32368f = i12;
            }
            if ((i10 & 4) == 4) {
                ProtoBuf$Type protoBuf$Type3 = kVar.f32360f;
                if ((this.f32366d & 4) != 4 || (protoBuf$Type2 = this.f32369g) == ProtoBuf$Type.f32004t) {
                    this.f32369g = protoBuf$Type3;
                } else {
                    ProtoBuf$Type.b bVarT = ProtoBuf$Type.t(protoBuf$Type2);
                    bVarT.q(protoBuf$Type3);
                    this.f32369g = bVarT.p();
                }
                this.f32366d |= 4;
            }
            int i13 = kVar.f32357c;
            if ((i13 & 8) == 8) {
                int i14 = kVar.f32361g;
                this.f32366d = 8 | this.f32366d;
                this.f32370h = i14;
            }
            if ((i13 & 16) == 16) {
                ProtoBuf$Type protoBuf$Type4 = kVar.f32362h;
                if ((this.f32366d & 16) != 16 || (protoBuf$Type = this.f32371i) == ProtoBuf$Type.f32004t) {
                    this.f32371i = protoBuf$Type4;
                } else {
                    ProtoBuf$Type.b bVarT2 = ProtoBuf$Type.t(protoBuf$Type);
                    bVarT2.q(protoBuf$Type4);
                    this.f32371i = bVarT2.p();
                }
                this.f32366d |= 16;
            }
            if ((kVar.f32357c & 32) == 32) {
                int i15 = kVar.f32363i;
                this.f32366d = 32 | this.f32366d;
                this.f32372j = i15;
            }
            n(kVar);
            this.f32467a = this.f32467a.c(kVar.f32356b);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0019  */
        public final void r(d dVar, f fVar) throws Throwable {
            k kVar = null;
            try {
                try {
                    q((k) k.f32355m.a(dVar, fVar));
                } catch (j e10) {
                    k kVar2 = (k) e10.f32485a;
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        kVar = kVar2;
                        if (kVar != null) {
                            q(kVar);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (kVar != null) {
                    q(kVar);
                }
                throw th;
            }
        }
    }

    static {
        k kVar = new k(true);
        f32354l = kVar;
        kVar.f32358d = 0;
        kVar.f32359e = 0;
        ProtoBuf$Type protoBuf$Type = ProtoBuf$Type.f32004t;
        kVar.f32360f = protoBuf$Type;
        kVar.f32361g = 0;
        kVar.f32362h = protoBuf$Type;
        kVar.f32363i = 0;
    }

    private k(d dVar, f fVar) {
        this.f32364j = (byte) -1;
        this.f32365k = -1;
        boolean z10 = false;
        this.f32358d = 0;
        this.f32359e = 0;
        ProtoBuf$Type protoBuf$Type = ProtoBuf$Type.f32004t;
        this.f32360f = protoBuf$Type;
        this.f32361g = 0;
        this.f32362h = protoBuf$Type;
        this.f32363i = 0;
        c.b bVarP = c.p();
        e eVarJ = e.j(bVarP, 1);
        while (!z10) {
            try {
                try {
                    try {
                        int iO = dVar.o();
                        if (iO != 0) {
                            if (iO == 8) {
                                this.f32357c |= 1;
                                this.f32358d = dVar.l();
                            } else if (iO != 16) {
                                ProtoBuf$Type.b bVarT = null;
                                if (iO == 26) {
                                    if ((this.f32357c & 4) == 4) {
                                        ProtoBuf$Type protoBuf$Type2 = this.f32360f;
                                        protoBuf$Type2.getClass();
                                        bVarT = ProtoBuf$Type.t(protoBuf$Type2);
                                    }
                                    ProtoBuf$Type protoBuf$Type3 = (ProtoBuf$Type) dVar.h(ProtoBuf$Type.f32005u, fVar);
                                    this.f32360f = protoBuf$Type3;
                                    if (bVarT != null) {
                                        bVarT.q(protoBuf$Type3);
                                        this.f32360f = bVarT.p();
                                    }
                                    this.f32357c |= 4;
                                } else if (iO == 34) {
                                    if ((this.f32357c & 16) == 16) {
                                        ProtoBuf$Type protoBuf$Type4 = this.f32362h;
                                        protoBuf$Type4.getClass();
                                        bVarT = ProtoBuf$Type.t(protoBuf$Type4);
                                    }
                                    ProtoBuf$Type protoBuf$Type5 = (ProtoBuf$Type) dVar.h(ProtoBuf$Type.f32005u, fVar);
                                    this.f32362h = protoBuf$Type5;
                                    if (bVarT != null) {
                                        bVarT.q(protoBuf$Type5);
                                        this.f32362h = bVarT.p();
                                    }
                                    this.f32357c |= 16;
                                } else if (iO == 40) {
                                    this.f32357c |= 8;
                                    this.f32361g = dVar.l();
                                } else if (iO == 48) {
                                    this.f32357c |= 32;
                                    this.f32363i = dVar.l();
                                } else if (!p(dVar, eVarJ, fVar, iO)) {
                                }
                            } else {
                                this.f32357c |= 2;
                                this.f32359e = dVar.l();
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
                try {
                    eVarJ.i();
                } catch (IOException unused) {
                } finally {
                    this.f32356b = bVarP.c();
                }
                n();
                throw th;
            }
        }
        try {
            eVarJ.i();
        } catch (IOException unused2) {
        } finally {
            this.f32356b = bVarP.c();
        }
        n();
    }

    private k(h.c<k, ?> cVar) {
        super(cVar);
        this.f32364j = (byte) -1;
        this.f32365k = -1;
        this.f32356b = cVar.f32467a;
    }

    private k(boolean z10) {
        this.f32364j = (byte) -1;
        this.f32365k = -1;
        this.f32356b = c.f32436a;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.q
    public final boolean a() {
        byte b10 = this.f32364j;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        int i10 = this.f32357c;
        if ((i10 & 2) != 2) {
            this.f32364j = (byte) 0;
            return false;
        }
        if ((i10 & 4) == 4 && !this.f32360f.a()) {
            this.f32364j = (byte) 0;
            return false;
        }
        if ((this.f32357c & 16) == 16 && !this.f32362h.a()) {
            this.f32364j = (byte) 0;
            return false;
        }
        if (j()) {
            this.f32364j = (byte) 1;
            return true;
        }
        this.f32364j = (byte) 0;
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
        int i10 = this.f32365k;
        if (i10 != -1) {
            return i10;
        }
        int iB = (this.f32357c & 1) == 1 ? e.b(1, this.f32358d) : 0;
        if ((this.f32357c & 2) == 2) {
            iB += e.b(2, this.f32359e);
        }
        if ((this.f32357c & 4) == 4) {
            iB += e.d(3, this.f32360f);
        }
        if ((this.f32357c & 16) == 16) {
            iB += e.d(4, this.f32362h);
        }
        if ((this.f32357c & 8) == 8) {
            iB += e.b(5, this.f32361g);
        }
        if ((this.f32357c & 32) == 32) {
            iB += e.b(6, this.f32363i);
        }
        int size = this.f32356b.size() + k() + iB;
        this.f32365k = size;
        return size;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.p
    public final p.a f() {
        return b.o();
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.q
    public final p g() {
        return f32354l;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.p
    public final void h(e eVar) {
        d();
        h.d<MessageType>.a aVarO = o();
        if ((this.f32357c & 1) == 1) {
            eVar.m(1, this.f32358d);
        }
        if ((this.f32357c & 2) == 2) {
            eVar.m(2, this.f32359e);
        }
        if ((this.f32357c & 4) == 4) {
            eVar.o(3, this.f32360f);
        }
        if ((this.f32357c & 16) == 16) {
            eVar.o(4, this.f32362h);
        }
        if ((this.f32357c & 8) == 8) {
            eVar.m(5, this.f32361g);
        }
        if ((this.f32357c & 32) == 32) {
            eVar.m(6, this.f32363i);
        }
        aVarO.a(MlKitException.CODE_SCANNER_UNAVAILABLE, eVar);
        eVar.r(this.f32356b);
    }
}
