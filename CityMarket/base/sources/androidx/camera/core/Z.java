package androidx.camera.core;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: ImageProcessingUtil.java */
/* JADX INFO: loaded from: classes.dex */
public class Z implements InterfaceC1414b0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13591a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ByteBuffer f13592b;

    public Z(ImageProcessingUtil.a aVar, int i10, ByteBuffer byteBuffer) {
        this.f13591a = i10;
        this.f13592b = byteBuffer;
    }

    @Override // androidx.camera.core.InterfaceC1414b0.a
    public final int a() {
        return this.f13591a;
    }

    @Override // androidx.camera.core.InterfaceC1414b0.a
    public final int b() {
        return 1;
    }

    @Override // androidx.camera.core.InterfaceC1414b0.a
    public final ByteBuffer getBuffer() {
        return this.f13592b;
    }
}
