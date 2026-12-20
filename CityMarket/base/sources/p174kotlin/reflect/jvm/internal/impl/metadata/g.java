package p174kotlin.reflect.jvm.internal.impl.metadata;

import com.appsflyer.attribution.RequestError;
import io.flutter.Build;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import okio.Segment;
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
public final class g extends h.d<g> {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final g f32189u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final a f32190v = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f32191b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f32192c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f32193d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f32194e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f32195f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ProtoBuf$Type f32196g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f32197h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public List<ProtoBuf$TypeParameter> f32198i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ProtoBuf$Type f32199j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f32200k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public List<ProtoBuf$Type> f32201l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public List<Integer> f32202m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f32203n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public k f32204o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f32205p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f32206q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public List<Integer> f32207r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public byte f32208s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f32209t;

    /* JADX INFO: compiled from: ProtoBuf.java */
    public static class a extends p174kotlin.reflect.jvm.internal.impl.protobuf.b<g> {
        @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.r
        public final Object a(d dVar, f fVar) {
            return new g(dVar, fVar);
        }
    }

    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends h.c<g, b> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f32210d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f32211e = 518;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f32212f = 2054;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f32213g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public ProtoBuf$Type f32214h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f32215i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public List<ProtoBuf$TypeParameter> f32216j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public ProtoBuf$Type f32217k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f32218l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public List<ProtoBuf$Type> f32219m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public List<Integer> f32220n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public k f32221o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f32222p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f32223q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public List<Integer> f32224r;

