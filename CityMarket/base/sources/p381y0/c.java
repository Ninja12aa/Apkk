package p381y0;

import android.annotation.SuppressLint;
import android.location.GnssMeasurementsEvent;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.location.LocationRequest;
import android.os.Bundle;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.camera.camera2.impl.RunnableC1312f;
import com.google.firebase.crashlytics.internal.common.A;
import com.google.firebase.crashlytics.internal.common.RunnableC2457z;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Objects;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;
import p079f.l;
import p357w7.n;

/* JADX INFO: compiled from: LocationManagerCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final WeakHashMap<C0499c, WeakReference<d>> f37636a = new WeakHashMap<>();

    /* JADX INFO: compiled from: LocationManagerCompat.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static Class<?> f37637a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static Method f37638b;

        private a() {
        }

        @SuppressLint({"BanUncheckedReflection"})
        public static boolean a(LocationManager locationManager, String str, p381y0.d dVar, p381y0.b bVar, Looper looper) {
            try {
                if (f37637a == null) {
                    f37637a = Class.forName("android.location.LocationRequest");
                }
                if (f37638b == null) {
                    Method declaredMethod = LocationManager.class.getDeclaredMethod("requestLocationUpdates", f37637a, LocationListener.class, Looper.class);
                    f37638b = declaredMethod;
                    declaredMethod.setAccessible(true);
                }
                LocationRequest locationRequestA = dVar.a(str);
                if (locationRequestA == null) {
                    return false;
                }
                f37638b.invoke(locationManager, locationRequestA, bVar, looper);
                return true;
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | UnsupportedOperationException | InvocationTargetException unused) {
                return false;
            }
        }

        @SuppressLint({"BanUncheckedReflection"})
        public static boolean b(LocationManager locationManager, String str, p381y0.d dVar, d dVar2) {
            try {
                if (f37637a == null) {
                    f37637a = Class.forName("android.location.LocationRequest");
                }
                if (f37638b == null) {
                    Method declaredMethod = LocationManager.class.getDeclaredMethod("requestLocationUpdates", f37637a, LocationListener.class, Looper.class);
                    f37638b = declaredMethod;
                    declaredMethod.setAccessible(true);
                }
                LocationRequest locationRequestA = dVar.a(str);
                if (locationRequestA == null) {
                    return false;
                }
                WeakHashMap<C0499c, WeakReference<d>> weakHashMap = c.f37636a;
                synchronized (weakHashMap) {
                    try {
                        f37638b.invoke(locationManager, locationRequestA, dVar2, Looper.getMainLooper());
                        C0499c c0499c = dVar2.f37641a;
                        c0499c.getClass();
                        WeakReference<d> weakReferencePut = weakHashMap.put(c0499c, new WeakReference<>(dVar2));
                        d dVar3 = weakReferencePut != null ? weakReferencePut.get() : null;
                        if (dVar3 != null) {
                            dVar3.f37641a = null;
                            locationManager.removeUpdates(dVar3);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return true;
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | UnsupportedOperationException | InvocationTargetException unused) {
                return false;
            }
        }
    }

    /* JADX INFO: compiled from: LocationManagerCompat.java */
    public static class b {
        private b() {
        }

        public static boolean a(LocationManager locationManager, @NonNull String str) {
            return locationManager.hasProvider(str);
        }

        public static boolean b(@NonNull LocationManager locationManager, @NonNull Executor executor, @NonNull GnssMeasurementsEvent.Callback callback) {
            return locationManager.registerGnssMeasurementsCallback(executor, callback);
        }

        public static void c(LocationManager locationManager, @NonNull String str, @NonNull LocationRequest locationRequest, @NonNull Executor executor, @NonNull LocationListener locationListener) {
            locationManager.requestLocationUpdates(str, locationRequest, executor, locationListener);
        }
    }

    /* JADX INFO: renamed from: y0.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LocationManagerCompat.java */
    public static class C0499c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f37639a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p381y0.b f37640b;

        public C0499c(String str, p381y0.b bVar) {
            if (str == null) {
                throw new NullPointerException("invalid null provider");
            }
            this.f37639a = str;
            if (bVar == null) {
                throw new NullPointerException("invalid null listener");
            }
            this.f37640b = bVar;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof C0499c)) {
                return false;
            }
            C0499c c0499c = (C0499c) obj;
            return this.f37639a.equals(c0499c.f37639a) && this.f37640b.equals(c0499c.f37640b);
        }

        public final int hashCode() {
            return Objects.hash(this.f37639a, this.f37640b);
        }
    }

    /* JADX INFO: compiled from: LocationManagerCompat.java */
    public static class d implements LocationListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public volatile C0499c f37641a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Executor f37642b;

        public d(C0499c c0499c, Executor executor) {
            this.f37641a = c0499c;
            this.f37642b = executor;
        }

        @Override // android.location.LocationListener
        public final void onFlushComplete(int i10) {
            if (this.f37641a == null) {
                return;
            }
            this.f37642b.execute(new p163k4.b(this, i10));
        }

        @Override // android.location.LocationListener
        public final void onLocationChanged(@NonNull Location location) {
            if (this.f37641a == null) {
                return;
            }
            this.f37642b.execute(new RunnableC2457z(17, this, location));
        }

        @Override // android.location.LocationListener
        public final void onLocationChanged(@NonNull List<Location> list) {
            if (this.f37641a == null) {
                return;
            }
            this.f37642b.execute(new A(16, this, list));
        }

        @Override // android.location.LocationListener
        public final void onProviderDisabled(@NonNull String str) {
            if (this.f37641a == null) {
                return;
            }
            this.f37642b.execute(new l(13, this, str));
        }

        @Override // android.location.LocationListener
        public final void onProviderEnabled(@NonNull String str) {
            if (this.f37641a == null) {
                return;
            }
            this.f37642b.execute(new n(this, str));
        }

        @Override // android.location.LocationListener
        public final void onStatusChanged(String str, int i10, Bundle bundle) {
            if (this.f37641a == null) {
                return;
            }
            this.f37642b.execute(new RunnableC1312f(this, str, i10, bundle, 2));
        }
    }

    private c() {
    }
}
