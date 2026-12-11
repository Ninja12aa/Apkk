package x1;

import X2.AbstractC0323t;
import Y2.S4;
import android.app.Activity;
import c5.InterfaceC0765t;
import io.flutter.plugin.common.BasicMessageChannel;
import java.util.List;

/* renamed from: x1.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1868o extends K4.h implements R4.p {

    /* renamed from: S, reason: collision with root package name */
    public int f12548S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ C1873u f12549T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ List f12550U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ L f12551V;

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ io.flutter.plugins.firebase.analytics.b f12552W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1868o(C1873u c1873u, List list, L l6, io.flutter.plugins.firebase.analytics.b bVar, I4.f fVar) {
        super(2, fVar);
        this.f12549T = c1873u;
        this.f12550U = list;
        this.f12551V = l6;
        this.f12552W = bVar;
    }

    @Override // K4.a
    public final I4.f create(Object obj, I4.f fVar) {
        return new C1868o(this.f12549T, this.f12550U, this.f12551V, this.f12552W, fVar);
    }

    @Override // R4.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C1868o) create((InterfaceC0765t) obj, (I4.f) obj2)).invokeSuspend(F4.p.f1660a);
    }

    @Override // K4.a
    public final Object invokeSuspend(Object obj) {
        J4.a aVar = J4.a.f2168S;
        int i5 = this.f12548S;
        if (i5 == 0) {
            AbstractC0323t.b(obj);
            final C1873u c1873u = this.f12549T;
            Activity activity = c1873u.f12574U;
            kotlin.jvm.internal.l.c(activity);
            List list = this.f12550U;
            c1873u.f12579Z.getClass();
            boolean a3 = D.a(activity, list);
            final io.flutter.plugins.firebase.analytics.b bVar = this.f12552W;
            final L l6 = this.f12551V;
            if (a3) {
                c1873u.f12581b0 = l6;
                Boolean bool = Boolean.TRUE;
                Throwable a6 = F4.j.a(bool);
                BasicMessageChannel.Reply reply = bVar.f10063T;
                if (a6 != null) {
                    reply.reply(S4.a(a6));
                } else {
                    reply.reply(G4.l.e(bool));
                }
            } else {
                Activity activity2 = c1873u.f12574U;
                kotlin.jvm.internal.l.c(activity2);
                R4.l lVar = new R4.l() { // from class: x1.n
                    @Override // R4.l
                    public final Object invoke(Object obj2) {
                        if (!((List) obj2).isEmpty()) {
                            C1873u.this.f12581b0 = l6;
                        }
                        Boolean valueOf = Boolean.valueOf(!r3.isEmpty());
                        io.flutter.plugins.firebase.analytics.b bVar2 = bVar;
                        Throwable a7 = F4.j.a(valueOf);
                        BasicMessageChannel.Reply reply2 = bVar2.f10063T;
                        if (a7 != null) {
                            reply2.reply(S4.a(a7));
                        } else {
                            reply2.reply(G4.l.e(valueOf));
                        }
                        return F4.p.f1660a;
                    }
                };
                this.f12548S = 1;
                if (c1873u.f12579Z.b(activity2, list, 560, lVar, this) == aVar) {
                    return aVar;
                }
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
