package com.google.crypto.tink.shaded.protobuf;

import java.util.List;

/* JADX INFO: compiled from: UninitializedMessageException.java */
/* JADX INFO: loaded from: classes.dex */
public class k0 extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<String> f21344a;

    public k0(Q q10) {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }

    public k0(List<String> list) {
        StringBuilder sb2 = new StringBuilder("Message missing required fields: ");
        boolean z10 = true;
        for (String str : list) {
            if (z10) {
                z10 = false;
            } else {
                sb2.append(", ");
            }
            sb2.append(str);
        }
        super(sb2.toString());
        this.f21344a = list;
    }
}
