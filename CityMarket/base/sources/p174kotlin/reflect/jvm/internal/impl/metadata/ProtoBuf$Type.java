package p174kotlin.reflect.jvm.internal.impl.metadata;

import com.google.mlkit.common.MlKitException;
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
import p174kotlin.reflect.jvm.internal.impl.protobuf.i;
import p174kotlin.reflect.jvm.internal.impl.protobuf.j;
import p174kotlin.reflect.jvm.internal.impl.protobuf.p;
import p174kotlin.reflect.jvm.internal.impl.protobuf.q;
import p174kotlin.reflect.jvm.internal.impl.protobuf.v;

/* JADX INFO: loaded from: classes3.dex */
public final class ProtoBuf$Type extends h.d<ProtoBuf$Type> {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final ProtoBuf$Type f32004t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final a f32005u = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f32006b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f32007c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List<Argument> f32008d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f32009e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f32010f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ProtoBuf$Type f32011g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f32012h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f32013i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f32014j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f32015k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f32016l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ProtoBuf$Type f32017m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f32018n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ProtoBuf$Type f32019o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f32020p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f32021q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public byte f32022r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f32023s;

    public static final class Argument extends h implements q {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final Argument f32024h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final a f32025i = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c f32026a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f32027b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Projection f32028c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public ProtoBuf$Type f32029d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f32030e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public byte f32031f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f32032g;

        public enum Projection implements i.a {
            IN(0, 0),
            OUT(1, 1),
            INV(2, 2),
            STAR(3, 3);

            private static i.b<Projection> internalValueMap = new a();
            private final int value;

            public static class a implements i.b<Projection> {
                @Override // kotlin.reflect.jvm.internal.impl.protobuf.i.b
                public final i.a a(int i10) {
                    return Projection.valueOf(i10);
                }
            }

            Projection(int i10, int i11) {
                this.value = i11;
            }

            public static Projection valueOf(int i10) {
                if (i10 == 0) {
                    return IN;
                }
                if (i10 == 1) {
                    return OUT;
                }
                if (i10 == 2) {
                    return INV;
                }
                if (i10 != 3) {
                    return null;
                }
                return STAR;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.i.a
            public final int getNumber() {
                return this.value;
            }
        }

        public static class a extends p174kotlin.reflect.jvm.internal.impl.protobuf.b<Argument> {
            @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.r
            public final Object a(d dVar, f fVar) {
                return new Argument(dVar, fVar);
            }
        }

