package com.medallia.digital.medallia_digital;

import android.util.Log;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.List;
import p174kotlin.Metadata;
import p174kotlin.collections.C2979o;
import p174kotlin.collections.p;

/* JADX INFO: compiled from: platform_channels.g.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u001a\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002\u001a\u0018\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0006H\u0002\u001a\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002¨\u0006\u000b"}, d2 = {"wrapResult", "", "", "result", "wrapError", Constants.EXCEPTION, "", "createConnectionError", "Lcom/medallia/digital/medallia_digital/FlutterError;", "channelName", "", "medallia_digital_flutter_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class Platform_channels_gKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final FlutterError createConnectionError(String str) {
        return new FlutterError("channel-error", android.support.v4.media.session.c.k("Unable to establish connection on channel: '", str, "'."), "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<Object> wrapError(Throwable th) {
        if (th instanceof FlutterError) {
            FlutterError flutterError = (FlutterError) th;
            return p.g(flutterError.getCode(), flutterError.getMessage(), flutterError.getDetails());
        }
        return p.g(th.getClass().getSimpleName(), th.toString(), "Cause: " + th.getCause() + ", Stacktrace: " + Log.getStackTraceString(th));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<Object> wrapResult(Object obj) {
        return C2979o.c(obj);
    }
}
