package p264qa;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import android.os.UserManager;
import androidx.datastore.preferences.protobuf.C1443e;
import com.huawei.hms.android.SystemUtils;
import com.onesignal.common.AndroidUtils;
import com.onesignal.common.threading.C;
import com.onesignal.common.threading.F;
import com.onesignal.common.threading.z;
import com.onesignal.core.CoreModule;
import com.onesignal.debug.LogLevel;
import com.onesignal.internal.InitState;
import com.onesignal.session.SessionModule;
import com.onesignal.user.UserModule;
import com.onesignal.user.internal.jwt.JwtRequirement;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.SynchronizedLazyImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;
import p174kotlin.text.StringsKt;
import p316te.C3279g;
import p316te.C3304t;

/* JADX INFO: compiled from: OneSignalImp.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lqa/f;", "Lb9/c;", "Lk9/a;", "<init>", "()V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class f implements p025b9.c, p168k9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public volatile C3304t f35337a = C3279g.b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public volatile InitState f35338b = InitState.NOT_STARTED;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public IllegalStateException f35339c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public p264qa.a f35340d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final Q9.a f35341e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f35342f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f35343g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f35344h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f35345i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f35346j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f35347k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f35348l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public final List<String> f35349m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    public final p168k9.c f35350n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f35351o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    public Boolean f35352p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    public Boolean f35353q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NotNull
    public final Object f35354r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NotNull
    public final Object f35355s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @NotNull
    public final Object f35356t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public volatile boolean f35357u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f35358v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f35359w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f35360x;

    /* JADX INFO: compiled from: OneSignalImp.kt */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f35361a;

        static {
            int[] iArr = new int[InitState.values().length];
            try {
                iArr[InitState.NOT_STARTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InitState.IN_PROGRESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[InitState.FAILED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f35361a = iArr;
        }
    }

    /* JADX INFO: compiled from: OneSignalImp.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lt9/a;", "invoke", "()Lt9/a;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class b extends Lambda implements Function0<p311t9.a> {
        public b() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final p311t9.a invoke() {
            return ((p311t9.b) f.this.f35350n.g(p311t9.b.class)).f();
        }
    }

    /* JADX INFO: compiled from: OneSignalImp.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LPb/b;", "invoke", "()LPb/b;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class c extends Lambda implements Function0<Pb.b> {
        public c() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final Pb.b invoke() {
            return (Pb.b) f.this.f35350n.g(Pb.b.class);
        }
    }

    /* JADX INFO: compiled from: OneSignalImp.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lu9/d;", "invoke", "()Lu9/d;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class d extends Lambda implements Function0<p327u9.d> {
        public d() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final p327u9.d invoke() {
            return (p327u9.d) f.this.f35350n.g(p327u9.d.class);
        }
    }

    /* JADX INFO: compiled from: OneSignalImp.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LW9/d;", "invoke", "()LW9/d;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class e extends Lambda implements Function0<W9.d> {
        public e() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final W9.d invoke() {
            return (W9.d) f.this.f35350n.g(W9.d.class);
        }
    }

    /* JADX INFO: renamed from: qa.f$f, reason: collision with other inner class name */
    /* JADX INFO: compiled from: OneSignalImp.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lz9/b;", "invoke", "()Lz9/b;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class C0447f extends Lambda implements Function0<p406z9.b> {
        public C0447f() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final p406z9.b invoke() {
            return (p406z9.b) f.this.f35350n.g(p406z9.b.class);
        }
    }

    /* JADX INFO: compiled from: OneSignalImp.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LQb/c;", "invoke", "()LQb/c;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class g extends Lambda implements Function0<Qb.c> {
        public g() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final Qb.c invoke() {
            return (Qb.c) f.this.f35350n.g(Qb.c.class);
        }
    }

    /* JADX INFO: compiled from: OneSignalImp.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lra/a;", "invoke", "()Lra/a;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class h extends Lambda implements Function0<p280ra.a> {
        public h() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final p280ra.a invoke() {
            return (p280ra.a) f.this.f35350n.g(p280ra.a.class);
        }
    }

    /* JADX INFO: compiled from: OneSignalImp.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @p077ed.e(c = "com.onesignal.internal.OneSignalImp$login$1", f = "OneSignalImp.kt", l = {500}, m = "invokeSuspend")
    public static final class i extends p077ed.i implements Function1<p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f35369a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Ib.d.a f35371c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(Ib.d.a aVar, p045cd.b<? super i> bVar) {
            super(1, bVar);
            this.f35371c = aVar;
        }

        @Override // p077ed.a
        @NotNull
        public final p045cd.b<Unit> create(@NotNull p045cd.b<?> bVar) {
            return f.this.new i(this.f35371c, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Object invoke(p045cd.b<? super Unit> bVar) {
            return ((i) create(bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f35369a;
            if (i10 == 0) {
                kotlin.q.b(obj);
                Ib.d dVar = (Ib.d) f.this.f35359w.getValue();
                this.f35369a = 1;
                if (dVar.a(this.f35371c, null, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.q.b(obj);
            }
            return Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: OneSignalImp.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LIb/d;", "invoke", "()LIb/d;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class j extends Lambda implements Function0<Ib.d> {
        public j() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final Ib.d invoke() {
            f fVar = f.this;
            return new Ib.d((Pb.b) fVar.f35343g.getValue(), (Ib.m) fVar.f35358v.getValue(), (E9.c) fVar.f35342f.getValue(), fVar.s(), (Qb.c) fVar.f35347k.getValue(), fVar.f35355s, (Yb.e) fVar.f35345i.getValue());
        }
    }

    /* JADX INFO: compiled from: OneSignalImp.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @p077ed.e(c = "com.onesignal.internal.OneSignalImp$logout$1", f = "OneSignalImp.kt", l = {}, m = "invokeSuspend")
    public static final class k extends p077ed.i implements Function1<p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Ib.g.a f35374b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(Ib.g.a aVar, p045cd.b<? super k> bVar) {
            super(1, bVar);
            this.f35374b = aVar;
        }

        @Override // p077ed.a
        @NotNull
        public final p045cd.b<Unit> create(@NotNull p045cd.b<?> bVar) {
            return f.this.new k(this.f35374b, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Object invoke(p045cd.b<? super Unit> bVar) {
            return ((k) create(bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.q.b(obj);
            Ib.g gVar = (Ib.g) f.this.f35360x.getValue();
            gVar.getClass();
            Ib.g.a context = this.f35374b;
            Intrinsics.checkNotNullParameter(context, "context");
            gVar.f3167c.b(new Sb.f(context.f3172a, context.f3173b, null, null, null, 24, null), false);
            return Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: OneSignalImp.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LIb/g;", "invoke", "()LIb/g;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class l extends Lambda implements Function0<Ib.g> {
        public l() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final Ib.g invoke() {
            f fVar = f.this;
            return new Ib.g((Pb.b) fVar.f35343g.getValue(), (Ib.m) fVar.f35358v.getValue(), (E9.c) fVar.f35342f.getValue(), fVar.s(), (Yb.e) fVar.f35345i.getValue(), (p327u9.d) fVar.f35348l.getValue(), fVar.f35355s);
        }
    }

    /* JADX INFO: compiled from: OneSignalImp.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LHa/i;", "invoke", "()LHa/i;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class m extends Lambda implements Function0<Ha.i> {
        public m() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final Ha.i invoke() {
            return (Ha.i) f.this.f35350n.g(Ha.i.class);
        }
    }

    /* JADX INFO: compiled from: OneSignalImp.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LE9/c;", "invoke", "()LE9/c;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class n extends Lambda implements Function0<E9.c> {
        public n() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final E9.c invoke() {
            return (E9.c) f.this.f35350n.g(E9.c.class);
        }
    }

    /* JADX INFO: compiled from: OneSignalImp.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LJ9/a;", "invoke", "()LJ9/a;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class o extends Lambda implements Function0<J9.a> {
        public o() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final J9.a invoke() {
            return (J9.a) f.this.f35350n.g(J9.a.class);
        }
    }

    /* JADX INFO: compiled from: OneSignalImp.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWb/b;", "invoke", "()LWb/b;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class p extends Lambda implements Function0<Wb.b> {
        public p() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final Wb.b invoke() {
            return (Wb.b) f.this.f35350n.g(Wb.b.class);
        }
    }

    /* JADX INFO: compiled from: OneSignalImp.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lyb/a;", "invoke", "()Lyb/a;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class q extends Lambda implements Function0<p392yb.a> {
        public q() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final p392yb.a invoke() {
            return (p392yb.a) f.this.f35350n.g(p392yb.a.class);
        }
    }

    /* JADX INFO: compiled from: OneSignalImp.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LYb/e;", "invoke", "()LYb/e;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class r extends Lambda implements Function0<Yb.e> {
        public r() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final Yb.e invoke() {
            return (Yb.e) f.this.f35350n.g(Yb.e.class);
        }
    }

    /* JADX INFO: compiled from: OneSignalImp.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LHb/a;", "invoke", "()LHb/a;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class s extends Lambda implements Function0<Hb.a> {
        public s() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final Hb.a invoke() {
            return (Hb.a) f.this.f35350n.g(Hb.a.class);
        }
    }

    /* JADX INFO: compiled from: OneSignalImp.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LIb/m;", "invoke", "()LIb/m;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class t extends Lambda implements Function0<Ib.m> {
        public t() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final Ib.m invoke() {
            f fVar = f.this;
            Context contextF = ((p215n9.e) fVar.f35350n.g(p215n9.e.class)).f();
            Pb.b bVar = (Pb.b) fVar.f35343g.getValue();
            Wb.b bVar2 = (Wb.b) fVar.f35344h.getValue();
            Yb.e eVar = (Yb.e) fVar.f35345i.getValue();
            p311t9.a aVarS = fVar.s();
            p041c9.c.f16540a.getClass();
            String strA = p041c9.c.a(contextF);
            String str = Build.VERSION.RELEASE;
            return new Ib.m((J9.a) fVar.f35346j.getValue(), (E9.c) fVar.f35342f.getValue(), fVar.f35350n, null, bVar, bVar2, eVar, aVarS, null, strA, str, null, new p264qa.k(contextF), 2312, null);
        }
    }

    /* JADX INFO: compiled from: OneSignalImp.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class u extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f35385b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public u(String str) {
            super(0);
            this.f35385b = str;
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final Unit invoke() {
            C3279g.f(new p264qa.l(f.this, this.f35385b, null));
            return Unit.f31176a;
        }
    }

    public f() throws IllegalAccessException, InstantiationException {
        p041c9.j.f16545a.getClass();
        p041c9.j.a();
        this.f35341e = new Q9.a();
        this.f35342f = kotlin.m.b(new n());
        this.f35343g = kotlin.m.b(new c());
        this.f35344h = kotlin.m.b(new p());
        this.f35345i = kotlin.m.b(new r());
        this.f35346j = kotlin.m.b(new o());
        this.f35347k = kotlin.m.b(new g());
        this.f35348l = kotlin.m.b(new d());
        List<String> listG = p174kotlin.collections.p.g("com.onesignal.notifications.NotificationsModule", "com.onesignal.inAppMessages.InAppMessagesModule", "com.onesignal.location.LocationModule");
        this.f35349m = listG;
        p168k9.b bVar = new p168k9.b();
        ArrayList arrayList = new ArrayList();
        arrayList.add(new CoreModule());
        arrayList.add(new SessionModule());
        arrayList.add(new UserModule());
        Iterator<String> it = listG.iterator();
        while (it.hasNext()) {
            try {
                Object objNewInstance = Class.forName(it.next()).newInstance();
                Intrinsics.d(objNewInstance, "null cannot be cast to non-null type com.onesignal.common.modules.IModule");
                arrayList.add((p152j9.a) objNewInstance);
            } catch (ClassNotFoundException e10) {
                e10.printStackTrace();
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((p152j9.a) it2.next()).a(bVar);
        }
        this.f35350n = new p168k9.c(bVar.f31075a);
        this.f35351o = kotlin.m.b(new b());
        this.f35354r = new Object();
        this.f35355s = new Object();
        this.f35356t = new Object();
        this.f35358v = kotlin.m.b(new t());
        this.f35359w = kotlin.m.b(new j());
        this.f35360x = kotlin.m.b(new l());
    }

    public static final boolean o(f fVar, Context appContext, String str) {
        p168k9.c cVar = fVar.f35350n;
        try {
            AndroidUtils.f25600a.getClass();
            Intrinsics.checkNotNullParameter(appContext, "appContext");
            Object systemService = appContext.getSystemService("user");
            UserManager userManager = systemService instanceof UserManager ? (UserManager) systemService : null;
            if (!(userManager != null ? userManager.isUserUnlocked() : true)) {
                S9.a.i("initWithContext called when device storage is locked, no user data is accessible!", null);
                fVar.q(InitState.FAILED);
                return false;
            }
            fVar.t(appContext);
            M9.d dVar = new M9.d(cVar);
            Iterator it = dVar.f4689a.a(M9.a.class).iterator();
            while (it.hasNext()) {
                ((M9.a) it.next()).l();
            }
            p264qa.a aVar = fVar.f35340d;
            if (aVar != null) {
                p311t9.b configModelStore = (p311t9.b) cVar.g(p311t9.b.class);
                Intrinsics.checkNotNullParameter(configModelStore, "configModelStore");
                configModelStore.q(aVar);
            }
            Ca.l lVar = (Ca.l) cVar.b(Ca.l.class);
            if (lVar != null) {
                p264qa.a aVar2 = fVar.f35340d;
                if (aVar2 != null) {
                    aVar2.c(lVar);
                }
            } else {
                S9.a.i("OneSignal: event recorder unavailable, observability events will not ship", null);
            }
            Ib.a aVarA = Ib.b.a(str, fVar.s(), (J9.a) fVar.f35346j.getValue());
            if (aVarA.f3147c) {
                IllegalStateException illegalStateException = new IllegalStateException("suspendInitInternal: no appId provided or found in local storage. Please pass a valid appId to initWithContext().");
                IllegalStateException illegalStateException2 = fVar.f35339c;
                if (illegalStateException2 != null) {
                    kotlin.e.a(illegalStateException2, illegalStateException);
                }
                S9.a.i("suspendInitInternal: no appId provided or found in local storage. Please pass a valid appId to initWithContext().", null);
                fVar.q(InitState.FAILED);
                return false;
            }
            p311t9.a aVarS = fVar.s();
            String value = aVarA.f3145a;
            Intrinsics.c(value);
            aVarS.getClass();
            Intrinsics.checkNotNullParameter(value, "value");
            p136i9.g.f0(aVarS, "appId", value, null, 12);
            boolean z10 = aVarA.f3146b;
            if (fVar.f35352p != null) {
                p311t9.a aVarS2 = fVar.s();
                Boolean bool = fVar.f35352p;
                Intrinsics.c(bool);
                aVarS2.getClass();
                p136i9.g.c0(aVarS2, "consentRequired", bool);
            }
            if (fVar.f35353q != null) {
                p311t9.a aVarS3 = fVar.s();
                Boolean bool2 = fVar.f35353q;
                Intrinsics.c(bool2);
                aVarS3.getClass();
                p136i9.g.c0(aVarS3, "consentGiven", bool2);
            }
            ((Ib.m) fVar.f35358v.getValue()).b(z10);
            z zVar = z.f25743a;
            M9.c cVar2 = new M9.c(dVar, null);
            zVar.getClass();
            z.b(cVar2);
            fVar.q(InitState.SUCCESS);
            return true;
        } catch (Exception e10) {
            S9.a.c("OneSignal: internalInit threw unexpectedly; marking init FAILED", e10);
            IllegalStateException illegalStateException3 = fVar.f35339c;
            if (illegalStateException3 != null) {
                kotlin.e.a(illegalStateException3, e10);
            }
            fVar.q(InitState.FAILED);
            return false;
        }
    }

    @Override // p025b9.c
    public final boolean a() {
        return this.f35338b == InitState.SUCCESS;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p025b9.c
    public final void b() {
        Ib.g.a aVar;
        Yb.d dVar;
        S9.a.f(LogLevel.DEBUG, "Calling deprecated logout()");
        v("logout");
        Ib.g gVar = (Ib.g) this.f35360x.getValue();
        synchronized (gVar.f3171g) {
            if (gVar.f3165a.f().getExternalId() != null) {
                if (gVar.f3170f.c()) {
                    Ib.m userSwitcher = gVar.f3166b;
                    Yb.e subscriptionModelStore = gVar.f3169e;
                    p311t9.a configModel = gVar.f3168d;
                    boolean zB = gVar.f3170f.b();
                    Intrinsics.checkNotNullParameter(userSwitcher, "userSwitcher");
                    Intrinsics.checkNotNullParameter(subscriptionModelStore, "subscriptionModelStore");
                    Intrinsics.checkNotNullParameter(configModel, "configModel");
                    if (zB) {
                        String pushSubscriptionId = configModel.getPushSubscriptionId();
                        if (pushSubscriptionId != null && (dVar = (Yb.d) subscriptionModelStore.n(pushSubscriptionId)) != null) {
                            p136i9.g.V(dVar, "isDisabledInternally", true, null, false, 12);
                        }
                        Ib.m.a(userSwitcher, true, null, 2);
                    }
                }
                Ib.m.a(gVar.f3166b, false, null, 3);
                aVar = new Ib.g.a(gVar.f3168d.getAppId(), gVar.f3165a.f().getOnesignalId());
            }
            aVar = null;
        }
        if (aVar == null) {
            return;
        }
        F.g(new k(aVar, null));
    }

    @Override // p025b9.c
    public final void c(boolean z10) {
        this.f35352p = Boolean.valueOf(z10);
        if (a()) {
            p311t9.a aVarS = s();
            Boolean boolValueOf = Boolean.valueOf(z10);
            aVarS.getClass();
            p136i9.g.c0(aVarS, "consentRequired", boolValueOf);
        }
    }

    @Override // p025b9.c
    @NotNull
    public final p392yb.a d() {
        q qVar = new q();
        v(null);
        return (p392yb.a) qVar.invoke();
    }

    @Override // p025b9.c
    public final void e(@NotNull String externalId, @Nullable String str) {
        String strSubstring;
        Ib.d.b bVar;
        Intrinsics.checkNotNullParameter(externalId, "externalId");
        LogLevel logLevel = LogLevel.DEBUG;
        StringBuilder sbQ = C1443e.q("Calling deprecated login(externalId: ", externalId, ", jwtBearerToken: ...");
        if (str != null) {
            Intrinsics.checkNotNullParameter(str, "<this>");
            int length = str.length();
            strSubstring = str.substring(length - (8 > length ? length : 8));
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        } else {
            strSubstring = null;
        }
        sbQ.append(strSubstring);
        sbQ.append(')');
        S9.a.f(logLevel, sbQ.toString());
        v("login");
        if (p041c9.f.c(externalId, "login: externalId")) {
            return;
        }
        Ib.d dVar = (Ib.d) this.f35359w.getValue();
        dVar.getClass();
        Intrinsics.checkNotNullParameter(externalId, "externalId");
        if (str == null || str.length() == 0) {
            str = null;
        }
        synchronized (dVar.f3153f) {
            try {
                String externalId2 = dVar.f3148a.f().getExternalId();
                String onesignalId = dVar.f3148a.f().getOnesignalId();
                if (Intrinsics.a(externalId2, externalId)) {
                    if (str != null) {
                        dVar.f3152e.c(externalId, str);
                        dVar.f3150c.c();
                    }
                    p041c9.d.f16542a.getClass();
                    bVar = new Ib.d.b(!p041c9.d.b(onesignalId) ? null : new Ib.d.a(dVar.f3151d.getAppId(), onesignalId, externalId, null), onesignalId);
                } else {
                    dVar.f3152e.c(externalId, str);
                    Ib.m.a(dVar.f3149b, false, new Ib.f(externalId), 1);
                    String onesignalId2 = dVar.f3148a.f().getOnesignalId();
                    if (dVar.f3151d.getUseIdentityVerification$com_onesignal_core() == JwtRequirement.REQUIRED || externalId2 != null) {
                        onesignalId = null;
                    }
                    bVar = new Ib.d.b(new Ib.d.a(dVar.f3151d.getAppId(), onesignalId2, externalId, onesignalId), onesignalId2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Ib.d.a aVar = bVar.f3158a;
        if (aVar == null) {
            return;
        }
        F.g(new i(aVar, null));
    }

    @Override // p025b9.c
    @NotNull
    /* JADX INFO: renamed from: f, reason: from getter */
    public final Q9.a getF35341e() {
        return this.f35341e;
    }

    @Override // p168k9.a
    public final <T> T g(@NotNull Class<T> c10) {
        Intrinsics.checkNotNullParameter(c10, "c");
        return (T) this.f35350n.g(c10);
    }

    @Override // p025b9.c
    @NotNull
    public final p280ra.a getLocation() {
        h hVar = new h();
        v(null);
        return (p280ra.a) hVar.invoke();
    }

    @Override // p025b9.c
    public final void h(@NotNull String externalId) {
        Intrinsics.checkNotNullParameter(externalId, "externalId");
        e(externalId, null);
    }

    @Override // p025b9.c
    @Nullable
    public final Object i(@NotNull Context context, @NotNull p077ed.c cVar) {
        S9.a.f(LogLevel.DEBUG, "initWithContext(context: " + context + ')');
        return u(context, cVar);
    }

    @Override // p025b9.c
    public final void j(@NotNull Context context, @NotNull String appId) throws Exception {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        LogLevel logLevel = LogLevel.DEBUG;
        S9.a.f(logLevel, "Calling deprecated initWithContext(context: " + context + ", appId: " + appId + ')');
        z.f25743a.f(context);
        synchronized (this.f35354r) {
            if (this.f35338b.isSDKAccessible()) {
                S9.a.f(logLevel, "initWithContext: SDK already initialized or in progress");
                return;
            }
            this.f35339c = new IllegalStateException("OneSignal initWithContext failed.");
            this.f35338b = InitState.IN_PROGRESS;
            this.f35337a = C3279g.b();
            C.f25610a.getClass();
            C.b();
            Unit unit = Unit.f31176a;
            try {
                r(context);
                z.a().f().C0();
                C.f25619j.compareAndSet(-1L, C.d());
                F.g(new p264qa.h(this, context, appId, null));
            } catch (Exception e10) {
                IllegalStateException illegalStateException = this.f35339c;
                if (illegalStateException != null) {
                    kotlin.e.a(illegalStateException, e10);
                }
                q(InitState.FAILED);
                throw e10;
            }
        }
    }

    @Override // p025b9.c
    public final void k(boolean z10) {
        Boolean bool = this.f35353q;
        this.f35353q = Boolean.valueOf(z10);
        if (a()) {
            p311t9.a aVarS = s();
            Boolean boolValueOf = Boolean.valueOf(z10);
            aVarS.getClass();
            p136i9.g.c0(aVarS, "consentGiven", boolValueOf);
            if (Intrinsics.a(bool, Boolean.valueOf(z10)) || !z10) {
                return;
            }
            ((E9.c) this.f35342f.getValue()).c();
        }
    }

    @Override // p025b9.c
    @NotNull
    public final Hb.a l() {
        s sVar = new s();
        v(null);
        return (Hb.a) sVar.invoke();
    }

    @Override // p025b9.c
    @NotNull
    public final W9.d m() {
        e eVar = new e();
        v(null);
        return (W9.d) eVar.invoke();
    }

    @Override // p025b9.c
    @NotNull
    public final Ha.i n() {
        m mVar = new m();
        v(null);
        return (Ha.i) mVar.invoke();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object p(C3304t c3304t, String str, p077ed.c cVar) {
        p264qa.g gVar;
        f fVar;
        String str2;
        long j10;
        String str3;
        if (cVar instanceof p264qa.g) {
            gVar = (p264qa.g) cVar;
            int i10 = gVar.f35391f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gVar.f35391f = i10 - Integer.MIN_VALUE;
            } else {
                gVar = new p264qa.g(this, cVar);
            }
        } else {
            gVar = new p264qa.g(this, cVar);
        }
        Object obj = gVar.f35389d;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = gVar.f35391f;
        if (i11 == 0) {
            kotlin.q.b(obj);
            S9.a.b("Waiting for init to complete...");
            long jCurrentTimeMillis = System.currentTimeMillis();
            gVar.f35386a = this;
            gVar.f35387b = str;
            gVar.f35388c = jCurrentTimeMillis;
            gVar.f35391f = 1;
            if (c3304t.y(gVar) == obj2) {
                return obj2;
            }
            fVar = this;
            str2 = str;
            j10 = jCurrentTimeMillis;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j10 = gVar.f35388c;
            str2 = gVar.f35387b;
            fVar = gVar.f35386a;
            kotlin.q.b(obj);
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - j10;
        if (str2 != null) {
            str3 = "OneSignalImp initialization completed before '" + str2 + "' (took " + jCurrentTimeMillis2 + "ms)";
        } else {
            str3 = "OneSignalImp initialization completed (took " + jCurrentTimeMillis2 + "ms)";
        }
        S9.a.b(str3);
        if (fVar.f35338b != InitState.FAILED) {
            return Unit.f31176a;
        }
        IllegalStateException illegalStateException = fVar.f35339c;
        if (illegalStateException != null) {
            throw illegalStateException;
        }
        throw new IllegalStateException("Initialization failed. Cannot proceed.");
    }

    public final void q(InitState initState) {
        if (initState != InitState.SUCCESS && initState != InitState.FAILED) {
            throw new IllegalArgumentException(("completeInit requires a terminal state, got " + initState).toString());
        }
        C c10 = C.f25610a;
        String result = initState.name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(result, "toLowerCase(...)");
        c10.getClass();
        Intrinsics.checkNotNullParameter(result, "result");
        if (C.f25621l.compareAndSet(-1L, C.d())) {
            C.f25622m = result;
        }
        synchronized (this.f35354r) {
            this.f35338b = initState;
            this.f35337a.W(Unit.f31176a);
        }
        try {
            if (C.f25623n.compareAndSet(false, true)) {
                S9.a.d("OneSignal: " + C.e(), null);
            }
        } catch (Throwable unused) {
        }
    }

    public final void r(Context context) {
        if (this.f35357u) {
            return;
        }
        synchronized (this.f35356t) {
            if (this.f35357u) {
                return;
            }
            p215n9.e eVar = (p215n9.e) this.f35350n.g(p215n9.e.class);
            ((com.onesignal.core.internal.application.impl.a) eVar).o(context);
            S9.a.f7866a.getClass();
            S9.a.f7867b = eVar;
            this.f35357u = true;
            Unit unit = Unit.f31176a;
        }
    }

    public final p311t9.a s() {
        return (p311t9.a) this.f35351o.getValue();
    }

    public final void t(Context context) {
        Context applicationContext;
        String str;
        File[] fileArrListFiles;
        p041c9.a.f16537a.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        if (p041c9.a.f16538b == null) {
            try {
                applicationContext = context.getApplicationContext();
            } catch (Throwable unused) {
                applicationContext = null;
            }
            p041c9.a.f16538b = applicationContext;
        }
        p264qa.a aVar = new p264qa.a(context, new C0447f(), null, null, null, null, null, null, 252, null);
        R9.e.f6514a.getClass();
        if (R9.e.f6515b) {
            try {
                boolean zF = aVar.f().f();
                LogLevel.Companion companion = LogLevel.INSTANCE;
                String strE = aVar.f().e();
                companion.getClass();
                p264qa.c cVar = new p264qa.c(zF, LogLevel.Companion.a(strE));
                synchronized (aVar.f35308i) {
                    p264qa.e eVar = p264qa.e.f35336a;
                    p264qa.c cVar2 = aVar.f35316q;
                    eVar.getClass();
                    aVar.b(p264qa.e.a(cVar2, cVar), cVar);
                    Unit unit = Unit.f31176a;
                }
            } catch (Throwable th) {
                Dc.a.r(th, new StringBuilder("OneSignal: Failed to initialize logger module from cached config: "), th);
            }
        } else {
            S9.a.d("OneSignal: Device SDK < 21, logger module not supported — skipping", null);
        }
        this.f35340d = aVar;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (Throwable unused2) {
            str = SystemUtils.UNKNOWN;
        }
        try {
            StringBuilder sb2 = new StringBuilder("OneSignal init: sdkVersion=");
            p041c9.j.f16545a.getClass();
            sb2.append(p041c9.j.a());
            sb2.append(" observabilityModule=logger kmpVersion=v0.6.0 os=Android/");
            sb2.append(Build.VERSION.RELEASE);
            sb2.append("(API ");
            sb2.append(Build.VERSION.SDK_INT);
            sb2.append(") device=");
            sb2.append(Build.MANUFACTURER);
            sb2.append('/');
            sb2.append(Build.MODEL);
            sb2.append(" app=");
            sb2.append(context.getPackageName());
            sb2.append('@');
            sb2.append(str);
            sb2.append(" crashDir=");
            sb2.append(T9.q.b(context));
            S9.a.i(sb2.toString(), null);
        } catch (Throwable th2) {
            Dc.a.r(th2, new StringBuilder("OneSignal init: startup diagnostics failed: "), th2);
        }
        J9.b.f3848a.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            File file = new File(context.getDataDir(), "shared_prefs");
            File file2 = new File(file, "OneSignal.xml");
            if (file.exists() && file.isDirectory() && !file2.exists() && (fileArrListFiles = file.listFiles()) != null) {
                for (File file3 : fileArrListFiles) {
                    Intrinsics.c(file3);
                    Intrinsics.checkNotNullParameter(file3, "<this>");
                    String name = file3.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    if (context.getSharedPreferences(StringsKt.V(name, name), 0).contains("GT_PLAYER_ID")) {
                        file3.renameTo(file2);
                        break;
                    }
                }
            }
        } catch (Throwable th3) {
            S9.a.g(LogLevel.ERROR, "error attempting to fix obfuscated preference store", th3);
        }
        r(context);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object u(@NotNull Context context, @NotNull p077ed.c cVar) {
        p264qa.i iVar;
        C3304t c3304t;
        f fVar;
        if (cVar instanceof p264qa.i) {
            iVar = (p264qa.i) cVar;
            int i10 = iVar.f35398d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                iVar.f35398d = i10 - Integer.MIN_VALUE;
            } else {
                iVar = new p264qa.i(this, cVar);
            }
        } else {
            iVar = new p264qa.i(this, cVar);
        }
        Object objH = iVar.f35396b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = iVar.f35398d;
        if (i11 != 0) {
            if (i11 != 1) {
                if (i11 == 2) {
                    kotlin.q.b(objH);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fVar = iVar.f35395a;
            kotlin.q.b(objH);
            return Boolean.valueOf(fVar.f35338b == InitState.SUCCESS);
        }
        kotlin.q.b(objH);
        LogLevel logLevel = LogLevel.DEBUG;
        S9.a.f(logLevel, "initWithContext(context: " + context + ", appId: null)");
        z.f25743a.f(context);
        if (this.f35338b == InitState.SUCCESS) {
            return Boolean.TRUE;
        }
        synchronized (this.f35354r) {
            try {
                if (this.f35338b.isSDKAccessible()) {
                    c3304t = this.f35337a;
                } else {
                    this.f35338b = InitState.IN_PROGRESS;
                    this.f35337a = C3279g.b();
                    C.f25610a.getClass();
                    C.b();
                    this.f35339c = new IllegalStateException("OneSignal initWithContext failed.");
                    c3304t = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (c3304t != null) {
            S9.a.f(logLevel, "initWithContext: init already in progress or completed, awaiting completion");
            iVar.f35395a = this;
            iVar.f35398d = 1;
            if (c3304t.y(iVar) == coroutineSingletons) {
                return coroutineSingletons;
            }
            fVar = this;
            return Boolean.valueOf(fVar.f35338b == InitState.SUCCESS);
        }
        p316te.C cC0 = z.a().f().C0();
        C.f25610a.getClass();
        C.f25619j.compareAndSet(-1L, C.d());
        p264qa.j jVar = new p264qa.j(this, context, null, null);
        iVar.f35398d = 2;
        objH = C3279g.h(cC0, jVar, iVar);
        return objH == coroutineSingletons ? coroutineSingletons : objH;
    }

    public final void v(String str) {
        boolean zA;
        if (this.f35338b == InitState.SUCCESS) {
            return;
        }
        u block = new u(str);
        if (this.f35338b != InitState.IN_PROGRESS) {
            block.invoke();
            return;
        }
        C.f25610a.getClass();
        Intrinsics.checkNotNullParameter(block, "block");
        try {
            zA = Intrinsics.a(Looper.myLooper(), Looper.getMainLooper());
        } catch (RuntimeException unused) {
            zA = false;
        }
        if (zA) {
            C.f25624o.b(block);
        } else {
            block.invoke();
        }
    }
}
