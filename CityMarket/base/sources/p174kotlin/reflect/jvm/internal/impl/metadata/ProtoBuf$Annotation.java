package p174kotlin.reflect.jvm.internal.impl.metadata;

import com.appsflyer.attribution.RequestError;
import io.flutter.Build;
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
import p174kotlin.reflect.jvm.internal.impl.protobuf.q;
import p174kotlin.reflect.jvm.internal.impl.protobuf.v;

/* JADX INFO: loaded from: classes3.dex */
public final class ProtoBuf$Annotation extends h implements q {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ProtoBuf$Annotation f31835g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f31836h = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f31837a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f31838b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f31839c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List<Argument> f31840d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte f31841e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f31842f;

    public static final class Argument extends h implements q {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final Argument f31843g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final a f31844h = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c f31845a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f31846b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f31847c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Value f31848d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public byte f31849e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f31850f;

        public static final class Value extends h implements q {

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            public static final Value f31851p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            public static final a f31852q = new a();

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final c f31853a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f31854b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public Type f31855c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public long f31856d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public float f31857e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public double f31858f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public int f31859g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public int f31860h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            public int f31861i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            public ProtoBuf$Annotation f31862j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            public List<Value> f31863k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            public int f31864l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            public int f31865m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            public byte f31866n;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            public int f31867o;

            public enum Type implements i.a {
                BYTE(0, 0),
                CHAR(1, 1),
                SHORT(2, 2),
                INT(3, 3),
                LONG(4, 4),
                FLOAT(5, 5),
                DOUBLE(6, 6),
                BOOLEAN(7, 7),
                STRING(8, 8),
                CLASS(9, 9),
                ENUM(10, 10),
                ANNOTATION(11, 11),
                ARRAY(12, 12);

                private static i.b<Type> internalValueMap = new a();
                private final int value;

                public static class a implements i.b<Type> {
                    @Override // kotlin.reflect.jvm.internal.impl.protobuf.i.b
                    public final i.a a(int i10) {
                        return Type.valueOf(i10);
                    }
                }

                Type(int i10, int i11) {
                    this.value = i11;
                }

                public static Type valueOf(int i10) {
                    switch (i10) {
                        case 0:
                            return BYTE;
                        case 1:
                            return CHAR;
                        case 2:
                            return SHORT;
                        case 3:
                            return INT;
                        case 4:
                            return LONG;
                        case 5:
                            return FLOAT;
                        case 6:
                            return DOUBLE;
                        case 7:
                            return BOOLEAN;
                        case 8:
                            return STRING;
                        case 9:
                            return CLASS;
                        case 10:
                            return ENUM;
                        case 11:
                            return ANNOTATION;
                        case 12:
                            return ARRAY;
                        default:
                            return null;
                    }
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.i.a
                public final int getNumber() {
                    return this.value;
                }
            }

            public static class a extends p174kotlin.reflect.jvm.internal.impl.protobuf.b<Value> {
                @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.r
                public final Object a(d dVar, f fVar) {
                    return new Value(dVar, fVar);
                }
            }

            public static final class b extends h.b<Value, b> implements q {

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public int f31868b;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public long f31870d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public float f31871e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public double f31872f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public int f31873g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public int f31874h;

                /* JADX INFO: renamed from: i, reason: collision with root package name */
                public int f31875i;

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                public int f31878l;

                /* JADX INFO: renamed from: m, reason: collision with root package name */
                public int f31879m;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public Type f31869c = Type.BYTE;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public ProtoBuf$Annotation f31876j = ProtoBuf$Annotation.f31835g;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                public List<Value> f31877k = Collections.emptyList();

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
                    Value valueN = n();
                    if (valueN.a()) {
                        return valueN;
                    }
                    throw new v(valueN);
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
                    o((Value) hVar);
                    return this;
                }

