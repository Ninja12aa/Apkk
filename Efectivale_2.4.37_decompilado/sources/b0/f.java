package b0;

import androidx.sqlite.db.SupportSQLiteStatement;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    private final AtomicBoolean f5375a = new AtomicBoolean(false);

    /* renamed from: b, reason: collision with root package name */
    private final androidx.room.f f5376b;

    /* renamed from: c, reason: collision with root package name */
    private volatile SupportSQLiteStatement f5377c;

    public f(androidx.room.f fVar) {
        this.f5376b = fVar;
    }

    private SupportSQLiteStatement c() {
        return this.f5376b.d(d());
    }

    private SupportSQLiteStatement e(boolean z6) {
        if (z6) {
            if (this.f5377c == null) {
                this.f5377c = c();
            }
            return this.f5377c;
        }
        return c();
    }

    public SupportSQLiteStatement a() {
        b();
        return e(this.f5375a.compareAndSet(false, true));
    }

    protected void b() {
        this.f5376b.a();
    }

    protected abstract String d();

    public void f(SupportSQLiteStatement supportSQLiteStatement) {
        if (supportSQLiteStatement == this.f5377c) {
            this.f5375a.set(false);
        }
    }
}
