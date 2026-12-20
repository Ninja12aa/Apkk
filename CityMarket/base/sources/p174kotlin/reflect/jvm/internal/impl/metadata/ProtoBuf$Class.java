package p174kotlin.reflect.jvm.internal.impl.metadata;

import com.appsflyer.attribution.RequestError;
import com.google.android.libraries.barhopper.RecognitionOptions;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import okhttp3.internal.http2.Http2;
import okio.Segment;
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
public final class ProtoBuf$Class extends h.d<ProtoBuf$Class> {

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final ProtoBuf$Class f31886J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public static final a f31887K = new a();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public int f31888A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public List<ProtoBuf$Type> f31889B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public List<Integer> f31890C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public int f31891D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public j f31892E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public List<Integer> f31893F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public l f31894G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public byte f31895H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public int f31896I;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f31897b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f31898c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f31899d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f31900e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f31901f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public List<ProtoBuf$TypeParameter> f31902g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public List<ProtoBuf$Type> f31903h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public List<Integer> f31904i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f31905j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public List<Integer> f31906k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f31907l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public List<ProtoBuf$Type> f31908m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public List<Integer> f31909n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f31910o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public List<p174kotlin.reflect.jvm.internal.impl.metadata.a> f31911p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public List<d> f31912q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public List<g> f31913r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public List<i> f31914s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public List<c> f31915t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public List<Integer> f31916u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f31917v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f31918w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public ProtoBuf$Type f31919x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f31920y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public List<Integer> f31921z;

    public enum Kind implements i.a {
        CLASS(0, 0),
        INTERFACE(1, 1),
        ENUM_CLASS(2, 2),
        ENUM_ENTRY(3, 3),
        ANNOTATION_CLASS(4, 4),
        OBJECT(5, 5),
        COMPANION_OBJECT(6, 6);

        private static i.b<Kind> internalValueMap = new a();
        private final int value;

        public static class a implements i.b<Kind> {
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.i.b
            public final i.a a(int i10) {
                return Kind.valueOf(i10);
            }
        }

        Kind(int i10, int i11) {
            this.value = i11;
        }

