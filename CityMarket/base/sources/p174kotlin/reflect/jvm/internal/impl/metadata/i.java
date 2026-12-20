package p174kotlin.reflect.jvm.internal.impl.metadata;

import com.appsflyer.attribution.RequestError;
import com.google.mlkit.common.MlKitException;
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
import p174kotlin.reflect.jvm.internal.impl.protobuf.j;
import p174kotlin.reflect.jvm.internal.impl.protobuf.p;
import p174kotlin.reflect.jvm.internal.impl.protobuf.v;

/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes3.dex */
public final class i extends h.d<i> {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final i f32233o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final a f32234p = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f32235b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f32236c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f32237d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f32238e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List<ProtoBuf$TypeParameter> f32239f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ProtoBuf$Type f32240g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f32241h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ProtoBuf$Type f32242i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f32243j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public List<ProtoBuf$Annotation> f32244k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public List<Integer> f32245l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public byte f32246m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f32247n;

    /* JADX INFO: compiled from: ProtoBuf.java */
    public static class a extends p174kotlin.reflect.jvm.internal.impl.protobuf.b<i> {
        @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.r
        public final Object a(d dVar, f fVar) {
            return new i(dVar, fVar);
        }
    }

    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends h.c<i, b> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f32248d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f32250f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public ProtoBuf$Type f32252h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f32253i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public ProtoBuf$Type f32254j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f32255k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public List<ProtoBuf$Annotation> f32256l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public List<Integer> f32257m;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f32249e = 6;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public List<ProtoBuf$TypeParameter> f32251g = Collections.emptyList();

