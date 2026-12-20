package p173ke;

import java.util.Iterator;
import java.util.NoSuchElementException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ArrayMap.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class o<T> extends c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final T f31132a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f31133b;

    /* JADX INFO: compiled from: ArrayMap.kt */
    public static final class a implements Iterator<T>, p219nd.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f31134a = true;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ o<T> f31135b;

        public a(o<T> oVar) {
            this.f31135b = oVar;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f31134a;
        }

        @Override // java.util.Iterator
        public final T next() {
            if (!this.f31134a) {
                throw new NoSuchElementException();
            }
            this.f31134a = false;
            return this.f31135b.f31132a;
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(@NotNull T value, int i10) {
        super(null);
        Intrinsics.checkNotNullParameter(value, "value");
        this.f31132a = value;
        this.f31133b = i10;
    }

    @Override // p173ke.c
    public final int b() {
        return 1;
    }

    @Override // p173ke.c
    public final void c(int i10, @NotNull T value) {
        Intrinsics.checkNotNullParameter(value, "value");
        throw new IllegalStateException();
    }

    @Override // p173ke.c
    @Nullable
    public final T get(int i10) {
        if (i10 == this.f31133b) {
            return this.f31132a;
        }
        return null;
    }

    @Override // p173ke.c, java.lang.Iterable
    @NotNull
    public final Iterator<T> iterator() {
        return new a(this);
    }
}
