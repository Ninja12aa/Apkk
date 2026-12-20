package p104g9;

import com.onesignal.common.threading.F;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p077ed.e;
import p077ed.i;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EventProducer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lg9/b;", "THandler", "Lg9/d;", "<init>", "()V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public class b<THandler> implements d<THandler> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final List<THandler> f27543a;

    /* JADX INFO: compiled from: EventProducer.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\u008a@"}, d2 = {"<anonymous>", "", "THandler"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @e(c = "com.onesignal.common.events.EventProducer$fireOnMain$1", f = "EventProducer.kt", l = {}, m = "invokeSuspend")
    public static final class a extends i implements Function1<p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b<THandler> f27544a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Function1<THandler, Unit> f27545b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(b<THandler> bVar, Function1<? super THandler, Unit> function1, p045cd.b<? super a> bVar2) {
            super(1, bVar2);
            this.f27544a = bVar;
            this.f27545b = function1;
        }

        @Override // p077ed.a
        @NotNull
        public final p045cd.b<Unit> create(@NotNull p045cd.b<?> bVar) {
            return new a(this.f27544a, this.f27545b, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Object invoke(p045cd.b<? super Unit> bVar) {
            return ((a) create(bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            List listI0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            q.b(obj);
            b<THandler> bVar = this.f27544a;
            synchronized (bVar.f27543a) {
                listI0 = CollectionsKt.i0(bVar.f27543a);
            }
            Iterator it = listI0.iterator();
            while (it.hasNext()) {
                this.f27545b.invoke((THandler) it.next());
            }
            return Unit.f31176a;
        }
    }

    public b() {
        List<THandler> listSynchronizedList = Collections.synchronizedList(new ArrayList());
        Intrinsics.checkNotNullExpressionValue(listSynchronizedList, "synchronizedList(...)");
        this.f27543a = listSynchronizedList;
    }

    public final void a(@NotNull Function1<? super THandler, Unit> callback) {
        List listI0;
        Intrinsics.checkNotNullParameter(callback, "callback");
        synchronized (this.f27543a) {
            listI0 = CollectionsKt.i0(this.f27543a);
        }
        Iterator it = listI0.iterator();
        while (it.hasNext()) {
            callback.invoke((Object) it.next());
        }
    }

    public final void f(@NotNull Function1<? super THandler, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        F.h(new a(this, callback, null));
    }

    public final boolean l() {
        List<THandler> list = this.f27543a;
        Intrinsics.checkNotNullParameter(list, "<this>");
        return list instanceof Collection ? !list.isEmpty() : list.iterator().hasNext();
    }

    @Override // p104g9.d
    public final void q(THandler thandler) {
        synchronized (this.f27543a) {
            this.f27543a.add(thandler);
        }
    }

    @Override // p104g9.d
    public final void t(THandler thandler) {
        synchronized (this.f27543a) {
            this.f27543a.remove(thandler);
        }
    }
}
