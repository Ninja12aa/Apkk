package E0;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.os.Build;
import v0.C1361d;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public final class B {

    /* renamed from: a, reason: collision with root package name */
    public static final B f1854a = new B();

    /* renamed from: b, reason: collision with root package name */
    public static final B f1855b = new B();

    public AudioTrack a(i iVar, C1361d c1361d, int i9, Context context) {
        int i10 = Build.VERSION.SDK_INT;
        String str = AbstractC1527v.f17731a;
        AudioTrack.Builder sessionId = new AudioTrack.Builder().setAudioAttributes(iVar.f1928d ? new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build() : (AudioAttributes) c1361d.a().f16873a).setAudioFormat(new AudioFormat.Builder().setSampleRate(iVar.f1926b).setChannelMask(iVar.f1927c).setEncoding(iVar.f1925a).build()).setTransferMode(1).setBufferSizeInBytes(iVar.f1930f).setSessionId(i9);
        if (i10 >= 29) {
            sessionId.setOffloadedPlayback(iVar.f1929e);
        }
        if (i10 >= 34 && context != null) {
            sessionId.setContext(context);
        }
        return sessionId.build();
    }
}