        public static final class b extends h.b<Argument, b> implements q {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f32033b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public Projection f32034c = Projection.INV;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public ProtoBuf$Type f32035d = ProtoBuf$Type.f32004t;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public int f32036e;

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
                Argument argumentN = n();
                if (argumentN.a()) {
                    return argumentN;
                }
                throw new v(argumentN);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.b, p174kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0404a
            /* JADX INFO: renamed from: clone */
            public final Object i() {
                b bVar = new b();
                bVar.o(n());
                return bVar;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.b, p174kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0404a
            public final p174kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0404a i() {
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
                o((Argument) hVar);
                return this;
            }

            public final Argument n() {
                Argument argument = new Argument(this);
                int i10 = this.f32033b;
                int i11 = (i10 & 1) != 1 ? 0 : 1;
                argument.f32028c = this.f32034c;
                if ((i10 & 2) == 2) {
                    i11 |= 2;
                }
                argument.f32029d = this.f32035d;
                if ((i10 & 4) == 4) {
                    i11 |= 4;
                }
                argument.f32030e = this.f32036e;
                argument.f32027b = i11;
                return argument;
            }

            public final void o(Argument argument) {
                ProtoBuf$Type protoBuf$Type;
                if (argument == Argument.f32024h) {
                    return;
                }
                if ((argument.f32027b & 1) == 1) {
                    Projection projection = argument.f32028c;
                    projection.getClass();
                    this.f32033b = 1 | this.f32033b;
                    this.f32034c = projection;
                }
                if ((argument.f32027b & 2) == 2) {
                    ProtoBuf$Type protoBuf$Type2 = argument.f32029d;
                    if ((this.f32033b & 2) != 2 || (protoBuf$Type = this.f32035d) == ProtoBuf$Type.f32004t) {
                        this.f32035d = protoBuf$Type2;
                    } else {
                        b bVarT = ProtoBuf$Type.t(protoBuf$Type);
                        bVarT.q(protoBuf$Type2);
                        this.f32035d = bVarT.p();
                    }
                    this.f32033b |= 2;
                }
                if ((argument.f32027b & 4) == 4) {
                    int i10 = argument.f32030e;
                    this.f32033b = 4 | this.f32033b;
                    this.f32036e = i10;
                }
                this.f32467a = this.f32467a.c(argument.f32026a);
            }

            /* JADX WARN: Code duplicated, block: B:14:0x0019  */
            public final void p(d dVar, f fVar) throws Throwable {
                Argument argument = null;
                try {
                    try {
                        o((Argument) Argument.f32025i.a(dVar, fVar));
                    } catch (j e10) {
                        Argument argument2 = (Argument) e10.f32485a;
                        try {
                            throw e10;
                        } catch (Throwable th) {
                            th = th;
                            argument = argument2;
                            if (argument != null) {
                                o(argument);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (argument != null) {
                        o(argument);
                    }
                    throw th;
                }
            }
        }

        static {
            Argument argument = new Argument(true);
            f32024h = argument;
            argument.f32028c = Projection.INV;
            argument.f32029d = ProtoBuf$Type.f32004t;
            argument.f32030e = 0;
        }

        private Argument(d dVar, f fVar) {
            b bVarT;
            this.f32031f = (byte) -1;
            this.f32032g = -1;
            this.f32028c = Projection.INV;
            this.f32029d = ProtoBuf$Type.f32004t;
            boolean z10 = false;
            this.f32030e = 0;
            c.b bVarP = c.p();
            e eVarJ = e.j(bVarP, 1);
            while (!z10) {
                try {
                    try {
                        int iO = dVar.o();
                        if (iO != 0) {
                            if (iO == 8) {
                                int iL = dVar.l();
                                Projection projectionValueOf = Projection.valueOf(iL);
                                if (projectionValueOf == null) {
                                    eVarJ.v(iO);
                                    eVarJ.v(iL);
                                } else {
                                    this.f32027b |= 1;
                                    this.f32028c = projectionValueOf;
                                }
                            } else if (iO == 18) {
                                if ((this.f32027b & 2) == 2) {
                                    ProtoBuf$Type protoBuf$Type = this.f32029d;
                                    protoBuf$Type.getClass();
                                    bVarT = ProtoBuf$Type.t(protoBuf$Type);
                                } else {
                                    bVarT = null;
                                }
                                ProtoBuf$Type protoBuf$Type2 = (ProtoBuf$Type) dVar.h(ProtoBuf$Type.f32005u, fVar);
                                this.f32029d = protoBuf$Type2;
                                if (bVarT != null) {
                                    bVarT.q(protoBuf$Type2);
                                    this.f32029d = bVarT.p();
                                }
                                this.f32027b |= 2;
                            } else if (iO == 24) {
                                this.f32027b |= 4;
                                this.f32030e = dVar.l();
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
                    try {
                        eVarJ.i();
                    } catch (IOException unused) {
                    } finally {
                        this.f32026a = bVarP.c();
                    }
                    throw th;
                }
            }
            try {
                eVarJ.i();
            } catch (IOException unused2) {
            } finally {
                this.f32026a = bVarP.c();
            }
        }

        private Argument(h.b bVar) {
            super(bVar);
            this.f32031f = (byte) -1;
            this.f32032g = -1;
            this.f32026a = bVar.f32467a;
        }

        private Argument(boolean z10) {
            this.f32031f = (byte) -1;
            this.f32032g = -1;
            this.f32026a = c.f32436a;
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.q
        public final boolean a() {
            byte b10 = this.f32031f;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            if ((this.f32027b & 2) != 2 || this.f32029d.a()) {
                this.f32031f = (byte) 1;
                return true;
            }
            this.f32031f = (byte) 0;
            return false;
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.p
        public final p.a c() {
            b bVarM = b.m();
            bVarM.o(this);
            return bVarM;
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.p
        public final int d() {
            int i10 = this.f32032g;
            if (i10 != -1) {
                return i10;
            }
            int iA = (this.f32027b & 1) == 1 ? e.a(1, this.f32028c.getNumber()) : 0;
            if ((this.f32027b & 2) == 2) {
                iA += e.d(2, this.f32029d);
            }
            if ((this.f32027b & 4) == 4) {
                iA += e.b(3, this.f32030e);
            }
            int size = this.f32026a.size() + iA;
            this.f32032g = size;
            return size;
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.p
        public final p.a f() {
            return b.m();
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.p
        public final void h(e eVar) {
            d();
            if ((this.f32027b & 1) == 1) {
                eVar.l(1, this.f32028c.getNumber());
            }
            if ((this.f32027b & 2) == 2) {
                eVar.o(2, this.f32029d);
            }
            if ((this.f32027b & 4) == 4) {
                eVar.m(3, this.f32030e);
            }
            eVar.r(this.f32026a);
        }
    }

    public static class a extends p174kotlin.reflect.jvm.internal.impl.protobuf.b<ProtoBuf$Type> {
        @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.r
        public final Object a(d dVar, f fVar) {
            return new ProtoBuf$Type(dVar, fVar);
        }
    }

    public static final class b extends h.c<ProtoBuf$Type, b> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f32037d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public List<Argument> f32038e = Collections.emptyList();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f32039f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f32040g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public ProtoBuf$Type f32041h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f32042i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f32043j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f32044k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f32045l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f32046m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public ProtoBuf$Type f32047n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f32048o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public ProtoBuf$Type f32049p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f32050q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f32051r;

        private b() {
            ProtoBuf$Type protoBuf$Type = ProtoBuf$Type.f32004t;
            this.f32041h = protoBuf$Type;
            this.f32047n = protoBuf$Type;
            this.f32049p = protoBuf$Type;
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
            ProtoBuf$Type protoBuf$TypeP = p();
            if (protoBuf$TypeP.a()) {
                return protoBuf$TypeP;
            }
            throw new v(protoBuf$TypeP);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.c, kotlin.reflect.jvm.internal.impl.protobuf.h.b, p174kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0404a
        /* JADX INFO: renamed from: clone */
        public final Object i() {
            b bVar = new b();
            bVar.q(p());
            return bVar;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.c, kotlin.reflect.jvm.internal.impl.protobuf.h.b, p174kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0404a
        public final p174kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0404a i() {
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
            q((ProtoBuf$Type) hVar);
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.c
        /* JADX INFO: renamed from: m */
        public final h.c i() {
            b bVar = new b();
            bVar.q(p());
            return bVar;
        }

        public final ProtoBuf$Type p() {
            ProtoBuf$Type protoBuf$Type = new ProtoBuf$Type(this);
            int i10 = this.f32037d;
            if ((i10 & 1) == 1) {
                this.f32038e = Collections.unmodifiableList(this.f32038e);
                this.f32037d &= -2;
            }
            protoBuf$Type.f32008d = this.f32038e;
            int i11 = (i10 & 2) != 2 ? 0 : 1;
            protoBuf$Type.f32009e = this.f32039f;
            if ((i10 & 4) == 4) {
                i11 |= 2;
            }
            protoBuf$Type.f32010f = this.f32040g;
            if ((i10 & 8) == 8) {
                i11 |= 4;
            }
            protoBuf$Type.f32011g = this.f32041h;
            if ((i10 & 16) == 16) {
                i11 |= 8;
            }
            protoBuf$Type.f32012h = this.f32042i;
            if ((i10 & 32) == 32) {
                i11 |= 16;
            }
            protoBuf$Type.f32013i = this.f32043j;
            if ((i10 & 64) == 64) {
                i11 |= 32;
            }
            protoBuf$Type.f32014j = this.f32044k;
            if ((i10 & 128) == 128) {
                i11 |= 64;
            }
            protoBuf$Type.f32015k = this.f32045l;
            if ((i10 & 256) == 256) {
                i11 |= 128;
            }
            protoBuf$Type.f32016l = this.f32046m;
            if ((i10 & 512) == 512) {
                i11 |= 256;
            }
            protoBuf$Type.f32017m = this.f32047n;
            if ((i10 & 1024) == 1024) {
                i11 |= 512;
            }
            protoBuf$Type.f32018n = this.f32048o;
            if ((i10 & 2048) == 2048) {
                i11 |= 1024;
            }
            protoBuf$Type.f32019o = this.f32049p;
            if ((i10 & 4096) == 4096) {
                i11 |= 2048;
            }
            protoBuf$Type.f32020p = this.f32050q;
            if ((i10 & Segment.SIZE) == 8192) {
                i11 |= 4096;
            }
            protoBuf$Type.f32021q = this.f32051r;
            protoBuf$Type.f32007c = i11;
            return protoBuf$Type;
        }

        public final b q(ProtoBuf$Type protoBuf$Type) {
            ProtoBuf$Type protoBuf$Type2;
            ProtoBuf$Type protoBuf$Type3;
            ProtoBuf$Type protoBuf$Type4;
            ProtoBuf$Type protoBuf$Type5 = ProtoBuf$Type.f32004t;
            if (protoBuf$Type == protoBuf$Type5) {
                return this;
            }
            if (!protoBuf$Type.f32008d.isEmpty()) {
                if (this.f32038e.isEmpty()) {
                    this.f32038e = protoBuf$Type.f32008d;
                    this.f32037d &= -2;
                } else {
                    if ((this.f32037d & 1) != 1) {
                        this.f32038e = new ArrayList(this.f32038e);
                        this.f32037d |= 1;
                    }
                    this.f32038e.addAll(protoBuf$Type.f32008d);
                }
            }
            int i10 = protoBuf$Type.f32007c;
            if ((i10 & 1) == 1) {
                boolean z10 = protoBuf$Type.f32009e;
                this.f32037d |= 2;
                this.f32039f = z10;
            }
            if ((i10 & 2) == 2) {
                int i11 = protoBuf$Type.f32010f;
                this.f32037d |= 4;
                this.f32040g = i11;
            }
            if ((i10 & 4) == 4) {
                ProtoBuf$Type protoBuf$Type6 = protoBuf$Type.f32011g;
                if ((this.f32037d & 8) != 8 || (protoBuf$Type4 = this.f32041h) == protoBuf$Type5) {
                    this.f32041h = protoBuf$Type6;
                } else {
                    b bVarT = ProtoBuf$Type.t(protoBuf$Type4);
                    bVarT.q(protoBuf$Type6);
                    this.f32041h = bVarT.p();
                }
                this.f32037d |= 8;
            }
            if ((protoBuf$Type.f32007c & 8) == 8) {
                int i12 = protoBuf$Type.f32012h;
                this.f32037d |= 16;
                this.f32042i = i12;
            }
            if (protoBuf$Type.r()) {
                int i13 = protoBuf$Type.f32013i;
                this.f32037d |= 32;
                this.f32043j = i13;
            }
            int i14 = protoBuf$Type.f32007c;
            if ((i14 & 32) == 32) {
                int i15 = protoBuf$Type.f32014j;
                this.f32037d |= 64;
                this.f32044k = i15;
            }
            if ((i14 & 64) == 64) {
                int i16 = protoBuf$Type.f32015k;
                this.f32037d |= 128;
                this.f32045l = i16;
            }
            if ((i14 & 128) == 128) {
                int i17 = protoBuf$Type.f32016l;
                this.f32037d |= 256;
                this.f32046m = i17;
            }
            if ((i14 & 256) == 256) {
                ProtoBuf$Type protoBuf$Type7 = protoBuf$Type.f32017m;
                if ((this.f32037d & 512) != 512 || (protoBuf$Type3 = this.f32047n) == protoBuf$Type5) {
                    this.f32047n = protoBuf$Type7;
                } else {
                    b bVarT2 = ProtoBuf$Type.t(protoBuf$Type3);
                    bVarT2.q(protoBuf$Type7);
                    this.f32047n = bVarT2.p();
                }
                this.f32037d |= 512;
            }
            int i18 = protoBuf$Type.f32007c;
            if ((i18 & 512) == 512) {
                int i19 = protoBuf$Type.f32018n;
                this.f32037d |= 1024;
                this.f32048o = i19;
            }
            if ((i18 & 1024) == 1024) {
                ProtoBuf$Type protoBuf$Type8 = protoBuf$Type.f32019o;
                if ((this.f32037d & 2048) != 2048 || (protoBuf$Type2 = this.f32049p) == protoBuf$Type5) {
                    this.f32049p = protoBuf$Type8;
                } else {
                    b bVarT3 = ProtoBuf$Type.t(protoBuf$Type2);
                    bVarT3.q(protoBuf$Type8);
                    this.f32049p = bVarT3.p();
                }
                this.f32037d |= 2048;
            }
            int i20 = protoBuf$Type.f32007c;
            if ((i20 & 2048) == 2048) {
                int i21 = protoBuf$Type.f32020p;
                this.f32037d |= 4096;
                this.f32050q = i21;
            }
            if ((i20 & 4096) == 4096) {
                int i22 = protoBuf$Type.f32021q;
                this.f32037d |= Segment.SIZE;
                this.f32051r = i22;
            }
            n(protoBuf$Type);
            this.f32467a = this.f32467a.c(protoBuf$Type.f32006b);
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0019  */
        public final void r(d dVar, f fVar) throws Throwable {
            ProtoBuf$Type protoBuf$Type = null;
            try {
                try {
                    q((ProtoBuf$Type) ProtoBuf$Type.f32005u.a(dVar, fVar));
                } catch (j e10) {
                    ProtoBuf$Type protoBuf$Type2 = (ProtoBuf$Type) e10.f32485a;
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        protoBuf$Type = protoBuf$Type2;
                        if (protoBuf$Type != null) {
                            q(protoBuf$Type);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (protoBuf$Type != null) {
                    q(protoBuf$Type);
                }
                throw th;
            }
        }
    }

    static {
        ProtoBuf$Type protoBuf$Type = new ProtoBuf$Type(true);
        f32004t = protoBuf$Type;
        protoBuf$Type.s();
    }

    private ProtoBuf$Type(d dVar, f fVar) {
        this.f32022r = (byte) -1;
        this.f32023s = -1;
        s();
        c.b bVarP = c.p();
        e eVarJ = e.j(bVarP, 1);
        boolean z10 = false;
        boolean z11 = false;
        while (!z10) {
            try {
                try {
                    int iO = dVar.o();
                    a aVar = f32005u;
                    b bVarT = null;
                    switch (iO) {
                        case 0:
                            break;
                        case 8:
                            this.f32007c |= 4096;
                            this.f32021q = dVar.l();
                            continue;
                        case 18:
                            if (!z11) {
                                this.f32008d = new ArrayList();
                                z11 = true;
                            }
                            this.f32008d.add((Argument) dVar.h(Argument.f32025i, fVar));
                            continue;
                        case 24:
                            this.f32007c |= 1;
                            this.f32009e = dVar.m() != 0;
                            continue;
                        case 32:
                            this.f32007c |= 2;
                            this.f32010f = dVar.l();
                            continue;
                        case 42:
                            if ((this.f32007c & 4) == 4) {
                                ProtoBuf$Type protoBuf$Type = this.f32011g;
                                protoBuf$Type.getClass();
                                bVarT = t(protoBuf$Type);
                            }
                            ProtoBuf$Type protoBuf$Type2 = (ProtoBuf$Type) dVar.h(aVar, fVar);
                            this.f32011g = protoBuf$Type2;
                            if (bVarT != null) {
                                bVarT.q(protoBuf$Type2);
                                this.f32011g = bVarT.p();
                            }
                            this.f32007c |= 4;
                            continue;
                        case 48:
                            this.f32007c |= 16;
                            this.f32013i = dVar.l();
                            continue;
                        case 56:
                            this.f32007c |= 32;
                            this.f32014j = dVar.l();
                            continue;
                        case 64:
                            this.f32007c |= 8;
                            this.f32012h = dVar.l();
                            continue;
                        case 72:
                            this.f32007c |= 64;
                            this.f32015k = dVar.l();
                            continue;
                        case 82:
                            if ((this.f32007c & 256) == 256) {
                                ProtoBuf$Type protoBuf$Type3 = this.f32017m;
                                protoBuf$Type3.getClass();
                                bVarT = t(protoBuf$Type3);
                            }
                            ProtoBuf$Type protoBuf$Type4 = (ProtoBuf$Type) dVar.h(aVar, fVar);
                            this.f32017m = protoBuf$Type4;
                            if (bVarT != null) {
                                bVarT.q(protoBuf$Type4);
                                this.f32017m = bVarT.p();
                            }
                            this.f32007c |= 256;
                            continue;
                        case 88:
                            this.f32007c |= 512;
                            this.f32018n = dVar.l();
                            continue;
                        case 96:
                            this.f32007c |= 128;
                            this.f32016l = dVar.l();
                            continue;
                        case 106:
                            if ((this.f32007c & 1024) == 1024) {
                                ProtoBuf$Type protoBuf$Type5 = this.f32019o;
                                protoBuf$Type5.getClass();
                                bVarT = t(protoBuf$Type5);
                            }
                            ProtoBuf$Type protoBuf$Type6 = (ProtoBuf$Type) dVar.h(aVar, fVar);
                            this.f32019o = protoBuf$Type6;
                            if (bVarT != null) {
                                bVarT.q(protoBuf$Type6);
                                this.f32019o = bVarT.p();
                            }
                            this.f32007c |= 1024;
                            continue;
                        case 112:
                            this.f32007c |= 2048;
                            this.f32020p = dVar.l();
                            continue;
                        default:
                            if (!p(dVar, eVarJ, fVar, iO)) {
                                break;
                            }
                            break;
                    }
                    z10 = true;
                } catch (Throwable th) {
                    if (z11) {
                        this.f32008d = Collections.unmodifiableList(this.f32008d);
                    }
                    try {
                        eVarJ.i();
                    } catch (IOException unused) {
                    } finally {
                        this.f32006b = bVarP.c();
                    }
                    n();
                    throw th;
                }
            } catch (j e10) {
                e10.f32485a = this;
                throw e10;
            } catch (IOException e11) {
                j jVar = new j(e11.getMessage());
                jVar.f32485a = this;
                throw jVar;
            }
        }
        if (z11) {
            this.f32008d = Collections.unmodifiableList(this.f32008d);
        }
        try {
            eVarJ.i();
        } catch (IOException unused2) {
        } finally {
            this.f32006b = bVarP.c();
        }
        n();
    }

    private ProtoBuf$Type(h.c<ProtoBuf$Type, ?> cVar) {
        super(cVar);
        this.f32022r = (byte) -1;
        this.f32023s = -1;
        this.f32006b = cVar.f32467a;
    }

    private ProtoBuf$Type(boolean z10) {
        this.f32022r = (byte) -1;
        this.f32023s = -1;
        this.f32006b = c.f32436a;
    }

    public static b t(ProtoBuf$Type protoBuf$Type) {
        b bVarO = b.o();
        bVarO.q(protoBuf$Type);
        return bVarO;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.q
    public final boolean a() {
        byte b10 = this.f32022r;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        for (int i10 = 0; i10 < this.f32008d.size(); i10++) {
            if (!this.f32008d.get(i10).a()) {
                this.f32022r = (byte) 0;
                return false;
            }
        }
        if ((this.f32007c & 4) == 4 && !this.f32011g.a()) {
            this.f32022r = (byte) 0;
            return false;
        }
        if ((this.f32007c & 256) == 256 && !this.f32017m.a()) {
            this.f32022r = (byte) 0;
            return false;
        }
        if ((this.f32007c & 1024) == 1024 && !this.f32019o.a()) {
            this.f32022r = (byte) 0;
            return false;
        }
        if (j()) {
            this.f32022r = (byte) 1;
            return true;
        }
        this.f32022r = (byte) 0;
        return false;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.p
    public final int d() {
        int i10 = this.f32023s;
        if (i10 != -1) {
            return i10;
        }
        int iB = (this.f32007c & 4096) == 4096 ? e.b(1, this.f32021q) : 0;
        for (int i11 = 0; i11 < this.f32008d.size(); i11++) {
            iB += e.d(2, this.f32008d.get(i11));
        }
        if ((this.f32007c & 1) == 1) {
            iB += e.h(3) + 1;
        }
        if ((this.f32007c & 2) == 2) {
            iB += e.b(4, this.f32010f);
        }
        if ((this.f32007c & 4) == 4) {
            iB += e.d(5, this.f32011g);
        }
        if ((this.f32007c & 16) == 16) {
            iB += e.b(6, this.f32013i);
        }
        if ((this.f32007c & 32) == 32) {
            iB += e.b(7, this.f32014j);
        }
        if ((this.f32007c & 8) == 8) {
            iB += e.b(8, this.f32012h);
        }
        if ((this.f32007c & 64) == 64) {
            iB += e.b(9, this.f32015k);
        }
        if ((this.f32007c & 256) == 256) {
            iB += e.d(10, this.f32017m);
        }
        if ((this.f32007c & 512) == 512) {
            iB += e.b(11, this.f32018n);
        }
        if ((this.f32007c & 128) == 128) {
            iB += e.b(12, this.f32016l);
        }
        if ((this.f32007c & 1024) == 1024) {
            iB += e.d(13, this.f32019o);
        }
        if ((this.f32007c & 2048) == 2048) {
            iB += e.b(14, this.f32020p);
        }
        int size = this.f32006b.size() + k() + iB;
        this.f32023s = size;
        return size;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.p
    public final p.a f() {
        return b.o();
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.q
    public final p g() {
        return f32004t;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.p
    public final void h(e eVar) throws IOException {
        d();
        h.d<MessageType>.a aVarO = o();
        if ((this.f32007c & 4096) == 4096) {
            eVar.m(1, this.f32021q);
        }
        for (int i10 = 0; i10 < this.f32008d.size(); i10++) {
            eVar.o(2, this.f32008d.get(i10));
        }
        if ((this.f32007c & 1) == 1) {
            boolean z10 = this.f32009e;
            eVar.x(3, 0);
            eVar.q(z10 ? 1 : 0);
        }
        if ((this.f32007c & 2) == 2) {
            eVar.m(4, this.f32010f);
        }
        if ((this.f32007c & 4) == 4) {
            eVar.o(5, this.f32011g);
        }
        if ((this.f32007c & 16) == 16) {
            eVar.m(6, this.f32013i);
        }
        if ((this.f32007c & 32) == 32) {
            eVar.m(7, this.f32014j);
        }
        if ((this.f32007c & 8) == 8) {
            eVar.m(8, this.f32012h);
        }
        if ((this.f32007c & 64) == 64) {
            eVar.m(9, this.f32015k);
        }
        if ((this.f32007c & 256) == 256) {
            eVar.o(10, this.f32017m);
        }
        if ((this.f32007c & 512) == 512) {
            eVar.m(11, this.f32018n);
        }
        if ((this.f32007c & 128) == 128) {
            eVar.m(12, this.f32016l);
        }
        if ((this.f32007c & 1024) == 1024) {
            eVar.o(13, this.f32019o);
        }
        if ((this.f32007c & 2048) == 2048) {
            eVar.m(14, this.f32020p);
        }
        aVarO.a(MlKitException.CODE_SCANNER_UNAVAILABLE, eVar);
        eVar.r(this.f32006b);
    }

    public final boolean r() {
        return (this.f32007c & 16) == 16;
    }

    public final void s() {
        this.f32008d = Collections.emptyList();
        this.f32009e = false;
        this.f32010f = 0;
        ProtoBuf$Type protoBuf$Type = f32004t;
        this.f32011g = protoBuf$Type;
        this.f32012h = 0;
        this.f32013i = 0;
        this.f32014j = 0;
        this.f32015k = 0;
        this.f32016l = 0;
        this.f32017m = protoBuf$Type;
        this.f32018n = 0;
        this.f32019o = protoBuf$Type;
        this.f32020p = 0;
        this.f32021q = 0;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.p
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public final b c() {
        return t(this);
    }
}
