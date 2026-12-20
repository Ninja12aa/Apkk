package com.google.gson.internal;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements ObjectConstructor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22447a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f22448b;

    public /* synthetic */ a(String str, int i10) {
        this.f22447a = i10;
        this.f22448b = str;
    }

    @Override // com.google.gson.internal.ObjectConstructor
    public final Object construct() {
        switch (this.f22447a) {
            case 0:
                return ConstructorConstructor.lambda$newDefaultConstructor$7(this.f22448b);
            default:
                return ConstructorConstructor.lambda$get$4(this.f22448b);
        }
    }
}
