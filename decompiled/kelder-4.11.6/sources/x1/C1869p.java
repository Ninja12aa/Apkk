package x1;

import X2.AbstractC0323t;
import android.app.Activity;
import c5.InterfaceC0765t;
import java.util.List;

/* renamed from: x1.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1869p extends K4.h implements R4.p {

    /* renamed from: S, reason: collision with root package name */
    public int f12553S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ C1873u f12554T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ boolean f12555U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ io.flutter.plugins.firebase.analytics.b f12556V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1869p(C1873u c1873u, boolean z2, io.flutter.plugins.firebase.analytics.b bVar, I4.f fVar) {
        super(2, fVar);
        this.f12554T = c1873u;
        this.f12555U = z2;
        this.f12556V = bVar;
    }

    @Override // K4.a
    public final I4.f create(Object obj, I4.f fVar) {
        return new C1869p(this.f12554T, this.f12555U, this.f12556V, fVar);
    }

    @Override // R4.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C1869p) create((InterfaceC0765t) obj, (I4.f) obj2)).invokeSuspend(F4.p.f1660a);
    }

    @Override // K4.a
    public final Object invokeSuspend(Object obj) {
        J4.a aVar = J4.a.f2168S;
        int i5 = this.f12553S;
        if (i5 == 0) {
            AbstractC0323t.b(obj);
            C1873u c1873u = this.f12554T;
            Activity activity = c1873u.f12574U;
            kotlin.jvm.internal.l.c(activity);
            List e6 = G4.l.e("android.permission.RECORD_AUDIO");
            io.flutter.plugins.webviewflutter.E e7 = new io.flutter.plugins.webviewflutter.E(1, c1873u, this.f12556V, this.f12555U);
            this.f12553S = 1;
            if (c1873u.f12579Z.b(activity, e6, 570, e7, this) == aVar) {
                return aVar;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0323t.b(obj);
        }
        return F4.p.f1660a;
    }
}
