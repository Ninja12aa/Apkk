package com.google.protobuf;

import androidx.datastore.preferences.protobuf.C0621d;
import java.util.Iterator;

/* renamed from: com.google.protobuf.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1232i extends AbstractC1236k {
    private static final long serialVersionUID = 1;

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C0621d(this);
    }
}
