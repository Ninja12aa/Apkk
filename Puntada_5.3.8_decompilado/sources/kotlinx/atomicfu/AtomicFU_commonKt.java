package kotlinx.atomicfu;

import android.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes2.dex */
public final class AtomicFU_commonKt {
    @NotNull
    public static final <T> AtomicArray<T> atomicArrayOfNulls(int i) {
        return new AtomicArray<>(i);
    }

    @NotNull
    public static final <T> Void loop(@NotNull AtomicRef<T> atomicRef, @NotNull Function1<? super T, Unit> action) {
        Intrinsics.checkNotNullParameter(atomicRef, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        while (true) {
            action.invoke(atomicRef.getValue());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> void update(@NotNull AtomicRef<T> atomicRef, @NotNull Function1<? super T, ? extends T> function) {
        R.array arrayVar;
        Intrinsics.checkNotNullParameter(atomicRef, "<this>");
        Intrinsics.checkNotNullParameter(function, "function");
        do {
            arrayVar = (Object) atomicRef.getValue();
        } while (!atomicRef.compareAndSet(arrayVar, function.invoke(arrayVar)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, java.lang.Object] */
    public static final <T> T getAndUpdate(@NotNull AtomicRef<T> atomicRef, @NotNull Function1<? super T, ? extends T> function) {
        ?? r0;
        Intrinsics.checkNotNullParameter(atomicRef, "<this>");
        Intrinsics.checkNotNullParameter(function, "function");
        do {
            r0 = (Object) atomicRef.getValue();
        } while (!atomicRef.compareAndSet(r0, function.invoke(r0)));
        return r0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> T updateAndGet(@NotNull AtomicRef<T> atomicRef, @NotNull Function1<? super T, ? extends T> function) {
        R.array arrayVar;
        T invoke;
        Intrinsics.checkNotNullParameter(atomicRef, "<this>");
        Intrinsics.checkNotNullParameter(function, "function");
        do {
            arrayVar = (Object) atomicRef.getValue();
            invoke = function.invoke(arrayVar);
        } while (!atomicRef.compareAndSet(arrayVar, invoke));
        return invoke;
    }

    @NotNull
    public static final Void loop(@NotNull AtomicBoolean atomicBoolean, @NotNull Function1<? super Boolean, Unit> action) {
        Intrinsics.checkNotNullParameter(atomicBoolean, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        while (true) {
            action.invoke(Boolean.valueOf(atomicBoolean.getValue()));
        }
    }

    public static final void update(@NotNull AtomicBoolean atomicBoolean, @NotNull Function1<? super Boolean, Boolean> function) {
        boolean value;
        Intrinsics.checkNotNullParameter(atomicBoolean, "<this>");
        Intrinsics.checkNotNullParameter(function, "function");
        do {
            value = atomicBoolean.getValue();
        } while (!atomicBoolean.compareAndSet(value, function.invoke(Boolean.valueOf(value)).booleanValue()));
    }

    public static final boolean getAndUpdate(@NotNull AtomicBoolean atomicBoolean, @NotNull Function1<? super Boolean, Boolean> function) {
        boolean value;
        Intrinsics.checkNotNullParameter(atomicBoolean, "<this>");
        Intrinsics.checkNotNullParameter(function, "function");
        do {
            value = atomicBoolean.getValue();
        } while (!atomicBoolean.compareAndSet(value, function.invoke(Boolean.valueOf(value)).booleanValue()));
        return value;
    }

    public static final boolean updateAndGet(@NotNull AtomicBoolean atomicBoolean, @NotNull Function1<? super Boolean, Boolean> function) {
        boolean value;
        boolean booleanValue;
        Intrinsics.checkNotNullParameter(atomicBoolean, "<this>");
        Intrinsics.checkNotNullParameter(function, "function");
        do {
            value = atomicBoolean.getValue();
            booleanValue = function.invoke(Boolean.valueOf(value)).booleanValue();
        } while (!atomicBoolean.compareAndSet(value, booleanValue));
        return booleanValue;
    }

    @NotNull
    public static final Void loop(@NotNull AtomicInt atomicInt, @NotNull Function1<? super Integer, Unit> action) {
        Intrinsics.checkNotNullParameter(atomicInt, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        while (true) {
            action.invoke(Integer.valueOf(atomicInt.getValue()));
        }
    }

    public static final void update(@NotNull AtomicInt atomicInt, @NotNull Function1<? super Integer, Integer> function) {
        int value;
        Intrinsics.checkNotNullParameter(atomicInt, "<this>");
        Intrinsics.checkNotNullParameter(function, "function");
        do {
            value = atomicInt.getValue();
        } while (!atomicInt.compareAndSet(value, function.invoke(Integer.valueOf(value)).intValue()));
    }

    public static final int getAndUpdate(@NotNull AtomicInt atomicInt, @NotNull Function1<? super Integer, Integer> function) {
        int value;
        Intrinsics.checkNotNullParameter(atomicInt, "<this>");
        Intrinsics.checkNotNullParameter(function, "function");
        do {
            value = atomicInt.getValue();
        } while (!atomicInt.compareAndSet(value, function.invoke(Integer.valueOf(value)).intValue()));
        return value;
    }

    public static final int updateAndGet(@NotNull AtomicInt atomicInt, @NotNull Function1<? super Integer, Integer> function) {
        int value;
        int intValue;
        Intrinsics.checkNotNullParameter(atomicInt, "<this>");
        Intrinsics.checkNotNullParameter(function, "function");
        do {
            value = atomicInt.getValue();
            intValue = function.invoke(Integer.valueOf(value)).intValue();
        } while (!atomicInt.compareAndSet(value, intValue));
        return intValue;
    }

    @NotNull
    public static final Void loop(@NotNull AtomicLong atomicLong, @NotNull Function1<? super Long, Unit> action) {
        Intrinsics.checkNotNullParameter(atomicLong, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        while (true) {
            action.invoke(Long.valueOf(atomicLong.getValue()));
        }
    }

    public static final void update(@NotNull AtomicLong atomicLong, @NotNull Function1<? super Long, Long> function) {
        long value;
        Intrinsics.checkNotNullParameter(atomicLong, "<this>");
        Intrinsics.checkNotNullParameter(function, "function");
        do {
            value = atomicLong.getValue();
        } while (!atomicLong.compareAndSet(value, function.invoke(Long.valueOf(value)).longValue()));
    }

    public static final long getAndUpdate(@NotNull AtomicLong atomicLong, @NotNull Function1<? super Long, Long> function) {
        long value;
        Intrinsics.checkNotNullParameter(atomicLong, "<this>");
        Intrinsics.checkNotNullParameter(function, "function");
        do {
            value = atomicLong.getValue();
        } while (!atomicLong.compareAndSet(value, function.invoke(Long.valueOf(value)).longValue()));
        return value;
    }

    public static final long updateAndGet(@NotNull AtomicLong atomicLong, @NotNull Function1<? super Long, Long> function) {
        long value;
        long longValue;
        Intrinsics.checkNotNullParameter(atomicLong, "<this>");
        Intrinsics.checkNotNullParameter(function, "function");
        do {
            value = atomicLong.getValue();
            longValue = function.invoke(Long.valueOf(value)).longValue();
        } while (!atomicLong.compareAndSet(value, longValue));
        return longValue;
    }
}
