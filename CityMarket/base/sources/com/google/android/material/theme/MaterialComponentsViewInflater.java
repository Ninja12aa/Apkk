package com.google.android.material.theme;

import F6.u;
import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import com.google.android.material.button.MaterialButton;
import p149j6.a;
import p158k.o;
import p253q.C3158c;
import p253q.C3160e;
import p253q.C3161f;
import p253q.C3175u;
import p253q.D;

/* JADX INFO: loaded from: classes.dex */
public class MaterialComponentsViewInflater extends o {
    @Override // p158k.o
    @NonNull
    public final C3158c a(@NonNull Context context, AttributeSet attributeSet) {
        return new u(context, attributeSet);
    }

    @Override // p158k.o
    @NonNull
    public final C3160e b(@NonNull Context context, @NonNull AttributeSet attributeSet) {
        return new MaterialButton(context, attributeSet);
    }

    @Override // p158k.o
    @NonNull
    public final C3161f c(Context context, AttributeSet attributeSet) {
        return new a(context, attributeSet);
    }

    @Override // p158k.o
    @NonNull
    public final C3175u d(Context context, AttributeSet attributeSet) {
        return new p356w6.a(context, attributeSet);
    }

    @Override // p158k.o
    @NonNull
    public final D e(Context context, AttributeSet attributeSet) {
        return new G6.a(context, attributeSet);
    }
}
