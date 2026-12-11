package io.flutter.plugins.webviewflutter;

/* loaded from: classes.dex */
public final class ResultCompat<T> {
    public static final Companion Companion = new Companion(null);
    private final Throwable exception;
    private final boolean isFailure;
    private final boolean isSuccess;
    private final Object result;
    private final T value;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final F4.p asCompatCallback$lambda$0(R4.l lVar, F4.j jVar) {
            lVar.invoke(new ResultCompat(jVar.f1649S));
            return F4.p.f1660a;
        }

        public final <T> R4.l asCompatCallback(R4.l result) {
            kotlin.jvm.internal.l.f(result, "result");
            return new l(2, result);
        }

        public final <T> void success(T t3, Object callback) {
            kotlin.jvm.internal.l.f(callback, "callback");
            kotlin.jvm.internal.y.b(1, callback);
            ((R4.l) callback).invoke(new F4.j(t3));
        }

        private Companion() {
        }
    }

    public ResultCompat(Object obj) {
        this.result = obj;
        boolean z2 = obj instanceof F4.i;
        this.value = z2 ? null : (T) obj;
        this.exception = F4.j.a(obj);
        this.isSuccess = !z2;
        this.isFailure = z2;
    }

    public static final <T> R4.l asCompatCallback(R4.l lVar) {
        return Companion.asCompatCallback(lVar);
    }

    public static final <T> void success(T t3, Object obj) {
        Companion.success(t3, obj);
    }

    public final Throwable exceptionOrNull() {
        return this.exception;
    }

    public final T getOrNull() {
        return this.value;
    }

    /* renamed from: getResult-d1pmJ48, reason: not valid java name */
    public final Object m29getResultd1pmJ48() {
        return this.result;
    }

    public final boolean isFailure() {
        return this.isFailure;
    }

    public final boolean isSuccess() {
        return this.isSuccess;
    }
}
