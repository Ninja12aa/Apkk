package com.google.android.gms.internal.mlkit_common;

import androidx.datastore.preferences.protobuf.C1443e;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes.dex */
public final class W1 implements G7.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final W1 f18738a = new W1();

    static {
        G7.c.b bVar = new G7.c.b("initialImageUriCount");
        C2203x c2203x = new C2203x();
        c2203x.f19104a = 1;
        G7.c.b bVarL = C1443e.l(c2203x, bVar, "defaultCaptureMode");
        C2203x c2203x2 = new C2203x();
        c2203x2.f19104a = 2;
        G7.c.b bVarL2 = C1443e.l(c2203x2, bVarL, "flashModeChangeAllowed");
        C2203x c2203x3 = new C2203x();
        c2203x3.f19104a = 3;
        G7.c.b bVarL3 = C1443e.l(c2203x3, bVarL2, "galleryImportAllowed");
        C2203x c2203x4 = new C2203x();
        c2203x4.f19104a = 4;
        G7.c.b bVarL4 = C1443e.l(c2203x4, bVarL3, "multiPageAllowed");
        C2203x c2203x5 = new C2203x();
        c2203x5.f19104a = 5;
        G7.c.b bVarL5 = C1443e.l(c2203x5, bVarL4, "filterAllowed");
        C2203x c2203x6 = new C2203x();
        c2203x6.f19104a = 6;
        G7.c.b bVarL6 = C1443e.l(c2203x6, bVarL5, "targetResolutionWidth");
        C2203x c2203x7 = new C2203x();
        c2203x7.f19104a = 7;
        G7.c.b bVarL7 = C1443e.l(c2203x7, bVarL6, "targetResolutionHeight");
        C2203x c2203x8 = new C2203x();
        c2203x8.f19104a = 8;
        G7.c.b bVarL8 = C1443e.l(c2203x8, bVarL7, "resultFormats");
        C2203x c2203x9 = new C2203x();
        c2203x9.f19104a = 9;
        G7.c.b bVarL9 = C1443e.l(c2203x9, bVarL8, "pageEditListenerSet");
        C2203x c2203x10 = new C2203x();
        c2203x10.f19104a = 10;
        bVarL9.b(c2203x10.b());
        bVarL9.a();
        G7.c.b bVar2 = new G7.c.b("shadowRemovalAllowed");
        C2203x c2203x11 = new C2203x();
        c2203x11.f19104a = 11;
        G7.c.b bVarL10 = C1443e.l(c2203x11, bVar2, "stainRemovalAllowed");
        C2203x c2203x12 = new C2203x();
        c2203x12.f19104a = 12;
        G7.c.b bVarL11 = C1443e.l(c2203x12, bVarL10, "enableAllNewFeaturesByDefault");
        C2203x c2203x13 = new C2203x();
        c2203x13.f19104a = 13;
        G7.c.b bVarL12 = C1443e.l(c2203x13, bVarL11, "pageLimitMax");
        C2203x c2203x14 = new C2203x();
        c2203x14.f19104a = 14;
        G7.c.b bVarL13 = C1443e.l(c2203x14, bVarL12, "enableGalleryImportAutoTransform");
        C2203x c2203x15 = new C2203x();
        c2203x15.f19104a = 15;
        android.support.v4.media.session.c.s(c2203x15, bVarL13);
    }

    private W1() {
    }

    @Override // G7.a
    public final /* bridge */ /* synthetic */ void encode(Object obj, G7.e eVar) {
        throw null;
    }
}
