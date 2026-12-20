package androidx.camera.camera2.impl;

import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p316te.C3311w0;
import p364x.C3346a;

/* JADX INFO: compiled from: UseCaseCamera.kt */
/* JADX INFO: loaded from: classes.dex */
public interface Q0 {
    @Nullable
    Object a(int i10, int i11, int i12, @NotNull C3346a.C0488a c0488a);

    @NotNull
    p316te.M b(boolean z10, @NotNull Set set);

    @NotNull
    UseCaseCameraRequestControl c();

    @NotNull
    C3311w0 close();

    default void d(boolean z10) {
    }

    void start();
}