                public final Value n() {
                    Value value = new Value(this);
                    int i10 = this.f31868b;
                    int i11 = (i10 & 1) != 1 ? 0 : 1;
                    value.f31855c = this.f31869c;
                    if ((i10 & 2) == 2) {
                        i11 |= 2;
                    }
                    value.f31856d = this.f31870d;
                    if ((i10 & 4) == 4) {
                        i11 |= 4;
                    }
                    value.f31857e = this.f31871e;
                    if ((i10 & 8) == 8) {
                        i11 |= 8;
                    }
                    value.f31858f = this.f31872f;
                    if ((i10 & 16) == 16) {
                        i11 |= 16;
                    }
                    value.f31859g = this.f31873g;
                    if ((i10 & 32) == 32) {
                        i11 |= 32;
                    }
                    value.f31860h = this.f31874h;
                    if ((i10 & 64) == 64) {
                        i11 |= 64;
                    }
                    value.f31861i = this.f31875i;
                    if ((i10 & 128) == 128) {
                        i11 |= 128;
                    }
                    value.f31862j = this.f31876j;
                    if ((i10 & 256) == 256) {
                        this.f31877k = Collections.unmodifiableList(this.f31877k);
                        this.f31868b &= -257;
                    }
                    value.f31863k = this.f31877k;
                    if ((i10 & 512) == 512) {
                        i11 |= 256;
                    }
                    value.f31864l = this.f31878l;
                    if ((i10 & 1024) == 1024) {
                        i11 |= 512;
                    }
                    value.f31865m = this.f31879m;
                    value.f31854b = i11;
                    return value;
                }

                public final void o(Value value) {
                    ProtoBuf$Annotation protoBuf$Annotation;
                    if (value == Value.f31851p) {
                        return;
                    }
                    if ((value.f31854b & 1) == 1) {
                        Type type = value.f31855c;
                        type.getClass();
                        this.f31868b = 1 | this.f31868b;
                        this.f31869c = type;
                    }
                    int i10 = value.f31854b;
                    if ((i10 & 2) == 2) {
                        long j10 = value.f31856d;
                        this.f31868b |= 2;
                        this.f31870d = j10;
                    }
                    if ((i10 & 4) == 4) {
                        float f10 = value.f31857e;
                        this.f31868b = 4 | this.f31868b;
                        this.f31871e = f10;
                    }
                    if ((i10 & 8) == 8) {
                        double d10 = value.f31858f;
                        this.f31868b |= 8;
                        this.f31872f = d10;
                    }
                    if ((i10 & 16) == 16) {
                        int i11 = value.f31859g;
                        this.f31868b = 16 | this.f31868b;
                        this.f31873g = i11;
                    }
                    if ((i10 & 32) == 32) {
                        int i12 = value.f31860h;
                        this.f31868b = 32 | this.f31868b;
                        this.f31874h = i12;
                    }
                    if ((i10 & 64) == 64) {
                        int i13 = value.f31861i;
                        this.f31868b = 64 | this.f31868b;
                        this.f31875i = i13;
                    }
                    if ((i10 & 128) == 128) {
                        ProtoBuf$Annotation protoBuf$Annotation2 = value.f31862j;
                        if ((this.f31868b & 128) != 128 || (protoBuf$Annotation = this.f31876j) == ProtoBuf$Annotation.f31835g) {
                            this.f31876j = protoBuf$Annotation2;
                        } else {
                            b bVarM = b.m();
                            bVarM.o(protoBuf$Annotation);
                            bVarM.o(protoBuf$Annotation2);
                            this.f31876j = bVarM.n();
                        }
                        this.f31868b |= 128;
                    }
                    if (!value.f31863k.isEmpty()) {
                        if (this.f31877k.isEmpty()) {
                            this.f31877k = value.f31863k;
                            this.f31868b &= -257;
                        } else {
                            if ((this.f31868b & 256) != 256) {
                                this.f31877k = new ArrayList(this.f31877k);
                                this.f31868b |= 256;
                            }
                            this.f31877k.addAll(value.f31863k);
                        }
                    }
                    int i14 = value.f31854b;
                    if ((i14 & 256) == 256) {
                        int i15 = value.f31864l;
                        this.f31868b |= 512;
                        this.f31878l = i15;
                    }
                    if ((i14 & 512) == 512) {
                        int i16 = value.f31865m;
                        this.f31868b |= 1024;
                        this.f31879m = i16;
                    }
                    this.f32467a = this.f32467a.c(value.f31853a);
                }

