package g5;

import O3.y;
import android.util.Log;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: g5.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1007a implements InterfaceC1011e {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC1009c f7639a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y f7640b;

    public C1007a(y yVar, InterfaceC1009c interfaceC1009c) {
        this.f7640b = yVar;
        this.f7639a = interfaceC1009c;
    }

    @Override // g5.InterfaceC1011e
    public final void a(ByteBuffer byteBuffer) {
        y yVar = this.f7640b;
        try {
            this.f7639a.K(((InterfaceC1018l) yVar.f3286M).b(byteBuffer));
        } catch (RuntimeException e5) {
            Log.e("BasicMessageChannel#" + ((String) yVar.f3284H), "Failed to handle message reply", e5);
        }
    }
}