        private b() {
            ProtoBuf$Type protoBuf$Type = ProtoBuf$Type.f32004t;
            this.f32252h = protoBuf$Type;
            this.f32254j = protoBuf$Type;
            this.f32256l = Collections.emptyList();
            this.f32257m = Collections.emptyList();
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
            i iVarP = p();
            if (iVarP.a()) {
                return iVarP;
            }
            throw new v(iVarP);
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
            q((i) hVar);
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.c
        /* JADX INFO: renamed from: m */
        public final h.c i() {
            b bVar = new b();
            bVar.q(p());
            return bVar;
        }

        public final i p() {
            i iVar = new i(this);
            int i10 = this.f32248d;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            iVar.f32237d = this.f32249e;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            iVar.f32238e = this.f32250f;
            if ((i10 & 4) == 4) {
                this.f32251g = Collections.unmodifiableList(this.f32251g);
                this.f32248d &= -5;
            }
            iVar.f32239f = this.f32251g;
            if ((i10 & 8) == 8) {
                i11 |= 4;
            }
            iVar.f32240g = this.f32252h;
            if ((i10 & 16) == 16) {
                i11 |= 8;
            }
            iVar.f32241h = this.f32253i;
            if ((i10 & 32) == 32) {
                i11 |= 16;
            }
            iVar.f32242i = this.f32254j;
            if ((i10 & 64) == 64) {
                i11 |= 32;
            }
            iVar.f32243j = this.f32255k;
            if ((this.f32248d & 128) == 128) {
                this.f32256l = Collections.unmodifiableList(this.f32256l);
                this.f32248d &= -129;
            }
            iVar.f32244k = this.f32256l;
            if ((this.f32248d & 256) == 256) {
                this.f32257m = Collections.unmodifiableList(this.f32257m);
                this.f32248d &= -257;
            }
            iVar.f32245l = this.f32257m;
            iVar.f32236c = i11;
            return iVar;
        }

        public final void q(i iVar) {
            ProtoBuf$Type protoBuf$Type;
            ProtoBuf$Type protoBuf$Type2;
            if (iVar == i.f32233o) {
                return;
            }
            int i10 = iVar.f32236c;
            if ((i10 & 1) == 1) {
                int i11 = iVar.f32237d;
                this.f32248d = 1 | this.f32248d;
                this.f32249e = i11;
            }
            if ((i10 & 2) == 2) {
                int i12 = iVar.f32238e;
                this.f32248d = 2 | this.f32248d;
                this.f32250f = i12;
            }
            if (!iVar.f32239f.isEmpty()) {
                if (this.f32251g.isEmpty()) {
                    this.f32251g = iVar.f32239f;
                    this.f32248d &= -5;
                } else {
                    if ((this.f32248d & 4) != 4) {
                        this.f32251g = new ArrayList(this.f32251g);
                        this.f32248d |= 4;
                    }
                    this.f32251g.addAll(iVar.f32239f);
                }
            }
            if ((iVar.f32236c & 4) == 4) {
                ProtoBuf$Type protoBuf$Type3 = iVar.f32240g;
                if ((this.f32248d & 8) != 8 || (protoBuf$Type2 = this.f32252h) == ProtoBuf$Type.f32004t) {
                    this.f32252h = protoBuf$Type3;
                } else {
                    ProtoBuf$Type.b bVarT = ProtoBuf$Type.t(protoBuf$Type2);
                    bVarT.q(protoBuf$Type3);
                    this.f32252h = bVarT.p();
                }
                this.f32248d |= 8;
            }
            int i13 = iVar.f32236c;
            if ((i13 & 8) == 8) {
                int i14 = iVar.f32241h;
                this.f32248d |= 16;
                this.f32253i = i14;
            }
            if ((i13 & 16) == 16) {
                ProtoBuf$Type protoBuf$Type4 = iVar.f32242i;
                if ((this.f32248d & 32) != 32 || (protoBuf$Type = this.f32254j) == ProtoBuf$Type.f32004t) {
                    this.f32254j = protoBuf$Type4;
                } else {
                    ProtoBuf$Type.b bVarT2 = ProtoBuf$Type.t(protoBuf$Type);
                    bVarT2.q(protoBuf$Type4);
                    this.f32254j = bVarT2.p();
                }
                this.f32248d |= 32;
            }
            if ((iVar.f32236c & 32) == 32) {
                int i15 = iVar.f32243j;
                this.f32248d |= 64;
                this.f32255k = i15;
            }
            if (!iVar.f32244k.isEmpty()) {
                if (this.f32256l.isEmpty()) {
                    this.f32256l = iVar.f32244k;
                    this.f32248d &= -129;
                } else {
                    if ((this.f32248d & 128) != 128) {
                        this.f32256l = new ArrayList(this.f32256l);
                        this.f32248d |= 128;
                    }
                    this.f32256l.addAll(iVar.f32244k);
                }
            }
            if (!iVar.f32245l.isEmpty()) {
                if (this.f32257m.isEmpty()) {
                    this.f32257m = iVar.f32245l;
                    this.f32248d &= -257;
                } else {
                    if ((this.f32248d & 256) != 256) {
                        this.f32257m = new ArrayList(this.f32257m);
                        this.f32248d |= 256;
                    }
                    this.f32257m.addAll(iVar.f32245l);
                }
            }
            n(iVar);
            this.f32467a = this.f32467a.c(iVar.f32235b);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0019  */
        public final void r(d dVar, f fVar) throws Throwable {
            i iVar = null;
            try {
                try {
                    q((i) i.f32234p.a(dVar, fVar));
                } catch (j e10) {
                    i iVar2 = (i) e10.f32485a;
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        iVar = iVar2;
                        if (iVar != null) {
                            q(iVar);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (iVar != null) {
                    q(iVar);
                }
                throw th;
            }
        }
    }

    static {
        i iVar = new i(true);
        f32233o = iVar;
        iVar.r();
    }

    private i(d dVar, f fVar) {
        this.f32246m = (byte) -1;
        this.f32247n = -1;
        r();
        c.b bVarP = c.p();
        e eVarJ = e.j(bVarP, 1);
        boolean z10 = false;
        int i10 = 0;
        while (!z10) {
            try {
                try {
                    int iO = dVar.o();
                    ProtoBuf$Type.b bVarT = null;
                    switch (iO) {
                        case 0:
                            break;
                        case 8:
                            this.f32236c |= 1;
                            this.f32237d = dVar.l();
                            continue;
                        case 16:
                            this.f32236c |= 2;
                            this.f32238e = dVar.l();
                            continue;
                        case 26:
                            if ((i10 & 4) != 4) {
                                this.f32239f = new ArrayList();
                                i10 |= 4;
                            }
                            this.f32239f.add((ProtoBuf$TypeParameter) dVar.h(ProtoBuf$TypeParameter.f32053n, fVar));
                            continue;
                        case Build.API_LEVELS.API_34 /* 34 */:
                            if ((this.f32236c & 4) == 4) {
                                ProtoBuf$Type protoBuf$Type = this.f32240g;
                                protoBuf$Type.getClass();
                                bVarT = ProtoBuf$Type.t(protoBuf$Type);
                            }
                            ProtoBuf$Type protoBuf$Type2 = (ProtoBuf$Type) dVar.h(ProtoBuf$Type.f32005u, fVar);
                            this.f32240g = protoBuf$Type2;
                            if (bVarT != null) {
                                bVarT.q(protoBuf$Type2);
                                this.f32240g = bVarT.p();
                            }
                            this.f32236c |= 4;
                            continue;
                        case RequestError.NETWORK_FAILURE /* 40 */:
                            this.f32236c |= 8;
                            this.f32241h = dVar.l();
                            continue;
                        case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                            if ((this.f32236c & 16) == 16) {
                                ProtoBuf$Type protoBuf$Type3 = this.f32242i;
                                protoBuf$Type3.getClass();
                                bVarT = ProtoBuf$Type.t(protoBuf$Type3);
                            }
                            ProtoBuf$Type protoBuf$Type4 = (ProtoBuf$Type) dVar.h(ProtoBuf$Type.f32005u, fVar);
                            this.f32242i = protoBuf$Type4;
                            if (bVarT != null) {
                                bVarT.q(protoBuf$Type4);
                                this.f32242i = bVarT.p();
                            }
                            this.f32236c |= 16;
                            continue;
                        case 56:
                            this.f32236c |= 32;
                            this.f32243j = dVar.l();
                            continue;
                        case 66:
                            if ((i10 & 128) != 128) {
                                this.f32244k = new ArrayList();
                                i10 |= 128;
                            }
                            this.f32244k.add((ProtoBuf$Annotation) dVar.h(ProtoBuf$Annotation.f31836h, fVar));
                            continue;
                        case 248:
                            if ((i10 & 256) != 256) {
                                this.f32245l = new ArrayList();
                                i10 |= 256;
                            }
                            this.f32245l.add(Integer.valueOf(dVar.l()));
                            continue;
                        case 250:
                            int iE = dVar.e(dVar.l());
                            if ((i10 & 256) != 256 && dVar.b() > 0) {
                                this.f32245l = new ArrayList();
                                i10 |= 256;
                            }
                            while (dVar.b() > 0) {
                                this.f32245l.add(Integer.valueOf(dVar.l()));
                            }
                            dVar.d(iE);
                            continue;
                        default:
                            if (!p(dVar, eVarJ, fVar, iO)) {
                                break;
                            }
                            break;
                    }
                    z10 = true;
                } catch (Throwable th) {
                    if ((i10 & 4) == 4) {
                        this.f32239f = Collections.unmodifiableList(this.f32239f);
                    }
                    if ((i10 & 128) == 128) {
                        this.f32244k = Collections.unmodifiableList(this.f32244k);
                    }
                    if ((i10 & 256) == 256) {
                        this.f32245l = Collections.unmodifiableList(this.f32245l);
                    }
                    try {
                        eVarJ.i();
                    } catch (IOException unused) {
                    } finally {
                        this.f32235b = bVarP.c();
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
        if ((i10 & 4) == 4) {
            this.f32239f = Collections.unmodifiableList(this.f32239f);
        }
        if ((i10 & 128) == 128) {
            this.f32244k = Collections.unmodifiableList(this.f32244k);
        }
        if ((i10 & 256) == 256) {
            this.f32245l = Collections.unmodifiableList(this.f32245l);
        }
        try {
            eVarJ.i();
        } catch (IOException unused2) {
        } finally {
            this.f32235b = bVarP.c();
        }
        n();
    }

    private i(h.c<i, ?> cVar) {
        super(cVar);
        this.f32246m = (byte) -1;
        this.f32247n = -1;
        this.f32235b = cVar.f32467a;
    }

    private i(boolean z10) {
        this.f32246m = (byte) -1;
        this.f32247n = -1;
        this.f32235b = c.f32436a;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.q
    public final boolean a() {
        byte b10 = this.f32246m;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        if ((this.f32236c & 2) != 2) {
            this.f32246m = (byte) 0;
            return false;
        }
        for (int i10 = 0; i10 < this.f32239f.size(); i10++) {
            if (!this.f32239f.get(i10).a()) {
                this.f32246m = (byte) 0;
                return false;
            }
        }
        if ((this.f32236c & 4) == 4 && !this.f32240g.a()) {
            this.f32246m = (byte) 0;
            return false;
        }
        if ((this.f32236c & 16) == 16 && !this.f32242i.a()) {
            this.f32246m = (byte) 0;
            return false;
        }
        for (int i11 = 0; i11 < this.f32244k.size(); i11++) {
            if (!this.f32244k.get(i11).a()) {
                this.f32246m = (byte) 0;
                return false;
            }
        }
        if (j()) {
            this.f32246m = (byte) 1;
            return true;
        }
        this.f32246m = (byte) 0;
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
        int i10 = this.f32247n;
        if (i10 != -1) {
            return i10;
        }
        int iB = (this.f32236c & 1) == 1 ? e.b(1, this.f32237d) : 0;
        if ((this.f32236c & 2) == 2) {
            iB += e.b(2, this.f32238e);
        }
        for (int i11 = 0; i11 < this.f32239f.size(); i11++) {
            iB += e.d(3, this.f32239f.get(i11));
        }
        if ((this.f32236c & 4) == 4) {
            iB += e.d(4, this.f32240g);
        }
        if ((this.f32236c & 8) == 8) {
            iB += e.b(5, this.f32241h);
        }
        if ((this.f32236c & 16) == 16) {
            iB += e.d(6, this.f32242i);
        }
        if ((this.f32236c & 32) == 32) {
            iB += e.b(7, this.f32243j);
        }
        for (int i12 = 0; i12 < this.f32244k.size(); i12++) {
            iB += e.d(8, this.f32244k.get(i12));
        }
        int iC = 0;
        for (int i13 = 0; i13 < this.f32245l.size(); i13++) {
            iC += e.c(this.f32245l.get(i13).intValue());
        }
        int size = this.f32235b.size() + k() + (this.f32245l.size() * 2) + iB + iC;
        this.f32247n = size;
        return size;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.p
    public final p.a f() {
        return b.o();
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.q
    public final p g() {
        return f32233o;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.p
    public final void h(e eVar) {
        d();
        h.d<MessageType>.a aVarO = o();
        if ((this.f32236c & 1) == 1) {
            eVar.m(1, this.f32237d);
        }
        if ((this.f32236c & 2) == 2) {
            eVar.m(2, this.f32238e);
        }
        for (int i10 = 0; i10 < this.f32239f.size(); i10++) {
            eVar.o(3, this.f32239f.get(i10));
        }
        if ((this.f32236c & 4) == 4) {
            eVar.o(4, this.f32240g);
        }
        if ((this.f32236c & 8) == 8) {
            eVar.m(5, this.f32241h);
        }
        if ((this.f32236c & 16) == 16) {
            eVar.o(6, this.f32242i);
        }
        if ((this.f32236c & 32) == 32) {
            eVar.m(7, this.f32243j);
        }
        for (int i11 = 0; i11 < this.f32244k.size(); i11++) {
            eVar.o(8, this.f32244k.get(i11));
        }
        for (int i12 = 0; i12 < this.f32245l.size(); i12++) {
            eVar.m(31, this.f32245l.get(i12).intValue());
        }
        aVarO.a(MlKitException.CODE_SCANNER_UNAVAILABLE, eVar);
        eVar.r(this.f32235b);
    }

    public final void r() {
        this.f32237d = 6;
        this.f32238e = 0;
        this.f32239f = Collections.emptyList();
        ProtoBuf$Type protoBuf$Type = ProtoBuf$Type.f32004t;
        this.f32240g = protoBuf$Type;
        this.f32241h = 0;
        this.f32242i = protoBuf$Type;
        this.f32243j = 0;
        this.f32244k = Collections.emptyList();
        this.f32245l = Collections.emptyList();
    }
}
