package kotlinx.coroutines.internal;

import kotlin.Result;
import kotlin.ResultKt;

/* compiled from: FastServiceLoader.kt */
/* loaded from: classes2.dex */
public abstract class FastServiceLoaderKt {
    private static final boolean ANDROID_DETECTED;

    static {
        Object m353constructorimpl;
        try {
            Result.Companion companion = Result.Companion;
            m353constructorimpl = Result.m353constructorimpl(Class.forName("android.os.Build"));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            m353constructorimpl = Result.m353constructorimpl(ResultKt.createFailure(th));
        }
        ANDROID_DETECTED = Result.m356isSuccessimpl(m353constructorimpl);
    }

    public static final boolean getANDROID_DETECTED() {
        return ANDROID_DETECTED;
    }
}
