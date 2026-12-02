package com.google.android.datatransport.runtime;

import com.google.android.datatransport.Transformer;
import com.google.android.datatransport.Transport;
import com.google.android.datatransport.TransportScheduleCallback;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class n implements Transport {

    /* renamed from: a, reason: collision with root package name */
    private final k f6812a;

    /* renamed from: b, reason: collision with root package name */
    private final String f6813b;

    /* renamed from: c, reason: collision with root package name */
    private final c1.b f6814c;

    /* renamed from: d, reason: collision with root package name */
    private final Transformer f6815d;

    /* renamed from: e, reason: collision with root package name */
    private final TransportInternal f6816e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public n(k kVar, String str, c1.b bVar, Transformer transformer, TransportInternal transportInternal) {
        this.f6812a = kVar;
        this.f6813b = str;
        this.f6814c = bVar;
        this.f6815d = transformer;
        this.f6816e = transportInternal;
    }

    @Override // com.google.android.datatransport.Transport
    public void a(c1.c cVar) {
        b(cVar, new TransportScheduleCallback() { // from class: com.google.android.datatransport.runtime.m
            @Override // com.google.android.datatransport.TransportScheduleCallback
            public final void a(Exception exc) {
                n.c(exc);
            }
        });
    }

    @Override // com.google.android.datatransport.Transport
    public void b(c1.c cVar, TransportScheduleCallback transportScheduleCallback) {
        this.f6816e.a(j.a().e(this.f6812a).c(cVar).f(this.f6813b).d(this.f6815d).b(this.f6814c).a(), transportScheduleCallback);
    }

    public static /* synthetic */ void c(Exception exc) {
    }
}
