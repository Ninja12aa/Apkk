package w0;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.emoji2.text.EmojiCompatInitializer;
import androidx.lifecycle.AbstractC0718p;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.InterfaceC0722u;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: w0.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1864j implements DefaultLifecycleObserver {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ AbstractC0718p f13891H;

    public C1864j(EmojiCompatInitializer emojiCompatInitializer, AbstractC0718p abstractC0718p) {
        this.f13891H = abstractC0718p;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onResume(InterfaceC0722u interfaceC0722u) {
        Handler handler;
        if (Build.VERSION.SDK_INT >= 28) {
            handler = AbstractC1856b.a(Looper.getMainLooper());
        } else {
            handler = new Handler(Looper.getMainLooper());
        }
        handler.postDelayed(new o4.j(1), 500L);
        this.f13891H.b(this);
    }
}
