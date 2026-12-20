package HTTPClient;

import java.util.Enumeration;

/* loaded from: classes.dex */
final class g implements Enumeration {

    /* renamed from: a, reason: collision with root package name */
    Enumeration f99a;

    public g(Enumeration enumeration) {
        this.f99a = enumeration;
    }

    @Override // java.util.Enumeration
    public boolean hasMoreElements() {
        return this.f99a.hasMoreElements();
    }

    @Override // java.util.Enumeration
    public Object nextElement() {
        Object nextElement = this.f99a.nextElement();
        return nextElement instanceof h ? ((h) nextElement).b() : nextElement;
    }
}
