package com.onesignal.notifications;

import Oa.c;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.onesignal.core.internal.device.IDeviceService;
import com.onesignal.notifications.internal.generation.impl.NotificationGenerationWorkManager;
import com.onesignal.notifications.internal.ingress.j;
import com.onesignal.notifications.internal.receivereceipt.impl.ReceiveReceiptWorkManager;
import com.onesignal.notifications.internal.restoration.impl.NotificationRestoreWorkManager;
import org.jetbrains.annotations.NotNull;
import p043cb.d;
import p043cb.g;
import p174kotlin.Metadata;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;
import p183l7.h;
import p186lb.f;
import p215n9.e;
import p297sb.A;
import p297sb.D;
import p297sb.i;
import p297sb.l;
import p297sb.m;
import p297sb.s;

/* JADX INFO: compiled from: NotificationsModule.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/onesignal/notifications/NotificationsModule;", "Lj9/a;", "<init>", "()V", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class NotificationsModule implements p152j9.a {

    /* JADX INFO: compiled from: NotificationsModule.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lk9/a;", "it", "LLa/a;", "invoke", "(Lk9/a;)LLa/a;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<p168k9.a, La.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f25909a = new a();

        public a() {
            super(1);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final La.a invoke(p168k9.a aVar) {
            p168k9.a it = aVar;
            Intrinsics.checkNotNullParameter(it, "it");
            Ma.a.f4690g.getClass();
            try {
                Ma.a.f4691h = FirebaseAnalytics.class;
                return new Ma.a((e) it.g(e.class), (p311t9.b) it.g(p311t9.b.class), (N9.a) it.g(N9.a.class));
            } catch (ClassNotFoundException unused) {
                return new Ma.b();
            }
        }
    }

    /* JADX INFO: compiled from: NotificationsModule.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lk9/a;", "it", "", "invoke", "(Lk9/a;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<p168k9.a, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f25910a = new b();

        public b() {
            super(1);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Object invoke(p168k9.a aVar) {
            Object a10;
            p168k9.a it = aVar;
            Intrinsics.checkNotNullParameter(it, "it");
            IDeviceService iDeviceService = (IDeviceService) it.g(IDeviceService.class);
            if (iDeviceService.c()) {
                return new m((e) it.g(e.class));
            }
            if (!iDeviceService.e()) {
                a10 = new A(iDeviceService, (e) it.g(e.class));
            } else {
                if (!iDeviceService.a()) {
                    return new D();
                }
                a10 = new s((p311t9.b) it.g(p311t9.b.class), (e) it.g(e.class), (i) it.g(i.class), iDeviceService);
            }
            return a10;
        }
    }

    @Override // p152j9.a
    public final void a(@NotNull p168k9.b builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.b(c.class).a(Na.a.class);
        builder.b(NotificationRestoreWorkManager.class).a(p313tb.b.class);
        builder.b(p011ab.a.class).a(Za.a.class);
        h.k(builder, Qa.a.class, Pa.a.class, p011ab.b.class, Za.b.class);
        h.k(builder, NotificationGenerationWorkManager.class, p059db.b.class, Va.a.class, Ua.a.class);
        h.k(builder, Xa.a.class, Wa.a.class, p138ib.c.class, p122hb.a.class);
        h.k(builder, d.class, p027bb.b.class, g.class, p027bb.c.class);
        h.k(builder, p043cb.b.class, p027bb.a.class, p075eb.a.class, p059db.a.class);
        h.k(builder, p329ub.a.class, p313tb.a.class, p361wb.e.class, p345vb.a.class);
        h.k(builder, f.class, p170kb.a.class, p186lb.h.class, p170kb.b.class);
        builder.b(p217nb.b.class).a(p201mb.b.class);
        p168k9.f fVarB = builder.b(p106gb.a.class);
        fVarB.a(p090fb.b.class);
        fVarB.a(Ka.a.class);
        builder.a(a.f25909a).a(La.a.class);
        p168k9.e eVarA = builder.a(b.f25910a);
        eVarA.a(p281rb.a.class);
        eVarA.a(l.class);
        builder.b(i.class).a(i.class);
        builder.b(p233ob.b.class).a(p233ob.a.class);
        h.k(builder, ReceiveReceiptWorkManager.class, p249pb.b.class, p265qb.b.class, p249pb.a.class);
        h.k(builder, p154jb.a.class, M9.b.class, j.class, M9.b.class);
        builder.b(Ka.h.class).a(Ha.i.class);
    }
}
