package p174kotlin.reflect.jvm.internal.impl.metadata;

import com.google.mlkit.common.MlKitException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p174kotlin.reflect.jvm.internal.impl.protobuf.c;
import p174kotlin.reflect.jvm.internal.impl.protobuf.d;
import p174kotlin.reflect.jvm.internal.impl.protobuf.e;
import p174kotlin.reflect.jvm.internal.impl.protobuf.h;
import p174kotlin.reflect.jvm.internal.impl.protobuf.j;
import p174kotlin.reflect.jvm.internal.impl.protobuf.p;
import p174kotlin.reflect.jvm.internal.impl.protobuf.v;

/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes3.dex */
public final class f extends h.d<f> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final f f32174j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final a f32175k = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f32176b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f32177c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public h f32178d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ProtoBuf$QualifiedNameTable f32179e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public e f32180f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public List<ProtoBuf$Class> f32181g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public byte f32182h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f32183i;

    /* JADX INFO: compiled from: ProtoBuf.java */
    public static class a extends p174kotlin.reflect.jvm.internal.impl.protobuf.b<f> {
        @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.r
        public final Object a(d dVar, p174kotlin.reflect.jvm.internal.impl.protobuf.f fVar) {
            return new f(dVar, fVar);
        }
    }

    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends h.c<f, b> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f32184d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public h f32185e = h.f32225e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public ProtoBuf$QualifiedNameTable f32186f = ProtoBuf$QualifiedNameTable.f31983e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public e f32187g = e.f32157k;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public List<ProtoBuf$Class> f32188h = Collections.emptyList();

        private b() {
        }

        public static b o() {
            return new b();
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0404a, kotlin.reflect.jvm.internal.impl.protobuf.p.a
        public final /* bridge */ /* synthetic */ p.a S(d dVar, p174kotlin.reflect.jvm.internal.impl.protobuf.f fVar) throws Throwable {
            r(dVar, fVar);
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.p.a
        public final p b() {
            f fVarP = p();
            if (fVarP.a()) {
                return fVarP;
            }
            throw new v(fVarP);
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
        public final /* bridge */ /* synthetic */ p174kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0404a S(d dVar, p174kotlin.reflect.jvm.internal.impl.protobuf.f fVar) throws Throwable {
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
            q((f) hVar);
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.c
        /* JADX INFO: renamed from: m */
        public final h.c i() {
            b bVar = new b();
            bVar.q(p());
            return bVar;
        }

        public final f p() {
            f fVar = new f(this);
            int i10 = this.f32184d;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            fVar.f32178d = this.f32185e;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            fVar.f32179e = this.f32186f;
            if ((i10 & 4) == 4) {
                i11 |= 4;
            }
            fVar.f32180f = this.f32187g;
            if ((i10 & 8) == 8) {
                this.f32188h = Collections.unmodifiableList(this.f32188h);
                this.f32184d &= -9;
            }
            fVar.f32181g = this.f32188h;
            fVar.f32177c = i11;
            return fVar;
        }

        public final void q(f fVar) {
            e eVar;
            ProtoBuf$QualifiedNameTable protoBuf$QualifiedNameTable;
            h hVar;
            if (fVar == f.f32174j) {
                return;
            }
            if ((fVar.f32177c & 1) == 1) {
                h hVar2 = fVar.f32178d;
                if ((this.f32184d & 1) != 1 || (hVar = this.f32185e) == h.f32225e) {
                    this.f32185e = hVar2;
                } else {
                    h.b bVarM = h.b.m();
                    bVarM.o(hVar);
                    bVarM.o(hVar2);
                    this.f32185e = bVarM.n();
                }
                this.f32184d |= 1;
            }
            if ((fVar.f32177c & 2) == 2) {
                ProtoBuf$QualifiedNameTable protoBuf$QualifiedNameTable2 = fVar.f32179e;
                if ((this.f32184d & 2) != 2 || (protoBuf$QualifiedNameTable = this.f32186f) == ProtoBuf$QualifiedNameTable.f31983e) {
                    this.f32186f = protoBuf$QualifiedNameTable2;
                } else {
                    ProtoBuf$QualifiedNameTable.b bVarM2 = ProtoBuf$QualifiedNameTable.b.m();
                    bVarM2.o(protoBuf$QualifiedNameTable);
                    bVarM2.o(protoBuf$QualifiedNameTable2);
                    this.f32186f = bVarM2.n();
                }
                this.f32184d |= 2;
            }
            if ((fVar.f32177c & 4) == 4) {
                e eVar2 = fVar.f32180f;
                if ((this.f32184d & 4) != 4 || (eVar = this.f32187g) == e.f32157k) {
                    this.f32187g = eVar2;
                } else {
                    e.b bVarO = e.b.o();
                    bVarO.q(eVar);
                    bVarO.q(eVar2);
                    this.f32187g = bVarO.p();
                }
                this.f32184d |= 4;
            }
            if (!fVar.f32181g.isEmpty()) {
                if (this.f32188h.isEmpty()) {
                    this.f32188h = fVar.f32181g;
                    this.f32184d &= -9;
                } else {
                    if ((this.f32184d & 8) != 8) {
                        this.f32188h = new ArrayList(this.f32188h);
                        this.f32184d |= 8;
                    }
                    this.f32188h.addAll(fVar.f32181g);
                }
            }
            n(fVar);
            this.f32467a = this.f32467a.c(fVar.f32176b);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0019  */
        public final void r(d dVar, p174kotlin.reflect.jvm.internal.impl.protobuf.f fVar) throws Throwable {
            f fVar2 = null;
            try {
                try {
                    q((f) f.f32175k.a(dVar, fVar));
                } catch (j e10) {
                    f fVar3 = (f) e10.f32485a;
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        fVar2 = fVar3;
                        if (fVar2 != null) {
                            q(fVar2);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (fVar2 != null) {
                    q(fVar2);
                }
                throw th;
            }
        }
    }

    static {
        f fVar = new f(true);
        f32174j = fVar;
        fVar.f32178d = h.f32225e;
        fVar.f32179e = ProtoBuf$QualifiedNameTable.f31983e;
        fVar.f32180f = e.f32157k;
        fVar.f32181g = Collections.emptyList();
    }

    private f(d dVar, p174kotlin.reflect.jvm.internal.impl.protobuf.f fVar) {
        this.f32182h = (byte) -1;
        this.f32183i = -1;
        this.f32178d = h.f32225e;
        this.f32179e = ProtoBuf$QualifiedNameTable.f31983e;
        this.f32180f = e.f32157k;
        this.f32181g = Collections.emptyList();
        c.b bVarP = c.p();
        e eVarJ = e.j(bVarP, 1);
        boolean z10 = false;
        char c10 = 0;
        while (!z10) {
            try {
                try {
                    try {
                        int iO = dVar.o();
                        if (iO != 0) {
                            e.b bVarO = null;
                            h.b bVarM = null;
                            ProtoBuf$QualifiedNameTable.b bVarM2 = null;
                            if (iO == 10) {
                                if ((this.f32177c & 1) == 1) {
                                    h hVar = this.f32178d;
                                    hVar.getClass();
                                    bVarM = h.b.m();
                                    bVarM.o(hVar);
                                }
                                h hVar2 = (h) dVar.h(h.f32226f, fVar);
                                this.f32178d = hVar2;
                                if (bVarM != null) {
                                    bVarM.o(hVar2);
                                    this.f32178d = bVarM.n();
                                }
                                this.f32177c |= 1;
                            } else if (iO == 18) {
                                if ((this.f32177c & 2) == 2) {
                                    ProtoBuf$QualifiedNameTable protoBuf$QualifiedNameTable = this.f32179e;
                                    protoBuf$QualifiedNameTable.getClass();
                                    bVarM2 = ProtoBuf$QualifiedNameTable.b.m();
                                    bVarM2.o(protoBuf$QualifiedNameTable);
                                }
                                ProtoBuf$QualifiedNameTable protoBuf$QualifiedNameTable2 = (ProtoBuf$QualifiedNameTable) dVar.h(ProtoBuf$QualifiedNameTable.f31984f, fVar);
                                this.f32179e = protoBuf$QualifiedNameTable2;
                                if (bVarM2 != null) {
                                    bVarM2.o(protoBuf$QualifiedNameTable2);
                                    this.f32179e = bVarM2.n();
                                }
                                this.f32177c |= 2;
                            } else if (iO == 26) {
                                if ((this.f32177c & 4) == 4) {
                                    e eVar = this.f32180f;
                                    eVar.getClass();
                                    bVarO = e.b.o();
                                    bVarO.q(eVar);
                                }
                                e eVar2 = (e) dVar.h(e.f32158l, fVar);
                                this.f32180f = eVar2;
                                if (bVarO != null) {
                                    bVarO.q(eVar2);
                                    this.f32180f = bVarO.p();
                                }
                                this.f32177c |= 4;
                            } else if (iO == 34) {
                                int i10 = (c10 == true ? 1 : 0) & '\b';
                                c10 = c10;
                                if (i10 != 8) {
                                    this.f32181g = new ArrayList();
                                    c10 = '\b';
                                }
                                this.f32181g.add((ProtoBuf$Class) dVar.h(ProtoBuf$Class.f31887K, fVar));
                            } else if (!p(dVar, eVarJ, fVar, iO)) {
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
                if (((c10 == true ? 1 : 0) & '\b') == 8) {
                    this.f32181g = Collections.unmodifiableList(this.f32181g);
                }
                try {
                    eVarJ.i();
                } catch (IOException unused) {
                } finally {
                    this.f32176b = bVarP.c();
                }
                n();
                throw th;
            }
        }
        if (((c10 == true ? 1 : 0) & '\b') == 8) {
            this.f32181g = Collections.unmodifiableList(this.f32181g);
        }
        try {
            eVarJ.i();
        } catch (IOException unused2) {
        } finally {
            this.f32176b = bVarP.c();
        }
        n();
    }

    private f(h.c<f, ?> cVar) {
        super(cVar);
        this.f32182h = (byte) -1;
        this.f32183i = -1;
        this.f32176b = cVar.f32467a;
    }

    private f(boolean z10) {
        this.f32182h = (byte) -1;
        this.f32183i = -1;
        this.f32176b = c.f32436a;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.q
    public final boolean a() {
        byte b10 = this.f32182h;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        if ((this.f32177c & 2) == 2 && !this.f32179e.a()) {
            this.f32182h = (byte) 0;
            return false;
        }
        if ((this.f32177c & 4) == 4 && !this.f32180f.a()) {
            this.f32182h = (byte) 0;
            return false;
        }
        for (int i10 = 0; i10 < this.f32181g.size(); i10++) {
            if (!this.f32181g.get(i10).a()) {
                this.f32182h = (byte) 0;
                return false;
            }
        }
        if (j()) {
            this.f32182h = (byte) 1;
            return true;
        }
        this.f32182h = (byte) 0;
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
        int i10 = this.f32183i;
        if (i10 != -1) {
            return i10;
        }
        int iD = (this.f32177c & 1) == 1 ? e.d(1, this.f32178d) : 0;
        if ((this.f32177c & 2) == 2) {
            iD += e.d(2, this.f32179e);
        }
        if ((this.f32177c & 4) == 4) {
            iD += e.d(3, this.f32180f);
        }
        for (int i11 = 0; i11 < this.f32181g.size(); i11++) {
            iD += e.d(4, this.f32181g.get(i11));
        }
        int size = this.f32176b.size() + k() + iD;
        this.f32183i = size;
        return size;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.p
    public final p.a f() {
        return b.o();
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.q
    public final p g() {
        return f32174j;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.p
    public final void h(e eVar) {
        d();
        h.d<MessageType>.a aVarO = o();
        if ((this.f32177c & 1) == 1) {
            eVar.o(1, this.f32178d);
        }
        if ((this.f32177c & 2) == 2) {
            eVar.o(2, this.f32179e);
        }
        if ((this.f32177c & 4) == 4) {
            eVar.o(3, this.f32180f);
        }
        for (int i10 = 0; i10 < this.f32181g.size(); i10++) {
            eVar.o(4, this.f32181g.get(i10));
        }
        aVarO.a(MlKitException.CODE_SCANNER_UNAVAILABLE, eVar);
        eVar.r(this.f32176b);
    }
}
