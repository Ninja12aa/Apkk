package io.flutter.plugins.firebase.messaging;

import P7.i;
import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Collections;
import java.util.List;

@Keep
/* loaded from: classes.dex */
public class FlutterFirebaseAppRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public List<Z4.a> getComponents() {
        return Collections.singletonList(i.f("flutter-fire-fcm", "15.2.10"));
    }
}
