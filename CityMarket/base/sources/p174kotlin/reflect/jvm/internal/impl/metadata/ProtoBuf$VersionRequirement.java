package p174kotlin.reflect.jvm.internal.impl.metadata;

import java.io.IOException;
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
public final class ProtoBuf$VersionRequirement extends h implements q {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final ProtoBuf$VersionRequirement f32072k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final a f32073l = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f32074a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f32075b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f32076c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f32077d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Level f32078e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f32079f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f32080g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public VersionKind f32081h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public byte f32082i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f32083j;

    public enum Level implements i.a {
        WARNING(0, 0),
        ERROR(1, 1),
        HIDDEN(2, 2);

        private static i.b<Level> internalValueMap = new a();
        private final int value;

        public static class a implements i.b<Level> {
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.i.b
            public final i.a a(int i10) {
                return Level.valueOf(i10);
            }
        }

        Level(int i10, int i11) {
            this.value = i11;
        }

        public static Level valueOf(int i10) {
            if (i10 == 0) {
                return WARNING;
            }
            if (i10 == 1) {
                return ERROR;
            }
            if (i10 != 2) {
                return null;
            }
            return HIDDEN;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.i.a
        public final int getNumber() {
            return this.value;
        }
    }

    public enum VersionKind implements i.a {
        LANGUAGE_VERSION(0, 0),
        COMPILER_VERSION(1, 1),
        API_VERSION(2, 2);

        private static i.b<VersionKind> internalValueMap = new a();
        private final int value;

        public static class a implements i.b<VersionKind> {
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.i.b
            public final i.a a(int i10) {
                return VersionKind.valueOf(i10);
            }
        }

        VersionKind(int i10, int i11) {
            this.value = i11;
        }

        public static VersionKind valueOf(int i10) {
            if (i10 == 0) {
                return LANGUAGE_VERSION;
            }
            if (i10 == 1) {
                return COMPILER_VERSION;
            }
            if (i10 != 2) {
                return null;
            }
            return API_VERSION;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.i.a
        public final int getNumber() {
            return this.value;
        }
    }

    public static class a extends p174kotlin.reflect.jvm.internal.impl.protobuf.b<ProtoBuf$VersionRequirement> {
        @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.r
        public final Object a(d dVar, f fVar) {
            return new ProtoBuf$VersionRequirement(dVar, fVar);
        }
    }

    public static final class b extends h.b<ProtoBuf$VersionRequirement, b> implements q {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f32084b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f32085c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f32086d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f32088f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f32089g;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Level f32087e = Level.ERROR;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public VersionKind f32090h = VersionKind.LANGUAGE_VERSION;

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
            ProtoBuf$VersionRequirement protoBuf$VersionRequirementN = n();
            if (protoBuf$VersionRequirementN.a()) {
                return protoBuf$VersionRequirementN;
            }
            throw new v(protoBuf$VersionRequirementN);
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
            o((ProtoBuf$VersionRequirement) hVar);
            return this;
        }

        public final ProtoBuf$VersionRequirement n() {
            ProtoBuf$VersionRequirement protoBuf$VersionRequirement = new ProtoBuf$VersionRequirement(this);
            int i10 = this.f32084b;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            protoBuf$VersionRequirement.f32076c = this.f32085c;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            protoBuf$VersionRequirement.f32077d = this.f32086d;
            if ((i10 & 4) == 4) {
                i11 |= 4;
            }
            protoBuf$VersionRequirement.f32078e = this.f32087e;
            if ((i10 & 8) == 8) {
                i11 |= 8;
            }
            protoBuf$VersionRequirement.f32079f = this.f32088f;
            if ((i10 & 16) == 16) {
                i11 |= 16;
            }
            protoBuf$VersionRequirement.f32080g = this.f32089g;
            if ((i10 & 32) == 32) {
                i11 |= 32;
            }
            protoBuf$VersionRequirement.f32081h = this.f32090h;
            protoBuf$VersionRequirement.f32075b = i11;
            return protoBuf$VersionRequirement;
        }

