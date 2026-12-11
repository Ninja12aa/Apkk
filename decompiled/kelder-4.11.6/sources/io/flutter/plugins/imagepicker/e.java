package io.flutter.plugins.imagepicker;

import io.flutter.plugins.imagepicker.ImagePickerDelegate;

/* loaded from: classes.dex */
public final /* synthetic */ class e implements ImagePickerDelegate.OnPathReadyListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10168a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ImagePickerDelegate f10169b;

    public /* synthetic */ e(ImagePickerDelegate imagePickerDelegate, int i5) {
        this.f10168a = i5;
        this.f10169b = imagePickerDelegate;
    }

    @Override // io.flutter.plugins.imagepicker.ImagePickerDelegate.OnPathReadyListener
    public final void onPathReady(String str) {
        switch (this.f10168a) {
            case 0:
                this.f10169b.lambda$handleCaptureImageResult$7(str);
                break;
            default:
                this.f10169b.finishWithSuccess(str);
                break;
        }
    }
}
