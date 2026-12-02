package G5;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class k extends n implements M5.c, M5.d {
    public k(String str, String str2) {
        super(b.f1114H, io.sentry.android.replay.capture.d.class, str, str2, 0);
    }

    @Override // M5.c
    public final void b() {
        if (!this.f1129Z) {
            M5.a e5 = e();
            if (e5 != this) {
                ((k) ((M5.d) e5)).b();
                return;
            }
            throw new E5.a();
        }
        throw new UnsupportedOperationException("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
    }

    @Override // G5.c
    public final M5.a c() {
        q.f1132a.getClass();
        return this;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        b();
        throw null;
    }
}
