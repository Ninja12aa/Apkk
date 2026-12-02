package com.google.firebase.components;

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class o extends p {

    /* renamed from: b, reason: collision with root package name */
    private final List f10347b;

    public o(List list) {
        super("Dependency cycle detected: " + Arrays.toString(list.toArray()));
        this.f10347b = list;
    }
}
