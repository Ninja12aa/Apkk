package androidx.media;

import android.media.AudioAttributes;
import g1.AbstractC1343a;

/* loaded from: classes.dex */
public class AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(AbstractC1343a abstractC1343a) {
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21();
        audioAttributesImplApi21.f6207a = (AudioAttributes) abstractC1343a.g(audioAttributesImplApi21.f6207a, 1);
        audioAttributesImplApi21.f6208b = abstractC1343a.f(audioAttributesImplApi21.f6208b, 2);
        return audioAttributesImplApi21;
    }

    public static void write(AudioAttributesImplApi21 audioAttributesImplApi21, AbstractC1343a abstractC1343a) {
        abstractC1343a.getClass();
        abstractC1343a.k(audioAttributesImplApi21.f6207a, 1);
        abstractC1343a.j(audioAttributesImplApi21.f6208b, 2);
    }
}
