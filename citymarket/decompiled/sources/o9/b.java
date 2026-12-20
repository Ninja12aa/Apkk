package o9;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes3.dex */
public abstract class b implements Iterator, ba.a {

    /* renamed from: a, reason: collision with root package name */
    private m0 f32163a = m0.NotReady;

    /* renamed from: b, reason: collision with root package name */
    private Object f32164b;

    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f32165a;

        static {
            int[] iArr = new int[m0.values().length];
            try {
                iArr[m0.Done.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[m0.Ready.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f32165a = iArr;
        }
    }

    private final boolean d() {
        this.f32163a = m0.Failed;
        a();
        return this.f32163a == m0.Ready;
    }

    protected abstract void a();

    protected final void b() {
        this.f32163a = m0.Done;
    }

    protected final void c(Object obj) {
        this.f32164b = obj;
        this.f32163a = m0.Ready;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        m0 m0Var = this.f32163a;
        if (m0Var == m0.Failed) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        int i10 = a.f32165a[m0Var.ordinal()];
        if (i10 == 1) {
            return false;
        }
        if (i10 != 2) {
            return d();
        }
        return true;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f32163a = m0.NotReady;
        return this.f32164b;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
