package io.flutter.embedding.engine;

import android.view.Surface;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
@Keep
public class FlutterOverlaySurface {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private final int f28938id;

    @NonNull
    private final Surface surface;

    public FlutterOverlaySurface(int i10, @NonNull Surface surface) {
        this.f28938id = i10;
        this.surface = surface;
    }

    public int getId() {
        return this.f28938id;
    }

    public Surface getSurface() {
        return this.surface;
    }
}
