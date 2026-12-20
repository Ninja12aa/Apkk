package p0;

import androidx.room.h;
import java.util.concurrent.atomic.AtomicBoolean;
import t0.f;

/* loaded from: classes.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    private final AtomicBoolean f32515a = new AtomicBoolean(false);

    /* renamed from: b, reason: collision with root package name */
    private final h f32516b;

    /* renamed from: c, reason: collision with root package name */
    private volatile f f32517c;

    public d(h hVar) {
        this.f32516b = hVar;
    }

    private f c() {
        return this.f32516b.d(d());
    }

    private f e(boolean z10) {
        if (!z10) {
            return c();
        }
        if (this.f32517c == null) {
            this.f32517c = c();
        }
        return this.f32517c;
    }

    public f a() {
        b();
        return e(this.f32515a.compareAndSet(false, true));
    }

    protected void b() {
        this.f32516b.a();
    }

    protected abstract String d();

    public void f(f fVar) {
        if (fVar == this.f32517c) {
            this.f32515a.set(false);
        }
    }
}
