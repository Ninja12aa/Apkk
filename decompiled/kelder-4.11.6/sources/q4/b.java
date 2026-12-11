package q4;

import android.app.ActivityManager;
import android.content.ContentResolver;
import android.content.pm.PackageManager;
import io.flutter.plugin.common.MethodChannel;

/* loaded from: classes.dex */
public final class b implements MethodChannel.MethodCallHandler {

    /* renamed from: S, reason: collision with root package name */
    public final PackageManager f11545S;

    /* renamed from: T, reason: collision with root package name */
    public final ActivityManager f11546T;

    /* renamed from: U, reason: collision with root package name */
    public final ContentResolver f11547U;

    public b(PackageManager packageManager, ActivityManager activityManager, ContentResolver contentResolver) {
        this.f11545S = packageManager;
        this.f11546T = activityManager;
        this.f11547U = contentResolver;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x00da, code lost:
    
        if (a5.o.o(r1, "generic") == false) goto L14;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0196 A[LOOP:1: B:24:0x0190->B:26:0x0196, LOOP_END] */
    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMethodCall(io.flutter.plugin.common.MethodCall r11, io.flutter.plugin.common.MethodChannel.Result r12) {
        /*
            Method dump skipped, instructions count: 585
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: q4.b.onMethodCall(io.flutter.plugin.common.MethodCall, io.flutter.plugin.common.MethodChannel$Result):void");
    }
}
