package p103g8;

import O5.C0977c;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import g8.a.b;
import java.util.HashMap;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: MapObjectManager.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a<O, C extends b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0977c f27532a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f27533b;

    /* JADX INFO: renamed from: g8.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MapObjectManager.java */
    public class RunnableC0327a implements Runnable {
        public RunnableC0327a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            a.this.d();
        }
    }

    /* JADX INFO: compiled from: MapObjectManager.java */
    public class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final LinkedHashSet f27535a = new LinkedHashSet();

        public b() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void a() {
            LinkedHashSet linkedHashSet = this.f27535a;
            for (Object obj : linkedHashSet) {
                a aVar = a.this;
                aVar.c(obj);
                aVar.f27533b.remove(obj);
            }
            linkedHashSet.clear();
        }
    }

    public a(@NonNull C0977c c0977c) {
        new HashMap();
        this.f27533b = new HashMap();
        this.f27532a = c0977c;
        new Handler(Looper.getMainLooper()).post(new RunnableC0327a());
    }

    public final boolean b(O o10) {
        b bVar = (b) this.f27533b.get(o10);
        if (bVar == null || !bVar.f27535a.remove(o10)) {
            return false;
        }
        a aVar = a.this;
        aVar.f27533b.remove(o10);
        aVar.c(o10);
        return true;
    }

    public abstract void c(O o10);

    public abstract void d();
}
