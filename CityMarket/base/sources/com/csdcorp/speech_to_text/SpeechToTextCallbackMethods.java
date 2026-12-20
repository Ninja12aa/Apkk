package com.csdcorp.speech_to_text;

import org.jetbrains.annotations.NotNull;
import p092fd.a;
import p092fd.b;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: SpeechToTextPlugin.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/csdcorp/speech_to_text/SpeechToTextCallbackMethods;", "", "<init>", "(Ljava/lang/String;I)V", "textRecognition", "notifyStatus", "notifyError", "soundLevelChange", "speech_to_text_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum SpeechToTextCallbackMethods {
    textRecognition,
    notifyStatus,
    notifyError,
    soundLevelChange;

    private static final /* synthetic */ a $ENTRIES = b.a(values());

    @NotNull
    public static a<SpeechToTextCallbackMethods> getEntries() {
        return $ENTRIES;
    }
}
