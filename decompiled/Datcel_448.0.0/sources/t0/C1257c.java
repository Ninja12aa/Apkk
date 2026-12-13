package t0;

import android.media.AudioManager;
import android.os.Handler;
import android.os.Message;

/* renamed from: t0.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1257c implements Handler.Callback, AudioManager.OnAudioFocusChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final Handler f16123a;

    /* renamed from: b, reason: collision with root package name */
    public final B6.c f16124b;

    public C1257c(B6.c cVar, Handler handler) {
        this.f16124b = cVar;
        this.f16123a = new Handler(handler.getLooper(), this);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 2782386) {
            return false;
        }
        this.f16124b.onAudioFocusChange(message.arg1);
        return true;
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i9) {
        Handler handler = this.f16123a;
        handler.sendMessage(Message.obtain(handler, 2782386, i9, 0));
    }
}
