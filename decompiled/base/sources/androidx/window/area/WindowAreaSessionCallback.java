package androidx.window.area;

/* compiled from: WindowAreaSessionCallback.kt */
/* loaded from: classes.dex */
public interface WindowAreaSessionCallback {
    void onSessionEnded(Throwable th);

    void onSessionStarted(WindowAreaSession windowAreaSession);
}
