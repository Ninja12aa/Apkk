package d2;

import O6.r;
import android.content.Context;
import androidx.window.extensions.core.util.function.Consumer;
import androidx.window.extensions.layout.WindowLayoutInfo;
import b2.C0432k;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.k;

/* renamed from: d2.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0651f implements T.a, Consumer {

    /* renamed from: a, reason: collision with root package name */
    public final Context f11430a;

    /* renamed from: c, reason: collision with root package name */
    public C0432k f11432c;

    /* renamed from: b, reason: collision with root package name */
    public final ReentrantLock f11431b = new ReentrantLock();

    /* renamed from: d, reason: collision with root package name */
    public final LinkedHashSet f11433d = new LinkedHashSet();

    public C0651f(Context context) {
        this.f11430a = context;
    }

    @Override // T.a
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void accept(WindowLayoutInfo value) {
        k.f(value, "value");
        ReentrantLock reentrantLock = this.f11431b;
        reentrantLock.lock();
        try {
            this.f11432c = AbstractC0650e.b(this.f11430a, value);
            Iterator it = this.f11433d.iterator();
            while (it.hasNext()) {
                ((T.a) it.next()).accept(this.f11432c);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void b(r rVar) {
        ReentrantLock reentrantLock = this.f11431b;
        reentrantLock.lock();
        try {
            C0432k c0432k = this.f11432c;
            if (c0432k != null) {
                rVar.accept(c0432k);
            }
            this.f11433d.add(rVar);
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
