package p210n4;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CompositeCommand.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/emarsys/mobileengage/notification/command/CompositeCommand;", "Ljava/lang/Runnable;", "commands", "", "<init>", "(Ljava/util/List;)V", "getCommands", "()Ljava/util/List;", "run", "", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final List<Runnable> f33573a;

    /* JADX WARN: Multi-variable type inference failed */
    public b(@NotNull List<? extends Runnable> commands) {
        Intrinsics.checkNotNullParameter(commands, "commands");
        this.f33573a = commands;
    }

    @Override // java.lang.Runnable
    public final void run() {
        List<Runnable> list = this.f33573a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof e) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((e) it.next()).run();
        }
        Iterator it2 = CollectionsKt.S(list, arrayList).iterator();
        while (it2.hasNext()) {
            ((Runnable) it2.next()).run();
        }
    }
}
