package j$.util.stream;

import java.util.function.Consumer;

/* loaded from: classes2.dex */
public final class B3 extends C3 implements Consumer {

    /* renamed from: b, reason: collision with root package name */
    public final Object[] f10913b;

    public B3(int i6) {
        this.f10913b = new Object[i6];
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        Object[] objArr = this.f10913b;
        int i6 = this.f10922a;
        this.f10922a = i6 + 1;
        objArr[i6] = obj;
    }
}
