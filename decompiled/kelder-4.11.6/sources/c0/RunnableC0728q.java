package c0;

import X2.AbstractC0310q3;
import a0.AbstractC0599a;
import android.media.MediaCodec;
import android.os.Bundle;
import android.util.Range;
import androidx.camera.video.internal.compat.quirk.AudioEncoderIgnoresInputTimestampQuirk;
import androidx.camera.video.internal.compat.quirk.VideoEncoderSuspendDoesNotIncludeSuspendTimeQuirk;
import u.AbstractC1781v;

/* renamed from: c0.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0728q implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f6457S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ C0736y f6458T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ long f6459U;

    public /* synthetic */ RunnableC0728q(C0736y c0736y, long j, int i5) {
        this.f6457S = i5;
        this.f6458T = c0736y;
        this.f6459U = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6457S) {
            case 0:
                C0736y c0736y = this.f6458T;
                switch (AbstractC1781v.j(c0736y.f6494D)) {
                    case 0:
                    case 2:
                    case 3:
                    case 5:
                    case 7:
                        return;
                    case 1:
                        long j = this.f6459U;
                        B5.a.b(c0736y.f6495a, "Pause on ".concat(AbstractC0310q3.a(j)));
                        c0736y.f6508o.addLast(Range.create(Long.valueOf(j), Long.MAX_VALUE));
                        c0736y.i(3);
                        return;
                    case 4:
                        c0736y.i(6);
                        return;
                    case 6:
                    case 8:
                        throw new IllegalStateException("Encoder is released");
                    default:
                        throw new IllegalStateException("Unknown state: ".concat(android.support.v4.media.session.a.B(c0736y.f6494D)));
                }
            default:
                C0736y c0736y2 = this.f6458T;
                long j6 = this.f6459U;
                switch (AbstractC1781v.j(c0736y2.f6494D)) {
                    case 0:
                        c0736y2.f6516w = null;
                        B5.a.b(c0736y2.f6495a, "Start on ".concat(AbstractC0310q3.a(j6)));
                        try {
                            if (c0736y2.f6519z) {
                                c0736y2.h();
                            }
                            c0736y2.f6513t = Range.create(Long.valueOf(j6), Long.MAX_VALUE);
                            c0736y2.f6499e.start();
                            InterfaceC0722k interfaceC0722k = c0736y2.f6500f;
                            if (interfaceC0722k instanceof C0732u) {
                                ((C0732u) interfaceC0722k).b(true);
                            }
                            c0736y2.i(2);
                            return;
                        } catch (MediaCodec.CodecException e6) {
                            c0736y2.b(1, e6.getMessage(), e6);
                            return;
                        }
                    case 1:
                    case 4:
                    case 7:
                        return;
                    case 2:
                        c0736y2.f6516w = null;
                        Range range = (Range) c0736y2.f6508o.removeLast();
                        v0.e.g(range != null && ((Long) range.getUpper()).longValue() == Long.MAX_VALUE, "There should be a \"pause\" before \"resume\"");
                        Long l6 = (Long) range.getLower();
                        long longValue = l6.longValue();
                        c0736y2.f6508o.addLast(Range.create(l6, Long.valueOf(j6)));
                        B5.a.b(c0736y2.f6495a, "Resume on " + AbstractC0310q3.a(j6) + "\nPaused duration = " + AbstractC0310q3.a(j6 - longValue));
                        if ((c0736y2.f6497c || AbstractC0599a.f5117a.c(AudioEncoderIgnoresInputTimestampQuirk.class) == null) && (!c0736y2.f6497c || AbstractC0599a.f5117a.c(VideoEncoderSuspendDoesNotIncludeSuspendTimeQuirk.class) == null)) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("drop-input-frames", 0);
                            c0736y2.f6499e.setParameters(bundle);
                            InterfaceC0722k interfaceC0722k2 = c0736y2.f6500f;
                            if (interfaceC0722k2 instanceof C0732u) {
                                ((C0732u) interfaceC0722k2).b(true);
                            }
                        }
                        if (c0736y2.f6497c) {
                            c0736y2.g();
                        }
                        c0736y2.i(2);
                        return;
                    case 3:
                    case 5:
                        c0736y2.i(5);
                        return;
                    case 6:
                    case 8:
                        throw new IllegalStateException("Encoder is released");
                    default:
                        throw new IllegalStateException("Unknown state: ".concat(android.support.v4.media.session.a.B(c0736y2.f6494D)));
                }
        }
    }
}
