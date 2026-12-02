package s0;

import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class F implements InterfaceC1644b {

    /* renamed from: a, reason: collision with root package name */
    public final File f12613a;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicBoolean f12614b = new AtomicBoolean(false);

    public F(File file) {
        this.f12613a = file;
    }

    @Override // s0.InterfaceC1644b
    public final void close() {
        this.f12614b.set(true);
    }
}
