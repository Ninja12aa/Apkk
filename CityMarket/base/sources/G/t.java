package G;

import androidx.camera.camera2.pipe.compat.I0;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.ArrayDeque;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PruningProcessingQueue.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u0010Bm\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u001a\b\u0002\u0010\b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u001a\b\u0002\u0010\n\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\t\u0012\u0004\u0012\u00020\u00070\u0005\u0012\"\u0010\r\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\f\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"LG/t;", "T", "", "", "capacity", "Lkotlin/Function1;", "", "", "prune", "", "onUnprocessedElements", "Lkotlin/Function2;", "Lcd/b;", "process", "<init>", "(ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "a", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class t<T> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public static final a f2369g = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Function1<List<T>, Unit> f2370a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Function1<List<? extends T>, Unit> f2371b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Function2<T, p045cd.b<? super Unit>, Object> f2372c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final p300se.a f2373d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final p348ve.c f2374e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final ArrayDeque<T> f2375f;

    /* JADX INFO: compiled from: PruningProcessingQueue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LG/t$a;", "", "<init>", "()V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public t(int i10, @NotNull Function1<? super List<T>, Unit> prune, @NotNull Function1<? super List<? extends T>, Unit> onUnprocessedElements, @NotNull Function2<? super T, ? super p045cd.b<? super Unit>, ? extends Object> process) {
        Intrinsics.checkNotNullParameter(prune, "prune");
        Intrinsics.checkNotNullParameter(onUnprocessedElements, "onUnprocessedElements");
        Intrinsics.checkNotNullParameter(process, "process");
        this.f2370a = prune;
        this.f2371b = onUnprocessedElements;
        this.f2372c = process;
        this.f2373d = p300se.b.a(false);
        this.f2374e = p348ve.k.a(i10, null, new D7.b(this, 2), 2);
        this.f2375f = new ArrayDeque<>();
    }

    public /* synthetic */ t(int i10, Function1 function1, Function1 function2, Function2 function3, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? Integer.MAX_VALUE : i10, (i11 & 2) != 0 ? new A3.a(3) : function1, (i11 & 4) != 0 ? new r(0) : function2, function3);
    }

    public static final void a(t tVar, Throwable th) {
        ArrayDeque<T> arrayDeque;
        p348ve.c cVar = tVar.f2374e;
        if (cVar.j(th, false)) {
            Object objD = cVar.D();
            while (true) {
                ve.l.b bVar = p348ve.l.f36764b;
                boolean z10 = objD instanceof ve.l.c;
                arrayDeque = tVar.f2375f;
                if (z10) {
                    break;
                }
                p348ve.l.c(objD);
                arrayDeque.addLast((T) objD);
                objD = cVar.D();
            }
            if (arrayDeque.isEmpty()) {
                return;
            }
            tVar.f2371b.invoke(CollectionsKt.j0(arrayDeque));
            arrayDeque.clear();
        }
    }

    public final boolean b(I0 i10) {
        Object objG = this.f2374e.g(i10);
        ve.l.b bVar = p348ve.l.f36764b;
        return !(objG instanceof ve.l.c);
    }
}
