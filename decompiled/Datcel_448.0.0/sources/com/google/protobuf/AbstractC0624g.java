package com.google.protobuf;

import androidx.datastore.preferences.protobuf.C0368d;
import java.util.Iterator;

/* renamed from: com.google.protobuf.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0624g extends AbstractC0626i {
    private static final long serialVersionUID = 1;

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C0368d(this);
    }
}
