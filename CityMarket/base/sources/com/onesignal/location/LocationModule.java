package com.onesignal.location;

import N5.h;
import com.onesignal.common.AndroidUtils;
import com.onesignal.core.internal.device.IDeviceService;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;
import p215n9.e;
import p360wa.b;
import p391ya.f;
import p391ya.g;

/* JADX INFO: compiled from: LocationModule.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/onesignal/location/LocationModule;", "Lj9/a;", "<init>", "()V", "com.onesignal.location"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class LocationModule implements p152j9.a {

    /* JADX INFO: compiled from: LocationModule.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lk9/a;", "it", "Lxa/a;", "invoke", "(Lk9/a;)Lxa/a;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<p168k9.a, p375xa.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f25907a = new a();

        public a() {
            super(1);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final p375xa.a invoke(p168k9.a aVar) {
            boolean zOpaqueHasClass;
            p168k9.a it = aVar;
            Intrinsics.checkNotNullParameter(it, "it");
            IDeviceService iDeviceService = (IDeviceService) it.g(IDeviceService.class);
            if (iDeviceService.e()) {
                b.f36885a.getClass();
                try {
                    zOpaqueHasClass = AndroidUtils.f25600a.opaqueHasClass(h.class);
                } catch (NoClassDefFoundError unused) {
                    zOpaqueHasClass = false;
                }
                if (zOpaqueHasClass) {
                    return new p391ya.b((e) it.g(e.class), (g) it.g(g.class));
                }
            }
            if (iDeviceService.h()) {
                b.f36885a.getClass();
                if (b.a()) {
                    return new f((e) it.g(e.class));
                }
            }
            return new p391ya.h();
        }
    }

    @Override // p152j9.a
    public final void a(@NotNull p168k9.b builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        p168k9.f fVarB = builder.b(p407za.b.class);
        fVarB.a(p407za.b.class);
        fVarB.a(M9.b.class);
        builder.b(p391ya.a.class).a(g.class);
        builder.a(a.f25907a).a(p375xa.a.class);
        builder.b(Ba.a.class).a(Aa.a.class);
        p183l7.h.k(builder, p344va.a.class, p328ua.a.class, p312ta.a.class, p279r9.b.class);
        p168k9.f fVarB2 = builder.b(p296sa.a.class);
        fVarB2.a(p280ra.a.class);
        fVarB2.a(M9.b.class);
    }
}
