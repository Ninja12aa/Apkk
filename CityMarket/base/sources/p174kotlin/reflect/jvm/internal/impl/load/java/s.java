package p174kotlin.reflect.jvm.internal.impl.load.java;

import Jd.C0862n;
import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JavaClassesTracker.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface s {

    /* JADX INFO: compiled from: JavaClassesTracker.kt */
    public static final class a implements s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final a f31688a = new a();

        private a() {
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.load.java.s
        public final void a(@NotNull C0862n classDescriptor) {
            Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
        }
    }

    void a(@NotNull C0862n c0862n);
}
