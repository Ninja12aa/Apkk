package p173ke;

import java.util.Arrays;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.collections.AbstractIterator;
import p174kotlin.collections.C2978n;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ArrayMap.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class d<T> extends c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public Object[] f31107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f31108b;

    /* JADX INFO: compiled from: ArrayMap.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: ArrayMap.kt */
    public static final class b extends AbstractIterator<T> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f31109c = -1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ d<T> f31110d;

        public b(d<T> dVar) {
            this.f31110d = dVar;
        }

        @Override // p174kotlin.collections.AbstractIterator
        public final void b() {
            int i10;
            Object[] objArr;
            do {
                i10 = this.f31109c + 1;
                this.f31109c = i10;
                objArr = this.f31110d.f31107a;
                if (i10 >= objArr.length) {
                    break;
                }
            } while (objArr[i10] == null);
            if (i10 >= objArr.length) {
                this.f31187a = 2;
                return;
            }
            T t10 = (T) objArr[i10];
            Intrinsics.d(t10, "null cannot be cast to non-null type T of org.jetbrains.kotlin.util.ArrayMapImpl");
            this.f31188b = t10;
            this.f31187a = 1;
        }
    }

    static {
        new a(null);
    }

    public d() {
        this(new Object[20], 0);
    }

    private d(Object[] objArr, int i10) {
        super(null);
        this.f31107a = objArr;
        this.f31108b = i10;
    }

    @Override // p173ke.c
    public final int b() {
        return this.f31108b;
    }

    @Override // p173ke.c
    public final void c(int i10, @NotNull T value) {
        Intrinsics.checkNotNullParameter(value, "value");
        Object[] objArr = this.f31107a;
        if (objArr.length <= i10) {
            int length = objArr.length;
            do {
                length *= 2;
            } while (length <= i10);
            Object[] objArrCopyOf = Arrays.copyOf(this.f31107a, length);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
            this.f31107a = objArrCopyOf;
        }
        Object[] objArr2 = this.f31107a;
        if (objArr2[i10] == null) {
            this.f31108b++;
        }
        objArr2[i10] = value;
    }

    @Override // p173ke.c
    @Nullable
    public final T get(int i10) {
        return (T) C2978n.x(i10, this.f31107a);
    }

    @Override // p173ke.c, java.lang.Iterable
    @NotNull
    public final Iterator<T> iterator() {
        return new b(this);
    }
}
