package C0;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import y0.C1525t;

/* renamed from: C0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0008b extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public final I f805a;

    /* renamed from: b, reason: collision with root package name */
    public final C1525t f806b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0010c f807c;

    public C0008b(C0010c c0010c, C1525t c1525t, I i9) {
        this.f807c = c0010c;
        this.f806b = c1525t;
        this.f805a = i9;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
            this.f806b.c(new A6.m(this, 2));
        }
    }
}
