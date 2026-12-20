package p174kotlin.reflect.jvm.internal.impl.metadata;

import com.google.mlkit.common.MlKitException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p174kotlin.reflect.jvm.internal.impl.protobuf.c;
import p174kotlin.reflect.jvm.internal.impl.protobuf.d;
import p174kotlin.reflect.jvm.internal.impl.protobuf.f;
import p174kotlin.reflect.jvm.internal.impl.protobuf.h;
import p174kotlin.reflect.jvm.internal.impl.protobuf.j;
import p174kotlin.reflect.jvm.internal.impl.protobuf.p;
import p174kotlin.reflect.jvm.internal.impl.protobuf.v;

/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes3.dex */
public final class e extends h.d<e> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final e f32157k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final a f32158l = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f32159b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f32160c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List<d> f32161d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public List<g> f32162e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List<i> f32163f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public j f32164g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public l f32165h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public byte f32166i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f32167j;

    /* JADX INFO: compiled from: ProtoBuf.java */
    public static class a extends p174kotlin.reflect.jvm.internal.impl.protobuf.b<e> {
        @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.r
        public final Object a(d dVar, f fVar) {
            return new e(dVar, fVar);
        }
    }

    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends h.c<e, b> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f32168d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public List<d> f32169e = Collections.emptyList();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public List<g> f32170f = Collections.emptyList();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public List<i> f32171g = Collections.emptyList();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public j f32172h = j.f32258g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public l f32173i = l.f32373e;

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
            e eVarP = p();
            if (eVarP.a()) {
                return eVarP;
            }
            throw new v(eVarP);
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
            q((e) hVar);
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.c
        /* JADX INFO: renamed from: m */
        public final h.c i() {
            b bVar = new b();
            bVar.q(p());
            return bVar;
        }

        public final e p() {
            e eVar = new e(this);
            int i10 = this.f32168d;
            if ((i10 & 1) == 1) {
                this.f32169e = Collections.unmodifiableList(this.f32169e);
                this.f32168d &= -2;
            }
            eVar.f32161d = this.f32169e;
            if ((this.f32168d & 2) == 2) {
                this.f32170f = Collections.unmodifiableList(this.f32170f);
                this.f32168d &= -3;
            }
            eVar.f32162e = this.f32170f;
            if ((this.f32168d & 4) == 4) {
                this.f32171g = Collections.unmodifiableList(this.f32171g);
                this.f32168d &= -5;
            }
            eVar.f32163f = this.f32171g;
            int i11 = (i10 & 8) != 8 ? 0 : 1;
            eVar.f32164g = this.f32172h;
            if ((i10 & 16) == 16) {
                i11 |= 2;
            }
            eVar.f32165h = this.f32173i;
            eVar.f32160c = i11;
            return eVar;
        }

        public final void q(e eVar) {
            l lVar;
            j jVar;
            if (eVar == e.f32157k) {
                return;
            }
            if (!eVar.f32161d.isEmpty()) {
                if (this.f32169e.isEmpty()) {
                    this.f32169e = eVar.f32161d;
                    this.f32168d &= -2;
                } else {
                    if ((this.f32168d & 1) != 1) {
                        this.f32169e = new ArrayList(this.f32169e);
                        this.f32168d |= 1;
                    }
                    this.f32169e.addAll(eVar.f32161d);
                }
            }
            if (!eVar.f32162e.isEmpty()) {
                if (this.f32170f.isEmpty()) {
                    this.f32170f = eVar.f32162e;
                    this.f32168d &= -3;
                } else {
                    if ((this.f32168d & 2) != 2) {
                        this.f32170f = new ArrayList(this.f32170f);
                        this.f32168d |= 2;
                    }
                    this.f32170f.addAll(eVar.f32162e);
                }
            }
            if (!eVar.f32163f.isEmpty()) {
                if (this.f32171g.isEmpty()) {
                    this.f32171g = eVar.f32163f;
                    this.f32168d &= -5;
                } else {
                    if ((this.f32168d & 4) != 4) {
                        this.f32171g = new ArrayList(this.f32171g);
                        this.f32168d |= 4;
                    }
                    this.f32171g.addAll(eVar.f32163f);
                }
            }
            if ((eVar.f32160c & 1) == 1) {
                j jVar2 = eVar.f32164g;
                if ((this.f32168d & 8) != 8 || (jVar = this.f32172h) == j.f32258g) {
                    this.f32172h = jVar2;
                } else {
                    j.b bVarJ = j.j(jVar);
                    bVarJ.o(jVar2);
                    this.f32172h = bVarJ.n();
                }
                this.f32168d |= 8;
            }
            if ((eVar.f32160c & 2) == 2) {
                l lVar2 = eVar.f32165h;
                if ((this.f32168d & 16) != 16 || (lVar = this.f32173i) == l.f32373e) {
                    this.f32173i = lVar2;
                } else {
                    l.b bVarM = l.b.m();
                    bVarM.o(lVar);
                    bVarM.o(lVar2);
                    this.f32173i = bVarM.n();
                }
                this.f32168d |= 16;
            }
            n(eVar);
            this.f32467a = this.f32467a.c(eVar.f32159b);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0019  */
        public final void r(d dVar, f fVar) throws Throwable {
            e eVar = null;
            try {
                try {
                    q((e) e.f32158l.a(dVar, fVar));
                } catch (j e10) {
                    e eVar2 = (e) e10.f32485a;
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        eVar = eVar2;
                        if (eVar != null) {
                            q(eVar);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (eVar != null) {
                    q(eVar);
                }
                throw th;
            }
        }
    }

    static {
        e eVar = new e(true);
        f32157k = eVar;
        eVar.f32161d = Collections.emptyList();
        eVar.f32162e = Collections.emptyList();
        eVar.f32163f = Collections.emptyList();
        eVar.f32164g = j.f32258g;
        eVar.f32165h = l.f32373e;
    }

    private e(d dVar, f fVar) {
        this.f32166i = (byte) -1;
        this.f32167j = -1;
        this.f32161d = Collections.emptyList();
        this.f32162e = Collections.emptyList();
        this.f32163f = Collections.emptyList();
        this.f32164g = j.f32258g;
        this.f32165h = l.f32373e;
        c.b bVarP = c.p();
        p174kotlin.reflect.jvm.internal.impl.protobuf.e eVarJ = p174kotlin.reflect.jvm.internal.impl.protobuf.e.j(bVarP, 1);
        boolean z10 = false;
        int i10 = 0;
        while (!z10) {
            try {
                try {
                    int iO = dVar.o();
                    if (iO != 0) {
                        if (iO == 26) {
                            int i11 = (i10 == true ? 1 : 0) & 1;
                            i10 = i10;
                            if (i11 != 1) {
                                this.f32161d = new ArrayList();
                                i10 = (i10 == true ? 1 : 0) | 1;
                            }
                            this.f32161d.add((d) dVar.h(d.f32122v, fVar));
                        } else if (iO == 34) {
                            int i12 = (i10 == true ? 1 : 0) & 2;
                            i10 = i10;
                            if (i12 != 2) {
                                this.f32162e = new ArrayList();
                                i10 = (i10 == true ? 1 : 0) | 2;
                            }
                            this.f32162e.add((g) dVar.h(g.f32190v, fVar));
                        } else if (iO != 42) {
                            l.b bVarM = null;
                            j.b bVarJ = null;
                            if (iO == 242) {
                                if ((this.f32160c & 1) == 1) {
                                    j jVar = this.f32164g;
                                    jVar.getClass();
                                    bVarJ = j.j(jVar);
                                }
                                j jVar2 = (j) dVar.h(j.f32259h, fVar);
                                this.f32164g = jVar2;
                                if (bVarJ != null) {
                                    bVarJ.o(jVar2);
                                    this.f32164g = bVarJ.n();
                                }
                                this.f32160c |= 1;
                            } else if (iO == 258) {
                                if ((this.f32160c & 2) == 2) {
                                    l lVar = this.f32165h;
                                    lVar.getClass();
                                    bVarM = l.b.m();
                                    bVarM.o(lVar);
                                }
                                l lVar2 = (l) dVar.h(l.f32374f, fVar);
                                this.f32165h = lVar2;
                                if (bVarM != null) {
                                    bVarM.o(lVar2);
                                    this.f32165h = bVarM.n();
                                }
                                this.f32160c |= 2;
                            } else if (!p(dVar, eVarJ, fVar, iO)) {
                            }
                        } else {
                            int i13 = (i10 == true ? 1 : 0) & 4;
                            i10 = i10;
                            if (i13 != 4) {
                                this.f32163f = new ArrayList();
                                i10 = (i10 == true ? 1 : 0) | 4;
                            }
                            this.f32163f.add((i) dVar.h(i.f32234p, fVar));
                        }
                    }
                    z10 = true;
                } catch (j e10) {
                    e10.f32485a = this;
                    throw e10;
                } catch (IOException e11) {
                    j jVar3 = new j(e11.getMessage());
                    jVar3.f32485a = this;
                    throw jVar3;
                }
            } catch (Throwable th) {
                if (((i10 == true ? 1 : 0) & 1) == 1) {
                    this.f32161d = Collections.unmodifiableList(this.f32161d);
                }
                if (((i10 == true ? 1 : 0) & 2) == 2) {
                    this.f32162e = Collections.unmodifiableList(this.f32162e);
                }
                if (((i10 == true ? 1 : 0) & 4) == 4) {
                    this.f32163f = Collections.unmodifiableList(this.f32163f);
                }
                try {
                    eVarJ.i();
                } catch (IOException unused) {
                } finally {
                    this.f32159b = bVarP.c();
                }
                n();
                throw th;
            }
        }
        if (((i10 == true ? 1 : 0) & 1) == 1) {
            this.f32161d = Collections.unmodifiableList(this.f32161d);
        }
        if (((i10 == true ? 1 : 0) & 2) == 2) {
            this.f32162e = Collections.unmodifiableList(this.f32162e);
        }
        if (((i10 == true ? 1 : 0) & 4) == 4) {
            this.f32163f = Collections.unmodifiableList(this.f32163f);
        }
        try {
            eVarJ.i();
        } catch (IOException unused2) {
        } finally {
            this.f32159b = bVarP.c();
        }
        n();
    }

    private e(h.c<e, ?> cVar) {
        super(cVar);
        this.f32166i = (byte) -1;
        this.f32167j = -1;
        this.f32159b = cVar.f32467a;
    }

    private e(boolean z10) {
        this.f32166i = (byte) -1;
        this.f32167j = -1;
        this.f32159b = c.f32436a;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.q
    public final boolean a() {
        byte b10 = this.f32166i;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        for (int i10 = 0; i10 < this.f32161d.size(); i10++) {
            if (!this.f32161d.get(i10).a()) {
                this.f32166i = (byte) 0;
                return false;
            }
        }
        for (int i11 = 0; i11 < this.f32162e.size(); i11++) {
            if (!this.f32162e.get(i11).a()) {
                this.f32166i = (byte) 0;
                return false;
            }
        }
        for (int i12 = 0; i12 < this.f32163f.size(); i12++) {
            if (!this.f32163f.get(i12).a()) {
                this.f32166i = (byte) 0;
                return false;
            }
        }
        if ((this.f32160c & 1) == 1 && !this.f32164g.a()) {
            this.f32166i = (byte) 0;
            return false;
        }
        if (j()) {
            this.f32166i = (byte) 1;
            return true;
        }
        this.f32166i = (byte) 0;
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
        int i10 = this.f32167j;
        if (i10 != -1) {
            return i10;
        }
        int iD = 0;
        for (int i11 = 0; i11 < this.f32161d.size(); i11++) {
            iD += p174kotlin.reflect.jvm.internal.impl.protobuf.e.d(3, this.f32161d.get(i11));
        }
        for (int i12 = 0; i12 < this.f32162e.size(); i12++) {
            iD += p174kotlin.reflect.jvm.internal.impl.protobuf.e.d(4, this.f32162e.get(i12));
        }
        for (int i13 = 0; i13 < this.f32163f.size(); i13++) {
            iD += p174kotlin.reflect.jvm.internal.impl.protobuf.e.d(5, this.f32163f.get(i13));
        }
        if ((this.f32160c & 1) == 1) {
            iD += p174kotlin.reflect.jvm.internal.impl.protobuf.e.d(30, this.f32164g);
        }
        if ((this.f32160c & 2) == 2) {
            iD += p174kotlin.reflect.jvm.internal.impl.protobuf.e.d(32, this.f32165h);
        }
        int size = this.f32159b.size() + k() + iD;
        this.f32167j = size;
        return size;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.p
    public final p.a f() {
        return b.o();
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.q
    public final p g() {
        return f32157k;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.p
    public final void h(p174kotlin.reflect.jvm.internal.impl.protobuf.e eVar) {
        d();
        h.d<MessageType>.a aVarO = o();
        for (int i10 = 0; i10 < this.f32161d.size(); i10++) {
            eVar.o(3, this.f32161d.get(i10));
        }
        for (int i11 = 0; i11 < this.f32162e.size(); i11++) {
            eVar.o(4, this.f32162e.get(i11));
        }
        for (int i12 = 0; i12 < this.f32163f.size(); i12++) {
            eVar.o(5, this.f32163f.get(i12));
        }
        if ((this.f32160c & 1) == 1) {
            eVar.o(30, this.f32164g);
        }
        if ((this.f32160c & 2) == 2) {
            eVar.o(32, this.f32165h);
        }
        aVarO.a(MlKitException.CODE_SCANNER_UNAVAILABLE, eVar);
        eVar.r(this.f32159b);
    }
}