                /* JADX WARN: Code duplicated, block: B:14:0x0019  */
                public final void p(d dVar, f fVar) throws Throwable {
                    Value value = null;
                    try {
                        try {
                            o((Value) Value.f31852q.a(dVar, fVar));
                        } catch (j e10) {
                            Value value2 = (Value) e10.f32485a;
                            try {
                                throw e10;
                            } catch (Throwable th) {
                                th = th;
                                value = value2;
                                if (value != null) {
                                    o(value);
                                }
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (value != null) {
                            o(value);
                        }
                        throw th;
                    }
                }
            }

            static {
                Value value = new Value(true);
                f31851p = value;
                value.j();
            }

            private Value(d dVar, f fVar) {
                b bVarM;
                this.f31866n = (byte) -1;
                this.f31867o = -1;
                j();
                c.b bVarP = c.p();
                e eVarJ = e.j(bVarP, 1);
                boolean z10 = false;
                char c10 = 0;
                while (!z10) {
                    try {
                        try {
                            int iO = dVar.o();
                            switch (iO) {
                                case 0:
                                    break;
                                case 8:
                                    int iL = dVar.l();
                                    Type typeValueOf = Type.valueOf(iL);
                                    if (typeValueOf == null) {
                                        eVarJ.v(iO);
                                        eVarJ.v(iL);
                                    } else {
                                        this.f31854b |= 1;
                                        this.f31855c = typeValueOf;
                                        continue;
                                    }
                                    break;
                                case 16:
                                    this.f31854b |= 2;
                                    long jM = dVar.m();
                                    this.f31856d = (-(jM & 1)) ^ (jM >>> 1);
                                    continue;
                                case 29:
                                    this.f31854b |= 4;
                                    this.f31857e = Float.intBitsToFloat(dVar.j());
                                    continue;
                                case Build.API_LEVELS.API_33 /* 33 */:
                                    this.f31854b |= 8;
                                    this.f31858f = Double.longBitsToDouble(dVar.k());
                                    continue;
                                case RequestError.NETWORK_FAILURE /* 40 */:
                                    this.f31854b |= 16;
                                    this.f31859g = dVar.l();
                                    continue;
                                case 48:
                                    this.f31854b |= 32;
                                    this.f31860h = dVar.l();
                                    continue;
                                case 56:
                                    this.f31854b |= 64;
                                    this.f31861i = dVar.l();
                                    continue;
                                case 66:
                                    if ((this.f31854b & 128) == 128) {
                                        ProtoBuf$Annotation protoBuf$Annotation = this.f31862j;
                                        protoBuf$Annotation.getClass();
                                        bVarM = b.m();
                                        bVarM.o(protoBuf$Annotation);
                                    } else {
                                        bVarM = null;
                                    }
                                    ProtoBuf$Annotation protoBuf$Annotation2 = (ProtoBuf$Annotation) dVar.h(ProtoBuf$Annotation.f31836h, fVar);
                                    this.f31862j = protoBuf$Annotation2;
                                    if (bVarM != null) {
                                        bVarM.o(protoBuf$Annotation2);
                                        this.f31862j = bVarM.n();
                                    }
                                    this.f31854b |= 128;
                                    continue;
                                case 74:
                                    if ((c10 & 256) != 256) {
                                        this.f31863k = new ArrayList();
                                        c10 = 256;
                                    }
                                    this.f31863k.add((Value) dVar.h(f31852q, fVar));
                                    continue;
                                case 80:
                                    this.f31854b |= 512;
                                    this.f31865m = dVar.l();
                                    continue;
                                case 88:
                                    this.f31854b |= 256;
                                    this.f31864l = dVar.l();
                                    continue;
                                default:
                                    if (!dVar.r(iO, eVarJ)) {
                                        break;
                                    }
                                    break;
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
                        if ((c10 & 256) == 256) {
                            this.f31863k = Collections.unmodifiableList(this.f31863k);
                        }
                        try {
                            eVarJ.i();
                        } catch (IOException unused) {
                        } finally {
                            this.f31853a = bVarP.c();
                        }
                        throw th;
                    }
                }
                if ((c10 & 256) == 256) {
                    this.f31863k = Collections.unmodifiableList(this.f31863k);
                }
                try {
                    eVarJ.i();
                } catch (IOException unused2) {
                } finally {
                    this.f31853a = bVarP.c();
                }
            }

            private Value(h.b bVar) {
                super(bVar);
                this.f31866n = (byte) -1;
                this.f31867o = -1;
                this.f31853a = bVar.f32467a;
            }

            private Value(boolean z10) {
                this.f31866n = (byte) -1;
                this.f31867o = -1;
                this.f31853a = c.f32436a;
            }

            @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.q
            public final boolean a() {
                byte b10 = this.f31866n;
                if (b10 == 1) {
                    return true;
                }
                if (b10 == 0) {
                    return false;
                }
                if ((this.f31854b & 128) == 128 && !this.f31862j.a()) {
                    this.f31866n = (byte) 0;
                    return false;
                }
                for (int i10 = 0; i10 < this.f31863k.size(); i10++) {
                    if (!this.f31863k.get(i10).a()) {
                        this.f31866n = (byte) 0;
                        return false;
                    }
                }
                this.f31866n = (byte) 1;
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
                int i10 = this.f31867o;
                if (i10 != -1) {
                    return i10;
                }
                int iA = (this.f31854b & 1) == 1 ? e.a(1, this.f31855c.getNumber()) : 0;
                if ((this.f31854b & 2) == 2) {
                    long j10 = this.f31856d;
                    iA += e.g((j10 >> 63) ^ (j10 << 1)) + e.h(2);
                }
                if ((this.f31854b & 4) == 4) {
                    iA += e.h(3) + 4;
                }
                if ((this.f31854b & 8) == 8) {
                    iA += e.h(4) + 8;
                }
                if ((this.f31854b & 16) == 16) {
                    iA += e.b(5, this.f31859g);
                }
                if ((this.f31854b & 32) == 32) {
                    iA += e.b(6, this.f31860h);
                }
                if ((this.f31854b & 64) == 64) {
                    iA += e.b(7, this.f31861i);
                }
                if ((this.f31854b & 128) == 128) {
                    iA += e.d(8, this.f31862j);
                }
                for (int i11 = 0; i11 < this.f31863k.size(); i11++) {
                    iA += e.d(9, this.f31863k.get(i11));
                }
                if ((this.f31854b & 512) == 512) {
                    iA += e.b(10, this.f31865m);
                }
                if ((this.f31854b & 256) == 256) {
                    iA += e.b(11, this.f31864l);
                }
                int size = this.f31853a.size() + iA;
                this.f31867o = size;
                return size;
            }

            @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.p
            public final p.a f() {
                return b.m();
            }

            @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.p
            public final void h(e eVar) {
                d();
                if ((this.f31854b & 1) == 1) {
                    eVar.l(1, this.f31855c.getNumber());
                }
                if ((this.f31854b & 2) == 2) {
                    long j10 = this.f31856d;
                    eVar.x(2, 0);
                    eVar.w((j10 >> 63) ^ (j10 << 1));
                }
                if ((this.f31854b & 4) == 4) {
                    float f10 = this.f31857e;
                    eVar.x(3, 5);
                    eVar.t(Float.floatToRawIntBits(f10));
                }
                if ((this.f31854b & 8) == 8) {
                    double d10 = this.f31858f;
                    eVar.x(4, 1);
                    eVar.u(Double.doubleToRawLongBits(d10));
                }
                if ((this.f31854b & 16) == 16) {
                    eVar.m(5, this.f31859g);
                }
                if ((this.f31854b & 32) == 32) {
                    eVar.m(6, this.f31860h);
                }
                if ((this.f31854b & 64) == 64) {
                    eVar.m(7, this.f31861i);
                }
                if ((this.f31854b & 128) == 128) {
                    eVar.o(8, this.f31862j);
                }
                for (int i10 = 0; i10 < this.f31863k.size(); i10++) {
                    eVar.o(9, this.f31863k.get(i10));
                }
                if ((this.f31854b & 512) == 512) {
                    eVar.m(10, this.f31865m);
                }
                if ((this.f31854b & 256) == 256) {
                    eVar.m(11, this.f31864l);
                }
                eVar.r(this.f31853a);
            }

            public final void j() {
                this.f31855c = Type.BYTE;
                this.f31856d = 0L;
                this.f31857e = 0.0f;
                this.f31858f = 0.0d;
                this.f31859g = 0;
                this.f31860h = 0;
                this.f31861i = 0;
                this.f31862j = ProtoBuf$Annotation.f31835g;
                this.f31863k = Collections.emptyList();
                this.f31864l = 0;
                this.f31865m = 0;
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
            public int f31880b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f31881c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public Value f31882d = Value.f31851p;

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
                o((Argument) hVar);
                return this;
            }

            public final Argument n() {
                Argument argument = new Argument(this);
                int i10 = this.f31880b;
                int i11 = (i10 & 1) != 1 ? 0 : 1;
                argument.f31847c = this.f31881c;
                if ((i10 & 2) == 2) {
                    i11 |= 2;
                }
                argument.f31848d = this.f31882d;
                argument.f31846b = i11;
                return argument;
            }

            public final void o(Argument argument) {
                Value value;
                if (argument == Argument.f31843g) {
                    return;
                }
                int i10 = argument.f31846b;
                if ((i10 & 1) == 1) {
                    int i11 = argument.f31847c;
                    this.f31880b = 1 | this.f31880b;
                    this.f31881c = i11;
                }
                if ((i10 & 2) == 2) {
                    Value value2 = argument.f31848d;
                    if ((this.f31880b & 2) != 2 || (value = this.f31882d) == Value.f31851p) {
                        this.f31882d = value2;
                    } else {
                        Value.b bVarM = Value.b.m();
                        bVarM.o(value);
                        bVarM.o(value2);
                        this.f31882d = bVarM.n();
                    }
                    this.f31880b |= 2;
                }
                this.f32467a = this.f32467a.c(argument.f31845a);
            }

            /* JADX WARN: Code duplicated, block: B:14:0x0019  */
            public final void p(d dVar, f fVar) throws Throwable {
                Argument argument = null;
                try {
                    try {
                        o((Argument) Argument.f31844h.a(dVar, fVar));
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
            f31843g = argument;
            argument.f31847c = 0;
            argument.f31848d = Value.f31851p;
        }

        private Argument(d dVar, f fVar) {
            Value.b bVarM;
            this.f31849e = (byte) -1;
            this.f31850f = -1;
            boolean z10 = false;
            this.f31847c = 0;
            this.f31848d = Value.f31851p;
            c.b bVarP = c.p();
            e eVarJ = e.j(bVarP, 1);
            while (!z10) {
                try {
                    try {
                        try {
                            int iO = dVar.o();
                            if (iO != 0) {
                                if (iO == 8) {
                                    this.f31846b |= 1;
                                    this.f31847c = dVar.l();
                                } else if (iO == 18) {
                                    if ((this.f31846b & 2) == 2) {
                                        Value value = this.f31848d;
                                        value.getClass();
                                        bVarM = Value.b.m();
                                        bVarM.o(value);
                                    } else {
                                        bVarM = null;
                                    }
                                    Value value2 = (Value) dVar.h(Value.f31852q, fVar);
                                    this.f31848d = value2;
                                    if (bVarM != null) {
                                        bVarM.o(value2);
                                        this.f31848d = bVarM.n();
                                    }
                                    this.f31846b |= 2;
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
                        this.f31845a = bVarP.c();
                    }
                    throw th;
                }
            }
            try {
                eVarJ.i();
            } catch (IOException unused2) {
            } finally {
                this.f31845a = bVarP.c();
            }
        }

        private Argument(h.b bVar) {
            super(bVar);
            this.f31849e = (byte) -1;
            this.f31850f = -1;
            this.f31845a = bVar.f32467a;
        }

        private Argument(boolean z10) {
            this.f31849e = (byte) -1;
            this.f31850f = -1;
            this.f31845a = c.f32436a;
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.q
        public final boolean a() {
            byte b10 = this.f31849e;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            int i10 = this.f31846b;
            if ((i10 & 1) != 1) {
                this.f31849e = (byte) 0;
                return false;
            }
            if ((i10 & 2) != 2) {
                this.f31849e = (byte) 0;
                return false;
            }
            if (this.f31848d.a()) {
                this.f31849e = (byte) 1;
                return true;
            }
            this.f31849e = (byte) 0;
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
            int i10 = this.f31850f;
            if (i10 != -1) {
                return i10;
            }
            int iB = (this.f31846b & 1) == 1 ? e.b(1, this.f31847c) : 0;
            if ((this.f31846b & 2) == 2) {
                iB += e.d(2, this.f31848d);
            }
            int size = this.f31845a.size() + iB;
            this.f31850f = size;
            return size;
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.p
        public final p.a f() {
            return b.m();
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.p
        public final void h(e eVar) {
            d();
            if ((this.f31846b & 1) == 1) {
                eVar.m(1, this.f31847c);
            }
            if ((this.f31846b & 2) == 2) {
                eVar.o(2, this.f31848d);
            }
            eVar.r(this.f31845a);
        }
    }

    public static class a extends p174kotlin.reflect.jvm.internal.impl.protobuf.b<ProtoBuf$Annotation> {
        @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.r
        public final Object a(d dVar, f fVar) {
            return new ProtoBuf$Annotation(dVar, fVar);
        }
    }

    public static final class b extends h.b<ProtoBuf$Annotation, b> implements q {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f31883b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f31884c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public List<Argument> f31885d = Collections.emptyList();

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
            ProtoBuf$Annotation protoBuf$AnnotationN = n();
            if (protoBuf$AnnotationN.a()) {
                return protoBuf$AnnotationN;
            }
            throw new v(protoBuf$AnnotationN);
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
            o((ProtoBuf$Annotation) hVar);
            return this;
        }

        public final ProtoBuf$Annotation n() {
            ProtoBuf$Annotation protoBuf$Annotation = new ProtoBuf$Annotation(this);
            int i10 = this.f31883b;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            protoBuf$Annotation.f31839c = this.f31884c;
            if ((i10 & 2) == 2) {
                this.f31885d = Collections.unmodifiableList(this.f31885d);
                this.f31883b &= -3;
            }
            protoBuf$Annotation.f31840d = this.f31885d;
            protoBuf$Annotation.f31838b = i11;
            return protoBuf$Annotation;
        }

        public final void o(ProtoBuf$Annotation protoBuf$Annotation) {
            if (protoBuf$Annotation == ProtoBuf$Annotation.f31835g) {
                return;
            }
            if ((protoBuf$Annotation.f31838b & 1) == 1) {
                int i10 = protoBuf$Annotation.f31839c;
                this.f31883b = 1 | this.f31883b;
                this.f31884c = i10;
            }
            if (!protoBuf$Annotation.f31840d.isEmpty()) {
                if (this.f31885d.isEmpty()) {
                    this.f31885d = protoBuf$Annotation.f31840d;
                    this.f31883b &= -3;
                } else {
                    if ((this.f31883b & 2) != 2) {
                        this.f31885d = new ArrayList(this.f31885d);
                        this.f31883b |= 2;
                    }
                    this.f31885d.addAll(protoBuf$Annotation.f31840d);
                }
            }
            this.f32467a = this.f32467a.c(protoBuf$Annotation.f31837a);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0019  */
        public final void p(d dVar, f fVar) throws Throwable {
            ProtoBuf$Annotation protoBuf$Annotation = null;
            try {
                try {
                    o((ProtoBuf$Annotation) ProtoBuf$Annotation.f31836h.a(dVar, fVar));
                } catch (j e10) {
                    ProtoBuf$Annotation protoBuf$Annotation2 = (ProtoBuf$Annotation) e10.f32485a;
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        protoBuf$Annotation = protoBuf$Annotation2;
                        if (protoBuf$Annotation != null) {
                            o(protoBuf$Annotation);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (protoBuf$Annotation != null) {
                    o(protoBuf$Annotation);
                }
                throw th;
            }
        }
    }

    static {
        ProtoBuf$Annotation protoBuf$Annotation = new ProtoBuf$Annotation(true);
        f31835g = protoBuf$Annotation;
        protoBuf$Annotation.f31839c = 0;
        protoBuf$Annotation.f31840d = Collections.emptyList();
    }

    private ProtoBuf$Annotation(d dVar, f fVar) {
        this.f31841e = (byte) -1;
        this.f31842f = -1;
        boolean z10 = false;
        this.f31839c = 0;
        this.f31840d = Collections.emptyList();
        c.b bVarP = c.p();
        e eVarJ = e.j(bVarP, 1);
        char c10 = 0;
        while (!z10) {
            try {
                try {
                    try {
                        int iO = dVar.o();
                        if (iO != 0) {
                            if (iO == 8) {
                                this.f31838b |= 1;
                                this.f31839c = dVar.l();
                            } else if (iO == 18) {
                                if ((c10 & 2) != 2) {
                                    this.f31840d = new ArrayList();
                                    c10 = 2;
                                }
                                this.f31840d.add((Argument) dVar.h(Argument.f31844h, fVar));
                            } else if (!dVar.r(iO, eVarJ)) {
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
                if ((c10 & 2) == 2) {
                    this.f31840d = Collections.unmodifiableList(this.f31840d);
                }
                try {
                    eVarJ.i();
                } catch (IOException unused) {
                } finally {
                    this.f31837a = bVarP.c();
                }
                throw th;
            }
        }
        if ((c10 & 2) == 2) {
            this.f31840d = Collections.unmodifiableList(this.f31840d);
        }
        try {
            eVarJ.i();
        } catch (IOException unused2) {
        } finally {
            this.f31837a = bVarP.c();
        }
    }

    private ProtoBuf$Annotation(h.b bVar) {
        super(bVar);
        this.f31841e = (byte) -1;
        this.f31842f = -1;
        this.f31837a = bVar.f32467a;
    }

    private ProtoBuf$Annotation(boolean z10) {
        this.f31841e = (byte) -1;
        this.f31842f = -1;
        this.f31837a = c.f32436a;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.q
    public final boolean a() {
        byte b10 = this.f31841e;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        if ((this.f31838b & 1) != 1) {
            this.f31841e = (byte) 0;
            return false;
        }
        for (int i10 = 0; i10 < this.f31840d.size(); i10++) {
            if (!this.f31840d.get(i10).a()) {
                this.f31841e = (byte) 0;
                return false;
            }
        }
        this.f31841e = (byte) 1;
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
        int i10 = this.f31842f;
        if (i10 != -1) {
            return i10;
        }
        int iB = (this.f31838b & 1) == 1 ? e.b(1, this.f31839c) : 0;
        for (int i11 = 0; i11 < this.f31840d.size(); i11++) {
            iB += e.d(2, this.f31840d.get(i11));
        }
        int size = this.f31837a.size() + iB;
        this.f31842f = size;
        return size;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.p
    public final p.a f() {
        return b.m();
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.p
    public final void h(e eVar) {
        d();
        if ((this.f31838b & 1) == 1) {
            eVar.m(1, this.f31839c);
        }
        for (int i10 = 0; i10 < this.f31840d.size(); i10++) {
            eVar.o(2, this.f31840d.get(i10));
        }
        eVar.r(this.f31837a);
    }
}