        public static Kind valueOf(int i10) {
            switch (i10) {
                case 0:
                    return CLASS;
                case 1:
                    return INTERFACE;
                case 2:
                    return ENUM_CLASS;
                case 3:
                    return ENUM_ENTRY;
                case 4:
                    return ANNOTATION_CLASS;
                case 5:
                    return OBJECT;
                case 6:
                    return COMPANION_OBJECT;
                default:
                    return null;
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.i.a
        public final int getNumber() {
            return this.value;
        }
    }

    public static class a extends p174kotlin.reflect.jvm.internal.impl.protobuf.b<ProtoBuf$Class> {
        @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.r
        public final Object a(d dVar, f fVar) {
            return new ProtoBuf$Class(dVar, fVar);
        }
    }

    public static final class b extends h.c<ProtoBuf$Class, b> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f31924d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f31926f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f31927g;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f31940t;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public int f31942v;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f31925e = 6;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public List<ProtoBuf$TypeParameter> f31928h = Collections.emptyList();

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public List<ProtoBuf$Type> f31929i = Collections.emptyList();

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public List<Integer> f31930j = Collections.emptyList();

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public List<Integer> f31931k = Collections.emptyList();

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public List<ProtoBuf$Type> f31932l = Collections.emptyList();

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public List<Integer> f31933m = Collections.emptyList();

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public List<p174kotlin.reflect.jvm.internal.impl.metadata.a> f31934n = Collections.emptyList();

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public List<d> f31935o = Collections.emptyList();

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public List<g> f31936p = Collections.emptyList();

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public List<i> f31937q = Collections.emptyList();

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public List<c> f31938r = Collections.emptyList();

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public List<Integer> f31939s = Collections.emptyList();

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public ProtoBuf$Type f31941u = ProtoBuf$Type.f32004t;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public List<Integer> f31943w = Collections.emptyList();

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public List<ProtoBuf$Type> f31944x = Collections.emptyList();

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public List<Integer> f31945y = Collections.emptyList();

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public j f31946z = j.f32258g;

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        public List<Integer> f31922A = Collections.emptyList();

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        public l f31923B = l.f32373e;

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
            ProtoBuf$Class protoBuf$ClassP = p();
            if (protoBuf$ClassP.a()) {
                return protoBuf$ClassP;
            }
            throw new v(protoBuf$ClassP);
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
            q((ProtoBuf$Class) hVar);
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.c
        /* JADX INFO: renamed from: m */
        public final h.c i() {
            b bVar = new b();
            bVar.q(p());
            return bVar;
        }

        public final ProtoBuf$Class p() {
            ProtoBuf$Class protoBuf$Class = new ProtoBuf$Class(this);
            int i10 = this.f31924d;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            protoBuf$Class.f31899d = this.f31925e;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            protoBuf$Class.f31900e = this.f31926f;
            if ((i10 & 4) == 4) {
                i11 |= 4;
            }
            protoBuf$Class.f31901f = this.f31927g;
            if ((i10 & 8) == 8) {
                this.f31928h = Collections.unmodifiableList(this.f31928h);
                this.f31924d &= -9;
            }
            protoBuf$Class.f31902g = this.f31928h;
            if ((this.f31924d & 16) == 16) {
                this.f31929i = Collections.unmodifiableList(this.f31929i);
                this.f31924d &= -17;
            }
            protoBuf$Class.f31903h = this.f31929i;
            if ((this.f31924d & 32) == 32) {
                this.f31930j = Collections.unmodifiableList(this.f31930j);
                this.f31924d &= -33;
            }
            protoBuf$Class.f31904i = this.f31930j;
            if ((this.f31924d & 64) == 64) {
                this.f31931k = Collections.unmodifiableList(this.f31931k);
                this.f31924d &= -65;
            }
            protoBuf$Class.f31906k = this.f31931k;
            if ((this.f31924d & 128) == 128) {
                this.f31932l = Collections.unmodifiableList(this.f31932l);
                this.f31924d &= -129;
            }
            protoBuf$Class.f31908m = this.f31932l;
            if ((this.f31924d & 256) == 256) {
                this.f31933m = Collections.unmodifiableList(this.f31933m);
                this.f31924d &= -257;
            }
            protoBuf$Class.f31909n = this.f31933m;
            if ((this.f31924d & 512) == 512) {
                this.f31934n = Collections.unmodifiableList(this.f31934n);
                this.f31924d &= -513;
            }
            protoBuf$Class.f31911p = this.f31934n;
            if ((this.f31924d & 1024) == 1024) {
                this.f31935o = Collections.unmodifiableList(this.f31935o);
                this.f31924d &= -1025;
            }
            protoBuf$Class.f31912q = this.f31935o;
            if ((this.f31924d & 2048) == 2048) {
                this.f31936p = Collections.unmodifiableList(this.f31936p);
                this.f31924d &= -2049;
            }
            protoBuf$Class.f31913r = this.f31936p;
            if ((this.f31924d & 4096) == 4096) {
                this.f31937q = Collections.unmodifiableList(this.f31937q);
                this.f31924d &= -4097;
            }
            protoBuf$Class.f31914s = this.f31937q;
            if ((this.f31924d & Segment.SIZE) == 8192) {
                this.f31938r = Collections.unmodifiableList(this.f31938r);
                this.f31924d &= -8193;
            }
            protoBuf$Class.f31915t = this.f31938r;
            if ((this.f31924d & Http2.INITIAL_MAX_FRAME_SIZE) == 16384) {
                this.f31939s = Collections.unmodifiableList(this.f31939s);
                this.f31924d &= -16385;
            }
            protoBuf$Class.f31916u = this.f31939s;
            if ((i10 & RecognitionOptions.TEZ_CODE) == 32768) {
                i11 |= 8;
            }
            protoBuf$Class.f31918w = this.f31940t;
            if ((i10 & 65536) == 65536) {
                i11 |= 16;
            }
            protoBuf$Class.f31919x = this.f31941u;
            if ((i10 & 131072) == 131072) {
                i11 |= 32;
            }
            protoBuf$Class.f31920y = this.f31942v;
            if ((this.f31924d & 262144) == 262144) {
                this.f31943w = Collections.unmodifiableList(this.f31943w);
                this.f31924d &= -262145;
            }
            protoBuf$Class.f31921z = this.f31943w;
            if ((this.f31924d & 524288) == 524288) {
                this.f31944x = Collections.unmodifiableList(this.f31944x);
                this.f31924d &= -524289;
            }
            protoBuf$Class.f31889B = this.f31944x;
            if ((this.f31924d & 1048576) == 1048576) {
                this.f31945y = Collections.unmodifiableList(this.f31945y);
                this.f31924d &= -1048577;
            }
            protoBuf$Class.f31890C = this.f31945y;
            if ((i10 & 2097152) == 2097152) {
                i11 |= 64;
            }
            protoBuf$Class.f31892E = this.f31946z;
            if ((this.f31924d & 4194304) == 4194304) {
                this.f31922A = Collections.unmodifiableList(this.f31922A);
                this.f31924d &= -4194305;
            }
            protoBuf$Class.f31893F = this.f31922A;
            if ((i10 & 8388608) == 8388608) {
                i11 |= 128;
            }
            protoBuf$Class.f31894G = this.f31923B;
            protoBuf$Class.f31898c = i11;
            return protoBuf$Class;
        }

        public final void q(ProtoBuf$Class protoBuf$Class) {
            l lVar;
            j jVar;
            ProtoBuf$Type protoBuf$Type;
            if (protoBuf$Class == ProtoBuf$Class.f31886J) {
                return;
            }
            int i10 = protoBuf$Class.f31898c;
            if ((i10 & 1) == 1) {
                int i11 = protoBuf$Class.f31899d;
                this.f31924d = 1 | this.f31924d;
                this.f31925e = i11;
            }
            if ((i10 & 2) == 2) {
                int i12 = protoBuf$Class.f31900e;
                this.f31924d = 2 | this.f31924d;
                this.f31926f = i12;
            }
            if ((i10 & 4) == 4) {
                int i13 = protoBuf$Class.f31901f;
                this.f31924d = 4 | this.f31924d;
                this.f31927g = i13;
            }
            if (!protoBuf$Class.f31902g.isEmpty()) {
                if (this.f31928h.isEmpty()) {
                    this.f31928h = protoBuf$Class.f31902g;
                    this.f31924d &= -9;
                } else {
                    if ((this.f31924d & 8) != 8) {
                        this.f31928h = new ArrayList(this.f31928h);
                        this.f31924d |= 8;
                    }
                    this.f31928h.addAll(protoBuf$Class.f31902g);
                }
            }
            if (!protoBuf$Class.f31903h.isEmpty()) {
                if (this.f31929i.isEmpty()) {
                    this.f31929i = protoBuf$Class.f31903h;
                    this.f31924d &= -17;
                } else {
                    if ((this.f31924d & 16) != 16) {
                        this.f31929i = new ArrayList(this.f31929i);
                        this.f31924d |= 16;
                    }
                    this.f31929i.addAll(protoBuf$Class.f31903h);
                }
            }
            if (!protoBuf$Class.f31904i.isEmpty()) {
                if (this.f31930j.isEmpty()) {
                    this.f31930j = protoBuf$Class.f31904i;
                    this.f31924d &= -33;
                } else {
                    if ((this.f31924d & 32) != 32) {
                        this.f31930j = new ArrayList(this.f31930j);
                        this.f31924d |= 32;
                    }
                    this.f31930j.addAll(protoBuf$Class.f31904i);
                }
            }
            if (!protoBuf$Class.f31906k.isEmpty()) {
                if (this.f31931k.isEmpty()) {
                    this.f31931k = protoBuf$Class.f31906k;
                    this.f31924d &= -65;
                } else {
                    if ((this.f31924d & 64) != 64) {
                        this.f31931k = new ArrayList(this.f31931k);
                        this.f31924d |= 64;
                    }
                    this.f31931k.addAll(protoBuf$Class.f31906k);
                }
            }
            if (!protoBuf$Class.f31908m.isEmpty()) {
                if (this.f31932l.isEmpty()) {
                    this.f31932l = protoBuf$Class.f31908m;
                    this.f31924d &= -129;
                } else {
                    if ((this.f31924d & 128) != 128) {
                        this.f31932l = new ArrayList(this.f31932l);
                        this.f31924d |= 128;
                    }
                    this.f31932l.addAll(protoBuf$Class.f31908m);
                }
            }
            if (!protoBuf$Class.f31909n.isEmpty()) {
                if (this.f31933m.isEmpty()) {
                    this.f31933m = protoBuf$Class.f31909n;
                    this.f31924d &= -257;
                } else {
                    if ((this.f31924d & 256) != 256) {
                        this.f31933m = new ArrayList(this.f31933m);
                        this.f31924d |= 256;
                    }
                    this.f31933m.addAll(protoBuf$Class.f31909n);
                }
            }
            if (!protoBuf$Class.f31911p.isEmpty()) {
                if (this.f31934n.isEmpty()) {
                    this.f31934n = protoBuf$Class.f31911p;
                    this.f31924d &= -513;
                } else {
                    if ((this.f31924d & 512) != 512) {
                        this.f31934n = new ArrayList(this.f31934n);
                        this.f31924d |= 512;
                    }
                    this.f31934n.addAll(protoBuf$Class.f31911p);
                }
            }
            if (!protoBuf$Class.f31912q.isEmpty()) {
                if (this.f31935o.isEmpty()) {
                    this.f31935o = protoBuf$Class.f31912q;
                    this.f31924d &= -1025;
                } else {
                    if ((this.f31924d & 1024) != 1024) {
                        this.f31935o = new ArrayList(this.f31935o);
                        this.f31924d |= 1024;
                    }
                    this.f31935o.addAll(protoBuf$Class.f31912q);
                }
            }
            if (!protoBuf$Class.f31913r.isEmpty()) {
                if (this.f31936p.isEmpty()) {
                    this.f31936p = protoBuf$Class.f31913r;
                    this.f31924d &= -2049;
                } else {
                    if ((this.f31924d & 2048) != 2048) {
                        this.f31936p = new ArrayList(this.f31936p);
                        this.f31924d |= 2048;
                    }
                    this.f31936p.addAll(protoBuf$Class.f31913r);
                }
            }
            if (!protoBuf$Class.f31914s.isEmpty()) {
                if (this.f31937q.isEmpty()) {
                    this.f31937q = protoBuf$Class.f31914s;
                    this.f31924d &= -4097;
                } else {
                    if ((this.f31924d & 4096) != 4096) {
                        this.f31937q = new ArrayList(this.f31937q);
                        this.f31924d |= 4096;
                    }
                    this.f31937q.addAll(protoBuf$Class.f31914s);
                }
            }
            if (!protoBuf$Class.f31915t.isEmpty()) {
                if (this.f31938r.isEmpty()) {
                    this.f31938r = protoBuf$Class.f31915t;
                    this.f31924d &= -8193;
                } else {
                    if ((this.f31924d & Segment.SIZE) != 8192) {
                        this.f31938r = new ArrayList(this.f31938r);
                        this.f31924d |= Segment.SIZE;
                    }
                    this.f31938r.addAll(protoBuf$Class.f31915t);
                }
            }
            if (!protoBuf$Class.f31916u.isEmpty()) {
                if (this.f31939s.isEmpty()) {
                    this.f31939s = protoBuf$Class.f31916u;
                    this.f31924d &= -16385;
                } else {
                    if ((this.f31924d & Http2.INITIAL_MAX_FRAME_SIZE) != 16384) {
                        this.f31939s = new ArrayList(this.f31939s);
                        this.f31924d |= Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    this.f31939s.addAll(protoBuf$Class.f31916u);
                }
            }
            int i14 = protoBuf$Class.f31898c;
            if ((i14 & 8) == 8) {
                int i15 = protoBuf$Class.f31918w;
                this.f31924d |= RecognitionOptions.TEZ_CODE;
                this.f31940t = i15;
            }
            if ((i14 & 16) == 16) {
                ProtoBuf$Type protoBuf$Type2 = protoBuf$Class.f31919x;
                if ((this.f31924d & 65536) != 65536 || (protoBuf$Type = this.f31941u) == ProtoBuf$Type.f32004t) {
                    this.f31941u = protoBuf$Type2;
                } else {
                    ProtoBuf$Type.b bVarT = ProtoBuf$Type.t(protoBuf$Type);
                    bVarT.q(protoBuf$Type2);
                    this.f31941u = bVarT.p();
                }
                this.f31924d |= 65536;
            }
            if ((protoBuf$Class.f31898c & 32) == 32) {
                int i16 = protoBuf$Class.f31920y;
                this.f31924d |= 131072;
                this.f31942v = i16;
            }
            if (!protoBuf$Class.f31921z.isEmpty()) {
                if (this.f31943w.isEmpty()) {
                    this.f31943w = protoBuf$Class.f31921z;
                    this.f31924d &= -262145;
                } else {
                    if ((this.f31924d & 262144) != 262144) {
                        this.f31943w = new ArrayList(this.f31943w);
                        this.f31924d |= 262144;
                    }
                    this.f31943w.addAll(protoBuf$Class.f31921z);
                }
            }
            if (!protoBuf$Class.f31889B.isEmpty()) {
                if (this.f31944x.isEmpty()) {
                    this.f31944x = protoBuf$Class.f31889B;
                    this.f31924d &= -524289;
                } else {
                    if ((this.f31924d & 524288) != 524288) {
                        this.f31944x = new ArrayList(this.f31944x);
                        this.f31924d |= 524288;
                    }
                    this.f31944x.addAll(protoBuf$Class.f31889B);
                }
            }
            if (!protoBuf$Class.f31890C.isEmpty()) {
                if (this.f31945y.isEmpty()) {
                    this.f31945y = protoBuf$Class.f31890C;
                    this.f31924d &= -1048577;
                } else {
                    if ((this.f31924d & 1048576) != 1048576) {
                        this.f31945y = new ArrayList(this.f31945y);
                        this.f31924d |= 1048576;
                    }
                    this.f31945y.addAll(protoBuf$Class.f31890C);
                }
            }
            if ((protoBuf$Class.f31898c & 64) == 64) {
                j jVar2 = protoBuf$Class.f31892E;
                if ((this.f31924d & 2097152) != 2097152 || (jVar = this.f31946z) == j.f32258g) {
                    this.f31946z = jVar2;
                } else {
                    j.b bVarJ = j.j(jVar);
                    bVarJ.o(jVar2);
                    this.f31946z = bVarJ.n();
                }
                this.f31924d |= 2097152;
            }
            if (!protoBuf$Class.f31893F.isEmpty()) {
                if (this.f31922A.isEmpty()) {
                    this.f31922A = protoBuf$Class.f31893F;
                    this.f31924d &= -4194305;
                } else {
                    if ((this.f31924d & 4194304) != 4194304) {
                        this.f31922A = new ArrayList(this.f31922A);
                        this.f31924d |= 4194304;
                    }
                    this.f31922A.addAll(protoBuf$Class.f31893F);
                }
            }
            if ((protoBuf$Class.f31898c & 128) == 128) {
                l lVar2 = protoBuf$Class.f31894G;
                if ((this.f31924d & 8388608) != 8388608 || (lVar = this.f31923B) == l.f32373e) {
                    this.f31923B = lVar2;
                } else {
                    l.b bVarM = l.b.m();
                    bVarM.o(lVar);
                    bVarM.o(lVar2);
                    this.f31923B = bVarM.n();
                }
                this.f31924d |= 8388608;
            }
            n(protoBuf$Class);
            this.f32467a = this.f32467a.c(protoBuf$Class.f31897b);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0019  */
        public final void r(d dVar, f fVar) throws Throwable {
            ProtoBuf$Class protoBuf$Class = null;
            try {
                try {
                    q((ProtoBuf$Class) ProtoBuf$Class.f31887K.a(dVar, fVar));
                } catch (j e10) {
                    ProtoBuf$Class protoBuf$Class2 = (ProtoBuf$Class) e10.f32485a;
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        protoBuf$Class = protoBuf$Class2;
                        if (protoBuf$Class != null) {
                            q(protoBuf$Class);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (protoBuf$Class != null) {
                    q(protoBuf$Class);
                }
                throw th;
            }
        }
    }

    static {
        ProtoBuf$Class protoBuf$Class = new ProtoBuf$Class(true);
        f31886J = protoBuf$Class;
        protoBuf$Class.r();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private ProtoBuf$Class(d dVar, f fVar) {
        boolean z10;
        this.f31905j = -1;
        this.f31907l = -1;
        this.f31910o = -1;
        this.f31917v = -1;
        this.f31888A = -1;
        this.f31891D = -1;
        this.f31895H = (byte) -1;
        this.f31896I = -1;
        r();
        c.b bVarP = c.p();
        e eVarJ = e.j(bVarP, 1);
        boolean z11 = false;
        int i10 = 0;
        while (!z11) {
            try {
                try {
                    int iO = dVar.o();
                    switch (iO) {
                        case 0:
                            z10 = true;
                            z11 = true;
                            continue;
                        case 8:
                            z10 = true;
                            this.f31898c |= 1;
                            this.f31899d = dVar.g();
                            continue;
                        case 16:
                            if ((i10 & 32) != 32) {
                                this.f31904i = new ArrayList();
                                i10 |= 32;
                            }
                            this.f31904i.add(Integer.valueOf(dVar.g()));
                            break;
                        case 18:
                            int iE = dVar.e(dVar.l());
                            if ((i10 & 32) != 32 && dVar.b() > 0) {
                                this.f31904i = new ArrayList();
                                i10 |= 32;
                            }
                            while (dVar.b() > 0) {
                                this.f31904i.add(Integer.valueOf(dVar.g()));
                            }
                            dVar.d(iE);
                            break;
                        case 24:
                            this.f31898c |= 2;
                            this.f31900e = dVar.g();
                            break;
                        case 32:
                            this.f31898c |= 4;
                            this.f31901f = dVar.g();
                            break;
                        case 42:
                            if ((i10 & 8) != 8) {
                                this.f31902g = new ArrayList();
                                i10 |= 8;
                            }
                            this.f31902g.add((ProtoBuf$TypeParameter) dVar.h(ProtoBuf$TypeParameter.f32053n, fVar));
                            break;
                        case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                            if ((i10 & 16) != 16) {
                                this.f31903h = new ArrayList();
                                i10 |= 16;
                            }
                            this.f31903h.add((ProtoBuf$Type) dVar.h(ProtoBuf$Type.f32005u, fVar));
                            break;
                        case 56:
                            if ((i10 & 64) != 64) {
                                this.f31906k = new ArrayList();
                                i10 |= 64;
                            }
                            this.f31906k.add(Integer.valueOf(dVar.g()));
                            break;
                        case 58:
                            int iE2 = dVar.e(dVar.l());
                            if ((i10 & 64) != 64 && dVar.b() > 0) {
                                this.f31906k = new ArrayList();
                                i10 |= 64;
                            }
                            while (dVar.b() > 0) {
                                this.f31906k.add(Integer.valueOf(dVar.g()));
                            }
                            dVar.d(iE2);
                            break;
                        case 66:
                            if ((i10 & 512) != 512) {
                                this.f31911p = new ArrayList();
                                i10 |= 512;
                            }
                            this.f31911p.add((p174kotlin.reflect.jvm.internal.impl.metadata.a) dVar.h(p174kotlin.reflect.jvm.internal.impl.metadata.a.f32092j, fVar));
                            break;
                        case 74:
                            if ((i10 & 1024) != 1024) {
                                this.f31912q = new ArrayList();
                                i10 |= 1024;
                            }
                            this.f31912q.add((d) dVar.h(d.f32122v, fVar));
                            break;
                        case 82:
                            if ((i10 & 2048) != 2048) {
                                this.f31913r = new ArrayList();
                                i10 |= 2048;
                            }
                            this.f31913r.add((g) dVar.h(g.f32190v, fVar));
                            break;
                        case 90:
                            if ((i10 & 4096) != 4096) {
                                this.f31914s = new ArrayList();
                                i10 |= 4096;
                            }
                            this.f31914s.add((i) dVar.h(i.f32234p, fVar));
                            break;
                        case 106:
                            if ((i10 & Segment.SIZE) != 8192) {
                                this.f31915t = new ArrayList();
                                i10 |= Segment.SIZE;
                            }
                            this.f31915t.add((c) dVar.h(c.f32113h, fVar));
                            break;
                        case 128:
                            if ((i10 & Http2.INITIAL_MAX_FRAME_SIZE) != 16384) {
                                this.f31916u = new ArrayList();
                                i10 |= Http2.INITIAL_MAX_FRAME_SIZE;
                            }
                            this.f31916u.add(Integer.valueOf(dVar.g()));
                            break;
                        case 130:
                            int iE3 = dVar.e(dVar.l());
                            if ((i10 & Http2.INITIAL_MAX_FRAME_SIZE) != 16384 && dVar.b() > 0) {
                                this.f31916u = new ArrayList();
                                i10 |= Http2.INITIAL_MAX_FRAME_SIZE;
                            }
                            while (dVar.b() > 0) {
                                this.f31916u.add(Integer.valueOf(dVar.g()));
                            }
                            dVar.d(iE3);
                            break;
                        case 136:
                            this.f31898c |= 8;
                            this.f31918w = dVar.g();
                            break;
                        case 146:
                            ProtoBuf$Type.b bVarU = (this.f31898c & 16) == 16 ? this.f31919x.c() : null;
                            ProtoBuf$Type protoBuf$Type = (ProtoBuf$Type) dVar.h(ProtoBuf$Type.f32005u, fVar);
                            this.f31919x = protoBuf$Type;
                            if (bVarU != 0) {
                                bVarU.q(protoBuf$Type);
                                this.f31919x = bVarU.p();
                            }
                            this.f31898c |= 16;
                            break;
                        case 152:
                            this.f31898c |= 32;
                            this.f31920y = dVar.g();
                            break;
                        case 162:
                            if ((i10 & 128) != 128) {
                                this.f31908m = new ArrayList();
                                i10 |= 128;
                            }
                            this.f31908m.add((ProtoBuf$Type) dVar.h(ProtoBuf$Type.f32005u, fVar));
                            break;
                        case 168:
                            if ((i10 & 256) != 256) {
                                this.f31909n = new ArrayList();
                                i10 |= 256;
                            }
                            this.f31909n.add(Integer.valueOf(dVar.g()));
                            break;
                        case 170:
                            int iE4 = dVar.e(dVar.l());
                            if ((i10 & 256) != 256 && dVar.b() > 0) {
                                this.f31909n = new ArrayList();
                                i10 |= 256;
                            }
                            while (dVar.b() > 0) {
                                this.f31909n.add(Integer.valueOf(dVar.g()));
                            }
                            dVar.d(iE4);
                            break;
                        case 176:
                            if ((i10 & 262144) != 262144) {
                                this.f31921z = new ArrayList();
                                i10 |= 262144;
                            }
                            this.f31921z.add(Integer.valueOf(dVar.g()));
                            break;
                        case 178:
                            int iE5 = dVar.e(dVar.l());
                            if ((i10 & 262144) != 262144 && dVar.b() > 0) {
                                this.f31921z = new ArrayList();
                                i10 |= 262144;
                            }
                            while (dVar.b() > 0) {
                                this.f31921z.add(Integer.valueOf(dVar.g()));
                            }
                            dVar.d(iE5);
                            break;
                        case 186:
                            if ((i10 & 524288) != 524288) {
                                this.f31889B = new ArrayList();
                                i10 |= 524288;
                            }
                            this.f31889B.add((ProtoBuf$Type) dVar.h(ProtoBuf$Type.f32005u, fVar));
                            break;
                        case 192:
                            if ((i10 & 1048576) != 1048576) {
                                this.f31890C = new ArrayList();
                                i10 |= 1048576;
                            }
                            this.f31890C.add(Integer.valueOf(dVar.g()));
                            break;
                        case 194:
                            int iE6 = dVar.e(dVar.l());
                            if ((i10 & 1048576) != 1048576 && dVar.b() > 0) {
                                this.f31890C = new ArrayList();
                                i10 |= 1048576;
                            }
                            while (dVar.b() > 0) {
                                this.f31890C.add(Integer.valueOf(dVar.g()));
                            }
                            dVar.d(iE6);
                            break;
                        case 242:
                            j.b bVarK = (this.f31898c & 64) == 64 ? this.f31892E.k() : null;
                            j jVar = (j) dVar.h(j.f32259h, fVar);
                            this.f31892E = jVar;
                            if (bVarK != 0) {
                                bVarK.o(jVar);
                                this.f31892E = bVarK.n();
                            }
                            this.f31898c |= 64;
                            break;
                        case 248:
                            if ((i10 & 4194304) != 4194304) {
                                this.f31893F = new ArrayList();
                                i10 |= 4194304;
                            }
                            this.f31893F.add(Integer.valueOf(dVar.g()));
                            break;
                        case 250:
                            int iE7 = dVar.e(dVar.l());
                            if ((i10 & 4194304) != 4194304 && dVar.b() > 0) {
                                this.f31893F = new ArrayList();
                                i10 |= 4194304;
                            }
                            while (dVar.b() > 0) {
                                this.f31893F.add(Integer.valueOf(dVar.g()));
                            }
                            dVar.d(iE7);
                            break;
                        case 258:
                            l.b bVarJ = (this.f31898c & 128) == 128 ? this.f31894G.j() : null;
                            l lVar = (l) dVar.h(l.f32374f, fVar);
                            this.f31894G = lVar;
                            if (bVarJ != 0) {
                                bVarJ.o(lVar);
                                this.f31894G = bVarJ.n();
                            }
                            this.f31898c |= 128;
                            break;
                        default:
                            if (!p(dVar, eVarJ, fVar, iO)) {
                                z11 = true;
                            }
                            break;
                    }
                    z10 = true;
                } catch (Throwable th) {
                    if ((i10 & 32) == 32) {
                        this.f31904i = Collections.unmodifiableList(this.f31904i);
                    }
                    if ((i10 & 8) == 8) {
                        this.f31902g = Collections.unmodifiableList(this.f31902g);
                    }
                    if ((i10 & 16) == 16) {
                        this.f31903h = Collections.unmodifiableList(this.f31903h);
                    }
                    if ((i10 & 64) == 64) {
                        this.f31906k = Collections.unmodifiableList(this.f31906k);
                    }
                    if ((i10 & 512) == 512) {
                        this.f31911p = Collections.unmodifiableList(this.f31911p);
                    }
                    if ((i10 & 1024) == 1024) {
                        this.f31912q = Collections.unmodifiableList(this.f31912q);
                    }
                    if ((i10 & 2048) == 2048) {
                        this.f31913r = Collections.unmodifiableList(this.f31913r);
                    }
                    if ((i10 & 4096) == 4096) {
                        this.f31914s = Collections.unmodifiableList(this.f31914s);
                    }
                    if ((i10 & Segment.SIZE) == 8192) {
                        this.f31915t = Collections.unmodifiableList(this.f31915t);
                    }
                    if ((i10 & Http2.INITIAL_MAX_FRAME_SIZE) == 16384) {
                        this.f31916u = Collections.unmodifiableList(this.f31916u);
                    }
                    if ((i10 & 128) == 128) {
                        this.f31908m = Collections.unmodifiableList(this.f31908m);
                    }
                    if ((i10 & 256) == 256) {
                        this.f31909n = Collections.unmodifiableList(this.f31909n);
                    }
                    if ((i10 & 262144) == 262144) {
                        this.f31921z = Collections.unmodifiableList(this.f31921z);
                    }
                    if ((i10 & 524288) == 524288) {
                        this.f31889B = Collections.unmodifiableList(this.f31889B);
                    }
                    if ((i10 & 1048576) == 1048576) {
                        this.f31890C = Collections.unmodifiableList(this.f31890C);
                    }
                    if ((i10 & 4194304) == 4194304) {
                        this.f31893F = Collections.unmodifiableList(this.f31893F);
                    }
                    try {
                        eVarJ.i();
                    } catch (IOException unused) {
                    } finally {
                        this.f31897b = bVarP.c();
                    }
                    n();
                    throw th;
                }
            } catch (j e10) {
                e10.f32485a = this;
                throw e10;
            } catch (IOException e11) {
                j jVar2 = new j(e11.getMessage());
                jVar2.f32485a = this;
                throw jVar2;
            }
        }
        if ((i10 & 32) == 32) {
            this.f31904i = Collections.unmodifiableList(this.f31904i);
        }
        if ((i10 & 8) == 8) {
            this.f31902g = Collections.unmodifiableList(this.f31902g);
        }
        if ((i10 & 16) == 16) {
            this.f31903h = Collections.unmodifiableList(this.f31903h);
        }
        if ((i10 & 64) == 64) {
            this.f31906k = Collections.unmodifiableList(this.f31906k);
        }
        if ((i10 & 512) == 512) {
            this.f31911p = Collections.unmodifiableList(this.f31911p);
        }
        if ((i10 & 1024) == 1024) {
            this.f31912q = Collections.unmodifiableList(this.f31912q);
        }
        if ((i10 & 2048) == 2048) {
            this.f31913r = Collections.unmodifiableList(this.f31913r);
        }
        if ((i10 & 4096) == 4096) {
            this.f31914s = Collections.unmodifiableList(this.f31914s);
        }
        if ((i10 & Segment.SIZE) == 8192) {
            this.f31915t = Collections.unmodifiableList(this.f31915t);
        }
        if ((i10 & Http2.INITIAL_MAX_FRAME_SIZE) == 16384) {
            this.f31916u = Collections.unmodifiableList(this.f31916u);
        }
        if ((i10 & 128) == 128) {
            this.f31908m = Collections.unmodifiableList(this.f31908m);
        }
        if ((i10 & 256) == 256) {
            this.f31909n = Collections.unmodifiableList(this.f31909n);
        }
        if ((i10 & 262144) == 262144) {
            this.f31921z = Collections.unmodifiableList(this.f31921z);
        }
        if ((i10 & 524288) == 524288) {
            this.f31889B = Collections.unmodifiableList(this.f31889B);
        }
        if ((i10 & 1048576) == 1048576) {
            this.f31890C = Collections.unmodifiableList(this.f31890C);
        }
        if ((i10 & 4194304) == 4194304) {
            this.f31893F = Collections.unmodifiableList(this.f31893F);
        }
        try {
            eVarJ.i();
        } catch (IOException unused2) {
        } finally {
            this.f31897b = bVarP.c();
        }
        n();
    }

    private ProtoBuf$Class(h.c<ProtoBuf$Class, ?> cVar) {
        super(cVar);
        this.f31905j = -1;
        this.f31907l = -1;
        this.f31910o = -1;
        this.f31917v = -1;
        this.f31888A = -1;
        this.f31891D = -1;
        this.f31895H = (byte) -1;
        this.f31896I = -1;
        this.f31897b = cVar.f32467a;
    }

    private ProtoBuf$Class(boolean z10) {
        this.f31905j = -1;
        this.f31907l = -1;
        this.f31910o = -1;
        this.f31917v = -1;
        this.f31888A = -1;
        this.f31891D = -1;
        this.f31895H = (byte) -1;
        this.f31896I = -1;
        this.f31897b = c.f32436a;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.q
    public final boolean a() {
        byte b10 = this.f31895H;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        if ((this.f31898c & 2) != 2) {
            this.f31895H = (byte) 0;
            return false;
        }
        for (int i10 = 0; i10 < this.f31902g.size(); i10++) {
            if (!this.f31902g.get(i10).a()) {
                this.f31895H = (byte) 0;
                return false;
            }
        }
        for (int i11 = 0; i11 < this.f31903h.size(); i11++) {
            if (!this.f31903h.get(i11).a()) {
                this.f31895H = (byte) 0;
                return false;
            }
        }
        for (int i12 = 0; i12 < this.f31908m.size(); i12++) {
            if (!this.f31908m.get(i12).a()) {
                this.f31895H = (byte) 0;
                return false;
            }
        }
        for (int i13 = 0; i13 < this.f31911p.size(); i13++) {
            if (!this.f31911p.get(i13).a()) {
                this.f31895H = (byte) 0;
                return false;
            }
        }
        for (int i14 = 0; i14 < this.f31912q.size(); i14++) {
            if (!this.f31912q.get(i14).a()) {
                this.f31895H = (byte) 0;
                return false;
            }
        }
        for (int i15 = 0; i15 < this.f31913r.size(); i15++) {
            if (!this.f31913r.get(i15).a()) {
                this.f31895H = (byte) 0;
                return false;
            }
        }
        for (int i16 = 0; i16 < this.f31914s.size(); i16++) {
            if (!this.f31914s.get(i16).a()) {
                this.f31895H = (byte) 0;
                return false;
            }
        }
        for (int i17 = 0; i17 < this.f31915t.size(); i17++) {
            if (!this.f31915t.get(i17).a()) {
                this.f31895H = (byte) 0;
                return false;
            }
        }
        if ((this.f31898c & 16) == 16 && !this.f31919x.a()) {
            this.f31895H = (byte) 0;
            return false;
        }
        for (int i18 = 0; i18 < this.f31889B.size(); i18++) {
            if (!this.f31889B.get(i18).a()) {
                this.f31895H = (byte) 0;
                return false;
            }
        }
        if ((this.f31898c & 64) == 64 && !this.f31892E.a()) {
            this.f31895H = (byte) 0;
            return false;
        }
        if (j()) {
            this.f31895H = (byte) 1;
            return true;
        }
        this.f31895H = (byte) 0;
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
        int i10 = this.f31896I;
        if (i10 != -1) {
            return i10;
        }
        int iB = (this.f31898c & 1) == 1 ? e.b(1, this.f31899d) : 0;
        int iC = 0;
        for (int i11 = 0; i11 < this.f31904i.size(); i11++) {
            iC += e.c(this.f31904i.get(i11).intValue());
        }
        int iD = iB + iC;
        if (!this.f31904i.isEmpty()) {
            iD = iD + 1 + e.c(iC);
        }
        this.f31905j = iC;
        if ((this.f31898c & 2) == 2) {
            iD += e.b(3, this.f31900e);
        }
        if ((this.f31898c & 4) == 4) {
            iD += e.b(4, this.f31901f);
        }
        for (int i12 = 0; i12 < this.f31902g.size(); i12++) {
            iD += e.d(5, this.f31902g.get(i12));
        }
        for (int i13 = 0; i13 < this.f31903h.size(); i13++) {
            iD += e.d(6, this.f31903h.get(i13));
        }
        int iC2 = 0;
        for (int i14 = 0; i14 < this.f31906k.size(); i14++) {
            iC2 += e.c(this.f31906k.get(i14).intValue());
        }
        int iD2 = iD + iC2;
        if (!this.f31906k.isEmpty()) {
            iD2 = iD2 + 1 + e.c(iC2);
        }
        this.f31907l = iC2;
        for (int i15 = 0; i15 < this.f31911p.size(); i15++) {
            iD2 += e.d(8, this.f31911p.get(i15));
        }
        for (int i16 = 0; i16 < this.f31912q.size(); i16++) {
            iD2 += e.d(9, this.f31912q.get(i16));
        }
        for (int i17 = 0; i17 < this.f31913r.size(); i17++) {
            iD2 += e.d(10, this.f31913r.get(i17));
        }
        for (int i18 = 0; i18 < this.f31914s.size(); i18++) {
            iD2 += e.d(11, this.f31914s.get(i18));
        }
        for (int i19 = 0; i19 < this.f31915t.size(); i19++) {
            iD2 += e.d(13, this.f31915t.get(i19));
        }
        int iC3 = 0;
        for (int i20 = 0; i20 < this.f31916u.size(); i20++) {
            iC3 += e.c(this.f31916u.get(i20).intValue());
        }
        int iD3 = iD2 + iC3;
        if (!this.f31916u.isEmpty()) {
            iD3 = iD3 + 2 + e.c(iC3);
        }
        this.f31917v = iC3;
        if ((this.f31898c & 8) == 8) {
            iD3 += e.b(17, this.f31918w);
        }
        if ((this.f31898c & 16) == 16) {
            iD3 += e.d(18, this.f31919x);
        }
        if ((this.f31898c & 32) == 32) {
            iD3 += e.b(19, this.f31920y);
        }
        for (int i21 = 0; i21 < this.f31908m.size(); i21++) {
            iD3 += e.d(20, this.f31908m.get(i21));
        }
        int iC4 = 0;
        for (int i22 = 0; i22 < this.f31909n.size(); i22++) {
            iC4 += e.c(this.f31909n.get(i22).intValue());
        }
        int iC5 = iD3 + iC4;
        if (!this.f31909n.isEmpty()) {
            iC5 = iC5 + 2 + e.c(iC4);
        }
        this.f31910o = iC4;
        int iC6 = 0;
        for (int i23 = 0; i23 < this.f31921z.size(); i23++) {
            iC6 += e.c(this.f31921z.get(i23).intValue());
        }
        int iD4 = iC5 + iC6;
        if (!this.f31921z.isEmpty()) {
            iD4 = iD4 + 2 + e.c(iC6);
        }
        this.f31888A = iC6;
        for (int i24 = 0; i24 < this.f31889B.size(); i24++) {
            iD4 += e.d(23, this.f31889B.get(i24));
        }
        int iC7 = 0;
        for (int i25 = 0; i25 < this.f31890C.size(); i25++) {
            iC7 += e.c(this.f31890C.get(i25).intValue());
        }
        int iD5 = iD4 + iC7;
        if (!this.f31890C.isEmpty()) {
            iD5 = iD5 + 2 + e.c(iC7);
        }
        this.f31891D = iC7;
        if ((this.f31898c & 64) == 64) {
            iD5 += e.d(30, this.f31892E);
        }
        int iC8 = 0;
        for (int i26 = 0; i26 < this.f31893F.size(); i26++) {
            iC8 += e.c(this.f31893F.get(i26).intValue());
        }
        int size = (this.f31893F.size() * 2) + iD5 + iC8;
        if ((this.f31898c & 128) == 128) {
            size += e.d(32, this.f31894G);
        }
        int size2 = this.f31897b.size() + k() + size;
        this.f31896I = size2;
        return size2;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.p
    public final p.a f() {
        return b.o();
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.q
    public final p g() {
        return f31886J;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.p
    public final void h(e eVar) {
        d();
        h.d<MessageType>.a aVarO = o();
        if ((this.f31898c & 1) == 1) {
            eVar.m(1, this.f31899d);
        }
        if (this.f31904i.size() > 0) {
            eVar.v(18);
            eVar.v(this.f31905j);
        }
        for (int i10 = 0; i10 < this.f31904i.size(); i10++) {
            eVar.n(this.f31904i.get(i10).intValue());
        }
        if ((this.f31898c & 2) == 2) {
            eVar.m(3, this.f31900e);
        }
        if ((this.f31898c & 4) == 4) {
            eVar.m(4, this.f31901f);
        }
        for (int i11 = 0; i11 < this.f31902g.size(); i11++) {
            eVar.o(5, this.f31902g.get(i11));
        }
        for (int i12 = 0; i12 < this.f31903h.size(); i12++) {
            eVar.o(6, this.f31903h.get(i12));
        }
        if (this.f31906k.size() > 0) {
            eVar.v(58);
            eVar.v(this.f31907l);
        }
        for (int i13 = 0; i13 < this.f31906k.size(); i13++) {
            eVar.n(this.f31906k.get(i13).intValue());
        }
        for (int i14 = 0; i14 < this.f31911p.size(); i14++) {
            eVar.o(8, this.f31911p.get(i14));
        }
        for (int i15 = 0; i15 < this.f31912q.size(); i15++) {
            eVar.o(9, this.f31912q.get(i15));
        }
        for (int i16 = 0; i16 < this.f31913r.size(); i16++) {
            eVar.o(10, this.f31913r.get(i16));
        }
        for (int i17 = 0; i17 < this.f31914s.size(); i17++) {
            eVar.o(11, this.f31914s.get(i17));
        }
        for (int i18 = 0; i18 < this.f31915t.size(); i18++) {
            eVar.o(13, this.f31915t.get(i18));
        }
        if (this.f31916u.size() > 0) {
            eVar.v(130);
            eVar.v(this.f31917v);
        }
        for (int i19 = 0; i19 < this.f31916u.size(); i19++) {
            eVar.n(this.f31916u.get(i19).intValue());
        }
        if ((this.f31898c & 8) == 8) {
            eVar.m(17, this.f31918w);
        }
        if ((this.f31898c & 16) == 16) {
            eVar.o(18, this.f31919x);
        }
        if ((this.f31898c & 32) == 32) {
            eVar.m(19, this.f31920y);
        }
        for (int i20 = 0; i20 < this.f31908m.size(); i20++) {
            eVar.o(20, this.f31908m.get(i20));
        }
        if (this.f31909n.size() > 0) {
            eVar.v(170);
            eVar.v(this.f31910o);
        }
        for (int i21 = 0; i21 < this.f31909n.size(); i21++) {
            eVar.n(this.f31909n.get(i21).intValue());
        }
        if (this.f31921z.size() > 0) {
            eVar.v(178);
            eVar.v(this.f31888A);
        }
        for (int i22 = 0; i22 < this.f31921z.size(); i22++) {
            eVar.n(this.f31921z.get(i22).intValue());
        }
        for (int i23 = 0; i23 < this.f31889B.size(); i23++) {
            eVar.o(23, this.f31889B.get(i23));
        }
        if (this.f31890C.size() > 0) {
            eVar.v(194);
            eVar.v(this.f31891D);
        }
        for (int i24 = 0; i24 < this.f31890C.size(); i24++) {
            eVar.n(this.f31890C.get(i24).intValue());
        }
        if ((this.f31898c & 64) == 64) {
            eVar.o(30, this.f31892E);
        }
        for (int i25 = 0; i25 < this.f31893F.size(); i25++) {
            eVar.m(31, this.f31893F.get(i25).intValue());
        }
        if ((this.f31898c & 128) == 128) {
            eVar.o(32, this.f31894G);
        }
        aVarO.a(19000, eVar);
        eVar.r(this.f31897b);
    }

    public final void r() {
        this.f31899d = 6;
        this.f31900e = 0;
        this.f31901f = 0;
        this.f31902g = Collections.emptyList();
        this.f31903h = Collections.emptyList();
        this.f31904i = Collections.emptyList();
        this.f31906k = Collections.emptyList();
        this.f31908m = Collections.emptyList();
        this.f31909n = Collections.emptyList();
        this.f31911p = Collections.emptyList();
        this.f31912q = Collections.emptyList();
        this.f31913r = Collections.emptyList();
        this.f31914s = Collections.emptyList();
        this.f31915t = Collections.emptyList();
        this.f31916u = Collections.emptyList();
        this.f31918w = 0;
        this.f31919x = ProtoBuf$Type.f32004t;
        this.f31920y = 0;
        this.f31921z = Collections.emptyList();
        this.f31889B = Collections.emptyList();
        this.f31890C = Collections.emptyList();
        this.f31892E = j.f32258g;
        this.f31893F = Collections.emptyList();
        this.f31894G = l.f32373e;
    }
}
