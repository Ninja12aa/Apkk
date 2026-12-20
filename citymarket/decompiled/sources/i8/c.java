package i8;

import aa.k;
import android.hardware.Camera;
import com.google.firebase.messaging.Constants;
import ia.t;
import ia.v;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import m8.g;
import n9.n;
import o9.b0;
import o9.p;
import z9.l;

/* loaded from: classes3.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private final List f29350a;

    /* renamed from: b, reason: collision with root package name */
    private l f29351b;

    /* renamed from: c, reason: collision with root package name */
    private t f29352c;

    /* renamed from: d, reason: collision with root package name */
    private e8.a f29353d;

    /* renamed from: e, reason: collision with root package name */
    private final l8.b f29354e;

    /* renamed from: f, reason: collision with root package name */
    private final j8.a f29355f;

    /* renamed from: g, reason: collision with root package name */
    private final g f29356g;

    /* renamed from: h, reason: collision with root package name */
    private final x8.a f29357h;

    /* renamed from: i, reason: collision with root package name */
    private final d8.a f29358i;

    static final class a extends t9.d {

        /* renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f29359d;

        /* renamed from: e, reason: collision with root package name */
        int f29360e;

        /* renamed from: g, reason: collision with root package name */
        Object f29362g;

        /* renamed from: h, reason: collision with root package name */
        Object f29363h;

        /* renamed from: i, reason: collision with root package name */
        Object f29364i;

        a(r9.d dVar) {
            super(dVar);
        }

        @Override // t9.a
        public final Object f(Object obj) {
            this.f29359d = obj;
            this.f29360e |= Integer.MIN_VALUE;
            return c.c(c.this, null, this);
        }
    }

    public c(l8.b bVar, j8.a aVar, g gVar, x8.a aVar2, x8.d dVar, d8.a aVar3, int i10, e8.a aVar4, l lVar) {
        ea.d i11;
        k.g(bVar, "logger");
        k.g(aVar, Constants.ScionAnalytics.MessageType.DISPLAY_NOTIFICATION);
        k.g(gVar, "scaleType");
        k.g(aVar2, "cameraRenderer");
        k.g(aVar3, "executor");
        k.g(aVar4, "initialConfiguration");
        k.g(lVar, "initialLensPositionSelector");
        this.f29354e = bVar;
        this.f29355f = aVar;
        this.f29356g = gVar;
        this.f29357h = aVar2;
        this.f29358i = aVar3;
        i11 = ea.g.i(0, i10);
        ArrayList arrayList = new ArrayList(p.p(i11, 10));
        Iterator it = i11.iterator();
        while (it.hasNext()) {
            arrayList.add(new i8.a(h(), c8.a.a(((b0) it).a())));
        }
        this.f29350a = arrayList;
        this.f29351b = lVar;
        this.f29352c = v.b(null, 1, null);
        this.f29353d = e8.a.f27353k.a();
        n(lVar);
        this.f29353d = aVar4;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static /* synthetic */ Object c(c cVar, i8.a aVar, r9.d dVar) {
        a aVar2;
        Object c10;
        int i10;
        e8.a aVar3;
        if (dVar instanceof a) {
            aVar2 = (a) dVar;
            int i11 = aVar2.f29360e;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                aVar2.f29360e = i11 - Integer.MIN_VALUE;
                Object obj = aVar2.f29359d;
                c10 = s9.d.c();
                i10 = aVar2.f29360e;
                if (i10 == 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    aVar3 = (e8.a) aVar2.f29364i;
                    if (obj instanceof n.b) {
                        throw ((n.b) obj).f31756a;
                    }
                } else {
                    if (obj instanceof n.b) {
                        throw ((n.b) obj).f31756a;
                    }
                    e8.a aVar4 = cVar.f29353d;
                    aVar2.f29362g = cVar;
                    aVar2.f29363h = aVar;
                    aVar2.f29364i = aVar4;
                    aVar2.f29360e = 1;
                    Object c11 = aVar.c(aVar2);
                    if (c11 == c10) {
                        return c10;
                    }
                    obj = c11;
                    aVar3 = aVar4;
                }
                return q8.a.a((a8.a) obj, aVar3);
            }
        }
        aVar2 = cVar.new a(dVar);
        Object obj2 = aVar2.f29359d;
        c10 = s9.d.c();
        i10 = aVar2.f29360e;
        if (i10 == 0) {
        }
        return q8.a.a((a8.a) obj2, aVar3);
    }

    public void a() {
        this.f29352c = v.b(null, 1, null);
    }

    public Object b(i8.a aVar, r9.d dVar) {
        return c(this, aVar, dVar);
    }

    public x8.a d() {
        return this.f29357h;
    }

    public final d8.a e() {
        return this.f29358i;
    }

    public final x8.d f() {
        return null;
    }

    public l g() {
        return this.f29353d.g();
    }

    public l8.b h() {
        return this.f29354e;
    }

    public g i() {
        return this.f29356g;
    }

    public k8.a j() {
        return this.f29355f.a();
    }

    public i8.a k() {
        try {
            return (i8.a) this.f29352c.f();
        } catch (IllegalStateException unused) {
            throw new IllegalStateException("Camera has not started!");
        }
    }

    public boolean l() {
        return this.f29352c.O();
    }

    public void m() {
        h().a();
        i8.a a10 = d.a(this.f29350a, this.f29351b);
        if (a10 != null) {
            this.f29352c.F(a10);
        } else {
            this.f29352c.r(new h8.e());
        }
    }

    public void n(l lVar) {
        k.g(lVar, "newLensPosition");
        h().a();
        this.f29351b = lVar;
    }

    public /* synthetic */ c(l8.b bVar, j8.a aVar, g gVar, x8.a aVar2, x8.d dVar, d8.a aVar3, int i10, e8.a aVar4, l lVar, int i11, aa.g gVar2) {
        this(bVar, aVar, gVar, aVar2, dVar, aVar3, (i11 & 64) != 0 ? Camera.getNumberOfCameras() : i10, aVar4, lVar);
    }
}
