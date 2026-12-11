package x1;

import Y2.S4;
import android.os.CountDownTimer;
import io.flutter.plugin.common.BasicMessageChannel;

/* loaded from: classes.dex */
public final class r extends CountDownTimer {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.s f12558a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ io.flutter.plugins.firebase.analytics.b f12559b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(kotlin.jvm.internal.s sVar, io.flutter.plugins.firebase.analytics.b bVar) {
        super(5000L, 5000L);
        this.f12558a = sVar;
        this.f12559b = bVar;
    }

    @Override // android.os.CountDownTimer
    public final void onFinish() {
        kotlin.jvm.internal.s sVar = this.f12558a;
        if (sVar.f10556S) {
            return;
        }
        sVar.f10556S = true;
        Boolean bool = Boolean.FALSE;
        io.flutter.plugins.firebase.analytics.b bVar = this.f12559b;
        Throwable a3 = F4.j.a(bool);
        BasicMessageChannel.Reply reply = bVar.f10063T;
        if (a3 != null) {
            reply.reply(S4.a(a3));
        } else {
            reply.reply(G4.l.e(bool));
        }
    }

    @Override // android.os.CountDownTimer
    public final void onTick(long j) {
    }
}