        public final void o(ProtoBuf$VersionRequirement protoBuf$VersionRequirement) {
            if (protoBuf$VersionRequirement == ProtoBuf$VersionRequirement.f32072k) {
                return;
            }
            int i10 = protoBuf$VersionRequirement.f32075b;
            if ((i10 & 1) == 1) {
                int i11 = protoBuf$VersionRequirement.f32076c;
                this.f32084b = 1 | this.f32084b;
                this.f32085c = i11;
            }
            if ((i10 & 2) == 2) {
                int i12 = protoBuf$VersionRequirement.f32077d;
                this.f32084b = 2 | this.f32084b;
                this.f32086d = i12;
            }
            if ((i10 & 4) == 4) {
                Level level = protoBuf$VersionRequirement.f32078e;
                level.getClass();
                this.f32084b = 4 | this.f32084b;
                this.f32087e = level;
            }
            int i13 = protoBuf$VersionRequirement.f32075b;
            if ((i13 & 8) == 8) {
                int i14 = protoBuf$VersionRequirement.f32079f;
                this.f32084b = 8 | this.f32084b;
                this.f32088f = i14;
            }
            if ((i13 & 16) == 16) {
                int i15 = protoBuf$VersionRequirement.f32080g;
                this.f32084b = 16 | this.f32084b;
                this.f32089g = i15;
            }
            if ((i13 & 32) == 32) {
                VersionKind versionKind = protoBuf$VersionRequirement.f32081h;
                versionKind.getClass();
                this.f32084b = 32 | this.f32084b;
                this.f32090h = versionKind;
            }
            this.f32467a = this.f32467a.c(protoBuf$VersionRequirement.f32074a);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0019  */
        public final void p(d dVar, f fVar) throws Throwable {
            ProtoBuf$VersionRequirement protoBuf$VersionRequirement = null;
            try {
                try {
                    o((ProtoBuf$VersionRequirement) ProtoBuf$VersionRequirement.f32073l.a(dVar, fVar));
                } catch (j e10) {
                    ProtoBuf$VersionRequirement protoBuf$VersionRequirement2 = (ProtoBuf$VersionRequirement) e10.f32485a;
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        protoBuf$VersionRequirement = protoBuf$VersionRequirement2;
                        if (protoBuf$VersionRequirement != null) {
                            o(protoBuf$VersionRequirement);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (protoBuf$VersionRequirement != null) {
                    o(protoBuf$VersionRequirement);
                }
                throw th;
            }
        }
    }

    static {
        ProtoBuf$VersionRequirement protoBuf$VersionRequirement = new ProtoBuf$VersionRequirement(true);
        f32072k = protoBuf$VersionRequirement;
        protoBuf$VersionRequirement.f32076c = 0;
        protoBuf$VersionRequirement.f32077d = 0;
        protoBuf$VersionRequirement.f32078e = Level.ERROR;
        protoBuf$VersionRequirement.f32079f = 0;
        protoBuf$VersionRequirement.f32080g = 0;
        protoBuf$VersionRequirement.f32081h = VersionKind.LANGUAGE_VERSION;
    }

    private ProtoBuf$VersionRequirement(d dVar, f fVar) {
        this.f32082i = (byte) -1;
        this.f32083j = -1;
        boolean z10 = false;
        this.f32076c = 0;
        this.f32077d = 0;
        this.f32078e = Level.ERROR;
        this.f32079f = 0;
        this.f32080g = 0;
        this.f32081h = VersionKind.LANGUAGE_VERSION;
        c.b bVarP = c.p();
        e eVarJ = e.j(bVarP, 1);
        while (!z10) {
            try {
                try {
                    try {
                        int iO = dVar.o();
                        if (iO != 0) {
                            if (iO == 8) {
                                this.f32075b |= 1;
                                this.f32076c = dVar.l();
                            } else if (iO == 16) {
                                this.f32075b |= 2;
                                this.f32077d = dVar.l();
                            } else if (iO == 24) {
                                int iL = dVar.l();
                                Level levelValueOf = Level.valueOf(iL);
                                if (levelValueOf == null) {
                                    eVarJ.v(iO);
                                    eVarJ.v(iL);
                                } else {
                                    this.f32075b |= 4;
                                    this.f32078e = levelValueOf;
                                }
                            } else if (iO == 32) {
                                this.f32075b |= 8;
                                this.f32079f = dVar.l();
                            } else if (iO == 40) {
                                this.f32075b |= 16;
                                this.f32080g = dVar.l();
                            } else if (iO == 48) {
                                int iL2 = dVar.l();
                                VersionKind versionKindValueOf = VersionKind.valueOf(iL2);
                                if (versionKindValueOf == null) {
                                    eVarJ.v(iO);
                                    eVarJ.v(iL2);
                                } else {
                                    this.f32075b |= 32;
                                    this.f32081h = versionKindValueOf;
                                }
                            } else if (!dVar.r(iO, eVarJ)) {
                            }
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
                try {
                    eVarJ.i();
                } catch (IOException unused) {
                } finally {
                    this.f32074a = bVarP.c();
                }
                throw th;
            }
        }
        try {
            eVarJ.i();
        } catch (IOException unused2) {
        } finally {
            this.f32074a = bVarP.c();
        }
    }

    private ProtoBuf$VersionRequirement(h.b bVar) {
        super(bVar);
        this.f32082i = (byte) -1;
        this.f32083j = -1;
        this.f32074a = bVar.f32467a;
    }

    private ProtoBuf$VersionRequirement(boolean z10) {
        this.f32082i = (byte) -1;
        this.f32083j = -1;
        this.f32074a = c.f32436a;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.q
    public final boolean a() {
        byte b10 = this.f32082i;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        this.f32082i = (byte) 1;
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
        int i10 = this.f32083j;
        if (i10 != -1) {
            return i10;
        }
        int iB = (this.f32075b & 1) == 1 ? e.b(1, this.f32076c) : 0;
        if ((this.f32075b & 2) == 2) {
            iB += e.b(2, this.f32077d);
        }
        if ((this.f32075b & 4) == 4) {
            iB += e.a(3, this.f32078e.getNumber());
        }
        if ((this.f32075b & 8) == 8) {
            iB += e.b(4, this.f32079f);
        }
        if ((this.f32075b & 16) == 16) {
            iB += e.b(5, this.f32080g);
        }
        if ((this.f32075b & 32) == 32) {
            iB += e.a(6, this.f32081h.getNumber());
        }
        int size = this.f32074a.size() + iB;
        this.f32083j = size;
        return size;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.p
    public final p.a f() {
        return b.m();
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.p
    public final void h(e eVar) {
        d();
        if ((this.f32075b & 1) == 1) {
            eVar.m(1, this.f32076c);
        }
        if ((this.f32075b & 2) == 2) {
            eVar.m(2, this.f32077d);
        }
        if ((this.f32075b & 4) == 4) {
            eVar.l(3, this.f32078e.getNumber());
        }
        if ((this.f32075b & 8) == 8) {
            eVar.m(4, this.f32079f);
        }
        if ((this.f32075b & 16) == 16) {
            eVar.m(5, this.f32080g);
        }
        if ((this.f32075b & 32) == 32) {
            eVar.l(6, this.f32081h.getNumber());
        }
        eVar.r(this.f32074a);
    }
}
