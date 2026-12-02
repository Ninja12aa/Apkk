package dagger.internal;

import dagger.MembersInjector;

/* loaded from: classes2.dex */
public final class MembersInjectors {

    /* loaded from: classes2.dex */
    private enum NoOpMembersInjector implements MembersInjector {
        INSTANCE
    }

    public static <T> MembersInjector<T> noOp() {
        return NoOpMembersInjector.INSTANCE;
    }

    private MembersInjectors() {
    }
}
