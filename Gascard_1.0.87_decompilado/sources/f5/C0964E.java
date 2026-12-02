package f5;

import g5.C1025s;
import io.flutter.plugin.common.MethodChannel;
import java.util.HashMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: f5.E, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0964E {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f7501a;

    /* renamed from: b, reason: collision with root package name */
    public byte[] f7502b;

    /* renamed from: c, reason: collision with root package name */
    public final MethodChannel f7503c;

    /* renamed from: d, reason: collision with root package name */
    public io.flutter.plugin.common.a f7504d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f7505e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f7506f;

    public C0964E(X4.b bVar, boolean z3) {
        MethodChannel methodChannel = new MethodChannel(bVar, "flutter/restoration", C1025s.f7650a, null);
        this.f7505e = false;
        this.f7506f = false;
        C0963D c0963d = new C0963D(this);
        this.f7503c = methodChannel;
        this.f7501a = z3;
        methodChannel.b(c0963d);
    }

    public static HashMap a(byte[] bArr) {
        HashMap hashMap = new HashMap();
        hashMap.put("enabled", Boolean.TRUE);
        hashMap.put("data", bArr);
        return hashMap;
    }
}
