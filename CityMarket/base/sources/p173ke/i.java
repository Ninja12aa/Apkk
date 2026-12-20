package p173ke;

import java.util.Iterator;
import java.util.NoSuchElementException;
import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ArrayMap.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class i extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final i f31123a = new i();

    /* JADX INFO: compiled from: ArrayMap.kt */
    public static final class a implements Iterator, p219nd.a {
        @Override // java.util.Iterator
        public final boolean hasNext() {
            return false;
        }

        @Override // java.util.Iterator
        public final Object next() {
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    private i() {
        super(null);
    }

    @Override // p173ke.c
    public final int b() {
        return 0;
    }

    @Override // p173ke.c
    public final void c(int i10, Object obj) {
        Void value = (Void) obj;
        Intrinsics.checkNotNullParameter(value, "value");
        throw new IllegalStateException();
    }

    @Override // p173ke.c
    public final /* bridge */ /* synthetic */ Object get(int i10) {
        return null;
    }

    @Override // p173ke.c, java.lang.Iterable
    @NotNull
    public final Iterator iterator() {
        return new a();
    }
}
