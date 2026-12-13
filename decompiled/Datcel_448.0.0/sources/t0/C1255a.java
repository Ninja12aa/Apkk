package t0;

import Y6.f;
import android.media.AudioAttributes;
import androidx.media.AudioAttributesImpl;
import androidx.media.AudioAttributesImplApi26;

/* renamed from: t0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1255a extends f {
    @Override // Y6.f
    public final AudioAttributesImpl o() {
        return new AudioAttributesImplApi26(((AudioAttributes.Builder) this.f8065b).build());
    }

    @Override // Y6.f
    public final f y(int i9) {
        ((AudioAttributes.Builder) this.f8065b).setUsage(i9);
        return this;
    }

    @Override // Y6.f
    public final f z(int i9) {
        ((AudioAttributes.Builder) this.f8065b).setUsage(i9);
        return this;
    }
}
