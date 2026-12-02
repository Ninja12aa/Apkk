package androidx.media;

import R0.a;
import android.media.AudioAttributes;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class AudioAttributesImplApi26Parcelizer {
    public static AudioAttributesImplApi26 read(a aVar) {
        AudioAttributesImplApi26 audioAttributesImplApi26 = new AudioAttributesImplApi26();
        audioAttributesImplApi26.f6069a = (AudioAttributes) aVar.g(audioAttributesImplApi26.f6069a, 1);
        audioAttributesImplApi26.f6070b = aVar.f(audioAttributesImplApi26.f6070b, 2);
        return audioAttributesImplApi26;
    }

    public static void write(AudioAttributesImplApi26 audioAttributesImplApi26, a aVar) {
        aVar.getClass();
        aVar.k(audioAttributesImplApi26.f6069a, 1);
        aVar.j(audioAttributesImplApi26.f6070b, 2);
    }
}
