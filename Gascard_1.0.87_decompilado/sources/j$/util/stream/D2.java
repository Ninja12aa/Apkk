package j$.util.stream;

import java.util.function.Consumer;

/* loaded from: classes2.dex */
public interface D2 extends Consumer {
    default void end() {
    }

    default void f(long j) {
    }

    default boolean h() {
        return false;
    }

    default void accept(int i6) {
        throw new IllegalStateException("called wrong accept method");
    }

    default void accept(long j) {
        throw new IllegalStateException("called wrong accept method");
    }

    default void accept(double d6) {
        throw new IllegalStateException("called wrong accept method");
    }
}