        private b() {
            ProtoBuf$Type protoBuf$Type = ProtoBuf$Type.f32004t;
            this.f32214h = protoBuf$Type;
            this.f32216j = Collections.emptyList();
            this.f32217k = protoBuf$Type;
            this.f32219m = Collections.emptyList();
            this.f32220n = Collections.emptyList();
            this.f32221o = k.f32354l;
            this.f32224r = Collections.emptyList();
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
            g gVarP = p();
            if (gVarP.a()) {
                return gVarP;
            }
            throw new v(gVarP);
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
            q((g) hVar);
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.c
        /* JADX INFO: renamed from: m */
        public final h.c i() {
            b bVar = new b();
            bVar.q(p());
            return bVar;
        }

        public final g p() {
            g gVar = new g(this);
            int i10 = this.f32210d;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            gVar.f32193d = this.f32211e;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            gVar.f32194e = this.f32212f;
            if ((i10 & 4) == 4) {
                i11 |= 4;
            }
            gVar.f32195f = this.f32213g;
            if ((i10 & 8) == 8) {
                i11 |= 8;
            }
            gVar.f32196g = this.f32214h;
            if ((i10 & 16) == 16) {
                i11 |= 16;
            }
            gVar.f32197h = this.f32215i;
            if ((i10 & 32) == 32) {
                this.f32216j = Collections.unmodifiableList(this.f32216j);
                this.f32210d &= -33;
            }
            gVar.f32198i = this.f32216j;
            if ((i10 & 64) == 64) {
                i11 |= 32;
            }
            gVar.f32199j = this.f32217k;
            if ((i10 & 128) == 128) {
                i11 |= 64;
            }
            gVar.f32200k = this.f32218l;
            if ((this.f32210d & 256) == 256) {
                this.f32219m = Collections.unmodifiableList(this.f32219m);
                this.f32210d &= -257;
            }
            gVar.f32201l = this.f32219m;
            if ((this.f32210d & 512) == 512) {
                this.f32220n = Collections.unmodifiableList(this.f32220n);
                this.f32210d &= -513;
            }
            gVar.f32202m = this.f32220n;
            if ((i10 & 1024) == 1024) {
                i11 |= 128;
            }
            gVar.f32204o = this.f32221o;
            if ((i10 & 2048) == 2048) {
                i11 |= 256;
            }
            gVar.f32205p = this.f32222p;
            if ((i10 & 4096) == 4096) {
                i11 |= 512;
            }
            gVar.f32206q = this.f32223q;
            if ((this.f32210d & Segment.SIZE) == 8192) {
                this.f32224r = Collections.unmodifiableList(this.f32224r);
                this.f32210d &= -8193;
            }
            gVar.f32207r = this.f32224r;
            gVar.f32192c = i11;
            return gVar;
        }

        public final void q(g gVar) {
            k kVar;
            ProtoBuf$Type protoBuf$Type;
            ProtoBuf$Type protoBuf$Type2;
            if (gVar == g.f32189u) {
                return;
            }
            int i10 = gVar.f32192c;
            if ((i10 & 1) == 1) {
                int i11 = gVar.f32193d;
                this.f32210d = 1 | this.f32210d;
                this.f32211e = i11;
            }
            if ((i10 & 2) == 2) {
                int i12 = gVar.f32194e;
                this.f32210d = 2 | this.f32210d;
                this.f32212f = i12;
            }
            if ((i10 & 4) == 4) {
                int i13 = gVar.f32195f;
                this.f32210d = 4 | this.f32210d;
                this.f32213g = i13;
            }
            if ((i10 & 8) == 8) {
                ProtoBuf$Type protoBuf$Type3 = gVar.f32196g;
                if ((this.f32210d & 8) != 8 || (protoBuf$Type2 = this.f32214h) == ProtoBuf$Type.f32004t) {
                    this.f32214h = protoBuf$Type3;
                } else {
                    ProtoBuf$Type.b bVarT = ProtoBuf$Type.t(protoBuf$Type2);
                    bVarT.q(protoBuf$Type3);
                    this.f32214h = bVarT.p();
                }
                this.f32210d |= 8;
            }
            if ((gVar.f32192c & 16) == 16) {
                int i14 = gVar.f32197h;
                this.f32210d = 16 | this.f32210d;
                this.f32215i = i14;
            }
            if (!gVar.f32198i.isEmpty()) {
                if (this.f32216j.isEmpty()) {
                    this.f32216j = gVar.f32198i;
                    this.f32210d &= -33;
                } else {
                    if ((this.f32210d & 32) != 32) {
                        this.f32216j = new ArrayList(this.f32216j);
                        this.f32210d |= 32;
                    }
                    this.f32216j.addAll(gVar.f32198i);
                }
            }
            if (gVar.r()) {
                ProtoBuf$Type protoBuf$Type4 = gVar.f32199j;
                if ((this.f32210d & 64) != 64 || (protoBuf$Type = this.f32217k) == ProtoBuf$Type.f32004t) {
                    this.f32217k = protoBuf$Type4;
                } else {
                    ProtoBuf$Type.b bVarT2 = ProtoBuf$Type.t(protoBuf$Type);
                    bVarT2.q(protoBuf$Type4);
                    this.f32217k = bVarT2.p();
                }
                this.f32210d |= 64;
            }
            if ((gVar.f32192c & 64) == 64) {
                int i15 = gVar.f32200k;
                this.f32210d |= 128;
                this.f32218l = i15;
            }
            if (!gVar.f32201l.isEmpty()) {
                if (this.f32219m.isEmpty()) {
                    this.f32219m = gVar.f32201l;
                    this.f32210d &= -257;
                } else {
                    if ((this.f32210d & 256) != 256) {
                        this.f32219m = new ArrayList(this.f32219m);
                        this.f32210d |= 256;
                    }
                    this.f32219m.addAll(gVar.f32201l);
                }
            }
            if (!gVar.f32202m.isEmpty()) {
                if (this.f32220n.isEmpty()) {
                    this.f32220n = gVar.f32202m;
                    this.f32210d &= -513;
                } else {
                    if ((this.f32210d & 512) != 512) {
                        this.f32220n = new ArrayList(this.f32220n);
                        this.f32210d |= 512;
                    }
                    this.f32220n.addAll(gVar.f32202m);
                }
            }
            if ((gVar.f32192c & 128) == 128) {
                k kVar2 = gVar.f32204o;
                if ((this.f32210d & 1024) != 1024 || (kVar = this.f32221o) == k.f32354l) {
                    this.f32221o = kVar2;
                } else {
                    k.b bVarO = k.b.o();
                    bVarO.q(kVar);
                    bVarO.q(kVar2);
                    this.f32221o = bVarO.p();
                }
                this.f32210d |= 1024;
            }
            int i16 = gVar.f32192c;
            if ((i16 & 256) == 256) {
                int i17 = gVar.f32205p;
                this.f32210d |= 2048;
                this.f32222p = i17;
            }
            if ((i16 & 512) == 512) {
                int i18 = gVar.f32206q;
                this.f32210d |= 4096;
                this.f32223q = i18;
            }
            if (!gVar.f32207r.isEmpty()) {
                if (this.f32224r.isEmpty()) {
                    this.f32224r = gVar.f32207r;
                    this.f32210d &= -8193;
                } else {
                    if ((this.f32210d & Segment.SIZE) != 8192) {
                        this.f32224r = new ArrayList(this.f32224r);
                        this.f32210d |= Segment.SIZE;
                    }
                    this.f32224r.addAll(gVar.f32207r);
                }
            }
            n(gVar);
            this.f32467a = this.f32467a.c(gVar.f32191b);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0019  */
        public final void r(d dVar, f fVar) throws Throwable {
            g gVar = null;
            try {
                try {
                    q((g) g.f32190v.a(dVar, fVar));
                } catch (j e10) {
                    g gVar2 = (g) e10.f32485a;
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        gVar = gVar2;
                        if (gVar != null) {
                            q(gVar);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (gVar != null) {
                    q(gVar);
                }
                throw th;
            }
        }
    }

    static {
        g gVar = new g(true);
        f32189u = gVar;
        gVar.s();
    }

    private g(d dVar, f fVar) {
        this.f32203n = -1;
        this.f32208s = (byte) -1;
        this.f32209t = -1;
        s();
        c.b bVarP = c.p();
        e eVarJ = e.j(bVarP, 1);
        boolean z10 = false;
        int i10 = 0;
        while (!z10) {
            try {
                try {
                    try {
                        int iO = dVar.o();
                        ProtoBuf$Type.b bVarT = null;
                        k.b bVarO = null;
                        ProtoBuf$Type.b bVarT2 = null;
                        switch (iO) {
                            case 0:
                                break;
                            case 8:
                                this.f32192c |= 2;
                                this.f32194e = dVar.l();
                                continue;
                            case 16:
                                this.f32192c |= 4;
                                this.f32195f = dVar.l();
                                continue;
                            case 26:
                                if ((this.f32192c & 8) == 8) {
                                    ProtoBuf$Type protoBuf$Type = this.f32196g;
                                    protoBuf$Type.getClass();
                                    bVarT = ProtoBuf$Type.t(protoBuf$Type);
                                }
                                ProtoBuf$Type protoBuf$Type2 = (ProtoBuf$Type) dVar.h(ProtoBuf$Type.f32005u, fVar);
                                this.f32196g = protoBuf$Type2;
                                if (bVarT != null) {
                                    bVarT.q(protoBuf$Type2);
                                    this.f32196g = bVarT.p();
                                }
                                this.f32192c |= 8;
                                continue;
                            case Build.API_LEVELS.API_34 /* 34 */:
                                int i11 = (i10 == true ? 1 : 0) & 32;
                                i10 = i10;
                                if (i11 != 32) {
                                    this.f32198i = new ArrayList();
                                    i10 = (i10 == true ? 1 : 0) | 32;
                                }
                                this.f32198i.add((ProtoBuf$TypeParameter) dVar.h(ProtoBuf$TypeParameter.f32053n, fVar));
                                continue;
                            case 42:
                                if ((this.f32192c & 32) == 32) {
                                    ProtoBuf$Type protoBuf$Type3 = this.f32199j;
                                    protoBuf$Type3.getClass();
                                    bVarT2 = ProtoBuf$Type.t(protoBuf$Type3);
                                }
                                ProtoBuf$Type protoBuf$Type4 = (ProtoBuf$Type) dVar.h(ProtoBuf$Type.f32005u, fVar);
                                this.f32199j = protoBuf$Type4;
                                if (bVarT2 != null) {
                                    bVarT2.q(protoBuf$Type4);
                                    this.f32199j = bVarT2.p();
                                }
                                this.f32192c |= 32;
                                continue;
                            case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                                if ((this.f32192c & 128) == 128) {
                                    k kVar = this.f32204o;
                                    kVar.getClass();
                                    bVarO = k.b.o();
                                    bVarO.q(kVar);
                                }
                                k kVar2 = (k) dVar.h(k.f32355m, fVar);
                                this.f32204o = kVar2;
                                if (bVarO != null) {
                                    bVarO.q(kVar2);
                                    this.f32204o = bVarO.p();
                                }
                                this.f32192c |= 128;
                                continue;
                            case 56:
                                this.f32192c |= 256;
                                this.f32205p = dVar.l();
                                continue;
                            case 64:
                                this.f32192c |= 512;
                                this.f32206q = dVar.l();
                                continue;
                            case 72:
                                this.f32192c |= 16;
                                this.f32197h = dVar.l();
                                continue;
                            case 80:
                                this.f32192c |= 64;
                                this.f32200k = dVar.l();
                                continue;
                            case 88:
                                this.f32192c |= 1;
                                this.f32193d = dVar.l();
                                continue;
                            case 98:
                                int i12 = (i10 == true ? 1 : 0) & 256;
                                i10 = i10;
                                if (i12 != 256) {
                                    this.f32201l = new ArrayList();
                                    i10 = (i10 == true ? 1 : 0) | 256;
                                }
                                this.f32201l.add((ProtoBuf$Type) dVar.h(ProtoBuf$Type.f32005u, fVar));
                                continue;
                            case 104:
                                int i13 = (i10 == true ? 1 : 0) & 512;
                                i10 = i10;
                                if (i13 != 512) {
                                    this.f32202m = new ArrayList();
                                    i10 = (i10 == true ? 1 : 0) | 512;
                                }
                                this.f32202m.add(Integer.valueOf(dVar.l()));
                                continue;
                            case 106:
                                int iE = dVar.e(dVar.l());
                                int i14 = (i10 == true ? 1 : 0) & 512;
                                i10 = i10;
                                if (i14 != 512 && dVar.b() > 0) {
                                    i10 = i10;
                                    this.f32202m = new ArrayList();
                                    i10 = (i10 == true ? 1 : 0) | 512;
                                }
                                i10 = i10;
                                while (dVar.b() > 0) {
                                    this.f32202m.add(Integer.valueOf(dVar.l()));
                                }
                                dVar.d(iE);
                                continue;
                            case 248:
                                int i15 = (i10 == true ? 1 : 0) & Segment.SIZE;
                                i10 = i10;
                                if (i15 != 8192) {
                                    this.f32207r = new ArrayList();
                                    i10 = (i10 == true ? 1 : 0) | Segment.SIZE;
                                }
                                this.f32207r.add(Integer.valueOf(dVar.l()));
                                continue;
                            case 250:
                                int iE2 = dVar.e(dVar.l());
                                int i16 = (i10 == true ? 1 : 0) & Segment.SIZE;
                                i10 = i10;
                                if (i16 != 8192 && dVar.b() > 0) {
                                    i10 = i10;
                                    this.f32207r = new ArrayList();
                                    i10 = (i10 == true ? 1 : 0) | Segment.SIZE;
                                }
                                i10 = i10;
                                while (dVar.b() > 0) {
                                    this.f32207r.add(Integer.valueOf(dVar.l()));
                                }
                                dVar.d(iE2);
                                continue;
                            default:
                                if (!p(dVar, eVarJ, fVar, iO)) {
                                    break;
                                }
                                break;
                        }
                        z10 = true;
                    } catch (IOException e10) {
                        j jVar = new j(e10.getMessage());
                        jVar.f32485a = this;
                        throw jVar;
                    }
                } catch (j e11) {
                    e11.f32485a = this;
                    throw e11;
                }
            } catch (Throwable th) {
                if (((i10 == true ? 1 : 0) & 32) == 32) {
                    this.f32198i = Collections.unmodifiableList(this.f32198i);
                }
                if (((i10 == true ? 1 : 0) & 256) == 256) {
                    this.f32201l = Collections.unmodifiableList(this.f32201l);
                }
                if (((i10 == true ? 1 : 0) & 512) == 512) {
                    this.f32202m = Collections.unmodifiableList(this.f32202m);
                }
                if (((i10 == true ? 1 : 0) & Segment.SIZE) == 8192) {
                    this.f32207r = Collections.unmodifiableList(this.f32207r);
                }
                try {
                    eVarJ.i();
                } catch (IOException unused) {
                } finally {
                    this.f32191b = bVarP.c();
                }
                n();
                throw th;
            }
        }
        if (((i10 == true ? 1 : 0) & 32) == 32) {
            this.f32198i = Collections.unmodifiableList(this.f32198i);
        }
        if (((i10 == true ? 1 : 0) & 256) == 256) {
            this.f32201l = Collections.unmodifiableList(this.f32201l);
        }
        if (((i10 == true ? 1 : 0) & 512) == 512) {
            this.f32202m = Collections.unmodifiableList(this.f32202m);
        }
        if (((i10 == true ? 1 : 0) & Segment.SIZE) == 8192) {
            this.f32207r = Collections.unmodifiableList(this.f32207r);
        }
        try {
            eVarJ.i();
        } catch (IOException unused2) {
        } finally {
            this.f32191b = bVarP.c();
        }
        n();
    }

    private g(h.c<g, ?> cVar) {
        super(cVar);
        this.f32203n = -1;
        this.f32208s = (byte) -1;
        this.f32209t = -1;
        this.f32191b = cVar.f32467a;
    }

    private g(boolean z10) {
        this.f32203n = -1;
        this.f32208s = (byte) -1;
        this.f32209t = -1;
        this.f32191b = c.f32436a;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.q
    public final boolean a() {
        byte b10 = this.f32208s;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        int i10 = this.f32192c;
        if ((i10 & 4) != 4) {
            this.f32208s = (byte) 0;
            return false;
        }
        if ((i10 & 8) == 8 && !this.f32196g.a()) {
            this.f32208s = (byte) 0;
            return false;
        }
        for (int i11 = 0; i11 < this.f32198i.size(); i11++) {
            if (!this.f32198i.get(i11).a()) {
                this.f32208s = (byte) 0;
                return false;
            }
        }
        if (r() && !this.f32199j.a()) {
            this.f32208s = (byte) 0;
            return false;
        }
        for (int i12 = 0; i12 < this.f32201l.size(); i12++) {
            if (!this.f32201l.get(i12).a()) {
                this.f32208s = (byte) 0;
                return false;
            }
        }
        if ((this.f32192c & 128) == 128 && !this.f32204o.a()) {
            this.f32208s = (byte) 0;
            return false;
        }
        if (j()) {
            this.f32208s = (byte) 1;
            return true;
        }
        this.f32208s = (byte) 0;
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
        int i10 = this.f32209t;
        if (i10 != -1) {
            return i10;
        }
        int iB = (this.f32192c & 2) == 2 ? e.b(1, this.f32194e) : 0;
        if ((this.f32192c & 4) == 4) {
            iB += e.b(2, this.f32195f);
        }
        if ((this.f32192c & 8) == 8) {
            iB += e.d(3, this.f32196g);
        }
        for (int i11 = 0; i11 < this.f32198i.size(); i11++) {
            iB += e.d(4, this.f32198i.get(i11));
        }
        if ((this.f32192c & 32) == 32) {
            iB += e.d(5, this.f32199j);
        }
        if ((this.f32192c & 128) == 128) {
            iB += e.d(6, this.f32204o);
        }
        if ((this.f32192c & 256) == 256) {
            iB += e.b(7, this.f32205p);
        }
        if ((this.f32192c & 512) == 512) {
            iB += e.b(8, this.f32206q);
        }
        if ((this.f32192c & 16) == 16) {
            iB += e.b(9, this.f32197h);
        }
        if ((this.f32192c & 64) == 64) {
            iB += e.b(10, this.f32200k);
        }
        if ((this.f32192c & 1) == 1) {
            iB += e.b(11, this.f32193d);
        }
        for (int i12 = 0; i12 < this.f32201l.size(); i12++) {
            iB += e.d(12, this.f32201l.get(i12));
        }
        int iC = 0;
        for (int i13 = 0; i13 < this.f32202m.size(); i13++) {
            iC += e.c(this.f32202m.get(i13).intValue());
        }
        int iC2 = iB + iC;
        if (!this.f32202m.isEmpty()) {
            iC2 = iC2 + 1 + e.c(iC);
        }
        this.f32203n = iC;
        int iC3 = 0;
        for (int i14 = 0; i14 < this.f32207r.size(); i14++) {
            iC3 += e.c(this.f32207r.get(i14).intValue());
        }
        int size = this.f32191b.size() + k() + (this.f32207r.size() * 2) + iC2 + iC3;
        this.f32209t = size;
        return size;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.p
    public final p.a f() {
        return b.o();
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.q
    public final p g() {
        return f32189u;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.p
    public final void h(e eVar) {
        d();
        h.d<MessageType>.a aVarO = o();
        if ((this.f32192c & 2) == 2) {
            eVar.m(1, this.f32194e);
        }
        if ((this.f32192c & 4) == 4) {
            eVar.m(2, this.f32195f);
        }
        if ((this.f32192c & 8) == 8) {
            eVar.o(3, this.f32196g);
        }
        for (int i10 = 0; i10 < this.f32198i.size(); i10++) {
            eVar.o(4, this.f32198i.get(i10));
        }
        if ((this.f32192c & 32) == 32) {
            eVar.o(5, this.f32199j);
        }
        if ((this.f32192c & 128) == 128) {
            eVar.o(6, this.f32204o);
        }
        if ((this.f32192c & 256) == 256) {
            eVar.m(7, this.f32205p);
        }
        if ((this.f32192c & 512) == 512) {
            eVar.m(8, this.f32206q);
        }
        if ((this.f32192c & 16) == 16) {
            eVar.m(9, this.f32197h);
        }
        if ((this.f32192c & 64) == 64) {
            eVar.m(10, this.f32200k);
        }
        if ((this.f32192c & 1) == 1) {
            eVar.m(11, this.f32193d);
        }
        for (int i11 = 0; i11 < this.f32201l.size(); i11++) {
            eVar.o(12, this.f32201l.get(i11));
        }
        if (this.f32202m.size() > 0) {
            eVar.v(106);
            eVar.v(this.f32203n);
        }
        for (int i12 = 0; i12 < this.f32202m.size(); i12++) {
            eVar.n(this.f32202m.get(i12).intValue());
        }
        for (int i13 = 0; i13 < this.f32207r.size(); i13++) {
            eVar.m(31, this.f32207r.get(i13).intValue());
        }
        aVarO.a(19000, eVar);
        eVar.r(this.f32191b);
    }

    public final boolean r() {
        return (this.f32192c & 32) == 32;
    }

    public final void s() {
        this.f32193d = 518;
        this.f32194e = 2054;
        this.f32195f = 0;
        ProtoBuf$Type protoBuf$Type = ProtoBuf$Type.f32004t;
        this.f32196g = protoBuf$Type;
        this.f32197h = 0;
        this.f32198i = Collections.emptyList();
        this.f32199j = protoBuf$Type;
        this.f32200k = 0;
        this.f32201l = Collections.emptyList();
        this.f32202m = Collections.emptyList();
        this.f32204o = k.f32354l;
        this.f32205p = 0;
        this.f32206q = 0;
        this.f32207r = Collections.emptyList();
    }
}
