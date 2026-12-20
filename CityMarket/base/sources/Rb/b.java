package Rb;

import Yb.d;
import Yb.e;
import com.onesignal.user.internal.subscriptions.SubscriptionType;
import java.util.Iterator;
import kotlin.SynchronizedLazyImpl;
import kotlin.m;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: RecoverConfigPushSubscription.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"LRb/b;", "LRb/a;", "Lt9/b;", "_configModelStore", "LYb/e;", "_subscriptionModelStore", "<init>", "(Lt9/b;LYb/e;)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class b extends Rb.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final p311t9.b f6530a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final e f6531b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f6532c;

    /* JADX INFO: compiled from: RecoverConfigPushSubscription.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LYb/d;", "invoke", "()LYb/d;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class a extends Lambda implements Function0<d> {
        public a() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final d invoke() {
            Object next;
            Iterator it = b.this.f6531b.u().iterator();
            while (it.hasNext()) {
                next = it.next();
                if (((d) next).getType() == SubscriptionType.PUSH) {
                    return (d) next;
                }
            }
            next = null;
            return (d) next;
        }
    }

    public b(@NotNull p311t9.b _configModelStore, @NotNull e _subscriptionModelStore) {
        Intrinsics.checkNotNullParameter(_configModelStore, "_configModelStore");
        Intrinsics.checkNotNullParameter(_subscriptionModelStore, "_subscriptionModelStore");
        this.f6530a = _configModelStore;
        this.f6531b = _subscriptionModelStore;
        this.f6532c = m.b(new a());
    }

    @Override // Rb.a
    public final boolean a() {
        return this.f6530a.f().getPushSubscriptionId() == null && ((d) this.f6532c.getValue()) != null;
    }

    @Override // Rb.a
    public final void b() {
        p311t9.a aVarF = this.f6530a.f();
        d dVar = (d) this.f6532c.getValue();
        aVarF.h0(dVar != null ? dVar.getId() : null);
    }
}
