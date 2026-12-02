package com.google.android.gms.internal.auth;

import android.database.ContentObserver;
import android.os.Handler;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: com.google.android.gms.internal.auth.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0794f extends ContentObserver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6605a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0794f(Handler handler, int i6) {
        super(handler);
        this.f6605a = i6;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z3) {
        switch (this.f6605a) {
            case 0:
                AbstractC0796g.f6609d.set(true);
                return;
            default:
                C0809p.f6656i.incrementAndGet();
                return;
        }
    }
}
