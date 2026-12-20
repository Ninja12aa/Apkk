package androidx.core.app;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class y0 implements Iterable {

    /* renamed from: a, reason: collision with root package name */
    private final ArrayList f2730a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    private final Context f2731b;

    public interface a {
        Intent getSupportParentActivityIntent();
    }

    private y0(Context context) {
        this.f2731b = context;
    }

    public static y0 q(Context context) {
        return new y0(context);
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return this.f2730a.iterator();
    }

    public y0 l(Intent intent) {
        this.f2730a.add(intent);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public y0 m(Activity activity) {
        Intent supportParentActivityIntent = activity instanceof a ? ((a) activity).getSupportParentActivityIntent() : null;
        if (supportParentActivityIntent == null) {
            supportParentActivityIntent = q.a(activity);
        }
        if (supportParentActivityIntent != null) {
            ComponentName component = supportParentActivityIntent.getComponent();
            if (component == null) {
                component = supportParentActivityIntent.resolveActivity(this.f2731b.getPackageManager());
            }
            o(component);
            l(supportParentActivityIntent);
        }
        return this;
    }

    public y0 o(ComponentName componentName) {
        int size = this.f2730a.size();
        try {
            Context context = this.f2731b;
            while (true) {
                Intent b10 = q.b(context, componentName);
                if (b10 == null) {
                    return this;
                }
                this.f2730a.add(size, b10);
                context = this.f2731b;
                componentName = b10.getComponent();
            }
        } catch (PackageManager.NameNotFoundException e10) {
            Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
            throw new IllegalArgumentException(e10);
        }
    }

    public void s() {
        t(null);
    }

    public void t(Bundle bundle) {
        if (this.f2730a.isEmpty()) {
            throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
        }
        Intent[] intentArr = (Intent[]) this.f2730a.toArray(new Intent[0]);
        intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
        if (androidx.core.content.a.startActivities(this.f2731b, intentArr, bundle)) {
            return;
        }
        Intent intent = new Intent(intentArr[intentArr.length - 1]);
        intent.addFlags(268435456);
        this.f2731b.startActivity(intent);
    }
}
