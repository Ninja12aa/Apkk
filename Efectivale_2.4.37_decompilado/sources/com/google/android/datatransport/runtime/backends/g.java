package com.google.android.datatransport.runtime.backends;

import android.content.Context;
import com.google.android.datatransport.runtime.time.Clock;
import com.google.android.datatransport.runtime.time.Monotonic;
import com.google.android.datatransport.runtime.time.WallTime;
import javax.inject.Inject;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
class g {

    /* renamed from: a, reason: collision with root package name */
    private final Context f6777a;

    /* renamed from: b, reason: collision with root package name */
    private final Clock f6778b;

    /* renamed from: c, reason: collision with root package name */
    private final Clock f6779c;

    /* JADX INFO: Access modifiers changed from: package-private */
    @Inject
    public g(Context context, @WallTime Clock clock, @Monotonic Clock clock2) {
        this.f6777a = context;
        this.f6778b = clock;
        this.f6779c = clock2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public f a(String str) {
        return f.a(this.f6777a, this.f6778b, this.f6779c, str);
    }
}
