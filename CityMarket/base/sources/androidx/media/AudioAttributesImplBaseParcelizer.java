package androidx.media;

/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(A1.b bVar) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.f15356a = bVar.j(audioAttributesImplBase.f15356a, 1);
        audioAttributesImplBase.f15357b = bVar.j(audioAttributesImplBase.f15357b, 2);
        audioAttributesImplBase.f15358c = bVar.j(audioAttributesImplBase.f15358c, 3);
        audioAttributesImplBase.f15359d = bVar.j(audioAttributesImplBase.f15359d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, A1.b bVar) {
        bVar.getClass();
        bVar.s(audioAttributesImplBase.f15356a, 1);
        bVar.s(audioAttributesImplBase.f15357b, 2);
        bVar.s(audioAttributesImplBase.f15358c, 3);
        bVar.s(audioAttributesImplBase.f15359d, 4);
    }
}
