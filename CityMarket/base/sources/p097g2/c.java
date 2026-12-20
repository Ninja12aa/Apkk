package p097g2;

import android.speech.SpeechRecognizer;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f27442b;

    public /* synthetic */ c(g.a aVar, g gVar) {
        this.f27441a = 2;
        this.f27442b = gVar;
    }

    public /* synthetic */ c(g gVar, int i10) {
        this.f27441a = i10;
        this.f27442b = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g gVar = this.f27442b;
        switch (this.f27441a) {
            case 0:
                gVar.c("Recognizer destroy");
                SpeechRecognizer speechRecognizer = gVar.f27476p;
                if (speechRecognizer != null) {
                    speechRecognizer.destroy();
                }
                gVar.f27476p = null;
                break;
            case 1:
                SpeechRecognizer speechRecognizer2 = gVar.f27476p;
                if (speechRecognizer2 != null) {
                    speechRecognizer2.startListening(gVar.f27477q);
                }
                break;
            default:
                int i10 = g.a.f27487b;
                gVar.f(false);
                break;
        }
    }
}
