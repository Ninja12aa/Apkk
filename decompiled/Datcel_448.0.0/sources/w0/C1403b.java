package w0;

import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;
import java.util.Objects;
import u3.AbstractC1286e;
import v0.C1361d;

/* renamed from: w0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1403b {

    /* renamed from: a, reason: collision with root package name */
    public final int f17226a;

    /* renamed from: b, reason: collision with root package name */
    public final AudioManager.OnAudioFocusChangeListener f17227b;

    /* renamed from: c, reason: collision with root package name */
    public final Handler f17228c;

    /* renamed from: d, reason: collision with root package name */
    public final C1361d f17229d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f17230e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f17231f;

    public C1403b(int i9, AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, Handler handler, C1361d c1361d, boolean z8) {
        AudioFocusRequest.Builder audioAttributes;
        AudioFocusRequest.Builder willPauseWhenDucked;
        AudioFocusRequest.Builder onAudioFocusChangeListener2;
        AudioFocusRequest build;
        this.f17226a = i9;
        this.f17228c = handler;
        this.f17229d = c1361d;
        this.f17230e = z8;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 26) {
            this.f17227b = new C1402a(onAudioFocusChangeListener, handler);
        } else {
            this.f17227b = onAudioFocusChangeListener;
        }
        if (i10 < 26) {
            this.f17231f = null;
            return;
        }
        audioAttributes = AbstractC1286e.c(i9).setAudioAttributes((AudioAttributes) c1361d.a().f16873a);
        willPauseWhenDucked = audioAttributes.setWillPauseWhenDucked(z8);
        onAudioFocusChangeListener2 = willPauseWhenDucked.setOnAudioFocusChangeListener(onAudioFocusChangeListener, handler);
        build = onAudioFocusChangeListener2.build();
        this.f17231f = build;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1403b)) {
            return false;
        }
        C1403b c1403b = (C1403b) obj;
        return this.f17226a == c1403b.f17226a && this.f17230e == c1403b.f17230e && Objects.equals(this.f17227b, c1403b.f17227b) && Objects.equals(this.f17228c, c1403b.f17228c) && Objects.equals(this.f17229d, c1403b.f17229d);
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f17226a), this.f17227b, this.f17228c, this.f17229d, Boolean.valueOf(this.f17230e));
    }
}
