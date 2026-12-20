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
import p174kotlin.reflect.jvm.internal.impl.protobuf.i;
import p174kotlin.reflect.jvm.internal.impl.protobuf.j;
import p174kotlin.reflect.jvm.internal.impl.protobuf.p;
import p174kotlin.reflect.jvm.internal.impl.protobuf.v;

/* JADX INFO: loaded from: classes3.dex */
public final class ProtoBuf$TypeParameter extends h.d<ProtoBuf$TypeParameter> {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final ProtoBuf$TypeParameter f32052m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final a f32053n = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f32054b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f32055c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f32056d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f32057e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f32058f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Variance f32059g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public List<ProtoBuf$Type> f32060h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public List<Integer> f32061i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f32062j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public byte f32063k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f32064l;

    public enum Variance implements i.a {
        IN(0, 0),
        OUT(1, 1),
        INV(2, 2);

        private static i.b<Variance> internalValueMap = new a();
        private final int value;

        public static class a implements i.b<Variance> {
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.i.b
            public final i.a a(int i10) {
                return Variance.valueOf(i10);
            }
        }

        Variance(int i10, int i11) {
            this.value = i11;
        }

        public static Variance valueOf(int i10) {
            if (i10 == 0) {
                return IN;
            }
            if (i10 == 1) {
                return OUT;
            }
            if (i10 != 2) {
                return null;
            }
            return INV;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.i.a
        public final int getNumber() {
            return this.value;
        }
    }

    public static class a extends p174kotlin.reflect.jvm.internal.impl.protobuf.b<ProtoBuf$TypeParameter> {
        @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.r
        public final Object a(d dVar, f fVar) {
            return new ProtoBuf$TypeParameter(dVar, fVar);
        }
    }

    public static final class b extends h.c<ProtoBuf$TypeParameter, b> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f32065d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f32066e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f32067f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f32068g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public Variance f32069h = Variance.INV;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public List<ProtoBuf$Type> f32070i = Collections.emptyList();

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public List<Integer> f32071j = Collections.emptyList();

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
            ProtoBuf$TypeParameter protoBuf$TypeParameterP = p();
            if (protoBuf$TypeParameterP.a()) {
                return protoBuf$TypeParameterP;
            }
            throw new v(protoBuf$TypeParameterP);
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
            q((ProtoBuf$TypeParameter) hVar);
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.c
        /* JADX INFO: renamed from: m */
        public final h.c i() {
            b bVar = new b();
            bVar.q(p());
            return bVar;
        }

        public final ProtoBuf$TypeParameter p() {
            ProtoBuf$TypeParameter protoBuf$TypeParameter = new ProtoBuf$TypeParameter(this);
            int i10 = this.f32065d;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            protoBuf$TypeParameter.f32056d = this.f32066e;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            protoBuf$TypeParameter.f32057e = this.f32067f;
            if ((i10 & 4) == 4) {
                i11 |= 4;
            }
            protoBuf$TypeParameter.f32058f = this.f32068g;
            if ((i10 & 8) == 8) {
                i11 |= 8;
            }
            protoBuf$TypeParameter.f32059g = this.f32069h;
            if ((i10 & 16) == 16) {
                this.f32070i = Collections.unmodifiableList(this.f32070i);
                this.f32065d &= -17;
            }
            protoBuf$TypeParameter.f32060h = this.f32070i;
            if ((this.f32065d & 32) == 32) {
                this.f32071j = Collections.unmodifiableList(this.f32071j);
                this.f32065d &= -33;
            }
            protoBuf$TypeParameter.f32061i = this.f32071j;
            protoBuf$TypeParameter.f32055c = i11;
            return protoBuf$TypeParameter;
        }

