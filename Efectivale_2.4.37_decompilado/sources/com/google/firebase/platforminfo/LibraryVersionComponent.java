package com.google.firebase.platforminfo;

import android.content.Context;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.firebase.components.n;
import com.google.firebase.platforminfo.d;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class LibraryVersionComponent {

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface VersionExtractor<T> {
        String a(Object obj);
    }

    public static com.google.firebase.components.d b(String str, String str2) {
        return com.google.firebase.components.d.j(d.a(str, str2), d.class);
    }

    public static com.google.firebase.components.d c(final String str, final VersionExtractor versionExtractor) {
        return com.google.firebase.components.d.k(d.class).b(n.j(Context.class)).f(new ComponentFactory() { // from class: h4.c
            @Override // com.google.firebase.components.ComponentFactory
            public final Object a(ComponentContainer componentContainer) {
                d a7;
                a7 = d.a(str, versionExtractor.a((Context) componentContainer.a(Context.class)));
                return a7;
            }
        }).d();
    }
}
