package com.onesignal.core;

import B9.g;
import Ca.l;
import Ca.p;
import Ca.q;
import Ha.i;
import T9.d;
import X9.B;
import com.onesignal.common.threading.C2641c;
import com.onesignal.core.internal.device.IDeviceService;
import com.onesignal.core.internal.gesture.DeviceGestureDetector;
import org.jetbrains.annotations.NotNull;
import p155jc.h;
import p168k9.f;
import p174kotlin.Metadata;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;
import p215n9.e;
import p263q9.n;
import p390y9.c;

/* JADX INFO: compiled from: CoreModule.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/onesignal/core/CoreModule;", "Lj9/a;", "<init>", "()V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class CoreModule implements p152j9.a {

    /* JADX INFO: compiled from: CoreModule.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lk9/a;", "it", "Lcom/onesignal/core/internal/application/impl/a;", "invoke", "(Lk9/a;)Lcom/onesignal/core/internal/application/impl/a;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<p168k9.a, com.onesignal.core.internal.application.impl.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f25752a = new a();

        public a() {
            super(1);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final com.onesignal.core.internal.application.impl.a invoke(p168k9.a aVar) {
            p168k9.a it = aVar;
            Intrinsics.checkNotNullParameter(it, "it");
            com.onesignal.core.internal.application.impl.a.f25769m.getClass();
            com.onesignal.core.internal.application.impl.a aVar2 = com.onesignal.core.internal.application.impl.a.f25770n;
            return aVar2 == null ? new com.onesignal.core.internal.application.impl.a() : aVar2;
        }
    }

    /* JADX INFO: compiled from: CoreModule.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lk9/a;", "provider", "LCa/l;", "invoke", "(Lk9/a;)LCa/l;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<p168k9.a, l> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f25753a = new b();

        public b() {
            super(1);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final l invoke(p168k9.a aVar) {
            p168k9.a provider = aVar;
            Intrinsics.checkNotNullParameter(provider, "provider");
            p406z9.b bVar = (p406z9.b) provider.g(p406z9.b.class);
            p pVar = p.f1022a;
            h flags = new h(bVar, 1);
            d logger = new d();
            pVar.getClass();
            Intrinsics.checkNotNullParameter(flags, "flags");
            Intrinsics.checkNotNullParameter(logger, "logger");
            return new q(flags, logger, 0, 0, null, 28, null);
        }
    }

    @Override // p152j9.a
    public final void a(@NotNull p168k9.b builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        f fVarB = builder.b(K9.a.class);
        fVarB.a(J9.a.class);
        fVarB.a(M9.b.class);
        p183l7.h.k(builder, g.class, B9.h.class, B9.a.class, A9.b.class);
        builder.a(a.f25752a).a(e.class);
        builder.b(c.class).a(IDeviceService.class);
        p183l7.h.k(builder, p390y9.d.class, p374x9.b.class, p390y9.b.class, p374x9.a.class);
        p183l7.h.k(builder, O9.a.class, N9.a.class, p359w9.b.class, p343v9.c.class);
        p183l7.h.k(builder, p390y9.f.class, p374x9.c.class, p311t9.b.class, p311t9.b.class);
        f fVarB2 = builder.b(p406z9.a.class);
        fVarB2.a(p406z9.b.class);
        fVarB2.a(M9.b.class);
        builder.b(n.class).a(p247p9.c.class);
        builder.b(p263q9.a.class).a(p247p9.b.class);
        p183l7.h.k(builder, p327u9.a.class, M9.b.class, p327u9.b.class, M9.b.class);
        p183l7.h.k(builder, C2641c.class, M9.b.class, Qb.c.class, Qb.c.class);
        f fVarB3 = builder.b(p327u9.d.class);
        fVarB3.a(p327u9.d.class);
        fVarB3.a(M9.b.class);
        builder.b(F9.a.class).a(F9.a.class);
        f fVarB4 = builder.b(F9.b.class);
        fVarB4.a(E9.c.class);
        fVarB4.a(M9.b.class);
        builder.b(F9.n.class).a(M9.b.class);
        f fVarB5 = builder.b(I9.g.class);
        fVarB5.a(I9.g.class);
        fVarB5.a(H9.f.class);
        builder.b(D9.a.class).a(C9.a.class);
        f fVarB6 = builder.b(p295s9.a.class);
        fVarB6.a(p279r9.a.class);
        fVarB6.a(M9.b.class);
        builder.b(DeviceGestureDetector.class).a(M9.b.class);
        p183l7.h.k(builder, L9.a.class, M9.b.class, R9.f.class, M9.b.class);
        builder.a(b.f25753a).a(l.class);
        builder.b(Ka.b.class).a(i.class);
        builder.b(B.class).a(W9.d.class);
        builder.b(p296sa.c.class).a(p280ra.a.class);
    }
}
