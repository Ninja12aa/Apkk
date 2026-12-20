package N;

import androidx.camera.core.InterfaceC1414b0;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: RgbaImageProxy.java */
/* JADX INFO: loaded from: classes.dex */
public class K implements InterfaceC1414b0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4754a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f4755b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ByteBuffer f4756c;

    public K(int i10, int i11, ByteBuffer byteBuffer) {
        this.f4754a = i10;
        this.f4755b = i11;
        this.f4756c = byteBuffer;
    }

    @Override // androidx.camera.core.InterfaceC1414b0.a
    public final int a() {
        return this.f4754a;
    }

    @Override // androidx.camera.core.InterfaceC1414b0.a
    public final int b() {
        return this.f4755b;
    }

    @Override // androidx.camera.core.InterfaceC1414b0.a
    public final ByteBuffer getBuffer() {
        return this.f4756c;
    }
}
