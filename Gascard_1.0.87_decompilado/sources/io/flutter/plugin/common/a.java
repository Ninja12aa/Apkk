package io.flutter.plugin.common;

import X4.f;
import io.flutter.plugin.common.MethodChannel;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class a implements MethodChannel.Result {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f7816a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f7817b;

    public a(b bVar, f fVar) {
        this.f7817b = bVar;
        this.f7816a = fVar;
    }

    @Override // io.flutter.plugin.common.MethodChannel.Result
    public final void a(Object obj) {
        this.f7816a.a(this.f7817b.f7819L.f7814c.a(obj));
    }

    @Override // io.flutter.plugin.common.MethodChannel.Result
    public final void b() {
        this.f7816a.a(null);
    }

    @Override // io.flutter.plugin.common.MethodChannel.Result
    public final void c(String str, String str2, Object obj) {
        this.f7816a.a(this.f7817b.f7819L.f7814c.c(str, str2, obj));
    }
}
