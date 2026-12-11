package io.sentry.android.replay.util;

import com.facebook.internal.ServerProtocol;
import kotlin.Metadata;
import kotlin.text.StringsKt;

/* compiled from: SentryReplayDebug.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lio/sentry/android/replay/util/SentryReplayDebug;", "", "()V", "FAIL_FAST_PROPERTY", "", "failFast", "", "getFailFast", "()Z", "sentry-android-replay_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class SentryReplayDebug {
    public static final int $stable = 0;
    private static final String FAIL_FAST_PROPERTY = "io.sentry.replay.compose.fail-fast";
    public static final SentryReplayDebug INSTANCE = new SentryReplayDebug();

    private SentryReplayDebug() {
    }

    public final boolean getFailFast() {
        return StringsKt.equals(ServerProtocol.DIALOG_RETURN_SCOPES_TRUE, System.getProperty(FAIL_FAST_PROPERTY), true);
    }
}
