package com.google.firebase;

import android.content.Context;
import c5.r;
import com.google.firebase.components.Component;
import java.lang.annotation.Annotation;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class FirebaseKt {
    public static final FirebaseApp app(Firebase firebase, String name) {
        l.f(firebase, "<this>");
        l.f(name, "name");
        FirebaseApp firebaseApp = FirebaseApp.getInstance(name);
        l.e(firebaseApp, "getInstance(...)");
        return firebaseApp;
    }

    private static final <T extends Annotation> Component<r> coroutineDispatcher() {
        throw new UnsupportedOperationException("This function has a reified type parameter and thus can only be inlined at compilation time, not called directly.");
    }

    public static final FirebaseApp getApp(Firebase firebase) {
        l.f(firebase, "<this>");
        FirebaseApp firebaseApp = FirebaseApp.getInstance();
        l.e(firebaseApp, "getInstance(...)");
        return firebaseApp;
    }

    public static final FirebaseOptions getOptions(Firebase firebase) {
        l.f(firebase, "<this>");
        FirebaseOptions options = getApp(Firebase.INSTANCE).getOptions();
        l.e(options, "getOptions(...)");
        return options;
    }

    public static final FirebaseApp initialize(Firebase firebase, Context context) {
        l.f(firebase, "<this>");
        l.f(context, "context");
        return FirebaseApp.initializeApp(context);
    }

    public static final FirebaseApp initialize(Firebase firebase, Context context, FirebaseOptions options) {
        l.f(firebase, "<this>");
        l.f(context, "context");
        l.f(options, "options");
        FirebaseApp initializeApp = FirebaseApp.initializeApp(context, options);
        l.e(initializeApp, "initializeApp(...)");
        return initializeApp;
    }

    public static final FirebaseApp initialize(Firebase firebase, Context context, FirebaseOptions options, String name) {
        l.f(firebase, "<this>");
        l.f(context, "context");
        l.f(options, "options");
        l.f(name, "name");
        FirebaseApp initializeApp = FirebaseApp.initializeApp(context, options, name);
        l.e(initializeApp, "initializeApp(...)");
        return initializeApp;
    }
}