        public final void q(ProtoBuf$TypeParameter protoBuf$TypeParameter) {
            if (protoBuf$TypeParameter == ProtoBuf$TypeParameter.f32052m) {
                return;
            }
            int i10 = protoBuf$TypeParameter.f32055c;
            if ((i10 & 1) == 1) {
                int i11 = protoBuf$TypeParameter.f32056d;
                this.f32065d = 1 | this.f32065d;
                this.f32066e = i11;
            }
            if ((i10 & 2) == 2) {
                int i12 = protoBuf$TypeParameter.f32057e;
                this.f32065d = 2 | this.f32065d;
                this.f32067f = i12;
            }
            if ((i10 & 4) == 4) {
                boolean z10 = protoBuf$TypeParameter.f32058f;
                this.f32065d = 4 | this.f32065d;
                this.f32068g = z10;
            }
            if ((i10 & 8) == 8) {
                Variance variance = protoBuf$TypeParameter.f32059g;
                variance.getClass();
                this.f32065d = 8 | this.f32065d;
                this.f32069h = variance;
            }
            if (!protoBuf$TypeParameter.f32060h.isEmpty()) {
                if (this.f32070i.isEmpty()) {
                    this.f32070i = protoBuf$TypeParameter.f32060h;
                    this.f32065d &= -17;
                } else {
                    if ((this.f32065d & 16) != 16) {
                        this.f32070i = new ArrayList(this.f32070i);
                        this.f32065d |= 16;
                    }
                    this.f32070i.addAll(protoBuf$TypeParameter.f32060h);
                }
            }
            if (!protoBuf$TypeParameter.f32061i.isEmpty()) {
                if (this.f32071j.isEmpty()) {
                    this.f32071j = protoBuf$TypeParameter.f32061i;
                    this.f32065d &= -33;
                } else {
                    if ((this.f32065d & 32) != 32) {
                        this.f32071j = new ArrayList(this.f32071j);
                        this.f32065d |= 32;
                    }
                    this.f32071j.addAll(protoBuf$TypeParameter.f32061i);
                }
            }
            n(protoBuf$TypeParameter);
            this.f32467a = this.f32467a.c(protoBuf$TypeParameter.f32054b);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0019  */
        public final void r(d dVar, f fVar) throws Throwable {
            ProtoBuf$TypeParameter protoBuf$TypeParameter = null;
            try {
                try {
                    q((ProtoBuf$TypeParameter) ProtoBuf$TypeParameter.f32053n.a(dVar, fVar));
                } catch (j e10) {
                    ProtoBuf$TypeParameter protoBuf$TypeParameter2 = (ProtoBuf$TypeParameter) e10.f32485a;
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        protoBuf$TypeParameter = protoBuf$TypeParameter2;
                        if (protoBuf$TypeParameter != null) {
                            q(protoBuf$TypeParameter);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (protoBuf$TypeParameter != null) {
                    q(protoBuf$TypeParameter);
                }
                throw th;
            }
        }
    }

    static {
        ProtoBuf$TypeParameter protoBuf$TypeParameter = new ProtoBuf$TypeParameter(true);
        f32052m = protoBuf$TypeParameter;
        protoBuf$TypeParameter.f32056d = 0;
        protoBuf$TypeParameter.f32057e = 0;
        protoBuf$TypeParameter.f32058f = false;
        protoBuf$TypeParameter.f32059g = Variance.INV;
        protoBuf$TypeParameter.f32060h = Collections.emptyList();
        protoBuf$TypeParameter.f32061i = Collections.emptyList();
    }

    private ProtoBuf$TypeParameter(d dVar, f fVar) {
        this.f32062j = -1;
        this.f32063k = (byte) -1;
        this.f32064l = -1;
        this.f32056d = 0;
        this.f32057e = 0;
        this.f32058f = false;
        this.f32059g = Variance.INV;
        this.f32060h = Collections.emptyList();
        this.f32061i = Collections.emptyList();
        c.b bVarP = c.p();
        e eVarJ = e.j(bVarP, 1);
        boolean z10 = false;
        int i10 = 0;
        while (!z10) {
            try {
                try {
                    try {
                        int iO = dVar.o();
                        if (iO != 0) {
                            if (iO == 8) {
                                this.f32055c |= 1;
                                this.f32056d = dVar.l();
                            } else if (iO == 16) {
                                this.f32055c |= 2;
                                this.f32057e = dVar.l();
                            } else if (iO == 24) {
                                this.f32055c |= 4;
                                this.f32058f = dVar.m() != 0;
                            } else if (iO == 32) {
                                int iL = dVar.l();
                                Variance varianceValueOf = Variance.valueOf(iL);
                                if (varianceValueOf == null) {
                                    eVarJ.v(iO);
                                    eVarJ.v(iL);
                                } else {
                                    this.f32055c |= 8;
                                    this.f32059g = varianceValueOf;
                                }
                            } else if (iO == 42) {
                                if ((i10 & 16) != 16) {
                                    this.f32060h = new ArrayList();
                                    i10 |= 16;
                                }
                                this.f32060h.add((ProtoBuf$Type) dVar.h(ProtoBuf$Type.f32005u, fVar));
                            } else if (iO == 48) {
                                if ((i10 & 32) != 32) {
                                    this.f32061i = new ArrayList();
                                    i10 |= 32;
                                }
                                this.f32061i.add(Integer.valueOf(dVar.l()));
                            } else if (iO == 50) {
                                int iE = dVar.e(dVar.l());
                                if ((i10 & 32) != 32 && dVar.b() > 0) {
                                    this.f32061i = new ArrayList();
                                    i10 |= 32;
                                }
                                while (dVar.b() > 0) {
                                    this.f32061i.add(Integer.valueOf(dVar.l()));
                                }
                                dVar.d(iE);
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
                if ((i10 & 16) == 16) {
                    this.f32060h = Collections.unmodifiableList(this.f32060h);
                }
                if ((i10 & 32) == 32) {
                    this.f32061i = Collections.unmodifiableList(this.f32061i);
                }
                try {
                    eVarJ.i();
                } catch (IOException unused) {
                } finally {
                    this.f32054b = bVarP.c();
                }
                n();
                throw th;
            }
        }
        if ((i10 & 16) == 16) {
            this.f32060h = Collections.unmodifiableList(this.f32060h);
        }
        if ((i10 & 32) == 32) {
            this.f32061i = Collections.unmodifiableList(this.f32061i);
        }
        try {
            eVarJ.i();
        } catch (IOException unused2) {
        } finally {
            this.f32054b = bVarP.c();
        }
        n();
    }

    private ProtoBuf$TypeParameter(h.c<ProtoBuf$TypeParameter, ?> cVar) {
        super(cVar);
        this.f32062j = -1;
        this.f32063k = (byte) -1;
        this.f32064l = -1;
        this.f32054b = cVar.f32467a;
    }

    private ProtoBuf$TypeParameter(boolean z10) {
        this.f32062j = -1;
        this.f32063k = (byte) -1;
        this.f32064l = -1;
        this.f32054b = c.f32436a;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.q
    public final boolean a() {
        byte b10 = this.f32063k;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        int i10 = this.f32055c;
        if ((i10 & 1) != 1) {
            this.f32063k = (byte) 0;
            return false;
        }
        if ((i10 & 2) != 2) {
            this.f32063k = (byte) 0;
            return false;
        }
        for (int i11 = 0; i11 < this.f32060h.size(); i11++) {
            if (!this.f32060h.get(i11).a()) {
                this.f32063k = (byte) 0;
                return false;
            }
        }
        if (j()) {
            this.f32063k = (byte) 1;
            return true;
        }
        this.f32063k = (byte) 0;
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
        int i10 = this.f32064l;
        if (i10 != -1) {
            return i10;
        }
        int iB = (this.f32055c & 1) == 1 ? e.b(1, this.f32056d) : 0;
        if ((this.f32055c & 2) == 2) {
            iB += e.b(2, this.f32057e);
        }
        if ((this.f32055c & 4) == 4) {
            iB += e.h(3) + 1;
        }
        if ((this.f32055c & 8) == 8) {
            iB += e.a(4, this.f32059g.getNumber());
        }
        for (int i11 = 0; i11 < this.f32060h.size(); i11++) {
            iB += e.d(5, this.f32060h.get(i11));
        }
        int iC = 0;
        for (int i12 = 0; i12 < this.f32061i.size(); i12++) {
            iC += e.c(this.f32061i.get(i12).intValue());
        }
        int iC2 = iB + iC;
        if (!this.f32061i.isEmpty()) {
            iC2 = iC2 + 1 + e.c(iC);
        }
        this.f32062j = iC;
        int size = this.f32054b.size() + k() + iC2;
        this.f32064l = size;
        return size;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.p
    public final p.a f() {
        return b.o();
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.q
    public final p g() {
        return f32052m;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.p
    public final void h(e eVar) throws IOException {
        d();
        h.d<MessageType>.a aVarO = o();
        if ((this.f32055c & 1) == 1) {
            eVar.m(1, this.f32056d);
        }
        if ((this.f32055c & 2) == 2) {
            eVar.m(2, this.f32057e);
        }
        if ((this.f32055c & 4) == 4) {
            boolean z10 = this.f32058f;
            eVar.x(3, 0);
            eVar.q(z10 ? 1 : 0);
        }
        if ((this.f32055c & 8) == 8) {
            eVar.l(4, this.f32059g.getNumber());
        }
        for (int i10 = 0; i10 < this.f32060h.size(); i10++) {
            eVar.o(5, this.f32060h.get(i10));
        }
        if (this.f32061i.size() > 0) {
            eVar.v(50);
            eVar.v(this.f32062j);
        }
        for (int i11 = 0; i11 < this.f32061i.size(); i11++) {
            eVar.n(this.f32061i.get(i11).intValue());
        }
        aVarO.a(1000, eVar);
        eVar.r(this.f32054b);
    }
}
