package s4;

import android.content.Intent;
import dev.fluttercommunity.plus.share.SharePlusPendingIntent;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.PluginRegistry;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: s4.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1736c implements PluginRegistry.ActivityResultListener {

    /* renamed from: S, reason: collision with root package name */
    public MethodChannel.Result f11751S;

    /* renamed from: T, reason: collision with root package name */
    public AtomicBoolean f11752T;

    @Override // io.flutter.plugin.common.PluginRegistry.ActivityResultListener
    public final boolean onActivityResult(int i5, int i6, Intent intent) {
        MethodChannel.Result result;
        if (i5 != 22643) {
            return false;
        }
        String str = SharePlusPendingIntent.f8457a;
        if (this.f11752T.compareAndSet(false, true) && (result = this.f11751S) != null) {
            result.success(str);
            this.f11751S = null;
        }
        return true;
    }
}
