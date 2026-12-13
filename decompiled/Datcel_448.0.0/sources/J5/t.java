package J5;

import android.content.Context;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.FirebaseMessagingRegistrar;
import java.util.concurrent.Executor;
import z5.C1562c;
import z5.C1563d;

/* loaded from: classes.dex */
public final /* synthetic */ class t implements Z4.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3949a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Z4.p f3950b;

    public /* synthetic */ t(Z4.p pVar, int i9) {
        this.f3949a = i9;
        this.f3950b = pVar;
    }

    @Override // Z4.c
    public final Object i(Z4.r rVar) {
        FirebaseMessaging lambda$getComponents$0;
        switch (this.f3949a) {
            case 0:
                lambda$getComponents$0 = FirebaseMessagingRegistrar.lambda$getComponents$0(this.f3950b, rVar);
                return lambda$getComponents$0;
            default:
                return new C1562c((Context) rVar.a(Context.class), ((Q4.i) rVar.a(Q4.i.class)).h(), rVar.g(Z4.p.a(C1563d.class)), rVar.d(L5.b.class), (Executor) rVar.f(this.f3950b));
        }
    }
}
