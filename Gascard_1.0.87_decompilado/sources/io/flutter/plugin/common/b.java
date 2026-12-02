package io.flutter.plugin.common;

import X4.f;
import android.util.Log;
import g5.InterfaceC1010d;
import g5.InterfaceC1019m;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b implements InterfaceC1010d {

    /* renamed from: H, reason: collision with root package name */
    public final d f7818H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ MethodChannel f7819L;

    public b(MethodChannel methodChannel, d dVar) {
        this.f7819L = methodChannel;
        this.f7818H = dVar;
    }

    @Override // g5.InterfaceC1010d
    public final void t(ByteBuffer byteBuffer, f fVar) {
        MethodChannel methodChannel = this.f7819L;
        InterfaceC1019m interfaceC1019m = methodChannel.f7814c;
        try {
            this.f7818H.onMethodCall(interfaceC1019m.d(byteBuffer), new a(this, fVar));
        } catch (RuntimeException e5) {
            Log.e("MethodChannel#" + methodChannel.f7813b, "Failed to handle method call", e5);
            fVar.a(interfaceC1019m.b(e5.getMessage(), Log.getStackTraceString(e5)));
        }
    }
}
