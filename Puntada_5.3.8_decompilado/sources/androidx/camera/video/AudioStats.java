package androidx.camera.video;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class AudioStats {
    private static final Set ERROR_STATES = Collections.unmodifiableSet(new HashSet(Arrays.asList(2, 3, 4)));

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract double getAudioAmplitudeInternal();

    public abstract int getAudioState();

    public abstract Throwable getErrorCause();

    /* JADX INFO: Access modifiers changed from: package-private */
    public static AudioStats of(int i, Throwable th, double d) {
        return new AutoValue_AudioStats(i, d, th);
    }
}
