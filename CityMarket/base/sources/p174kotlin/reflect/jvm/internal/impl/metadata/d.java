package p174kotlin.reflect.jvm.internal.impl.metadata;

import com.appsflyer.attribution.RequestError;
import io.flutter.Build;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import okio.Segment;
import p174kotlin.reflect.jvm.internal.impl.protobuf.c;
import p174kotlin.reflect.jvm.internal.impl.protobuf.e;
import p174kotlin.reflect.jvm.internal.impl.protobuf.f;
import p174kotlin.reflect.jvm.internal.impl.protobuf.h;
import p174kotlin.reflect.jvm.internal.impl.protobuf.j;
import p174kotlin.reflect.jvm.internal.impl.protobuf.p;
import p174kotlin.reflect.jvm.internal.impl.protobuf.v;

/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes3.dex */
public final class d extends h.d<d> {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final d f32121u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final a f32122v = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f32123b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f32124c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f32125d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f32126e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f32127f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ProtoBuf$Type f32128g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f32129h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public List<ProtoBuf$TypeParameter> f32130i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ProtoBuf$Type f32131j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f32132k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public List<ProtoBuf$Type> f32133l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public List<Integer> f32134m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f32135n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public List<k> f32136o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public j f32137p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public List<Integer> f32138q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public p174kotlin.reflect.jvm.internal.impl.metadata.b f32139r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public byte f32140s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f32141t;

    /* JADX INFO: compiled from: ProtoBuf.java */
    public static class a extends p174kotlin.reflect.jvm.internal.impl.protobuf.b<d> {
        @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.r
        public final Object a(p174kotlin.reflect.jvm.internal.impl.protobuf.d dVar, f fVar) {
            return new d(dVar, fVar);
        }
    }

    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends h.c<d, b> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f32142d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f32143e = 6;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f32144f = 6;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f32145g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public ProtoBuf$Type f32146h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f32147i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public List<ProtoBuf$TypeParameter> f32148j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public ProtoBuf$Type f32149k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f32150l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public List<ProtoBuf$Type> f32151m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public List<Integer> f32152n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public List<k> f32153o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public j f32154p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public List<Integer> f32155q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public p174kotlin.reflect.jvm.internal.impl.metadata.b f32156r;

        private b() {
            ProtoBuf$Type protoBuf$Type = ProtoBuf$Type.f32004t;
            this.f32146h = protoBuf$Type;
            this.f32148j = Collections.emptyList();
            this.f32149k = protoBuf$Type;
            this.f32151m = Collections.emptyList();
            this.f32152n = Collections.emptyList();
            this.f32153o = Collections.emptyList();
            this.f32154p = j.f32258g;
            this.f32155q = Collections.emptyList();
            this.f32156r = p174kotlin.reflect.jvm.internal.impl.metadata.b.f32104e;
        }

