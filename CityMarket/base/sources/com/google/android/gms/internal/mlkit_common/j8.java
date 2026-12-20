package com.google.android.gms.internal.mlkit_common;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes.dex */
public final class j8 implements InterfaceC2058g8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f18839a;

    public j8(Context context, i8 i8Var) {
        ArrayList arrayList = new ArrayList();
        this.f18839a = arrayList;
        if (i8Var.c()) {
            arrayList.add(new w8(context, i8Var));
        }
    }

    @Override // com.google.android.gms.internal.mlkit_common.InterfaceC2058g8
    public final void a(InterfaceC2048f8 interfaceC2048f8) {
        Iterator it = this.f18839a.iterator();
        while (it.hasNext()) {
            ((InterfaceC2058g8) it.next()).a(interfaceC2048f8);
        }
    }
}
