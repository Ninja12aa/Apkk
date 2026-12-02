package io.flutter.view;

import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.provider.Settings;
import io.flutter.embedding.engine.FlutterJNI;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b extends ContentObserver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f8359a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(k kVar, Handler handler) {
        super(handler);
        this.f8359a = kVar;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z3, Uri uri) {
        k kVar = this.f8359a;
        if (kVar.f8447u) {
            return;
        }
        if (Settings.Global.getFloat(kVar.f8433f, "transition_animation_scale", 1.0f) == 0.0f) {
            kVar.f8438l = e.DISABLE_ANIMATIONS.value | kVar.f8438l;
        } else {
            kVar.f8438l = (~e.DISABLE_ANIMATIONS.value) & kVar.f8438l;
        }
        e3.m mVar = kVar.f8429b;
        ((FlutterJNI) mVar.f7338Q).setAccessibilityFeatures(kVar.f8438l);
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z3) {
        onChange(z3, null);
    }
}
