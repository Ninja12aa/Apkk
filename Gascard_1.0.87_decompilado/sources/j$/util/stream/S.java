package j$.util.stream;

/* loaded from: classes2.dex */
public abstract class S implements c4 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f11038a;

    /* renamed from: b, reason: collision with root package name */
    public Object f11039b;

    @Override // java.util.function.Consumer
    /* renamed from: accept, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final void n(Object obj) {
        if (this.f11038a) {
            return;
        }
        this.f11038a = true;
        this.f11039b = obj;
    }

    @Override // j$.util.stream.D2
    public final boolean h() {
        return this.f11038a;
    }
}
