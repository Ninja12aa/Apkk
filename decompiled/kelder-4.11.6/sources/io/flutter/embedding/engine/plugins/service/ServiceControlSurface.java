package io.flutter.embedding.engine.plugins.service;

import android.app.Service;
import androidx.lifecycle.AbstractC0691p;

/* loaded from: classes.dex */
public interface ServiceControlSurface {
    void attachToService(Service service, AbstractC0691p abstractC0691p, boolean z2);

    void detachFromService();

    void onMoveToBackground();

    void onMoveToForeground();
}
