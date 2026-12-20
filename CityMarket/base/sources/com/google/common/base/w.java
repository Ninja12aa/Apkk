package com.google.common.base;

import java.util.Iterator;

/* JADX INFO: compiled from: Splitter.java */
/* JADX INFO: loaded from: classes.dex */
public class w implements Iterable<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CharSequence f20541a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x f20542b;

    public w(x xVar, CharSequence charSequence) {
        this.f20542b = xVar;
        this.f20541a = charSequence;
    }

    @Override // java.lang.Iterable
    public final Iterator<String> iterator() {
        x xVar = this.f20542b;
        return xVar.f20545c.a(xVar, this.f20541a);
    }

    public final String toString() {
        j jVarB = j.b(", ");
        StringBuilder sb2 = new StringBuilder();
        sb2.append('[');
        jVarB.a(sb2, iterator());
        sb2.append(']');
        return sb2.toString();
    }
}
