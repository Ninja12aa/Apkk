package androidx.media;

import R0.a;
import android.media.AudioAttributes;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(a aVar) {
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21();
        audioAttributesImplApi21.f6069a = (AudioAttributes) aVar.g(audioAttributesImplApi21.f6069a, 1);
        audioAttributesImplApi21.f6070b = aVar.f(audioAttributesImplApi21.f6070b, 2);
        return audioAttributesImplApi21;
    }

    public static void write(AudioAttributesImplApi21 audioAttributesImplApi21, a aVar) {
        aVar.getClass();
        aVar.k(audioAttributesImplApi21.f6069a, 1);
        aVar.j(audioAttributesImplApi21.f6070b, 2);
    }
}
