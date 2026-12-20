package p097g2;

import android.speech.RecognitionSupport;
import android.speech.RecognitionSupportCallback;
import android.speech.SpeechRecognizer;
import io.flutter.plugin.common.MethodChannel;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.I;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SpeechToTextPlugin.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"com/csdcorp/speech_to_text/SpeechToTextPlugin$locales$1", "Landroid/speech/RecognitionSupportCallback;", "onSupportResult", "", "recognitionSupport", "Landroid/speech/RecognitionSupport;", "onError", "error", "", "speech_to_text_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class f implements RecognitionSupportCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MethodChannel.Result f27451a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f27452b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ I<SpeechRecognizer> f27453c;

    public f(MethodChannel.Result result, g gVar, I<SpeechRecognizer> i10) {
        this.f27451a = result;
        this.f27452b = gVar;
        this.f27453c = i10;
    }

    public final void onError(int error) {
        this.f27452b.c("error from checkRecognitionSupport: " + error);
        SpeechRecognizer speechRecognizer = this.f27453c.f31220a;
        if (speechRecognizer != null) {
            speechRecognizer.destroy();
        }
    }

    public final void onSupportResult(RecognitionSupport recognitionSupport) {
        Intrinsics.checkNotNullParameter(recognitionSupport, "recognitionSupport");
        new b(this.f27451a, this.f27452b.f27469i).b(recognitionSupport.getSupportedOnDeviceLanguages());
        SpeechRecognizer speechRecognizer = this.f27453c.f31220a;
        if (speechRecognizer != null) {
            speechRecognizer.destroy();
        }
    }
}
