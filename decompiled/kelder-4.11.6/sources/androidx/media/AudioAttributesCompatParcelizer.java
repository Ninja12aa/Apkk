package androidx.media;

import g1.AbstractC1343a;
import g1.InterfaceC1345c;

/* loaded from: classes.dex */
public class AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(AbstractC1343a abstractC1343a) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        InterfaceC1345c interfaceC1345c = audioAttributesCompat.f6206a;
        if (abstractC1343a.e(1)) {
            interfaceC1345c = abstractC1343a.h();
        }
        audioAttributesCompat.f6206a = (AudioAttributesImpl) interfaceC1345c;
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, AbstractC1343a abstractC1343a) {
        abstractC1343a.getClass();
        AudioAttributesImpl audioAttributesImpl = audioAttributesCompat.f6206a;
        abstractC1343a.i(1);
        abstractC1343a.l(audioAttributesImpl);
    }
}
