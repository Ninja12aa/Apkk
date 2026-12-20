package d;

import android.content.Context;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private final Set f26026a = new CopyOnWriteArraySet();

    /* renamed from: b, reason: collision with root package name */
    private volatile Context f26027b;

    public void a(b bVar) {
        if (this.f26027b != null) {
            bVar.a(this.f26027b);
        }
        this.f26026a.add(bVar);
    }

    public void b() {
        this.f26027b = null;
    }

    public void c(Context context) {
        this.f26027b = context;
        Iterator it = this.f26026a.iterator();
        while (it.hasNext()) {
            ((b) it.next()).a(context);
        }
    }

    public Context d() {
        return this.f26027b;
    }

    public void e(b bVar) {
        this.f26026a.remove(bVar);
    }
}
