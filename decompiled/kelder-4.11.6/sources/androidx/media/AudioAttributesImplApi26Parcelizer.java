package androidx.media;

import android.media.AudioAttributes;
import g1.AbstractC1343a;

/* loaded from: classes.dex */
public class AudioAttributesImplApi26Parcelizer {
    public static AudioAttributesImplApi26 read(AbstractC1343a abstractC1343a) {
        AudioAttributesImplApi26 audioAttributesImplApi26 = new AudioAttributesImplApi26();
        audioAttributesImplApi26.f6207a = (AudioAttributes) abstractC1343a.g(audioAttributesImplApi26.f6207a, 1);
        audioAttributesImplApi26.f6208b = abstractC1343a.f(audioAttributesImplApi26.f6208b, 2);
        return audioAttributesImplApi26;
    }

    public static void write(AudioAttributesImplApi26 audioAttributesImplApi26, AbstractC1343a abstractC1343a) {
        abstractC1343a.getClass();
        abstractC1343a.k(audioAttributesImplApi26.f6207a, 1);
        abstractC1343a.j(audioAttributesImplApi26.f6208b, 2);
    }
}
