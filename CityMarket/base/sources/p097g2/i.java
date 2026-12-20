package p097g2;

import com.csdcorp.speech_to_text.ResultType;

/* JADX INFO: compiled from: SpeechToTextPlugin.kt */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f27490a;

    static {
        int[] iArr = new int[ResultType.values().length];
        try {
            iArr[ResultType.partial.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ResultType.intermediate.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ResultType.finalResult.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f27490a = iArr;
    }
}