        public static b o() {
            return new b();
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0404a, kotlin.reflect.jvm.internal.impl.protobuf.p.a
        public final /* bridge */ /* synthetic */ p.a S(p174kotlin.reflect.jvm.internal.impl.protobuf.d dVar, f fVar) throws Throwable {
            r(dVar, fVar);
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.p.a
        public final p b() {
            d dVarP = p();
            if (dVarP.a()) {
                return dVarP;
            }
            throw new v(dVarP);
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
        public final /* bridge */ /* synthetic */ p174kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0404a S(p174kotlin.reflect.jvm.internal.impl.protobuf.d dVar, f fVar) throws Throwable {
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
            q((d) hVar);
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.c
        /* JADX INFO: renamed from: m */
        public final h.c i() {
            b bVar = new b();
            bVar.q(p());
            return bVar;
        }

        public final d p() {
            d dVar = new d(this);
            int i10 = this.f32142d;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            dVar.f32125d = this.f32143e;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            dVar.f32126e = this.f32144f;
            if ((i10 & 4) == 4) {
                i11 |= 4;
            }
            dVar.f32127f = this.f32145g;
            if ((i10 & 8) == 8) {
                i11 |= 8;
            }
            dVar.f32128g = this.f32146h;
            if ((i10 & 16) == 16) {
                i11 |= 16;
            }
            dVar.f32129h = this.f32147i;
            if ((i10 & 32) == 32) {
                this.f32148j = Collections.unmodifiableList(this.f32148j);
                this.f32142d &= -33;
            }
            dVar.f32130i = this.f32148j;
            if ((i10 & 64) == 64) {
                i11 |= 32;
            }
            dVar.f32131j = this.f32149k;
            if ((i10 & 128) == 128) {
                i11 |= 64;
            }
            dVar.f32132k = this.f32150l;
            if ((this.f32142d & 256) == 256) {
                this.f32151m = Collections.unmodifiableList(this.f32151m);
                this.f32142d &= -257;
            }
            dVar.f32133l = this.f32151m;
            if ((this.f32142d & 512) == 512) {
                this.f32152n = Collections.unmodifiableList(this.f32152n);
                this.f32142d &= -513;
            }
            dVar.f32134m = this.f32152n;
            if ((this.f32142d & 1024) == 1024) {
                this.f32153o = Collections.unmodifiableList(this.f32153o);
                this.f32142d &= -1025;
            }
            dVar.f32136o = this.f32153o;
            if ((i10 & 2048) == 2048) {
                i11 |= 128;
            }
            dVar.f32137p = this.f32154p;
            if ((this.f32142d & 4096) == 4096) {
                this.f32155q = Collections.unmodifiableList(this.f32155q);
                this.f32142d &= -4097;
            }
            dVar.f32138q = this.f32155q;
            if ((i10 & Segment.SIZE) == 8192) {
                i11 |= 256;
            }
            dVar.f32139r = this.f32156r;
            dVar.f32124c = i11;
            return dVar;
        }

        public final void q(d dVar) {
            p174kotlin.reflect.jvm.internal.impl.metadata.b bVar;
            j jVar;
            ProtoBuf$Type protoBuf$Type;
            ProtoBuf$Type protoBuf$Type2;
            if (dVar == d.f32121u) {
                return;
            }
            int i10 = dVar.f32124c;
            if ((i10 & 1) == 1) {
                int i11 = dVar.f32125d;
                this.f32142d = 1 | this.f32142d;
                this.f32143e = i11;
            }
            if ((i10 & 2) == 2) {
                int i12 = dVar.f32126e;
                this.f32142d = 2 | this.f32142d;
                this.f32144f = i12;
            }
            if ((i10 & 4) == 4) {
                int i13 = dVar.f32127f;
                this.f32142d = 4 | this.f32142d;
                this.f32145g = i13;
            }
            if ((i10 & 8) == 8) {
                ProtoBuf$Type protoBuf$Type3 = dVar.f32128g;
                if ((this.f32142d & 8) != 8 || (protoBuf$Type2 = this.f32146h) == ProtoBuf$Type.f32004t) {
                    this.f32146h = protoBuf$Type3;
                } else {
                    ProtoBuf$Type.b bVarT = ProtoBuf$Type.t(protoBuf$Type2);
                    bVarT.q(protoBuf$Type3);
                    this.f32146h = bVarT.p();
                }
                this.f32142d |= 8;
            }
            if ((dVar.f32124c & 16) == 16) {
                int i14 = dVar.f32129h;
                this.f32142d = 16 | this.f32142d;
                this.f32147i = i14;
            }
            if (!dVar.f32130i.isEmpty()) {
                if (this.f32148j.isEmpty()) {
                    this.f32148j = dVar.f32130i;
                    this.f32142d &= -33;
                } else {
                    if ((this.f32142d & 32) != 32) {
                        this.f32148j = new ArrayList(this.f32148j);
                        this.f32142d |= 32;
                    }
                    this.f32148j.addAll(dVar.f32130i);
                }
            }
            if (dVar.r()) {
                ProtoBuf$Type protoBuf$Type4 = dVar.f32131j;
                if ((this.f32142d & 64) != 64 || (protoBuf$Type = this.f32149k) == ProtoBuf$Type.f32004t) {
                    this.f32149k = protoBuf$Type4;
                } else {
                    ProtoBuf$Type.b bVarT2 = ProtoBuf$Type.t(protoBuf$Type);
                    bVarT2.q(protoBuf$Type4);
                    this.f32149k = bVarT2.p();
                }
                this.f32142d |= 64;
            }
            if ((dVar.f32124c & 64) == 64) {
                int i15 = dVar.f32132k;
                this.f32142d |= 128;
                this.f32150l = i15;
            }
            if (!dVar.f32133l.isEmpty()) {
                if (this.f32151m.isEmpty()) {
                    this.f32151m = dVar.f32133l;
                    this.f32142d &= -257;
                } else {
                    if ((this.f32142d & 256) != 256) {
                        this.f32151m = new ArrayList(this.f32151m);
                        this.f32142d |= 256;
                    }
                    this.f32151m.addAll(dVar.f32133l);
                }
            }
            if (!dVar.f32134m.isEmpty()) {
                if (this.f32152n.isEmpty()) {
                    this.f32152n = dVar.f32134m;
                    this.f32142d &= -513;
                } else {
                    if ((this.f32142d & 512) != 512) {
                        this.f32152n = new ArrayList(this.f32152n);
                        this.f32142d |= 512;
                    }
                    this.f32152n.addAll(dVar.f32134m);
                }
            }
            if (!dVar.f32136o.isEmpty()) {
                if (this.f32153o.isEmpty()) {
                    this.f32153o = dVar.f32136o;
                    this.f32142d &= -1025;
                } else {
                    if ((this.f32142d & 1024) != 1024) {
                        this.f32153o = new ArrayList(this.f32153o);
                        this.f32142d |= 1024;
                    }
                    this.f32153o.addAll(dVar.f32136o);
                }
            }
            if ((dVar.f32124c & 128) == 128) {
                j jVar2 = dVar.f32137p;
                if ((this.f32142d & 2048) != 2048 || (jVar = this.f32154p) == j.f32258g) {
                    this.f32154p = jVar2;
                } else {
                    j.b bVarJ = j.j(jVar);
                    bVarJ.o(jVar2);
                    this.f32154p = bVarJ.n();
                }
                this.f32142d |= 2048;
            }
            if (!dVar.f32138q.isEmpty()) {
                if (this.f32155q.isEmpty()) {
                    this.f32155q = dVar.f32138q;
                    this.f32142d &= -4097;
                } else {
                    if ((this.f32142d & 4096) != 4096) {
                        this.f32155q = new ArrayList(this.f32155q);
                        this.f32142d |= 4096;
                    }
                    this.f32155q.addAll(dVar.f32138q);
                }
            }
            if ((dVar.f32124c & 256) == 256) {
                p174kotlin.reflect.jvm.internal.impl.metadata.b bVar2 = dVar.f32139r;
                if ((this.f32142d & Segment.SIZE) != 8192 || (bVar = this.f32156r) == p174kotlin.reflect.jvm.internal.impl.metadata.b.f32104e) {
                    this.f32156r = bVar2;
                } else {
                    p174kotlin.reflect.jvm.internal.impl.metadata.b.C0401b c0401bM = p174kotlin.reflect.jvm.internal.impl.metadata.b.C0401b.m();
                    c0401bM.o(bVar);
                    c0401bM.o(bVar2);
                    this.f32156r = c0401bM.n();
                }
                this.f32142d |= Segment.SIZE;
            }
            n(dVar);
            this.f32467a = this.f32467a.c(dVar.f32123b);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0019  */
        public final void r(p174kotlin.reflect.jvm.internal.impl.protobuf.d dVar, f fVar) throws Throwable {
            d dVar2 = null;
            try {
                try {
                    q((d) d.f32122v.a(dVar, fVar));
                } catch (j e10) {
                    d dVar3 = (d) e10.f32485a;
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        dVar2 = dVar3;
                        if (dVar2 != null) {
                            q(dVar2);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (dVar2 != null) {
                    q(dVar2);
                }
                throw th;
            }
        }
    }

    static {
        d dVar = new d(true);
        f32121u = dVar;
        dVar.s();
    }

    private d(p174kotlin.reflect.jvm.internal.impl.protobuf.d dVar, f fVar) {
        this.f32135n = -1;
        this.f32140s = (byte) -1;
        this.f32141t = -1;
        s();
        c.b bVarP = c.p();
        e eVarJ = e.j(bVarP, 1);
        boolean z10 = false;
        int i10 = 0;
        while (!z10) {
            try {
                try {
                    int iO = dVar.o();
                    ProtoBuf$Type.b bVarT = null;
                    p174kotlin.reflect.jvm.internal.impl.metadata.b.C0401b c0401bM = null;
                    j.b bVarJ = null;
                    ProtoBuf$Type.b bVarT2 = null;
                    switch (iO) {
                        case 0:
                            break;
                        case 8:
                            this.f32124c |= 2;
                            this.f32126e = dVar.l();
                            continue;
                        case 16:
                            this.f32124c |= 4;
                            this.f32127f = dVar.l();
                            continue;
                        case 26:
                            if ((this.f32124c & 8) == 8) {
                                ProtoBuf$Type protoBuf$Type = this.f32128g;
                                protoBuf$Type.getClass();
                                bVarT = ProtoBuf$Type.t(protoBuf$Type);
                            }
                            ProtoBuf$Type protoBuf$Type2 = (ProtoBuf$Type) dVar.h(ProtoBuf$Type.f32005u, fVar);
                            this.f32128g = protoBuf$Type2;
                            if (bVarT != null) {
                                bVarT.q(protoBuf$Type2);
                                this.f32128g = bVarT.p();
                            }
                            this.f32124c |= 8;
                            continue;
                        case Build.API_LEVELS.API_34 /* 34 */:
                            int i11 = (i10 == true ? 1 : 0) & 32;
                            i10 = i10;
                            if (i11 != 32) {
                                this.f32130i = new ArrayList();
                                i10 = (i10 == true ? 1 : 0) | 32;
                            }
                            this.f32130i.add((ProtoBuf$TypeParameter) dVar.h(ProtoBuf$TypeParameter.f32053n, fVar));
                            continue;
                        case 42:
                            if ((this.f32124c & 32) == 32) {
                                ProtoBuf$Type protoBuf$Type3 = this.f32131j;
                                protoBuf$Type3.getClass();
                                bVarT2 = ProtoBuf$Type.t(protoBuf$Type3);
                            }
                            ProtoBuf$Type protoBuf$Type4 = (ProtoBuf$Type) dVar.h(ProtoBuf$Type.f32005u, fVar);
                            this.f32131j = protoBuf$Type4;
                            if (bVarT2 != null) {
                                bVarT2.q(protoBuf$Type4);
                                this.f32131j = bVarT2.p();
                            }
                            this.f32124c |= 32;
                            continue;
                        case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                            int i12 = (i10 == true ? 1 : 0) & 1024;
                            i10 = i10;
                            if (i12 != 1024) {
                                this.f32136o = new ArrayList();
                                i10 = (i10 == true ? 1 : 0) | 1024;
                            }
                            this.f32136o.add((k) dVar.h(k.f32355m, fVar));
                            continue;
                        case 56:
                            this.f32124c |= 16;
                            this.f32129h = dVar.l();
                            continue;
                        case 64:
                            this.f32124c |= 64;
                            this.f32132k = dVar.l();
                            continue;
                        case 72:
                            this.f32124c |= 1;
                            this.f32125d = dVar.l();
                            continue;
                        case 82:
                            int i13 = (i10 == true ? 1 : 0) & 256;
                            i10 = i10;
                            if (i13 != 256) {
                                this.f32133l = new ArrayList();
                                i10 = (i10 == true ? 1 : 0) | 256;
                            }
                            this.f32133l.add((ProtoBuf$Type) dVar.h(ProtoBuf$Type.f32005u, fVar));
                            continue;
                        case 88:
                            int i14 = (i10 == true ? 1 : 0) & 512;
                            i10 = i10;
                            if (i14 != 512) {
                                this.f32134m = new ArrayList();
                                i10 = (i10 == true ? 1 : 0) | 512;
                            }
                            this.f32134m.add(Integer.valueOf(dVar.l()));
                            continue;
                        case 90:
                            int iE = dVar.e(dVar.l());
                            int i15 = (i10 == true ? 1 : 0) & 512;
                            i10 = i10;
                            if (i15 != 512 && dVar.b() > 0) {
                                i10 = i10;
                                this.f32134m = new ArrayList();
                                i10 = (i10 == true ? 1 : 0) | 512;
                            }
                            i10 = i10;
                            while (dVar.b() > 0) {
                                this.f32134m.add(Integer.valueOf(dVar.l()));
                            }
                            dVar.d(iE);
                            continue;
                        case 242:
                            if ((this.f32124c & 128) == 128) {
                                j jVar = this.f32137p;
                                jVar.getClass();
                                bVarJ = j.j(jVar);
                            }
                            j jVar2 = (j) dVar.h(j.f32259h, fVar);
                            this.f32137p = jVar2;
                            if (bVarJ != null) {
                                bVarJ.o(jVar2);
                                this.f32137p = bVarJ.n();
                            }
                            this.f32124c |= 128;
                            continue;
                        case 248:
                            int i16 = (i10 == true ? 1 : 0) & 4096;
                            i10 = i10;
                            if (i16 != 4096) {
                                this.f32138q = new ArrayList();
                                i10 = (i10 == true ? 1 : 0) | 4096;
                            }
                            this.f32138q.add(Integer.valueOf(dVar.l()));
                            continue;
                        case 250:
                            int iE2 = dVar.e(dVar.l());
                            int i17 = (i10 == true ? 1 : 0) & 4096;
                            i10 = i10;
                            if (i17 != 4096 && dVar.b() > 0) {
                                i10 = i10;
                                this.f32138q = new ArrayList();
                                i10 = (i10 == true ? 1 : 0) | 4096;
                            }
                            i10 = i10;
                            while (dVar.b() > 0) {
                                this.f32138q.add(Integer.valueOf(dVar.l()));
                            }
                            dVar.d(iE2);
                            continue;
                        case 258:
                            if ((this.f32124c & 256) == 256) {
                                p174kotlin.reflect.jvm.internal.impl.metadata.b bVar = this.f32139r;
                                bVar.getClass();
                                c0401bM = p174kotlin.reflect.jvm.internal.impl.metadata.b.C0401b.m();
                                c0401bM.o(bVar);
                            }
                            p174kotlin.reflect.jvm.internal.impl.metadata.b bVar2 = (p174kotlin.reflect.jvm.internal.impl.metadata.b) dVar.h(p174kotlin.reflect.jvm.internal.impl.metadata.b.f32105f, fVar);
                            this.f32139r = bVar2;
                            if (c0401bM != null) {
                                c0401bM.o(bVar2);
                                this.f32139r = c0401bM.n();
                            }
                            this.f32124c |= 256;
                            continue;
                        default:
                            if (!p(dVar, eVarJ, fVar, iO)) {
                                break;
                            }
                            break;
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
                if (((i10 == true ? 1 : 0) & 32) == 32) {
                    this.f32130i = Collections.unmodifiableList(this.f32130i);
                }
                if (((i10 == true ? 1 : 0) & 1024) == 1024) {
                    this.f32136o = Collections.unmodifiableList(this.f32136o);
                }
                if (((i10 == true ? 1 : 0) & 256) == 256) {
                    this.f32133l = Collections.unmodifiableList(this.f32133l);
                }
                if (((i10 == true ? 1 : 0) & 512) == 512) {
                    this.f32134m = Collections.unmodifiableList(this.f32134m);
                }
                if (((i10 == true ? 1 : 0) & 4096) == 4096) {
                    this.f32138q = Collections.unmodifiableList(this.f32138q);
                }
                try {
                    eVarJ.i();
                } catch (IOException unused) {
                } finally {
                    this.f32123b = bVarP.c();
                }
                n();
                throw th;
            }
        }
        if (((i10 == true ? 1 : 0) & 32) == 32) {
            this.f32130i = Collections.unmodifiableList(this.f32130i);
        }
        if (((i10 == true ? 1 : 0) & 1024) == 1024) {
            this.f32136o = Collections.unmodifiableList(this.f32136o);
        }
        if (((i10 == true ? 1 : 0) & 256) == 256) {
            this.f32133l = Collections.unmodifiableList(this.f32133l);
        }
        if (((i10 == true ? 1 : 0) & 512) == 512) {
            this.f32134m = Collections.unmodifiableList(this.f32134m);
        }
        if (((i10 == true ? 1 : 0) & 4096) == 4096) {
            this.f32138q = Collections.unmodifiableList(this.f32138q);
        }
        try {
            eVarJ.i();
        } catch (IOException unused2) {
        } finally {
            this.f32123b = bVarP.c();
        }
        n();
    }

    private d(h.c<d, ?> cVar) {
        super(cVar);
        this.f32135n = -1;
        this.f32140s = (byte) -1;
        this.f32141t = -1;
        this.f32123b = cVar.f32467a;
    }

    private d(boolean z10) {
        this.f32135n = -1;
        this.f32140s = (byte) -1;
        this.f32141t = -1;
        this.f32123b = c.f32436a;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.q
    public final boolean a() {
        byte b10 = this.f32140s;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        int i10 = this.f32124c;
        if ((i10 & 4) != 4) {
            this.f32140s = (byte) 0;
            return false;
        }
        if ((i10 & 8) == 8 && !this.f32128g.a()) {
            this.f32140s = (byte) 0;
            return false;
        }
        for (int i11 = 0; i11 < this.f32130i.size(); i11++) {
            if (!this.f32130i.get(i11).a()) {
                this.f32140s = (byte) 0;
                return false;
            }
        }
        if (r() && !this.f32131j.a()) {
            this.f32140s = (byte) 0;
            return false;
        }
        for (int i12 = 0; i12 < this.f32133l.size(); i12++) {
            if (!this.f32133l.get(i12).a()) {
                this.f32140s = (byte) 0;
                return false;
            }
        }
        for (int i13 = 0; i13 < this.f32136o.size(); i13++) {
            if (!this.f32136o.get(i13).a()) {
                this.f32140s = (byte) 0;
                return false;
            }
        }
        if ((this.f32124c & 128) == 128 && !this.f32137p.a()) {
            this.f32140s = (byte) 0;
            return false;
        }
        if ((this.f32124c & 256) == 256 && !this.f32139r.a()) {
            this.f32140s = (byte) 0;
            return false;
        }
        if (j()) {
            this.f32140s = (byte) 1;
            return true;
        }
        this.f32140s = (byte) 0;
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
        int i10 = this.f32141t;
        if (i10 != -1) {
            return i10;
        }
        int iB = (this.f32124c & 2) == 2 ? e.b(1, this.f32126e) : 0;
        if ((this.f32124c & 4) == 4) {
            iB += e.b(2, this.f32127f);
        }
        if ((this.f32124c & 8) == 8) {
            iB += e.d(3, this.f32128g);
        }
        for (int i11 = 0; i11 < this.f32130i.size(); i11++) {
            iB += e.d(4, this.f32130i.get(i11));
        }
        if ((this.f32124c & 32) == 32) {
            iB += e.d(5, this.f32131j);
        }
        for (int i12 = 0; i12 < this.f32136o.size(); i12++) {
            iB += e.d(6, this.f32136o.get(i12));
        }
        if ((this.f32124c & 16) == 16) {
            iB += e.b(7, this.f32129h);
        }
        if ((this.f32124c & 64) == 64) {
            iB += e.b(8, this.f32132k);
        }
        if ((this.f32124c & 1) == 1) {
            iB += e.b(9, this.f32125d);
        }
        for (int i13 = 0; i13 < this.f32133l.size(); i13++) {
            iB += e.d(10, this.f32133l.get(i13));
        }
        int iC = 0;
        for (int i14 = 0; i14 < this.f32134m.size(); i14++) {
            iC += e.c(this.f32134m.get(i14).intValue());
        }
        int iD = iB + iC;
        if (!this.f32134m.isEmpty()) {
            iD = iD + 1 + e.c(iC);
        }
        this.f32135n = iC;
        if ((this.f32124c & 128) == 128) {
            iD += e.d(30, this.f32137p);
        }
        int iC2 = 0;
        for (int i15 = 0; i15 < this.f32138q.size(); i15++) {
            iC2 += e.c(this.f32138q.get(i15).intValue());
        }
        int size = (this.f32138q.size() * 2) + iD + iC2;
        if ((this.f32124c & 256) == 256) {
            size += e.d(32, this.f32139r);
        }
        int size2 = this.f32123b.size() + k() + size;
        this.f32141t = size2;
        return size2;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.p
    public final p.a f() {
        return b.o();
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.q
    public final p g() {
        return f32121u;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.p
    public final void h(e eVar) {
        d();
        h.d<MessageType>.a aVarO = o();
        if ((this.f32124c & 2) == 2) {
            eVar.m(1, this.f32126e);
        }
        if ((this.f32124c & 4) == 4) {
            eVar.m(2, this.f32127f);
        }
        if ((this.f32124c & 8) == 8) {
            eVar.o(3, this.f32128g);
        }
        for (int i10 = 0; i10 < this.f32130i.size(); i10++) {
            eVar.o(4, this.f32130i.get(i10));
        }
        if ((this.f32124c & 32) == 32) {
            eVar.o(5, this.f32131j);
        }
        for (int i11 = 0; i11 < this.f32136o.size(); i11++) {
            eVar.o(6, this.f32136o.get(i11));
        }
        if ((this.f32124c & 16) == 16) {
            eVar.m(7, this.f32129h);
        }
        if ((this.f32124c & 64) == 64) {
            eVar.m(8, this.f32132k);
        }
        if ((this.f32124c & 1) == 1) {
            eVar.m(9, this.f32125d);
        }
        for (int i12 = 0; i12 < this.f32133l.size(); i12++) {
            eVar.o(10, this.f32133l.get(i12));
        }
        if (this.f32134m.size() > 0) {
            eVar.v(90);
            eVar.v(this.f32135n);
        }
        for (int i13 = 0; i13 < this.f32134m.size(); i13++) {
            eVar.n(this.f32134m.get(i13).intValue());
        }
        if ((this.f32124c & 128) == 128) {
            eVar.o(30, this.f32137p);
        }
        for (int i14 = 0; i14 < this.f32138q.size(); i14++) {
            eVar.m(31, this.f32138q.get(i14).intValue());
        }
        if ((this.f32124c & 256) == 256) {
            eVar.o(32, this.f32139r);
        }
        aVarO.a(19000, eVar);
        eVar.r(this.f32123b);
    }

    public final boolean r() {
        return (this.f32124c & 32) == 32;
    }

    public final void s() {
        this.f32125d = 6;
        this.f32126e = 6;
        this.f32127f = 0;
        ProtoBuf$Type protoBuf$Type = ProtoBuf$Type.f32004t;
        this.f32128g = protoBuf$Type;
        this.f32129h = 0;
        this.f32130i = Collections.emptyList();
        this.f32131j = protoBuf$Type;
        this.f32132k = 0;
        this.f32133l = Collections.emptyList();
        this.f32134m = Collections.emptyList();
        this.f32136o = Collections.emptyList();
        this.f32137p = j.f32258g;
        this.f32138q = Collections.emptyList();
        this.f32139r = p174kotlin.reflect.jvm.internal.impl.metadata.b.f32104e;
    }
}
