package Z;

import G.k;
import Y.g;
import android.app.Notification;
import android.content.Context;
import android.graphics.Insets;
import android.media.AudioRecord;
import android.media.AudioRecordingConfiguration;

/* loaded from: classes.dex */
public abstract class a {
    public static AudioRecordingConfiguration a(AudioRecord audioRecord) {
        return audioRecord.getActiveRecordingConfiguration();
    }

    public static String b(Context context) {
        return context.getOpPackageName();
    }

    public static boolean c(AudioRecordingConfiguration audioRecordingConfiguration) {
        return audioRecordingConfiguration.isClientSilenced();
    }

    public static Insets d(int i5, int i6, int i7, int i8) {
        return Insets.of(i5, i6, i7, i8);
    }

    public static void e(AudioRecord audioRecord, k kVar, g gVar) {
        audioRecord.registerAudioRecordingCallback(kVar, gVar);
    }

    public static void f(Notification.Builder builder, boolean z2) {
        builder.setAllowSystemGeneratedContextualActions(z2);
    }

    public static void g(Notification.Builder builder) {
        builder.setBubbleMetadata(null);
    }

    public static void h(Notification.Action.Builder builder) {
        builder.setContextual(false);
    }

    public static void i(AudioRecord audioRecord, g gVar) {
        audioRecord.unregisterAudioRecordingCallback(gVar);
    }
}
