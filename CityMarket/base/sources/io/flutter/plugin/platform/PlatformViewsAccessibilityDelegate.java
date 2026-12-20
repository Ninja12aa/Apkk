package io.flutter.plugin.platform;

import android.view.View;
import androidx.annotation.NonNull;
import io.flutter.view.AccessibilityBridge;

/* JADX INFO: loaded from: classes3.dex */
public interface PlatformViewsAccessibilityDelegate {
    void attachAccessibilityBridge(@NonNull AccessibilityBridge accessibilityBridge);

    void detachAccessibilityBridge();

    View getPlatformViewById(int i10);

    boolean usesVirtualDisplay(int i10);
}
