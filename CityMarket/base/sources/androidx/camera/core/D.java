package androidx.camera.core;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: CaptureBundles.java */
/* JADX INFO: loaded from: classes.dex */
public final class D implements O.I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<androidx.camera.core.impl.j> f13455a;

    public D(List<androidx.camera.core.impl.j> list) {
        if (list == null || list.isEmpty()) {
            throw new IllegalArgumentException("Cannot set an empty CaptureStage list.");
        }
        this.f13455a = Collections.unmodifiableList(new ArrayList(list));
    }

    @Override // O.I
    public final List<androidx.camera.core.impl.j> a() {
        return this.f13455a;
    }
}
