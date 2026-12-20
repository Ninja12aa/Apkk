package X4;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: ExecutionModule_ExecutorFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class j implements Z4.b<Executor> {

    /* JADX INFO: compiled from: ExecutionModule_ExecutorFactory.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final j f9407a = new j();

        private a() {
        }
    }

    @Override // Yc.a
    public final Object get() {
        return new l(Executors.newSingleThreadExecutor());
    }
}
