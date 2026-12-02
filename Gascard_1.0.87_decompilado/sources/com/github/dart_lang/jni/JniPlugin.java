package com.github.dart_lang.jni;

import android.app.Activity;
import android.content.Context;
import c5.InterfaceC0783a;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class JniPlugin implements InterfaceC0783a, d5.a {
    static {
        System.loadLibrary("dartjni");
    }

    private void setup(Context context) {
        initializeJni(context, getClass().getClassLoader());
    }

    public native void initializeJni(Context context, ClassLoader classLoader);

    @Override // d5.a
    public void onAttachedToActivity(ActivityPluginBinding activityPluginBinding) {
        Activity f2 = activityPluginBinding.f();
        setJniActivity(f2, f2.getApplicationContext());
    }

    @Override // c5.InterfaceC0783a
    public void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        setup(flutterPlugin$FlutterPluginBinding.f7745a);
    }

    @Override // d5.a
    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding activityPluginBinding) {
        Activity f2 = activityPluginBinding.f();
        setJniActivity(f2, f2.getApplicationContext());
    }

    public native void setJniActivity(Activity activity, Context context);

    @Override // d5.a
    public void onDetachedFromActivity() {
    }

    @Override // d5.a
    public void onDetachedFromActivityForConfigChanges() {
    }

    @Override // c5.InterfaceC0783a
    public void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
    }
}
