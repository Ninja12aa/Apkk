package j$.util.stream;

import java.util.function.Consumer;

/* loaded from: classes2.dex */
public final class g7 extends h7 implements Consumer {

    /* renamed from: b, reason: collision with root package name */
    public final Object[] f12632b;

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return j$.com.android.tools.r8.a.e(this, consumer);
    }

    public g7(int i6) {
        this.f12632b = new Object[i6];
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final void n(Object obj) {
        int i6 = this.f12644a;
        this.f12644a = i6 + 1;
        this.f12632b[i6] = obj;
    }
}
