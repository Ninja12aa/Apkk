package m1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: m1.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC1396b {
    private static final /* synthetic */ EnumC1396b[] $VALUES;
    public static final EnumC1396b activityMissing;
    public static final EnumC1396b errorWhileAcquiringPosition;
    public static final EnumC1396b locationServicesDisabled;
    public static final EnumC1396b permissionDefinitionsNotFound;
    public static final EnumC1396b permissionDenied;
    public static final EnumC1396b permissionRequestInProgress;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, m1.b] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, m1.b] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, m1.b] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, m1.b] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, m1.b] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Enum, m1.b] */
    static {
        ?? r02 = new Enum("activityMissing", 0);
        activityMissing = r02;
        ?? r12 = new Enum("errorWhileAcquiringPosition", 1);
        errorWhileAcquiringPosition = r12;
        ?? r22 = new Enum("locationServicesDisabled", 2);
        locationServicesDisabled = r22;
        ?? r32 = new Enum("permissionDefinitionsNotFound", 3);
        permissionDefinitionsNotFound = r32;
        ?? r42 = new Enum("permissionDenied", 4);
        permissionDenied = r42;
        ?? r52 = new Enum("permissionRequestInProgress", 5);
        permissionRequestInProgress = r52;
        $VALUES = new EnumC1396b[]{r02, r12, r22, r32, r42, r52};
    }

    public static EnumC1396b valueOf(String str) {
        return (EnumC1396b) Enum.valueOf(EnumC1396b.class, str);
    }

    public static EnumC1396b[] values() {
        return (EnumC1396b[]) $VALUES.clone();
    }

    public final String a() {
        int ordinal = ordinal();
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal != 3) {
                        if (ordinal != 4) {
                            if (ordinal == 5) {
                                return "Already listening for location updates. If you want to restart listening please cancel other subscriptions first";
                            }
                            throw new IndexOutOfBoundsException();
                        }
                        return "User denied permissions to access the device's location.";
                    }
                    return "No location permissions are defined in the manifest. Make sure at least ACCESS_FINE_LOCATION or ACCESS_COARSE_LOCATION are defined in the manifest.";
                }
                return "Location services are disabled. To receive location updates the location services should be enabled.";
            }
            return "An unexpected error occurred while trying to acquire the device's position.";
        }
        return "Activity is missing. This might happen when running a certain function from the background that requires a UI element (e.g. requesting permissions or enabling the location services).";
    }

    @Override // java.lang.Enum
    public final String toString() {
        int ordinal = ordinal();
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal != 3) {
                        if (ordinal != 4) {
                            if (ordinal == 5) {
                                return "PERMISSION_REQUEST_IN_PROGRESS";
                            }
                            throw new IndexOutOfBoundsException();
                        }
                        return "PERMISSION_DENIED";
                    }
                    return "PERMISSION_DEFINITIONS_NOT_FOUND";
                }
                return "LOCATION_SERVICES_DISABLED";
            }
            return "ERROR_WHILE_ACQUIRING_POSITION";
        }
        return "ACTIVITY_MISSING";
    }
}
