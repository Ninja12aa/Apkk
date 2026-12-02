package b5;

import android.os.Build;
import android.text.format.Formatter;
import android.util.Log;
import company.codeman.efectivale.EfectivaleApplication;
import company.codeman.efectivale.base.Device;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.Enumeration;
import java.util.UUID;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class b {
    public static String a() {
        return Build.VERSION.SDK;
    }

    public static Device b() {
        Device device = new Device();
        device.udid = EfectivaleApplication.d().e().g("KEY_UUID");
        device.model = c();
        device.version = a();
        device.ip = d();
        device.notificationToken = EfectivaleApplication.d().e().g("KEY_NOTIFICATION_ID");
        device.so = "Android";
        return device;
    }

    public static String c() {
        return Build.MODEL;
    }

    public static String d() {
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                while (inetAddresses.hasMoreElements()) {
                    InetAddress nextElement = inetAddresses.nextElement();
                    if (!nextElement.isLoopbackAddress()) {
                        String formatIpAddress = Formatter.formatIpAddress(nextElement.hashCode());
                        Log.i("ContentValues", "***** IP=" + formatIpAddress);
                        return formatIpAddress;
                    }
                }
            }
            return "0.0.0.0";
        } catch (SocketException unused) {
            return "0.0.0.0";
        }
    }

    public static String e() {
        return String.valueOf(UUID.randomUUID());
    }
}
