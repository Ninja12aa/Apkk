package io.sentry.android.replay;

import android.view.View;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class A extends G5.j implements Function1 {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f9479H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ View f9480L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ A(View view, int i6) {
        super(1);
        this.f9479H = i6;
        this.f9480L = view;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f9479H) {
            case 0:
                WeakReference weakReference = (WeakReference) obj;
                G5.i.f("it", weakReference);
                return Boolean.valueOf(G5.i.a(weakReference.get(), this.f9480L));
            default:
                WeakReference weakReference2 = (WeakReference) obj;
                G5.i.f("it", weakReference2);
                return Boolean.valueOf(G5.i.a(weakReference2.get(), this.f9480L));
        }
    }
}
