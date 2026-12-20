package p261q7;

import N7.a;
import N7.b;
import androidx.annotation.NonNull;
import com.google.firebase.concurrent.l;

/* JADX INFO: compiled from: OptionalProvider.java */
/* JADX INFO: loaded from: classes.dex */
public class q<T> implements b<T>, a<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p246p8.a f35253c = new p246p8.a(2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final l f35254d = new l(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a.InterfaceC0071a<T> f35255a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile b<T> f35256b;

    private q(a.InterfaceC0071a<T> interfaceC0071a, b<T> bVar) {
        this.f35255a = interfaceC0071a;
        this.f35256b = bVar;
    }

    public static <T> q<T> a() {
        return new q<>(f35253c, f35254d);
    }

    public static <T> q<T> b(b<T> bVar) {
        return new q<>(null, bVar);
    }

    public final void c(@NonNull a.InterfaceC0071a<T> interfaceC0071a) {
        b<T> bVar;
        b<T> bVar2;
        b<T> bVar3 = this.f35256b;
        l lVar = f35254d;
        if (bVar3 != lVar) {
            interfaceC0071a.a(bVar3);
            return;
        }
        synchronized (this) {
            bVar = this.f35256b;
            if (bVar != lVar) {
                bVar2 = bVar;
            } else {
                this.f35255a = new Cc.a(8, this.f35255a, interfaceC0071a);
                bVar2 = null;
            }
        }
        if (bVar2 != null) {
            interfaceC0071a.a(bVar);
        }
    }

    @Override // N7.b
    public final T get() {
        return this.f35256b.get();
    }
}
