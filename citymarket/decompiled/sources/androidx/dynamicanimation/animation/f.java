package androidx.dynamicanimation.animation;

import android.util.FloatProperty;

/* loaded from: classes.dex */
public abstract class f {
    final String mPropertyName;

    static class a extends f {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ FloatProperty f3335a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, FloatProperty floatProperty) {
            super(str);
            this.f3335a = floatProperty;
        }

        @Override // androidx.dynamicanimation.animation.f
        public float getValue(Object obj) {
            Object obj2;
            obj2 = this.f3335a.get(obj);
            return ((Float) obj2).floatValue();
        }

        @Override // androidx.dynamicanimation.animation.f
        public void setValue(Object obj, float f10) {
            this.f3335a.setValue(obj, f10);
        }
    }

    public f(String str) {
        this.mPropertyName = str;
    }

    public static <T> f createFloatPropertyCompat(FloatProperty<T> floatProperty) {
        String name;
        name = floatProperty.getName();
        return new a(name, floatProperty);
    }

    public abstract float getValue(Object obj);

    public abstract void setValue(Object obj, float f10);
}
