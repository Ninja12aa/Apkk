package E0;

import androidx.annotation.NonNull;
import androidx.lifecycle.InterfaceC1492o;
import androidx.lifecycle.Lifecycle;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: E0.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MenuHostHelper.java */
/* JADX INFO: loaded from: classes.dex */
public class C0593n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Runnable f1601a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArrayList<InterfaceC0595p> f1602b = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f1603c = new HashMap();

    /* JADX INFO: renamed from: E0.n$a */
    /* JADX INFO: compiled from: MenuHostHelper.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Lifecycle f1604a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public InterfaceC1492o f1605b;

        public a(@NonNull Lifecycle lifecycle, @NonNull InterfaceC1492o interfaceC1492o) {
            this.f1604a = lifecycle;
            this.f1605b = interfaceC1492o;
            lifecycle.a(interfaceC1492o);
        }
    }

    public C0593n(@NonNull Runnable runnable) {
        this.f1601a = runnable;
    }

    public final void a(@NonNull InterfaceC0595p interfaceC0595p) {
        this.f1602b.remove(interfaceC0595p);
        a aVar = (a) this.f1603c.remove(interfaceC0595p);
        if (aVar != null) {
            aVar.f1604a.c(aVar.f1605b);
            aVar.f1605b = null;
        }
        this.f1601a.run();
    }
}
