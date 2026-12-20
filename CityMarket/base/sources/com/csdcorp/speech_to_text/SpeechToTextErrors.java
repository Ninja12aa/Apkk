package com.csdcorp.speech_to_text;

import com.huawei.hms.android.SystemUtils;
import org.jetbrains.annotations.NotNull;
import p092fd.a;
import p092fd.b;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: SpeechToTextPlugin.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/csdcorp/speech_to_text/SpeechToTextErrors;", "", "<init>", "(Ljava/lang/String;I)V", "multipleRequests", "unimplemented", "noLanguageIntent", "recognizerNotAvailable", "missingOrInvalidArg", "missingContext", SystemUtils.UNKNOWN, "speech_to_text_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum SpeechToTextErrors {
    multipleRequests,
    unimplemented,
    noLanguageIntent,
    recognizerNotAvailable,
    missingOrInvalidArg,
    missingContext,
    unknown;

    private static final /* synthetic */ a $ENTRIES = b.a(values());

    @NotNull
    public static a<SpeechToTextErrors> getEntries() {
        return $ENTRIES;
    }
}
