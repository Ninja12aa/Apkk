package L0;

import android.os.Build;

/* loaded from: classes.dex */
public final /* synthetic */ class j implements x {

    /* renamed from: a, reason: collision with root package name */
    public static final j f4183a = new j();

    /* renamed from: b, reason: collision with root package name */
    public static final j f4184b = new j();

    @Override // L0.x
    public int e(Object obj) {
        String str = ((o) obj).f4186a;
        if (str.startsWith("OMX.google") || str.startsWith("c2.android")) {
            return 1;
        }
        return (Build.VERSION.SDK_INT >= 26 || !str.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
    }
}
