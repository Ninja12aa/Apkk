package j$.util;

import j$.util.stream.D2;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;

/* renamed from: j$.util.h, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final /* synthetic */ class C1210h implements DoubleConsumer {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10890a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f10891b;

    @Override // java.util.function.DoubleConsumer
    public final void accept(double d6) {
        switch (this.f10890a) {
            case 0:
                ((Consumer) this.f10891b).accept(Double.valueOf(d6));
                return;
            default:
                ((D2) this.f10891b).accept(d6);
                return;
        }
    }
}
