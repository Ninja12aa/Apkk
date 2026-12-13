package g0;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.emoji2.text.EmojiCompatInitializer;
import androidx.lifecycle.AbstractC0404o;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.InterfaceC0408t;

/* renamed from: g0.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0737j implements DefaultLifecycleObserver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractC0404o f12063a;

    public C0737j(EmojiCompatInitializer emojiCompatInitializer, AbstractC0404o abstractC0404o) {
        this.f12063a = abstractC0404o;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void a(InterfaceC0408t interfaceC0408t) {
        (Build.VERSION.SDK_INT >= 28 ? AbstractC0729b.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new RunnableC0739l(), 500L);
        this.f12063a.b(this);
    }
}
