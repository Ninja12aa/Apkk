package O6;

import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.provider.Settings;
import io.flutter.embedding.engine.FlutterJNI;

/* loaded from: classes.dex */
public final class s extends ContentObserver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5140a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5141b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s(Object obj, Handler handler, int i9) {
        super(handler);
        this.f5140a = i9;
        this.f5141b = obj;
    }

    @Override // android.database.ContentObserver
    public boolean deliverSelfNotifications() {
        switch (this.f5140a) {
            case 0:
                return true;
            default:
                return super.deliverSelfNotifications();
        }
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z8, Uri uri) {
        switch (this.f5140a) {
            case 1:
                io.flutter.view.h hVar = (io.flutter.view.h) this.f5141b;
                if (!hVar.f12986u) {
                    if (Settings.Global.getFloat(hVar.f12973f, "transition_animation_scale", 1.0f) == 0.0f) {
                        hVar.l |= 4;
                    } else {
                        hVar.l &= -5;
                    }
                    ((FlutterJNI) hVar.f12969b.f16022c).setAccessibilityFeatures(hVar.l);
                    break;
                }
                break;
            default:
                super.onChange(z8, uri);
                break;
        }
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z8) {
        switch (this.f5140a) {
            case 0:
                super.onChange(z8);
                v vVar = (v) this.f5141b;
                if (vVar.f5170w != null) {
                    vVar.d();
                    break;
                }
                break;
            default:
                onChange(z8, null);
                break;
        }
    }
}
