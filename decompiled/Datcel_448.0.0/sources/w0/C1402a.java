package w0;

import C0.M;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;
import y0.AbstractC1527v;

/* renamed from: w0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1402a implements AudioManager.OnAudioFocusChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final Handler f17224a;

    /* renamed from: b, reason: collision with root package name */
    public final AudioManager.OnAudioFocusChangeListener f17225b;

    public C1402a(AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, Handler handler) {
        this.f17225b = onAudioFocusChangeListener;
        Looper looper = handler.getLooper();
        String str = AbstractC1527v.f17731a;
        this.f17224a = new Handler(looper, null);
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i9) {
        AbstractC1527v.Q(this.f17224a, new M(this, i9, 5));
    }
}
