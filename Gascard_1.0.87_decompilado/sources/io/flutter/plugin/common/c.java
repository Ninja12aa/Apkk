package io.flutter.plugin.common;

import android.util.Log;
import g5.C1015i;
import g5.InterfaceC1011e;
import io.flutter.plugin.common.MethodChannel;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c implements InterfaceC1011e {

    /* renamed from: a, reason: collision with root package name */
    public final MethodChannel.Result f7820a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MethodChannel f7821b;

    public c(MethodChannel methodChannel, MethodChannel.Result result) {
        this.f7821b = methodChannel;
        this.f7820a = result;
    }

    @Override // g5.InterfaceC1011e
    public final void a(ByteBuffer byteBuffer) {
        MethodChannel methodChannel = this.f7821b;
        MethodChannel.Result result = this.f7820a;
        try {
            if (byteBuffer == null) {
                result.b();
            } else {
                try {
                    result.a(methodChannel.f7814c.e(byteBuffer));
                } catch (C1015i e5) {
                    result.c(e5.f7643H, e5.getMessage(), e5.f7644L);
                }
            }
        } catch (RuntimeException e6) {
            Log.e("MethodChannel#" + methodChannel.f7813b, "Failed to handle method call result", e6);
        }
    }
}
