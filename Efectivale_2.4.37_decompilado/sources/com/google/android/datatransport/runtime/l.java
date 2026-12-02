package com.google.android.datatransport.runtime;

import com.google.android.datatransport.Transformer;
import com.google.android.datatransport.Transport;
import com.google.android.datatransport.TransportFactory;
import java.util.Set;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class l implements TransportFactory {

    /* renamed from: a, reason: collision with root package name */
    private final Set f6809a;

    /* renamed from: b, reason: collision with root package name */
    private final k f6810b;

    /* renamed from: c, reason: collision with root package name */
    private final TransportInternal f6811c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public l(Set set, k kVar, TransportInternal transportInternal) {
        this.f6809a = set;
        this.f6810b = kVar;
        this.f6811c = transportInternal;
    }

    @Override // com.google.android.datatransport.TransportFactory
    public Transport a(String str, Class cls, c1.b bVar, Transformer transformer) {
        if (this.f6809a.contains(bVar)) {
            return new n(this.f6810b, str, bVar, transformer, this.f6811c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", bVar, this.f6809a));
    }
}
