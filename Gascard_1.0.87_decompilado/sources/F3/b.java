package F3;

import android.content.Context;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.FirebaseMessagingRegistrar;
import java.util.concurrent.Executor;
import l3.q;
import w3.r;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class b implements w3.c {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f981H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ r f982L;

    public /* synthetic */ b(r rVar, int i6) {
        this.f981H = i6;
        this.f982L = rVar;
    }

    @Override // w3.c
    public final Object j(q qVar) {
        FirebaseMessaging lambda$getComponents$0;
        switch (this.f981H) {
            case 0:
                return new e((Context) qVar.a(Context.class), ((t3.f) qVar.a(t3.f.class)).f(), qVar.e(r.a(f.class)), qVar.d(Q3.b.class), (Executor) qVar.f(this.f982L));
            default:
                lambda$getComponents$0 = FirebaseMessagingRegistrar.lambda$getComponents$0(this.f982L, qVar);
                return lambda$getComponents$0;
        }
    }
}
