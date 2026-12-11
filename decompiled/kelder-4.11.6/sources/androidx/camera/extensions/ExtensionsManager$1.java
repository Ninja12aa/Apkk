package androidx.camera.extensions;

import B.InterfaceC0032u;
import androidx.camera.extensions.impl.InitializerImpl;
import androidx.concurrent.futures.k;

/* loaded from: classes.dex */
class ExtensionsManager$1 implements InitializerImpl.OnExtensionsInitializedCallback {
    final /* synthetic */ InterfaceC0032u val$cameraProvider;
    final /* synthetic */ k val$completer;

    public ExtensionsManager$1(k kVar, InterfaceC0032u interfaceC0032u) {
        this.val$completer = kVar;
        this.val$cameraProvider = interfaceC0032u;
    }

    public void onFailure(int i5) {
        B5.a.c("ExtensionsManager", "Failed to initialize extensions");
        k kVar = this.val$completer;
        ExtensionsManager$ExtensionsAvailability extensionsManager$ExtensionsAvailability = ExtensionsManager$ExtensionsAvailability.LIBRARY_AVAILABLE;
        kVar.b(a.a());
    }

    public void onSuccess() {
        B5.a.b("ExtensionsManager", "Successfully initialized extensions");
        k kVar = this.val$completer;
        ExtensionsManager$ExtensionsAvailability extensionsManager$ExtensionsAvailability = ExtensionsManager$ExtensionsAvailability.LIBRARY_AVAILABLE;
        kVar.b(a.a());
    }
}
