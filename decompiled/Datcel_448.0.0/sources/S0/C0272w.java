package S0;

import C0.C0024q;
import androidx.media3.exoplayer.dash.DashMediaSource$Factory;
import androidx.media3.exoplayer.hls.HlsMediaSource$Factory;
import androidx.media3.exoplayer.rtsp.RtspMediaSource$Factory;
import androidx.media3.exoplayer.smoothstreaming.SsMediaSource$Factory;
import com.google.android.gms.common.api.internal.C0542a;
import com.google.android.gms.common.api.internal.C0548g;
import com.google.android.gms.common.internal.InterfaceC0569d;
import java.util.HashMap;
import java.util.Objects;
import p7.C1073K;
import u3.C1283b;

/* renamed from: S0.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0272w implements InterfaceC0569d {

    /* renamed from: a, reason: collision with root package name */
    public boolean f6185a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f6186b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f6187c;

    /* renamed from: d, reason: collision with root package name */
    public Object f6188d;

    /* renamed from: e, reason: collision with root package name */
    public Object f6189e;

    /* renamed from: f, reason: collision with root package name */
    public Object f6190f;

    public C0272w(C0548g c0548g, com.google.android.gms.common.api.g gVar, C0542a c0542a) {
        Objects.requireNonNull(c0548g);
        this.f6190f = c0548g;
        this.f6188d = null;
        this.f6189e = null;
        this.f6185a = false;
        this.f6186b = gVar;
        this.f6187c = c0542a;
    }

    @Override // com.google.android.gms.common.internal.InterfaceC0569d
    public void a(C1283b c1283b) {
        ((C0548g) this.f6190f).f10056A.post(new com.google.android.gms.common.api.internal.T(this, c1283b));
    }

    public w4.h b(int i9) {
        w4.h hVar;
        w4.h hVar2;
        HashMap hashMap = (HashMap) this.f6187c;
        w4.h hVar3 = (w4.h) hashMap.get(Integer.valueOf(i9));
        if (hVar3 != null) {
            return hVar3;
        }
        final A0.l lVar = (A0.l) this.f6189e;
        lVar.getClass();
        if (i9 == 0) {
            final Class asSubclass = DashMediaSource$Factory.class.asSubclass(I.class);
            final int i10 = 0;
            hVar = new w4.h() { // from class: S0.v
                @Override // w4.h
                public final Object get() {
                    switch (i10) {
                        case 0:
                            return C0273x.e((Class) asSubclass, lVar);
                        case 1:
                            return C0273x.e((Class) asSubclass, lVar);
                        case 2:
                            return C0273x.e((Class) asSubclass, lVar);
                        default:
                            return new b0(lVar, (a1.o) ((C0272w) asSubclass).f6186b);
                    }
                }
            };
        } else if (i9 == 1) {
            final Class asSubclass2 = SsMediaSource$Factory.class.asSubclass(I.class);
            final int i11 = 1;
            hVar = new w4.h() { // from class: S0.v
                @Override // w4.h
                public final Object get() {
                    switch (i11) {
                        case 0:
                            return C0273x.e((Class) asSubclass2, lVar);
                        case 1:
                            return C0273x.e((Class) asSubclass2, lVar);
                        case 2:
                            return C0273x.e((Class) asSubclass2, lVar);
                        default:
                            return new b0(lVar, (a1.o) ((C0272w) asSubclass2).f6186b);
                    }
                }
            };
        } else {
            if (i9 != 2) {
                if (i9 == 3) {
                    hVar2 = new C0024q(RtspMediaSource$Factory.class.asSubclass(I.class), 4);
                } else {
                    if (i9 != 4) {
                        throw new IllegalArgumentException(h.e.i(i9, "Unrecognized contentType: "));
                    }
                    final int i12 = 3;
                    hVar2 = new w4.h() { // from class: S0.v
                        @Override // w4.h
                        public final Object get() {
                            switch (i12) {
                                case 0:
                                    return C0273x.e((Class) this, lVar);
                                case 1:
                                    return C0273x.e((Class) this, lVar);
                                case 2:
                                    return C0273x.e((Class) this, lVar);
                                default:
                                    return new b0(lVar, (a1.o) ((C0272w) this).f6186b);
                            }
                        }
                    };
                }
                hashMap.put(Integer.valueOf(i9), hVar2);
                return hVar2;
            }
            final Class asSubclass3 = HlsMediaSource$Factory.class.asSubclass(I.class);
            final int i13 = 2;
            hVar = new w4.h() { // from class: S0.v
                @Override // w4.h
                public final Object get() {
                    switch (i13) {
                        case 0:
                            return C0273x.e((Class) asSubclass3, lVar);
                        case 1:
                            return C0273x.e((Class) asSubclass3, lVar);
                        case 2:
                            return C0273x.e((Class) asSubclass3, lVar);
                        default:
                            return new b0(lVar, (a1.o) ((C0272w) asSubclass3).f6186b);
                    }
                }
            };
        }
        hVar2 = hVar;
        hashMap.put(Integer.valueOf(i9), hVar2);
        return hVar2;
    }

    public void c(C1283b c1283b) {
        com.google.android.gms.common.api.internal.A a2 = (com.google.android.gms.common.api.internal.A) ((C0548g) this.f6190f).f10067w.get((C0542a) this.f6187c);
        if (a2 != null) {
            a2.n(c1283b);
        }
    }

    public C0272w(a1.o oVar, C1073K c1073k) {
        this.f6186b = oVar;
        this.f6190f = c1073k;
        this.f6187c = new HashMap();
        this.f6188d = new HashMap();
        this.f6185a = true;
    }
}
