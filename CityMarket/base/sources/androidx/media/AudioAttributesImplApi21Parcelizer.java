package androidx.media;

import android.media.AudioAttributes;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(A1.b bVar) {
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21();
        Parcelable parcelableK = audioAttributesImplApi21.f15353a;
        if (bVar.h(1)) {
            parcelableK = bVar.k();
        }
        audioAttributesImplApi21.f15353a = (AudioAttributes) parcelableK;
        audioAttributesImplApi21.f15354b = bVar.j(audioAttributesImplApi21.f15354b, 2);
        return audioAttributesImplApi21;
    }

    public static void write(AudioAttributesImplApi21 audioAttributesImplApi21, A1.b bVar) {
        bVar.getClass();
        AudioAttributes audioAttributes = audioAttributesImplApi21.f15353a;
        bVar.n(1);
        bVar.t(audioAttributes);
        bVar.s(audioAttributesImplApi21.f15354b, 2);
    }
}
