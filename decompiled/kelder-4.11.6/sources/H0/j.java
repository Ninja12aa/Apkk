package H0;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.emoji2.text.EmojiCompatInitializer;
import androidx.lifecycle.AbstractC0691p;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.InterfaceC0695u;

/* loaded from: classes.dex */
public final class j implements DefaultLifecycleObserver {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ AbstractC0691p f1786S;

    public j(EmojiCompatInitializer emojiCompatInitializer, AbstractC0691p abstractC0691p) {
        this.f1786S = abstractC0691p;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onResume(InterfaceC0695u interfaceC0695u) {
        (Build.VERSION.SDK_INT >= 28 ? b.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new E2.y(1), 500L);
        this.f1786S.b(this);
    }
}
