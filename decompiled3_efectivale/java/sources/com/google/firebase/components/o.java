package com.google.firebase.components;

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class o extends p {

    /* renamed from: b, reason: collision with root package name */
    private final List f10347b;

    public o(List list) {
        super("Dependency cycle detected: " + Arrays.toString(list.toArray()));
        this.f10347b = list;
    }
}
