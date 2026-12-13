package t0;

import Y6.f;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.media.AudioAttributesCompat;
import androidx.media.AudioAttributesImpl;
import java.util.Objects;

/* renamed from: t0.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1258d {

    /* renamed from: g, reason: collision with root package name */
    public static final AudioAttributesCompat f16125g;

    /* renamed from: a, reason: collision with root package name */
    public final int f16126a;

    /* renamed from: b, reason: collision with root package name */
    public final AudioManager.OnAudioFocusChangeListener f16127b;

    /* renamed from: c, reason: collision with root package name */
    public final Handler f16128c;

    /* renamed from: d, reason: collision with root package name */
    public final AudioAttributesCompat f16129d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f16130e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f16131f;

    static {
        int i9 = AudioAttributesCompat.f9130b;
        f c1255a = Build.VERSION.SDK_INT >= 26 ? new C1255a(27) : new f(27);
        c1255a.z(1);
        AudioAttributesImpl o8 = c1255a.o();
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        audioAttributesCompat.f9131a = o8;
        f16125g = audioAttributesCompat;
    }

    public C1258d(int i9, B6.c cVar, Handler handler, AudioAttributesCompat audioAttributesCompat, boolean z8) {
        this.f16126a = i9;
        this.f16128c = handler;
        this.f16129d = audioAttributesCompat;
        this.f16130e = z8;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 26 || handler.getLooper() == Looper.getMainLooper()) {
            this.f16127b = cVar;
        } else {
            this.f16127b = new C1257c(cVar, handler);
        }
        if (i10 >= 26) {
            this.f16131f = AbstractC1256b.a(i9, audioAttributesCompat != null ? (AudioAttributes) audioAttributesCompat.f9131a.b() : null, z8, this.f16127b, handler);
        } else {
            this.f16131f = null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1258d)) {
            return false;
        }
        C1258d c1258d = (C1258d) obj;
        return this.f16126a == c1258d.f16126a && this.f16130e == c1258d.f16130e && Objects.equals(this.f16127b, c1258d.f16127b) && Objects.equals(this.f16128c, c1258d.f16128c) && Objects.equals(this.f16129d, c1258d.f16129d);
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f16126a), this.f16127b, this.f16128c, this.f16129d, Boolean.valueOf(this.f16130e));
    }
}
