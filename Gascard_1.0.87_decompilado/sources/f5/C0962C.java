package f5;

import android.util.Log;
import io.flutter.plugin.common.MethodChannel;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: f5.C, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0962C implements MethodChannel.Result {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ byte[] f7498a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0964E f7499b;

    public C0962C(C0964E c0964e, byte[] bArr) {
        this.f7499b = c0964e;
        this.f7498a = bArr;
    }

    @Override // io.flutter.plugin.common.MethodChannel.Result
    public final void a(Object obj) {
        this.f7499b.f7502b = this.f7498a;
    }

    @Override // io.flutter.plugin.common.MethodChannel.Result
    public final void c(String str, String str2, Object obj) {
        Log.e("RestorationChannel", "Error " + str + " while sending restoration data to framework: " + str2);
    }

    @Override // io.flutter.plugin.common.MethodChannel.Result
    public final void b() {
    }
}
