package io.flutter.view;

import com.google.android.libraries.barhopper.RecognitionOptions;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public enum e {
    ACCESSIBLE_NAVIGATION(1),
    INVERT_COLORS(2),
    DISABLE_ANIMATIONS(4),
    BOLD_TEXT(8),
    REDUCE_MOTION(16),
    HIGH_CONTRAST(32),
    ON_OFF_SWITCH_LABELS(64),
    NO_ANNOUNCE(RecognitionOptions.ITF),
    NO_AUTO_PLAY_ANIMATED_IMAGES(RecognitionOptions.QR_CODE),
    NO_AUTO_PLAY_VIDEOS(RecognitionOptions.UPC_A),
    DETERMINISTIC_CURSOR(RecognitionOptions.UPC_E);

    final int value;

    e(int i6) {
        this.value = i6;
    }
}
