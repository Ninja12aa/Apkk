package Zb;

import Ib.h;
import Ib.i;
import Ib.j;
import Ib.k;
import android.content.Context;
import android.os.Build;
import com.onesignal.common.AndroidUtils;
import com.onesignal.debug.LogLevel;
import com.onesignal.user.internal.subscriptions.SubscriptionStatus;
import com.onesignal.user.internal.subscriptions.SubscriptionType;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p028bc.f;
import p028bc.g;
import p041c9.l;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;
import p215n9.e;

/* JADX INFO: compiled from: SubscriptionManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\u00020\u0004B\u001f\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"LZb/a;", "LYb/b;", "Li9/c;", "LYb/d;", "LFb/a;", "Ln9/e;", "_applicationService", "LFb/b;", "_sessionService", "LYb/e;", "_subscriptionModelStore", "<init>", "(Ln9/e;LFb/b;LYb/e;)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class a implements Yb.b, p136i9.c<Yb.d>, Fb.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final e f10313a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Fb.b f10314b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Yb.e f10315c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final p104g9.b<Yb.a> f10316d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public Yb.c f10317e;

    /* JADX INFO: renamed from: Zb.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SubscriptionManager.kt */
    public /* synthetic */ class C0143a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f10318a;

        static {
            int[] iArr = new int[SubscriptionType.values().length];
            try {
                iArr[SubscriptionType.SMS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SubscriptionType.EMAIL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SubscriptionType.PUSH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f10318a = iArr;
        }
    }

    /* JADX INFO: compiled from: SubscriptionManager.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LYb/a;", "it", "", "invoke", "(LYb/a;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<Yb.a, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p028bc.e f10319a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(p028bc.e eVar) {
            super(1);
            this.f10319a = eVar;
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Unit invoke(Yb.a aVar) {
            Yb.a it = aVar;
            Intrinsics.checkNotNullParameter(it, "it");
            it.A(this.f10319a);
            return Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: SubscriptionManager.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lbc/c;", "it", "", "invoke", "(Lbc/c;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<p028bc.c, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p028bc.e f10320a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(p028bc.e eVar) {
            super(1);
            this.f10320a = eVar;
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Unit invoke(p028bc.c cVar) {
            p028bc.c it = cVar;
            Intrinsics.checkNotNullParameter(it, "it");
            h hVar = (h) this.f10320a;
            g gVar = hVar.f3175c;
            g gVar2 = new g(hVar.getId(), hVar.f3176a.getAddress(), hVar.f());
            hVar.f3175c = gVar2;
            it.b(new f(gVar, gVar2));
            return Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: SubscriptionManager.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LYb/a;", "it", "", "invoke", "(LYb/a;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<Yb.a, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p028bc.e f10321a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p136i9.h f10322b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(p028bc.e eVar, p136i9.h hVar) {
            super(1);
            this.f10321a = eVar;
            this.f10322b = hVar;
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Unit invoke(Yb.a aVar) {
            Yb.a it = aVar;
            Intrinsics.checkNotNullParameter(it, "it");
            it.f(this.f10321a, this.f10322b);
            return Unit.f31176a;
        }
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to Zb.a for r1v1 'this'  java.lang.Object
        	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
        	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
        	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    public a(@org.jetbrains.annotations.NotNull p215n9.e r2, @org.jetbrains.annotations.NotNull Fb.b r3, @org.jetbrains.annotations.NotNull Yb.e r4) {
        /*
            r1 = this;
            java.lang.String r0 = "_applicationService"
            p174kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "_sessionService"
            p174kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "_subscriptionModelStore"
            p174kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            r1.<init>()
            r1.f10313a = r2
            r1.f10314b = r3
            r1.f10315c = r4
            g9.b r2 = new g9.b
            r2.<init>()
            r1.f10316d = r2
            Yb.c r2 = new Yb.c
            kotlin.collections.z r3 = p174kotlin.collections.EmptyList.f31207a
            Ib.k r0 = new Ib.k
            r0.<init>()
            r2.<init>(r3, r0)
            r1.f10317e = r2
            java.util.Collection r2 = r4.u()
            java.util.Iterator r2 = r2.iterator()
        L35:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L45
            java.lang.Object r3 = r2.next()
            Yb.d r3 = (Yb.d) r3
            r1.H(r3)
            goto L35
        L45:
            Yb.e r2 = r1.f10315c
            r2.getClass()
            java.lang.String r3 = "handler"
            p174kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r3)
            g9.b<i9.c<TModel extends i9.g>> r2 = r2.f28822c
            r2.q(r1)
            Fb.b r2 = r1.f10314b
            r2.q(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Zb.a.<init>(n9.e, Fb.b, Yb.e):void");
    }

    @Override // Yb.b
    public final void C(@NotNull String sms) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(sms, "sms");
        f(SubscriptionType.SMS, sms, null);
    }

    @Override // p136i9.c
    public final void D(p136i9.g gVar, String tag) {
        Yb.d model = (Yb.d) gVar;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(tag, "tag");
        H(model);
    }

    @Override // Yb.b
    @NotNull
    /* JADX INFO: renamed from: E, reason: from getter */
    public final Yb.c getF10317e() {
        return this.f10317e;
    }

    public final void H(Yb.d dVar) {
        p028bc.e iVar;
        int i10 = C0143a.f10318a[dVar.getType().ordinal()];
        if (i10 == 1) {
            iVar = new i(dVar);
        } else if (i10 == 2) {
            iVar = new Ib.c(dVar);
        } else {
            if (i10 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            iVar = new h(dVar);
        }
        ArrayList arrayListJ0 = CollectionsKt.j0(this.f10317e.f10122a);
        if (dVar.getType() == SubscriptionType.PUSH) {
            p028bc.b bVarA = this.f10317e.a();
            Intrinsics.d(bVarA, "null cannot be cast to non-null type com.onesignal.user.internal.PushSubscription");
            h hVar = (h) bVarA;
            p104g9.b<p028bc.c> bVar = ((h) iVar).f3174b;
            p104g9.b<p028bc.c> from = hVar.f3174b;
            bVar.getClass();
            Intrinsics.checkNotNullParameter(from, "from");
            synchronized (bVar.f27543a) {
                try {
                    Iterator<p028bc.c> it = from.f27543a.iterator();
                    while (it.hasNext()) {
                        bVar.q(it.next());
                    }
                    Unit unit = Unit.f31176a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            arrayListJ0.remove(hVar);
        }
        arrayListJ0.add(iVar);
        Yb.c cVar = new Yb.c(arrayListJ0, new k());
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.f10317e = cVar;
        this.f10316d.a(new b(iVar));
    }

    public final void I(p028bc.e eVar) {
        S9.a.f(LogLevel.DEBUG, "SubscriptionManager.removeSubscription(subscription: " + eVar + ')');
        this.f10315c.x(eVar.getId(), "NORMAL");
    }

    @Override // p136i9.c
    public final void a(@NotNull p136i9.h args, @NotNull String tag) {
        Object next;
        p028bc.e eVar;
        p136i9.g gVar;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Iterator<T> it = this.f10317e.f10122a.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            eVar = (p028bc.e) next;
            gVar = args.f28815a;
            Intrinsics.d(eVar, "null cannot be cast to non-null type com.onesignal.user.internal.Subscription");
        } while (!Intrinsics.a(gVar, ((j) eVar).f3176a));
        p028bc.e eVar2 = (p028bc.e) next;
        if (eVar2 == null) {
            p136i9.g gVar2 = args.f28815a;
            Intrinsics.d(gVar2, "null cannot be cast to non-null type com.onesignal.user.internal.subscriptions.SubscriptionModel");
            H((Yb.d) gVar2);
        } else {
            if (eVar2 instanceof h) {
                ((h) eVar2).f3174b.f(new c(eVar2));
            }
            this.f10316d.a(new d(eVar2, args));
        }
    }

    @Override // Yb.b
    public final void e(@Nullable String str, @NotNull SubscriptionStatus pushTokenStatus) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(pushTokenStatus, "pushTokenStatus");
        p028bc.e eVarA = this.f10317e.a();
        if (eVarA instanceof k) {
            SubscriptionType subscriptionType = SubscriptionType.PUSH;
            if (str == null) {
                str = "";
            }
            f(subscriptionType, str, pushTokenStatus);
            return;
        }
        Intrinsics.d(eVarA, "null cannot be cast to non-null type com.onesignal.user.internal.Subscription");
        Yb.d dVar = ((j) eVarA).f3176a;
        if (str != null) {
            dVar.h0(str);
        }
        boolean z10 = false;
        boolean z11 = str == null && pushTokenStatus.isRetryableTokenError();
        if (dVar.getStatus() == SubscriptionStatus.SUBSCRIBED && dVar.getAddress().length() > 0) {
            z10 = true;
        }
        if (!z11 || !z10) {
            dVar.n0(pushTokenStatus);
            return;
        }
        S9.a.i("SubscriptionManager: ignoring transient push token status " + pushTokenStatus + " (" + pushTokenStatus.getValue() + ").", null);
    }

    public final void f(SubscriptionType subscriptionType, String str, SubscriptionStatus subscriptionStatus) throws NoSuchAlgorithmException {
        String strA;
        if (subscriptionType != SubscriptionType.PUSH) {
            l.f16550a.getClass();
            strA = l.a(str);
        } else {
            strA = str;
        }
        S9.a.f(LogLevel.DEBUG, "SubscriptionManager.addSubscription(type: " + subscriptionType + ", address: " + strA + ')');
        Yb.d dVar = new Yb.d();
        p041c9.d.f16542a.getClass();
        dVar.W(p041c9.d.a());
        dVar.l0(true);
        dVar.o0(subscriptionType);
        dVar.h0(str);
        if (subscriptionStatus == null) {
            subscriptionStatus = SubscriptionStatus.SUBSCRIBED;
        }
        dVar.n0(subscriptionStatus);
        this.f10315c.F(dVar, "NORMAL");
    }

    @Override // Yb.b
    public final void g(@NotNull String sms) throws NoSuchAlgorithmException {
        Object next;
        Intrinsics.checkNotNullParameter(sms, "sms");
        l.f16550a.getClass();
        String strA = l.a(sms);
        List<p028bc.e> list = this.f10317e.f10122a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof p028bc.d) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            p028bc.d dVar = (p028bc.d) next;
            if (dVar instanceof i) {
                i iVar = (i) dVar;
                if (Intrinsics.a(iVar.f3176a.getAddress(), sms) || Intrinsics.a(iVar.f3176a.getAddress(), strA)) {
                    break;
                }
            }
        }
        p028bc.d dVar2 = (p028bc.d) next;
        if (dVar2 != null) {
            I(dVar2);
        }
    }

    @Override // Fb.a
    public final void l() {
        p028bc.e eVarA = this.f10317e.a();
        if (eVarA instanceof k) {
            return;
        }
        Intrinsics.d(eVarA, "null cannot be cast to non-null type com.onesignal.user.internal.Subscription");
        p041c9.j.f16545a.getClass();
        String strA = p041c9.j.a();
        Yb.d dVar = ((j) eVarA).f3176a;
        dVar.m0(strA);
        String RELEASE = Build.VERSION.RELEASE;
        Intrinsics.checkNotNullExpressionValue(RELEASE, "RELEASE");
        dVar.k0(RELEASE);
        p041c9.c cVar = p041c9.c.f16540a;
        e eVar = this.f10313a;
        Context contextF = eVar.f();
        cVar.getClass();
        String strA2 = p041c9.c.a(contextF);
        if (strA2 != null) {
            dVar.j0(strA2);
        }
        AndroidUtils androidUtils = AndroidUtils.f25600a;
        Context contextF2 = eVar.f();
        androidUtils.getClass();
        String strA3 = AndroidUtils.a(contextF2);
        if (strA3 != null) {
            dVar.i0(strA3);
        }
    }

    @Override // Yb.b
    public final void m(@NotNull String email) throws NoSuchAlgorithmException {
        Object next;
        Intrinsics.checkNotNullParameter(email, "email");
        l.f16550a.getClass();
        String strA = l.a(email);
        List<p028bc.e> list = this.f10317e.f10122a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof p028bc.a) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            p028bc.a aVar = (p028bc.a) next;
            if (aVar instanceof Ib.c) {
                Ib.c cVar = (Ib.c) aVar;
                if (Intrinsics.a(cVar.f3176a.getAddress(), email) || Intrinsics.a(cVar.f3176a.getAddress(), strA)) {
                    break;
                }
            }
        }
        p028bc.a aVar2 = (p028bc.a) next;
        if (aVar2 != null) {
            I(aVar2);
        }
    }

    @Override // Fb.a
    public final void n(long j10) {
    }

    @Override // Yb.b
    @NotNull
    public final Yb.d p() {
        p028bc.b bVarA = this.f10317e.a();
        Intrinsics.d(bVarA, "null cannot be cast to non-null type com.onesignal.user.internal.PushSubscription");
        return ((h) bVarA).f3176a;
    }

    @Override // p104g9.d
    public final void q(Yb.a aVar) {
        Yb.a handler = aVar;
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.f10316d.q(handler);
    }

    @Override // p136i9.c
    public final void u(p136i9.g gVar, String tag) {
        Object next;
        Yb.d model = (Yb.d) gVar;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (model.getType() == SubscriptionType.PUSH) {
            return;
        }
        Iterator<T> it = this.f10317e.f10122a.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.a(((p028bc.e) next).getId(), model.getId()));
        p028bc.e eVar = (p028bc.e) next;
        if (eVar != null) {
            ArrayList arrayListJ0 = CollectionsKt.j0(this.f10317e.f10122a);
            arrayListJ0.remove(eVar);
            Yb.c cVar = new Yb.c(arrayListJ0, new k());
            Intrinsics.checkNotNullParameter(cVar, "<set-?>");
            this.f10317e = cVar;
            this.f10316d.a(new Zb.b(eVar));
        }
    }

    @Override // Fb.a
    public final void v() {
    }

    @Override // Yb.b
    public final void y(@NotNull String email) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(email, "email");
        f(SubscriptionType.EMAIL, email, null);
    }
}
