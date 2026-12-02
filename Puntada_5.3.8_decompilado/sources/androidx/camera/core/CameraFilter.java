package androidx.camera.core;

import androidx.camera.core.impl.Identifier;
import java.util.List;

/* loaded from: classes.dex */
public interface CameraFilter {
    public static final Identifier DEFAULT_ID = Identifier.create(new Object());

    List filter(List list);

    Identifier getIdentifier();

    /* renamed from: androidx.camera.core.CameraFilter$-CC, reason: invalid class name */
    /* loaded from: classes.dex */
    public abstract /* synthetic */ class CC {
    }
}
